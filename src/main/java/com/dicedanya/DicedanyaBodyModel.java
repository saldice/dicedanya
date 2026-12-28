package com.dicedanya;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.resources.ResourceLocation;

public class DicedanyaBodyModel {

    public static final ModelLayerLocation LAYER_LOCATION =
        new ModelLayerLocation(
            new ResourceLocation(Dicedanya.MOD_ID, "body"),
            "main"
        );

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild(
            "chest",
            CubeListBuilder.create()
                .texOffs(16, 16)
                .addBox(-4.5F, 1F, -2.5F, 9F, 5F, 5F),
            PartPose.ZERO
        );

        root.addOrReplaceChild(
            "waist",
            CubeListBuilder.create()
                .texOffs(16, 16)
                .addBox(-3.5F, 5F, -2.2F, 7F, 4F, 4.4F),
            PartPose.ZERO
        );

        root.addOrReplaceChild(
            "hips",
            CubeListBuilder.create()
                .texOffs(16, 16)
                .addBox(-4.5F, 8F, -2.5F, 9F, 3F, 5F),
            PartPose.ZERO
        );

        root.addOrReplaceChild(
            "buttocks",
            CubeListBuilder.create()
                .texOffs(16, 16)
                .addBox(-4.5F, 7F, 1.5F, 9F, 4F, 2F),
            PartPose.ZERO
        );

        return LayerDefinition.create(mesh, 64, 64);
    }
}
