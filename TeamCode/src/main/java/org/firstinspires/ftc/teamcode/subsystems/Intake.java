package org.firstinspires.ftc.teamcode.subsystems;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

public class Intake implements Subsystem<Intake.State> {

    public DcMotorEx intakeMotor;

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

    public void test() {}


//    public class Auto {
//
//        public Action intake() {
//            return new Action() {
//
//                @Override
//                public boolean run(@NonNull TelemetryPacket telemetryPacket) {
//
//                   setState(State.INTAKE);
//                   return false;
//                }
//
//            };
//        }
//
//        public Action stopIntake()  {
//            return new Action() {
//
//                private boolean init = false;
//
//                @Override
//                public boolean run(@NonNull TelemetryPacket telemetryPacket) {
//
//                    setState(State.REST);
//                    return false;
//                }
//
//            };
//        }
//
//    }


    public enum State {
        INTAKE,
        REVERSE,
        REST
    }

}
