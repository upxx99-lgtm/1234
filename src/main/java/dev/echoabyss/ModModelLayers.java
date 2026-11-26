package dev.echoabyss;

import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;

public final class ModModelLayers {
    public static final ModelLayerLocation ECHO_WARDEN = new ModelLayerLocation(EchoAbyss.id("echo_warden"), "main");
    public static final ModelLayerLocation BELL_WARDEN = new ModelLayerLocation(EchoAbyss.id("bell_warden"), "main");

    // New mobs (original 7)
    public static final ModelLayerLocation ECHO_FIREFLY = new ModelLayerLocation(EchoAbyss.id("echo_firefly"), "main");
    public static final ModelLayerLocation ECHO_GLIDER = new ModelLayerLocation(EchoAbyss.id("echo_glider"), "main");
    public static final ModelLayerLocation ECHO_GUARDIAN = new ModelLayerLocation(EchoAbyss.id("echo_guardian"), "main");
    public static final ModelLayerLocation ECHO_WATCHER = new ModelLayerLocation(EchoAbyss.id("echo_watcher"), "main");
    public static final ModelLayerLocation ECHO_STALKER = new ModelLayerLocation(EchoAbyss.id("echo_stalker"), "main");
    public static final ModelLayerLocation ECHO_SHADE = new ModelLayerLocation(EchoAbyss.id("echo_shade"), "main");
    public static final ModelLayerLocation ECHO_SCREAMER = new ModelLayerLocation(EchoAbyss.id("echo_screamer"), "main");

    // New neutral mobs
    public static final ModelLayerLocation ECHO_DRIFTER = new ModelLayerLocation(EchoAbyss.id("echo_drifter"), "main");
    public static final ModelLayerLocation ECHO_PHASEWALKER = new ModelLayerLocation(EchoAbyss.id("echo_phasewalker"), "main");

    // New hostile mob
    public static final ModelLayerLocation ECHO_BLAZEFLY = new ModelLayerLocation(EchoAbyss.id("echo_blazefly"), "main");

    private ModModelLayers() {
    }

    public static void register() {
        ModelLayerRegistry.registerModelLayer(ECHO_WARDEN, MiniWardenModel::createEchoLayer);
        ModelLayerRegistry.registerModelLayer(BELL_WARDEN, MiniWardenModel::createBellLayer);
        ModelLayerRegistry.registerModelLayer(ECHO_FIREFLY, EchoFireflyModel::createLayer);
        ModelLayerRegistry.registerModelLayer(ECHO_GLIDER, EchoGliderModel::createLayer);
        ModelLayerRegistry.registerModelLayer(ECHO_GUARDIAN, EchoGuardianModel::createLayer);
        ModelLayerRegistry.registerModelLayer(ECHO_WATCHER, EchoWatcherModel::createLayer);
        ModelLayerRegistry.registerModelLayer(ECHO_STALKER, EchoStalkerModel::createLayer);
        ModelLayerRegistry.registerModelLayer(ECHO_SHADE, EchoShadeModel::createLayer);
        ModelLayerRegistry.registerModelLayer(ECHO_SCREAMER, EchoScreamerModel::createLayer);
        ModelLayerRegistry.registerModelLayer(ECHO_DRIFTER, EchoDrifterModel::createLayer);
        ModelLayerRegistry.registerModelLayer(ECHO_PHASEWALKER, EchoPhasewalkerModel::createLayer);
        ModelLayerRegistry.registerModelLayer(ECHO_BLAZEFLY, EchoBlazeflyModel::createLayer);
    }
}