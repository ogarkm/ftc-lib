package org.firstinspires.ftc.teamcode.teleOp;

import com.bylazar.configurables.annotations.Configurable;

@Configurable
public class Constants {

    @Configurable
    public static class GLOBAL {
        public static double TELEMETRY_DELAY_MS = 250.0;
        public static boolean DEBUG_MODE = true;
        public static int TARGET_FPS = 0; // No target FPS (UNCAPPED)
    }

    @Configurable
    public static class DRIVE {
        // Hardware Names
        public static final String FL_NAME = "fl";
        public static final String FR_NAME = "fr";
        public static final String BL_NAME = "bl";
        public static final String BR_NAME = "br";

        // Speed Constants
        public static double NORMAL_SPEED = 0.6;
        public static double PRECISION_SPEED = 0.35;
    }
}