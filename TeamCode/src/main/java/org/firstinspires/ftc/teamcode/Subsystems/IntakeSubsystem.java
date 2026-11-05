package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.teamcode.Utilities.Constants;

public class IntakeSubsystem extends SubsystemBase {
    private final DcMotorEx m_Intake;
    public IntakeSubsystem(HardwareMap hardwareMap){
        m_Intake = hardwareMap.get(DcMotorEx.class, Constants.IntakeConstants.motorName);
        m_Intake.setDirection(DcMotorSimple.Direction.FORWARD);
        m_Intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        m_Intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }

    public void runIntake(double power) {
        m_Intake.setPower(power);
    }

    public void stop() {
        m_Intake.setPower(0);
    }
}
