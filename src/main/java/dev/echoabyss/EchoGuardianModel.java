package dev.echoabyss;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class EchoGuardianModel extends EntityModel<EchoGuardianRenderState> {
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart leftArm;
    private final ModelPart rightArm;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;
    private final ModelPart crystal;

    public EchoGuardianModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.leftArm = root.getChild("left_arm");
        this.rightArm = root.getChild("right_arm");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
        this.crystal = root.getChild("crystal");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -8F, -4F, 8F, 8F, 8F), PartPose.offset(0F, -10F, 0F));
        head.addOrReplaceChild("eye", CubeListBuilder.create().texOffs(24, 0).addBox(-1F, -3F, -4.1F, 2F, 2F, 1F), PartPose.offset(0F, 0F, 0F));
        head.addOrReplaceChild("horn_left", CubeListBuilder.create().texOffs(32, 0).addBox(-1F, -6F, -1F, 2F, 6F, 2F), PartPose.offsetAndRotation(3F, -8F, 0F, 0F, 0F, -0.2F));
        head.addOrReplaceChild("horn_right", CubeListBuilder.create().texOffs(32, 0).addBox(-1F, -6F, -1F, 2F, 6F, 2F), PartPose.offsetAndRotation(-3F, -8F, 0F, 0F, 0F, 0.2F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 16).addBox(-6F, 0F, -3F, 12F, 12F, 6F), PartPose.offset(0F, -2F, 0F));
        body.addOrReplaceChild("crystal_core", CubeListBuilder.create().texOffs(36, 16).addBox(-2F, 2F, -4.1F, 4F, 6F, 1F), PartPose.offset(0F, 0F, 0F));

        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(48, 0).addBox(-2F, -1F, -2F, 4F, 12F, 4F), PartPose.offset(7F, -9F, 0F));
        leftArm.addOrReplaceChild("claw", CubeListBuilder.create().texOffs(64, 0).addBox(-1.5F, 10F, -2.5F, 3F, 4F, 5F), PartPose.offset(0F, 0F, 0F));

        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(48, 16).addBox(-2F, -1F, -2F, 4F, 12F, 4F), PartPose.offset(-7F, -9F, 0F));
        rightArm.addOrReplaceChild("claw", CubeListBuilder.create().texOffs(64, 9).addBox(-1.5F, 10F, -2.5F, 3F, 4F, 5F), PartPose.offset(0F, 0F, 0F));

        root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 34).addBox(-2F, 0F, -2F, 4F, 10F, 4F), PartPose.offset(3F, 10F, 0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(16, 34).addBox(-2F, 0F, -2F, 4F, 10F, 4F), PartPose.offset(-3F, 10F, 0F));

        root.addOrReplaceChild("crystal", CubeListBuilder.create().texOffs(36, 0).addBox(-3F, -6F, -3F, 6F, 6F, 6F), PartPose.offset(0F, -14F, 0F));

        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public void setupAnim(EchoGuardianRenderState state) {
        super.setupAnim(state);
        float walkPos = state.walkAnimationPos;
        float walkSpeed = state.walkAnimationSpeed;
        float age = state.ageInTicks;
        boolean angry = state.mood == 1;
        boolean hurt = state.mood == 2;
        float attack = state.attack;

        this.head.xRot = state.xRot * Mth.DEG_TO_RAD;
        this.head.yRot = state.yRot * Mth.DEG_TO_RAD;
        this.head.zRot = hurt ? 0.1F : 0.0F;

        this.leftLeg.xRot = Mth.cos(walkPos * 0.66F) * 1.0F * walkSpeed;
        this.rightLeg.xRot = Mth.cos(walkPos * 0.66F + Mth.PI) * 1.0F * walkSpeed;

        float breathe = Mth.sin(age * 0.05F);
        this.body.xRot = 0.02F * breathe + (angry ? 0.1F : 0.0F) + (hurt ? 0.15F : 0.0F);

        float armSwing = Mth.cos(walkPos * 0.66F) * 0.5F * walkSpeed;
        this.leftArm.xRot = armSwing - attack * 1.2F;
        this.rightArm.xRot = -armSwing - attack * 1.2F;
        this.leftArm.zRot = angry ? 0.15F : 0.0F;
        this.rightArm.zRot = angry ? -0.15F : 0.0F;

        this.crystal.yRot = age * 0.02F;
        this.crystal.xRot = Mth.sin(age * 0.03F) * 0.1F;
    }
}