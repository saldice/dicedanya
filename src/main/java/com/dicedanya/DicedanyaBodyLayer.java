package com.dicedanya;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;

public class DicedanyaBodyLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {

    private final DicedanyaBodyModel bodyModel;

    public DicedanyaBodyLayer(
        RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent,
        EntityModelSet modelSet
    ) {
        super(parent);

        this.bodyModel = new DicedanyaBodyModel(
            modelSet.bakeLayer(DicedanyaBodyModel.LAYER_LOCATION)
        );
    }

    @Override
    public void render(
        PoseStack poseStack,
        MultiBufferSource buffer,
        int packedLight,
        AbstractClientPlayer player,
        float limbSwing,
        float limbSwingAmount,
        float partialTick,
        float ageInTicks,
        float netHeadYaw,
        float headPitch
    ) {
        if (Minecraft.getInstance().player != player) {
            return;
        }

        PlayerModel<AbstractClientPlayer> parent = getParentModel();

        double chest = 0.0;
        double waist = 0.0;
        double hips = 0.0;
        double buttocks = 0.0;

        switch (DicedanyaScreen.gender) {
            case MALE -> {
                chest = DicedanyaScreen.maleChest;
                waist = DicedanyaScreen.maleWaist;
                hips = DicedanyaScreen.maleHips;
                buttocks = DicedanyaScreen.maleButtocks;
            }
            case FEMALE -> {
                chest = DicedanyaScreen.femaleChest;
                waist = DicedanyaScreen.femaleWaist;
                hips = DicedanyaScreen.femaleHips;
                buttocks = DicedanyaScreen.femaleButtocks;
            }
            case TRANS -> {
                chest = DicedanyaScreen.transChest;
                waist = DicedanyaScreen.transWaist;
                hips = DicedanyaScreen.transHips;
                buttocks = DicedanyaScreen.transButtocks;
            }
            case FEMBOY -> {
                chest = DicedanyaScreen.femboyChest;
                waist = DicedanyaScreen.femboyWaist;
                hips = DicedanyaScreen.femboyHips;
                buttocks = DicedanyaScreen.femboyButtocks;
            }
        }

        bodyModel.applyShape(
            chest,
            waist,
            hips,
            buttocks
        );

        VertexConsumer consumer = buffer.getBuffer(
            RenderType.entityCutoutNoCull(
                player.getSkinTextureLocation()
            )
        );

        poseStack.pushPose();

        // Привязываем дополнительные части непосредственно к торсу.
        parent.body.translateAndRotate(poseStack);

        bodyModel.render(
            poseStack,
            consumer,
            packedLight,
            OverlayTexture.NO_OVERLAY
        );

        poseStack.popPose();
    }
}
