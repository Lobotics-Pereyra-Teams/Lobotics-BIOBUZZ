package org.firstinspires.ftc.teamcode.Autons.Auto3;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;
import static org.firstinspires.ftc.teamcode.Subsystems.AutoSubsystem.currentPose;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.Commands.FollowPathCommand;
import org.firstinspires.ftc.teamcode.Commands.IntakeCommand;
import org.firstinspires.ftc.teamcode.Commands.ShootCommand;
import org.firstinspires.ftc.teamcode.Utilities.AllianceSelector;
import org.firstinspires.ftc.teamcode.Utilities.Constants;
import org.firstinspires.ftc.teamcode.Utilities.GlobalOpMode;

public class Auto3 extends GlobalOpMode {

    private final PoseFactory p = PoseFactory.degrees();
    Command autoCommands;


    public Auto3(AllianceSelector allianceSelector) {
        super(allianceSelector, true);
    }

    @Override
    public void initialize() {
        follower.setPose(Constants.PosesConstants.initialPoseMirrorY);

        autoCommands = new SequentialCommandGroup(
                new FollowPathCommand(follower, autoSubsystem, ReadyToShoot1()),
                new FollowPathCommand(follower, autoSubsystem, GoToShoot1()),
                new WaitCommand(7000),
                new ShootCommand(shooterSubsystem).withTimeout(7000),
                new FollowPathCommand(follower, autoSubsystem, IntakeFlower()),
                new IntakeCommand(intakeSubsystem, true).withTimeout(5000),
                new FollowPathCommand(follower, autoSubsystem, ReadyToShoot1()),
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

    Pose parkPose = p.of(11.5, 120.0, 0);
    Pose controlPointRTS1 = p.of(30.5, 116.0, 270);
    Pose readyForShootA = p.of(57.5, 120,270);
    Pose controlPointToFlower = p.of(58.9, 116.0, 270);
    Pose takeFlower = p.of(41.5, 127.0, 270);
    Pose controlPointToPark = p.of(62.5, 113.5, 315);

    private Path GoToShoot1() {
        return  line(currentPose, Constants.PosesConstants.pointToShootA)
                .linear(currentPose, Constants.PosesConstants.pointToShootA);
    }

    private Path ReadyToShoot1() {
        return  curve(currentPose, controlPointRTS1, readyForShootA)
                .linear(currentPose, readyForShootA);
    }

    private Path IntakeFlower() {
        return curve(currentPose, controlPointToFlower, takeFlower)
                .linear(currentPose, takeFlower);
    }

    private Path park() {
        return  curve(currentPose, controlPointToPark, parkPose).linear(currentPose, parkPose);
    }

}
