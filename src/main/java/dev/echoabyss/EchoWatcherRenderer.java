package dev.echoabyss;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class EchoWatcherRenderer extends MobRenderer<EchoWatcher, EchoWatcherRenderState, EchoWatcherModel> {
    private final Identifier texture = EchoAbyss.id("textures/entity/echo_watcher.png");

    public EchoWatcherRenderer(EntityRendererProvider.Context context, ModelLayerLocation layer) {
        super(context, new EchoWatcherModel(context.bakeLayer(layer)), 0.35F);
    }

    @Override
    public EchoWatcherRenderState createRenderState() {
        return new EchoWatcherRenderState();
    }

    @Override
    public void extractRenderState(EchoWatcher entity, EchoWatcherRenderState state, float tickProgress) {
        super.extractRenderState(entity, state, tickProgress);
        state.staring = entity.stareTimer > 0;
    }

    @Override
    public Identifier getTextureLocation(EchoWatcherRenderState state) {
        return this.texture;
    }
}