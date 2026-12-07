package io.github.ciph3rj.atramentum.client.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.ciph3rj.atramentum.Atramentum;
import io.github.ciph3rj.atramentum.block.head.AbstractInklingHeadBlock;
import io.github.ciph3rj.atramentum.block.head.InklingHeadBlock;
import io.github.ciph3rj.atramentum.block.head.InklingHeadBlockEntity;
import io.github.ciph3rj.atramentum.block.head.WallInklingHeadBlock;
import io.github.ciph3rj.atramentum.client.entity.model.InklingHeadModel;
import io.github.ciph3rj.atramentum.client.entity.model.InklingModel;
import io.github.ciph3rj.atramentum.client.entity.state.InklingHeadBlockEntityRenderState;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.object.skull.SkullModelBase;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.RotationSegment;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

@Environment(EnvType.CLIENT)
public class InklingHeadBlockRenderer implements BlockEntityRenderer<InklingHeadBlockEntity, InklingHeadBlockEntityRenderState> {
    private final InklingHeadModel model;

    public InklingHeadBlockRenderer(BlockEntityRendererProvider.Context context) {
        EntityModelSet entityModelSet = context.entityModelSet();
        this.model = new InklingHeadModel(entityModelSet.bakeLayer(InklingModel.INKLING_HEAD));
    }

    @Override
    public InklingHeadBlockEntityRenderState createRenderState() {
        return new InklingHeadBlockEntityRenderState();
    }

    @Override
    public void extractRenderState(InklingHeadBlockEntity skullBlockEntity, InklingHeadBlockEntityRenderState skullBlockRenderState, float f, Vec3 vec3, ModelFeatureRenderer.@Nullable CrumblingOverlay crumblingOverlay) {
        BlockEntityRenderState.extractBase(skullBlockEntity, skullBlockRenderState, crumblingOverlay);
        BlockState blockState = skullBlockEntity.getBlockState();
        boolean bl = blockState.getBlock() instanceof WallInklingHeadBlock;
        skullBlockRenderState.direction = bl ? blockState.getValue(WallInklingHeadBlock.FACING) : null;
        int i = bl ? RotationSegment.convertToSegment(skullBlockRenderState.direction.getOpposite()) : blockState.getValue(InklingHeadBlock.ROTATION);
        skullBlockRenderState.rotationDegrees = RotationSegment.convertToDegrees(i);
        skullBlockRenderState.skullType = ((AbstractInklingHeadBlock)blockState.getBlock()).getType();
        skullBlockRenderState.renderType = getSkullRenderType();
    }

    @Override
    public void submit(InklingHeadBlockEntityRenderState skullBlockRenderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState) {
        submitSkull(skullBlockRenderState.direction, skullBlockRenderState.rotationDegrees, skullBlockRenderState.animationProgress, poseStack, submitNodeCollector, skullBlockRenderState.lightCoords, model, skullBlockRenderState.renderType, 0, skullBlockRenderState.breakProgress);
    }

    public static void submitSkull(@Nullable Direction direction, float f, float g, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int i, SkullModelBase skullModelBase, RenderType renderType, int j, ModelFeatureRenderer.@Nullable CrumblingOverlay crumblingOverlay) {
        poseStack.pushPose();
        if (direction == null) {
            poseStack.translate(0.5, -0.5, 0.5);
        } else {
            float h = 0.25f;
            poseStack.translate(0.5 - (float)direction.getStepX() * 0.25, -0.159, 0.53 - (float)direction.getStepZ() * 0.25);
        }

        poseStack.scale(-1, -1, 1);
        SkullModelBase.State state = new SkullModelBase.State();
        state.animationPos = g;
        state.yRot = f;
        submitNodeCollector.submitModel(skullModelBase, state, poseStack, getSkullRenderType(), i, OverlayTexture.NO_OVERLAY, j, crumblingOverlay);
        poseStack.popPose();
    }


    public static RenderType getSkullRenderType() {
        return RenderTypes.entityCutoutNoCullZOffset(Atramentum.id("textures/entity/inkling.png"));
    }
}
