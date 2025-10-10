package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.PIDController;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;

@TeleOp
public class VelocityTest extends LinearOpMode {

    public static double velocity = 3000;

    public static double P = 1, I, D;

    public void runOpMode() {

        Outtake flywheel = new Outtake(this);
        PIDController controller = new PIDController(P, I, D,1);

        waitForStart();
        if (isStopRequested()) return;

        while (opModeIsActive()) {

            double error = velocity - flywheel.getVelocity();
            flywheel.setVelocity(velocity);

            telemetry.addData("Error", error);
            telemetry.addData("Velocity", flywheel.getVelocity());
            telemetry.addData("Set point", velocity);

            controller.Kp = P;
            controller.Ki = I;
            controller.Kd = D;


        }
    }
}
