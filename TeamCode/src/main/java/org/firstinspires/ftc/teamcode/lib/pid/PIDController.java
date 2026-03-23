package org.firstinspires.ftc.teamcode.lib.pid;

import com.qualcomm.robotcore.util.Range;

public class PIDController extends PDController {
    public double kI;
    protected double integralSum = 0;
    public double maxIntegral = 0.25; // Clamps the "I" term to max 25% power

    public PIDController(double kP, double kI, double kD) {
        super(kP, kD);
        this.kI = kI;
    }

    @Override
    public double calculate(double current) {
        double error = target - current;
        double dt = dtTimer.seconds();
        // dtTimer.reset() is handled in super.calculate

        if (hasRun && dt > 0) {
            integralSum += error * dt;
            // Anti-Windup: Clamp the sum so it doesn't grow to infinity
            integralSum = Range.clip(integralSum, -maxIntegral/kI, maxIntegral/kI);
        }

        double pidOut = super.calculate(current) + (integralSum * kI);
        return pidOut; // Multiplier already applied in PD super.calculate
    }

    @Override
    public void reset() {
        super.reset();
        integralSum = 0;
    }
}