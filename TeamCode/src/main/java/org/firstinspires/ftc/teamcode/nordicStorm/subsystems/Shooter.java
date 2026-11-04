package org.firstinspires.ftc.teamcode.nordicStorm.subsystems;


import static org.firstinspires.ftc.teamcode.nordicStorm.NordicConstants.ShooterMotorName;
import static org.firstinspires.ftc.teamcode.nordicStorm.NordicConstants.ShooterMotorName2;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {
    private final DcMotorEx shooter;
    private final DcMotorEx shooter2;

    public Shooter(HardwareMap hardwaremap){
        shooter = hardwaremap.get(DcMotorEx.class,ShooterMotorName);
        shooter2 = hardwaremap.get(DcMotorEx.class,ShooterMotorName2);
    }

    public void shoot_power(double power) {
        shooter.setPower(power);
        shooter2.setPower(power);
    }
    public void shoot_stop(){
        shooter.setPower(0);
        shooter2.setPower(0);
    }
}
