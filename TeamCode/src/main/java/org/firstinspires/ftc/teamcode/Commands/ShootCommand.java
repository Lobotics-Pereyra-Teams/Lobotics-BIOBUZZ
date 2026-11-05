package org.firstinspires.ftc.teamcode.Commands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.ShooterSubsystem;
import org.firstinspires.ftc.teamcode.Utilities.Constants;

public class ShootCommand extends CommandBase {

    private final ShooterSubsystem shooterSubsystem;
    public ShootCommand(ShooterSubsystem shooterSubsystem){
        this.shooterSubsystem = shooterSubsystem;
        addRequirements(shooterSubsystem);
    }

    @Override
    public void execute() {
        shooterSubsystem.runVelocity(Constants.ShooterConstants.shootTicksPerSecond);
    }

    @Override
    public void end(boolean interruptible) {
        shooterSubsystem.stop();
    }
}
