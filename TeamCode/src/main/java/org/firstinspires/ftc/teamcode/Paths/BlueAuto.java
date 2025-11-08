package org.firstinspires.ftc.teamcode.Paths;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.autonomous.MecanumDrive;
import org.firstinspires.ftc.teamcode.subsystems.Subsystems;

@Autonomous
public class BlueAuto extends LinearOpMode implements FIELD {

    public static double INTAKE_WAIT_TIME = 3;
    public static double SHOOTER_TIME = 2.5;

    public static int ARTIFACT_SHOOT_VEL = 1765;


    public void runOpMode() throws InterruptedException {

        Subsystems subsystems = new Subsystems(this);

        MecanumDrive drive = new MecanumDrive(hardwareMap, BLUE_CLOSE_START);

        Action preload = drive.actionBuilder(BLUE_CLOSE_START)
                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE+Math.toRadians(5))
                .build();

        Action artifact1 = drive.actionBuilder(new Pose2d(BLUE_CLOSE_SHOOT.x, BLUE_CLOSE_SHOOT.y, BLUE_CLOSE_ANGLE+Math.toRadians(5)))
//                .strafeToLinearHeading(PPG_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE+Math.toRadians(10))
                .strafeToLinearHeading(PPG_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
                .setTangent(Math.PI/2)
                .lineToY(PPG_BLUE_ARTIFACT.y+ARTIFACT_DIST+22, new TranslationalVelConstraint(90))

                .build();

        Action artifact1_return = drive.actionBuilder(new Pose2d(PPG_BLUE_ARTIFACT.x, PPG_BLUE_ARTIFACT.y+ARTIFACT_DIST+12, BLUE_ARTIFACT_ANGLE-Math.toRadians(10)))

                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE-Math.toRadians(11))
//                .waitSeconds(0.85)

                .build();


        Action artifact2 = drive.actionBuilder(new Pose2d(BLUE_CLOSE_SHOOT.x, BLUE_CLOSE_SHOOT.y, BLUE_CLOSE_ANGLE-Math.toRadians(12)))
                .strafeToLinearHeading(PGP_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
                .setTangent(Math.PI/2)
                .lineToY(PGP_BLUE_ARTIFACT.y-ARTIFACT_DIST-25, new TranslationalVelConstraint(90))

                .build();

        Action artifact2_return = drive.actionBuilder(new Pose2d(PGP_BLUE_ARTIFACT.x, PGP_BLUE_ARTIFACT.y-ARTIFACT_DIST-21, BLUE_ARTIFACT_ANGLE))

                .strafeTo(PGP_BLUE_ARTIFACT)
//                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE+Math.toRadians(13))
                .setTangent(180)
                .splineTo(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE-Math.toRadians(13))

                .build();

        waitForStart();
        if (isStopRequested()) return;




        Actions.runBlocking(
                new SequentialAction(

                        new ParallelAction(
                                preload,
                                subsystems.outtake.shoot_close()
                        ),

                        subsystems.intake.intake(SHOOTER_TIME),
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
                        )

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




    }

}
