package org.firstinspires.ftc.teamcode.lib.util;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.teleOp.Constants;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

public class LLUtil {
    private Limelight3A limelight;
    private LLResult lastResult;
    private final ElapsedTime timer = new ElapsedTime();
    private double lastKnownDistance = 0;

    public LLUtil(HardwareMap hwMap) {
        limelight = hwMap.get(Limelight3A.class, Constants.LIMELIGHT.NAME);
        limelight.setPollRateHz(Constants.LIMELIGHT.POLL_RATE);
        limelight.start();
    }

    public void update() {
        lastResult = limelight.getLatestResult();
        if (hasTarget()) {
            timer.reset();
            lastKnownDistance = getTrigDistance();
        }
    }

    public boolean hasTarget() {
        return lastResult != null && lastResult.isValid();
    }

    public boolean isDataFresh() {
        return hasTarget() || (timer.seconds() < Constants.LIMELIGHT.STALE_DATA_TIMEOUT_SEC);
    }

    public double getTx() {
        return hasTarget() ? lastResult.getTx() : 0;
    }

    public double getTy() {
        return hasTarget() ? lastResult.getTy() : 0;
    }

    public double getTa() {
        return hasTarget() ? lastResult.getTa() : 0;
    }

    public double getTrigDistance() { // Trig Distance
        if (!hasTarget()) return lastKnownDistance;

        double angleToTargetRad = Math.toRadians(Constants.LIMELIGHT.MOUNT_ANGLE_DEGREES + getTy());
        double heightDiff = Constants.LIMELIGHT.TARGET_HEIGHT_IN - Constants.LIMELIGHT.MOUNT_HEIGHT_IN;

        return heightDiff / Math.tan(angleToTargetRad);
    }
    public double getAreaDistance() { // TA Regr
        if (!hasTarget()) return lastKnownDistance;
        return (Constants.LIMELIGHT.AREA_COEFF * Math.pow(getTa(), Constants.LIMELIGHT.AREA_EXPONENT))
                + Constants.LIMELIGHT.AREA_OFFSET;
    }

    public void setPipeline(int index) {
        limelight.pipelineSwitch(index);
    }
    public Pose3D getMegaTagPose() {
        if (hasTarget()) {
            return lastResult.getBotpose_MT2();
        }
        return null;
    }
    public void updateHeading(double yawDegrees) {
        limelight.updateRobotOrientation(yawDegrees);
    }

    public void stop() {
        limelight.stop();
    }
}