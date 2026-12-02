package org.firstinspires.ftc.teamcode.Autons.Auto1;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;

import org.firstinspires.ftc.teamcode.Commands.FollowPathCommand;
import org.firstinspires.ftc.teamcode.Commands.ShootCommand;
import org.firstinspires.ftc.teamcode.Utilities.AllianceSelector;
import org.firstinspires.ftc.teamcode.Utilities.Constants;
import org.firstinspires.ftc.teamcode.Utilities.GlobalOpMode;

import static org.firstinspires.ftc.teamcode.Subsystems.AutoSubsystem.currentPose;

public class Auto1 extends GlobalOpMode {

    private final PoseFactory p = PoseFactory.degrees();
    Command autoCommands;


    public Auto1(AllianceSelector allianceSelector) {
        super(allianceSelector, true);
    }

    @Override
    public void initialize() {
        follower.setPose(Constants.PosesConstants.initialPose);

        autoCommands = new SequentialCommandGroup(
                new FollowPathCommand(follower, autoSubsystem, GoToShoot1()),
                new ShootCommand(shooterSubsystem).withTimeout(7000),
                new FollowPathCommand(follower, autoSubsystem, park())
        );
    }

    @Override
    public void start(){
        autoCommands.schedule();
    }

    @Override
    public void run() {
        currentPose = follower.pose();
    }

    Pose controlPoint = p.of(26,40, 45);
    Pose controlPointPark = p.of(17.5,15.0, 45);
    Pose parkPoint = p.of(11.5, 94, 0);

    private Path GoToShoot1() {
        return  curve(Constants.PosesConstants.initialPose, controlPoint, Constants.PosesConstants.pointToShootB)
                .linear(Constants.PosesConstants.initialPose, Constants.PosesConstants.pointToShootB);
    }

    private Path park() {
        return  curve(Constants.PosesConstants.pointToShootB, controlPointPark, parkPoint).linear(Constants.PosesConstants.pointToShootB, parkPoint);
    }

}
