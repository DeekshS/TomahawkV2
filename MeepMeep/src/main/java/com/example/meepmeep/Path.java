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

public class Path {
    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(500);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setConstraints(60, 60, Math.toRadians(180), Math.toRadians(180), 15)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(0, 65, Math.toRadians(180)))

                .strafeToLinearHeading(new Vector2d(-24,12), Rotation2d.fromDouble(Math.toRadians(180)))
                .waitSeconds(2)
                .strafeToLinearHeading(new Vector2d(-17,20), Rotation2d.fromDouble(Math.toRadians(135)))

                .waitSeconds(2)

                .strafeToLinearHeading(new Vector2d(-24,-12), Rotation2d.fromDouble(Math.toRadians(180)))
                .waitSeconds(2)
                .strafeToLinearHeading(new Vector2d(-17,20), Rotation2d.fromDouble(Math.toRadians(135)))



                .build());


        try {
            BufferedImage customField = ImageIO.read(new File("MeepMeep/field.jpgx`"));
            meepMeep.setBackground(customField)
                    .setDarkMode(true)
                    .setBackgroundAlpha(0.95f)
                    .addEntity(myBot)
                    .start();
        }

        catch (IOException e) {
            System.err.println("Could not load custom background: " + e.getMessage());
        }


    }
}