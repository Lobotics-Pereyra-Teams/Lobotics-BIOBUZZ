package org.firstinspires.ftc.teamcode.Commands;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.seattlesolvers.solverslib.command.CommandBase;
import static com.pedropathing.api.Paths.*;
import com.pedropathing.paths.Path;
import com.seattlesolvers.solverslib.geometry.Pose2d;

import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.Utilities.AllianceSelector;
import org.firstinspires.ftc.teamcode.Utilities.Constants;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import static com.pedropathing.ivy.Scheduler.schedule;

public class GoToPoseCommand extends CommandBase {
    private final Follower follower;
    private final AllianceSelector currentAlliance;
    private Pose currentPose;
    public GoToPoseCommand(Follower follower, AllianceSelector currentAlliance) {
        this.follower = follower;
        this.currentAlliance = currentAlliance;
    }

    @Override
    public void initialize() {
        currentPose = follower.pose();
        com.pedropathing.ivy.Scheduler.schedule(
                (currentPose.x() > Constants.PosesConstants.midField) ?
                        follow(follower,
                                (currentAlliance == AllianceSelector.RED) ?
                                        path(Constants.PosesConstants.pointToShootRedA) :
                                        path(Constants.PosesConstants.pointToShootBlueA))
                        :
                        follow(follower,
                                (currentAlliance == AllianceSelector.RED) ?
                                        path(Constants.PosesConstants.pointToShootRedB) :
                                        path(Constants.PosesConstants.pointToShootBlueB)));

    }

    @Override
    public void execute() {
        Scheduler.execute();
    }

    private Path path(Pose2d desiredPose) {
        PoseFactory p = PoseFactory.degrees();
        Pose target = p.of(desiredPose.getX(), desiredPose.getY(),desiredPose.getHeading());

        return line(currentPose, target).linear(currentPose, target);
    }

    @Override
    public boolean isFinished() {
        return !follower.isBusy();
    }

    @Override
    public void end(boolean interrupted) {
        if (interrupted) {
            follower.stop();
        }
    }
}
