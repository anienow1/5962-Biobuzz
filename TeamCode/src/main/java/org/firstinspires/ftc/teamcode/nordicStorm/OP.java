package org.firstinspires.ftc.teamcode.nordicStorm;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.nordicStorm.subsystems.Un_Named;

public abstract class OP extends OpMode {
    protected Un_Named rob;

    @Override
    public void init() {
        rob = new Un_Named(this);
        Scheduler.reset();

        schedule(
                rob.intake.periodic(),
                rob.mover.periodic(),
                rob.turret.periodic(),
                rob.d_Train.periodic()
        );
    }

    @Override
    public void init_loop() {
        Scheduler.execute();
        rob.tele.update();
    }

    @Override
    public void loop() {
        Scheduler.execute();
        rob.tele.update();
    }
}

