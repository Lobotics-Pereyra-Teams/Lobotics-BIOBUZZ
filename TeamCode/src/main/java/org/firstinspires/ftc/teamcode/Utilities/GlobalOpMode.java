package org.firstinspires.ftc.teamcode.Utilities;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.Subsystem;

import org.firstinspires.ftc.teamcode.Subsystems.AutoSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.ShooterSubsystem;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public abstract class GlobalOpMode extends OpMode {
    public Follower follower;
    boolean isAuto;
    public final AllianceSelector currentAlliance;

    public AutoSubsystem autoSubsystem;
    public ShooterSubsystem shooterSubsystem;
    public IntakeSubsystem intakeSubsystem;
    public GlobalOpMode(AllianceSelector allianceSelector, boolean isAuto) {
        this.currentAlliance = allianceSelector;
        this.isAuto = isAuto;
    }

    public void schedule(Command... commands){
        CommandScheduler.getInstance().schedule(commands);
    }

    public void register(Subsystem... subsystems) {
        CommandScheduler.getInstance().registerSubsystem(subsystems);
    }

    public void reset() {
        CommandScheduler.getInstance().reset();
    }

    public void run() {}

    public Pose initPose() {
        PoseFactory p = PoseFactory.degrees();
        return p.of(
                org.firstinspires.ftc.teamcode.Utilities.Constants.PosesConstants.initialPose.getX(),
                org.firstinspires.ftc.teamcode.Utilities.Constants.PosesConstants.initialPose.getY(),
                org.firstinspires.ftc.teamcode.Utilities.Constants.PosesConstants.initialPose.getHeading()
        );
    }

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        register(autoSubsystem = new AutoSubsystem(follower, currentAlliance, telemetry),
                shooterSubsystem = new ShooterSubsystem(hardwareMap),
                intakeSubsystem = new IntakeSubsystem(hardwareMap));
        follower.setPose(initPose());
        follower.update();
        initialize();
    }

    @Override
    public void init_loop() {
        if (isAuto) {
            CommandScheduler.getInstance().run();
        }
    }

    @Override
    public void loop() {
        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Follower Mode", follower.mode());
        telemetry.addData("Shooter Velocity", shooterSubsystem.getVelocity());
        telemetry.update();

        CommandScheduler.getInstance().run();
        run();
        follower.update();
        telemetry.update();
    }

    public abstract void initialize();
}
