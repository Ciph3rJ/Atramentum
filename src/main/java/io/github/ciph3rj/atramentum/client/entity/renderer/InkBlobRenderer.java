package io.github.ciph3rj.atramentum.client.entity.renderer;

import io.github.ciph3rj.atramentum.Atramentum;
import io.github.ciph3rj.atramentum.client.entity.model.InkBlobModel;
import io.github.ciph3rj.atramentum.client.entity.state.InkBlobRenderState;
import io.github.ciph3rj.atramentum.entity.InkBlob;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class InkBlobRenderer extends MobRenderer<InkBlob, InkBlobRenderState, InkBlobModel> {
    public InkBlobRenderer(EntityRendererProvider.Context context) {
        super(context, new InkBlobModel(context.bakeLayer(InkBlobModel.INK_BLOB)), 0);
    }

    @Override
    public Identifier getTextureLocation(InkBlobRenderState livingEntityRenderState) {
        return Atramentum.id("textures/entity/ink_blob.png");
    }

    @Override
    public InkBlobRenderState createRenderState() {
        return new InkBlobRenderState();
    }

    @Override
    public void extractRenderState(InkBlob livingEntity, InkBlobRenderState livingEntityRenderState, float f) {
        super.extractRenderState(livingEntity, livingEntityRenderState, f);
        livingEntityRenderState.blobAnimationState = livingEntity.blobAnimationState;
    }
}
