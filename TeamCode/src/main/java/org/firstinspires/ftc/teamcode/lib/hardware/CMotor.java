package org.firstinspires.ftc.teamcode.lib.hardware;

import com.qualcomm.robotcore.hardware.DcMotor;

public class CMotor {
    protected DcMotor motor;

    // Cached States
    protected double lastPower = 0.0;
    protected DcMotor.RunMode lastMode = null;
    protected DcMotor.Direction lastDirection = null;
    protected DcMotor.ZeroPowerBehavior lastZeroBehavior = null;
    protected int lastTargetPos = 0;

    protected final double CHANGE_TRES = 0.005;

    public CMotor(DcMotor motor) {
        this.motor = motor;
    }

    public void setPower(double power) {
        // Optimization: Only write if power changed significantly
        // Always write if power is exactly 0 or 1 (boundary cases)
        if (Math.abs(power - lastPower) > CHANGE_TRES || (power == 0 && lastPower != 0) || (power == 1 && lastPower != 1)) {
            motor.setPower(power);
            lastPower = power;
        }
    }

    public void setMode(DcMotor.RunMode mode) {
        if (mode != lastMode) {
            motor.setMode(mode);
            lastMode = mode;
        }
    }

    public void setDirection(DcMotor.Direction direction) {
        if (direction != lastDirection) {
            motor.setDirection(direction);
            lastDirection = direction;
        }
    }

    public void setZeroPowerBehavior(DcMotor.ZeroPowerBehavior behavior) {
        if (behavior != lastZeroBehavior) {
            motor.setZeroPowerBehavior(behavior);
            lastZeroBehavior = behavior;
        }
    }

    public void setTargetPosition(int pos) {
        if (pos != lastTargetPos) {
            motor.setTargetPosition(pos);
            lastTargetPos = pos;
        }
    }

    // Passthrough for reads (Bulk caching handles the speed here)
    public int getCurrentPosition() { return motor.getCurrentPosition(); }
    public boolean isBusy() { return motor.isBusy(); }
    public DcMotor getInternalMotor() { return motor; }
}