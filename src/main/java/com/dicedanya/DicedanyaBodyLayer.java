package com.dicedanya;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.player.Player;

public class DicedanyaBodyLayer
    extends RenderLayer<Player, PlayerModel<Player>> {

    private final DicedanyaBodyModel bodyModel;

    public DicedanyaBodyLayer(
        RenderLayerParent<Player, PlayerModel<Player>> parent,
        net.minecraft.client.model.geom.EntityModelSet modelSet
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
        Player player,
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

        PlayerModel<Player> parent = getParentModel();

        bodyModel.copyBodyPose(parent.body);

        VertexConsumer consumer = buffer.getBuffer(
            RenderType.entityCutoutNoCull(player.getSkinTextureLocation())
        );

        bodyModel.render(
            poseStack,
            consumer,
            packedLight,
            OverlayTexture.NO_OVERLAY
        );
    }
}
