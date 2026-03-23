package org.firstinspires.ftc.teamcode.lib.util;

import com.qualcomm.robotcore.hardware.Gamepad;
import org.firstinspires.ftc.teamcode.teleOp.Constants;

public class EnhancedGamepad {
    private final Gamepad hardwareGamepad;
    private final Gamepad currentState;
    private final Gamepad previousState;

    public EnhancedGamepad(Gamepad gamepad) {
        this.hardwareGamepad = gamepad;
        this.currentState = new Gamepad();
        this.previousState = new Gamepad();
    }

    public void update() {
        previousState.copy(currentState);
        currentState.copy(hardwareGamepad);
    }

    private double scale(double input) {
        if (Math.abs(input) < Constants.Gamepad.STICK_DEADBAND) return 0;
        return Math.pow(input, 3);
    }

    private boolean triggerAsBtn(float val) {
        return val > Constants.Gamepad.TRIGGER_THRESHOLD;
    }

    public double left_stick_x() { return scale(currentState.left_stick_x); }
    public double left_stick_y() { return scale(currentState.left_stick_y); }
    public double right_stick_x() { return scale(currentState.right_stick_x); }
    public double right_stick_y() { return scale(currentState.right_stick_y); }

    public double left_trigger() { return currentState.left_trigger; }
    public double right_trigger() { return currentState.right_trigger; }

    // --- BUTTONS: CURRENT STATE ---
    public boolean a() { return currentState.a; }
    public boolean b() { return currentState.b; }
    public boolean x() { return currentState.x; }
    public boolean y() { return currentState.y; }

    public boolean dpad_up() { return currentState.dpad_up; }
    public boolean dpad_down() { return currentState.dpad_down; }
    public boolean dpad_left() { return currentState.dpad_left; }
    public boolean dpad_right() { return currentState.dpad_right; }

    public boolean left_bumper() { return currentState.left_bumper; }
    public boolean right_bumper() { return currentState.right_bumper; }
    public boolean left_stick_button() { return currentState.left_stick_button; }
    public boolean right_stick_button() { return currentState.right_stick_button; }

    public boolean back() { return currentState.back; }
    public boolean start() { return currentState.start; }
    public boolean guide() { return currentState.guide; }
    public boolean options() { return currentState.options; }

    // PS Specific Aliases
    public boolean ps() { return currentState.ps; }
    public boolean share() { return currentState.share; }
    public boolean touchpad() { return currentState.touchpad; }
    public boolean circle() { return currentState.circle; }
    public boolean cross() { return currentState.cross; }
    public boolean triangle() { return currentState.triangle; }
    public boolean square() { return currentState.square; }

    // Triggers as Buttons
    public boolean left_trigger_btn() { return triggerAsBtn(currentState.left_trigger); }
    public boolean right_trigger_btn() { return triggerAsBtn(currentState.right_trigger); }

    // --- BUTTONS: WAS PRESSED (Rising Edge) ---
    public boolean aWasPressed() { return currentState.a && !previousState.a; }
    public boolean bWasPressed() { return currentState.b && !previousState.b; }
    public boolean xWasPressed() { return currentState.x && !previousState.x; }
    public boolean yWasPressed() { return currentState.y && !previousState.y; }

    public boolean dpad_upWasPressed() { return currentState.dpad_up && !previousState.dpad_up; }
    public boolean dpad_downWasPressed() { return currentState.dpad_down && !previousState.dpad_down; }
    public boolean dpad_leftWasPressed() { return currentState.dpad_left && !previousState.dpad_left; }
    public boolean dpad_rightWasPressed() { return currentState.dpad_right && !previousState.dpad_right; }

    public boolean left_bumperWasPressed() { return currentState.left_bumper && !previousState.left_bumper; }
    public boolean right_bumperWasPressed() { return currentState.right_bumper && !previousState.right_bumper; }

    public boolean left_stick_buttonWasPressed() { return currentState.left_stick_button && !previousState.left_stick_button; }
    public boolean right_stick_buttonWasPressed() { return currentState.right_stick_button && !previousState.right_stick_button; }

    public boolean backWasPressed() { return currentState.back && !previousState.back; }
    public boolean startWasPressed() { return currentState.start && !previousState.start; }
    public boolean optionsWasPressed() { return currentState.options && !previousState.options; }
    public boolean touchpadWasPressed() { return currentState.touchpad && !previousState.touchpad; }

    public boolean left_trigger_btnWasPressed() { return triggerAsBtn(currentState.left_trigger) && !triggerAsBtn(previousState.left_trigger); }
    public boolean right_trigger_btnWasPressed() { return triggerAsBtn(currentState.right_trigger) && !triggerAsBtn(previousState.right_trigger); }

    // --- BUTTONS: WAS RELEASED (Falling Edge) ---
    public boolean aWasReleased() { return !currentState.a && previousState.a; }
    public boolean bWasReleased() { return !currentState.b && previousState.b; }
    public boolean xWasReleased() { return !currentState.x && previousState.x; }
    public boolean yWasReleased() { return !currentState.y && previousState.y; }

    public boolean left_bumperWasReleased() { return !currentState.left_bumper && previousState.left_bumper; }
    public boolean right_bumperWasReleased() { return !currentState.right_bumper && previousState.right_bumper; }

    // --- RUMBLE CONTROLS ---
    public void rumble(int durationMs) { hardwareGamepad.rumble(durationMs); }
    public void rumbleBlips(int count) { hardwareGamepad.rumbleBlips(count); }
}