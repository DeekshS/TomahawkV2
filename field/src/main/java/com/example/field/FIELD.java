package com.example.field;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;

public interface FIELD {


    double intake = 0;
    double shoot = 2;

    //-------------------------------Angles------------------------------------------

    //RED
    double RED_CLOSE_ANGLE = Math.toRadians(-90);
    double RED_FAR_ANGLE = Math.toRadians(90);
    double RED_ARTIFACT_ANGLE = Math.toRadians(270);

    //BLUE
    double BLUE_CLOSE_ANGLE = Math.toRadians(90);
    double BLUE_FAR_ANGLE = Math.toRadians(117);
    double BLUE_ARTIFACT_ANGLE = Math.toRadians(90);

    //-------------------------------Coordinates------------------------------------------

    // ======Artifact Length======
    double ARTIFACT_DIST = 36+5;
    double HP_ARTIFACT_DIST = 62;
    // ======RED ARTIFACTS======
    Vector2d GPP_RED_ARTIFACT = new Vector2d(-36, -25);
    Vector2d PGP_RED_ARTIFACT = new Vector2d(-12, -25);
    Vector2d PPG_RED_ARTIFACT = new Vector2d(12, -54);
    Vector2d HP_RED_ARTIFACT = new Vector2d(-60,58);


    // ======RED Shooting Locations======
    Vector2d RED_CLOSE_SHOOT = new Vector2d(12, -10);
    Pose2d RED_FAR_SHOOT = new Pose2d(-61.25, -5, Math.toRadians(0));

    // ======BLUE ARTIFACTS======
    Vector2d GPP_BLUE_ARTIFACT = new Vector2d(-62, 24);
    Vector2d PGP_BLUE_ARTIFACT = new Vector2d(-34, 24);
    Vector2d PPG_BLUE_ARTIFACT = new Vector2d(3, 48+8);
    Vector2d HP_BLUE_ARTIFACT = new Vector2d(-46.5,-52);


    // ======Blue Shooting Locations======
    Vector2d BLUE_CLOSE_SHOOT = new Vector2d(5,7);
    Vector2d BLUE_FAR_SHOOT = new Vector2d(-15, -58);


    // ======Gates======
    Vector2d BLUE_GATE = new Vector2d(-12, 66);
    Vector2d RED_GATE = new Vector2d(-12, -66);

    // ======STARTING POSITIONS======
    Pose2d RED_FAR_START = new Pose2d(-61.25, -5, Math.toRadians(0));

    Pose2d RED_CLOSE_START = new Pose2d(57, -45, Math.toRadians(-233-90-180));

    Pose2d BLUE_FAR_START = new Pose2d(-15.735, -63, Math.toRadians(90));

    Pose2d BLUE_CLOSE_START = new Pose2d(57, 45, Math.toRadians(323));

    Pose2d BLUE_GOAL_START = new Pose2d(-47.5, 51.5,  Math.toRadians(323));

}