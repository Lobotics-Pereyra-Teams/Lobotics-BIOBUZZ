package org.firstinspires.ftc.teamcode.Commands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Utilities.Constants;

public class IntakeCommand extends CommandBase {
    private final IntakeSubsystem intakeSubsystem;
    private final Boolean isIntake;
    public IntakeCommand(IntakeSubsystem intakeSubsystem, Boolean isIntake) {
        this.intakeSubsystem = intakeSubsystem;
        this.isIntake = isIntake;
        addRequirements(intakeSubsystem);
    }

    @Override
    public void execute(){
        if (isIntake) {
            intakeSubsystem.runIntake(Constants.IntakeConstants.power);
        } else {
            intakeSubsystem.runIntake(-Constants.IntakeConstants.power);
        }

    }

    @Override
    public void end(boolean interruptible) {
        intakeSubsystem.stop();
    }
}
