package com.dicedanya;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class DicedanyaScreen extends Screen {

    public static double chest = 0.5;
    public static double waist = 0.5;
    public static double hips = 0.5;
    public static double buttocks = 0.5;
    public static double height = 0.5;
    public static double legs = 0.5;

    public DicedanyaScreen() {
        super(Component.literal("Dicedanya Editor"));
    }

    @Override
    protected void init() {
        int x = this.width / 2 - 100;
        int y = 65;

        addSlider(x, y, "Chest", v -> chest = v);
        addSlider(x, y + 32, "Waist", v -> waist = v);
        addSlider(x, y + 64, "Hips", v -> hips = v);
        addSlider(x, y + 96, "Buttocks", v -> buttocks = v);
        addSlider(x, y + 128, "Height", v -> height = v);
        addSlider(x, y + 160, "Leg length", v -> legs = v);
    }

    private void addSlider(int x, int y, String name,
                           java.util.function.DoubleConsumer save) {
        addRenderableWidget(new AbstractSliderButton(
            x, y, 200, 20, Component.literal(name), 0.5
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
            font, "Dicedanya Editor", width / 2, 30, 0xFFFFFF
        );
        super.render(graphics, mouseX, mouseY, partialTick);
    }
}
