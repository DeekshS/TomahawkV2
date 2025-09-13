package teleop;
import subsystems.DriveTrain;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class RCTeleOp extends ParentTeleOp {
    public RCTeleOp() {
        super(DriveTrain.State.ROBOTCENTRIC);
    }
}