package io.github.ciph3rj.atramentum.client.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.ciph3rj.atramentum.Atramentum;
import io.github.ciph3rj.atramentum.client.entity.model.InklingModel;
import io.github.ciph3rj.atramentum.client.entity.state.InklingRenderState;
import io.github.ciph3rj.atramentum.entity.Inkling;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.resources.Identifier;

public class InklingRenderer extends MobRenderer<Inkling, InklingRenderState, InklingModel> {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(Atramentum.MOD_ID, "textures/entity/inkling.png");

    public InklingRenderer(EntityRendererProvider.Context context) {
        super(context, new InklingModel(context.bakeLayer(InklingModel.INKLING)), 0.5f);
    }

    @Override
    public void submit(InklingRenderState livingEntityRenderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState) {
        poseStack.scale(1.25f, 1.25f, 1.25f);
        super.submit(livingEntityRenderState, poseStack, submitNodeCollector, cameraRenderState);
    }

    @Override
    public void extractRenderState(Inkling livingEntity, InklingRenderState livingEntityRenderState, float f) {
        super.extractRenderState(livingEntity, livingEntityRenderState, f);
        livingEntityRenderState.hasTarget = livingEntity.isAggressive();
        livingEntityRenderState.hasCustomName = livingEntity.hasCustomName();
        livingEntityRenderState.getCustomName = livingEntity.getCustomName();
    }

    @Override
    public Identifier getTextureLocation(InklingRenderState livingEntityRenderState) {
        return TEXTURE;
    }


    @Override
    public InklingRenderState createRenderState() {
        return new InklingRenderState();
    }
}