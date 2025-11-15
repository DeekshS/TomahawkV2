//package org.firstinspires.ftc.teamcode.teleop;
//
//import com.acmerobotics.dashboard.FtcDashboard;
//import com.acmerobotics.dashboard.config.Config;
//import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.util.ElapsedTime;
//
//import org.firstinspires.ftc.teamcode.PIDController;
//import org.firstinspires.ftc.teamcode.subsystems.Outtake;
//
//@TeleOp
//@Config
//public class VelocityTest extends LinearOpMode {
//
//    public static double FAR_VELOCITY = 2380;
//    public static double P = 8.25, I = 0, D = 0, V = 0.47;
//
//    Outtake flywheel;
//
//    public void runOpMode() {
//        flywheel = new Outtake(this);
//        PIDController controller = new PIDController(P, I, D, V, FAR_VELOCITY, 1);
//
//        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
//
//
//        waitForStart();
//        if (isStopRequested()) return;
//
//        while (opModeIsActive()) {
//            double currentVelocity = Math.abs(flywheel.getVelocity());
//            double error = FAR_VELOCITY - currentVelocity;
//            double pidOutput = controller.update(error);
//
//            telemetry.addData("Error", error);
//            telemetry.addData("Velocity", currentVelocity);
//            telemetry.addData("Set point", FAR_VELOCITY);
//            telemetry.addData("PID Output", pidOutput);
//
//            controller.Kp = P;
//            controller.Ki = I;
//            controller.Kd = D;
//            controller.Kv = V;
//
//
//            flywheel.setVelocity(pidOutput);
//            telemetry.update();
//
//            sleep(10);
//        }
//    }
//
//
//}