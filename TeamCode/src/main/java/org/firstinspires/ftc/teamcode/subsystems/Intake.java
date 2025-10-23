package org.firstinspires.ftc.teamcode.subsystems;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;

public class Intake implements Subsystem<Intake.State> {

    private DcMotorEx intakeMotor;

    private State currentState = Intake.State.REST;

    public Intake(LinearOpMode mode) {

        intakeMotor = mode.hardwareMap.get(DcMotorEx.class, "intake");

        setState(currentState);
    }

    public void setState(State state) {

        switch (state) {
            case INTAKE:
                intakeMotor.setPower(1);
                break;
            case REVERSE:
                intakeMotor.setPower(-1);
                break;
            case REST:
                intakeMotor.setPower(0);
                break;
        }

        currentState = state;

    }

    public State getState() {
        return currentState;
    }


    //------------------------ ACTIONS--------------------------------------------------

    public Action intake(double time) {

        return new Action() {

            ElapsedTime timer = null;

            @Override
            public boolean run(@NonNull TelemetryPacket telemetryPacket) {

                if (timer == null) {
                    timer = new ElapsedTime();
                }

                if (timer.seconds() < time) {
                    setState(State.INTAKE);
                    return true;
                }

                if (timer.seconds() >= time) {
                    setState(State.REST);
                    return false;
                }

                return true;

            }

        };
    }


    public enum State {
        INTAKE,
        REVERSE,
        REST
    }

}
