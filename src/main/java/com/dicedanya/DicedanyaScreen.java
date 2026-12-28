package com.dicedanya;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class DicedanyaScreen extends Screen {

    public static DicedanyaGender gender = DicedanyaGender.MALE;

    public static double maleChest = 0;
    public static double maleWaist = 0;
    public static double maleHips = 0;
    public static double maleButtocks = 0;
    public static double maleHeight = 0;
    public static double maleLegs = 0;

    public static double femaleChest = 0;
    public static double femaleWaist = 0;
    public static double femaleHips = 0;
    public static double femaleButtocks = 0;
    public static double femaleHeight = 0;
    public static double femaleLegs = 0;

    public DicedanyaScreen() {
        super(Component.literal("Dicedanya Editor"));
    }

    @Override
    protected void init() {
        int x = 10;
        int y = 45;

        addRenderableWidget(Button.builder(
            Component.literal("Гендер: " + getGenderName()),
            button -> {
                gender = gender == DicedanyaGender.MALE
                    ? DicedanyaGender.FEMALE
                    : DicedanyaGender.MALE;

                minecraft.setScreen(new DicedanyaScreen());
            }
        ).bounds(x, y, 190, 20).build());

        addSlider(x, y + 27, "Грудь", 0);
        addSlider(x, y + 53, "Талия", 1);
        addSlider(x, y + 79, "Бёдра", 2);
        addSlider(x, y + 105, "Ягодицы", 3);
        addSlider(x, y + 131, "Рост", 4);
        addSlider(x, y + 157, "Длина ног", 5);

        addRenderableWidget(Button.builder(
            Component.literal("Сохранить"),
            button -> {
                DicedanyaConfig.save();
                minecraft.setScreen(null);
            }
        ).bounds(x, y + 190, 190, 20).build());
    }

    private String getGenderName() {
        return gender == DicedanyaGender.MALE
            ? "Мужчина" : "Женщина";
    }

    private double getValue(int id) {
        if (gender == DicedanyaGender.MALE) {
            return switch (id) {
                case 0 -> maleChest;
                case 1 -> maleWaist;
                case 2 -> maleHips;
                case 3 -> maleButtocks;
                case 4 -> maleHeight;
                default -> maleLegs;
            };
        }

        return switch (id) {
            case 0 -> femaleChest;
            case 1 -> femaleWaist;
            case 2 -> femaleHips;
            case 3 -> femaleButtocks;
            case 4 -> femaleHeight;
            default -> femaleLegs;
        };
    }

    private void setValue(int id, double value) {
        if (gender == DicedanyaGender.MALE) {
            switch (id) {
                case 0 -> maleChest = value;
                case 1 -> maleWaist = value;
                case 2 -> maleHips = value;
                case 3 -> maleButtocks = value;
                case 4 -> maleHeight = value;
                case 5 -> maleLegs = value;
            }
        } else {
            switch (id) {
                case 0 -> femaleChest = value;
                case 1 -> femaleWaist = value;
                case 2 -> femaleHips = value;
                case 3 -> femaleButtocks = value;
                case 4 -> femaleHeight = value;
                case 5 -> femaleLegs = value;
            }
        }
    }

    private void addSlider(int x, int y, String name, int id) {
        addRenderableWidget(new AbstractSliderButton(
            x, y, 190, 20,
            Component.literal(name),
            getValue(id)
        ) {
            @Override
            protected void updateMessage() {
                setMessage(Component.literal(
                    name + ": " + (int)(50 + value * 150) + "%"
                ));
            }

            @Override
            protected void applyValue() {
                setValue(id, value);
            }
        });
    }

    @Override
    public void render(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        float partialTick
    ) {
        renderBackground(graphics);

        graphics.drawCenteredString(
            font,
            "Dicedanya Editor",
            width / 2,
            15,
            0xFFFFFF
        );

        graphics.drawCenteredString(
            font,
            "Предпросмотр",
            width - 65,
            45,
            0xFFFFFF
        );

        DicedanyaPreview.render(
            graphics,
            width - 65,
            height / 2 + 25
        );

        super.render(graphics, mouseX, mouseY, partialTick);
    }
}
