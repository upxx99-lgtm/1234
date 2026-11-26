package dev.echoabyss;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class EchoStalkerRenderer extends MobRenderer<EchoStalker, EchoStalkerRenderState, EchoStalkerModel> {
    private final Identifier texture = EchoAbyss.id("textures/entity/echo_stalker.png");

    public EchoStalkerRenderer(EntityRendererProvider.Context context, ModelLayerLocation layer) {
        super(context, new EchoStalkerModel(context.bakeLayer(layer)), 0.4F);
    }

    @Override
    public EchoStalkerRenderState createRenderState() {
        return new EchoStalkerRenderState();
    }

    @Override
    public void extractRenderState(EchoStalker entity, EchoStalkerRenderState state, float tickProgress) {
        super.extractRenderState(entity, state, tickProgress);
        state.attack = entity.getAttackAnim(tickProgress);
        state.stalking = entity.stalkTarget != null;
    }

    @Override
    public Identifier getTextureLocation(EchoStalkerRenderState state) {
        return this.texture;
    }
}