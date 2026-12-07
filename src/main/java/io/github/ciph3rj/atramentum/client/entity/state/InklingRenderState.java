package io.github.ciph3rj.atramentum.client.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.state.ArmedEntityRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.AnimationState;

@Environment(EnvType.CLIENT)
public class InklingRenderState extends ArmedEntityRenderState {
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState summoningAnimationState = new AnimationState();
    public boolean hasTarget;
    public boolean hasCustomName;

    public Component getCustomName;
}
