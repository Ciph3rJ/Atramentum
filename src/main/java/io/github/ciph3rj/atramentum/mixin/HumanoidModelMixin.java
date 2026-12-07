package io.github.ciph3rj.atramentum.mixin;

import io.github.ciph3rj.atramentum.entity.InkBlob;
import io.github.ciph3rj.atramentum.util.accessors.HumanoidRenderStateAccessor;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HumanoidModel.class)
public class HumanoidModelMixin<T extends HumanoidRenderState> {
    @Shadow
    @Final
    public ModelPart rightLeg;

    @Shadow
    @Final
    public ModelPart leftLeg;

    @Shadow
    @Final
    public ModelPart rightArm;

    @Shadow
    @Final
    public ModelPart leftArm;

    @Inject(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V", at = @At("TAIL"), cancellable = true)
    public void stand(T humanoidRenderState, CallbackInfo ci) {
        if (humanoidRenderState.isPassenger && humanoidRenderState instanceof HumanoidRenderStateAccessor modelAccessor && modelAccessor.getRide() instanceof InkBlob) {
            float g = humanoidRenderState.walkAnimationPos;
            float h = humanoidRenderState.walkAnimationSpeed;
            this.rightArm.xRot = Mth.cos((double)(g * 0.6662F + (float)Math.PI)) * 2.0F * h * 0.5F / humanoidRenderState.speedValue;
            this.leftArm.xRot = Mth.cos((double)(g * 0.6662F)) * 2.0F * h * 0.5F / humanoidRenderState.speedValue;
            this.rightLeg.xRot = Mth.cos((double)(g * 0.6662F)) * 1.4F * h / humanoidRenderState.speedValue;
            this.leftLeg.xRot = Mth.cos((double)(g * 0.6662F + (float)Math.PI)) * 1.4F * h / humanoidRenderState.speedValue;
            this.rightLeg.yRot = 0.005F;
            this.leftLeg.yRot = -0.005F;
            this.rightLeg.zRot = 0.005F;
            this.leftLeg.zRot = -0.005F;
        }
    }
}
