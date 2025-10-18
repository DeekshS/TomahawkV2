package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Bot;
import org.firstinspires.ftc.teamcode.subsystems.DriveTrain;

import java.sql.Driver;

@TeleOp(name="Turret Position Tuner")
public class TurretTest extends LinearOpMode {

    public void runOpMode() throws InterruptedException {

        Bot bot = new Bot(this);


        waitForStart();
        if (isStopRequested()) return;

        while (opModeIsActive()) {
            telemetry.addData("Current Position", bot.subsystems.turret.turretMotor.getCurrentPosition());
        }


    }

}
