package org.firstinspires.ftc.teamcode.Paths;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.autonomous.MecanumDrive;
import org.firstinspires.ftc.teamcode.subsystems.Subsystems;

@Autonomous
//@Disabled
public class Blue12 extends LinearOpMode implements FIELD {

    public void runOpMode() throws InterruptedException {

        Subsystems subsystems = new Subsystems(this);

        MecanumDrive drive = new MecanumDrive(hardwareMap, BLUE_CLOSE_START);


        waitForStart();
        if (isStopRequested()) return;

//        Action preload = drive.actionBuilder(BLUE_CLOSE_START)
//            .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
//            .build();
//
//        Action artifact1 = drive.actionBuilder(new Pose2d(BLUE_CLOSE_SHOOT.x, BLUE_CLOSE_SHOOT.y, BLUE_CLOSE_ANGLE))
//            .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
//            .build();
//
//        Action artifact1_return = drive.actionBuilder(new Pose2d(BLUE_CLOSE_SHOOT.x, BLUE_CLOSE_SHOOT.y, BLUE_CLOSE_ANGLE))
//            .setTangent(Math.PI/2)
//            .lineToYLinearHeading(PPG_BLUE_ARTIFACT.y+ARTIFACT_DIST+20, BLUE_ARTIFACT_ANGLE)
//            .build();
//
//        Action artifact2 = drive.actionBuilder(new Pose2d(BLUE_CLOSE_SHOOT.x, BLUE_CLOSE_SHOOT.y, BLUE_CLOSE_ANGLE))
//            .setTangent(Math.PI)
//            .splineToSplineHeading(new Pose2d(PGP_BLUE_ARTIFACT.x, PGP_BLUE_ARTIFACT.y+30, Math.toRadians(90)), BLUE_ARTIFACT_ANGLE)
//            .build();
//
//        Action artifact2_return = drive.actionBuilder(new Pose2d(BLUE_CLOSE_SHOOT.x, BLUE_CLOSE_SHOOT.y, BLUE_CLOSE_ANGLE))
//            .setTangent(Math.PI)
//            .splineToSplineHeading(new Pose2d(PGP_BLUE_ARTIFACT.x, PGP_BLUE_ARTIFACT.y+30, Math.toRadians(90)), BLUE_ARTIFACT_ANGLE)
//            .build();
//
//        Action artifact3 = drive.actionBuilder(new Pose2d(BLUE_CLOSE_SHOOT.x, BLUE_CLOSE_SHOOT.y, BLUE_CLOSE_ANGLE))
//            .setTangent(Math.PI)
//            .splineToSplineHeading(new Pose2d(GPP_BLUE_ARTIFACT.x, GPP_BLUE_ARTIFACT.y+10, Math.toRadians(90)), BLUE_ARTIFACT_ANGLE)
//            .waitSeconds(intake)
//            .build();
//
//        Action artifact3_return = drive.actionBuilder(new Pose2d(BLUE_CLOSE_SHOOT.x, BLUE_CLOSE_SHOOT.y, BLUE_CLOSE_ANGLE))
//            .strafeToLinearHeading(new Vector2d(BLUE_CLOSE_SHOOT.x, BLUE_CLOSE_SHOOT.y-10), BLUE_CLOSE_ANGLE)
//            .build();
//
//        Actions.runBlocking(
//            new SequentialAction(
//
//                new ParallelAction(
//                    preload,
//                    subsystems.outtake.shoot_close()
//                ),
//
//                subsystems.intake.intake(5),
//                subsystems.outtake.shoot_stop(),
//
////                        new SleepAction(1),
//
//                new ParallelAction(
//                    artifact1,
//
//                    subsystems.intake.intake(4),
//                    subsystems.outtake.shoot_reverse(4)
//                ),
//
//                subsystems.intake.stop(),
//
//
//                new ParallelAction(
//                    artifact1_return,
//                    subsystems.intake.intakeReverse(0.5),
//                    subsystems.outtake.shoot_reverse(1)
//                ),
//                subsystems.outtake.shoot_stop(),
//
////                        new SleepAction(2),
//                new SequentialAction(
//                    subsystems.outtake.shoot_close(),
//                    subsystems.intake.intake(5)
//                ),
//
////                        new SleepAction(1),
//                subsystems.outtake.shoot_stop(),
//
//                new ParallelAction(
//                    artifact2,
//
//                    subsystems.intake.intake(4),
//                    subsystems.outtake.shoot_reverse(4)
//                ),
//
//                subsystems.intake.stop(),
//
//                new ParallelAction(
//                    artifact2_return,
//                    subsystems.intake.intakeReverse(0.5),
//                    subsystems.outtake.shoot_reverse(1)
//                ),
//
//                new SleepAction(0),
//                new SequentialAction(
//                    subsystems.outtake.shoot_close(),
//                    subsystems.intake.intake(5)
//                )
//
//
//            )
//
//        );


        Actions.runBlocking(
            drive.actionBuilder(BLUE_CLOSE_START)
                .afterTime(3, subsystems.intake.intake(2))
                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
                .stopAndAdd(subsystems.outtake.shoot_close())
                .waitSeconds(shoot+1)
                .stopAndAdd(subsystems.outtake.shoot_stop())

                .strafeToLinearHeading(new Vector2d(BLUE_CLOSE_SHOOT.x-4, BLUE_CLOSE_SHOOT.y-4), BLUE_CLOSE_ANGLE)
//                .setTangent(Math.PI/2)
                .afterTime(0, subsystems.intake.intake(3.5))
                .turn(Math.toRadians(45))
                .lineToY(PPG_BLUE_ARTIFACT.y+ARTIFACT_DIST+15)
//                .lineToYLinearHeading(PPG_BLUE_ARTIFACT.y+ARTIFACT_DIST+15, BLUE_ARTIFACT_ANGLE)
                .waitSeconds(intake)

                //Score ARTIFACT_1
                .afterTime(3, subsystems.intake.intake(2))
                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
                .stopAndAdd(subsystems.outtake.shoot_close())
                .waitSeconds(shoot+1)
                .afterTime(0, subsystems.outtake.shoot_stop())
//              //ARTIFACT_2
                .setTangent(Math.PI)
                .afterTime(0, subsystems.intake.intake(4))
                .splineToSplineHeading(new Pose2d(PGP_BLUE_ARTIFACT.x+10, PGP_BLUE_ARTIFACT.y+30, Math.toRadians(90)), BLUE_ARTIFACT_ANGLE)
                .waitSeconds(intake)

//              //Score ARTIFACT_2
                .setReversed(true)
                .afterTime(0, subsystems.intake.intakeReverse(0.15))
                .afterTime(0.15, subsystems.intake.intake(3.25))
                .splineToLinearHeading(new Pose2d(BLUE_CLOSE_SHOOT.x, BLUE_CLOSE_SHOOT.y, BLUE_CLOSE_ANGLE), Math.toRadians(-45))
                .stopAndAdd(subsystems.outtake.shoot_close())
                .waitSeconds(shoot+1)
                .afterTime(0, subsystems.outtake.shoot_stop())

//              //ARTIFACT_3
                .setTangent(Math.PI)
                .afterTime(0, subsystems.intake.intake(3.5))
                .splineToSplineHeading(new Pose2d(GPP_BLUE_ARTIFACT.x, GPP_BLUE_ARTIFACT.y+20, Math.toRadians(90)), BLUE_ARTIFACT_ANGLE)
                .waitSeconds(intake)

//              //Score ARTIFACT_3
                .strafeToLinearHeading(new Vector2d(BLUE_CLOSE_SHOOT.x, BLUE_CLOSE_SHOOT.y-10), BLUE_CLOSE_ANGLE)
                .afterTime(0.5, subsystems.intake.intake(4))
                .afterTime(0, subsystems.outtake.shoot_close())
                .waitSeconds(shoot)
                .afterTime(0, subsystems.outtake.shoot_stop())
//                //Out of launch line
                .strafeToLinearHeading(new Vector2d(BLUE_CLOSE_SHOOT.x-20, BLUE_CLOSE_SHOOT.y), BLUE_CLOSE_ANGLE)


                .build()
        );


    }

}
