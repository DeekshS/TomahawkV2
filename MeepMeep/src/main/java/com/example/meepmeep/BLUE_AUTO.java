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

public class BLUE_AUTO implements FieldConstants{

    public enum pattern {
        PGP,
        GPP,
        PPG
    }

    public static void main(String[] args) {
        pattern MOTIF = pattern.PPG;

        boolean is_close = false;



        Vector2d SHOOTER_POS = is_close ? BLUE_CLOSE_SHOOT : BLUE_FAR_SHOOT;

        double SHOOTER_ANGLE = is_close ? BLUE_CLOSE_ANGLE : BLUE_FAR_ANGLE;

        Vector2d ARTIFACT_1 = is_close ? MOTIF == pattern.PGP ? PPG_BLUE_ARTIFACT : MOTIF == pattern.PPG ? PGP_BLUE_ARTIFACT : PGP_BLUE_ARTIFACT : MOTIF == pattern.PGP ? GPP_BLUE_ARTIFACT : MOTIF == pattern.PPG ? GPP_BLUE_ARTIFACT : PGP_BLUE_ARTIFACT;

        Vector2d ARTIFACT_2 = is_close ? MOTIF == pattern.PGP ? PGP_BLUE_ARTIFACT : MOTIF == pattern.PPG ? PPG_BLUE_ARTIFACT : GPP_BLUE_ARTIFACT : MOTIF == pattern.PGP ? PGP_BLUE_ARTIFACT : MOTIF == pattern.GPP ? GPP_BLUE_ARTIFACT : PPG_BLUE_ARTIFACT;

        Pose2d START_POS = is_close == true ? BLUE_CLOSE_START: BLUE_FAR_START;


        MeepMeep meepMeep = new MeepMeep(800);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                .setConstraints(60, 60, 2.5, 3, 18)
                .setDimensions(16.53, 18)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(START_POS)
                //preload
                .strafeToLinearHeading(SHOOTER_POS, SHOOTER_ANGLE)
                .waitSeconds(shoot)
                //ARTIFACT_1
                .strafeToLinearHeading(ARTIFACT_1, BLUE_ARTIFACT_ANGLE)
                .waitSeconds(intake_drop)
                .lineToX(-ARTIFACT_LENGTH)
                .waitSeconds(intake_drop)
                //Score ARTIFACT_1
                .strafeToLinearHeading(SHOOTER_POS, SHOOTER_ANGLE)
                .waitSeconds(shoot)
                //ARTIFACT_2
                .strafeToLinearHeading(ARTIFACT_2, BLUE_ARTIFACT_ANGLE)
                .waitSeconds(intake_drop)
                .lineToX(-ARTIFACT_LENGTH)
                .waitSeconds(intake_drop)
                //Score ARTIFACT_2
                .strafeToLinearHeading(SHOOTER_POS, SHOOTER_ANGLE)
                .waitSeconds(shoot)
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