package com.example.meepmeep;
import com.acmerobotics.roadrunner.Vector2d;

public interface FieldConstants {

    //Timings

    double intake_drop = 0.2;
    double shoot = 2;

    //Angles
    double red_goal_angle = Math.toRadians(45);
    double red_far_angle = Math.toRadians(63);
    double red_artifact_angle = Math.toRadians(0);
    double blue_artifact_angle = Math.toRadians(180);

    //-------------------------------Coordinates------------------------------------------

    //RED SIDE
    Vector2d GPP_RED_ARTIFACT = new Vector2d(30.5, -36);
    Vector2d PGP_RED_ARTIFACT = new Vector2d(30.5, -12);
    Vector2d PPG_RED_ARTIFACT = new Vector2d(30.5, 12);


    // RED Shooting Locations
    Vector2d RED_CLOSE_SHOOT = new Vector2d(12,12);
    Vector2d RED_FAR_SHOOT = new Vector2d(16, -54);

}