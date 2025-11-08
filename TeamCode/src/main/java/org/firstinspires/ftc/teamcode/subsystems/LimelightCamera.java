package org.firstinspires.ftc.teamcode.subsystems;

import com.acmerobotics.dashboard.FtcDashboard;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

public class LimelightCamera {

    LinearOpMode mode;

    Limelight3A limelight;


    public LimelightCamera(LinearOpMode mode) {
        mode = this.mode;

        limelight = mode.hardwareMap.get(Limelight3A.class, "ll");
        mode.telemetry.setMsTransmissionInterval(11);

        limelight.pipelineSwitch(0);
        limelight.start();

        FtcDashboard.getInstance().startCameraStream(limelight, 30);
    }

    public void addTelemetry() {

        LLResult result = limelight.getLatestResult();

        if (result != null && result.isValid()) {
            Pose3D botPose = result.getBotpose();
            mode.telemetry.addData("tx", result.getTx());
            mode.telemetry.addData("ty", result.getTy());
            mode.telemetry.addData("Bot Pose", botPose.toString());
        }

    }
}
