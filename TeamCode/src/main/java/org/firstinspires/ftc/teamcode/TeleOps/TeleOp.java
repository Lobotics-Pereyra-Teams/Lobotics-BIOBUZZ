package org.firstinspires.ftc.teamcode.TeleOps;

import org.firstinspires.ftc.teamcode.Commands.AutoShootCommand;
import org.firstinspires.ftc.teamcode.Commands.DriveCommand;
import org.firstinspires.ftc.teamcode.Commands.GoToShootCommand;
import org.firstinspires.ftc.teamcode.Commands.IntakeCommand;
import org.firstinspires.ftc.teamcode.Commands.ShootCommand;
import org.firstinspires.ftc.teamcode.Utilities.AllianceSelector;
import org.firstinspires.ftc.teamcode.Utilities.Constants;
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
        //currentPose = Constants.PosesConstants.initialPose;

        follower.setPose(currentPose);
        gamepad = new GamepadEx(gamepad1);
        Trigger autoShoot = new Trigger(()-> gamepad1.right_trigger>=0.3);
        Trigger intake = new Trigger(()-> gamepad1.left_trigger>=0.3);
        Button manualShoot = new GamepadButton(gamepad, GamepadKeys.Button.RIGHT_BUMPER);
        Button shootLeft = new GamepadButton(gamepad, GamepadKeys.Button.X);
        Button shootRight = new GamepadButton(gamepad, GamepadKeys.Button.B);
        Button intakeOut = new GamepadButton(gamepad, GamepadKeys.Button.DPAD_DOWN);
        Button autoShootAltern = new GamepadButton(gamepad, GamepadKeys.Button.Y);

        CommandScheduler.getInstance().setDefaultCommand(autoSubsystem, new DriveCommand(autoSubsystem, gamepad1));

        manualShoot.whileActiveOnce(new ShootCommand(shooterSubsystem));

        intake.whileActiveOnce(new IntakeCommand(intakeSubsystem, true));

        intakeOut.whileActiveOnce(new IntakeCommand(intakeSubsystem, false));

        autoShoot.whileActiveContinuous(new SequentialCommandGroup(
                new GoToShootCommand(follower, autoSubsystem, false),
                new ShootCommand(shooterSubsystem)
        ));

        autoShootAltern.whileActiveOnce(new SequentialCommandGroup(
                new GoToShootCommand(follower, autoSubsystem, true),
                new ShootCommand(shooterSubsystem)
        ));

        shootLeft.whileActiveContinuous(
                new SequentialCommandGroup(
                        new AutoShootCommand(follower, autoSubsystem, true),
                        new ShootCommand(shooterSubsystem)
                )
        );

        shootRight.whileActiveContinuous(
                new SequentialCommandGroup(
                        new AutoShootCommand(follower, autoSubsystem, false),
                        new ShootCommand(shooterSubsystem)
                )
        );
    }

    @Override
    public void run() {
        currentPose = follower.pose();
    }
}
