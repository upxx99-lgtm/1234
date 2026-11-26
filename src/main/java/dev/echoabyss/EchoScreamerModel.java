package dev.echoabyss;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class EchoScreamerModel extends EntityModel<EchoScreamerRenderState> {
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart leftArm;
    private final ModelPart rightArm;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;
    private final ModelPart mouth;
    private final ModelPart resonator;

    public EchoScreamerModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.leftArm = root.getChild("left_arm");
        this.rightArm = root.getChild("right_arm");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
        this.mouth = root.getChild("mouth");
        this.resonator = root.getChild("resonator");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -7F, -3.5F, 7F, 7F, 7F), PartPose.offset(0F, -11F, 0F));
        PartDefinition mouth = root.addOrReplaceChild("mouth", CubeListBuilder.create().texOffs(28, 0).addBox(-2.5F, -2F, -4.5F, 5F, 4F, 5F), PartPose.offset(0F, -9F, 0F));
        mouth.addOrReplaceChild("jaw_lower", CubeListBuilder.create().texOffs(48, 0).addBox(-2F, 2F, -4F, 4F, 2F, 4F), PartPose.offset(0F, 0F, 0F));
        head.addOrReplaceChild("horn_left", CubeListBuilder.create().texOffs(0, 20).addBox(-1F, -6F, -1F, 2F, 6F, 2F), PartPose.offsetAndRotation(2.5F, -7F, 0F, 0F, 0F, -0.25F));
        head.addOrReplaceChild("horn_right", CubeListBuilder.create().texOffs(8, 20).addBox(-1F, -6F, -1F, 2F, 6F, 2F), PartPose.offsetAndRotation(-2.5F, -7F, 0F, 0F, 0F, 0.25F));

        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 14).addBox(-5F, 0F, -3F, 10F, 12F, 6F), PartPose.offset(0F, -4F, 0F));
        PartDefinition resonator = root.addOrReplaceChild("resonator", CubeListBuilder.create().texOffs(32, 14).addBox(-2.5F, -4F, -2.5F, 5F, 4F, 5F), PartPose.offset(0F, 2F, 0F));
        resonator.addOrReplaceChild("chamber", CubeListBuilder.create().texOffs(0, 32).addBox(-1.5F, -3.5F, -1.5F, 3F, 3F, 3F), PartPose.offset(0F, 0F, 0F));

        root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(24, 14).addBox(-2F, -1F, -2F, 4F, 12F, 4F), PartPose.offset(6F, -9F, 0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(40, 14).addBox(-2F, -1F, -2F, 4F, 12F, 4F), PartPose.offset(-6F, -9F, 0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 32).addBox(-2F, 0F, -2F, 4F, 11F, 4F), PartPose.offset(3F, 8F, 0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(16, 32).addBox(-2F, 0F, -2F, 4F, 11F, 4F), PartPose.offset(-3F, 8F, 0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(EchoScreamerRenderState state) {
        super.setupAnim(state);
        float walkPos = state.walkAnimationPos;
        float walkSpeed = state.walkAnimationSpeed;
        float age = state.ageInTicks;
        float attack = state.attack;
        boolean charging = state.charging;

        this.head.xRot = state.xRot * Mth.DEG_TO_RAD;
        this.head.yRot = state.yRot * Mth.DEG_TO_RAD;

        this.leftLeg.xRot = Mth.cos(walkPos * 0.66F) * 1.0F * walkSpeed;
        this.rightLeg.xRot = Mth.cos(walkPos * 0.66F + Mth.PI) * 1.0F * walkSpeed;

        float breathe = Mth.sin(age * 0.05F);
        this.body.xRot = 0.03F * breathe + (charging ? 0.2F : 0.0F);

        float armSwing = Mth.cos(walkPos * 0.66F) * 0.5F * walkSpeed;
        this.leftArm.xRot = armSwing - attack * 1.2F + (charging ? 0.5F : 0.0F);
        this.rightArm.xRot = -armSwing - attack * 1.2F + (charging ? 0.5F : 0.0F);
        this.leftArm.zRot = charging ? 0.3F : 0.0F;
        this.rightArm.zRot = charging ? -0.3F : 0.0F;

        this.mouth.xRot = charging ? -0.4F * Mth.sin(age * 0.5F) : 0.0F;
        this.resonator.xRot = charging ? 0.2F * Mth.sin(age * 0.5F) : 0.0F;
        this.resonator.yRot = age * 0.03F;
    }
}