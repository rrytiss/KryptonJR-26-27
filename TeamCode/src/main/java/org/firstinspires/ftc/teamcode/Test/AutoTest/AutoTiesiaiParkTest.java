package org.firstinspires.ftc.teamcode.Test.AutoTest;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Mechanizmai.AutoMechanizmai;

@Autonomous(name = "TiesiaiTest")
public class AutoTiesiaiParkTest extends LinearOpMode {
    AutoMechanizmai auto = new AutoMechanizmai();
    @Override
    public void runOpMode() throws InterruptedException {
        auto.init(hardwareMap);

        waitForStart();
            auto.pirmyn(0.6);
            sleep(200);
            auto.stopApačia();
            auto.sm.setPower(0.2);
            sleep(3000);
            auto.ugnis(0.67, 0.48);
            auto.stopViršus();
            auto.pirmyn(0.2);
            sleep(1700);
            auto.stopApačia();
            auto.bausti(0.6);
            sleep(1300);
            auto.stopApačia();

    }
}

