package org.firstinspires.ftc.teamcode.Paths;

import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.example.field.FIELD;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.autonomous.MecanumDrive;
import org.firstinspires.ftc.teamcode.subsystems.Subsystems;

@Autonomous
@Config
public class RedAuto extends LinearOpMode implements FIELD {

    public static double INTAKE_WAIT_TIME = 3;
    public static double SHOOTER_TIME = 2.5;

    public static int ARTIFACT_SHOOT_VEL = 1765;


    public void runOpMode() throws InterruptedException {

        Subsystems subsystems = new Subsystems(this);
        BotActions botActions = new BotActions(subsystems);

        MecanumDrive drive = new MecanumDrive(hardwareMap, RED_CLOSE_START);

        Action preload = drive.actionBuilder(RED_CLOSE_START)
                .strafeToLinearHeading(RED_CLOSE_SHOOT, RED_CLOSE_ANGLE+Math.toRadians(5))
                .build();

        Action artifact1 = drive.actionBuilder(new Pose2d(RED_CLOSE_SHOOT.x, RED_CLOSE_SHOOT.y, RED_CLOSE_ANGLE+Math.toRadians(5)))
//                .strafeToLinearHeading(PPG_RED_ARTIFACT, RED_ARTIFACT_ANGLE+Math.toRadians(10))
                .strafeToLinearHeading(PPG_RED_ARTIFACT, RED_ARTIFACT_ANGLE)
                .setTangent(Math.PI/2)
                .lineToY(PPG_RED_ARTIFACT.y-ARTIFACT_DIST-22, new TranslationalVelConstraint(90))

                .build();

        Action artifact1_return = drive.actionBuilder(new Pose2d(PPG_RED_ARTIFACT.x, PPG_RED_ARTIFACT.y-ARTIFACT_DIST-12, RED_ARTIFACT_ANGLE+Math.toRadians(10)))

                .strafeToLinearHeading(RED_CLOSE_SHOOT, RED_CLOSE_ANGLE+Math.toRadians(11))
//                .waitSeconds(0.85)

                .build();


        Action artifact2 = drive.actionBuilder(new Pose2d(RED_CLOSE_SHOOT.x, RED_CLOSE_SHOOT.y, RED_CLOSE_ANGLE+Math.toRadians(12)))
                .strafeToLinearHeading(PGP_RED_ARTIFACT, RED_ARTIFACT_ANGLE)
                .setTangent(Math.PI/2)
                .lineToY(PGP_RED_ARTIFACT.y-ARTIFACT_DIST-25, new TranslationalVelConstraint(90))

                .build();

        Action artifact2_return = drive.actionBuilder(new Pose2d(PGP_RED_ARTIFACT.x, PGP_RED_ARTIFACT.y-ARTIFACT_DIST-21, RED_ARTIFACT_ANGLE))

                .strafeTo(PGP_RED_ARTIFACT)
                .strafeToLinearHeading(RED_CLOSE_SHOOT, RED_CLOSE_ANGLE+Math.toRadians(13))
//                .setTangent(180)
//                .splineTo(RED_CLOSE_SHOOT, RED_CLOSE_ANGLE+Math.toRadians(13))

                .build();

        Action park = drive.actionBuilder(new Pose2d(RED_CLOSE_SHOOT.x, RED_CLOSE_SHOOT.y, RED_CLOSE_ANGLE+Math.toRadians(15)))
                .strafeTo(PGP_RED_ARTIFACT)
                .build();


        waitForStart();
        if (isStopRequested()) return;


        Actions.runBlocking(
                new SequentialAction(

                        botActions.preload_parallel(preload),

                        new ParallelAction(
//                                subsystems.outtake.shoot_close_time(SHOOTER_TIME),
                                subsystems.intake.intake(SHOOTER_TIME)

                        ),
                        subsystems.outtake.shoot_stop(),

                        new ParallelAction(
                                artifact1,

                                subsystems.intake.intake(INTAKE_WAIT_TIME),
                                subsystems.outtake.shoot_reverse(INTAKE_WAIT_TIME)
                        ),

                        subsystems.intake.stop(),


                        new ParallelAction(
                                artifact1_return,
//                                subsystems.intake.intakeReverse(0.5),
                                subsystems.outtake.shoot_reverse(1)
                        ),
                        subsystems.outtake.shoot_stop(),

                        new SequentialAction(
                                subsystems.outtake.shoot_velocity(ARTIFACT_SHOOT_VEL),
                                subsystems.intake.intake(SHOOTER_TIME)
                        ),

                        subsystems.outtake.shoot_stop(),

                        new ParallelAction(
                                artifact2,

                                subsystems.intake.intake(INTAKE_WAIT_TIME+1),
                                subsystems.outtake.shoot_reverse(INTAKE_WAIT_TIME+1)
                        ),

                        subsystems.intake.stop(),

                        new ParallelAction(
                                artifact2_return,
//                                subsystems.intake.intakeReverse(0.5),
                                subsystems.outtake.shoot_reverse(1)
                        ),

                        new SequentialAction(
                                subsystems.outtake.shoot_velocity(ARTIFACT_SHOOT_VEL),
                                subsystems.intake.intake(SHOOTER_TIME)
                        ),

                        park

//                        new ParallelAction(
//                                artifact3,
//                                subsystems.intake.intake(4)
//                        ),
//
//                        subsystems.intake.stop(),
//                        new ParallelAction(
//                                artifact3_return,
//                                subsystems.intake.intakeReverse(0.5),
//                                subsystems.outtake.shoot_reverse(1)
//                        ),
//                        new SequentialAction(
//                                subsystems.outtake.shoot_close(),
//                                subsystems.intake.intake(5)
//                        )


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
//                drive.actionBuilder(RED_CLOSE_START)
//                    .afterTime(.25, subsystems.outtake.shoot_close())
//                    .strafeToLinearHeading(RED_CLOSE_SHOOT, RED_CLOSE_ANGLE)
//                    .afterTime(0, subsystems.intake.intake(5))
//                    .waitSeconds(5)
//
//                    .stopAndAdd(subsystems.outtake.shoot_stop())
//
//
//                    .afterTime(0, subsystems.intake.intakeWithout())
//                    .strafeToLinearHeading(PPG_RED_ARTIFACT, RED_ARTIFACT_ANGLE)
//                    .lineToY(PPG_RED_ARTIFACT.y+ARTIFACT_DIST)
//
//////                //gate
//////                        .setTangent(Math.PI/2)
////                        .strafeTo(new Vector2d(PPG_RED_ARTIFACT.x, PPG_RED_ARTIFACT.y))
//////                        .splineToLinearHeading(new Pose2d(RED_GATE.x, RED_GATE.y, RED_ARTIFACT_ANGLE), Math.toRadians(90))
////                        .strafeTo(RED_GATE)
////                //Score ARTIFACT_1
////                        .strafeToLinearHeading(RED_CLOSE_SHOOT, RED_CLOSE_ANGLE)
//////                        .stopAndAdd(subsystems.outtake.shoot_close())
//////                        .stopAndAdd(subsystems.intake.intake(3))
////                        .waitSeconds(shoot)
//////                //ARTIFACT_2
////                        .strafeToLinearHeading(PGP_RED_ARTIFACT, RED_ARTIFACT_ANGLE)
//////                .strafeTo(new Vector2d(-ARTIFACT_DIST-8.7, PGP_RED_ARTIFACT.y))
////                        .setTangent(Math.PI/2)
////                        .lineToY(PGP_RED_ARTIFACT.y+ARTIFACT_DIST+12)
//////                        .waitSeconds(intake)
//////                //Score ARTIFACT_2
////                        .setReversed(true)
////                        .splineToLinearHeading(new Pose2d(RED_CLOSE_SHOOT.x, RED_CLOSE_SHOOT.y, RED_CLOSE_ANGLE), Math.toRadians(-45))
////                        .waitSeconds(shoot)
//////                //ARTIFACT_3
////                        .strafeToLinearHeading(GPP_RED_ARTIFACT, RED_ARTIFACT_ANGLE)
//////                .strafeTo(new Vector2d(-ARTIFACT_DIST - 8.7, GPP_RED_ARTIFACT.y))
////                        .setTangent(Math.PI/2)
////                        .lineToY(GPP_RED_ARTIFACT.y+ARTIFACT_DIST+12)
////
//////                        .waitSeconds(intake)
////
//////                //Score ARTIFACT_3
////                        .strafeToLinearHeading(RED_CLOSE_SHOOT, RED_CLOSE_ANGLE)
////                        .waitSeconds(shoot)
//////                //Out of launch line
////                        .strafeToLinearHeading(new Vector2d(RED_CLOSE_SHOOT.x-15, RED_CLOSE_SHOOT.y), RED_CLOSE_ANGLE)
////
//
//                        .build()
//        );


    }

}