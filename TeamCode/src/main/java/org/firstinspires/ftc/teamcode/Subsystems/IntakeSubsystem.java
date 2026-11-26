package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.teamcode.Utilities.Constants;

public class IntakeSubsystem extends SubsystemBase {
    private final DcMotorEx m_Intake;
    private final CRServo m_leftFlower;
    private final CRServo m_rightFlower;
    public IntakeSubsystem(HardwareMap hardwareMap){
        m_Intake = hardwareMap.get(DcMotorEx.class, Constants.IntakeConstants.motorName);
        m_rightFlower = hardwareMap.get(CRServo.class, Constants.IntakeConstants.rightFlowerName);
        m_leftFlower = hardwareMap.get(CRServo.class, Constants.IntakeConstants.leftFlowerName);
        m_Intake.setDirection(DcMotorSimple.Direction.FORWARD);
        m_Intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        m_Intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        m_rightFlower.setDirection(DcMotorSimple.Direction.FORWARD);
        m_leftFlower.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void runIntake(double power) {
        m_Intake.setPower(power);
        m_rightFlower.setPower(power);
        m_leftFlower.setPower(power);
    }

    public void stop() {
        m_Intake.setPower(0);
        m_rightFlower.setPower(0);
        m_leftFlower.setPower(0);
    }

    @Override
    public void periodic() {
        //set periodic
    }
}
