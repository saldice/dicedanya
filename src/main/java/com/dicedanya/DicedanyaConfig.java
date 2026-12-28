package com.dicedanya;

import net.minecraftforge.fml.loading.FMLPaths;
import java.io.*;
import java.nio.file.*;
import java.util.Properties;

public class DicedanyaConfig {

    private static final Path FILE =
        FMLPaths.CONFIGDIR.get().resolve("dicedanya.properties");

    public static void load() {
        Properties p = new Properties();

        try {
            if (Files.exists(FILE)) {
                try (InputStream in = Files.newInputStream(FILE)) {
                    p.load(in);
                }
            }

            try {
                DicedanyaScreen.gender = DicedanyaGender.valueOf(
                    p.getProperty("gender", "MALE")
                );
            } catch (IllegalArgumentException e) {
                DicedanyaScreen.gender = DicedanyaGender.MALE;
            }

            DicedanyaScreen.ffvEnabled =
                Boolean.parseBoolean(p.getProperty("ffvEnabled", "false"));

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

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static double get(Properties p, String key) {
        try {
            return Math.max(0, Math.min(1,
                Double.parseDouble(p.getProperty(key, "0.0"))));
        } catch (Exception e) {
            return 0.0;
        }
    }

    public static void save() {
        Properties p = new Properties();

        p.setProperty("gender", DicedanyaScreen.gender.name());
        p.setProperty("ffvEnabled", String.valueOf(DicedanyaScreen.ffvEnabled));

        p.setProperty("maleChest", String.valueOf(DicedanyaScreen.maleChest));
        p.setProperty("maleWaist", String.valueOf(DicedanyaScreen.maleWaist));
        p.setProperty("maleHips", String.valueOf(DicedanyaScreen.maleHips));
        p.setProperty("maleButtocks", String.valueOf(DicedanyaScreen.maleButtocks));
        p.setProperty("maleHeight", String.valueOf(DicedanyaScreen.maleHeight));
        p.setProperty("maleLegs", String.valueOf(DicedanyaScreen.maleLegs));

        p.setProperty("femaleChest", String.valueOf(DicedanyaScreen.femaleChest));
        p.setProperty("femaleWaist", String.valueOf(DicedanyaScreen.femaleWaist));
        p.setProperty("femaleHips", String.valueOf(DicedanyaScreen.femaleHips));
        p.setProperty("femaleButtocks", String.valueOf(DicedanyaScreen.femaleButtocks));
        p.setProperty("femaleHeight", String.valueOf(DicedanyaScreen.femaleHeight));
        p.setProperty("femaleLegs", String.valueOf(DicedanyaScreen.femaleLegs));

        p.setProperty("transChest", String.valueOf(DicedanyaScreen.transChest));
        p.setProperty("transWaist", String.valueOf(DicedanyaScreen.transWaist));
        p.setProperty("transHips", String.valueOf(DicedanyaScreen.transHips));
        p.setProperty("transButtocks", String.valueOf(DicedanyaScreen.transButtocks));
        p.setProperty("transHeight", String.valueOf(DicedanyaScreen.transHeight));
        p.setProperty("transLegs", String.valueOf(DicedanyaScreen.transLegs));

        p.setProperty("femboyChest", String.valueOf(DicedanyaScreen.femboyChest));
        p.setProperty("femboyWaist", String.valueOf(DicedanyaScreen.femboyWaist));
        p.setProperty("femboyHips", String.valueOf(DicedanyaScreen.femboyHips));
        p.setProperty("femboyButtocks", String.valueOf(DicedanyaScreen.femboyButtocks));
        p.setProperty("femboyHeight", String.valueOf(DicedanyaScreen.femboyHeight));
        p.setProperty("femboyLegs", String.valueOf(DicedanyaScreen.femboyLegs));

        try {
            Files.createDirectories(FILE.getParent());

            try (OutputStream out = Files.newOutputStream(FILE)) {
                p.store(out, "Dicedanya settings");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
