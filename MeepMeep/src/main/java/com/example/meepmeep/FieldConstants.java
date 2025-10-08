package com.example.meepmeep;
import com.acmerobotics.roadrunner.Vector2d;

import java.util.Map;

public interface FieldConstants {

    //Timings

    double intake_drop = 0.2;
    double shoot = 2;

    //Angles
    double red_goal_angle = Math.toRadians(45);
    double red_far_angle = Math.toRadians(63);
    double red_artifact_angle = Math.toRadians(0);
    double blue_artifact_angle = Math.toRadians(180);

    //Coordinates

    //Blue Side
    Vector2d gpp_red = new Vector2d(30.5, -36);
    Vector2d pgp_red = new Vector2d(30.5, -12);
    Vector2d ppg_red = new Vector2d(30.5, 12);

    //Red Side
    Vector2d gpp_blue = new Vector2d(-30.5, -36);
    Vector2d pgp_blue = new Vector2d(-30.5, -12);
    Vector2d ppg_blue = new Vector2d(-30.5, 12);

    //Shooting Locations (Red)
    Vector2d red_goal_pos = new Vector2d(12,12);
    Vector2d red_far_pos = new Vector2d(12, -60);

    Point other = new Point(10, 10, Math.PI);


    class Point {

        public double x, y, theta;

        public Point(double x, double y, double theta) {
            this.x = x; this.y = y; this.theta = theta;
        }
    }
}


