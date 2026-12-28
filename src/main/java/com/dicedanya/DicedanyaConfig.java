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

            DicedanyaScreen.gender =
                "FEMALE".equals(p.getProperty("gender"))
                ? DicedanyaGender.FEMALE
                : DicedanyaGender.MALE;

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
