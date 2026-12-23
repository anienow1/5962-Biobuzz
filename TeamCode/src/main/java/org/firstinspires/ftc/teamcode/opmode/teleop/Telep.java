package org.firstinspires.ftc.teamcode.opmode.teleop;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.nordicStorm.NordicConstants;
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
        DrivePowers powers;
        if (NordicConstants.Alliance.color == NordicConstants.Alliance.BLUE) {
             powers = ManualDrive.fieldCentric(
                    gamepad1.left_stick_y,
                    gamepad1.left_stick_x,
                    -gamepad1.right_stick_x,
                    rob.d_Train.getHeading());
        } else {
             powers = ManualDrive.fieldCentric(
                    gamepad1.left_stick_y,
                    gamepad1.left_stick_x,
                    gamepad1.right_stick_x,
                    rob.d_Train.getHeading());
        }
        rob.d_Train.driveOrHold(powers);

        if (gamepad1.left_trigger > .5) rob.intake.in().schedule();
        if (gamepad1.left_bumper) {
            rob.intake.out().schedule();
            rob.mover.down().schedule();
        } else if (gamepad1.right_trigger > .5) {
            rob.mover.up().schedule();
        } else {
            rob.intake.stop().schedule();
        }
        if (gamepad1.dpad_left) {
            rob.d_Train.setPose(p.of(0, 0, 90)).schedule();
        }
    }
}
