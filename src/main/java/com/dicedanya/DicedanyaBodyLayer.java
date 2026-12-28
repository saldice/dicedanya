package com.dicedanya;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.util.Mth;

public class DicedanyaBodyLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {

    private final ModelPart chest;
    private final ModelPart waist;
    private final ModelPart hips;
    private final ModelPart buttocks;

    public DicedanyaBodyLayer(
        RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent
    ) {
        super(parent);

        ModelPart root = Minecraft.getInstance()
            .getEntityModels()
            .bakeLayer(DicedanyaBodyModel.LAYER_LOCATION);

        chest = root.getChild("chest");
        waist = root.getChild("waist");
        hips = root.getChild("hips");
        buttocks = root.getChild("buttocks");
    }

    @Override
    public void render(
        PoseStack poseStack,
        MultiBufferSource buffer,
        int packedLight,
        AbstractClientPlayer entity,
        float limbSwing,
        float limbSwingAmount,
        float partialTick,
        float ageInTicks,
        float netHeadYaw,
        float headPitch
    ) {
        if (Minecraft.getInstance().player != entity) return;

        double chestValue = DicedanyaScreen.gender == DicedanyaGender.MALE
            ? DicedanyaScreen.maleChest
            : DicedanyaScreen.femaleChest;

        double waistValue = DicedanyaScreen.gender == DicedanyaGender.MALE
            ? DicedanyaScreen.maleWaist
            : DicedanyaScreen.femaleWaist;

        double hipsValue = DicedanyaScreen.gender == DicedanyaGender.MALE
            ? DicedanyaScreen.maleHips
            : DicedanyaScreen.femaleHips;

        double buttValue = DicedanyaScreen.gender == DicedanyaGender.MALE
            ? DicedanyaScreen.maleButtocks
            : DicedanyaScreen.femaleButtocks;

        float chestScale = 0.75F + (float) chestValue * 0.5F;
        float waistScale = 0.75F + (float) waistValue * 0.5F;
        float hipsScale = 0.75F + (float) hipsValue * 0.5F;
        float buttScale = 0.75F + (float) buttValue * 0.5F;

        chest.xScale = chestScale;
        waist.xScale = waistScale;
        hips.xScale = hipsScale;
        buttocks.xScale = buttScale;

        poseStack.pushPose();

        poseStack.translate(0.0D, 0.0D, 0.0D);

        var model = getParentModel();

        renderPart(
            poseStack, buffer, packedLight,
            entity, model.body, chest
        );

        renderPart(
            poseStack, buffer, packedLight,
            entity, model.body, waist
        );

        renderPart(
            poseStack, buffer, packedLight,
            entity, model.body, hips
        );

        renderPart(
            poseStack, buffer, packedLight,
            entity, model.body, buttocks
        );

        poseStack.popPose();
    }

    private void renderPart(
        PoseStack poseStack,
        MultiBufferSource buffer,
        int packedLight,
        AbstractClientPlayer entity,
        ModelPart body,
        ModelPart part
    ) {
        poseStack.pushPose();
        body.translateAndRotate(poseStack);

        part.render(
            poseStack,
            buffer.getBuffer(RenderType.entityCutoutNoCull(entity.getSkinTextureLocation())),
            packedLight,
            net.minecraft.client.renderer.texture.OverlayTexture.NO_OVERLAY
        );

        poseStack.popPose();
    }
}
