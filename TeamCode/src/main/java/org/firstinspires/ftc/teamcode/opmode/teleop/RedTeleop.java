package org.firstinspires.ftc.teamcode.opmode.teleop;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.nordicStorm.NordicConstants;
import org.firstinspires.ftc.teamcode.nordicStorm.subsystems.Turret;
import org.firstinspires.ftc.teamcode.nordicStorm.subsystems.Un_Named;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp(name = "Red Telop")
public class RedTeleop extends OpMode {

    private Follower follower;
    private Un_Named grabber;
    private Turret turret;
    private final PoseFactory p = PoseFactory.degrees();

    //    private
    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        grabber = new Un_Named(hardwareMap, NordicConstants.AllianceColor.RED);
        turret = new Turret(hardwareMap);
        follower.setPose(p.of(147.5, 7.5, 180));
    }

    @Override
    public void loop() {
        DrivePowers powers = ManualDrive.fieldCentric(
                -gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                gamepad1.right_stick_x,
                follower.pose().heading());
//        follower.manual(
//                -gamepad1.left_stick_y,
//                gamepad1.left_stick_x,
//                gamepad1.right_stick_x
//        );

        if (gamepad1.left_trigger > .5) {
            grabber.back();
        } else if (gamepad1.left_bumper) {
            grabber.front();
        } else if (gamepad1.right_trigger > .5) {
            grabber.shoot(gamepad1.right_trigger);
            grabber.back();

        } else {
            grabber.stop();
        }
        //if (gamepad1.right_trigger > .5) {
        //    grabber.Aim();
        //}
        if (gamepad1.left_trigger > .5) {
            grabber.front_up();
        } else if (gamepad1.left_bumper) {
            grabber.back_up();
        } else if (gamepad1.right_trigger > .5) {
            grabber.shoot(gamepad1.right_trigger);
        } else {
            grabber.mover_stop();
        }
        if (gamepad1.right_trigger < .5) {
            grabber.stop_shooter();
        }
        if (gamepad1.right_trigger > .5) {
            turret.periodic();
            if (gamepad1.dpad_left) {
                follower.setPose(p.of(0, 0, 270));
            }
            if (gamepad1.dpad_right) {
                follower.setPose(p.of(0, 0, 90));
            }
            if (gamepad1.dpad_up) {
                follower.setPose(p.of(0, 0, 0));
            }
            if (gamepad1.dpad_down) {
                follower.setPose(p.of(0, 0, 180));
            }


            Pose robotPose = follower.pose();
            telemetry.addData("position x", robotPose.x());
            telemetry.addData("position y", robotPose.y());
            telemetry.addData("position heading", robotPose.heading());

            follower.manual(powers);
            follower.update();
        }

    }
}
