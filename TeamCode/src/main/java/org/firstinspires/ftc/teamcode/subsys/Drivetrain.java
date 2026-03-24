package org.firstinspires.ftc.teamcode.subsys;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.pedropathing.follower.Follower;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.teleOp.Constants;
import org.firstinspires.ftc.teamcode.lib.Subsystem;
import org.firstinspires.ftc.teamcode.lib.hardware.CMotor;

public class Drivetrain extends Subsystem {

    public enum DriveState {
        NORMAL,
        PRECISION,
        LOCKED
    }

    private DriveState currentState = DriveState.NORMAL;
    private CMotor frontLeft, frontRight, backLeft, backRight;
    private final Follower follower;
    private boolean hardwareExists = false;

    private double driveY = 0.0;
    private double driveX = 0.0;
    private double driveTurn = 0.0;

    public Drivetrain(Follower follower) {
        this.follower = follower;
    }

    @Override
    public void init(HardwareMap hwMap) {
        try {
            frontLeft = new CMotor(hwMap.get(DcMotor.class, Constants.DRIVE.FRONT_LEFT_MOTOR));
            frontRight = new CMotor(hwMap.get(DcMotor.class, Constants.DRIVE.FRONT_RIGHT_MOTOR));
            backLeft = new CMotor(hwMap.get(DcMotor.class, Constants.DRIVE.BACK_LEFT_MOTOR));
            backRight = new CMotor(hwMap.get(DcMotor.class, Constants.DRIVE.BACK_RIGHT_MOTOR));
            hardwareExists = true;
        } catch (Exception e) {
            hardwareExists = false;
        }

        if (hardwareExists) {
            frontLeft.setDirection(DcMotor.Direction.REVERSE);
            backLeft.setDirection(DcMotor.Direction.REVERSE);

            frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        }
    }

    @Override
    public void update() {
        if (follower.isBusy()) return;

        if (currentState == DriveState.LOCKED) {
            stopMotors();
            return;
        }

        double speedMultiplier = (currentState == DriveState.PRECISION)
                ? Constants.DRIVE.PRECISION_SPEED
                : Constants.DRIVE.NORMAL_SPEED;

        double flPower = (driveY + driveX + driveTurn) * speedMultiplier;
        double frPower = (driveY - driveX - driveTurn) * speedMultiplier;
        double blPower = (driveY - driveX + driveTurn) * speedMultiplier;
        double brPower = (driveY + driveX - driveTurn) * speedMultiplier;

        double max = Math.max(Math.abs(flPower), Math.abs(frPower));
        max = Math.max(max, Math.abs(blPower));
        max = Math.max(max, Math.abs(brPower));

        if (max > 1.0) {
            flPower /= max;
            frPower /= max;
            blPower /= max;
            brPower /= max;
        }

        frontLeft.setPower(flPower);
        frontRight.setPower(frPower);
        backLeft.setPower(blPower);
        backRight.setPower(brPower);
    }

    public void setDriveVectors(double y, double x, double turn) {
        this.driveY = y;
        this.driveX = x;
        this.driveTurn = turn;
    }

    public void setTargetState(DriveState newState) {
        this.currentState = newState;
    }

    private void stopMotors() {
        frontLeft.setPower(0);
        frontRight.setPower(0);
        backLeft.setPower(0);
        backRight.setPower(0);
    }

    @Override
    public boolean isHealthy() {
        return hardwareExists;
    }

    @Override
    public void publishTelemetry(Telemetry telemetry) {
        if (Constants.GLOBAL.DEBUG_MODE) {
            telemetry.addData("Drive State", currentState.toString());
            telemetry.addData("Drive Vectors", String.format("Y:%.2f X:%.2f T:%.2f", driveY, driveX, driveTurn));
            telemetry.addData("Pedro Busy", follower.isBusy());
        }
    }
}