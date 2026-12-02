package org.firstinspires.ftc.teamcode.Autons.Auto2;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;
import static org.firstinspires.ftc.teamcode.Subsystems.AutoSubsystem.currentPose;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;

import org.firstinspires.ftc.teamcode.Commands.FollowPathCommand;
import org.firstinspires.ftc.teamcode.Commands.IntakeCommand;
import org.firstinspires.ftc.teamcode.Commands.ShootCommand;
import org.firstinspires.ftc.teamcode.Utilities.AllianceSelector;
import org.firstinspires.ftc.teamcode.Utilities.Constants;
import org.firstinspires.ftc.teamcode.Utilities.GlobalOpMode;

public class Auto2 extends GlobalOpMode {

    private final PoseFactory p = PoseFactory.degrees();
    Command autoCommands;


    public Auto2(AllianceSelector allianceSelector) {
        super(allianceSelector, true);
    }

    @Override
    public void initialize() {
        follower.setPose(Constants.PosesConstants.initialPose);

        autoCommands = new SequentialCommandGroup(
                new FollowPathCommand(follower, autoSubsystem, GoToShoot1()),
                new ShootCommand(shooterSubsystem).withTimeout(7000),
                new FollowPathCommand(follower, autoSubsystem, GoToIntake()),
                new ParallelCommandGroup(
                        new FollowPathCommand(follower, autoSubsystem, Intake()),
                        new IntakeCommand(intakeSubsystem).withTimeout(4000)
                ),
                new FollowPathCommand(follower, autoSubsystem, GoToShoot2()),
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
    Pose controlPointPark = p.of(37,90, 0);
    Pose readyForIntake = p.of(10.0, 15.5, 90);
    Pose intake = p.of(10.0, 12.0, 90);
    Pose parkPoint = p.of(11.5, 94, 0);
    Pose controlPoint2 = p.of(25.5, 110.0, 0);

    private Path GoToShoot1() {
        return curve(Constants.PosesConstants.initialPose, controlPoint, Constants.PosesConstants.pointToShootB)
                .linear(Constants.PosesConstants.initialPose, Constants.PosesConstants.pointToShootB);
    }

    private Path GoToIntake() {
        return curve(Constants.PosesConstants.pointToShootB, controlPoint, readyForIntake).linear(Constants.PosesConstants.pointToShootB, readyForIntake);
    }

    private Path Intake() {
        return  line(readyForIntake, intake).linear(readyForIntake, intake).with(org.firstinspires.ftc.teamcode.pedro.Constants.foresightConfig.maxPathSpeed.at(0.4));
    }

    private Path GoToShoot2() {
        return curve(intake, controlPoint2, Constants.PosesConstants.pointToShootA).linear(intake, Constants.PosesConstants.pointToShootA).with(org.firstinspires.ftc.teamcode.pedro.Constants.foresightConfig.maxPathSpeed.at(1.0));
    }

    private Path park() {
        return  curve(Constants.PosesConstants.pointToShootA, controlPointPark, parkPoint).linear(Constants.PosesConstants.pointToShootB, parkPoint);
    }

}
