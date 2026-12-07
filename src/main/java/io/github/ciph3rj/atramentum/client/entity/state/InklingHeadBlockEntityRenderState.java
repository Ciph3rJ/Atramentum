package io.github.ciph3rj.atramentum.client.entity.state;

import io.github.ciph3rj.atramentum.block.head.InklingHeadBlock;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.SkullBlock;

public class InklingHeadBlockEntityRenderState extends BlockEntityRenderState {
    public float animationProgress;
    public Direction direction;
    public float rotationDegrees;
    public SkullBlock.Type skullType;
    public RenderType renderType;

    public InklingHeadBlockEntityRenderState() {
        this.direction = Direction.NORTH;
        this.skullType = InklingHeadBlock.Types.INKLING;
    }
}
