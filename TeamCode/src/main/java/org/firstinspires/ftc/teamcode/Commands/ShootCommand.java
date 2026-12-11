package org.firstinspires.ftc.teamcode.Commands;

import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.ShooterSubsystem;
import org.firstinspires.ftc.teamcode.Utilities.Constants;

public class ShootCommand extends CommandBase {

    private final ShooterSubsystem shooterSubsystem;
    private final ElapsedTime timer = new ElapsedTime();
    public ShootCommand(ShooterSubsystem shooterSubsystem){
        this.shooterSubsystem = shooterSubsystem;
        addRequirements(shooterSubsystem);
    }

    @Override
    public void initialize() {
        timer.reset();
    }

    @Override
    public void execute() {
        shooterSubsystem.runShooter();
        if (shooterSubsystem.getVelocity() >= Constants.ShooterConstants.shootTicksPerSecond && timer.seconds() >= Constants.ShooterConstants.timeToConveyor) {
            shooterSubsystem.runConveyor();
        }
    }

    @Override
    public void end(boolean interruptible) {
        shooterSubsystem.stopShooter();
        shooterSubsystem.stopConveyor();
    }
}
