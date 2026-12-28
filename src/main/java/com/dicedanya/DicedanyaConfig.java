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

            DicedanyaScreen.maleChest = get(p, "maleChest");
            DicedanyaScreen.maleWaist = get(p, "maleWaist");
            DicedanyaScreen.maleHips = get(p, "maleHips");
            DicedanyaScreen.maleButtocks = get(p, "maleButtocks");
            DicedanyaScreen.maleHeight = get(p, "maleHeight");
            DicedanyaScreen.maleLegs = get(p, "maleLegs");

            DicedanyaScreen.femaleChest = get(p, "femaleChest");
            DicedanyaScreen.femaleWaist = get(p, "femaleWaist");
            DicedanyaScreen.femaleHips = get(p, "femaleHips");
            DicedanyaScreen.femaleButtocks = get(p, "femaleButtocks");
            DicedanyaScreen.femaleHeight = get(p, "femaleHeight");
            DicedanyaScreen.femaleLegs = get(p, "femaleLegs");

            DicedanyaScreen.transChest = get(p, "transChest");
            DicedanyaScreen.transWaist = get(p, "transWaist");
            DicedanyaScreen.transHips = get(p, "transHips");
            DicedanyaScreen.transButtocks = get(p, "transButtocks");
            DicedanyaScreen.transHeight = get(p, "transHeight");
            DicedanyaScreen.transLegs = get(p, "transLegs");

            DicedanyaScreen.femboyChest = get(p, "femboyChest");
            DicedanyaScreen.femboyWaist = get(p, "femboyWaist");
            DicedanyaScreen.femboyHips = get(p, "femboyHips");
            DicedanyaScreen.femboyButtocks = get(p, "femboyButtocks");
            DicedanyaScreen.femboyHeight = get(p, "femboyHeight");
            DicedanyaScreen.femboyLegs = get(p, "femboyLegs");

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

    private static double get(Properties p, String key) {
        try {
            double value = Double.parseDouble(
                p.getProperty(key, "0")
            );

            return Math.max(0.0, Math.min(1.0, value));

        } catch (NumberFormatException e) {
            return 0.0;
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

    private static DicedanyaBuild getBuild(
        Properties p,
        String key
    ) {
        try {
            return DicedanyaBuild.valueOf(
                p.getProperty(key, "MEDIUM")
            );
        } catch (IllegalArgumentException e) {
            return DicedanyaBuild.MEDIUM;
        }
    }
}
