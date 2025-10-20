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

public class THESEUS_BLUE implements FieldConstants{

    public enum pattern {
        PGP,
        GPP,
        PPG
    }

    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(800);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                .setConstraints(60, 60, 2.5, 3, 18)
                .setDimensions(16.53, 18)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(-47.5, 51.5,  Math.toRadians(323)))
                //preload
                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_ARTIFACT_ANGLE)
                .waitSeconds(shoot)
                //ARTIFACT_1
                .strafeToLinearHeading(PPG_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
                .lineToX(-ARTIFACT_DIST)
                .waitSeconds(intake)
                .strafeTo(BLUE_GATE)
                .waitSeconds(0.2)
                .lineToX(-55)
                .waitSeconds(0.5)
                //Score ARTIFACT_1
                .strafeTo(BLUE_CLOSE_SHOOT)
                .waitSeconds(shoot)
                //ARTIFACT_2
                .strafeToLinearHeading(PGP_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
                .strafeTo(new Vector2d(-ARTIFACT_DIST-7, PGP_BLUE_ARTIFACT.y))
                .waitSeconds(intake)
                //Score ARTIFACT_2

//                .strafeTo(BLUE_CLOSE_SHOOT)
                .splineToLinearHeading(new Pose2d(BLUE_CLOSE_SHOOT.x, BLUE_CLOSE_SHOOT.y, Math.toRadians(180)), 180)


                .waitSeconds(shoot)
//                //chopped artifact 3
//                .strafeToLinearHeading(GPP_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
//                .strafeTo(new Vector2d(-ARTIFACT_DIST - 8.7, GPP_BLUE_ARTIFACT.y))
//                .waitSeconds(intake)
//                .strafeTo(SHOOTER_POS)
//                .waitSeconds(shoot)
                .build());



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