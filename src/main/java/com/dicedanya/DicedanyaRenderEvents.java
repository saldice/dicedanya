package com.dicedanya;

import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
    modid = Dicedanya.MOD_ID,
    bus = Mod.EventBusSubscriber.Bus.MOD,
    value = Dist.CLIENT
)
public class DicedanyaRenderEvents {

    @SubscribeEvent
    public static void registerLayers(
        EntityRenderersEvent.RegisterLayerDefinitions event
    ) {
        event.registerLayerDefinition(
            DicedanyaBodyModel.LAYER_LOCATION,
            DicedanyaBodyModel::createBodyLayer
        );
    }

    @SubscribeEvent
    public static void addLayers(
        EntityRenderersEvent.AddLayers event
    ) {
        PlayerRenderer normal = event.getSkin("default");
        PlayerRenderer slim = event.getSkin("slim");

        if (normal != null) {
            normal.addLayer(
                new DicedanyaBodyLayer(
                    normal,
                    event.getEntityModels()
                )
            );
        }

        if (slim != null) {
            slim.addLayer(
                new DicedanyaBodyLayer(
                    slim,
                    event.getEntityModels()
                )
            );
        }
    }
}
