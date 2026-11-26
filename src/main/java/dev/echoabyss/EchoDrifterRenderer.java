package dev.echoabyss;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class EchoDrifterRenderer extends MobRenderer<EchoDrifter, EchoDrifterRenderState, EchoDrifterModel> {
    private final Identifier texture = EchoAbyss.id("textures/entity/echo_drifter.png");

    public EchoDrifterRenderer(EntityRendererProvider.Context context, ModelLayerLocation layer) {
        super(context, new EchoDrifterModel(context.bakeLayer(layer)), 0.3F);
    }

    @Override
    public EchoDrifterRenderState createRenderState() {
        return new EchoDrifterRenderState();
    }

    @Override
    public void extractRenderState(EchoDrifter entity, EchoDrifterRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.flapProgress = entity.getFlapProgress(partialTick);
    }

    @Override
    public Identifier getTextureLocation(EchoDrifterRenderState state) {
        return texture;
    }
}