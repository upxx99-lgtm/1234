package dev.echoabyss;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class EchoPhasewalkerRenderer extends MobRenderer<EchoPhasewalker, EchoPhasewalkerRenderState, EchoPhasewalkerModel> {
    private final Identifier textureCalm = EchoAbyss.id("textures/entity/echo_phasewalker_calm.png");
    private final Identifier textureAngry = EchoAbyss.id("textures/entity/echo_phasewalker_angry.png");
    private final Identifier textureHurt = EchoAbyss.id("textures/entity/echo_phasewalker_hurt.png");

    public EchoPhasewalkerRenderer(EntityRendererProvider.Context context, ModelLayerLocation layer) {
        super(context, new EchoPhasewalkerModel(context.bakeLayer(layer)), 0.5F);
    }

    @Override
    public EchoPhasewalkerRenderState createRenderState() {
        return new EchoPhasewalkerRenderState();
    }

    @Override
    public void extractRenderState(EchoPhasewalker entity, EchoPhasewalkerRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.phaseState = entity.phaseState;
        if (entity.hurtTime > 0) {
            state.mood = 2;
        } else if (entity.isAngry()) {
            state.mood = 1;
        } else {
            state.mood = 0;
        }
    }

    @Override
    public Identifier getTextureLocation(EchoPhasewalkerRenderState state) {
        return state.mood == 1 ? this.textureAngry : (state.mood == 2 ? this.textureHurt : this.textureCalm);
    }
}