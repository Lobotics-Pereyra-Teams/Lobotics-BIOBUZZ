package org.firstinspires.ftc.teamcode.Commands;

import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.ivy.pedro.PedroCommands;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.AutoSubsystem;
import org.firstinspires.ftc.teamcode.Utilities.AllianceSelector;
import org.firstinspires.ftc.teamcode.Utilities.Constants;

public class FollowPathCommand extends CommandBase {
    private final Follower follower;
    private final Path path;
    public FollowPathCommand(Follower follower, AutoSubsystem m_autoSubsystem, Path path) {
        this.follower = follower;
        this.path = path;
        addRequirements(m_autoSubsystem);
    }

    @Override
    public void initialize() {
        Scheduler.reset();
        Scheduler.schedule(follow(follower, path));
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
}
