package dev.echoabyss;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class EchoScreamerRenderer extends MobRenderer<EchoScreamer, EchoScreamerRenderState, EchoScreamerModel> {
    private final Identifier texture = EchoAbyss.id("textures/entity/echo_screamer.png");

    public EchoScreamerRenderer(EntityRendererProvider.Context context, ModelLayerLocation layer) {
        super(context, new EchoScreamerModel(context.bakeLayer(layer)), 0.35F);
    }

    @Override
    public EchoScreamerRenderState createRenderState() {
        return new EchoScreamerRenderState();
    }

    @Override
    public void extractRenderState(EchoScreamer entity, EchoScreamerRenderState state, float tickProgress) {
        super.extractRenderState(entity, state, tickProgress);
        state.attack = entity.getAttackAnim(tickProgress);
        state.charging = entity.isCharging;
    }

    @Override
    public Identifier getTextureLocation(EchoScreamerRenderState state) {
        return this.texture;
    }
}