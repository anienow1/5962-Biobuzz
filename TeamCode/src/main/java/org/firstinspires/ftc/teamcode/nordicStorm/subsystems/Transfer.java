package org.firstinspires.ftc.teamcode.nordicStorm.subsystems;

import static com.pedropathing.ivy.commands.Commands.infinite;
import static org.firstinspires.ftc.teamcode.nordicStorm.NordicConstants.MoverMotorName;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Transfer {
    private double speed = 0;
    private final DcMotorEx mover;

    Transfer(HardwareMap hardwaremap) {
        mover = hardwaremap.get(DcMotorEx.class, MoverMotorName);
    }

    public void up() {
        speed = .8;
    }

    public void down() {
        speed = -.8;
    }

    public void mover_stop() {
        speed = 0;
    }

    public Command periodic() {
        return infinite(() -> {
            mover.setPower(speed);
        });
    }
}