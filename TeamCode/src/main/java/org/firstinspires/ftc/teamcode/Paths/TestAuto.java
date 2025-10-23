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

        TrajectoryActionBuilder path1 = drive.actionBuilder(BLUE_CLOSE_START)
                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE);

//                .strafeToLinearHeading(PPG_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
//                .strafeToLinearHeading(new Vector2d(-30.5+24, 48), Math.PI/2)
////                .waitSeconds(intake)
////                //gate
//                .setTangent(0)
//                .splineToLinearHeading(new Pose2d(2, 54, BLUE_ARTIFACT_ANGLE), Math.toRadians(90))





        waitForStart();
        if (isStopRequested()) return;

//        Actions.runBlocking(
//                new SequentialAction(
//                        new ParallelAction(
//                                path1.build(),
//                                subsystems.outtake.shoot_close()
//                        ),
//                        subsystems.intake.intake(2.5)
//                )
//        );



        Actions.runBlocking(
                drive.actionBuilder(BLUE_CLOSE_START)
                        .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
                        .stopAndAdd(subsystems.outtake.shoot_close())
                        .stopAndAdd(subsystems.intake.intake(2))


                        .strafeToLinearHeading(PPG_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
                        .strafeToLinearHeading(new Vector2d(-30.5+24, 48), Math.PI/2)
                        .build()
        );


    }

}
