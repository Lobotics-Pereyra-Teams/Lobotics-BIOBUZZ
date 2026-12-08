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
                new ShootCommand(shooterSubsystem).withTimeout(5500),
                new FollowPathCommand(follower, autoSubsystem, GoToIntake()),
                new ParallelCommandGroup(
                        new SequentialCommandGroup(
                                new FollowPathCommand(follower, autoSubsystem, Intake()),
                                new WaitCommand(1500),
                                new FollowPathCommand(follower, autoSubsystem, IntakeMove()),
                                new FollowPathCommand(follower, autoSubsystem, IntakeMove2())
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
                        new ShootCommand(shooterSubsystem).withTimeout(5500),
                        new IntakeCommand(intakeSubsystem, true).withTimeout(4500)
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

    Pose controlPoint = p.of(26,40, 45);
    Pose controlPointPark = p.of(37,100, 270);
    Pose readyForIntake = p.of(25.5, 9.5, 0);
    Pose intake = p.of(9.5, 10.0, 0);
    Pose intake2 = p.of(14, 10.0, 0);
    Pose parkPoint = p.of(11.5, 94, 270);
    Pose readyToTravelPose = p.of(26, 20, 270);
    Pose controlPoint2 = p.of(25.5, 110.0, 0);
    Pose readyForShootA = p.of(57.5, 120,270);

    private Path GoToShoot1() {
        return line(Constants.PosesConstants.initialPose, Constants.PosesConstants.pointToShootB)
                .linear(Constants.PosesConstants.initialPose, Constants.PosesConstants.pointToShootB);
    }

    private Path IntakeMove() {
        return line(intake, intake2).linear(intake, intake2);
    }

    private Path IntakeMove2() {
        return line(intake2, intake).linear(intake2, intake);
    }

    private Path GoToIntake() {
        return line(Constants.PosesConstants.pointToShootB, readyForIntake).linear(Constants.PosesConstants.pointToShootB, readyForIntake);
    }

    private Path Intake() {
        return  line(readyForIntake, intake).linear(readyForIntake, intake).with(org.firstinspires.ftc.teamcode.pedro.Constants.foresightConfig.maxPathSpeed.at(0.1));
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
        return line(intake, readyToTravelPose).linear(intake, readyToTravelPose);
    }
    private Path park() {
        return  curve(Constants.PosesConstants.pointToShootA, controlPointPark, parkPoint).linear(Constants.PosesConstants.pointToShootB, parkPoint);
    }

}
