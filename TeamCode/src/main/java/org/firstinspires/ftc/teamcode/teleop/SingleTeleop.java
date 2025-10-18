package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Bot;
import org.firstinspires.ftc.teamcode.BotSingle;
import org.firstinspires.ftc.teamcode.subsystems.DriveTrain;

import java.sql.Driver;

@TeleOp(name="SINGLE TELEOP")
public class SingleTeleop extends LinearOpMode {

    public void runOpMode() throws InterruptedException {

        BotSingle bot = new BotSingle(this);


        waitForStart();
        if (isStopRequested()) return;

        while (opModeIsActive()) {
            bot.update();
        }


    }

}
