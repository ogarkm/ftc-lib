package org.firstinspires.ftc.teamcode.teleOp;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Blue TeleOp", group = "Main")
public class BlueTeleOp extends teleOp {
    public BlueTeleOp() {
        super(Alliance.BLUE);
    }

    @Override
    protected void onInit() {
        super.onInit();
        unifiedTelemetry.addLine("Alliance: BLUE");
    }
}
