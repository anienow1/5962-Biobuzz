package org.firstinspires.ftc.teamcode.nordicStorm.subsystems;

import static org.firstinspires.ftc.teamcode.nordicStorm.NordicConstants.MoverMotorName;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Transfer {
    private final DcMotorEx mover;

    Transfer(HardwareMap hardwaremap) {
        mover = hardwaremap.get(DcMotorEx.class, MoverMotorName);
    }

    public void up() {
        mover.setPower(.8);
    }

    public void down() {
        mover.setPower(-.8);
    }

    public void mover_stop() {
        mover.setPower(0);
    }
}