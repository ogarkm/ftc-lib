package org.firstinspires.ftc.teamcode.subsys;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;

import org.firstinspires.ftc.teamcode.teleOp.Constants;
import org.firstinspires.ftc.teamcode.lib.Subsystem;

public class Drivetrain extends Subsystem {

    // Subsystem Micro-States
    public enum DriveState {
        NORMAL,
        PRECISION,
        LOCKED // Safety state to halt motors instantly
    }

    private DriveState currentState = DriveState.NORMAL;

    private DcMotor frontLeft, frontRight, backLeft, backRight;

    private double driveY = 0.0;
    private double driveX = 0.0;
    private double driveTurn = 0.0;

    @Override
    public void init(HardwareMap hwMap) {
        frontLeft = hwMap.get(DcMotor.class, Constants.DRIVE.FL_NAME);
        frontRight = hwMap.get(DcMotor.class, Constants.DRIVE.FR_NAME);
        backLeft = hwMap.get(DcMotor.class, Constants.DRIVE.BL_NAME);
        backRight = hwMap.get(DcMotor.class, Constants.DRIVE.BR_NAME);

        frontRight.setDirection(DcMotor.Direction.REVERSE);
        backRight.setDirection(DcMotor.Direction.REVERSE);

        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    // Command Hooks for the OpMode to control this subsystem
    public void setTargetState(DriveState newState) {
        this.currentState = newState;
    }

    public void setDriveVectors(double y, double x, double turn) {
        this.driveY = y;
        this.driveX = x;
        this.driveTurn = turn;
    }

    @Override
    public void update() {
        if (currentState == DriveState.LOCKED) {
            frontLeft.setPower(0); frontRight.setPower(0);
            backLeft.setPower(0); backRight.setPower(0);
            return;
        }

        double speedMultiplier = (currentState == DriveState.PRECISION)
                ? Constants.DRIVE.PRECISION_SPEED
                : Constants.DRIVE.NORMAL_SPEED;

        double flPower = (driveY + driveX + driveTurn) * speedMultiplier;
        double frPower = (driveY - driveX - driveTurn) * speedMultiplier;
        double blPower = (driveY - driveX + driveTurn) * speedMultiplier;
        double brPower = (driveY + driveX - driveTurn) * speedMultiplier;

        // Normalization (prevents math outputting numbers > 1.0)
        double max = Math.max(Math.abs(flPower), Math.abs(frPower));
        max = Math.max(max, Math.abs(blPower));
        max = Math.max(max, Math.abs(brPower));

        if (max > 1.0) {
            flPower /= max; frPower /= max;
            blPower /= max; brPower /= max;
        }

        frontLeft.setPower(flPower);
        frontRight.setPower(frPower);
        backLeft.setPower(blPower);
        backRight.setPower(brPower);
    }

    @Override
    public void publishTelemetry(Telemetry telemetry) {
        if (Constants.GLOBAL.DEBUG_MODE) {
            telemetry.addData("Drive State", currentState.toString());
            telemetry.addData("Inputs (Y/X/T)", String.format("%.2f / %.2f / %.2f", driveY, driveX, driveTurn));
        }
    }
}