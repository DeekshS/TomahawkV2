package org.firstinspires.ftc.teamcode.teleop;

import org.firstinspires.ftc.teamcode.subsystems.DriveTrain;
import org.firstinspires.ftc.teamcode.teleop.ParentTeleOp;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class FCTeleOp extends ParentTeleOp {
    public FCTeleOp() {
        super(DriveTrain.State.FIELDCENTRIC);
    }
}