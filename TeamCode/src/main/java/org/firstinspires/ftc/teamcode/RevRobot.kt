package org.firstinspires.ftc.teamcode

import com.qualcomm.robotcore.hardware.CRServo
import com.qualcomm.robotcore.hardware.DcMotor
import com.qualcomm.robotcore.hardware.DcMotorSimple
import com.qualcomm.robotcore.hardware.Gamepad
import com.qualcomm.robotcore.hardware.HardwareMap
import com.qualcomm.robotcore.hardware.Servo

class RevRobot(val hardwareMap: HardwareMap, val gamepad: Gamepad) {
    val motorLeft = hardwareMap.get(DcMotor::class.java, "L").apply {
        direction = DcMotorSimple.Direction.REVERSE
    };
    val motorRight = hardwareMap.get(DcMotor::class.java, "R").apply {
        direction = DcMotorSimple.Direction.FORWARD
    }
    val ramasseur = hardwareMap.get(DcMotor::class.java, "Ram")
    val pusher = hardwareMap.get(Servo::class.java, "P").apply {
        position = 0.7
    }
    val launcher = hardwareMap.get(DcMotor::class.java, "Launcher")
    val ges = hardwareMap.get(CRServo::class.java, "Ges")
    fun rightStickX() : Double {
        return gamepad.right_stick_x.toDouble()
    }
    fun rightStickY() : Double {
        return gamepad.right_stick_y.toDouble()
    }
    fun leftStickX() : Double {
        return gamepad.left_stick_x.toDouble()
    }
    fun leftStickY() : Double {
        return gamepad.left_stick_y.toDouble()
    }
    fun leftTrigger() : Boolean {
        return gamepad.left_trigger_pressed
    }
    fun rightTrigger() : Boolean {
        return gamepad.right_trigger_pressed
    }
    fun leftBumper() : Boolean {
        return gamepad.left_bumper
    }
    fun rightBumper() : Boolean {
        return gamepad.right_bumper
    }
    fun togglePusher() {
        pusher.position = if (pusher.position > 0.5) 0.17 else 0.7
    }
    fun startRamasseur() {
        ramasseur.power = 1.toDouble()
    }
    fun stopRamasseur() {
        ramasseur.power = 0.toDouble()
    }
    fun backRamasseur() {
        ramasseur.power = (-1).toDouble()
    }
    fun circlePressed() : Boolean {
        return gamepad.circleWasPressed()
    }
    fun setLauncher(power : Double) {
        launcher.power = power
    }
    fun dPadUp() : Boolean {
        return gamepad.dpad_up
    }
    fun dPadDown() : Boolean {
        return gamepad.dpad_down
    }
    fun gesActivate() {
        ges.power = 1.toDouble()
    }
    fun gesInverse() {
        ges.power = (-1).toDouble()
    }
    fun gesStop() {
        ges.power = 0.toDouble()
    }
}