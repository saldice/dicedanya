package com.dicedanya;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;

public class DicedanyaPreview {

    public static void render(GuiGraphics graphics, int x, int y) {
        Minecraft mc = Minecraft.getInstance();

        if (mc.player == null) return;

        InventoryScreen.renderEntityInInventoryFollowsMouse(
            graphics,
            x,
            y,
            35,
            (float) x,
            (float) y,
            mc.player
        );
    }
}
