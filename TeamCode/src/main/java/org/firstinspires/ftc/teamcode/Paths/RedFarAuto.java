//package org.firstinspires.ftc.teamcode.Paths;
//
//import com.acmerobotics.dashboard.config.Config;
//import com.acmerobotics.roadrunner.Action;
//import com.acmerobotics.roadrunner.InstantAction;
//import com.acmerobotics.roadrunner.ParallelAction;
//import com.acmerobotics.roadrunner.Pose2d;
//import com.acmerobotics.roadrunner.SequentialAction;
//import com.acmerobotics.roadrunner.SleepAction;
//import com.acmerobotics.roadrunner.TimeTrajectory;
//import com.acmerobotics.roadrunner.ftc.Actions;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//
//import org.firstinspires.ftc.teamcode.autonomous.MecanumDrive;
//import org.firstinspires.ftc.teamcode.subsystems.Subsystems;
//import org.firstinspires.ftc.teamcode.subsystems.Turret;
//
//@Autonomous
//@Config
//public class RedFarAuto extends LinearOpMode implements FIELD {
//
//    public static double INTAKE_WAIT_TIME = 3;
//    public static double SHOOTER_TIME = 2.5;
//
//
//    public void runOpMode() throws InterruptedException {
//
//        Subsystems subsystems = new Subsystems(this);
//
//        MecanumDrive drive = new MecanumDrive(hardwareMap, RED_FAR_START);
//
////        Action human = drive.actionBuilder(new Pose2d(RED_FAR_START.y RED_FAR_ANGLE))
//            .strafeTo(HP_RED_ARTIFACT)
//            .build();
//
//
//        waitForStart();
//        if (isStopRequested()) return;
//
//
//        Actions.runBlocking(
//            new SequentialAction(
//
//                subsystems.turret.turretRed(),
//                subsystems.outtake.shoot_far(),
//                subsystems.intake.intake(SHOOTER_TIME),
//                subsystems.outtake.shoot_stop(),
//                human,
//                subsystems.intake.intake(32)
//            )
//        );
//
//
//    }
//
//}
