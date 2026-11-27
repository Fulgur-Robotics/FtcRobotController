package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Pour Theo")
public class SaveOpMode extends LinearOpMode {
    DcMotor motorLeft;
    DcMotor motorRight;
    DcMotor ramasseur;
    DcMotor launcher;
    Servo pusher1;
    CRServo ges;

    @Override
    public void runOpMode() {
        motorLeft = hardwareMap.get(DcMotor.class, "L");
        motorRight = hardwareMap.get(DcMotor.class, "R");
        ramasseur = hardwareMap.get(DcMotor.class, "Ram");
        pusher1 = hardwareMap.get(Servo.class, "P");
        launcher = hardwareMap.get(DcMotor.class, "Launcher");
        ges = hardwareMap.get(CRServo.class, "Ges");

        motorLeft.setDirection(DcMotor.Direction.REVERSE);
        motorRight.setDirection(DcMotor.Direction.FORWARD);
        motorLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        motorRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        pusher1.setPosition(0.7);

        // Put initialization blocks here
        waitForStart();
        // Put run blocks here
        while (opModeIsActive()) {
            Float gX = gamepad1.right_stick_x;
            Float gY = gamepad1.left_stick_y;
            motorLeft.setPower(gY + gX);
            motorRight.setPower(gY - gX);
            if (gamepad1.left_bumper) {
                ramasseur.setPower(-1);
            } else if (gamepad1.left_trigger > 0) {
                ramasseur.setPower(1);
            } else {
                ramasseur.setPower(0);
            }
            if (gamepad1.circleWasPressed()) {
                if (pusher1.getPosition() > 0.5) {
                    pusher1.setPosition(0.2);
                } else {
                    pusher1.setPosition(0.7);
                }
            }
            if (gamepad1.right_trigger_pressed) {
                launcher.setPower(1);
            }else if (gamepad1.right_bumper) {
                launcher.setPower(-1);
            } else {
                launcher.setPower(0);
            }
            if (gamepad1.dpad_up) {
                ges.setPower(1);
            } else if (gamepad1.dpad_down) {
                ges.setPower(-1);
            } else {
                ges.setPower(0);
            }
        }
    }
}