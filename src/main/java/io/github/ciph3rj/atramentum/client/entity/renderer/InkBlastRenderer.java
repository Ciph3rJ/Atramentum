package io.github.ciph3rj.atramentum.client.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import io.github.ciph3rj.atramentum.client.entity.state.InkBlastRenderState;
import io.github.ciph3rj.atramentum.content.AtramentumBlocks;
import io.github.ciph3rj.atramentum.entity.InkBlast;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;

public class InkBlastRenderer extends EntityRenderer<InkBlast, InkBlastRenderState> {
    private final ItemModelResolver itemModelResolver;

    public InkBlastRenderer(EntityRendererProvider.Context context) {
        super(context);
        itemModelResolver = context.getItemModelResolver();
    }

    @Override
    public void submit(InkBlastRenderState thrownKunaiRenderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState) {
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(thrownKunaiRenderState.yRot - 90));
        poseStack.mulPose(Axis.ZP.rotationDegrees(thrownKunaiRenderState.xRot + 225));
        thrownKunaiRenderState.itemStackRenderState.submit(poseStack, submitNodeCollector, thrownKunaiRenderState.lightCoords, OverlayTexture.NO_OVERLAY, thrownKunaiRenderState.outlineColor);
        poseStack.popPose();
        super.submit(thrownKunaiRenderState, poseStack, submitNodeCollector, cameraRenderState);
    }

    @Override
    public void extractRenderState(InkBlast thrownKunai, InkBlastRenderState thrownKunaiRenderState, float f) {
        super.extractRenderState(thrownKunai, thrownKunaiRenderState, f);
        thrownKunaiRenderState.yRot = thrownKunai.getYRot(f);
        thrownKunaiRenderState.xRot = thrownKunai.getXRot(f);
        thrownKunaiRenderState.level = thrownKunai.level();
        thrownKunaiRenderState.blockPos = thrownKunai.blockPosition();
        this.itemModelResolver.updateForNonLiving(thrownKunaiRenderState.itemStackRenderState, AtramentumBlocks.DRIED_INK_FAMILY.driedInk().asItem().getDefaultInstance(), ItemDisplayContext.FIXED, thrownKunai);
    }

    @Override
    public InkBlastRenderState createRenderState() {
        return new InkBlastRenderState();
    }
}
