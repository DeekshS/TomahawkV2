package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.Bot.State.INTAKE;
import static org.firstinspires.ftc.teamcode.Bot.State.TRANSFER;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.subsystems.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;
import org.firstinspires.ftc.teamcode.subsystems.Subsystems;

import java.util.ArrayList;
import java.util.List;

public class Bot {

    public Subsystems subsystems;
    LinearOpMode mode;

    private List<State> states = List.of(State.INTAKE, State.TRANSFER, State.SHOOT);

    Toggle outtakeToggle = new Toggle();
    Toggle resetIMUToggle = new Toggle();
    Toggle velocityToggle = new Toggle();


    public Bot(LinearOpMode mode) {
        this.mode = mode;
        this.mode.telemetry = new MultipleTelemetry(this.mode.telemetry, FtcDashboard.getInstance().getTelemetry());
        this.subsystems = new Subsystems(mode);

    }

    public void update() {

        subsystems.driveTrain.update();

        if (outtakeToggle.get(mode.gamepad2.left_stick_button)) {
            if (subsystems.outtake.getState() == Outtake.State.MOVING) {
                subsystems.outtake.setState(Outtake.State.NONE);
            } else {
                subsystems.outtake.setState(Outtake.State.MOVING);
            }
        }

        if (mode.gamepad1.left_trigger > 0) {
            subsystems.intake.setState(Intake.State.REVERSE);
        }

        if (mode.gamepad1.right_trigger > 0) {
            subsystems.intake.setState(Intake.State.INTAKE);
        }

        else {
            subsystems.intake.setState(Intake.State.REST);
        }


        if (mode.gamepad1.left_stick_button) {
            subsystems.driveTrain.resetIMU();
            mode.gamepad1.rumble(100);
        }


        if (mode.gamepad1.right_stick_button) {
            subsystems.driveTrain.s = DriveTrain.State.ROBOTCENTRIC;
        }

        if (velocityToggle.get(mode.gamepad2.a)) {
            subsystems.outtake.isFar = !subsystems.outtake.isFar;
        }




        subsystems.outtake.addTelemetry();
        mode.telemetry.update();


    }


    public enum State {
        INTAKE,
        TRANSFER,
        SHOOT
    }

}
