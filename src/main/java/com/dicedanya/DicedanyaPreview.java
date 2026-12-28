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
            x - 25, y - 60,
            x + 25, y + 60,
            35,
            0,
            0,
            mc.player
        );
    }
}
