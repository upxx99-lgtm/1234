package dev.echoabyss;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class EchoGuardianRenderer extends MobRenderer<EchoGuardian, EchoGuardianRenderState, EchoGuardianModel> {
    private final Identifier calm = EchoAbyss.id("textures/entity/echo_guardian_calm.png");
    private final Identifier angry = EchoAbyss.id("textures/entity/echo_guardian_angry.png");
    private final Identifier hurt = EchoAbyss.id("textures/entity/echo_guardian_hurt.png");

    public EchoGuardianRenderer(EntityRendererProvider.Context context, ModelLayerLocation layer) {
        super(context, new EchoGuardianModel(context.bakeLayer(layer)), 0.5F);
    }

    @Override
    public EchoGuardianRenderState createRenderState() {
        return new EchoGuardianRenderState();
    }

    @Override
    public void extractRenderState(EchoGuardian entity, EchoGuardianRenderState state, float tickProgress) {
        super.extractRenderState(entity, state, tickProgress);
        state.attack = entity.getAttackAnim(tickProgress);
        if (entity.isAggressive()) {
            state.mood = 1;
        } else if (entity.getHealth() < entity.getMaxHealth() * 0.4F) {
            state.mood = 2;
        } else {
            state.mood = 0;
        }
    }

    @Override
    public Identifier getTextureLocation(EchoGuardianRenderState state) {
        return state.mood == 1 ? this.angry : (state.mood == 2 ? this.hurt : this.calm);
    }
}