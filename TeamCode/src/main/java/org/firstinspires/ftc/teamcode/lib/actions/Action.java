package org.firstinspires.ftc.teamcode.lib.actions;

public interface Action {
    /** Called exactly once when the action begins. */
    void start();

    /**
     * Called every loop while the action is active.
     * @return true if the action is finished, false if still running.
     */
    boolean update();
}