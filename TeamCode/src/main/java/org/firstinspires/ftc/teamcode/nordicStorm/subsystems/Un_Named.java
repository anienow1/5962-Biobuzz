package org.firstinspires.ftc.teamcode.nordicStorm.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.nordicStorm.NordicConstants;

public class Un_Named {
    private final Turret turret;
    private final Intake intake  ;
    private final Shooter shooter;
    private final Transfer mover;
    public Un_Named(HardwareMap hardwaremap, NordicConstants.AllianceColor RED, Turret turret){
        intake=new Intake(hardwaremap);
        shooter=new Shooter(hardwaremap);
        mover=new Transfer(hardwaremap);
        this.turret = turret;
    }
    public void con() {
 turret.periodic();
    }
    public void front(){
        intake.in();
    }
    public void back(){
        intake.out();
    }
    public void stop(){
        intake.stop();
    }
    public void shoot(double power){
        shooter.shoot_power(power);
    }
    public void stop_shooter(){
        shooter.shoot_stop();
    }
    public void front_up(){
        mover.up();
    }
    public void back_up(){
        mover.down();
    }
    public void mover_stop(){
        mover.mover_stop();
    }
}
