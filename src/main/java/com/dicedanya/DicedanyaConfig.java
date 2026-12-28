package com.dicedanya;

import net.minecraftforge.fml.loading.FMLPaths;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class DicedanyaConfig {

    private static final Path FILE =
        FMLPaths.CONFIGDIR.get().resolve("dicedanya.properties");

    public static void load() {
        Properties p = new Properties();

        try {
            if (Files.exists(FILE)) {
                try (InputStream input = Files.newInputStream(FILE)) {
                    p.load(input);
                }
            }

            DicedanyaScreen.gender = getGender(
                p.getProperty("gender", "MALE")
            );

            DicedanyaScreen.ffvEnabled =
                Boolean.parseBoolean(p.getProperty("ffv", "false"));

            DicedanyaScreen.maleChest = get(p, "maleChest", 0.40);
            DicedanyaScreen.maleWaist = get(p, "maleWaist", 0.35);
            DicedanyaScreen.maleHips = get(p, "maleHips", 0.40);
            DicedanyaScreen.maleButtocks = get(p, "maleButtocks", 0.40);
            DicedanyaScreen.maleHeight = get(p, "maleHeight", 0.0);
            DicedanyaScreen.maleLegs = get(p, "maleLegs", 0.0);

            DicedanyaScreen.femaleChest = get(p, "femaleChest", 0.40);
            DicedanyaScreen.femaleWaist = get(p, "femaleWaist", 0.35);
            DicedanyaScreen.femaleHips = get(p, "femaleHips", 0.40);
            DicedanyaScreen.femaleButtocks = get(p, "femaleButtocks", 0.40);
            DicedanyaScreen.femaleHeight = get(p, "femaleHeight", 0.0);
            DicedanyaScreen.femaleLegs = get(p, "femaleLegs", 0.0);

            DicedanyaScreen.transChest = get(p, "transChest", 0.40);
            DicedanyaScreen.transWaist = get(p, "transWaist", 0.35);
            DicedanyaScreen.transHips = get(p, "transHips", 0.40);
            DicedanyaScreen.transButtocks = get(p, "transButtocks", 0.40);
            DicedanyaScreen.transHeight = get(p, "transHeight", 0.0);
            DicedanyaScreen.transLegs = get(p, "transLegs", 0.0);

            DicedanyaScreen.femboyChest = get(p, "femboyChest", 0.40);
            DicedanyaScreen.femboyWaist = get(p, "femboyWaist", 0.35);
            DicedanyaScreen.femboyHips = get(p, "femboyHips", 0.40);
            DicedanyaScreen.femboyButtocks = get(p, "femboyButtocks", 0.40);
            DicedanyaScreen.femboyHeight = get(p, "femboyHeight", 0.0);
            DicedanyaScreen.femboyLegs = get(p, "femboyLegs", 0.0);

            DicedanyaBuildSettings.maleBuild = getBuild(p, "maleBuild");
            DicedanyaBuildSettings.femaleBuild = getBuild(p, "femaleBuild");
            DicedanyaBuildSettings.transBuild = getBuild(p, "transBuild");
            DicedanyaBuildSettings.femboyBuild = getBuild(p, "femboyBuild");

        } catch (IOException e) {
            System.err.println("[Dicedanya] Не удалось загрузить настройки:");
            e.printStackTrace();
        }
    }

    public static void save() {
        Properties p = new Properties();

        p.setProperty("gender", DicedanyaScreen.gender.name());
        p.setProperty("ffv", Boolean.toString(DicedanyaScreen.ffvEnabled));

        put(p, "maleChest", DicedanyaScreen.maleChest);
        put(p, "maleWaist", DicedanyaScreen.maleWaist);
        put(p, "maleHips", DicedanyaScreen.maleHips);
        put(p, "maleButtocks", DicedanyaScreen.maleButtocks);
        put(p, "maleHeight", DicedanyaScreen.maleHeight);
        put(p, "maleLegs", DicedanyaScreen.maleLegs);

        put(p, "femaleChest", DicedanyaScreen.femaleChest);
        put(p, "femaleWaist", DicedanyaScreen.femaleWaist);
        put(p, "femaleHips", DicedanyaScreen.femaleHips);
        put(p, "femaleButtocks", DicedanyaScreen.femaleButtocks);
        put(p, "femaleHeight", DicedanyaScreen.femaleHeight);
        put(p, "femaleLegs", DicedanyaScreen.femaleLegs);

        put(p, "transChest", DicedanyaScreen.transChest);
        put(p, "transWaist", DicedanyaScreen.transWaist);
        put(p, "transHips", DicedanyaScreen.transHips);
        put(p, "transButtocks", DicedanyaScreen.transButtocks);
        put(p, "transHeight", DicedanyaScreen.transHeight);
        put(p, "transLegs", DicedanyaScreen.transLegs);

        put(p, "femboyChest", DicedanyaScreen.femboyChest);
        put(p, "femboyWaist", DicedanyaScreen.femboyWaist);
        put(p, "femboyHips", DicedanyaScreen.femboyHips);
        put(p, "femboyButtocks", DicedanyaScreen.femboyButtocks);
        put(p, "femboyHeight", DicedanyaScreen.femboyHeight);
        put(p, "femboyLegs", DicedanyaScreen.femboyLegs);

        p.setProperty("maleBuild", DicedanyaBuildSettings.maleBuild.name());
        p.setProperty("femaleBuild", DicedanyaBuildSettings.femaleBuild.name());
        p.setProperty("transBuild", DicedanyaBuildSettings.transBuild.name());
        p.setProperty("femboyBuild", DicedanyaBuildSettings.femboyBuild.name());

        try {
            Files.createDirectories(FILE.getParent());

            try (OutputStream output = Files.newOutputStream(FILE)) {
                p.store(output, "Dicedanya settings");
            }

        } catch (IOException e) {
            System.err.println("[Dicedanya] Не удалось сохранить настройки:");
            e.printStackTrace();
        }
    }

    private static double get(Properties p, String key, double defaultValue) {
        try {
            double value = Double.parseDouble(
                p.getProperty(key, Double.toString(defaultValue))
            );

            return Math.max(0.0, Math.min(1.0, value));

        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    private static void put(Properties p, String key, double value) {
        p.setProperty(
            key,
            Double.toString(Math.max(0.0, Math.min(1.0, value)))
        );
    }

    private static DicedanyaGender getGender(String value) {
        try {
            return DicedanyaGender.valueOf(value);
        } catch (IllegalArgumentException e) {
            return DicedanyaGender.MALE;
        }
    }

    private static DicedanyaBuild getBuild(Properties p, String key) {
        try {
            return DicedanyaBuild.valueOf(
                p.getProperty(key, "MEDIUM")
            );
        } catch (IllegalArgumentException e) {
            return DicedanyaBuild.MEDIUM;
        }
    }
}
