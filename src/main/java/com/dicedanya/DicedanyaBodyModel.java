package com.dicedanya;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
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

        // Верхняя часть тела
        root.addOrReplaceChild(
            "chest",
            CubeListBuilder.create()
                .texOffs(16, 16)
                .addBox(-4.2F, 0.5F, -2.4F, 8.4F, 5.5F, 4.8F),
            PartPose.ZERO
        );

        // Талия
        root.addOrReplaceChild(
            "waist",
            CubeListBuilder.create()
                .texOffs(16, 16)
                .addBox(-3.2F, 5.5F, -2.1F, 6.4F, 3.5F, 4.2F),
            PartPose.ZERO
        );

        // Бёдра
        root.addOrReplaceChild(
            "hips",
            CubeListBuilder.create()
                .texOffs(16, 16)
                .addBox(-4.3F, 8.5F, -2.4F, 8.6F, 3.5F, 4.8F),
            PartPose.ZERO
        );

        // Ягодицы
        root.addOrReplaceChild(
            "buttocks",
            CubeListBuilder.create()
                .texOffs(16, 16)
                .addBox(-4.2F, 8.0F, 1.6F, 8.4F, 3.5F, 2.2F),
            PartPose.ZERO
        );

        return LayerDefinition.create(mesh, 64, 64);
    }
}
