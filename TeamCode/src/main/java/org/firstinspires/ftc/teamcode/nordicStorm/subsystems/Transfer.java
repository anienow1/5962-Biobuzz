package org.firstinspires.ftc.teamcode.nordicStorm.subsystems;

import static com.pedropathing.ivy.commands.Commands.infinite;
import static com.pedropathing.ivy.commands.Commands.instant;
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

    public Command up() {
        return instant(() -> speed = .8).requiring(mover);
    }

    public Command down() {
        return instant(() -> speed = -.8).requiring(mover);
    }

    public Command stop() {
        return instant(() -> speed = 0).requiring(mover);
    }

    public Command periodic() {
        return infinite(() -> {
            mover.setPower(speed);
        });
    }
}