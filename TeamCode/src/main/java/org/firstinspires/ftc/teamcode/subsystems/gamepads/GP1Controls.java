package subsystems.gamepads;

import java.util.Map;
import com.qualcomm.robotcore.hardware.Gamepad;
import teleop.ParentTeleOp;


public class GP1Controls {
    static Gamepad gamepad1 = ParentTeleOp.globalGamepad1;
    static Map<binds, Button> controls = Map.of(

            binds.INTAKE_EXTEND_MACRO, new Button(() -> gamepad1.right_bumper),

            binds.INTAKE_RETRACT_MACRO, new Button(() -> gamepad1.left_bumper)

    );

    enum binds {
        INTAKE_EXTEND_MACRO, INTAKE_RETRACT_MACRO
    }
}

