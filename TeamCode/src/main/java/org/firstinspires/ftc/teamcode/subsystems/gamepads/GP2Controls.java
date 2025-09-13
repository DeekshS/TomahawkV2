package subsystems.gamepads;

import java.util.EnumMap;
import java.util.Map;
import com.qualcomm.robotcore.hardware.Gamepad;
import teleop.ParentTeleOp;


public class GP2Controls {
    static Gamepad gamepad2 = ParentTeleOp.globalGamepad2;
    static Map<binds, Button> controls = Map.of(

            binds.OUTTAKE_EXTEND_MACRO, new Button(() -> gamepad2.right_bumper),

            binds.OUTTAKE_RETRACT_MACRO, new Button(() -> gamepad2.left_bumper),

            binds.CLAW_TOGGLE, new Button(() -> gamepad2.a),

            binds.INTAKE_TOGGLE, new Button(() -> gamepad2.a),

            binds.OUTTAKE_TOGGLE, new Button(() -> gamepad2.b)

    );
    public enum binds {
        OUTTAKE_EXTEND_MACRO, OUTTAKE_RETRACT_MACRO, CLAW_TOGGLE, INTAKE_TOGGLE, OUTTAKE_TOGGLE
    }
}

