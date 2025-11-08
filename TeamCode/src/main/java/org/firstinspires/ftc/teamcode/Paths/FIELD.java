package org.firstinspires.ftc.teamcode.Paths;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;

public interface FIELD {


    double intake = 0;
    double shoot = 2;

    //-------------------------------Angles------------------------------------------

    //RED
    double RED_CLOSE_ANGLE = Math.toRadians(-50);
    double RED_FAR_ANGLE = Math.toRadians(325);
    double RED_ARTIFACT_ANGLE = Math.toRadians(272);

    //BLUE
    double BLUE_CLOSE_ANGLE = Math.toRadians(45);
    double BLUE_FAR_ANGLE = Math.toRadians(117);
    double BLUE_ARTIFACT_ANGLE = Math.toRadians(90);

    //-------------------------------Coordinates------------------------------------------

    // ======Artifact Length======
    double ARTIFACT_DIST = 31;
    double HP_ARTIFACT_DIST = 62;
    // ======RED ARTIFACTS======
    Vector2d GPP_RED_ARTIFACT = new Vector2d(62, -30);
    Vector2d PGP_RED_ARTIFACT = new Vector2d(-27, -6); //-4
    Vector2d PPG_RED_ARTIFACT = new Vector2d(2, -4);
    Vector2d HP_RED_ARTIFACT = new Vector2d(-46.5,52);


    // ======RED Shooting Locations======
    Vector2d RED_CLOSE_SHOOT = new Vector2d(0,0);
    Vector2d RED_FAR_SHOOT = new Vector2d(-50, -10);

    // ======BLUE ARTIFACTS======
    Vector2d PPG_BLUE_ARTIFACT = new Vector2d(-10, 6);
    Vector2d PGP_BLUE_ARTIFACT = new Vector2d(-36, 28);
    Vector2d GPP_BLUE_ARTIFACT = new Vector2d(-62, 40);

    Vector2d HP_BLUE_ARTIFACT = new Vector2d(-46.5,-52);


    // ======Blue Shooting Locations======
    Vector2d BLUE_CLOSE_SHOOT = new Vector2d(7,5);
    Vector2d BLUE_FAR_SHOOT = new Vector2d(-15, -58);


    // ======Gates======
    Vector2d BLUE_GATE = new Vector2d(-12, 66);
    Vector2d RED_GATE = new Vector2d(-12, -66);

    // ======STARTING POSITIONS======
    Pose2d RED_FAR_START = new Pose2d(-48-14.5, -8, Math.toRadians(90));

    Pose2d RED_CLOSE_START = new Pose2d(57, -45, Math.toRadians(-233-90));

    Pose2d BLUE_FAR_START = new Pose2d(-15.735, -63, Math.toRadians(90));

    Pose2d BLUE_CLOSE_START = new Pose2d(57, 45, Math.toRadians(323));

    Pose2d BLUE_GOAL_START = new Pose2d(-47.5, 51.5,  Math.toRadians(323));

}