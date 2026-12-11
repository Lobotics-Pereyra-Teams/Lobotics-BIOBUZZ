package org.firstinspires.ftc.teamcode.Autons.Auto4;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Utilities.AllianceSelector;

@Autonomous
public class Auto4Any extends Auto4 {
    public Auto4Any() {
        super(AllianceSelector.ANY);
    }
}
