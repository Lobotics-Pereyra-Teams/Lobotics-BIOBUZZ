package org.firstinspires.ftc.teamcode.TeleOps;

import org.firstinspires.ftc.teamcode.Commands.DriveCommand;
import org.firstinspires.ftc.teamcode.Commands.GoToPoseCommand;
import org.firstinspires.ftc.teamcode.Commands.IntakeCommand;
import org.firstinspires.ftc.teamcode.Commands.ShootCommand;
import org.firstinspires.ftc.teamcode.Utilities.AllianceSelector;
import org.firstinspires.ftc.teamcode.Utilities.GlobalOpMode;
import static org.firstinspires.ftc.teamcode.Subsystems.AutoSubsystem.currentPose;

import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.button.Button;
import com.seattlesolvers.solverslib.command.button.GamepadButton;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

public class TeleOp extends GlobalOpMode {
    private GamepadEx gamepad;
    public TeleOp(AllianceSelector alliance) {
        super(alliance, false);
    }

    @Override
    public void initialize() {
        gamepad = new GamepadEx(gamepad1);
        Trigger autoShoot = new Trigger(()-> gamepad1.right_trigger>=0.3);
        Trigger intake = new Trigger(()-> gamepad1.left_trigger>=0.3);
        Button manualShoot = new GamepadButton(gamepad, GamepadKeys.Button.RIGHT_BUMPER);

        follower.setPose(currentPose);
        CommandScheduler.getInstance().setDefaultCommand(autoSubsystem, new DriveCommand(autoSubsystem, gamepad1));

        autoShoot.whileActiveOnce(new SequentialCommandGroup(
                new GoToPoseCommand(follower,autoSubsystem, currentAlliance),
                new ShootCommand(shooterSubsystem)
        ));
        intake.whileActiveOnce(new IntakeCommand(intakeSubsystem));
        manualShoot.whileActiveOnce(new ShootCommand(shooterSubsystem));
        intake.whileActiveOnce(new IntakeCommand(intakeSubsystem));
    }

    @Override
    public void run() {
        currentPose = follower.pose();
    }
}
