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
                new WaitCommand(10000),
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

    Pose parkPose = p.of(11.5, 118.0, 0);
    Pose controlPoint1 = p.of(36.0, 102.0, 315);

    private Path GoToShoot1() {
        return  curve(currentPose, controlPoint1, Constants.PosesConstants.pointToShootA)
                .linear(currentPose, Constants.PosesConstants.pointToShootA);
    }

    private Path park() {
        return  line(currentPose, parkPose).linear(currentPose, parkPose);
    }

}
