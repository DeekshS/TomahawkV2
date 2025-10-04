package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.util.ElapsedTime;

public class PIDController {

    public double Kp;
    public double Ki;
    public double Kd;

    public double tolerance;

    private double lastError;
    private double integralSum;

    private ElapsedTime pidTimer = new ElapsedTime();

    public PIDController(double Kp, double Ki, double Kd, double tolerance) {

        this.Kp = Kp;
        this.Ki = Ki;
        this.Kd = Kd;

        this.tolerance = tolerance;

    }

    public double update(double error) {

        if (Math.abs(error) <= tolerance) {
            return 0;
        }

//        double deltaTime = pidTimer.seconds();
//        pidTimer.reset();

//        double derivative = (error - lastError) / deltaTime;

        double output = (Kp * error);

//        integralSum += error * deltaTime;
//        lastError = error;

        return output;


    }





}
