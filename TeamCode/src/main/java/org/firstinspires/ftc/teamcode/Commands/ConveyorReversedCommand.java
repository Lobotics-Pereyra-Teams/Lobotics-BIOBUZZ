package org.firstinspires.ftc.teamcode.Commands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.ShooterSubsystem;

public class ConveyorReversedCommand extends CommandBase {
    private final ShooterSubsystem shooterSubsystem;
    public ConveyorReversedCommand(ShooterSubsystem shooterSubsystem) {
        this.shooterSubsystem = shooterSubsystem;
        addRequirements(shooterSubsystem);
    }

    @Override
    public void execute(){
        shooterSubsystem.reverseConveyor();
        shooterSubsystem.reverseShooter();
    }

    @Override
    public void end(boolean interruptible) {
        shooterSubsystem.stopConveyor();
        shooterSubsystem.stopShooter();
    }
}
