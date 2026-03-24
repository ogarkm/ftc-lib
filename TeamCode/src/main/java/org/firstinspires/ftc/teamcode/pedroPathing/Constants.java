package org.firstinspires.ftc.teamcode.pedroPathing;

import com.pedropathing.control.FilteredPIDFCoefficients;
import com.pedropathing.control.PIDFCoefficients;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.FollowerConstants;
import com.pedropathing.ftc.drivetrains.MecanumConstants;
import com.pedropathing.ftc.FollowerBuilder;
import com.pedropathing.ftc.localization.Encoder;
import com.pedropathing.ftc.localization.constants.ThreeWheelConstants;
import com.pedropathing.ftc.localization.constants.ThreeWheelIMUConstants;
import com.pedropathing.ftc.localization.constants.TwoWheelConstants;
import com.pedropathing.paths.PathConstraints;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.teleOp.Constants.DRIVE;

public class Constants {
    public static FollowerConstants followerConstants = new FollowerConstants()
            .mass(12)
            .translationalPIDFCoefficients(new PIDFCoefficients(0.26, 0, 0.01, 0.03))
            .headingPIDFCoefficients(new PIDFCoefficients(1.8, 0, 0.01, 0.03))
            .forwardZeroPowerAcceleration(-39.64668514000648)
            .lateralZeroPowerAcceleration(-76.57271150137258);

    public static MecanumConstants driveConstants = new MecanumConstants()
            .maxPower(0.7)
            .xVelocity(68.10320673181904)
            .yVelocity(57.52038399624941)
            .rightFrontMotorName(DRIVE.FRONT_RIGHT_MOTOR)
            .rightRearMotorName(DRIVE.BACK_RIGHT_MOTOR)
            .leftRearMotorName(DRIVE.BACK_LEFT_MOTOR)
            .leftFrontMotorName(DRIVE.FRONT_LEFT_MOTOR)
            .leftFrontMotorDirection(DRIVE.FRONT_LEFT_DIRECTION)
            .leftRearMotorDirection(DRIVE.BACK_LEFT_DIRECTION)
            .rightFrontMotorDirection(DRIVE.FRONT_RIGHT_DIRECTION)
            .rightRearMotorDirection(DRIVE.BACK_RIGHT_DIRECTION);

    public static PathConstraints pathConstraints = new PathConstraints(0.99, 100, 1, 1);


    public static ThreeWheelConstants localizerConstants = new ThreeWheelConstants()
            .forwardTicksToInches(0.0020041908950982315)
            .strafeTicksToInches(0.002004094712407555)
            .turnTicksToInches(0.0022824233082645137)
            .leftPodY(3.75)
            .rightPodY(-3.25)
            .strafePodX(-6.25)
            .leftEncoder_HardwareMapName("intake")
            .rightEncoder_HardwareMapName("fl")
            .strafeEncoder_HardwareMapName("fr")
            .leftEncoderDirection(Encoder.FORWARD)
            .rightEncoderDirection(Encoder.FORWARD)
            .strafeEncoderDirection(Encoder.FORWARD);


    public static Follower createFollower(HardwareMap hardwareMap) {
        return new FollowerBuilder(followerConstants, hardwareMap)
                .pathConstraints(pathConstraints)
                .mecanumDrivetrain(driveConstants)
                .threeWheelLocalizer(localizerConstants)
                .build();
    }
}
