package org.firstinspires.ftc.teamcode.Commands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.ShooterSubsystem;
import org.firstinspires.ftc.teamcode.Utilities.Constants;

public class FlywheelReposeCommand extends CommandBase {
    private final ShooterSubsystem shooterSubsystem;
    public FlywheelReposeCommand(ShooterSubsystem shooterSubsystem){
        this.shooterSubsystem = shooterSubsystem;
        addRequirements(shooterSubsystem);
    }

    @Override
    public void execute() {
        shooterSubsystem.runVelocity(Constants.ShooterConstants.reposeTicksPerSecond);
    }
}
