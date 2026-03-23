package org.firstinspires.ftc.teamcode.lib;

import com.qualcomm.robotcore.util.ElapsedTime;

public class PIDController {
    private double kP, kI, kD;

    private double lastError = 0;
    private double integralSum = 0;
    private final ElapsedTime timer = new ElapsedTime();
    private boolean hasRunOnce = false;

    public PIDController(double kP, double kI, double kD) {
        setCoefficients(kP, kI, kD);
    }

    public void setCoefficients(double kP, double kI, double kD) {
        this.kP = kP;
        this.kI = kI;
        this.kD = kD;
    }

    public double calculate(double target, double current) {
        double error = target - current;

        if (!hasRunOnce) {
            timer.reset();
            lastError = error;
            hasRunOnce = true;
            return kP * error;
        }

        double dt = timer.seconds();
        timer.reset();

        if (dt == 0.0) return 0.0;

        double derivative = (error - lastError) / dt;
        integralSum += (error * dt);
        lastError = error;

        return (kP * error) + (kI * integralSum) + (kD * derivative);
    }

    public void reset() {
        integralSum = 0;
        lastError = 0;
        hasRunOnce = false;
        timer.reset();
    }
}