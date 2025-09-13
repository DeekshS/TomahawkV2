package org.firstinspires.ftc.teamcode.subsystems.gamepads;

import java.util.Map;
import org.firstinspires.ftc.teamcode.subsystems.gamepads.Button;
import com.qualcomm.robotcore.hardware.Gamepad;
import org.firstinspires.ftc.teamcode.teleop.ParentTeleOp;


public class GP1Controls {
    static Gamepad gamepad1 = ParentTeleOp.globalGamepad1;
    static Map<binds, Button> controls = Map.of(

            binds.EXAMPLE, new Button(() -> gamepad1.right_bumper)

    );

    enum binds {
        EXAMPLE
    }
}

