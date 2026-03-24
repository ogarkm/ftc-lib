package org.firstinspires.ftc.teamcode.teleOp;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Red TeleOp", group = "Main")
public class RedTeleOp extends teleOp {
    public RedTeleOp() {
        super(Alliance.RED);
    }

    @Override
    protected void onInit() {
        super.onInit();
        unifiedTelemetry.addLine("Alliance: RED");
    }
}
