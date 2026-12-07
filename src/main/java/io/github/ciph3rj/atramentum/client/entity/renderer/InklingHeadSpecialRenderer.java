package io.github.ciph3rj.atramentum.client.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.ciph3rj.atramentum.client.entity.model.InklingHeadModel;
import io.github.ciph3rj.atramentum.client.entity.model.InklingModel;
import net.minecraft.client.model.object.skull.SkullModelBase;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.special.NoDataSpecialModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemDisplayContext;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import java.util.Optional;
import java.util.function.Consumer;

public class InklingHeadSpecialRenderer implements NoDataSpecialModelRenderer {
    private final SkullModelBase model;
    private final float animation;
    private final RenderType renderType;

    public InklingHeadSpecialRenderer(SkullModelBase model, float animation, RenderType renderType) {
        this.model = model;
        this.animation = animation;
        this.renderType = renderType;
    }

    @Override
    public void submit(ItemDisplayContext itemDisplayContext, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int i, int j, boolean bl, int k) {
        InklingHeadBlockRenderer.submitSkull(null, 180, animation, poseStack, submitNodeCollector, i, this.model, this.renderType, k, null);
    }

    @Override
    public void getExtents(Consumer<Vector3fc> consumer) {
        PoseStack poseStack = new PoseStack();
        poseStack.translate(0.5f, -2, 0.5f);
        poseStack.scale(-1, -1, 1);
        SkullModelBase.State state = new SkullModelBase.State();
        state.animationPos = this.animation;
        state.yRot = 180;
        this.model.setupAnim(state);
        this.model.root().getExtentsForGui(poseStack, consumer);
    }

    public static record Unbaked(Optional<Identifier> textureOverride, float animation) implements SpecialModelRenderer.Unbaked {
        public static final MapCodec<Unbaked> CODEC = RecordCodecBuilder.mapCodec(unbakedInstance ->
                unbakedInstance.group(Identifier.CODEC.optionalFieldOf("texture").forGetter(Unbaked::textureOverride),
                                Codec.FLOAT.optionalFieldOf("animation", 0f).forGetter(Unbaked::animation)).apply(unbakedInstance, Unbaked::new));

        public Unbaked() {
            this(Optional.empty(), 0);
        }

        @Override
        public @Nullable SpecialModelRenderer<?> bake(BakingContext bakingContext) {
            SkullModelBase skullModelBase = new InklingHeadModel(bakingContext.entityModelSet().bakeLayer(InklingModel.INKLING_HEAD));
            if (skullModelBase == null) return null;
            else {
                RenderType renderType = InklingHeadBlockRenderer.getSkullRenderType();
                return new InklingHeadSpecialRenderer(skullModelBase, this.animation, renderType);
            }
        }

        @Override
        public MapCodec<? extends SpecialModelRenderer.Unbaked> type() {
            return CODEC;
        }
    }
}
