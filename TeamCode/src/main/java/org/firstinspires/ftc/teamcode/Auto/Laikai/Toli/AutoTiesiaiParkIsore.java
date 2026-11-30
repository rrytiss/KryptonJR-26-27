package org.firstinspires.ftc.teamcode.Auto.Laikai.Toli;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.Mechanizmai.AutoMechanizmai;

@Autonomous(name = "1_1x_Tiesiai_Išore_Park")
public class AutoTiesiaiParkIsore extends LinearOpMode {
    AutoMechanizmai auto = new AutoMechanizmai();

    @Override
    public void runOpMode() throws InterruptedException {
        auto.init(hardwareMap);

        waitForStart();

            auto.ugnis(0.672, 0.48);
            auto.stopViršus();
            auto.bausti(-0.6);
            sleep(800);
            auto.stopApačia();
            auto.pirmyn(0.6);
            sleep(2000);/// 5x Plytelės 3000 + 200 kad pravažiuoti avilius
            auto.bausti(-0.5);
            sleep(500);
            auto.stopApačia();
            auto.stopApačia();






    }
}
