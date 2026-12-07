package io.github.ciph3rj.atramentum.client.entity.model;

import io.github.ciph3rj.atramentum.Atramentum;
import io.github.ciph3rj.atramentum.client.entity.animations.InkologerAnimations;
import io.github.ciph3rj.atramentum.client.entity.state.InkologerRenderState;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class InkologerModel extends EntityModel<InkologerRenderState> {
    public static final ModelLayerLocation INKOLOGER = new ModelLayerLocation(Atramentum.id("inkologer"), "main");
    private final ModelPart inkologer;
    private final ModelPart head;

    private final KeyframeAnimation walkingAnimation;
    private final KeyframeAnimation summonInklingAnimation;

    public InkologerModel(ModelPart modelPart) {
        super(modelPart);
        this.inkologer = root.getChild("inkologer");
        this.head = this.inkologer.getChild("head");

        walkingAnimation = InkologerAnimations.walk.bake(root);
        summonInklingAnimation = InkologerAnimations.summon_inkling.bake(root);
    }
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition inkologer = partdefinition.addOrReplaceChild("inkologer", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition head = inkologer.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -10.0F, -4.0F, 8.0F, 10.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(32, 0).addBox(-4.0F, -10.0F, -4.0F, 8.0F, 10.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offset(0.0F, -24.0F, 0.0F));

        PartDefinition nose = head.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(24, 0).addBox(-1.0F, -1.0F, -6.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 0.0F));

        PartDefinition body = inkologer.addOrReplaceChild("body", CubeListBuilder.create().texOffs(16, 20).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 12.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 38).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 20.0F, 6.0F, new CubeDeformation(0.5F)), PartPose.offset(0.0F, -24.0F, 0.0F));

        PartDefinition left_arm = inkologer.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(40, 46).mirror().addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(5.0F, -22.0F, 0.0F));

        PartDefinition right_arm = inkologer.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(40, 46).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, -22.0F, 0.0F));

        PartDefinition left_leg = inkologer.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 22).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(2.0F, -12.0F, 0.0F));

        PartDefinition right_leg = inkologer.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 22).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -12.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(InkologerRenderState object) {
        super.setupAnim(object);
        this.setHeadAngles(object.yRot, object.xRot);
        if (object.isCastingSpell) {
            this.inkologer.getChild("right_arm").z = 0.0F;
            this.inkologer.getChild("right_arm").x = -5.0F;
            this.inkologer.getChild("left_arm").z = 0.0F;
            this.inkologer.getChild("left_arm").x = 5.0F;
            this.inkologer.getChild("right_arm").xRot = Mth.cos((object.ageInTicks * 0.6662F)) * 0.25F;
            this.inkologer.getChild("left_arm").xRot = Mth.cos((object.ageInTicks * 0.6662F)) * 0.25F;
            this.inkologer.getChild("right_arm").zRot = 2.3561945F;
            this.inkologer.getChild("left_arm").zRot = -2.3561945F;
            this.inkologer.getChild("right_arm").yRot = 0.0F;
            this.inkologer.getChild("left_arm").yRot = 0.0F;
        }
        this.walkingAnimation.applyWalk(object.walkAnimationPos, object.walkAnimationSpeed, 2, 2.5f);
    }

    private void setHeadAngles(float headYaw, float headPitch) {
        headYaw = Mth.clamp(headYaw, -30.0F, 30.0F);
        headPitch = Mth.clamp(headPitch, -25.0F, 45.0F);

        this.head.yRot = headYaw * 0.017453292F;
        this.head.xRot = headPitch * 0.017453292F;
    }
}
