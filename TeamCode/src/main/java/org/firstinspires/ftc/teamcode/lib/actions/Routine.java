package org.firstinspires.ftc.teamcode.lib.actions;

import com.qualcomm.robotcore.util.ElapsedTime;
import java.util.Arrays;
import java.util.List;
import java.util.function.BooleanSupplier;

public class Routine {

    /** Runs a single block of code instantly, then finishes. */
    public static Action instant(Runnable runnable) {
        return new InstantAction(runnable);
    }

    /** Waits for a specific amount of milliseconds without freezing the robot. */
    public static Action wait(double milliseconds) {
        return new WaitAction(milliseconds);
    }

    /** Waits until a specific condition becomes true (e.g. Color Sensor detects pixel) */
    public static Action waitUntil(BooleanSupplier condition) {
        return new ConditionAction(condition);
    }

    /** Runs multiple actions one after the other. */
    public static Action sequence(Action... actions) {
        return new SequentialAction(Arrays.asList(actions));
    }

    /** Runs multiple actions at the exact same time. Finishes when ALL are done. */
    public static Action parallel(Action... actions) {
        return new ParallelAction(Arrays.asList(actions));
    }

    private static class InstantAction implements Action {
        private final Runnable task;
        public InstantAction(Runnable task) { this.task = task; }

        @Override
        public void start() { task.run(); }

        @Override
        public boolean update() { return true; }
    }

    private static class WaitAction implements Action {
        private final double duration;
        private final ElapsedTime timer = new ElapsedTime();

        public WaitAction(double duration) { this.duration = duration; }

        @Override
        public void start() { timer.reset(); }

        @Override
        public boolean update() { return timer.milliseconds() >= duration; }
    }

    private static class ConditionAction implements Action {
        private final BooleanSupplier condition;
        public ConditionAction(BooleanSupplier condition) { this.condition = condition; }

        @Override
        public void start() {}

        @Override
        public boolean update() { return condition.getAsBoolean(); }
    }

    private static class SequentialAction implements Action {
        private final List<Action> actions;
        private int currentIndex = 0;
        private boolean isCurrentStarted = false;

        public SequentialAction(List<Action> actions) { this.actions = actions; }

        @Override
        public void start() {
            currentIndex = 0;
            isCurrentStarted = false;
        }

        @Override
        public boolean update() {
            if (currentIndex >= actions.size()) return true;

            if (!isCurrentStarted) {
                actions.get(currentIndex).start();
                isCurrentStarted = true;
            }

            if (actions.get(currentIndex).update()) {
                currentIndex++;
                isCurrentStarted = false;
            }

            return currentIndex >= actions.size();
        }
    }

    private static class ParallelAction implements Action {
        private final List<Action> actions;
        private final boolean[] finished;

        public ParallelAction(List<Action> actions) {
            this.actions = actions;
            this.finished = new boolean[actions.size()];
        }

        @Override
        public void start() {
            for (int i = 0; i < actions.size(); i++) {
                finished[i] = false;
                actions.get(i).start();
            }
        }

        @Override
        public boolean update() {
            boolean allDone = true;
            for (int i = 0; i < actions.size(); i++) {
                if (!finished[i]) {
                    finished[i] = actions.get(i).update();
                    if (!finished[i]) allDone = false;
                }
            }
            return allDone;
        }
    }
}