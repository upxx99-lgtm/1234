package dev.echoabyss;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class EchoFireflyRenderer extends MobRenderer<EchoFirefly, EchoFireflyRenderState, EchoFireflyModel> {
    private final Identifier texture = EchoAbyss.id("textures/entity/echo_firefly.png");

    public EchoFireflyRenderer(EntityRendererProvider.Context context, ModelLayerLocation layer) {
        super(context, new EchoFireflyModel(context.bakeLayer(layer)), 0.15F);
    }

    @Override
    public EchoFireflyRenderState createRenderState() {
        return new EchoFireflyRenderState();
    }

    @Override
    public void extractRenderState(EchoFirefly entity, EchoFireflyRenderState state, float tickProgress) {
        super.extractRenderState(entity, state, tickProgress);
        state.flapProgress = entity.getFlapProgress(tickProgress);
    }

    @Override
    public Identifier getTextureLocation(EchoFireflyRenderState state) {
        return this.texture;
    }
}