package org.firstinspires.ftc.teamcode.Paths;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.autonomous.MecanumDrive;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Subsystems;

@Autonomous
public class TestAuto extends LinearOpMode implements FIELD {

    public void runOpMode() throws InterruptedException {

        Subsystems subsystems = new Subsystems(this);

        MecanumDrive drive = new MecanumDrive(hardwareMap, BLUE_CLOSE_START);

//        TrajectoryActionBuilder path1 = drive.actionBuilder(BLUE_CLOSE_START)
//                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE);
//
//                .strafeToLinearHeading(PPG_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
//                .strafeToLinearHeading(new Vector2d(-30.5+24, 48), Math.PI/2)
////                .waitSeconds(intake)
////                //gate
//                .setTangent(0)
//                .splineToLinearHeading(new Pose2d(2, 54, BLUE_ARTIFACT_ANGLE), Math.toRadians(90))





        waitForStart();
        if (isStopRequested()) return;

        Actions.runBlocking(
                new SequentialAction(
                        new ParallelAction(
                                subsystems.outtake.shoot_close()
                        ),
                        subsystems.intake.intake(2.5)
                )
        );


//        Actions.runBlocking(
//                drive.actionBuilder(BLUE_CLOSE_START)
//                        .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
//
//                        .afterTime(.25, subsystems.outtake.shoot_close())
//                        .stopAndAdd(subsystems.intake.intake(2))
//                        .waitSeconds(5)
//                        .stopAndAdd(subsystems.intake.stop())
////
////
////                        .afterTime(0, subsystems.intake.intake(1))
//
//
//                        .strafeToLinearHeading(PPG_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
////                        .stopAndAdd(subsystems.intake.intake(5))
////                        .lineToY(PPG_BLUE_ARTIFACT.y+ARTIFACT_DIST)
//                        .waitSeconds(intake)
//
//                        .stopAndAdd(subsystems.intake.stop())
//
//
////                //gate
////                        .setTangent(Math.PI/2)
//                        .strafeTo(new Vector2d(PPG_BLUE_ARTIFACT.x, PPG_BLUE_ARTIFACT.y))
////                        .splineToLinearHeading(new Pose2d(BLUE_GATE.x, BLUE_GATE.y, BLUE_ARTIFACT_ANGLE), Math.toRadians(90))
//                        .strafeTo(BLUE_GATE)
//                //Score ARTIFACT_1
//                        .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
////                        .stopAndAdd(subsystems.outtake.shoot_close())
////                        .stopAndAdd(subsystems.intake.intake(3))
//                        .waitSeconds(shoot)
////                //ARTIFACT_2
//                        .strafeToLinearHeading(PGP_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
////                .strafeTo(new Vector2d(-ARTIFACT_DIST-8.7, PGP_BLUE_ARTIFACT.y))
//                        .setTangent(Math.PI/2)
//                        .lineToY(PGP_BLUE_ARTIFACT.y+ARTIFACT_DIST+12)
////                        .waitSeconds(intake)
////                //Score ARTIFACT_2
//                        .setReversed(true)
//                        .splineToLinearHeading(new Pose2d(BLUE_CLOSE_SHOOT.x, BLUE_CLOSE_SHOOT.y, BLUE_CLOSE_ANGLE), Math.toRadians(-45))
//                        .waitSeconds(shoot)
////                //ARTIFACT_3
//                        .strafeToLinearHeading(GPP_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
////                .strafeTo(new Vector2d(-ARTIFACT_DIST - 8.7, GPP_RED_ARTIFACT.y))
//                        .setTangent(Math.PI/2)
//                        .lineToY(GPP_BLUE_ARTIFACT.y+ARTIFACT_DIST+12)
//
////                        .waitSeconds(intake)
//
////                //Score ARTIFACT_3
//                        .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
//                        .waitSeconds(shoot)
////                //Out of launch line
//                        .strafeToLinearHeading(new Vector2d(BLUE_CLOSE_SHOOT.x-15, BLUE_CLOSE_SHOOT.y), BLUE_CLOSE_ANGLE)
//
//
//                        .build()
//        );


    }

}
