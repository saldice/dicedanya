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

        DicedanyaScreen.chest = 0.0;
        DicedanyaScreen.waist = 0.0;
        DicedanyaScreen.hips = 0.0;
        DicedanyaScreen.buttocks = 0.0;
        DicedanyaScreen.height = 0.0;
        DicedanyaScreen.legs = 0.0;

        if (!Files.exists(FILE)) return;

        try (InputStream in = Files.newInputStream(FILE)) {
            p.load(in);

            DicedanyaScreen.chest = get(p, "chest");
            DicedanyaScreen.waist = get(p, "waist");
            DicedanyaScreen.hips = get(p, "hips");
            DicedanyaScreen.buttocks = get(p, "buttocks");
            DicedanyaScreen.height = get(p, "height");
            DicedanyaScreen.legs = get(p, "legs");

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

        try {
            Files.createDirectories(FILE.getParent());

            try (OutputStream out = Files.newOutputStream(FILE)) {
                p.store(out, "Dicedanya character proportions");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
