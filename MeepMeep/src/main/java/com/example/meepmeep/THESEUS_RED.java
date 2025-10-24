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
        MeepMeep meepMeep = new MeepMeep(800);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                .setConstraints(60, 60, 2.5, 3, 18)
                .setDimensions(16.53, 18)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(RED_CLOSE_START)
                //preload
                .strafeToLinearHeading(RED_CLOSE_SHOOT, RED_ARTIFACT_ANGLE)
                .waitSeconds(shoot)
                //ARTIFACT_1
                .strafeToLinearHeading(PPG_RED_ARTIFACT, RED_ARTIFACT_ANGLE)
                .lineToY(PPG_RED_ARTIFACT.x+24)
                .waitSeconds(intake)
//                //gate
                .setTangent(-Math.PI/2)
                .splineToLinearHeading(new Pose2d(RED_GATE.x, RED_GATE.y, RED_ARTIFACT_ANGLE), Math.toRadians(90))
                .waitSeconds(0.7)
                //Score ARTIFACT_1
                .strafeToLinearHeading(RED_CLOSE_SHOOT, RED_CLOSE_ANGLE)
                .waitSeconds(shoot)
//                //ARTIFACT_2
                .strafeToLinearHeading(PGP_RED_ARTIFACT, RED_ARTIFACT_ANGLE)
//                .strafeTo(new Vector2d(-ARTIFACT_DIST-8.7, PGP_RED_ARTIFACT.y))
                .setTangent(Math.PI/2)
                .lineToY(PGP_RED_ARTIFACT.y+24)

                .waitSeconds(intake)
//                //Score ARTIFACT_2
                .setReversed(true)
                .splineToLinearHeading(new Pose2d(RED_CLOSE_SHOOT.x, RED_CLOSE_SHOOT.y, RED_CLOSE_ANGLE), Math.toRadians(-45))
                .waitSeconds(shoot)
//                //ARTIFACT_3
                .strafeToLinearHeading(GPP_RED_ARTIFACT, RED_ARTIFACT_ANGLE)
//                .strafeTo(new Vector2d(-ARTIFACT_DIST - 8.7, GPP_RED_ARTIFACT.y))
                .setTangent(Math.PI/2)
                .lineToY(GPP_RED_ARTIFACT.y+24)

                .waitSeconds(intake)
//                //Score ARTIFACT_3
                .strafeToLinearHeading(RED_CLOSE_SHOOT, RED_CLOSE_ANGLE)
                .waitSeconds(shoot)
//                //Out of launch line
                .strafeToLinearHeading(new Vector2d(RED_CLOSE_SHOOT.x-35, RED_CLOSE_SHOOT.y), RED_CLOSE_ANGLE)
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