package dev.echoabyss;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class EchoStalkerModel extends EntityModel<EchoStalkerRenderState> {
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart leftArm;
    private final ModelPart rightArm;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;

    public EchoStalkerModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.leftArm = root.getChild("left_arm");
        this.rightArm = root.getChild("right_arm");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -7F, -3.5F, 7F, 7F, 7F), PartPose.offset(0F, -11F, 0F));
        head.addOrReplaceChild("eye_left", CubeListBuilder.create().texOffs(22, 0).addBox(-1.5F, -1.5F, -4.1F, 1.5F, 1.5F, 1F), PartPose.offsetAndRotation(2.5F, -4F, 0F, 0F, 0.3F, 0F));
        head.addOrReplaceChild("eye_right", CubeListBuilder.create().texOffs(26, 0).addBox(0F, -1.5F, -4.1F, 1.5F, 1.5F, 1F), PartPose.offsetAndRotation(-2.5F, -4F, 0F, 0F, -0.3F, 0F));
        head.addOrReplaceChild("mandible_left", CubeListBuilder.create().texOffs(30, 0).addBox(0F, 2F, -4.5F, 2F, 3F, 1F), PartPose.offsetAndRotation(2F, -3F, 0F, -0.3F, 0F, 0F));
        head.addOrReplaceChild("mandible_right", CubeListBuilder.create().texOffs(30, 4).addBox(-2F, 2F, -4.5F, 2F, 3F, 1F), PartPose.offsetAndRotation(-2F, -3F, 0F, -0.3F, 0F, 0F));

        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 14).addBox(-5F, 0F, -3F, 10F, 14F, 6F), PartPose.offset(0F, -4F, 0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(32, 8).addBox(-2F, -1F, -2F, 4F, 14F, 4F), PartPose.offset(6F, -9F, 0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(48, 8).addBox(-2F, -1F, -2F, 4F, 14F, 4F), PartPose.offset(-6F, -9F, 0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 34).addBox(-2F, 0F, -2F, 4F, 12F, 4F), PartPose.offset(3F, 10F, 0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(16, 34).addBox(-2F, 0F, -2F, 4F, 12F, 4F), PartPose.offset(-3F, 10F, 0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(EchoStalkerRenderState state) {
        super.setupAnim(state);
        float walkPos = state.walkAnimationPos;
        float walkSpeed = state.walkAnimationSpeed;
        float age = state.ageInTicks;
        float attack = state.attack;

        this.head.xRot = state.xRot * Mth.DEG_TO_RAD;
        this.head.yRot = state.yRot * Mth.DEG_TO_RAD;

        this.leftLeg.xRot = Mth.cos(walkPos * 0.66F) * 1.0F * walkSpeed;
        this.rightLeg.xRot = Mth.cos(walkPos * 0.66F + Mth.PI) * 1.0F * walkSpeed;

        float breathe = Mth.sin(age * 0.06F);
        this.body.xRot = 0.03F * breathe + (state.stalking ? 0.15F : 0.0F);

        float armSwing = Mth.cos(walkPos * 0.66F) * 0.6F * walkSpeed;
        this.leftArm.xRot = armSwing - attack * 1.4F;
        this.rightArm.xRot = -armSwing - attack * 1.4F;
        this.leftArm.zRot = state.stalking ? 0.2F : 0.0F;
        this.rightArm.zRot = state.stalking ? -0.2F : 0.0F;
    }
}