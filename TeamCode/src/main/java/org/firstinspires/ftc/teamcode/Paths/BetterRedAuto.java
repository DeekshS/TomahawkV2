//package org.firstinspires.ftc.teamcode.Paths;
//
//import com.acmerobotics.dashboard.config.Config;
//import com.acmerobotics.roadrunner.Action;
//import com.acmerobotics.roadrunner.ParallelAction;
//import com.acmerobotics.roadrunner.Pose2d;
//import com.acmerobotics.roadrunner.SequentialAction;
//import com.acmerobotics.roadrunner.SleepAction;
//import com.acmerobotics.roadrunner.ftc.Actions;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//
//import org.firstinspires.ftc.teamcode.autonomous.MecanumDrive;
//import org.firstinspires.ftc.teamcode.subsystems.Subsystems;
//
//@Autonomous
//@Config
//public class BetterRedAuto extends LinearOpMode implements FIELD {
//
//    public static double INTAKE_WAIT_TIME = 3;
//    public static double SHOOTER_TIME = 2.5;
//
//
//    public void runOpMode() throws InterruptedException {
//
//        Subsystems subsystems = new Subsystems(this);
//        BotActions botActions = new BotActions(subsystems);
//
//        MecanumDrive drive = new MecanumDrive(hardwareMap, RED_CLOSE_START);
//
//        Action preload = drive.actionBuilder(RED_CLOSE_START)
//                .strafeToLinearHeading(RED_CLOSE_SHOOT, RED_CLOSE_ANGLE+Math.toRadians(5))
//                .build();
//
//        Action artifact1 = drive.actionBuilder(new Pose2d(RED_CLOSE_SHOOT.x, RED_CLOSE_SHOOT.y, RED_CLOSE_ANGLE+Math.toRadians(5)))
//                .strafeToLinearHeading(PPG_RED_ARTIFACT, RED_ARTIFACT_ANGLE+Math.toRadians(10))
//                .setTangent(Math.PI/2)
//                .lineToY(PPG_RED_ARTIFACT.y-ARTIFACT_DIST-10)
//
//                .build();
//
//        Action artifact1_return = drive.actionBuilder(new Pose2d(PPG_RED_ARTIFACT.x, PPG_RED_ARTIFACT.y-ARTIFACT_DIST-10, RED_ARTIFACT_ANGLE+Math.toRadians(10)))
//
//                .strafeToLinearHeading(RED_CLOSE_SHOOT, RED_CLOSE_ANGLE+Math.toRadians(10))
////                .waitSeconds(0.85)
//
//                .build();
//
//
//        Action artifact2 = drive.actionBuilder(new Pose2d(RED_CLOSE_SHOOT.x, RED_CLOSE_SHOOT.y, RED_CLOSE_ANGLE+Math.toRadians(10)))
//                .strafeToLinearHeading(PGP_RED_ARTIFACT, RED_ARTIFACT_ANGLE)
//                .setTangent(Math.PI/2)
//                .lineToY(PGP_RED_ARTIFACT.y-ARTIFACT_DIST-17)
//
//                .build();
//
//        Action artifact2_return = drive.actionBuilder(new Pose2d(PGP_RED_ARTIFACT.x, PGP_RED_ARTIFACT.y-ARTIFACT_DIST-17, RED_ARTIFACT_ANGLE))
//
//                .strafeTo(PGP_RED_ARTIFACT)
//                .strafeToLinearHeading(RED_CLOSE_SHOOT, RED_CLOSE_ANGLE+Math.toRadians(15))
//
//                .build();
//
//        Action preload_action = new ParallelAction(
//                preload,
//                subsystems.outtake.shoot_close()
//        );
//
//
//        waitForStart();
//        if (isStopRequested()) return;
//
//
//        Actions.runBlocking(
//                new SequentialAction(
//
////                       botActions.preloadInit(preload),
//
//                        subsystems.intake.intake(SHOOTER_TIME),
//                        subsystems.outtake.shoot_stop(),
//
////                       ================ Artifact 1 ===========================
//
//                        new ParallelAction(
//                                artifact1,
//
//                                subsystems.intake.intake(INTAKE_WAIT_TIME),
//                                subsystems.outtake.shoot_reverse(INTAKE_WAIT_TIME)
//                        ),
//
//                        subsystems.intake.stop(),
//                        subsystems.outtake.shoot_stop(),
//
//                        new ParallelAction(
//                                artifact1_return,
//                                subsystems.outtake.shoot_close()
//                        ),
////                        subsystems.outtake.shoot_stop(),
//
//                        new SequentialAction(
////                                subsystems.outtake.shoot_close(),
//                                subsystems.intake.intake(SHOOTER_TIME)
//                        ),
//
//                        subsystems.outtake.shoot_stop()
//
////                       ================ Artifact 2 ===========================
//
////                        new ParallelAction(
////                                artifact2,
////
////                                subsystems.intake.intake(INTAKE_WAIT_TIME+1),
////                                subsystems.outtake.shoot_reverse(INTAKE_WAIT_TIME+1)
////                        ),
////
////                        subsystems.intake.stop(),
////
////                        new ParallelAction(
////                                artifact2_return,
//////                                subsystems.intake.intakeReverse(0.5),
////                                subsystems.outtake.shoot_reverse(1)
////                        ),
////
////                        new SequentialAction(
////                                subsystems.outtake.shoot_close(),
////                                subsystems.intake.intake(SHOOTER_TIME)
////                        )
//
//                )
//        );
//
//
//    }
//
//}
