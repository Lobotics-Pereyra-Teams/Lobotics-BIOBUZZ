package org.firstinspires.ftc.teamcode.Commands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.ConveyorSubsystem;
import org.firstinspires.ftc.teamcode.Utilities.Constants;

public class ConveyorCommand extends CommandBase {
    private final ConveyorSubsystem conveyorSubsystem;
    public ConveyorCommand(ConveyorSubsystem conveyorSubsystem) {
        this.conveyorSubsystem = conveyorSubsystem;
        addRequirements(conveyorSubsystem);
    }

    @Override
    public void execute() {
        conveyorSubsystem.setPower(Constants.ConveyorConstants.power);
    }

    @Override
    public void end(boolean interruptible) {
        conveyorSubsystem.stop();
    }
}
