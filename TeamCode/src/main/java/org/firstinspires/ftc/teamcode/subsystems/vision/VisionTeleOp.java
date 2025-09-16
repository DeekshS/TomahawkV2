package org.firstinspires.ftc.teamcode.subsystems.vision;

import android.util.Size;


import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.hardware.motors.RevRobotics20HdHexMotor;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagGameDatabase;
import org.firstinspires.ftc.vision.apriltag.AprilTagLibrary;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

import java.util.List;

@TeleOp
public class VisionTeleOp extends LinearOpMode {

    DcMotor frontLeft, frontRight, backLeft, backRight;
    IMU imu;

    @Override
    public void runOpMode() throws InterruptedException {

        Vision vision = new Vision(hardwareMap);

        this.telemetry = new MultipleTelemetry(this.telemetry, FtcDashboard.getInstance().getTelemetry());

        FtcDashboard.getInstance().startCameraStream(vision.getVisionPortal(), 0);


        frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
        frontRight = hardwareMap.get(DcMotor.class, "frontRight");
        backLeft = hardwareMap.get(DcMotor.class, "backLeft");
        backRight = hardwareMap.get(DcMotor.class, "backRight");

//        imu = hardwareMap.get(IMU.class, "imu");

        backLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        frontLeft.setDirection(DcMotorSimple.Direction.REVERSE);


        waitForStart();

        while (!isStopRequested() && opModeIsActive()) {

            vision.update(telemetry);

//            backRight.setPower(1);
            drivetrain();
        }
    }

    public void drivetrain() {

        double y = -gamepad1.left_stick_y;
        double x = gamepad1.left_stick_x * 1.1;
        double dx = gamepad1.right_stick_x;

        double denom = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(dx), 1);

        frontLeft.setPower((y + x + dx) / denom);
        frontRight.setPower((y - x - dx) / denom);
        backRight.setPower((y + x - dx) / denom);
        backLeft.setPower((y - x + dx) / denom);

    }

}