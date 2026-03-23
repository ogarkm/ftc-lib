package org.firstinspires.ftc.teamcode.teleOp;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.lib.BaseOpMode;
import org.firstinspires.ftc.teamcode.subsys.Drivetrain;
import org.firstinspires.ftc.teamcode.util.AutoTransfer;

@TeleOp(name = "Competition TeleOp", group = "Main")
public class teleOp extends BaseOpMode {

    public enum GlobalState {
        IDLE,
        SCORING
    }

    private GlobalState robotState = GlobalState.IDLE;
    private Drivetrain drive;

    @Override
    protected void setupSubsystems() {
        drive = new Drivetrain();
        manager.register(drive);
    }

    @Override
    protected void onInit() {
        if (AutoTransfer.hasValidData()) {
            unifiedTelemetry.addData("Loaded Alliance", AutoTransfer.getAllianceString());
            unifiedTelemetry.update();
        }
    }

    @Override
    protected void stateMachineUpdate() {
        drive.setDriveVectors(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);

        switch (robotState) {

            case IDLE:
                drive.setTargetState(Drivetrain.DriveState.NORMAL);

                if (gamepad1.aWasPressed()) {
                    robotState = GlobalState.SCORING;
                }
                break;

            case SCORING:
                drive.setTargetState(Drivetrain.DriveState.PRECISION);

                if (gamepad1.bWasPressed()) {
                    robotState = GlobalState.IDLE;
                }
                break;
        }
    }
}