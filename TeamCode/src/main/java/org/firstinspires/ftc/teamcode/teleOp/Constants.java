package org.firstinspires.ftc.teamcode.teleOp;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.pedropathing.geometry.Pose;

@Configurable
public class Constants {

    @Configurable
    public static class GLOBAL {
        public static double TELEMETRY_DELAY_MS = 250.0;
        public static boolean DEBUG_MODE = true;
        public static int TARGET_FPS = 0; // No target FPS (UNCAPPED)

        public static boolean ENABLE_POSE_HEALING = true;

        public static Pose DEFAULT_RED_POSE = new Pose(72,72,0);
        public static Pose DEFAULT_BLUE_POSE = new Pose(0,0,0);

    }

    public static class Gamepad {
        public static double STICK_DEADBAND = 0.05;
        public static double TRIGGER_THRESHOLD = 0.3;
    }
    public static class PIDController {
        public static double VOLTAGE_REFERENCE = 12.0; // Voltage PID Controller was tuned at
        public static double VOLTAGE_CHECK_INTERVAL_MS = 500.0; // Every half second

        public static double MAX_VELOCITY = 2000;
        public static double MAX_ACCELERATION = 1500;
    }

    @Configurable
    public static class LIMELIGHT {
        public static String NAME = "limelight";
        public static int POLL_RATE = 100;

        public static double METERS_TO_INCHES = 39.3701;


        // Trig Distance
        public static double MOUNT_HEIGHT_IN = 0.0;
        public static double TARGET_HEIGHT_IN = 29.5; // DECODE SEAON GOAL HEIGHT
        public static double MOUNT_ANGLE_DEGREES = 0.0;

        public static double AREA_COEFF = 74.34095;
        public static double AREA_EXPONENT = -0.518935;
        public static double AREA_OFFSET = 4.0;

        public static double POSE_HEALING_FACTOR = 0.05;
        public static double STALE_DATA_TIMEOUT_SEC = 0.5;
    }

    @Configurable
    public static class DRIVE {
        // Hardware Names
        public static final String FRONT_LEFT_MOTOR = "fl";
        public static final String FRONT_RIGHT_MOTOR = "fr";
        public static final String BACK_LEFT_MOTOR = "bl";
        public static final String BACK_RIGHT_MOTOR = "br";


        public static final DcMotorSimple.Direction FRONT_LEFT_DIRECTION = DcMotorSimple.Direction.REVERSE;
        public static final DcMotorSimple.Direction FRONT_RIGHT_DIRECTION = DcMotorSimple.Direction.FORWARD;
        public static final DcMotorSimple.Direction BACK_LEFT_DIRECTION = DcMotorSimple.Direction.REVERSE;
        public static final DcMotorSimple.Direction BACK_RIGHT_DIRECTION = DcMotorSimple.Direction.FORWARD;

        // Speed Constants
        public static double NORMAL_SPEED = 0.6;
        public static double PRECISION_SPEED = 0.35;
    }
}