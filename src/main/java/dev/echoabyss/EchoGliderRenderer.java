package dev.echoabyss;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class EchoGliderRenderer extends MobRenderer<EchoGlider, EchoGliderRenderState, EchoGliderModel> {
    private final Identifier texture = EchoAbyss.id("textures/entity/echo_glider.png");

    public EchoGliderRenderer(EntityRendererProvider.Context context, ModelLayerLocation layer) {
        super(context, new EchoGliderModel(context.bakeLayer(layer)), 0.4F);
    }

    @Override
    public EchoGliderRenderState createRenderState() {
        return new EchoGliderRenderState();
    }

    @Override
    public void extractRenderState(EchoGlider entity, EchoGliderRenderState state, float tickProgress) {
        super.extractRenderState(entity, state, tickProgress);
        state.flapProgress = entity.getFlapProgress(tickProgress);
    }

    @Override
    public Identifier getTextureLocation(EchoGliderRenderState state) {
        return this.texture;
    }
}