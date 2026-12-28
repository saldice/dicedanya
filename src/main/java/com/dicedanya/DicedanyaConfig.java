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

            DicedanyaScreen.chest = get(p, "chest");
            DicedanyaScreen.waist = get(p, "waist");
            DicedanyaScreen.hips = get(p, "hips");
            DicedanyaScreen.buttocks = get(p, "buttocks");
            DicedanyaScreen.height = get(p, "height");
            DicedanyaScreen.legs = get(p, "legs");

            String savedGender = p.getProperty("gender", "MALE");
            DicedanyaScreen.gender = savedGender.equals("FEMALE")
                ? DicedanyaGender.FEMALE
                : DicedanyaGender.MALE;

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

        p.setProperty("chest", String.valueOf(DicedanyaScreen.chest));
        p.setProperty("waist", String.valueOf(DicedanyaScreen.waist));
        p.setProperty("hips", String.valueOf(DicedanyaScreen.hips));
        p.setProperty("buttocks", String.valueOf(DicedanyaScreen.buttocks));
        p.setProperty("height", String.valueOf(DicedanyaScreen.height));
        p.setProperty("legs", String.valueOf(DicedanyaScreen.legs));
        p.setProperty("gender", DicedanyaScreen.gender.name());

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
