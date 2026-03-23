package org.firstinspires.ftc.teamcode.lib.hardware;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

public class CMotorEx extends CMotor {
    private DcMotorEx motorEx;

    private double lastVelocity = 0;

    public CMotorEx(DcMotorEx motor) {
        super(motor);
        this.motorEx = motor;
    }

    public void setVelocity(double angularRate) {
        // Velocity often fluctuates slightly, so we use a small epsilon
        if (Math.abs(angularRate - lastVelocity) > 0.1) {
            motorEx.setVelocity(angularRate);
            lastVelocity = angularRate;
        }
    }

    public void setPIDFCoefficients(DcMotorEx.RunMode mode, PIDFCoefficients coefficients) {
        // We always set PIDF as it's usually done in init, and caching it
        // adds more complexity than it saves time.
        motorEx.setPIDFCoefficients(mode, coefficients);
    }

    // Extended Read Methods
    public double getVelocity() { return motorEx.getVelocity(); }
    public double getCurrentAmps() { return motorEx.getCurrent(org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit.AMPS); }

    @Override
    public DcMotorEx getInternalMotor() { return motorEx; }
}