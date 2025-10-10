package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.Bot.State.INTAKE;
import static org.firstinspires.ftc.teamcode.Bot.State.TRANSFER;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;
import org.firstinspires.ftc.teamcode.subsystems.Subsystems;

import java.util.ArrayList;
import java.util.List;

public class Bot {

    public Subsystems subsystems;
    LinearOpMode mode;

    private List<State> states = List.of(State.INTAKE, State.TRANSFER, State.SHOOT);

    public Bot(LinearOpMode mode) {
        this.mode = mode;
        this.subsystems = new Subsystems(mode);
    }

    public void update() {

//        subsystems.outtake.setState(Outtake.State.MOVING);
        subsystems.outtake.addTelemetry();
        mode.telemetry.update();

    }



    public enum State {
        INTAKE,
        TRANSFER,
        SHOOT
    }

}
