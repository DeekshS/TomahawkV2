package org.firstinspires.ftc.teamcode.subsystems;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.PIDController;


@Config
public class Outtake implements Subsystem<Outtake.State> {

    public DcMotorEx motor1;
    public DcMotorEx motor2;

    public State currentState = Outtake.State.NONE;

    //public static int FAR_VELOCITY = 2380;
    public static int FAR_VELOCITY = 2180;
    public static int CLOSE_VELOCITY = 2000;

    public boolean isFar = true;

    public double SETPOINT;
    public double pidOutput;
    double error;

    public static double P = 8.25, I = 0, D = 0, V = 0.47;

    PIDController velocityController;

    LinearOpMode mode;


    public Outtake(LinearOpMode mode) {

        this.mode = mode;

        motor1 = mode.hardwareMap.get(DcMotorEx.class, "outtake1");
        motor2 = mode.hardwareMap.get(DcMotorEx.class, "outtake2");

        motor1.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        motor2.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        setState(currentState);

        velocityController = new PIDController(P, I, D, V, SETPOINT, 1);
    }

    public void setState(State state) {

        switch (state) {
            case NONE:
                setVelocity(0);
                break;

            case MOVING:
                SETPOINT = isFar ? FAR_VELOCITY : CLOSE_VELOCITY;
                velocityController.setPoint = SETPOINT;
                error = SETPOINT - Math.abs(getVelocity());

                pidOutput = velocityController.update(error);

                setVelocity(pidOutput);

                velocityController.Kp = P;
                velocityController.Ki = I;
                velocityController.Kd = D;
                velocityController.Kv = V;

                break;
        }

        this.currentState = state;
    }

    public State getState() {
        return currentState;
    }

    public void addTelemetry() {

        mode.telemetry.addData("Outtake State", currentState);

        mode.telemetry.addData("Error", error);
        mode.telemetry.addData("Velocity", Math.abs(getVelocity()));
        mode.telemetry.addData("Set point", SETPOINT);
        mode.telemetry.addData("PID Output", pidOutput);

    }

    public void test() { setState(State.MOVING); }

    public double getVelocity() {
        return motor1.getVelocity();
    }

    public void setVelocity(double velocity) {
        motor1.setVelocity(-velocity);
        motor2.setVelocity(velocity);
    }


//    public class Auto {
//
//        public Action outtake() {
//            return new Action() {
//
//                private boolean init = false;
//
//                @Override
//                public boolean run(@NonNull TelemetryPacket telemetryPacket) {
//
//                    if (!init) {
//                        setState(State.MOVING);
//                        init = true;
//                    }
//
//                    return motor1.getVelocity() <= 2000;
//                }
//
//            };
//        }
//
//        public Action stopOuttake()  {
//            return new Action() {
//
//                private boolean init = false;
//
//                @Override
//                public boolean run(@NonNull TelemetryPacket telemetryPacket) {
//
//                    setState(State.NONE);
//                    return false;
//                }
//
//            };
//        }
//
//    }

    public enum State {
        MOVING, NONE
    }
}





