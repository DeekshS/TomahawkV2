package org.firstinspires.ftc.teamcode.subsystems;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

public class LimelightCamera {

    LinearOpMode mode;

    Limelight3A limelight;

    public LimelightCamera(LinearOpMode linearMode, Limelight3A ll) {
        mode = linearMode;

        limelight = ll;

        mode.telemetry.setMsTransmissionInterval(11);

        limelight.pipelineSwitch(0);

        linearMode.telemetry = new MultipleTelemetry(linearMode.telemetry, FtcDashboard.getInstance().getTelemetry());
        FtcDashboard.getInstance().startCameraStream(limelight, 80);

        limelight.start();

    }

    public void addTelemetry() {

        LLResult result = limelight.getLatestResult();

        if (result != null && result.isValid()) {
            Pose3D botpose = result.getBotpose();
            mode.telemetry.addData("tx", result.getTx());
            mode.telemetry.addData("ty", result.getTy());
            mode.telemetry.addData("Bot Pose", botpose.toString());
        }

    }
}
