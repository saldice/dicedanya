package com.dicedanya;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

public class DicedanyaBodyLayer extends RenderLayer<Player, PlayerModel<Player>> {

    private final DicedanyaBodyModel bodyModel;

    public DicedanyaBodyLayer(
        RenderLayerParent<Player, PlayerModel<Player>> parent,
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
        Player player,
        float limbSwing,
        float limbSwingAmount,
        float partialTick,
        float ageInTicks,
        float netHeadYaw,
        float headPitch
    ) {
        if (player != net.minecraft.client.Minecraft.getInstance().player) {
            return;
        }

        PlayerModel<Player> parent = getParentModel();

        bodyModel.copyPropertiesFrom(parent);

        ResourceLocation texture = player.getSkinTextureLocation();

        bodyModel.renderToBuffer(
            poseStack,
            buffer.getBuffer(RenderType.entityCutoutNoCull(texture)),
            packedLight,
            OverlayTexture.NO_OVERLAY,
            1.0F, 1.0F, 1.0F, 1.0F
        );
    }
}
