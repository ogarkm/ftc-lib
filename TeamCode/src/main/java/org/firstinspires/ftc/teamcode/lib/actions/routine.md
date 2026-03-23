


# Routines & Action Sequencer 🎬

The **Routines** system is one of the most powerful features in `ftc-lib`. It allows you to write complex, multi-step robot scripts (like an Auto-Score macro) **without freezing the robot**. 

In standard linear OpModes, calling `sleep(1000)` completely stops the robot from driving. The `ftc-lib` Routine Manager runs your scripts asynchronously in the background. Your driver retains full control of the drivetrain while the robot automatically orchestrates the lift, intake, and servos.

---

## 🧩 The Building Blocks (Actions)

Everything in a routine is an `Action`. You do not need to create these manually; use the `Routine` factory class to build them instantly.

| Method | Description | Example |
| :--- | :--- | :--- |
| `Routine.instant()` | Runs a single block of code immediately. | `Routine.instant(() -> lift.setTarget(1000))` |
| `Routine.wait()` | Pauses **only this sequence** for `x` milliseconds. | `Routine.wait(500)` |
| `Routine.waitUntil()` | Pauses the sequence until a condition is `true`. | `Routine.waitUntil(() -> lift.isAtTarget())` |
| `Routine.sequence()` | Runs multiple Actions **one after the other**. | `Routine.sequence(action1, action2)` |
| `Routine.parallel()` | Runs multiple Actions **at the exact same time**. | `Routine.parallel(action1, action2)` |

---

## 🚀 Running a Routine in TeleOp

Because `BaseOpMode` automatically manages the `RoutineManager` under the hood, all you have to do is call `routines.run()` inside your `stateMachineUpdate()` loop. 

Here is a real-world example of an **Auto-Score Macro** mapped to the `Y` button:

```java
@Override
protected void stateMachineUpdate() {
    
    // Drive code continues running perfectly while routines run!
    drive.setDriveVectors(-g1.left_stick_y(), g1.left_stick_x(), g1.right_stick_x());

    // 1. Trigger the Routine
    if (g1.yWasPressed() && !routines.isBusy()) {
        
        routines.run(
            Routine.sequence(
                // Step 1: Tell the lift to go up
                Routine.instant(() -> lift.setTargetState(LiftState.SCORING_HIGH)),
                
                // Step 2: Wait until the lift physically reaches the top
                Routine.waitUntil(() -> lift.isAtTarget()),
                
                // Step 3: Open the claw
                Routine.instant(() -> claw.open()),
                
                // Step 4: Wait 250ms for the pixel/sample to fall out
                Routine.wait(250),
                
                // Step 5: Retract the lift AND close the claw simultaneously
                Routine.parallel(
                    Routine.instant(() -> lift.setTargetState(LiftState.RETRACTED)),
                    Routine.instant(() -> claw.close())
                ),

                // Step 6: Vibrate the controller to tell the driver it's done
                Routine.instant(() -> g1.rumble(500))
            )
        );
    }
}
```

---

## 🛑 Driver Overrides & Canceling (Crucial for Safety)

Because routines run automatically, **you must give your driver a way to cancel them** in case something goes wrong (e.g., the lift gets stuck on another robot).

Use `routines.cancelAll()` mapped to a panic button (like `B`) to instantly kill all running scripts and return manual control to the driver.

```java
@Override
protected void stateMachineUpdate() {

    // PANIC BUTTON: Instantly kill the macro
    if (g1.bWasPressed()) {
        routines.cancelAll();
        lift.setTargetState(LiftState.RETRACTED); // Force hardware to a safe state
        g1.rumbleBlips(2); // Audio/Haptic feedback that the macro died
    }

    // ... routine triggering logic ...
}
```

---

## 💡 Best Practices

1. **Check `!routines.isBusy()`**: Always ensure a routine isn't currently running before starting a new one, otherwise you might trigger the "Auto-Score" sequence twice at the same time and cause conflicting hardware commands.
2. **Use Subsystem States, Not Hardware!**: Do **not** put raw hardware commands (like `motor.setPower(1)`) inside a `Routine.instant()`. Always use your Subsystem's `setTargetState()` methods. The Subsystem should still be in charge of calculating its own PID and limits.
3. **Use `waitUntil` instead of `wait`**: Whenever possible, wait for a sensor or an encoder position rather than a fixed amount of time. If your battery is low, a `wait(500)` might not be enough time for the lift to go up. A `waitUntil(() -> lift.isAtTarget())` works perfectly on *every* battery voltage.