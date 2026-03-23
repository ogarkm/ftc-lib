package org.firstinspires.ftc.teamcode.lib;

import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubsysManager {
    private final List<Subsystem> subsystems = new ArrayList<>();

    public void register(Subsystem... subs) {
        subsystems.addAll(Arrays.asList(subs));
    }

    public void initAll(HardwareMap hwMap) {
        for (Subsystem sub : subsystems) {
            sub.init(hwMap);
        }
    }

    public void updateAll() {
        for (Subsystem sub : subsystems) {
            sub.update();
        }
    }

    public void publishTelemetryAll(Telemetry telemetry) {
        for (Subsystem sub : subsystems) {
            sub.publishTelemetry(telemetry);
        }
    }

    public boolean isRobotHealthy() {
        for (Subsystem sub : subsystems) {
            if (!sub.isHealthy()) return false;
        }
        return true;
    }

    public void health(Telemetry telemetry) {
        for (Subsystem sub : subsystems) {
            String status = sub.isHealthy() ? "[ OK ]" : "[ ERROR ]";
            telemetry.addData(sub.getClass().getSimpleName(), status);
        }
    }
}