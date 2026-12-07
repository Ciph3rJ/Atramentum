package io.github.ciph3rj.atramentum.client.entity.renderer;

import io.github.ciph3rj.atramentum.Atramentum;
import io.github.ciph3rj.atramentum.client.entity.model.InkologerModel;
import io.github.ciph3rj.atramentum.client.entity.state.InkologerRenderState;
import io.github.ciph3rj.atramentum.entity.Inkologer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class InkologerRenderer extends MobRenderer<Inkologer, InkologerRenderState, InkologerModel> {
    private static final Identifier TEXTURE = Atramentum.id("textures/entity/inkologer.png");

    public InkologerRenderer(EntityRendererProvider.Context context) {
        super(context, new InkologerModel(context.bakeLayer(InkologerModel.INKOLOGER)), 0.5f);
    }

    @Override
    public Identifier getTextureLocation(InkologerRenderState livingEntityRenderState) {
        return TEXTURE;
    }

    @Override
    public InkologerRenderState createRenderState() {
        return new InkologerRenderState();
    }

    @Override
    public void extractRenderState(Inkologer livingEntity, InkologerRenderState livingEntityRenderState, float f) {
        super.extractRenderState(livingEntity, livingEntityRenderState, f);
        livingEntityRenderState.isCastingSpell = livingEntity.isCastingSpell();
        livingEntityRenderState.isDoingWololo = livingEntity.getWololoTarget() != null;
    }
}
