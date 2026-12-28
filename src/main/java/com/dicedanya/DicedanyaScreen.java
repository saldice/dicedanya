package com.dicedanya;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class DicedanyaScreen extends Screen {

    public static DicedanyaGender gender = DicedanyaGender.MALE;
    public static boolean ffvEnabled = false;

    public static double maleChest, maleWaist, maleHips, maleButtocks, maleHeight, maleLegs;
    public static double femaleChest, femaleWaist, femaleHips, femaleButtocks, femaleHeight, femaleLegs;
    public static double transChest, transWaist, transHips, transButtocks, transHeight, transLegs;
    public static double femboyChest, femboyWaist, femboyHips, femboyButtocks, femboyHeight, femboyLegs;

    public DicedanyaScreen() {
        super(Component.literal("Dicedanya Editor"));
    }

    @Override
    protected void init() {
        int left = 12;
        int sliderWidth = Math.min(190, width - 145);
        int right = width - 112;
        int y = 38;

        addRenderableWidget(Button.builder(
            Component.literal("Тип: " + getGenderName()),
            button -> {
                gender = DicedanyaGender.values()[
                    (gender.ordinal() + 1) % DicedanyaGender.values().length
                ];
                rebuildWidgets();
            }
        ).bounds(left, y, sliderWidth, 20).build());

        addRenderableWidget(Button.builder(
            Component.literal("Телосложение: " + getBuild().getDisplayName()),
            button -> {
                DicedanyaBuild[] builds = DicedanyaBuild.values();
                DicedanyaBuild next = builds[
                    (getBuild().ordinal() + 1) % builds.length
                ];

                DicedanyaBuildSettings.setBuild(gender, next);
                DicedanyaConfig.save();
                rebuildWidgets();
            }
        ).bounds(left, y + 24, sliderWidth, 20).build());

        addRenderableWidget(Button.builder(
            Component.literal("FFV: " + (ffvEnabled ? "ВКЛ" : "ВЫКЛ")),
            button -> {
                ffvEnabled = !ffvEnabled;
                DicedanyaConfig.save();
                rebuildWidgets();
            }
        ).bounds(left, y + 48, sliderWidth, 20).build());

        int sliderY = y + 78;

        if (gender != DicedanyaGender.MALE) {
            addSlider(left, sliderY, sliderWidth, "Объём груди", 0);
            addSlider(left, sliderY + 25, sliderWidth, "Сужение талии", 1);
            addSlider(left, sliderY + 50, sliderWidth, "Бёдра", 2);
            addSlider(left, sliderY + 75, sliderWidth, "Объём ягодиц", 3);
            addSlider(left, sliderY + 100, sliderWidth, "Рост", 4);
            addSlider(left, sliderY + 125, sliderWidth, "Длина ног", 5);
        } else {
            addSlider(left, sliderY, sliderWidth, "Рост", 4);
            addSlider(left, sliderY + 25, sliderWidth, "Длина ног", 5);
        }

        addRenderableWidget(Button.builder(
            Component.literal("Сбросить всё"),
            button -> confirmReset()
        ).bounds(right, height - 58, 100, 20).build());

        addRenderableWidget(Button.builder(
            Component.literal("Сохранить"),
            button -> {
                DicedanyaConfig.save();
                Minecraft.getInstance().setScreen(null);
            }
        ).bounds(right, height - 30, 100, 20).build());
    }

    private void confirmReset() {
        Minecraft.getInstance().setScreen(new ConfirmScreen(
            confirmed -> {
                if (confirmed) {
                    resetAll();
                    DicedanyaConfig.save();
                }

                Minecraft.getInstance().setScreen(this);
            },
            Component.literal("Сброс настроек"),
            Component.literal(
                "Ты действительно хочешь сбросить все настройки персонажей?"
            ),
            Component.literal("Да, сбросить"),
            Component.literal("Отмена")
        ));
    }

    private DicedanyaBuild getBuild() {
        return DicedanyaBuildSettings.getBuild(gender);
    }

    private String getGenderName() {
        return switch (gender) {
            case MALE -> "Мужчина";
            case FEMALE -> "Женщина";
            case TRANS -> "Транс";
            case FEMBOY -> "Фембой";
        };
    }

    private double getValue(int id) {
        return switch (gender) {
            case MALE -> switch (id) {
                case 4 -> maleHeight;
                case 5 -> maleLegs;
                default -> 0;
            };
            case FEMALE -> switch (id) {
                case 0 -> femaleChest;
                case 1 -> femaleWaist;
                case 2 -> femaleHips;
                case 3 -> femaleButtocks;
                case 4 -> femaleHeight;
                default -> femaleLegs;
            };
            case TRANS -> switch (id) {
                case 0 -> transChest;
                case 1 -> transWaist;
                case 2 -> transHips;
                case 3 -> transButtocks;
                case 4 -> transHeight;
                default -> transLegs;
            };
            case FEMBOY -> switch (id) {
                case 0 -> femboyChest;
                case 1 -> femboyWaist;
                case 2 -> femboyHips;
                case 3 -> femboyButtocks;
                case 4 -> femboyHeight;
                default -> femboyLegs;
            };
        };
    }

    private void setValue(int id, double value) {
        switch (gender) {
            case MALE -> {
                if (id == 4) maleHeight = value;
                if (id == 5) maleLegs = value;
            }
            case FEMALE -> {
                switch (id) {
                    case 0 -> femaleChest = value;
                    case 1 -> femaleWaist = value;
                    case 2 -> femaleHips = value;
                    case 3 -> femaleButtocks = value;
                    case 4 -> femaleHeight = value;
                    case 5 -> femaleLegs = value;
                }
            }
            case TRANS -> {
                switch (id) {
                    case 0 -> transChest = value;
                    case 1 -> transWaist = value;
                    case 2 -> transHips = value;
                    case 3 -> transButtocks = value;
                    case 4 -> transHeight = value;
                    case 5 -> transLegs = value;
                }
            }
            case FEMBOY -> {
                switch (id) {
                    case 0 -> femboyChest = value;
                    case 1 -> femboyWaist = value;
                    case 2 -> femboyHips = value;
                    case 3 -> femboyButtocks = value;
                    case 4 -> femboyHeight = value;
                    case 5 -> femboyLegs = value;
                }
            }
        }
    }

    private void addSlider(
        int x,
        int y,
        int sliderWidth,
        String name,
        int id
    ) {
        addRenderableWidget(new AbstractSliderButton(
            x, y, sliderWidth, 20,
            Component.literal(name),
            Math.max(0.0, Math.min(1.0, getValue(id)))
        ) {
            @Override
            protected void updateMessage() {
                setMessage(Component.literal(
                    name + ": " + (int) (value * 500) + "%"
                ));
            }

            @Override
            protected void applyValue() {
                setValue(id, value);
            }
        });
    }

    private void resetAll() {
        DicedanyaBuildSettings.resetAll();

        maleHeight = maleLegs = 0;
        femaleHeight = femaleLegs = 0;
        transHeight = transLegs = 0;
        femboyHeight = femboyLegs = 0;

        gender = DicedanyaGender.MALE;
        ffvEnabled = false;
    }

    @Override
    public void render(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        float partialTick
    ) {
        renderBackground(graphics);

        graphics.fill(5, 5, width - 5, height - 5, 0xC0101010);
        graphics.fill(8, 8, width - 8, 29, 0xFF373737);

        graphics.drawCenteredString(
            font,
            "Dicedanya Editor",
            width / 2,
            14,
            0xFFFFFF
        );

        graphics.drawString(
            font,
            "Настройки персонажа",
            12,
            28,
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
