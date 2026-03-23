package org.firstinspires.ftc.teamcode.lib;

import android.os.SystemClock;

import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import com.bylazar.telemetry.JoinedTelemetry;

import org.firstinspires.ftc.teamcode.lib.actions.RoutineManager;
import org.firstinspires.ftc.teamcode.lib.pid.BaseController;
import org.firstinspires.ftc.teamcode.lib.util.EnhancedGamepad;
import org.firstinspires.ftc.teamcode.teleOp.Constants;
import org.firstinspires.ftc.teamcode.util.FPSCounter;


import java.util.List;

public abstract class BaseOpMode extends OpMode {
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

    protected abstract void setupSubsystems();
    protected abstract void stateMachineUpdate();
    protected void onInit() {}

    @Override
    public final void init() {

        if (manager.isRobotHealthy()) {
            unifiedTelemetry.addData("SYSTEM STATUS", "READY / HEALTHY");
        } else {
            unifiedTelemetry.addData("SYSTEM STATUS", "!!! HARDWARE FAILURE !!!");
            manager.health(unifiedTelemetry);
        }
        unifiedTelemetry = new JoinedTelemetry(telemetry);

        batterySensor = hardwareMap.voltageSensor.iterator().next();
        BaseController.currentSystemVoltage = batterySensor.getVoltage();

        allHubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : allHubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }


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
        for (LynxModule hub : allHubs) {
            hub.clearBulkCache();
        }


        g1.update();
        g2.update();

        if (voltageTimer.milliseconds() >= Constants.PIDController.VOLTAGE_CHECK_INTERVAL_MS) {
            BaseController.currentSystemVoltage = batterySensor.getVoltage();
            voltageTimer.reset();
        }
        stateMachineUpdate();
        manager.updateAll();
        routines.updateAll();

        if (telemetryTimer.milliseconds() >= Constants.GLOBAL.TELEMETRY_DELAY_MS) {
            manager.publishTelemetryAll(unifiedTelemetry);

            if (Constants.GLOBAL.DEBUG_MODE) {
                unifiedTelemetry.addData("System Voltage", BaseController.currentSystemVoltage);
                unifiedTelemetry.addData("Loop Time (ms)", fps.getCurrentLoopTime());
                unifiedTelemetry.addData("FPS", fps.getAverageFps());
            }

            unifiedTelemetry.update();
            telemetryTimer.reset();
        }

        long sleepTime = fps.getSyncTime(Constants.GLOBAL.TARGET_FPS);
        if (sleepTime > 0) {
            SystemClock.sleep(sleepTime);
        } // CAP FPS Logic (check Constants.GLOBAL.TARGET_FPS, if 0 then uncapped)
    }
}