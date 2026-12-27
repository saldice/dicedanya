package com.dicedanya;

import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
    modid = Dicedanya.MOD_ID,
    bus = Mod.EventBusSubscriber.Bus.FORGE,
    value = Dist.CLIENT
)
public class DicedanyaClientEvents {

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        if (DicedanyaClient.OPEN_EDITOR != null
                && DicedanyaClient.OPEN_EDITOR.consumeClick()) {
            Minecraft.getInstance().setScreen(new DicedanyaScreen());
        }
    }
}
