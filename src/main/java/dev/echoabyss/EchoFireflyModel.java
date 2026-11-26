package dev.echoabyss;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class EchoFireflyModel extends EntityModel<EchoFireflyRenderState> {
    private final ModelPart body;
    private final ModelPart leftWing;
    private final ModelPart rightWing;

    public EchoFireflyModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.leftWing = root.getChild("left_wing");
        this.rightWing = root.getChild("right_wing");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F), PartPose.offset(0F, 24F, 0F));
        root.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(0, 7).addBox(0F, -0.5F, -2F, 4F, 1F, 4F), PartPose.offsetAndRotation(1.5F, 22.5F, 0F, 0F, 0F, 0F));
        root.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(8, 7).addBox(-4F, -0.5F, -2F, 4F, 1F, 4F), PartPose.offsetAndRotation(-1.5F, 22.5F, 0F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 16, 16);
    }

    @Override
    public void setupAnim(EchoFireflyRenderState state) {
        super.setupAnim(state);
        float flap = state.flapProgress * 0.5F;
        this.leftWing.zRot = flap;
        this.rightWing.zRot = -flap;
        this.body.y = 24F - Mth.sin(state.flapProgress * 0.2F) * 0.3F;
    }
}