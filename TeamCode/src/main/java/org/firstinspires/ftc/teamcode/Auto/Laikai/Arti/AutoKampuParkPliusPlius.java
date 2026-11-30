package org.firstinspires.ftc.teamcode.Auto.Laikai.Arti;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.Mechanizmai.AutoMechanizmai;

@Autonomous(name = "0_1x_Kampu_Park")
public class AutoKampuParkPliusPlius extends LinearOpMode {
    AutoMechanizmai auto = new AutoMechanizmai();

    @Override
    public void runOpMode() throws InterruptedException {
        auto.init(hardwareMap);

        waitForStart();
        auto.sm.setPower(0.2);
        sleep(15000);
        auto.ugnis(0.672, 0.48);
        auto.stopViršus();
        auto.bausti(0.6);
        sleep(700);
        auto.stopApačia();





    }
}
