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

    public Turret(LinearOpMode mode) {

        turretMotor = mode.hardwareMap.get(DcMotorEx.class, "turret");

        turretMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turretMotor.setPower(0);
        turretMotor.setTargetPosition(0);
        turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);


        setState(currentState);
    }

    public void setState(State state) {

        switch (state) {
            case STOP:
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
       STOP
    }

}
