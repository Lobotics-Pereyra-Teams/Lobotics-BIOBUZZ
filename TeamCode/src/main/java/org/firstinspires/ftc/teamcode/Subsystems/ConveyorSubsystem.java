package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.teamcode.Utilities.Constants;

public class ConveyorSubsystem extends SubsystemBase {
    private final CRServo m_conveyor;
    public ConveyorSubsystem(HardwareMap hardwareMap){
        m_conveyor = hardwareMap.get(CRServo.class, Constants.ConveyorConstants.servoName);
        m_conveyor.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void setPower(double power) {
        m_conveyor.setPower(power);
    }

    public void stop() {
        m_conveyor.setPower(0);
    }
}
