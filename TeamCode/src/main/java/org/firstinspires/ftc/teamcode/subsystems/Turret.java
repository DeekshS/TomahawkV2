package org.firstinspires.ftc.teamcode.subsystems;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

public class Turret implements Subsystem<Turret.State> {

    public DcMotorEx turretMotor;

    private State currentState = State.STOP;
    private int pos;
    public Turret(LinearOpMode mode) {
        turretMotor = mode.hardwareMap.get(DcMotorEx.class, "turret");

        turretMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turretMotor.setPower(0);
        turretMotor.setTargetPosition(pos);
        turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);


        setState(currentState);
    }

    public void setState(State state) {

        switch (state) {
            case STOP:
                turretMotor.setPower(0);
                break;
            case LEFT:
                pos += 10;
                turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                turretMotor.setTargetPosition(pos);
                turretMotor.setPower(1);

                break;
            case RIGHT:
                pos -= 10;
                turretMotor.setTargetPosition(pos);
                turretMotor.setPower(1);
                turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                break;
            case SMALL:
                pos = 94;
                turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                turretMotor.setTargetPosition(pos);
                turretMotor.setPower(1);

                break;
            case LARGE1:
                pos = 0;
                turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                turretMotor.setTargetPosition(pos);
                turretMotor.setPower(1);

                break;
            case LARGE2:
                pos = 0;
                turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                turretMotor.setTargetPosition(pos);
                turretMotor.setPower(1);

                break;
        }

        currentState = state;

    }

    public State getState() {
        return currentState;
    }

    public void test() {}


    public enum State {
       STOP, LEFT, RIGHT, LARGE1, LARGE2, SMALL
    }

}
