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

public class THESEUS_RED implements FieldConstants{

    public enum pattern {
        PGP,
        GPP,
        PPG
    }

    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(700);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                .setConstraints(60, 60, 2.5, 3, 18)
                .setDimensions(16.53, 18)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(PGP_RED_ARTIFACT.x, PGP_RED_ARTIFACT.y, RED_ARTIFACT_ANGLE))
//                .strafeToLinearHeading(RED_CLOSE_SHOOT, RED_CLOSE_ANGLE)
//
//
////                        .setTangent(Math.PI/2)
//                .strafeToLinearHeading(PGP_RED_ARTIFACT, RED_ARTIFACT_ANGLE)
//                .lineToY(PGP_RED_ARTIFACT.y-ARTIFACT_DIST)

//                .setReversed(true)
//                .splineToLinearHeading(new Pose2d(RED_CLOSE_SHOOT.x, RED_CLOSE_SHOOT.y, RED_CLOSE_ANGLE), Math.toRadians(45))
                .setTangent(180)
                .splineTo(RED_CLOSE_SHOOT, RED_CLOSE_ANGLE+Math.toRadians(13))


//                .strafeToLinearHeading(PGP_RED_ARTIFACT, RED_ARTIFACT_ANGLE)
//                .setTangent(Math.PI/2)
//                .lineToY(PGP_RED_ARTIFACT.y-ARTIFACT_DIST)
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