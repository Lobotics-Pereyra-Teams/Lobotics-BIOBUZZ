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
import org.firstinspires.ftc.teamcode.Subsystems.AutoSubsystem;
import org.firstinspires.ftc.teamcode.Utilities.AllianceSelector;
import org.firstinspires.ftc.teamcode.Utilities.Constants;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import static com.pedropathing.ivy.Scheduler.schedule;

public class GoToPoseCommand extends CommandBase {
    private final Follower follower;
    private final AllianceSelector currentAlliance;
    private Pose currentPose;
    public GoToPoseCommand(Follower follower, AutoSubsystem m_autoSubsystem, AllianceSelector currentAlliance) {
        this.follower = follower;
        this.currentAlliance = currentAlliance;
        addRequirements(m_autoSubsystem);
    }

    @Override
    public void initialize() {
        currentPose = follower.pose();
        Pose2d desiredPose = (currentPose.x() > Constants.PosesConstants.midField)
                ? ((currentAlliance == AllianceSelector.RED)
                   ? Constants.PosesConstants.pointToShootRedA
                   : Constants.PosesConstants.pointToShootBlueA)
                : ((currentAlliance == AllianceSelector.RED)
                   ? Constants.PosesConstants.pointToShootRedB
                   : Constants.PosesConstants.pointToShootBlueB);

        follow(follower, path(desiredPose));
    }

    @Override
    public void execute() {
        follower.update();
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
    private Path path(Pose2d desiredPose) {
        PoseFactory p = PoseFactory.degrees();
        Pose target = p.of(desiredPose.getX(), desiredPose.getY(),desiredPose.getHeading());

        return line(currentPose, target).linear(currentPose, target);
    }
}
