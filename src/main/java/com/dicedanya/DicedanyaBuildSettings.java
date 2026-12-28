package com.dicedanya;

public class DicedanyaBuildSettings {

    public static DicedanyaBuild maleBuild = DicedanyaBuild.MEDIUM;
    public static DicedanyaBuild femaleBuild = DicedanyaBuild.MEDIUM;
    public static DicedanyaBuild transBuild = DicedanyaBuild.MEDIUM;
    public static DicedanyaBuild femboyBuild = DicedanyaBuild.MEDIUM;

    private DicedanyaBuildSettings() {
    }

    public static DicedanyaBuild getBuild(DicedanyaGender gender) {
        return switch (gender) {
            case MALE -> maleBuild;
            case FEMALE -> femaleBuild;
            case TRANS -> transBuild;
            case FEMBOY -> femboyBuild;
        };
    }

    public static void setBuild(DicedanyaGender gender, DicedanyaBuild build) {
        if (build == null) {
            build = DicedanyaBuild.MEDIUM;
        }

        switch (gender) {
            case MALE -> maleBuild = build;
            case FEMALE -> femaleBuild = build;
            case TRANS -> transBuild = build;
            case FEMBOY -> femboyBuild = build;
        }

        applyBuild(gender, build);
    }

    public static void resetAll() {
        maleBuild = DicedanyaBuild.MEDIUM;
        femaleBuild = DicedanyaBuild.MEDIUM;
        transBuild = DicedanyaBuild.MEDIUM;
        femboyBuild = DicedanyaBuild.MEDIUM;

        applyBuild(DicedanyaGender.MALE, maleBuild);
        applyBuild(DicedanyaGender.FEMALE, femaleBuild);
        applyBuild(DicedanyaGender.TRANS, transBuild);
        applyBuild(DicedanyaGender.FEMBOY, femboyBuild);
    }

    public static void applyBuild(DicedanyaGender gender, DicedanyaBuild build) {
        switch (gender) {
            case MALE -> {
                DicedanyaScreen.maleChest = build.getChest();
                DicedanyaScreen.maleWaist = build.getWaist();
                DicedanyaScreen.maleHips = build.getHips();
                DicedanyaScreen.maleButtocks = build.getButtocks();
            }
            case FEMALE -> {
                DicedanyaScreen.femaleChest = build.getChest();
                DicedanyaScreen.femaleWaist = build.getWaist();
                DicedanyaScreen.femaleHips = build.getHips();
                DicedanyaScreen.femaleButtocks = build.getButtocks();
            }
            case TRANS -> {
                DicedanyaScreen.transChest = build.getChest();
                DicedanyaScreen.transWaist = build.getWaist();
                DicedanyaScreen.transHips = build.getHips();
                DicedanyaScreen.transButtocks = build.getButtocks();
            }
            case FEMBOY -> {
                DicedanyaScreen.femboyChest = build.getChest();
                DicedanyaScreen.femboyWaist = build.getWaist();
                DicedanyaScreen.femboyHips = build.getHips();
                DicedanyaScreen.femboyButtocks = build.getButtocks();
            }
        }
    }
}
