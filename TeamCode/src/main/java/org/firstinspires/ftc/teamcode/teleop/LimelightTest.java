package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Bot;
import org.firstinspires.ftc.teamcode.subsystems.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystems.LimelightCamera;

import java.sql.Driver;

public class LimelightTest extends LinearOpMode {

    public void runOpMode() throws InterruptedException {

//        Bot bot = new Bot(this);

        LimelightCamera limelight = new LimelightCamera(this);

        waitForStart();
        if (isStopRequested()) return;

        while (opModeIsActive()) {
           limelight.addTelemetry();
           telemetry.update();
        }


    }

}
