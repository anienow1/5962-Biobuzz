package org.firstinspires.ftc.teamcode.nordicStorm.subsystems;


import static org.firstinspires.ftc.teamcode.nordicStorm.NordicConstants.PollenShooterMotorName;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {
    private final DcMotorEx shooter;


    public Shooter(HardwareMap hardwaremap){
        shooter = hardwaremap.get(DcMotorEx.class, PollenShooterMotorName);

    }

    public void shoot_power(double power) {
        shooter.setPower(power);
    }
    public void shoot_stop(){
        shooter.setPower(0);

    }
}
