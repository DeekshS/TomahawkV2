package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import org.firstinspires.ftc.robotcore.external.Telemetry;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class DriveTrain {
    // motor name definitions
    private final String FL = "fl";
    private final String FR = "fr";
    private final String BL = "bl";
    private final String BR = "br";

    private final IMU imu;
    private final DcMotorEx fl;
    private final DcMotorEx fr;
    private final DcMotorEx bl;
    private final DcMotorEx br;

    private final DcMotorEx[] motors;
    private final DcMotorEx[] reversedMotors;
    private double[] powers;

    private final HardwareMap hardwareMap;
    private final Gamepad gamepad1;
    private final Telemetry telemetry;
    State s = State.ROBOTCENTRIC;
    public DriveTrain(HardwareMap hardwareMap, Telemetry telemetry, Gamepad gamepad1) {
        this.hardwareMap = hardwareMap;
        fl = hardwareMap.get(DcMotorEx.class, FL);
        fr = hardwareMap.get(DcMotorEx.class, FR);
        bl = hardwareMap.get(DcMotorEx.class, BL);
        br = hardwareMap.get(DcMotorEx.class, BR);
        imu = hardwareMap.get(IMU.class, "imu");

        motors = new DcMotorEx[]{fl, fr, bl, br};
        reversedMotors = new DcMotorEx[]{fl, fr};

        for (DcMotorEx i : motors) {
            i.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        }

        for (DcMotorEx i : reversedMotors) {
            i.setDirection(DcMotorEx.Direction.REVERSE);
        }

        this.gamepad1 = gamepad1;
        this.telemetry = telemetry;
    }

    public void setState(State st) {
        s = st;
    }

    public State getState() {
        return s;
    }

    public void update() {
        double y = -gamepad1.left_stick_y;
        double x = gamepad1.left_stick_x * 1.1;
        double rx = gamepad1.right_stick_x;
        double denominator;
        double flPower = 0.0;
        double frPower = 0.0;
        double blPower = 0.0;
        double brPower = 0.0;
        switch (s) {
            case ROBOTCENTRIC:
                denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
                flPower = (y + x + rx) / denominator;
                frPower = (y - x - rx) / denominator;
                blPower = (y - x + rx) / denominator;
                brPower = (y + x - rx) / denominator;
                break;
            case FIELDCENTRIC:
                double botHeading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
                double rotX = (x * Math.cos(-botHeading) - y * Math.sin(-botHeading)) * 1.1;
                double rotY = x * Math.sin(-botHeading) + y * Math.cos(-botHeading);
                denominator = Math.max(Math.abs(rotY) + Math.abs(rotX) + Math.abs(rx), 1);
                flPower = (rotY + rotX + rx) / denominator;
                frPower = (rotY - rotX - rx) / denominator;
                blPower = (rotY - rotX + rx) / denominator;
                brPower = (rotY + rotX - rx) / denominator;
                break;
        }
        powers = new double[]{flPower, frPower, blPower, brPower};
        fl.setPower(flPower);
        fr.setPower(frPower);
        bl.setPower(blPower);
        br.setPower(brPower);
    }

    public void updateTelemetry() {
        telemetry.addData("Drivetrain State", s);
        for (int i = 0; i < motors.length; i++) {
            telemetry.addData(hardwareMap.getNamesOf(motors[i]) + "Power", powers[i]);
        }
    }

    public enum State {
        ROBOTCENTRIC, FIELDCENTRIC
    }
}