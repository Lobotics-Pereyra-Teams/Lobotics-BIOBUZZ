package org.firstinspires.ftc.teamcode.Commands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Utilities.Constants;

public class IntakeCommands extends CommandBase {
    private final IntakeSubsystem intakeSubsystem;
    public IntakeCommands(IntakeSubsystem intakeSubsystem) {
        this.intakeSubsystem = intakeSubsystem;
        addRequirements(intakeSubsystem);
    }

    @Override
    public void execute(){
        intakeSubsystem.runIntake(Constants.IntakeConstants.power);
    }

    @Override
    public void end(boolean interruptible) {
        intakeSubsystem.stop();
    }
}
