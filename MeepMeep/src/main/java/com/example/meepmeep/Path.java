package com.example.meepmeep;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Rotation2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Path implements FieldConstants{


    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(800);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                .setConstraints(60, 60, Math.toRadians(180), Math.toRadians(180), 15)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(-24, -72, Math.toRadians(78.75)))
                //preload
                .strafeToLinearHeading(new Vector2d(point.x, point.y), red_far_angle)
                .waitSeconds(shoot)
                //get pgp
                .strafeToLinearHeading(pgp_red, red_artifact_angle)
                .waitSeconds(intake_drop)
                .lineToX(-55)
                .waitSeconds(intake_drop)
                //score pgp
                .strafeToLinearHeading(red_goal_pos, red_goal_angle)
                .waitSeconds(shoot)
                //get ppg
                .strafeToLinearHeading(ppg_red, red_artifact_angle)
                .waitSeconds(intake_drop)
                .lineToX(-55)
                .waitSeconds(intake_drop)
                //score ppg
                .strafeToLinearHeading(red_goal_pos, red_goal_angle)

//                .strafeToLinearHeading(new Vector2d(other.x, other.y), other.theta)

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