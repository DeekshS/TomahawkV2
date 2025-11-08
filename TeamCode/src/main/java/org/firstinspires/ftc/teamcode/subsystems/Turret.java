package org.firstinspires.ftc.teamcode.subsystems;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.Paths.Blue12;

@Config
public class Turret implements Subsystem<Turret.State> {

    public DcMotorEx turretMotor;

    private State currentState = State.STOP;
    public static int pos = 0;

    public static int SMALL_RED = 0;
    public static int SMALL_BLUE = 90;

    public static int LARGE_RED = 0;
    public static int LARGE_BLUE = 100;

    public static int RED_HP = -122;
    public static int BLUE_HP = 117;




    LinearOpMode mode;

    public Turret(LinearOpMode mode) {
        this.mode = mode;

        turretMotor = mode.hardwareMap.get(DcMotorEx.class, "turret");
        turretMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        turretMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turretMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        turretMotor.setPower(0);
        turretMotor.setTargetPosition(0);
        turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);




        setState(currentState);
    }

    public double degToTicks(int deg) {
        return deg * (537.7/360) * 3;
    }

    public void setState(State state) {

        switch (state) {
            case STOP:
                turretMotor.setTargetPosition(0);
                turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                turretMotor.setPower(1);
                break;

            case LEFT:
                pos += 10;
                turretMotor.setTargetPosition(pos);
                turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                turretMotor.setPower(1);
                break;

            case RIGHT:
                pos -= 10;
                turretMotor.setTargetPosition(pos);
                turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                turretMotor.setPower(1);
                break;

            case RED_HP:
                pos = (int) degToTicks(RED_HP);
                turretMotor.setTargetPosition(pos);
                turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                turretMotor.setPower(1);
                break;

            case BLUE_HP:
                pos = (int) degToTicks(BLUE_HP);
                turretMotor.setTargetPosition(pos);
                turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                turretMotor.setPower(1);
                break;


//            case SMALL_RED:
//                pos = SMALL_RED;
//                turretMotor.setTargetPosition(pos);
//                turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//                turretMotor.setPower(1);
//                break;
//
//            case SMALL_BLUE:
//                pos = SMALL_BLUE;
//                turretMotor.setTargetPosition(pos);
//                turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//                turretMotor.setPower(1);
//                break;
//
//            case LARGE_RED:
//                pos = LARGE_RED;
//                turretMotor.setTargetPosition(pos);
//                turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//                turretMotor.setPower(1);
//                break;
//
//            case LARGE_BLUE:
//                pos = LARGE_BLUE;
//                turretMotor.setTargetPosition(pos);
//                turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//                turretMotor.setPower(1);
//                break;
        }

        currentState = state;

    }


    public Action turretRed() {

        return new Action() {

            private boolean init = false;
            @Override
            public boolean run(@NonNull TelemetryPacket telemetryPacket) {

                if (!init) {
                    setState(State.RED_HP);
                    init = true;
                }

                return Math.abs(RED_HP - turretMotor.getCurrentPosition()) >= 50;
            }

        };
    }

    public State getState() {
        return currentState;
    }

    public void addTelemetry() {

        mode.telemetry.addData("Turret State", currentState);
        mode.telemetry.addData("Current Position", turretMotor.getCurrentPosition());
        mode.telemetry.addData("Target Position", turretMotor.getTargetPosition());

    }


    public enum State {
       STOP, LEFT, RIGHT, LARGE_RED, LARGE_BLUE, SMALL_BLUE, SMALL_RED, RED_HP, BLUE_HP
    }

}
