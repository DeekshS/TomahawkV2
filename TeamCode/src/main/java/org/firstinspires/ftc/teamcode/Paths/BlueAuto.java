package org.firstinspires.ftc.teamcode.Paths;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.autonomous.MecanumDrive;
import org.firstinspires.ftc.teamcode.subsystems.Subsystems;

@Autonomous
public class BlueAuto extends LinearOpMode implements FIELD {

    public void runOpMode() throws InterruptedException {

        Subsystems subsystems = new Subsystems(this);

        MecanumDrive drive = new MecanumDrive(hardwareMap, BLUE_CLOSE_START);

        Action preload = drive.actionBuilder(BLUE_CLOSE_START)
                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
                .build();

        Action artifact1 = drive.actionBuilder(new Pose2d(BLUE_CLOSE_SHOOT.x, BLUE_CLOSE_SHOOT.y, BLUE_CLOSE_ANGLE))
            .strafeToLinearHeading(PPG_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
            .lineToY(PPG_BLUE_ARTIFACT.y+ARTIFACT_DIST+12)

            .build();

        Action artifact1_return = drive.actionBuilder(new Pose2d(PPG_BLUE_ARTIFACT.x, PPG_BLUE_ARTIFACT.y+ARTIFACT_DIST+12, BLUE_ARTIFACT_ANGLE))

            .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
            .waitSeconds(0.85)

            .build();


        Action artifact2 = drive.actionBuilder(new Pose2d(BLUE_CLOSE_SHOOT.x, BLUE_CLOSE_SHOOT.y, BLUE_CLOSE_ANGLE))
            .strafeToLinearHeading(PGP_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
                .setTangent(Math.PI/2)
            .lineToY(PGP_BLUE_ARTIFACT.y+ARTIFACT_DIST+20)

            .build();

        Action artifact2_return = drive.actionBuilder(new Pose2d(PGP_BLUE_ARTIFACT.x, PGP_BLUE_ARTIFACT.y+ARTIFACT_DIST+20, BLUE_ARTIFACT_ANGLE))

            .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)

            .build();

        Action artifact3 = drive.actionBuilder(new Pose2d(BLUE_CLOSE_SHOOT.x, BLUE_CLOSE_SHOOT.y, BLUE_CLOSE_ANGLE))
            .strafeToLinearHeading(PGP_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
            .lineToY(PGP_BLUE_ARTIFACT.y+ARTIFACT_DIST)

            .build();

        Action artifact3_return = drive.actionBuilder(new Pose2d(GPP_BLUE_ARTIFACT.x, GPP_BLUE_ARTIFACT.y+ARTIFACT_DIST, BLUE_ARTIFACT_ANGLE))

            .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)

            .build();

//        subsystems.outtake.toggleIsFar();




        waitForStart();
        if (isStopRequested()) return;




        Actions.runBlocking(
                new SequentialAction(

                        new ParallelAction(
                                preload,
                                subsystems.outtake.shoot_close()
                        ),

                        subsystems.intake.intake(5),
                        subsystems.outtake.shoot_stop(),

//                        new SleepAction(1),

                        new ParallelAction(
                                artifact1,

                                subsystems.intake.intake(4),
                                subsystems.outtake.shoot_reverse(4)
                        ),

                        subsystems.intake.stop(),


                        new ParallelAction(
                                artifact1_return,
                                subsystems.intake.intakeReverse(0.5),
                                subsystems.outtake.shoot_reverse(1)
                        ),
                        subsystems.outtake.shoot_stop(),

//                        new SleepAction(2),
                        new SequentialAction(
                                subsystems.outtake.shoot_close(),
                                subsystems.intake.intake(5)
                        ),

//                        new SleepAction(1),
                        subsystems.outtake.shoot_stop(),

                        new ParallelAction(
                                artifact2,

                                subsystems.intake.intake(4),
                                subsystems.outtake.shoot_reverse(4)
                        ),

                        subsystems.intake.stop(),

                        new ParallelAction(
                                artifact2_return,
                                subsystems.intake.intakeReverse(0.5),
                                subsystems.outtake.shoot_reverse(1)
                        ),

                        new SleepAction(0),
                        new SequentialAction(
                                subsystems.outtake.shoot_close(),
                                subsystems.intake.intake(5)
                        )


                )

        );



        // preload
//
//                new ParallelAction(
//                    preload,
//                    subsystems.outtake.shoot_close()
//                ),
//
//                subsystems.intake.intake(5),
//
//                subsystems.outtake.shoot_stop()







//                new ParallelAction(
//                    artifact1,
//                    subsystems.intake.intake(5),
//                    subsystems.outtake.shoot_reverse()
//                ),
//
//                subsystems.intake.stop(),
//
//
//                new ParallelAction(
//                    artifact1_return,
//                    subsystems.intake.intakeReverse(0.5),
//                    subsystems.outtake.shoot_reverse()
//                ),
//                new SequentialAction(
//                    subsystems.outtake.shoot_close(),
//                    new SleepAction(5),
//                    subsystems.intake.intake(5)
//                ),
//
//
//                subsystems.outtake.shoot_stop(),
//
//
////              Artifact 2
//
//                new ParallelAction(
//                    artifact2,
//                    subsystems.intake.intake(5)
//                ),
//
//                subsystems.intake.stop(),
//
//                new ParallelAction(
//                    artifact2_return,
//                    subsystems.outtake.shoot_close()
//                ),
//
//                subsystems.intake.intake(5),
//
////              Artifact 3
//
//                new ParallelAction(
//                    artifact3,
//                    subsystems.intake.intake(5)
//                ),
//
//                    subsystems.intake.stop(),
//
//                    new ParallelAction(
//                        artifact3_return,
//                        subsystems.outtake.shoot_close()
//                    ),
//
//                    subsystems.intake.intake(5)



//        Actions.runBlocking(
//                drive.actionBuilder(BLUE_CLOSE_START)
//                    .afterTime(.25, subsystems.outtake.shoot_close())
//                    .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
//                    .afterTime(0, subsystems.intake.intake(5))
//                    .waitSeconds(5)
//
//                    .stopAndAdd(subsystems.outtake.shoot_stop())
//
//
//                    .afterTime(0, subsystems.intake.intakeWithout())
//                    .strafeToLinearHeading(PPG_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
//                    .lineToY(PPG_BLUE_ARTIFACT.y+ARTIFACT_DIST)
//
//////                //gate
//////                        .setTangent(Math.PI/2)
////                        .strafeTo(new Vector2d(PPG_BLUE_ARTIFACT.x, PPG_BLUE_ARTIFACT.y))
//////                        .splineToLinearHeading(new Pose2d(BLUE_GATE.x, BLUE_GATE.y, BLUE_ARTIFACT_ANGLE), Math.toRadians(90))
////                        .strafeTo(BLUE_GATE)
////                //Score ARTIFACT_1
////                        .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
//////                        .stopAndAdd(subsystems.outtake.shoot_close())
//////                        .stopAndAdd(subsystems.intake.intake(3))
////                        .waitSeconds(shoot)
//////                //ARTIFACT_2
////                        .strafeToLinearHeading(PGP_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
//////                .strafeTo(new Vector2d(-ARTIFACT_DIST-8.7, PGP_BLUE_ARTIFACT.y))
////                        .setTangent(Math.PI/2)
////                        .lineToY(PGP_BLUE_ARTIFACT.y+ARTIFACT_DIST+12)
//////                        .waitSeconds(intake)
//////                //Score ARTIFACT_2
////                        .setReversed(true)
////                        .splineToLinearHeading(new Pose2d(BLUE_CLOSE_SHOOT.x, BLUE_CLOSE_SHOOT.y, BLUE_CLOSE_ANGLE), Math.toRadians(-45))
////                        .waitSeconds(shoot)
//////                //ARTIFACT_3
////                        .strafeToLinearHeading(GPP_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
//////                .strafeTo(new Vector2d(-ARTIFACT_DIST - 8.7, GPP_RED_ARTIFACT.y))
////                        .setTangent(Math.PI/2)
////                        .lineToY(GPP_BLUE_ARTIFACT.y+ARTIFACT_DIST+12)
////
//////                        .waitSeconds(intake)
////
//////                //Score ARTIFACT_3
////                        .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
////                        .waitSeconds(shoot)
//////                //Out of launch line
////                        .strafeToLinearHeading(new Vector2d(BLUE_CLOSE_SHOOT.x-15, BLUE_CLOSE_SHOOT.y), BLUE_CLOSE_ANGLE)
////
//
//                        .build()
//        );


    }

}
