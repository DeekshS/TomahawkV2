package org.firstinspires.ftc.teamcode.subsystems;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.autonomous.MecanumDrive;
import org.firstinspires.ftc.teamcode.teleop.ParentTeleOp;

public class Outtake implements Subsystem<Outtake.State> {

    DcMotorEx motor1;

    private static final double CONSTANT = 2;
    private static final double ANGLE = 45;

    private State currentState = Outtake.State.NONE;

    public Outtake(LinearOpMode mode) {

        motor1 = mode.hardwareMap.get(DcMotorEx.class, "motor1");

        setState(currentState);
    }

    public void setState(State state) {

        switch (state) {

            case NONE:
                motor1.setVelocity(0);
                break;

            case MOVING:
                motor1.setVelocity(2100);
                break;

        }

        this.currentState = state;
    }

    public State getState() {
        return currentState;
    }

    public void update() {

    }

    public void test() { setState(State.MOVING); }


    public class Auto {

        public Action outtake() {
            return new Action() {

                private boolean init = false;

                @Override
                public boolean run(@NonNull TelemetryPacket telemetryPacket) {

                    if (!init) {
                        setState(State.MOVING);
                        init = true;
                    }

                    return Parts.Outtake1.getVelocity() <= 2000;
                }

            };
        }

        public Action stopOuttake()  {
            return new Action() {

                private boolean init = false;

                @Override
                public boolean run(@NonNull TelemetryPacket telemetryPacket) {

                    setState(State.NONE);
                    return false;
                }

            };
        }

    }

    public enum State {
        MOVING, NONE
    }
}
