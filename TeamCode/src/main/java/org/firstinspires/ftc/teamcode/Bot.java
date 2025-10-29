package org.firstinspires.ftc.teamcode;


import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.subsystems.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;
import org.firstinspires.ftc.teamcode.subsystems.Subsystems;
import org.firstinspires.ftc.teamcode.subsystems.Turret;


public class Bot {

    public Subsystems subsystems;
    LinearOpMode mode;

    Toggle outtakeToggle = new Toggle();
    Boolean outtakeUpdateLoop = false;

    Toggle resetIMUToggle = new Toggle();
    Toggle velocityToggle = new Toggle();


    public Bot(LinearOpMode mode) {
        this.mode = mode;
        this.mode.telemetry = new MultipleTelemetry(this.mode.telemetry, FtcDashboard.getInstance().getTelemetry());
        this.subsystems = new Subsystems(mode);

    }

    public void update() {

        subsystems.driveTrain.update();

//        if (mode.gamepad2.triangle) {
//            subsystems.turret.setState(Turret.State.LARGE_BLUE);
////          // change velocity
//        }
//
//        if (mode.gamepad2.circle) {
//            subsystems.turret.setState(Turret.State.SMALL_BLUE);
//
//        }

        if (mode.gamepad2.dpad_left) {
            subsystems.turret.setState(Turret.State.LEFT);
        }

        if (mode.gamepad2.dpad_right) {
            subsystems.turret.setState(Turret.State.RIGHT);
        }

        if (mode.gamepad2.dpad_up) {
            subsystems.turret.setState(Turret.State.HP);
        }


        if (outtakeToggle.get(mode.gamepad2.left_stick_button)) {
            outtakeUpdateLoop = !outtakeUpdateLoop;
        }

        if (mode.gamepad1.left_trigger > 0) {
            subsystems.intake.setState(Intake.State.REVERSE);
        }

        else if (mode.gamepad1.right_trigger > 0) {
            subsystems.intake.setState(Intake.State.INTAKE);
            subsystems.outtake.setState(Outtake.State.REVERSE);
        }

        else {
            subsystems.intake.setState(Intake.State.REST);
        }


        if (velocityToggle.get(mode.gamepad2.a)) {
            subsystems.outtake.toggleIsFar();
        }

        subsystems.outtake.setState(outtakeUpdateLoop ? Outtake.State.MOVING : Outtake.State.NONE);


        subsystems.outtake.addTelemetry();
        mode.telemetry.addLine("\n");
        subsystems.turret.addTelemetry();
        mode.telemetry.update();


    }

}
