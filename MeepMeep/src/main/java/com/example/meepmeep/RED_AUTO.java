package com.example.meepmeep;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class RED_AUTO implements FieldConstants {

    public enum pattern {
        PGP,
        GPP,
        PPG
    }

    public static void main(String[] args) {
        pattern MOTIF = pattern.PGP;

        boolean is_close = false;



        Vector2d SHOOTER_POS = is_close ? RED_CLOSE_SHOOT : RED_FAR_SHOOT;



        double SHOOTER_ANGLE = is_close ? RED_CLOSE_ANGLE : RED_FAR_ANGLE;

        Vector2d ARTIFACT_1 = is_close ? MOTIF == pattern.PGP ? PPG_RED_ARTIFACT : MOTIF == pattern.PPG ? PGP_RED_ARTIFACT : PGP_RED_ARTIFACT : MOTIF == pattern.PGP ? GPP_RED_ARTIFACT : MOTIF == pattern.PPG ? GPP_RED_ARTIFACT : PGP_RED_ARTIFACT;

        Vector2d ARTIFACT_2 = is_close ? MOTIF == pattern.PGP ? PGP_RED_ARTIFACT : MOTIF == pattern.PPG ? PPG_RED_ARTIFACT : GPP_RED_ARTIFACT : MOTIF == pattern.PGP ? HP_RED_ARTIFACT : MOTIF == pattern.GPP ? GPP_RED_ARTIFACT : PPG_RED_ARTIFACT;

        Pose2d START_POS = is_close == true ? RED_CLOSE_START: RED_FAR_START;

        Vector2d ARTIFACT_LENGTH = is_close ? new Vector2d(ARTIFACT_DIST, ARTIFACT_2.y) : MOTIF == pattern.PGP ? new Vector2d(HP_ARTIFACT_DIST, ARTIFACT_2.y) : new Vector2d(ARTIFACT_DIST, ARTIFACT_2.y);


        MeepMeep meepMeep = new MeepMeep(800);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                .setConstraints(70, 70, 2.5, 3, 18)
                .setDimensions(16.53, 18)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(RED_CLOSE_START)
                .strafeToLinearHeading(RED_CLOSE_SHOOT, RED_CLOSE_ANGLE)
                .setTangent(Math.PI/2)
                .lineToYLinearHeading(PPG_RED_ARTIFACT.y-ARTIFACT_DIST, RED_ARTIFACT_ANGLE)
//                .waitSeconds(intake)
//              //gate
                .setTangent(Math.PI/2)
                .strafeTo(new Vector2d(RED_GATE.x, RED_GATE.y))

                //Score ARTIFACT_1
                .strafeToLinearHeading(RED_CLOSE_SHOOT, RED_CLOSE_ANGLE)
                .waitSeconds(shoot)

//              //ARTIFACT_2
                .setTangent(Math.PI)
                .splineToSplineHeading(new Pose2d(PGP_RED_ARTIFACT.x, PGP_RED_ARTIFACT.y+30, Math.toRadians(90)), RED_ARTIFACT_ANGLE)
                .waitSeconds(intake)

//              //Score ARTIFACT_2
                .setReversed(true)
                .splineToLinearHeading(new Pose2d(RED_CLOSE_SHOOT.x, RED_CLOSE_SHOOT.y, RED_CLOSE_ANGLE), Math.toRadians(-45))
                .waitSeconds(shoot)

//              //ARTIFACT_3
                .setTangent(Math.PI)
                .splineToSplineHeading(new Pose2d(GPP_RED_ARTIFACT.x, GPP_RED_ARTIFACT.y+30, Math.toRadians(90)), RED_ARTIFACT_ANGLE)
              .waitSeconds(intake)

//              //Score ARTIFACT_3
                .strafeToLinearHeading(RED_CLOSE_SHOOT, RED_CLOSE_ANGLE)
                .waitSeconds(shoot)
//              //Out of launch line
                .strafeToLinearHeading(new Vector2d(RED_CLOSE_SHOOT.x-15, RED_CLOSE_SHOOT.y), RED_CLOSE_ANGLE)
                .build()
        );



        BufferedImage bg = null;
        try {
            bg = ImageIO.read(new File("MeepMeep/src/main/java/com/example/meepmeep/DECODE.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        meepMeep.setBackground(bg)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .start();


    }
}