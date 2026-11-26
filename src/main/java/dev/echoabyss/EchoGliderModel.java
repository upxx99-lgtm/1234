package dev.echoabyss;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class EchoGliderModel extends EntityModel<EchoGliderRenderState> {
    private final ModelPart body;
    private final ModelPart leftWing;
    private final ModelPart rightWing;
    private final ModelPart tail;

    public EchoGliderModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.leftWing = root.getChild("left_wing");
        this.rightWing = root.getChild("right_wing");
        this.tail = root.getChild("tail");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -2F, -4F, 6F, 4F, 8F), PartPose.offset(0F, 23F, 0F));
        root.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(0, 12).addBox(0F, -0.5F, -4F, 10F, 1F, 8F), PartPose.offsetAndRotation(3F, 22F, 0F, 0F, 0F, 0F));
        root.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(20, 12).addBox(-10F, -0.5F, -4F, 10F, 1F, 8F), PartPose.offsetAndRotation(-3F, 22F, 0F, 0F, 0F, 0F));
        root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 21).addBox(-1F, -1F, 0F, 2F, 2F, 4F), PartPose.offsetAndRotation(0F, 23F, 4F, 0.3F, 0F, 0F));
        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    public void setupAnim(EchoGliderRenderState state) {
        super.setupAnim(state);
        float flap = state.flapProgress * 0.3F;
        this.leftWing.zRot = flap;
        this.rightWing.zRot = -flap;
        this.body.y = 23F - Mth.sin(state.flapProgress * 0.1F) * 0.2F;
        this.tail.xRot = 0.3F + Mth.sin(state.flapProgress * 0.15F) * 0.1F;
    }
}