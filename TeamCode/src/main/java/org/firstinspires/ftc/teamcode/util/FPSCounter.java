package org.firstinspires.ftc.teamcode.util;

import com.qualcomm.robotcore.util.ElapsedTime;

public class FPSCounter {
    private final ElapsedTime loopTimer = new ElapsedTime();
    private double loopTimeSum = 0;
    private int loopCount = 0;
    private double currentLoopTime = 0;
    private double lastTime = 0;

    public FPSCounter() {
        reset();
    }

    public void startLoop() {
        double now = loopTimer.milliseconds();
        if (loopCount > 0) {
            currentLoopTime = now - lastTime;
            loopTimeSum += currentLoopTime;
        }
        lastTime = now;
        loopCount++;
    }

    public long getSyncTime(int targetFps) {
        if (targetFps <= 0) return 0;
        
        double targetMs = 1000.0 / targetFps;
        double now = loopTimer.milliseconds();
        double elapsedWorkMs = now - lastTime;
        double remainingMs = targetMs - elapsedWorkMs;

        return (remainingMs > 0) ? (long) remainingMs : 0;
    }

    public double getCurrentFps() {
        return (currentLoopTime > 0) ? 1000.0 / currentLoopTime : 0;
    }

    public double getAverageFps() {
        if (loopCount <= 1) return 0;
        return 1000.0 / (loopTimeSum / (loopCount - 1));
    }

    public double getCurrentLoopTime() {
        return currentLoopTime;
    }

    public double getAverageLoopTime() {
        if (loopCount <= 1) return 0;
        return loopTimeSum / (loopCount - 1);
    }

    public void reset() {
        loopTimer.reset();
        lastTime = 0;
        loopTimeSum = 0;
        loopCount = 0;
        currentLoopTime = 0;
    }
}
