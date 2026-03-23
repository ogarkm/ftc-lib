package org.firstinspires.ftc.teamcode.lib.pid;

import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.teamcode.teleOp.Constants;

public abstract class BaseController {
    // Voltage is updated globally by BaseOpMode
    public static double currentSystemVoltage = 12.0;

    protected double target = 0;
    protected double tolerance = 0;
    protected double settleTimeMs = 0;
    protected final ElapsedTime settleTimer = new ElapsedTime();
    protected final ElapsedTime dtTimer = new ElapsedTime();
    
    protected boolean hasRun = false;

    public void setTarget(double target) {
        this.target = target;
    }

    public void setTolerance(double tolerance, double settleTimeMs) {
        this.tolerance = tolerance;
        this.settleTimeMs = settleTimeMs;
    }

    /**
     * Returns true if the error is within tolerance for the required settle time.
     */
    public boolean atSetpoint(double current) {
        if (Math.abs(target - current) <= tolerance) {
            if (settleTimer.milliseconds() >= settleTimeMs) {
                return true;
            }
        } else {
            settleTimer.reset();
        }
        return false;
    }

    protected double getVoltageMultiplier() {
        return Constants.PIDController.VOLTAGE_REFERENCE / currentSystemVoltage;
    }

    public abstract double calculate(double current);
    public abstract void reset();
}