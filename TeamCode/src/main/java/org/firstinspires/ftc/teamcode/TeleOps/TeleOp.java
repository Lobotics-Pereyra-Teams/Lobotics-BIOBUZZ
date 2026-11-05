package org.firstinspires.ftc.teamcode.TeleOps;

import org.firstinspires.ftc.teamcode.Commands.ConveyorCommand;
import org.firstinspires.ftc.teamcode.Commands.DriveCommand;
import org.firstinspires.ftc.teamcode.Commands.FlywheelReposeCommand;
import org.firstinspires.ftc.teamcode.Commands.IntakeCommands;
import org.firstinspires.ftc.teamcode.Commands.ShootCommand;
import org.firstinspires.ftc.teamcode.Utilities.AllianceSelector;
import org.firstinspires.ftc.teamcode.Utilities.Constants;
import org.firstinspires.ftc.teamcode.Utilities.GlobalOpMode;
import static org.firstinspires.ftc.teamcode.Subsystems.AutoSubsystem.currentPose;

import android.widget.Button;

import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import java.util.function.BooleanSupplier;

public class TeleOp extends GlobalOpMode {
    private AllianceSelector alliance;
    private GamepadEx gamepad;
    public TeleOp(AllianceSelector alliance) {
        super(alliance, false);
    }

    @Override
    public void initialize() {
        gamepad = new GamepadEx(gamepad1);
        Trigger shoot = new Trigger(()-> gamepad1.right_trigger>=0.3);
        Trigger intake = new Trigger(()-> gamepad1.left_trigger>=0.3);

        follower.setPose(currentPose);
        CommandScheduler.getInstance().setDefaultCommand(autoSubsystem, new DriveCommand(autoSubsystem, gamepad1));

        shoot.whenActive(new ParallelCommandGroup(
                new ShootCommand(shooterSubsystem),
                new SequentialCommandGroup(
                        new WaitCommand(Constants.ConveyorConstants.waitMs),
                        new ConveyorCommand(conveyorSubsystem)
                )));
        shoot.whenInactive(new FlywheelReposeCommand(shooterSubsystem));
        intake.whenActive(new IntakeCommands(intakeSubsystem));
    }

    @Override
    public void run() {
        currentPose = follower.pose();
    }
}
