package io.github.ciph3rj.atramentum.mixin;

import io.github.ciph3rj.atramentum.util.accessors.HumanoidRenderStateAccessor;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(HumanoidRenderState.class)
public abstract class HumanoidRenderStateMixin implements HumanoidRenderStateAccessor {
    private Entity entity;
    @Override
    public Entity getRide() {
        return entity;
    }

    @Override
    public void setRide(Entity entity) {
        this.entity = entity;
    }
}
