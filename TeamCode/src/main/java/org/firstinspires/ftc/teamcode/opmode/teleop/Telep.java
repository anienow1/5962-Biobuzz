package org.firstinspires.ftc.teamcode.opmode.teleop;

import com.pedropathing.api.PoseFactory;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.nordicStorm.OP;

@TeleOp(name = "Telop")
public class Telep extends OP {
    private final PoseFactory p = PoseFactory.degrees();

    @Override
    public void init() {
        super.init();
        rob.d_Train.set_st_pose();
    }

    @Override
    public void loop() {
        if (gamepad1.left_trigger > .5) rob.intake.in();
        if (gamepad1.left_bumper) {
            rob.intake.out();
            rob.mover.down();
        } else if (gamepad1.right_trigger > .5) {
            rob.mover.up();
        } else {
            rob.intake.stop();
        }
        if (gamepad1.dpad_left) {
            rob.d_Train.setPose(p.of(0, 0, 90));
        }

    }
}
