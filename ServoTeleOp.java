package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.ServoTeste;

@TeleOp
public class ServoTeleOp extends OpMode{

    ServoTeste servo = new ServoTeste();

    @Override
    public void init () {
        servo.init(hardwareMap);

    }

    @Override
    public void loop () {
        if (gamepad1.a) {
            servo.setServoPos(0);
        }
        else {
            servo.setServoPos(1.0);
        }
        if (gamepad1.b) {
            servo.setServoRot(1.0);
        }
        else {
            servo.setServoRot(0);
        }
    }


}
