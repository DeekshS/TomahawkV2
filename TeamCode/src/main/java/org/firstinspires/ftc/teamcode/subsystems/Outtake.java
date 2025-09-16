package org.firstinspires.ftc.teamcode.subsystems;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.autonomous.MecanumDrive;
import org.firstinspires.ftc.teamcode.teleop.ParentTeleOp;

public class Outtake implements Subsystem<Outtake.State> {

    private static final double CONSTANT = 2;
    private static final double ANGLE = 45;

    private static final MecanumDrive drive = new MecanumDrive(ParentTeleOp.globalHardwareMap, new Pose2d(0, 0, 0));

    private State currentState = Outtake.State.NONE;

    private static Pose2d pose;

    public Outtake() {
        // init hw

        setState(currentState);
    }

    public void setState(State s) {
        this.currentState = s;
    }

    public State getState() {
        return currentState;
    }

    public void update() {
        drive.updatePoseEstimate();
        pose = drive.localizer.getPose();
        if (currentState == State.MOVING) {

        }
    }

    public void test() {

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
