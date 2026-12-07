package io.github.ciph3rj.atramentum.client.entity.model;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.object.skull.SkullModelBase;

public class InklingHeadModel extends SkullModelBase {
    private final ModelPart head;
    private final ModelPart leftEar;
    private final ModelPart rightEar;

    public InklingHeadModel(ModelPart modelPart) {
        super(modelPart);
        this.head = this.root().getChild("head");
        this.leftEar = this.head.getChild("cube_r1");
        this.rightEar = this.head.getChild("cube_r2");
    }

    public static LayerDefinition createHeadModel() {
        MeshDefinition meshDefinition = new MeshDefinition();
        InklingModel.addHead(CubeDeformation.NONE, meshDefinition);
        return LayerDefinition.create(meshDefinition, 64, 64);
    }

    public void setupAnim(SkullModelBase.State state) {
        super.setupAnim(state);
        this.head.yRot = state.yRot * ((float)Math.PI / 180F);
        this.head.xRot = state.xRot * ((float)Math.PI / 180F);
    }
}
