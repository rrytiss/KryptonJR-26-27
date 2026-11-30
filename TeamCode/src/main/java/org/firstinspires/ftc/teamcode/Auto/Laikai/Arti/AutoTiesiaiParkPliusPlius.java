package org.firstinspires.ftc.teamcode.Auto.Laikai.Arti;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.Mechanizmai.AutoMechanizmai;

@Autonomous(name = "0_1x_Tiesiai_Park")
public class AutoTiesiaiParkPliusPlius extends LinearOpMode {
    AutoMechanizmai auto = new AutoMechanizmai();
    @Override
    public void runOpMode() throws InterruptedException {
        auto.init(hardwareMap);

        waitForStart();
            auto.pirmyn(0.6);
            sleep(200);
            auto.stopApačia();
            sleep(11800);
            auto.sm.setPower(0.2);
            sleep(3000);
            auto.ugnis(0.672, 0.48);
            auto.stopViršus();
            auto.pirmyn(0.2);
            sleep(1700);
            auto.stopApačia();
            auto.bausti(0.6);
            sleep(1500);
            auto.stopApačia();

    }
}

