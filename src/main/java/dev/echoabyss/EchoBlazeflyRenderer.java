package dev.echoabyss;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class EchoBlazeflyRenderer extends MobRenderer<EchoBlazefly, EchoBlazeflyRenderState, EchoBlazeflyModel> {
    private final Identifier texture = EchoAbyss.id("textures/entity/echo_blazefly.png");

    public EchoBlazeflyRenderer(EntityRendererProvider.Context context, ModelLayerLocation layer) {
        super(context, new EchoBlazeflyModel(context.bakeLayer(layer)), 0.5F);
    }

    @Override
    public EchoBlazeflyRenderState createRenderState() {
        return new EchoBlazeflyRenderState();
    }

    @Override
    public void extractRenderState(EchoBlazefly entity, EchoBlazeflyRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.flapProgress = entity.getFlapProgress(partialTick);
    }

    @Override
    public Identifier getTextureLocation(EchoBlazeflyRenderState state) {
        return texture;
    }
}