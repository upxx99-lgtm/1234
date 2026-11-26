package dev.echoabyss;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class EchoShadeRenderer extends MobRenderer<EchoShade, EchoShadeRenderState, EchoShadeModel> {
    private final Identifier texture = EchoAbyss.id("textures/entity/echo_shade.png");

    public EchoShadeRenderer(EntityRendererProvider.Context context, ModelLayerLocation layer) {
        super(context, new EchoShadeModel(context.bakeLayer(layer)), 0.3F);
    }

    @Override
    public EchoShadeRenderState createRenderState() {
        return new EchoShadeRenderState();
    }

    @Override
    public void extractRenderState(EchoShade entity, EchoShadeRenderState state, float tickProgress) {
        super.extractRenderState(entity, state, tickProgress);
        state.attack = entity.getAttackAnim(tickProgress);
        state.teleporting = entity.teleportCooldown < 20 && entity.teleportCooldown > 0;
    }

    @Override
    public Identifier getTextureLocation(EchoShadeRenderState state) {
        return this.texture;
    }
}