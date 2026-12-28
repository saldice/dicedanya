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
        Minecraft mc = Minecraft.getInstance();

        if (mc.player == null) return;
        if (event.getEntity() != mc.player) return;

        double height = getHeight();

        float scale = (float) (0.75 + height * 0.5);

        event.getPoseStack().scale(
            1.0F,
            scale,
            1.0F
        );
    }

    private static double getHeight() {
        return switch (DicedanyaScreen.gender) {
            case MALE -> DicedanyaScreen.maleHeight;
            case FEMALE -> DicedanyaScreen.femaleHeight;
            case TRANS -> DicedanyaScreen.transHeight;
            case FEMBOY -> DicedanyaScreen.femboyHeight;
        };
    }
}
