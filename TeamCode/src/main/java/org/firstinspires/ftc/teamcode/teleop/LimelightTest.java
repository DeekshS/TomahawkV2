package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Bot;
import org.firstinspires.ftc.teamcode.subsystems.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystems.LimelightCamera;

import java.sql.Driver;

@TeleOp(name="LimeLight Test")
public class LimelightTest extends LinearOpMode {

    Limelight3A ll;

    public void runOpMode() throws InterruptedException {

//        Bot bot = new Bot(this);

        ll = hardwareMap.get(Limelight3A.class, "ll");

        LimelightCamera limelight = new LimelightCamera(this, ll);

        waitForStart();
        if (isStopRequested()) return;

        while (opModeIsActive()) {
           limelight.addTelemetry();
           telemetry.update();
        }


    }

}
