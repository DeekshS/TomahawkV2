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
public class Blue10 extends LinearOpMode implements FIELD {

    public void runOpMode() throws InterruptedException {

        Subsystems subsystems = new Subsystems(this);

        MecanumDrive drive = new MecanumDrive(hardwareMap, BLUE_CLOSE_START);


        waitForStart();
        if (isStopRequested()) return;

        Actions.runBlocking(
            drive.actionBuilder(BLUE_CLOSE_START)
                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)

//              YOU CAN UNCOMMENT THIS AND TEST IT IF IT DOESNT WORK DW ABOUT IT

//              .stopAndAdd(subsystems.outtake.shoot_close())
//              .stopAndAdd(subsystems.intake.intake(2))


                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
//              .stopAndAdd(subsystems.intake.intake(5))
                .setTangent(Math.PI/2)
                .lineToYLinearHeading(PPG_BLUE_ARTIFACT.y+ARTIFACT_DIST, BLUE_ARTIFACT_ANGLE)
                .waitSeconds(intake)
//                //gate
                .setTangent(Math.PI/2)
                .strafeTo(new Vector2d(BLUE_GATE.x + 10, BLUE_GATE.y))

                //Score ARTIFACT_1
                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
//                        .stopAndAdd(subsystems.outtake.shoot_close())
//                        .stopAndAdd(subsystems.intake.intake(3))
                .waitSeconds(shoot)

//                //ARTIFACT_2
                .setTangent(Math.PI)
                .splineToSplineHeading(new Pose2d(PGP_BLUE_ARTIFACT.x, PGP_BLUE_ARTIFACT.y+30, Math.toRadians(90)), BLUE_ARTIFACT_ANGLE)
                .waitSeconds(intake)

//              //Score ARTIFACT_2
                .setReversed(true)
                .splineToLinearHeading(new Pose2d(BLUE_CLOSE_SHOOT.x, BLUE_CLOSE_SHOOT.y, BLUE_CLOSE_ANGLE), Math.toRadians(-45))
                .waitSeconds(shoot)

//              //ARTIFACT_3
                .setTangent(Math.PI)
                .splineToSplineHeading(new Pose2d(GPP_BLUE_ARTIFACT.x, GPP_BLUE_ARTIFACT.y+30, Math.toRadians(90)), BLUE_ARTIFACT_ANGLE)
//              .waitSeconds(intake)

//              //Score ARTIFACT_3
                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
                .waitSeconds(shoot)
//                //Out of launch line
                .strafeToLinearHeading(new Vector2d(BLUE_CLOSE_SHOOT.x-15, BLUE_CLOSE_SHOOT.y), BLUE_CLOSE_ANGLE)


                .build()
        );


    }

}
