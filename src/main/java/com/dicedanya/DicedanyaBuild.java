package com.dicedanya;

public enum DicedanyaBuild {

    SMALL(
        "Маленькое",
        0.15, 0.65, 0.15, 0.15
    ),

    MEDIUM(
        "Среднее",
        0.40, 0.35, 0.40, 0.40
    ),

    LARGE(
        "Большое",
        0.75, 0.15, 0.75, 0.75
    );

    private final String displayName;
    private final double chest;
    private final double waist;
    private final double hips;
    private final double buttocks;

    DicedanyaBuild(
        String displayName,
        double chest,
        double waist,
        double hips,
        double buttocks
    ) {
        this.displayName = displayName;
        this.chest = chest;
        this.waist = waist;
        this.hips = hips;
        this.buttocks = buttocks;
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getChest() {
        return chest;
    }

    public double getWaist() {
        return waist;
    }

    public double getHips() {
        return hips;
    }

    public double getButtocks() {
        return buttocks;
    }
}
