package com.dicedanya;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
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

    private final ModelPart root;
    private final ModelPart chest;
    private final ModelPart waist;
    private final ModelPart hips;
    private final ModelPart buttocks;

    public DicedanyaBodyModel(ModelPart root) {
        this.root = root;
        this.chest = root.getChild("chest");
        this.waist = root.getChild("waist");
        this.hips = root.getChild("hips");
        this.buttocks = root.getChild("buttocks");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Верхняя часть торса
        root.addOrReplaceChild(
            "chest",
            CubeListBuilder.create()
                .texOffs(16, 16)
                .addBox(
                    -4.0F, -12.0F, -2.0F,
                    8.0F, 5.0F, 4.0F
                ),
            PartPose.ZERO
        );

        // Сужение талии
        root.addOrReplaceChild(
            "waist",
            CubeListBuilder.create()
                .texOffs(16, 16)
                .addBox(
                    -3.0F, -7.0F, -1.8F,
                    6.0F, 4.0F, 3.6F
                ),
            PartPose.ZERO
        );

        // Бёдра
        root.addOrReplaceChild(
            "hips",
            CubeListBuilder.create()
                .texOffs(16, 16)
                .addBox(
                    -4.0F, -3.0F, -2.0F,
                    8.0F, 3.0F, 4.0F
                ),
            PartPose.ZERO
        );

        // Объём ягодиц сзади
        root.addOrReplaceChild(
            "buttocks",
            CubeListBuilder.create()
                .texOffs(16, 16)
                .addBox(
                    -4.0F, -3.0F, 1.5F,
                    8.0F, 3.0F, 2.0F
                ),
            PartPose.ZERO
        );

        return LayerDefinition.create(mesh, 64, 64);
    }

    public void copyBodyPose(ModelPart playerBody) {
        root.copyFrom(playerBody);
    }

    public void applyShape(
        double chestValue,
        double waistValue,
        double hipsValue,
        double buttocksValue
    ) {
        chest.xScale = (float) (1.0 + chestValue * 0.5);
        chest.yScale = (float) (1.0 + chestValue * 0.25);
        chest.zScale = (float) (1.0 + chestValue * 0.7);

        waist.xScale = (float) (1.0 - waistValue * 0.35);
        waist.yScale = 1.0F;
        waist.zScale = (float) (1.0 - waistValue * 0.2);

        hips.xScale = (float) (1.0 + hipsValue * 0.5);
        hips.yScale = 1.0F;
        hips.zScale = (float) (1.0 + hipsValue * 0.2);

        buttocks.xScale = (float) (1.0 + buttocksValue * 0.5);
        buttocks.yScale = (float) (1.0 + buttocksValue * 0.3);
        buttocks.zScale = (float) (1.0 + buttocksValue * 0.8);
    }

    public void render(
        PoseStack poseStack,
        VertexConsumer consumer,
        int packedLight,
        int packedOverlay
    ) {
        root.render(
            poseStack,
            consumer,
            packedLight,
            packedOverlay
        );
    }
}
