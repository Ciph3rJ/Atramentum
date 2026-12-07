package io.github.ciph3rj.atramentum.client.entity.model;

import io.github.ciph3rj.atramentum.Atramentum;
import io.github.ciph3rj.atramentum.client.entity.animations.InkBlobAnimations;
import io.github.ciph3rj.atramentum.client.entity.state.InkBlobRenderState;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class InkBlobModel extends EntityModel<InkBlobRenderState> {
	public static final ModelLayerLocation INK_BLOB = new ModelLayerLocation(Atramentum.id("ink_blob"), "main");
	private final ModelPart blob;
	private final KeyframeAnimation blobAnimation;

	public InkBlobModel(ModelPart root) {
        super(root);
        this.blob = root.getChild("blob");

		blobAnimation = InkBlobAnimations.blob.bake(root);
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition blob = partdefinition.addOrReplaceChild("blob", CubeListBuilder.create().texOffs(0, 38).addBox(4.0F, -3.0F, 3.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(28, 0).addBox(-5.0F, -10.0F, 1.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.25F))
				.texOffs(24, 36).addBox(-5.0F, -10.0F, -3.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(28, 8).addBox(-5.0F, -7.0F, -3.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.25F))
				.texOffs(28, 16).addBox(-1.0F, -10.0F, -3.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.75F))
				.texOffs(24, 26).addBox(-1.0F, -5.0F, 1.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(0, 14).addBox(-4.0F, -5.0F, -6.0F, 7.0F, 5.0F, 7.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-1.0F, -7.0F, -4.0F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F))
				.texOffs(0, 26).addBox(-7.0F, -6.0F, 1.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
				.texOffs(12, 38).addBox(-7.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(InkBlobRenderState object) {
		super.setupAnim(object);
		this.blobAnimation.apply(object.blobAnimationState, object.ageInTicks, 1);
	}
}