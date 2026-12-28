package com.dicedanya;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.resources.ResourceLocation;

public class DicedanyaBodyModel {

    public static final ModelLayerLocation LAYER_LOCATION =
        new ModelLayerLocation(
            new ResourceLocation(Dicedanya.MOD_ID, "body"),
            "main"
        );

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();

        return LayerDefinition.create(mesh, 64, 64);
    }
}
