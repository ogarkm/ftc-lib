package org.firstinspires.ftc.teamcode.lib.pid;

public class PController extends BaseController {
    public double kP;

    public PController(double kP) {
        this.kP = kP;
    }

    @Override
    public double calculate(double current) {
        double error = target - current;
        return (error * kP) * getVoltageMultiplier();
    }

    @Override
    public void reset() {
        hasRun = false;
    }
}