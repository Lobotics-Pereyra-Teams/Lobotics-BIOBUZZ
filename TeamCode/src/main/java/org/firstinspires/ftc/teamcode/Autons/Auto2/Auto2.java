package org.firstinspires.ftc.teamcode.Autons.Auto2;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;
import static org.firstinspires.ftc.teamcode.Subsystems.AutoSubsystem.currentPose;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.ParallelRaceGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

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
                new ShootCommand(shooterSubsystem).withTimeout(3500),
                new FollowPathCommand(follower, autoSubsystem, GoToIntake()),
                new ParallelCommandGroup(
                        new SequentialCommandGroup(
                                new FollowPathCommand(follower, autoSubsystem, Intake()),
                                new WaitCommand(1000),
                                new FollowPathCommand(follower, autoSubsystem, IntakeMove()),
                                new FollowPathCommand(follower, autoSubsystem, IntakeMove2()),
                                new WaitCommand(1000),
                                new FollowPathCommand(follower, autoSubsystem, IntakeMove()),
                                new FollowPathCommand(follower, autoSubsystem, IntakeMove2()),
                                new WaitCommand(500)
                        ),
                        new IntakeCommand(intakeSubsystem, true).withTimeout(7000)
                ),
                new FollowPathCommand(follower, autoSubsystem, ReadyToTravel()),
                new ParallelRaceGroup(
                        new FollowPathCommand(follower, autoSubsystem, ReadyToShoot2()),
                        new IntakeCommand(intakeSubsystem, false)
                ),
                new FollowPathCommand(follower, autoSubsystem, GoToShoot2()),
                new ParallelCommandGroup(
                        new ShootCommand(shooterSubsystem).withTimeout(3500),
                        new IntakeCommand(intakeSubsystem, true).withTimeout(3500)
                ),
                new FollowPathCommand(follower, autoSubsystem, ReadyToPark()),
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

    Pose controlPoint = p.of(26,20, 45);
    Pose controlPointPark = p.of(37,100, 270);
    Pose readyForIntake = p.of(25.5, 9.5, 0);
    Pose intake1 = p.of(11.5, 9.3, 0);
    Pose intake2 = p.of(14, 9.3, 0);
    Pose intake3 = p.of(9.6, 9.3, 0);
    Pose parkPoint = p.of(11.5, 94, 270);
    Pose readyToTravelPose = p.of(26, 20, 270);
    Pose controlPoint2 = p.of(25.5, 110.0, 0);
    Pose readyForShootA = p.of(57.5, 120,270);
    Pose intakeFlower = p.of(53.1, 130.0, 270);
    Pose intakeFlower2 = p.of(53.31, 130.01, 265);

    private Path GoToShoot1() {
        return line(Constants.PosesConstants.initialPose, Constants.PosesConstants.pointToShootB)
                .linear(Constants.PosesConstants.initialPose, Constants.PosesConstants.pointToShootB);
    }

    private Path ReadyToFlower() {
        return line(currentPose, readyForShootA).linear(currentPose, readyForShootA);
    }

    private Path FlowerMove() {
        return line(intakeFlower, intakeFlower2).linear(intakeFlower, intakeFlower2);
    }

    private Path CollectFromFlower() {
        return line(currentPose, intakeFlower).linear(currentPose, intakeFlower).with(org.firstinspires.ftc.teamcode.pedro.Constants.foresightConfig.maxPathSpeed.at(1.0));
    }

    private Path IntakeMove() {
        return line(currentPose, intake2).linear(currentPose, intake2);
    }

    private Path IntakeMove2() {
        return line(intake2, intake3).linear(intake2, intake3);
    }

    private Path GoToIntake() {
        return curve(Constants.PosesConstants.pointToShootB, controlPoint, readyForIntake).linear(Constants.PosesConstants.pointToShootB, readyForIntake);
    }

    private Path Intake() {
        return  line(readyForIntake, intake1).linear(readyForIntake, intake1).with(org.firstinspires.ftc.teamcode.pedro.Constants.foresightConfig.maxPathSpeed.at(0.2));
    }

    private Path ReadyToShoot2() {
        return curve(readyToTravelPose, controlPoint2, readyForShootA).linear(readyToTravelPose, readyForShootA).with(org.firstinspires.ftc.teamcode.pedro.Constants.foresightConfig.maxPathSpeed.at(1.0));
    }

    private Path GoToShoot2() {
        return line(readyForShootA, Constants.PosesConstants.pointToShootA).linear(readyForShootA, Constants.PosesConstants.pointToShootA);
    }

    private Path ReadyToPark() {
        return curve(currentPose,controlPointPark,  parkPoint).linear(currentPose, parkPoint);
    }

    private Path ReadyToTravel() {
        return line(intake3, readyToTravelPose).linear(intake3, readyToTravelPose);
    }
    private Path park() {
        return  curve(Constants.PosesConstants.pointToShootA, controlPointPark, parkPoint).linear(Constants.PosesConstants.pointToShootB, parkPoint);
    }

}
