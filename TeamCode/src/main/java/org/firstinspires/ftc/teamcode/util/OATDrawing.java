package org.firstinspires.ftc.teamcode.util;

import com.bylazar.field.FieldManager;
import com.bylazar.field.PanelsField;
import com.bylazar.field.Style;
import com.pedropathing.geometry.*;
import com.pedropathing.math.*;
import com.pedropathing.paths.*;

public class OATDrawing {
    public static final double ROBOT_RADIUS = 9;
    private static final FieldManager panelsField = PanelsField.INSTANCE.getField();

    private static final Style robotLook = new Style("", "#3F51B5", 0.75);

    private static final Style goalLook = new Style("", "#F44336", 0.9);

    private static final Style vectorLook = new Style("", "#4CAF50", 0.8);

    private static final Style visionLook = new Style("", "#FFD700", 0.9);

    public static void init() {
        panelsField.setOffsets(PanelsField.INSTANCE.getPresets().getPEDRO_PATHING());
    }
    public static void drawOATState(Pose robotPose, Pose goalPose, boolean hasVisionLock) {
        if (robotPose == null || goalPose == null) return;

        drawRobot(robotPose, robotLook);

        panelsField.setStyle(goalLook);
        panelsField.moveCursor(goalPose.getX(), goalPose.getY());
        panelsField.circle(4);

        panelsField.setStyle(hasVisionLock ? visionLook : vectorLook);
        panelsField.moveCursor(robotPose.getX(), robotPose.getY());
        panelsField.line(goalPose.getX(), goalPose.getY());

        panelsField.update();
    }

    private static void drawRobot(Pose pose, Style style) {
        if (pose == null || Double.isNaN(pose.getX()) || Double.isNaN(pose.getY()) || Double.isNaN(pose.getHeading())) {
            return;
        }

        panelsField.setStyle(style);
        panelsField.moveCursor(pose.getX(), pose.getY());
        panelsField.circle(ROBOT_RADIUS);

        Vector v = pose.getHeadingAsUnitVector();
        v.setMagnitude(v.getMagnitude() * ROBOT_RADIUS);
        double x2 = pose.getX() + v.getXComponent();
        double y2 = pose.getY() + v.getYComponent();

        panelsField.moveCursor(pose.getX(), pose.getY());
        panelsField.line(x2, y2);
    }
}