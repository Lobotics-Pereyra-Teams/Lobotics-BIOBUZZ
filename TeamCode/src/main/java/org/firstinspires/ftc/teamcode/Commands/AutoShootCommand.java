package org.firstinspires.ftc.teamcode.Commands;

import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.AutoSubsystem;
import org.firstinspires.ftc.teamcode.Utilities.Constants;

public class AutoShootCommand extends CommandBase {
    private final Follower follower;
    private Pose currentPose;
    private final Boolean isA;
    public AutoShootCommand(Follower follower, AutoSubsystem m_autoSubsystem, Boolean isA) {
        this.follower = follower;
        this.isA = isA;
        addRequirements(m_autoSubsystem);
    }

    @Override
    public void initialize() {
        Scheduler.reset();
        currentPose = follower.pose();

        if ((isA)) {
            if ((currentPose.x() < Constants.PosesConstants.pointToControlRX)) {
                if ((currentPose.y() < Constants.PosesConstants.pointToControlAY)) {
                    Scheduler.schedule(follow(follower, pathSafe(Constants.PosesConstants.controlPointRA)),
                            follow(follower, path(Constants.PosesConstants.pointToShootA)));
                } else {
                    Scheduler.schedule(follow(follower, path(Constants.PosesConstants.pointToShootA)));
                }
            } else {
                if ((currentPose.x() < Constants.PosesConstants.pointToControlBX)) {
                    Scheduler.schedule(follow(follower, path(Constants.PosesConstants.pointToShootA)));
                } else {
                    if ((currentPose.y() < Constants.PosesConstants.pointToControlAY)) {
                        Scheduler.schedule(follow(follower, pathSafe(Constants.PosesConstants.controlPointBA)),
                                follow(follower, path(Constants.PosesConstants.pointToShootA)));
                    } else {
                        Scheduler.schedule(follow(follower, path(Constants.PosesConstants.pointToShootA)));
                    }
                }
            }
        } else {
            if ((currentPose.x() < Constants.PosesConstants.pointToControlRX)) {
                if ((currentPose.y() > Constants.PosesConstants.pointToControlBY)) {
                    Scheduler.schedule(follow(follower, pathSafe(Constants.PosesConstants.controlPointRB)),
                            follow(follower, path(Constants.PosesConstants.pointToShootB)));
                } else {
                    Scheduler.schedule(follow(follower, path(Constants.PosesConstants.pointToShootB)));
                }
            } else {
                if ((currentPose.x() < Constants.PosesConstants.pointToControlBX)) {
                    Scheduler.schedule(follow(follower, path(Constants.PosesConstants.pointToShootB)));
                } else {
                    if ((currentPose.y() > Constants.PosesConstants.pointToControlBY)) {
                        Scheduler.schedule(follow(follower, pathSafe(Constants.PosesConstants.controlPointBB)),
                                follow(follower, path(Constants.PosesConstants.pointToShootB)));
                    } else {
                        Scheduler.schedule(follow(follower, path(Constants.PosesConstants.pointToShootB)));
                    }
                }
            }
        }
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
        return Paths.line(currentPose, desiredPose).linear(currentPose, desiredPose);
    }

    private Path pathSafe(Pose pointControl) {
        return Paths.line(currentPose, pointControl).linear(currentPose, pointControl);
    }
}
