package org.firstinspires.ftc.teamcode.teleOp;

import com.pedropathing.geometry.Pose;

import org.firstinspires.ftc.teamcode.lib.BaseOpMode;
import org.firstinspires.ftc.teamcode.lib.actions.Routine;
import org.firstinspires.ftc.teamcode.lib.actions.lib.PedroDriveAction;
import org.firstinspires.ftc.teamcode.subsys.Drivetrain;


public abstract class teleOp extends BaseOpMode {

    public enum GlobalState {
        IDLE,
        SCORING
    }

    private GlobalState robotState = GlobalState.IDLE;
    private Drivetrain drive;

    public teleOp(Alliance alliance) {
        super(alliance);
    }

    @Override
    protected void setupSubsystems() {
        drive = new Drivetrain(follower);
        manager.register(drive);
    }

    @Override
    protected void onInit() {
        unifiedTelemetry.addLine("Running TeleOP");
    }

    @Override
    protected void stateMachineUpdate() {
        if (g1.backWasPressed()) {
            routines.cancelAll();
            follower.breakFollowing();

            robotState = GlobalState.IDLE;
            g1.rumbleBlips(2);
        }

        if (g1.aWasPressed()) {
            Pose scorePose = new Pose(72, 72, Math.toRadians(90));

            routines.run(
                    Routine.sequence(
                            new PedroDriveAction(follower, scorePose, true),
                            Routine.instant(() -> g1.rumble(500))
                    )
            );
        }
        drive.setDriveVectors(-g1.left_stick_y(), g1.left_stick_x(), g1.right_stick_y());

        switch (robotState) {

            case IDLE:
                drive.setTargetState(Drivetrain.DriveState.NORMAL);

                if (g1.aWasPressed()) {
                    robotState = GlobalState.SCORING;
                }
                break;

            case SCORING:
                drive.setTargetState(Drivetrain.DriveState.PRECISION);

                if (g2.bWasPressed()) {
                    robotState = GlobalState.IDLE;
                }
                break;
        }
    }
}
