package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.IMU;

// Classe usada para inicializar todos os sensores e acionadores usados no robô
public class HardwareClassTracao {
    OpMode opMode;
    //Declaração dos motores
    DcMotor motorFE= null;
    DcMotor motorFD= null;
    DcMotor motorTE= null;
    DcMotor motorTD = null;
    DcMotor motorCotovelo = null;
    DcMotor motorOmbro = null;

    public void setMotorCotovelo(double power) {
        motorCotovelo.setPower(power);
    }
    public void setMotorOmbro(double power) {
        motorOmbro.setPower(power);
    }

    // Objeto da interface de giroscópio


    // Métod o construtor da classe, usado para obter uma variável importante na inicialização
    public HardwareClassTracao(OpMode opMode) {
        this.opMode = opMode;
    }

    // Método que usamos para inicializar o hardware do sistema
    public void hardwareGeral() {

        /*
         * =============================================================================
         *                                  GYRO
         * =============================================================================
         */
        //


        /*
         * =============================================================================
         *                                  ACIONADORES
         * =============================================================================
         */

        // Motores que usaremos para mechanum
        motorFE = opMode.hardwareMap.get(DcMotor.class, "motorFE");
        motorTE = opMode.hardwareMap.get(DcMotor.class, "motorTE");
        motorFD = opMode.hardwareMap.get(DcMotor.class, "motorFD");
        motorTD = opMode.hardwareMap.get(DcMotor.class, "motorTD");
            motorCotovelo = opMode.hardwareMap.get(DcMotor.class, "motorCotovelo");
        motorOmbro = opMode.hardwareMap.get(DcMotor.class, "motorOmbro");


        motorTE.setDirection(DcMotorSimple.Direction.FORWARD);
        motorTD.setDirection(DcMotorSimple.Direction.REVERSE);
        motorFD.setDirection(DcMotorSimple.Direction.REVERSE);
        motorFE.setDirection(DcMotorSimple.Direction.REVERSE);


    }

}