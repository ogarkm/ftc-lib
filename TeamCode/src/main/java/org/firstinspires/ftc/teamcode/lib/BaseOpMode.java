package org.firstinspires.ftc.teamcode.lib;

import android.os.SystemClock;

import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.robotcore.external.Telemetry;

// PANELS IMPORTS
import com.bylazar.telemetry.JoinedTelemetry;

import org.firstinspires.ftc.teamcode.teleOp.Constants;
import org.firstinspires.ftc.teamcode.util.FPSCounter;

import java.util.List;

public abstract class BaseOpMode extends OpMode {
    protected final SubsysManager manager = new SubsysManager();
    protected final FPSCounter fps = new FPSCounter();
    private final ElapsedTime telemetryTimer = new ElapsedTime();
    private List<LynxModule> allHubs;

    protected Telemetry unifiedTelemetry;

    protected abstract void setupSubsystems();
    protected abstract void stateMachineUpdate();
    protected void onInit() {}

    @Override
    public final void init() {
        unifiedTelemetry = new JoinedTelemetry(telemetry);

        allHubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : allHubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }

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
        for (LynxModule hub : allHubs) {
            hub.clearBulkCache();
        }

        fps.startLoop();
        stateMachineUpdate();

        manager.updateAll();

        if (telemetryTimer.milliseconds() >= Constants.GLOBAL.TELEMETRY_DELAY_MS) {

            manager.publishTelemetryAll(unifiedTelemetry);

            if (Constants.GLOBAL.DEBUG_MODE) {
                unifiedTelemetry.addData("Loop Time (ms)", fps.getCurrentLoopTime());
                unifiedTelemetry.addData("Target FPS", Constants.GLOBAL.TARGET_FPS);
                unifiedTelemetry.addData("Current FPS", fps.getAverageFps());
            }

            unifiedTelemetry.update();
            telemetryTimer.reset();
        }

        long sleepTime = fps.getSyncTime(Constants.GLOBAL.TARGET_FPS);
        if (sleepTime > 0) {
            SystemClock.sleep(sleepTime);
        }
    }
}