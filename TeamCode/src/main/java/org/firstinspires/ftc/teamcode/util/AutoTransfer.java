package org.firstinspires.ftc.teamcode.util;

import com.pedropathing.geometry.Pose;

public class AutoTransfer {

    public static Pose transferPose = new Pose(0, 0, 0);

    public static int alliance = 0;

    public static int motifPattern = 0;

    public static boolean isAutonRan = false;

    public static void reset() {
        transferPose = new Pose(0, 0, 0);
        alliance = 0;
        motifPattern = 0;
        isAutonRan = false;
    }

    public static void initAuton(int allianceColor) {
        reset();
        alliance = allianceColor;
        isAutonRan = true;
    }

    public static void setMotifPattern(int pattern) {
        motifPattern = pattern;
    }

    public static void updatePose(Pose pose) {
        transferPose = pose;
    }

    public static String getAllianceString() {
        switch (alliance) {
            case 1: return "BLUE";
            case 2: return "RED";
            default: return "UNKNOWN";
        }
    }
    public static String getMotifString() {
        switch (motifPattern) {
            case 1: return "Pattern 1 (GPP)";
            case 2: return "Pattern 2 (PGP)";
            case 3: return "Pattern 3 (PPG)";
            default: return "UNKNOWN";
        }
    }

    public static boolean hasValidData() {
        return isAutonRan && alliance != 0;
    }
}