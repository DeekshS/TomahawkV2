package subsystems.gamepads;
import static subsystems.gamepads.GP2Controls.controls;

import subsystems.gamepads.GP2Controls.binds;
import subsystems.Claw;
import subsystems.Extendo;
import subsystems.Intake;
import subsystems.Robot;
import teleop.ParentTeleOp;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;


public class GamePad2 {
    private final HardwareMap hardwareMap = ParentTeleOp.globalHardwareMap;
    private final Gamepad gamepad1 = ParentTeleOp.globalGamepad2;
    private final Robot robot;
    private final IMU imu;

    // CORRESPONDING TOGGLES
    private boolean clawOpen = true;
    private boolean intaking = false;
    private boolean outtaking = false;

    public GamePad2() {
        this.robot = new Robot();
        this.imu = hardwareMap.get(IMU.class, "imu");
    }

    @SuppressWarnings("ConstantConditions")
    public void update() {
        // IMU Reset
        if (gamepad1.options) {
            imu.resetYaw();
        }

        // Outtake Control
        if (controls.get(binds.OUTTAKE_EXTEND_MACRO).isPressed()) {
            robot.claw.setState(Claw.State.CLOSED);
            robot.outtakeExtendo.setState(Extendo.State.EXTENDING);

        } else if (controls.get(binds.OUTTAKE_RETRACT_MACRO).isPressed()) {
            robot.claw.setState(Claw.State.OPEN);
            robot.intakeExtendo.setState(Extendo.State.RETRACTING);

        } else if (controls.get(binds.CLAW_TOGGLE).isPressed()) {
            if (clawOpen) robot.claw.setState(Claw.State.CLOSED);
            else robot.claw.setState(Claw.State.OPEN);
            clawOpen = !clawOpen;

        // Intake Control
        } else if (controls.get(binds.INTAKE_TOGGLE).isPressed()) {
            if (intaking) robot.intake.setState(Intake.State.MOTOROFF);
            else robot.intake.setState(Intake.State.MOTORINTAKING);
            intaking = !intaking;

        } else if (controls.get(binds.OUTTAKE_TOGGLE).isPressed()) {
            if (outtaking) robot.intake.setState(Intake.State.MOTOROFF);
            else robot.intake.setState(Intake.State.MOTOROUTTAKING);
            outtaking = !outtaking;
        }
    }
}
