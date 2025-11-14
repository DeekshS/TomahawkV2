package org.firstinspires.ftc.teamcode.teleop;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.teamcode.Bot;
import org.firstinspires.ftc.teamcode.subsystems.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystems.LimelightCamera;
import org.firstinspires.ftc.teamcode.subsystems.Turret;

import java.sql.Driver;

@TeleOp(name="Limelight Test")
public class LimelightTest extends LinearOpMode {
//    double P = 0.0025, I = 0, D = 0, V = 0.00035;
//    double error;
//    double pidOutput;
//
//    double SETPOINT = 0;
//    DcMotorEx turretMotor = hardwareMap.get(DcMotorEx.class, "turret");
//    Limelight3A ll = hardwareMap.get(Limelight3A.class, "ll");
//    LLResult result;

    public void runOpMode() throws InterruptedException {
        LimelightCamera limelight = new LimelightCamera(this);
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        waitForStart();
        if (isStopRequested()) return;

        while (opModeIsActive()) {
            limelight.autoAlign();
            limelight.addTelemetry();
            telemetry.update();
        }
    }
}