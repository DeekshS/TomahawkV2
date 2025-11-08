package org.firstinspires.ftc.teamcode.teleop;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.Bot;
import org.firstinspires.ftc.teamcode.subsystems.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystems.LimelightCamera;
import org.firstinspires.ftc.teamcode.subsystems.Turret;

import java.sql.Driver;

@TeleOp(name="LL Test")
public class LimelightTest extends LinearOpMode {

    Limelight3A limelight;

    public void runOpMode() throws InterruptedException {

//        Bot bot = new Bot(this);

        Turret turret = new Turret(this);
//        DcMotor motor = hardwareMap.get(DcMotor.class, "turret");
        limelight = hardwareMap.get(Limelight3A.class, "ll");

        limelight.pipelineSwitch(0);


        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        limelight.start();

        FtcDashboard.getInstance().startCameraStream(limelight, 60);
        telemetry.setMsTransmissionInterval(11);





        waitForStart();
        if (isStopRequested()) return;

        while (opModeIsActive()) {
           turret.autoAlign(limelight);
//            turret.turretMotor.setPower(1);
           turret.addTelemetry();
           telemetry.update();
        }


    }

}