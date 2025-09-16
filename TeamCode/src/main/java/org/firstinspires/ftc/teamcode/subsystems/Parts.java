package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.configuration.WebcamConfiguration;

import org.firstinspires.ftc.teamcode.teleop.ParentTeleOp;

public class Parts {
    // this class is intended solely to hold all of the names of the motors and servos on the robot
    private static final HardwareMap hardwareMap = ParentTeleOp.globalHardwareMap;
    public static final DcMotorEx FL = hardwareMap.get(DcMotorEx.class, "fl");
    public static final DcMotorEx FR = hardwareMap.get(DcMotorEx.class, "fr");
    public static final DcMotorEx BL = hardwareMap.get(DcMotorEx.class, "bl");
    public static final DcMotorEx BR = hardwareMap.get(DcMotorEx.class, "br");
    public static final DcMotorEx Outtake1 = hardwareMap.get(DcMotorEx.class, "outtake1");
    public static final DcMotorEx Outtake2 = hardwareMap.get(DcMotorEx.class, "outtake2");

//    public static final WebcamConfiguration webcam = ;
}
