package com.example.meepmeep;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;

public interface FieldConstants {

    //-------------------------------Timings------------------------------------------

    double intake = 0.2;
    double shoot = 2;

    //-------------------------------Angles------------------------------------------

    //RED
    double RED_CLOSE_ANGLE = Math.toRadians(135);
    double RED_FAR_ANGLE = Math.toRadians(63);
    double RED_ARTIFACT_ANGLE = Math.toRadians(0);

    //BLUE
    double BLUE_CLOSE_ANGLE = Math.toRadians(225);
    double BLUE_FAR_ANGLE = Math.toRadians(117);
    double BLUE_ARTIFACT_ANGLE = Math.toRadians(180);

    //-------------------------------Coordinates------------------------------------------

    // ======Artifact Length======
    double ARTIFACT_DIST = 56;
    double HP_ARTIFACT_DIST = 62;
    // ======RED ARTIFACTS======
    Vector2d GPP_RED_ARTIFACT = new Vector2d(30.5, -36);
    Vector2d PGP_RED_ARTIFACT = new Vector2d(30.5, -12);
    Vector2d PPG_RED_ARTIFACT = new Vector2d(30.5, 12);
    Vector2d HP_RED_ARTIFACT = new Vector2d(46.5,-52);


    // ======RED Shooting Locations======
    Vector2d RED_CLOSE_SHOOT = new Vector2d(10,12);
    Vector2d RED_FAR_SHOOT = new Vector2d(15, -58);

    // ======BLUE ARTIFACTS======
    Vector2d GPP_BLUE_ARTIFACT = new Vector2d(-30.5, -36);
    Vector2d PGP_BLUE_ARTIFACT = new Vector2d(-30.5, -12);
    Vector2d PPG_BLUE_ARTIFACT = new Vector2d(-30.5, 12);
    Vector2d HP_BLUE_ARTIFACT = new Vector2d(-46.5,-52);


    // ======Blue Shooting Locations======
    Vector2d BLUE_CLOSE_SHOOT = new Vector2d(-10,12);
    Vector2d BLUE_FAR_SHOOT = new Vector2d(-15, -58);


    // ======Gates======
    Vector2d BLUE_GATE = new Vector2d(-54, 0);
    Vector2d RED_GATE = new Vector2d(54, 0);

    // ======STARTING POSITIONS======
    Pose2d RED_FAR_START = new Pose2d(15.735, -63, Math.toRadians(90));

    Pose2d RED_CLOSE_START = new Pose2d(32, 63, Math.toRadians(0));

    Pose2d BLUE_FAR_START = new Pose2d(-15.735, -63, Math.toRadians(90));

    Pose2d BLUE_CLOSE_START = new Pose2d(-32, 63, Math.toRadians(-90));

    Pose2d BLUE_GOAL_START = new Pose2d(-47.5, 51.5,  Math.toRadians(323));

}