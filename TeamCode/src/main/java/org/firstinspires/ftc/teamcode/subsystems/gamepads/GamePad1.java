package subsystems.gamepads;

import static subsystems.gamepads.GP1Controls.controls;
import subsystems.gamepads.GP1Controls.binds;
import subsystems.Extendo;
import subsystems.Intake;
import subsystems.Robot;
import teleop.ParentTeleOp;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;


public class GamePad1 {
    private final HardwareMap hardwareMap = ParentTeleOp.globalHardwareMap;
    private final Gamepad gamepad1 = ParentTeleOp.globalGamepad1;
    private final Robot robot;
    private final IMU imu;

    public GamePad1() {
        this.robot = new Robot();
        this.imu = hardwareMap.get(IMU.class, "imu");
    }

    @SuppressWarnings("ConstantConditions")
    public void update() {
        // IMU Reset
        if (gamepad1.options) {
            imu.resetYaw();
        }

        // Intake Control
        if (controls.get(binds.INTAKE_EXTEND_MACRO).isPressed()) {
            robot.intakeExtendo.setState(Extendo.State.EXTENDING);
            robot.intake.setState(Intake.State.INTAKING);

        } else if (controls.get(binds.INTAKE_RETRACT_MACRO).isPressed()) {
            robot.intakeExtendo.setState(Extendo.State.RETRACTING);
            robot.intake.setState(Intake.State.LOADED);

        }
    }
}
