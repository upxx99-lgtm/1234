package dev.echoabyss;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class EchoWatcherModel extends EntityModel<EchoWatcherRenderState> {
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart leftArm;
    private final ModelPart rightArm;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;
    private final ModelPart eye;

    public EchoWatcherModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.leftArm = root.getChild("left_arm");
        this.rightArm = root.getChild("right_arm");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
        this.eye = root.getChild("eye");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -7F, -3.5F, 7F, 7F, 7F), PartPose.offset(0F, -11F, 0F));
        PartDefinition eye = root.addOrReplaceChild("eye", CubeListBuilder.create().texOffs(20, 0).addBox(-1.5F, -2F, -4.1F, 3F, 2F, 1F), PartPose.offset(0F, -11F, 0F));
        head.addOrReplaceChild("antenna_left", CubeListBuilder.create().texOffs(28, 0).addBox(-0.5F, -8F, -0.5F, 1F, 8F, 1F), PartPose.offsetAndRotation(2.5F, -7F, 0F, 0F, 0F, -0.3F));
        head.addOrReplaceChild("antenna_right", CubeListBuilder.create().texOffs(28, 0).addBox(-0.5F, -8F, -0.5F, 1F, 8F, 1F), PartPose.offsetAndRotation(-2.5F, -7F, 0F, 0F, 0F, 0.3F));

        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 14).addBox(-5F, 0F, -2.5F, 10F, 10F, 5F), PartPose.offset(0F, -4F, 0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(30, 0).addBox(-1.5F, -1F, -1.5F, 3F, 10F, 3F), PartPose.offset(5.5F, -9F, 0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(42, 0).addBox(-1.5F, -1F, -1.5F, 3F, 10F, 3F), PartPose.offset(-5.5F, -9F, 0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 29).addBox(-1.5F, 0F, -1.5F, 3F, 9F, 3F), PartPose.offset(2.5F, 6F, 0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(12, 29).addBox(-1.5F, 0F, -1.5F, 3F, 9F, 3F), PartPose.offset(-2.5F, 6F, 0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(EchoWatcherRenderState state) {
        super.setupAnim(state);
        float walkPos = state.walkAnimationPos;
        float walkSpeed = state.walkAnimationSpeed;
        float age = state.ageInTicks;
        boolean staring = state.staring;

        if (staring) {
            this.head.xRot = state.xRot * Mth.DEG_TO_RAD;
            this.head.yRot = state.yRot * Mth.DEG_TO_RAD;
            this.eye.xRot = this.head.xRot;
            this.eye.yRot = this.head.yRot;
        } else {
            this.head.xRot = state.xRot * Mth.DEG_TO_RAD * 0.5F;
            this.head.yRot = state.yRot * Mth.DEG_TO_RAD * 0.5F;
            this.eye.xRot = this.head.xRot;
            this.eye.yRot = this.head.yRot;
        }

        this.leftLeg.xRot = Mth.cos(walkPos * 0.66F) * 0.8F * walkSpeed;
        this.rightLeg.xRot = Mth.cos(walkPos * 0.66F + Mth.PI) * 0.8F * walkSpeed;

        this.body.xRot = Mth.sin(age * 0.04F) * 0.05F;

        float armSwing = Mth.cos(walkPos * 0.66F) * 0.4F * walkSpeed;
        this.leftArm.xRot = armSwing;
        this.rightArm.xRot = -armSwing;
        this.leftArm.zRot = Mth.sin(age * 0.03F) * 0.05F;
        this.rightArm.zRot = -Mth.sin(age * 0.03F) * 0.05F;
    }
}