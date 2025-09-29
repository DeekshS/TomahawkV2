package org.firstinspires.ftc.teamcode.subsystems;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;

public class Intake implements Subsystem<Intake.State> {



    private State currentState = Intake.State.REST;

    public Intake() {
        // init hw

        setState(currentState);
    }

    public void setState(State state) {

    }

//    public Intake getInstance() {
//        return new Intake.class;
//    }

    public State getState() {
        return currentState;
    }

    public void test() {}



    public class Auto {

        public Action intake() {
            return new Action() {

                @Override
                public boolean run(@NonNull TelemetryPacket telemetryPacket) {

                   setState(State.INTAKE);
                   return false;
                }

            };
        }

        public Action stopIntake()  {
            return new Action() {

                private boolean init = false;

                @Override
                public boolean run(@NonNull TelemetryPacket telemetryPacket) {

                    setState(State.REST);
                    return false;
                }

            };
        }

    }


    public enum State {
        INTAKE,
        REST
    }

}
