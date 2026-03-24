package org.firstinspires.ftc.teamcode.lib.actions.lib;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;

import org.firstinspires.ftc.teamcode.lib.actions.Action;

public class PedroDriveAction implements Action {
    private final Follower follower;
    private final Pose targetPose;
    private final boolean holdEnd;

    public PedroDriveAction(Follower follower, Pose targetPose, boolean holdEnd) {
        this.follower = follower;
        this.targetPose = targetPose;
        this.holdEnd = holdEnd;
    }

    @Override
    public void start() {
        follower.followPath(
                follower.pathBuilder()
                        .addPath(new BezierLine(follower::getPose, targetPose))
                        .setLinearHeadingInterpolation(follower.getPose().getHeading(), targetPose.getHeading())
                        .build(),
                holdEnd
        );
    }

    @Override
    public boolean update() {
        return !follower.isBusy();
    }
}