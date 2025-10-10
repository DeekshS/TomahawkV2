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

public class Red_Far_Auto implements FieldConstants{

    public enum pattern {
        PGP,
        GPP,
        PPG
    }

    public static void main(String[] args) {

        pattern MOTIF = pattern.PGP;
        MeepMeep meepMeep = new MeepMeep(800);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                .setConstraints(60, 60, 2.5, 3, 18)
                .setDimensions(16.53, 18)
                .build();

        switch (MOTIF) {
            case PGP:
                myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(15.735, -63, Math.toRadians(90)))

                        //preload
                        .strafeToLinearHeading()
                        .waitSeconds(shoot)
                        //get pgp
//                        .strafeToLinearHeading(pgp_red, red_artifact_angle)
                        .waitSeconds(intake_drop)
                        .lineToX(55)
                        .waitSeconds(intake_drop)
                        //score pgp
                        .strafeToLinearHeading(red_far, red_far_angle)
                        .waitSeconds(shoot)
                        //get gpp
                        .strafeToLinearHeading(gpp_red, red_artifact_angle)
                        .waitSeconds(intake_drop)
                        .lineToX(55)
                        .waitSeconds(intake_drop)
                        //score gpp
                        .strafeToLinearHeading(red_far, red_far_angle)
                        .waitSeconds(shoot)
                        .build());
                break;
            case PPG:
                myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(15.735, -63, Math.toRadians(90)))
                        //preload
                        .strafeToLinearHeading(red_far, red_far_angle)
                        .waitSeconds(shoot)
                        //get pgp
                        .strafeToLinearHeading(ppg_red, red_artifact_angle)
                        .waitSeconds(intake_drop)
                        .lineToX(55)
                        .waitSeconds(intake_drop)
                        //score pgp
                        .strafeToLinearHeading(red_far, red_far_angle)
                        .waitSeconds(shoot)
                        //get gpp
                        .strafeToLinearHeading(pgp_red, red_artifact_angle)
                        .waitSeconds(intake_drop)
                        .lineToX(55)
                        .waitSeconds(intake_drop)
                        //score gpp
                        .strafeToLinearHeading(red_far, red_far_angle)
                        .waitSeconds(shoot)
                        .build());
                break;
            case GPP:
                myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(15.735, -63, Math.toRadians(90)))
                        //preload
                        .strafeToLinearHeading(red_far, red_far_angle)
                        .waitSeconds(shoot)
                        //get pgp
                        .strafeToLinearHeading(gpp_red, red_artifact_angle)
                        .waitSeconds(intake_drop)
                        .lineToX(55)
                        .waitSeconds(intake_drop)
                        //score pgp
                        .strafeToLinearHeading(red_far, red_far_angle)
                        .waitSeconds(shoot)
                        //get gpp
                        .strafeToLinearHeading(pgp_red, red_artifact_angle)
                        .waitSeconds(intake_drop)
                        .lineToX(55)
                        .waitSeconds(intake_drop)
                        //score gpp
                        .strafeToLinearHeading(red_far, red_far_angle)
                        .waitSeconds(shoot)
                        .build());
                break;
        }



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