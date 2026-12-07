package io.github.ciph3rj.atramentum.client.entity.state;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

public class InkBlastRenderState extends EntityRenderState {
    public float xRot;
    public float yRot;
    public Level level;
    public BlockPos blockPos;
    public final ItemStackRenderState itemStackRenderState = new ItemStackRenderState();
}
