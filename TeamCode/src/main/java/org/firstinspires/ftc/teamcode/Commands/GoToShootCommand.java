package org.firstinspires.ftc.teamcode.Commands;

import com.pedropathing.api.Paths;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.AutoSubsystem;
import org.firstinspires.ftc.teamcode.Utilities.AllianceSelector;
import org.firstinspires.ftc.teamcode.Utilities.Constants;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import static com.pedropathing.ivy.Scheduler.schedule;

public class GoToShootCommand extends CommandBase {
    private final Follower follower;
    private final Boolean isAlternative;
    private Pose currentPose;
    public GoToShootCommand(Follower follower, AutoSubsystem m_autoSubsystem, Boolean isAlternative) {
        this.follower = follower;
        this.isAlternative = isAlternative;
        addRequirements(m_autoSubsystem);
    }

    @Override
    public void initialize() {
        Scheduler.reset();
        currentPose = follower.pose();
        Pose desiredPose = (!isAlternative)
                ? (currentPose.y() > Constants.PosesConstants.midField)
                  ? Constants.PosesConstants.pointToShootA
                  : Constants.PosesConstants.pointToShootB
                :
                (currentPose.y() > Constants.PosesConstants.midField)
                ? Constants.PosesConstants.pointToShootAS
                : Constants.PosesConstants.pointToShootBS;

        Scheduler.schedule(follow(follower, path(desiredPose)));
    }

    @Override
    public void execute() {
        Scheduler.execute();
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
    private Path path(Pose desiredPose) {
        return Paths.line(currentPose, desiredPose).linear(currentPose, desiredPose).with(org.firstinspires.ftc.teamcode.pedro.Constants.foresightConfig.maxPathSpeed.at(1.0));
    }
}
