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

        // Объём груди: две отдельные округлые формы
        root.addOrReplaceChild(
            "chestLeft",
            CubeListBuilder.create()
                .texOffs(16, 16)
                .addBox(-2.3F, -10.5F, -3.0F, 2.2F, 2.8F, 2.0F),
            PartPose.ZERO
        );

        root.addOrReplaceChild(
            "chestRight",
            CubeListBuilder.create()
                .texOffs(16, 16)
                .addBox(0.1F, -10.5F, -3.0F, 2.2F, 2.8F, 2.0F),
            PartPose.ZERO
        );

        // Область талии
        root.addOrReplaceChild(
            "waist",
            CubeListBuilder.create()
                .texOffs(16, 16)
                .addBox(-3.3F, -6.5F, -2.3F, 6.6F, 4.0F, 4.6F),
            PartPose.ZERO
        );

        // Бёдра
        root.addOrReplaceChild(
            "hips",
            CubeListBuilder.create()
                .texOffs(16, 16)
                .addBox(-4.5F, -3.5F, -2.5F, 9.0F, 3.5F, 5.0F),
            PartPose.ZERO
        );

        // Объём ягодиц сзади
        root.addOrReplaceChild(
            "buttocks",
            CubeListBuilder.create()
                .texOffs(16, 16)
                .addBox(-4.3F, -3.5F, 1.5F, 8.6F, 3.5F, 2.5F),
            PartPose.ZERO
        );

        return LayerDefinition.create(mesh, 64, 64);
    }
}
