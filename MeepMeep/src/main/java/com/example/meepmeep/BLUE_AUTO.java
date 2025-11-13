package com.example.meepmeep;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.example.field.FIELD;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;


public class BLUE_AUTO implements FIELD {

    public enum pattern {
        PGP,
        GPP,
        PPG
    }

    public static void main(String[] args) {
//        pattern MOTIF = pattern.PGP;
//
//        boolean is_close = true;
//
//
//
//        Vector2d SHOOTER_POS = is_close ? BLUE_CLOSE_SHOOT : BLUE_FAR_SHOOT;
//
//
//
//        double SHOOTER_ANGLE = is_close ? BLUE_CLOSE_ANGLE : BLUE_FAR_ANGLE;
//
//        Vector2d ARTIFACT_1 = is_close ? MOTIF == BLUE_AUTO.pattern.PGP ? PPG_BLUE_ARTIFACT : MOTIF == BLUE_AUTO.pattern.PPG ? PGP_BLUE_ARTIFACT : PGP_BLUE_ARTIFACT : MOTIF == BLUE_AUTO.pattern.PGP ? GPP_BLUE_ARTIFACT : MOTIF == BLUE_AUTO.pattern.PPG ? GPP_BLUE_ARTIFACT : PGP_BLUE_ARTIFACT;
//
//        Vector2d ARTIFACT_2 = is_close ? MOTIF == BLUE_AUTO.pattern.PGP ? PGP_BLUE_ARTIFACT : MOTIF == BLUE_AUTO.pattern.PPG ? PPG_BLUE_ARTIFACT : GPP_BLUE_ARTIFACT : MOTIF == BLUE_AUTO.pattern.PGP ? HP_BLUE_ARTIFACT : MOTIF == BLUE_AUTO.pattern.GPP ? GPP_BLUE_ARTIFACT : PPG_BLUE_ARTIFACT;
//
//        Pose2d START_POS = is_close == true ? BLUE_CLOSE_START: BLUE_FAR_START;
//
//        Vector2d ARTIFACT_LENGTH = is_close ? new Vector2d(-ARTIFACT_DIST-8.7, ARTIFACT_2.y) : MOTIF == BLUE_AUTO.pattern.PGP ? new Vector2d(-HP_ARTIFACT_DIST, ARTIFACT_2.y) : new Vector2d(-ARTIFACT_DIST, ARTIFACT_2.y);


        MeepMeep meepMeep = new MeepMeep(700);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                .setConstraints(70, 70, 2.5, 3, 18)
                .setDimensions(16.53, 18)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(BLUE_CLOSE_START)
                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
                .waitSeconds(shoot)

                .strafeToLinearHeading(PPG_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
                .waitSeconds(intake)

                //Score ARTIFACT_1
                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
                .waitSeconds(shoot)

//                //ARTIFACT_2
//                .setTangent(Math.PI)
//                .splineToSplineHeading(new Pose2d(PGP_BLUE_ARTIFACT.x, PGP_BLUE_ARTIFACT.y+30, Math.toRadians(90)), BLUE_ARTIFACT_ANGLE)
                .strafeToLinearHeading(PGP_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)

                .waitSeconds(intake)

//              //Score ARTIFACT_2
                .setReversed(true)
                .splineToConstantHeading(BLUE_CLOSE_SHOOT, 0)
                .waitSeconds(shoot)

//              //ARTIFACT_3
                .setTangent(Math.PI)
//                .splineToSplineHeading(new Pose2d(GPP_BLUE_ARTIFACT.x, GPP_BLUE_ARTIFACT.y, Math.toRadians(90)), BLUE_ARTIFACT_ANGLE)
//              .waitSeconds(intake)
                .splineToConstantHeading(GPP_BLUE_ARTIFACT, Math.PI/2)

//              //Score ARTIFACT_3
                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
                .waitSeconds(shoot)
//                //Out of launch line
//                .strafeToLinearHeading(new Vector2d(BLUE_CLOSE_SHOOT.x-15, BLUE_CLOSE_SHOOT.y), BLUE_CLOSE_ANGLE)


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