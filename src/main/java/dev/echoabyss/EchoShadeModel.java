package dev.echoabyss;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class EchoShadeModel extends EntityModel<EchoShadeRenderState> {
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart leftArm;
    private final ModelPart rightArm;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;
    private final ModelPart shadowTrail;

    public EchoShadeModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.leftArm = root.getChild("left_arm");
        this.rightArm = root.getChild("right_arm");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
        this.shadowTrail = root.getChild("shadow_trail");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -6F, -3F, 6F, 6F, 6F), PartPose.offset(0F, -11F, 0F));
        head.addOrReplaceChild("mask", CubeListBuilder.create().texOffs(24, 0).addBox(-2.5F, -5.5F, -3.1F, 5F, 5F, 1F), PartPose.offset(0F, 0F, 0F));
        head.addOrReplaceChild("eye_hole_left", CubeListBuilder.create().texOffs(40, 0).addBox(-2F, -1.5F, -3.2F, 1.5F, 1.5F, 1F), PartPose.offsetAndRotation(2.5F, -4F, 0F, 0F, 0.2F, 0F));
        head.addOrReplaceChild("eye_hole_right", CubeListBuilder.create().texOffs(44, 0).addBox(0.5F, -1.5F, -3.2F, 1.5F, 1.5F, 1F), PartPose.offsetAndRotation(-2.5F, -4F, 0F, 0F, -0.2F, 0F));

        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 12).addBox(-4F, 0F, -2F, 8F, 12F, 4F), PartPose.offset(0F, -5F, 0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(24, 12).addBox(-1.5F, -1F, -1.5F, 3F, 12F, 3F), PartPose.offset(5F, -9F, 0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(36, 12).addBox(-1.5F, -1F, -1.5F, 3F, 12F, 3F), PartPose.offset(-5F, -9F, 0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 28).addBox(-1.5F, 0F, -1.5F, 3F, 11F, 3F), PartPose.offset(2F, 7F, 0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(12, 28).addBox(-1.5F, 0F, -1.5F, 3F, 11F, 3F), PartPose.offset(-2F, 7F, 0F));

        root.addOrReplaceChild("shadow_trail", CubeListBuilder.create().texOffs(24, 24).addBox(-3F, -4F, -3F, 6F, 4F, 6F), PartPose.offset(0F, -2F, 0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(EchoShadeRenderState state) {
        super.setupAnim(state);
        float walkPos = state.walkAnimationPos;
        float walkSpeed = state.walkAnimationSpeed;
        float age = state.ageInTicks;
        float attack = state.attack;
        boolean teleporting = state.teleporting;

        this.head.xRot = state.xRot * Mth.DEG_TO_RAD;
        this.head.yRot = state.yRot * Mth.DEG_TO_RAD;

        this.leftLeg.xRot = Mth.cos(walkPos * 0.66F) * 1.0F * walkSpeed;
        this.rightLeg.xRot = Mth.cos(walkPos * 0.66F + Mth.PI) * 1.0F * walkSpeed;

        float breathe = Mth.sin(age * 0.08F);
        this.body.xRot = 0.02F * breathe + (teleporting ? 0.3F : 0.0F);

        float armSwing = Mth.cos(walkPos * 0.66F) * 0.5F * walkSpeed;
        this.leftArm.xRot = armSwing - attack * 1.3F;
        this.rightArm.xRot = -armSwing - attack * 1.3F;

        this.shadowTrail.xRot = Mth.sin(age * 0.1F) * 0.1F;
        this.shadowTrail.yRot = age * 0.02F;
        this.shadowTrail.zRot = Mth.cos(age * 0.07F) * 0.05F;
    }
}