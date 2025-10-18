package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.util.ElapsedTime;

public class PIDController {

    public double Kp;
    public double Ki;
    public double Kd;
    public double Kv;

    public double tolerance;

    private double lastError;
    private double integralSum;
    public double setPoint;

    private ElapsedTime pidTimer = new ElapsedTime();

    public PIDController(double Kp, double Ki, double Kd, double Kv, double setPoint, double tolerance) {

        this.Kp = Kp;
        this.Ki = Ki;
        this.Kd = Kd;
        this.Kv = Kv;

        this.setPoint = setPoint;
        this.tolerance = tolerance;

    }

    public double update(double error) {

        if (Math.abs(error) <= tolerance) {
            return 0;
        }

        double deltaTime = pidTimer.seconds();
        pidTimer.reset();

        double derivative = (error - lastError) / deltaTime;

        double output = (Kp * error) + (Kv * setPoint) + (Kd * derivative);

//        integralSum += error * deltaTime;
        lastError = error;

        return output;


    }





}
