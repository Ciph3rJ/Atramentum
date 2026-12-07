// Made with Blockbench 5.0.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports

package io.github.ciph3rj.atramentum.client.entity.model;

import io.github.ciph3rj.atramentum.Atramentum;
import io.github.ciph3rj.atramentum.client.entity.animations.InklingAnimations;
import io.github.ciph3rj.atramentum.client.entity.state.InklingRenderState;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class InklingModel extends EntityModel<InklingRenderState> {
	public static final ModelLayerLocation INKLING = new ModelLayerLocation(Atramentum.id("inkling"), "main");
	public static final ModelLayerLocation INKLING_HEAD = new ModelLayerLocation(Atramentum.id("inkling_head"), "main");
	private final ModelPart inkling;
	private final ModelPart head;

	private final KeyframeAnimation walkingAnimation;
	private final KeyframeAnimation attackingAnimation;
	private final KeyframeAnimation idlingAnimation;
	private final KeyframeAnimation summoningAnimation;

	public InklingModel(ModelPart root) {
        super(root);
        this.inkling = root.getChild("inkling");
		this.head = inkling.getChild("body").getChild("head");

		walkingAnimation = InklingAnimations.walking.bake(root);
		attackingAnimation = InklingAnimations.attacking.bake(root);
		idlingAnimation = InklingAnimations.idle.bake(root);
		summoningAnimation = InklingAnimations.summon.bake(root);
	}

	public static LayerDefinition getTexturedModelData() {
		MeshDefinition modelData = new MeshDefinition();
		PartDefinition modelPartData = modelData.getRoot();
		PartDefinition inkling = modelPartData.addOrReplaceChild("inkling", CubeListBuilder.create(), PartPose.offset(1.0F, 24.0F, 0.0F));

		PartDefinition left_leg = inkling.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(22, 9).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, -4.0F, 1.5F));

		PartDefinition right_leg = inkling.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(22, 9).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, -4.0F, 1.5F));

		PartDefinition body = inkling.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 9).addBox(-4.0F, -8.0F, 0.0F, 8.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, -3.0F, 0.0F));

		PartDefinition cube_r1 = body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(34, -3).mirror().addBox(1.0F, -7.0F, 0.0F, 0.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, -1.0F, 2.0F, 0.0F, -0.6545F, 0.0F));

		PartDefinition cube_r2 = body.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(34, -3).addBox(-1.0F, -7.0F, 0.0F, 0.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -1.0F, 2.0F, 0.0F, 0.6545F, 0.0F));

		PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -5.0F, -1.5F, 10.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(24, 21).addBox(5.0F, -5.0F, 0.6F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(24, 21).mirror().addBox(-8.0F, -5.0F, 0.6F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, -8.0F, 1.0F));

		PartDefinition cube_r3 = head.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(28, 0).mirror().addBox(-2.0F, -2.0F, 1.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-6.0F, -5.0F, -0.4F, 0.0F, 0.0F, 0.5672F));

		PartDefinition cube_r4 = head.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(28, 0).addBox(-1.0F, -2.0F, 1.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, -5.0F, -0.4F, 0.0F, 0.0F, -0.5672F));

		PartDefinition left_arm = inkling.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 20).addBox(0.0F, -1.0F, -1.5F, 3.0F, 9.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(0, 32).addBox(3.0F, -1.0F, 0.0F, 3.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, -10.0F, 1.5F));

		PartDefinition right_arm = inkling.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 20).mirror().addBox(-3.0F, -1.0F, -1.5F, 3.0F, 9.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(0, 32).mirror().addBox(-6.0F, -1.0F, 0.0F, 3.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-5.0F, -10.0F, 1.5F));
		return LayerDefinition.create(modelData, 64, 64);
	}

	@Override
	public void setupAnim(InklingRenderState object) {
		super.setupAnim(object);
		this.setHeadAngles(object.yRot, object.xRot);
		if (!object.hasTarget) {
			this.walkingAnimation.applyWalk(object.walkAnimationPos, object.walkAnimationSpeed, 2, 2.5f);
			this.idlingAnimation.apply(object.idleAnimationState, object.ageInTicks, 1);
		} else this.attackingAnimation.applyWalk(object.walkAnimationPos, object.walkAnimationSpeed, 2, 2.5f);
		this.summoningAnimation.apply(object.summoningAnimationState, object.ageInTicks);
	}

	private void setHeadAngles(float headYaw, float headPitch) {
		headYaw = Mth.clamp(headYaw, -30.0F, 30.0F);
		headPitch = Mth.clamp(headPitch, -25.0F, 45.0F);

		this.head.yRot = headYaw * 0.017453292F;
		this.head.xRot = headPitch * 0.017453292F;
	}

	public static PartDefinition addHead(CubeDeformation cubeDeformation, MeshDefinition meshDefinition) {
		PartDefinition partDefinition = meshDefinition.getRoot();
		PartDefinition partDefinition2 = partDefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -5.0F, -1.5F, 10.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(24, 21).addBox(5.0F, -5.0F, 0.6F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(24, 21).mirror().addBox(-8.0F, -5.0F, 0.6F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, -8.0F, 1.0F));

		partDefinition2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(28, 0).mirror(true).addBox(-2.0F, -2.0F, 1.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-6.0F, -5.0F, -0.4F, 0.0F, 0.0F, 0.5672F));
		partDefinition2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(28, 0).addBox(-1.0F, -2.0F, 1.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, -5.0F, -0.4F, 0.0F, 0.0F, -0.5672F));
		return partDefinition2;
	}
}