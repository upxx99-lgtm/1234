package dev.echoabyss;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class EchoDrifterModel extends EntityModel<EchoDrifterRenderState> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(EchoAbyss.id("echo_drifter"), "main");
    private final ModelPart body;
    private final ModelPart leftWing;
    private final ModelPart rightWing;

    public EchoDrifterModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.leftWing = root.getChild("left_wing");
        this.rightWing = root.getChild("right_wing");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 6.0F, 4.0F),
            PartPose.offset(0.0F, 24.0F, 0.0F));

        root.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(16, 0).addBox(0.0F, -1.0F, -4.0F, 8.0F, 2.0F, 8.0F),
            PartPose.offset(2.0F, 22.0F, 0.0F));

        root.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(16, 10).addBox(-8.0F, -1.0F, -4.0F, 8.0F, 2.0F, 8.0F),
            PartPose.offset(-2.0F, 22.0F, 0.0F));

        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    public void setupAnim(EchoDrifterRenderState state) {
        super.setupAnim(state);
        float flap = state.flapProgress * 0.5F;
        this.leftWing.xRot = Mth.sin(flap) * 0.8F;
        this.rightWing.xRot = Mth.sin(flap) * 0.8F;
        this.leftWing.zRot = Mth.cos(flap) * 0.3F;
        this.rightWing.zRot = -Mth.cos(flap) * 0.3F;
    }
}