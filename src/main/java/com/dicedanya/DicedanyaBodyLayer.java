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
import net.minecraft.client.renderer.texture.OverlayTexture;

public class DicedanyaBodyLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {

    private final ModelPart chestLeft;
    private final ModelPart chestRight;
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

        chestLeft = root.getChild("chestLeft");
        chestRight = root.getChild("chestRight");
        waist = root.getChild("waist");
        hips = root.getChild("hips");
        buttocks = root.getChild("buttocks");
    }

    private double value(int male, int female, int trans, int femboy) {
        return switch (DicedanyaScreen.gender) {
            case MALE -> getMaleValue(male);
            case FEMALE -> getFemaleValue(female);
            case TRANS -> getTransValue(trans);
            case FEMBOY -> getFemboyValue(femboy);
        };
    }

    private double getMaleValue(int id) {
        return switch (id) {
            case 0 -> DicedanyaScreen.maleChest;
            case 1 -> DicedanyaScreen.maleWaist;
            case 2 -> DicedanyaScreen.maleHips;
            default -> DicedanyaScreen.maleButtocks;
        };
    }

    private double getFemaleValue(int id) {
        return switch (id) {
            case 0 -> DicedanyaScreen.femaleChest;
            case 1 -> DicedanyaScreen.femaleWaist;
            case 2 -> DicedanyaScreen.femaleHips;
            default -> DicedanyaScreen.femaleButtocks;
        };
    }

    private double getTransValue(int id) {
        return switch (id) {
            case 0 -> DicedanyaScreen.transChest;
            case 1 -> DicedanyaScreen.transWaist;
            case 2 -> DicedanyaScreen.transHips;
            default -> DicedanyaScreen.transButtocks;
        };
    }

    private double getFemboyValue(int id) {
        return switch (id) {
            case 0 -> DicedanyaScreen.femboyChest;
            case 1 -> DicedanyaScreen.femboyWaist;
            case 2 -> DicedanyaScreen.femboyHips;
            default -> DicedanyaScreen.femboyButtocks;
        };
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

        double chest = value(0, 0, 0, 0);
        double waistValue = value(1, 1, 1, 1);
        double hipsValue = value(2, 2, 2, 2);
        double buttValue = value(3, 3, 3, 3);

        float chestVolume = (float) chest;

        // Грудь: объём и выступ вперёд
        chestLeft.xScale = 1.0F + chestVolume * 0.55F;
        chestLeft.yScale = 1.0F + chestVolume * 0.35F;
        chestLeft.zScale = 1.0F + chestVolume * 1.0F;

        chestRight.xScale = 1.0F + chestVolume * 0.55F;
        chestRight.yScale = 1.0F + chestVolume * 0.35F;
        chestRight.zScale = 1.0F + chestVolume * 1.0F;

        // Талия
        waist.xScale = 1.0F - (float) waistValue * 0.25F;

        // Бёдра
        hips.xScale = 1.0F + (float) hipsValue * 0.45F;
        hips.yScale = 1.0F + (float) hipsValue * 0.15F;

        // Ягодицы
        buttocks.xScale = 1.0F + (float) buttValue * 0.45F;
        buttocks.yScale = 1.0F + (float) buttValue * 0.25F;
        buttocks.zScale = 1.0F + (float) buttValue * 0.9F;

        poseStack.pushPose();

        PlayerModel<AbstractClientPlayer> model = getParentModel();

        renderPart(poseStack, buffer, packedLight, entity, model.body, chestLeft);
        renderPart(poseStack, buffer, packedLight, entity, model.body, chestRight);
        renderPart(poseStack, buffer, packedLight, entity, model.body, waist);
        renderPart(poseStack, buffer, packedLight, entity, model.body, hips);
        renderPart(poseStack, buffer, packedLight, entity, model.body, buttocks);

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
            buffer.getBuffer(
                RenderType.entityCutoutNoCull(entity.getSkinTextureLocation())
            ),
            packedLight,
            OverlayTexture.NO_OVERLAY
        );

        poseStack.popPose();
    }
}
