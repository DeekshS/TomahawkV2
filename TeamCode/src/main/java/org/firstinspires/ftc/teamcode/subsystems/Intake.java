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

            ElapsedTime timer = new ElapsedTime();

            boolean init = false;

            @Override
            public boolean run(@NonNull TelemetryPacket telemetryPacket) {

                if (!init) {
                    setState(State.INTAKE);
                    timer.reset();
                    init = true;
                }

                if (timer.seconds() < time) {
                    return true;
                }
//e
                else if (timer.seconds() >= time) {
                    setState(State.REST);
                    telemetryPacket.put("Status", "stop");
                    return false;
                }

                telemetryPacket.put("Intake Status", "running");
                telemetryPacket.put("Timer Status", timer.seconds());

                return true;

            }

        };
    }


    public Action stop() {

        return new Action() {

            ElapsedTime timer = null;

            boolean init = false;

            @Override
            public boolean run(@NonNull TelemetryPacket telemetryPacket) {

               setState(State.REST);
                return false;

            }

        };
    }


    public enum State {
        INTAKE,
        REVERSE,
        REST
    }

}
