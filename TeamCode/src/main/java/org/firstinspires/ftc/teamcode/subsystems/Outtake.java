package org.firstinspires.ftc.teamcode.subsystems;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@Config
public class Outtake implements Subsystem<Outtake.State> {

    public DcMotorEx motor1;
    public DcMotorEx motor2;

    private State currentState = Outtake.State.NONE;

    public static int vel1 = 2150;
    public static int vel2 = 2000;

    LinearOpMode mode;


    public Outtake(LinearOpMode mode) {

        this.mode = mode;

        motor1 = mode.hardwareMap.get(DcMotorEx.class, "outtake1");
        motor2 = mode.hardwareMap.get(DcMotorEx.class, "outtake2");

        motor1.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        motor2.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        setState(currentState);
    }

    public void setState(State state) {

        switch (state) {
            case NONE:
                setVelocity(0);
                break;

            case MOVING:
                setVelocity(vel1);
                break;
        }

        this.currentState = state;
    }

    public State getState() {
        return currentState;
    }

    public void addTelemetry() {

        mode.telemetry.addData("Outtake State", currentState);
        mode.telemetry.addData("Outtake Velocity 1", vel1);
        mode.telemetry.addData("Current Outtake Velocity", getVelocity());

    }

    public void test() { setState(State.MOVING); }

    public double getVelocity() {
        return motor1.getCurrentPosition();
    }

    public void setVelocity(double velocity) {
        motor1.setVelocity(-velocity);
        motor2.setVelocity(velocity);
    }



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

                    return motor1.getVelocity() <= 2000;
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





