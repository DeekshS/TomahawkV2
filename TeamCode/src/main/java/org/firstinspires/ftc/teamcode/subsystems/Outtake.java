package org.firstinspires.ftc.teamcode.subsystems;

import com.acmerobotics.roadrunner.Pose2d;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.autonomous.MecanumDrive;
import org.firstinspires.ftc.teamcode.teleop.ParentTeleOp;

public class Outtake {
    private static final double CONSTANT = 2;
    private static final double ANGLE = 45;
    private static final DcMotorEx motor1 = Parts.Outtake1;
    private static final DcMotorEx motor2 = Parts.Outtake2;
    private static final MecanumDrive drive = new MecanumDrive(ParentTeleOp.globalHardwareMap, new Pose2d(0, 0, 0));
    private State s = Outtake.State.NONE;
    private static Pose2d pose;

    public Outtake() {

    }

    public void setState(State s) {
        this.s = s;
    }

    public State getState() {
        return s;
    }

    public void update() {
        drive.updatePoseEstimate();
        pose = drive.localizer.getPose();
        if (s == State.MOVING) {

        }
    }

    public static enum State {
        MOVING, NONE
    }
}
