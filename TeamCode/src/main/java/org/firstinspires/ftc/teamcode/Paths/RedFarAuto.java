package org.firstinspires.ftc.teamcode.Paths;

import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.TimeTrajectory;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.autonomous.MecanumDrive;
import org.firstinspires.ftc.teamcode.subsystems.Subsystems;
import org.firstinspires.ftc.teamcode.subsystems.Turret;

@Autonomous
@Config
public class RedFarAuto extends LinearOpMode implements FIELD {

    public static double INTAKE_WAIT_TIME = 3;
    public static double SHOOTER_TIME = 2.5;


    public void runOpMode() throws InterruptedException {

        Subsystems subsystems = new Subsystems(this);

        MecanumDrive drive = new MecanumDrive(hardwareMap, RED_FAR_START);

        Action human = drive.actionBuilder(new Pose2d(RED_FAR_START.position.x, RED_FAR_START.position.y, RED_FAR_ANGLE))
            .strafeTo(HP_RED_ARTIFACT)
            .build();

        Action human_return = drive.actionBuilder(new Pose2d(HP_RED_ARTIFACT.x, HP_RED_ARTIFACT.y, RED_FAR_ANGLE))
            .strafeTo(new Vector2d(RED_FAR_START.position.x, RED_FAR_START.position.y))
            .build();

        Action artifact1 = drive.actionBuilder(new Pose2d(RED_FAR_SHOOT.x, RED_FAR_SHOOT.y, RED_FAR_ANGLE))
//                .strafeToLinearHeading(PPG_RED_ARTIFACT, RED_ARTIFACT_ANGLE+Math.toRadians(10))
            .strafeToLinearHeading(PPG_RED_ARTIFACT, RED_ARTIFACT_ANGLE)
            .setTangent(Math.PI/2)
            .lineToY(PPG_RED_ARTIFACT.y-ARTIFACT_DIST-22, new TranslationalVelConstraint(90))

            .build();

        Action artifact1_return = drive.actionBuilder(new Pose2d(PPG_RED_ARTIFACT.x, PPG_RED_ARTIFACT.y-ARTIFACT_DIST-12, RED_ARTIFACT_ANGLE+Math.toRadians(10)))

            .strafeToLinearHeading(RED_FAR_SHOOT, RED_FAR_ANGLE)
//                .waitSeconds(0.85)

            .build();


        Action artifact2 = drive.actionBuilder(new Pose2d(RED_FAR_SHOOT.x, RED_FAR_SHOOT.y, RED_FAR_ANGLE+Math.toRadians(12)))
            .strafeToLinearHeading(PGP_RED_ARTIFACT, RED_ARTIFACT_ANGLE)
            .setTangent(Math.PI/2)
            .lineToY(PGP_RED_ARTIFACT.y-ARTIFACT_DIST-25, new TranslationalVelConstraint(90))

            .build();

        Action artifact2_return = drive.actionBuilder(new Pose2d(PGP_RED_ARTIFACT.x, PGP_RED_ARTIFACT.y-ARTIFACT_DIST-21, RED_ARTIFACT_ANGLE))

            .strafeTo(PGP_RED_ARTIFACT)
            .setTangent(180)
            .splineTo(RED_FAR_SHOOT, RED_FAR_ANGLE+Math.toRadians(13))

            .build();




        waitForStart();
        if (isStopRequested()) return;


        Actions.runBlocking(
            new SequentialAction(
                subsystems.turret.turretRed(),
                subsystems.outtake.shoot_far(),
                subsystems.intake.intake(SHOOTER_TIME),
                subsystems.outtake.shoot_stop(),
                human,
                subsystems.intake.intake(3),
                human_return,
                subsystems.outtake.shoot_far(),
                subsystems.intake.intake(SHOOTER_TIME),
                subsystems.outtake.shoot_stop(),
                new ParallelAction(
                    artifact1,
                    subsystems.intake.intake(5)
                ),
                artifact1_return,
                subsystems.outtake.shoot_far(),
                subsystems.intake.intake(SHOOTER_TIME)
            )
        );


    }

}
