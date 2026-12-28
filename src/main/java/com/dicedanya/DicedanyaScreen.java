package com.dicedanya;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class DicedanyaScreen extends Screen {

    public static double chest = 0.0;
    public static double waist = 0.0;
    public static double hips = 0.0;
    public static double buttocks = 0.0;
    public static double height = 0.0;
    public static double legs = 0.0;

    public static DicedanyaGender gender = DicedanyaGender.MALE;

    public DicedanyaScreen() {
        super(Component.literal("Dicedanya Editor"));
    }

    @Override
    protected void init() {
        int x = width / 2 - 100;
        int y = 55;

        addRenderableWidget(Button.builder(
            Component.literal("Гендер: " + getGenderName()),
            button -> {
                gender = gender == DicedanyaGender.MALE
                    ? DicedanyaGender.FEMALE
                    : DicedanyaGender.MALE;
                button.setMessage(Component.literal(
                    "Гендер: " + getGenderName()
                ));
            }
        ).bounds(x, y, 200, 20).build());

        addSlider(x, y + 30, "Chest", v -> chest = v, chest);
        addSlider(x, y + 60, "Waist", v -> waist = v, waist);
        addSlider(x, y + 90, "Hips", v -> hips = v, hips);
        addSlider(x, y + 120, "Buttocks", v -> buttocks = v, buttocks);
        addSlider(x, y + 150, "Height", v -> height = v, height);
        addSlider(x, y + 180, "Leg length", v -> legs = v, legs);

        addRenderableWidget(Button.builder(
            Component.literal("Сохранить"),
            button -> {
                DicedanyaConfig.save();
                this.minecraft.setScreen(null);
            }
        ).bounds(x, y + 210, 200, 20).build());
    }

    private String getGenderName() {
        return gender == DicedanyaGender.MALE ? "Мужчина" : "Женщина";
    }

    private void addSlider(int x, int y, String name,
                           java.util.function.DoubleConsumer save,
                           double initialValue) {
        addRenderableWidget(new AbstractSliderButton(
            x, y, 200, 20,
            Component.literal(name),
            initialValue
        ) {
            @Override
            protected void updateMessage() {
                setMessage(Component.literal(
                    name + ": " + (int)(50 + value * 150) + "%"
                ));
            }

            @Override
            protected void applyValue() {
                save.accept(value);
            }
        });
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX,
                       int mouseY, float partialTick) {
        renderBackground(graphics);
        graphics.drawCenteredString(
            font, "Dicedanya Editor", width / 2, 25, 0xFFFFFF
        );
        super.render(graphics, mouseX, mouseY, partialTick);
    }
}
