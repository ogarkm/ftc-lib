package org.firstinspires.ftc.teamcode.lib;

import android.os.SystemClock;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.Pose;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import com.bylazar.telemetry.JoinedTelemetry;


import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.teamcode.lib.actions.RoutineManager;
import org.firstinspires.ftc.teamcode.lib.pid.BaseController;
import org.firstinspires.ftc.teamcode.lib.util.EnhancedGamepad;
import org.firstinspires.ftc.teamcode.lib.util.LLUtil;
import org.firstinspires.ftc.teamcode.teleOp.Constants;
import org.firstinspires.ftc.teamcode.util.AutoTransfer;
import org.firstinspires.ftc.teamcode.util.FPSCounter;


import java.util.List;

public abstract class BaseOpMode extends OpMode {

    public enum Alliance {
        RED, BLUE
    }

    protected final Alliance alliance;

    protected Follower follower;
    protected final SubsysManager manager = new SubsysManager();

    protected final RoutineManager routines = new RoutineManager();
    protected final FPSCounter fps = new FPSCounter();
    private final ElapsedTime telemetryTimer = new ElapsedTime();
    private List<LynxModule> allHubs;
    private final ElapsedTime voltageTimer = new ElapsedTime();
    private VoltageSensor batterySensor;


    protected EnhancedGamepad g1;
    protected EnhancedGamepad g2;

    protected Telemetry unifiedTelemetry;

    protected LLUtil limelight;

    protected abstract void setupSubsystems();
    protected abstract void stateMachineUpdate();
    protected void onInit() {}

    public BaseOpMode(Alliance alliance) {
        this.alliance = alliance;
    }

    @Override
    public final void init() {

        if (manager.isRobotHealthy()) {
            unifiedTelemetry.addData("SYSTEM STATUS", "OK");
        } else {
            unifiedTelemetry.addData("SYSTEM STATUS", "!!! HARDWARE FAILURE !!!");
            manager.health(unifiedTelemetry);
        }
        unifiedTelemetry = new JoinedTelemetry(telemetry);

        follower = org.firstinspires.ftc.teamcode.pedroPathing.Constants.createFollower(hardwareMap);

        if (AutoTransfer.isAutonRan) {
            follower.setStartingPose(AutoTransfer.transferPose);
        } else {
            if (alliance == Alliance.RED) {
                follower.setStartingPose(Constants.GLOBAL.DEFAULT_RED_POSE);
            } else {
                follower.setStartingPose(Constants.GLOBAL.DEFAULT_BLUE_POSE);
            }
        }

        batterySensor = hardwareMap.voltageSensor.iterator().next();
        BaseController.currentSystemVoltage = batterySensor.getVoltage();

        allHubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : allHubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }


        limelight = new LLUtil(hardwareMap);


        g1 = new EnhancedGamepad(gamepad1);
        g2 = new EnhancedGamepad(gamepad2);

        setupSubsystems();
        manager.initAll(hardwareMap);
        onInit();
    }


    @Override
    public final void start() {
        fps.reset();
        fps.startLoop();
        telemetryTimer.reset();
    }

    @Override
    public final void loop() {
        fps.startLoop();
        for (LynxModule hub : allHubs) hub.clearBulkCache();
        g1.update();
        g2.update();

        follower.update();

        limelight.updateHeading(Math.toDegrees(follower.getPose().getHeading()));
        limelight.update();

        if (Constants.GLOBAL.ENABLE_POSE_HEALING && limelight.hasTarget()) {
            Pose3D mt2Pose = limelight.getMegaTagPose();
            if (mt2Pose != null) {
                double llX = mt2Pose.getPosition().x * Constants.LIMELIGHT.METERS_TO_INCHES;
                double llY = mt2Pose.getPosition().y * Constants.LIMELIGHT.METERS_TO_INCHES;

                Pose currentPose = follower.getPose();
                double healedX = currentPose.getX() + (llX - currentPose.getX()) * Constants.LIMELIGHT.POSE_HEALING_FACTOR;
                double healedY = currentPose.getY() + (llY - currentPose.getY()) * Constants.LIMELIGHT.POSE_HEALING_FACTOR;

                follower.setPose(new Pose(healedX, healedY, currentPose.getHeading()));
            }
        }

        routines.updateAll();
        stateMachineUpdate();
        manager.updateAll();

        if (telemetryTimer.milliseconds() >= Constants.GLOBAL.TELEMETRY_DELAY_MS) {
            unifiedTelemetry.addData("Pose", follower.getPose().toString());
            manager.publishTelemetryAll(unifiedTelemetry);
            unifiedTelemetry.update();
            telemetryTimer.reset();
        }

        long sleepTime = fps.getSyncTime(Constants.GLOBAL.TARGET_FPS);
        if (sleepTime > 0) {
            SystemClock.sleep(sleepTime);
        } // CAP FPS Logic (check Constants.GLOBAL.TARGET_FPS, if 0 then uncapped)
    }
}