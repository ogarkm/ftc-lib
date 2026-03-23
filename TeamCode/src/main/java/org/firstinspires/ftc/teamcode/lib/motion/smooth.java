package org.firstinspires.ftc.teamcode.lib.motion;

import com.qualcomm.robotcore.util.ElapsedTime;

public class smooth {
    private double maxV, maxA;
    private double dAccel, dCruise, dDecel;
    private double tAccel, tCruise, tDecel, tTotal;
    private double startPos, targetPos;
    private final ElapsedTime timer = new ElapsedTime();

    public smooth(double maxV, double maxA) {
        this.maxV = maxV;
        this.maxA = maxA;
    }

    public void generate(double currentPos, double targetPos) {
        this.startPos = currentPos;
        this.targetPos = targetPos;
        double distance = Math.abs(targetPos - currentPos);

        // Calculate time to reach max velocity
        tAccel = maxV / maxA;
        dAccel = 0.5 * maxA * Math.pow(tAccel, 2);

        // If distance is too short to reach maxV, it becomes a triangular profile
        if (dAccel * 2 > distance) {
            tAccel = Math.sqrt(distance / maxA);
            dAccel = 0.5 * maxA * Math.pow(tAccel, 2);
            tCruise = 0;
            dCruise = 0;
        } else {
            dCruise = distance - (2 * dAccel);
            tCruise = dCruise / maxV;
        }

        tDecel = tAccel;
        dDecel = dAccel;
        tTotal = tAccel + tCruise + tDecel;
        timer.reset();
    }

    public State calculate() {
        double t = timer.seconds();
        double dir = Math.signum(targetPos - startPos);
        double p, v;

        if (t < tAccel) {
            // Acceleration Phase
            v = maxA * t;
            p = 0.5 * maxA * Math.pow(t, 2);
        } else if (t < tAccel + tCruise) {
            // Cruise Phase
            v = maxV;
            p = dAccel + maxV * (t - tAccel);
        } else if (t < tTotal) {
            // Deceleration Phase
            double tDecelLocal = t - tAccel - tCruise;
            v = maxV - (maxA * tDecelLocal);
            p = dAccel + dCruise + (maxV * tDecelLocal) - (0.5 * maxA * Math.pow(tDecelLocal, 2));
        } else {
            // Finished
            v = 0;
            p = Math.abs(targetPos - startPos);
        }

        return new State(startPos + (p * dir), v * dir);
    }

    public boolean isFinished() {
        return timer.seconds() >= tTotal;
    }

    public static class State {
        public double pos, vel;
        public State(double p, double v) { pos = p; vel = v; }
    }
}