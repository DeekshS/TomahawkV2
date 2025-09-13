package teleop;
import subsystems.DriveTrain;
import subsystems.Robot;
import subsystems.gamepads.GamePad1;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class FCTeleOp extends ParentTeleOp {
    public FCTeleOp() {
        super(DriveTrain.State.FIELDCENTRIC);
    }
}