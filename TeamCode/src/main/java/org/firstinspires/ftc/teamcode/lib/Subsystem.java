package org.firstinspires.ftc.teamcode.lib;

import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;

import java.util.List;

public abstract class Subsystem {
    public abstract void init(HardwareMap hwMap);
    public abstract void update();
    public void publishTelemetry(Telemetry telemetry) {}

    public boolean isHealthy() { return true; }
}