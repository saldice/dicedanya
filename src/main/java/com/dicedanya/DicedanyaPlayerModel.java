package com.dicedanya;

import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
    modid = Dicedanya.MOD_ID,
    bus = Mod.EventBusSubscriber.Bus.FORGE,
    value = Dist.CLIENT
)
public class DicedanyaPlayerModel {

    @SubscribeEvent
    public static void onRenderPlayer(RenderPlayerEvent.Pre event) {

        if (Minecraft.getInstance().player == null) return;

        if (!event.getEntity().equals(Minecraft.getInstance().player)) {
            return;
        }

        float height = (float) (
            0.75 + DicedanyaScreen.maleHeight * 0.5
        );

        event.getPoseStack().scale(1.0F, height, 1.0F);
    }
}
