package dev.echoabyss;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.warden.Warden;

public final class ModEntities {
    public static final ResourceKey<EntityType<?>> ECHO_WARDEN_KEY = ResourceKey.create(Registries.ENTITY_TYPE, EchoAbyss.id("echo_warden"));
    public static final ResourceKey<EntityType<?>> BELL_WARDEN_KEY = ResourceKey.create(Registries.ENTITY_TYPE, EchoAbyss.id("bell_warden"));

    // New mobs (original 7)
    public static final ResourceKey<EntityType<?>> ECHO_FIREFLY_KEY = ResourceKey.create(Registries.ENTITY_TYPE, EchoAbyss.id("echo_firefly"));
    public static final ResourceKey<EntityType<?>> ECHO_GLIDER_KEY = ResourceKey.create(Registries.ENTITY_TYPE, EchoAbyss.id("echo_glider"));
    public static final ResourceKey<EntityType<?>> ECHO_GUARDIAN_KEY = ResourceKey.create(Registries.ENTITY_TYPE, EchoAbyss.id("echo_guardian"));
    public static final ResourceKey<EntityType<?>> ECHO_WATCHER_KEY = ResourceKey.create(Registries.ENTITY_TYPE, EchoAbyss.id("echo_watcher"));
    public static final ResourceKey<EntityType<?>> ECHO_STALKER_KEY = ResourceKey.create(Registries.ENTITY_TYPE, EchoAbyss.id("echo_stalker"));
    public static final ResourceKey<EntityType<?>> ECHO_SHADE_KEY = ResourceKey.create(Registries.ENTITY_TYPE, EchoAbyss.id("echo_shade"));
    public static final ResourceKey<EntityType<?>> ECHO_SCREAMER_KEY = ResourceKey.create(Registries.ENTITY_TYPE, EchoAbyss.id("echo_screamer"));

    // New neutral mobs
    public static final ResourceKey<EntityType<?>> ECHO_DRIFTER_KEY = ResourceKey.create(Registries.ENTITY_TYPE, EchoAbyss.id("echo_drifter"));
    public static final ResourceKey<EntityType<?>> ECHO_PHASEWALKER_KEY = ResourceKey.create(Registries.ENTITY_TYPE, EchoAbyss.id("echo_phasewalker"));

    // New hostile mob (blaze-like)
    public static final ResourceKey<EntityType<?>> ECHO_BLAZEFLY_KEY = ResourceKey.create(Registries.ENTITY_TYPE, EchoAbyss.id("echo_blazefly"));
    public static final ResourceKey<EntityType<?>> ECHO_FIREBALL_KEY = ResourceKey.create(Registries.ENTITY_TYPE, EchoAbyss.id("echo_fireball"));

    // Warden has 500 health and 30 damage. These are weaker, but still bosses.
    public static final EntityType<EchoWarden> ECHO_WARDEN = EntityType.Builder.of(EchoWarden::new, MobCategory.MONSTER)
        .sized(0.9F, 2.9F)
        .clientTrackingRange(16)
        .build(ECHO_WARDEN_KEY);

    public static final EntityType<BellWarden> BELL_WARDEN = EntityType.Builder.of(BellWarden::new, MobCategory.MONSTER)
        .sized(0.9F, 2.9F)
        .clientTrackingRange(16)
        .build(BELL_WARDEN_KEY);

    // Passive mobs
    public static final EntityType<EchoFirefly> ECHO_FIREFLY = EntityType.Builder.of(EchoFirefly::new, MobCategory.AMBIENT)
        .sized(0.3F, 0.3F)
        .clientTrackingRange(8)
        .build(ECHO_FIREFLY_KEY);

    public static final EntityType<EchoGlider> ECHO_GLIDER = EntityType.Builder.of(EchoGlider::new, MobCategory.AMBIENT)
        .sized(0.8F, 0.5F)
        .clientTrackingRange(10)
        .build(ECHO_GLIDER_KEY);

    // Neutral mobs
    public static final EntityType<EchoGuardian> ECHO_GUARDIAN = EntityType.Builder.of(EchoGuardian::new, MobCategory.CREATURE)
        .sized(1.0F, 2.0F)
        .clientTrackingRange(12)
        .build(ECHO_GUARDIAN_KEY);

    public static final EntityType<EchoWatcher> ECHO_WATCHER = EntityType.Builder.of(EchoWatcher::new, MobCategory.CREATURE)
        .sized(0.7F, 1.8F)
        .clientTrackingRange(12)
        .build(ECHO_WATCHER_KEY);

    public static final EntityType<EchoDrifter> ECHO_DRIFTER = EntityType.Builder.of(EchoDrifter::new, MobCategory.CREATURE)
        .sized(0.6F, 0.6F)
        .clientTrackingRange(10)
        .build(ECHO_DRIFTER_KEY);

    public static final EntityType<EchoPhasewalker> ECHO_PHASEWALKER = EntityType.Builder.of(EchoPhasewalker::new, MobCategory.CREATURE)
        .sized(0.7F, 2.0F)
        .clientTrackingRange(12)
        .build(ECHO_PHASEWALKER_KEY);

    // Hostile mobs
    public static final EntityType<EchoStalker> ECHO_STALKER = EntityType.Builder.of(EchoStalker::new, MobCategory.MONSTER)
        .sized(0.8F, 2.0F)
        .clientTrackingRange(16)
        .build(ECHO_STALKER_KEY);

    public static final EntityType<EchoShade> ECHO_SHADE = EntityType.Builder.of(EchoShade::new, MobCategory.MONSTER)
        .sized(0.6F, 1.9F)
        .clientTrackingRange(16)
        .build(ECHO_SHADE_KEY);

    public static final EntityType<EchoScreamer> ECHO_SCREAMER = EntityType.Builder.of(EchoScreamer::new, MobCategory.MONSTER)
        .sized(0.7F, 1.8F)
        .clientTrackingRange(16)
        .build(ECHO_SCREAMER_KEY);

    public static final EntityType<EchoBlazefly> ECHO_BLAZEFLY = EntityType.Builder.of(EchoBlazefly::new, MobCategory.MONSTER)
        .sized(0.8F, 1.0F)
        .clientTrackingRange(16)
        .build(ECHO_BLAZEFLY_KEY);

    public static final EntityType<EchoFireball> ECHO_FIREBALL = EntityType.Builder.<EchoFireball>of(EchoFireball::new, MobCategory.MISC)
        .sized(0.25F, 0.25F)
        .clientTrackingRange(4)
        .updateInterval(10)
        .build(ECHO_FIREBALL_KEY);

    static {
        Registry.register(BuiltInRegistries.ENTITY_TYPE, ECHO_WARDEN_KEY, ECHO_WARDEN);
        Registry.register(BuiltInRegistries.ENTITY_TYPE, BELL_WARDEN_KEY, BELL_WARDEN);
        Registry.register(BuiltInRegistries.ENTITY_TYPE, ECHO_FIREFLY_KEY, ECHO_FIREFLY);
        Registry.register(BuiltInRegistries.ENTITY_TYPE, ECHO_GLIDER_KEY, ECHO_GLIDER);
        Registry.register(BuiltInRegistries.ENTITY_TYPE, ECHO_GUARDIAN_KEY, ECHO_GUARDIAN);
        Registry.register(BuiltInRegistries.ENTITY_TYPE, ECHO_WATCHER_KEY, ECHO_WATCHER);
        Registry.register(BuiltInRegistries.ENTITY_TYPE, ECHO_STALKER_KEY, ECHO_STALKER);
        Registry.register(BuiltInRegistries.ENTITY_TYPE, ECHO_SHADE_KEY, ECHO_SHADE);
        Registry.register(BuiltInRegistries.ENTITY_TYPE, ECHO_SCREAMER_KEY, ECHO_SCREAMER);
        Registry.register(BuiltInRegistries.ENTITY_TYPE, ECHO_DRIFTER_KEY, ECHO_DRIFTER);
        Registry.register(BuiltInRegistries.ENTITY_TYPE, ECHO_PHASEWALKER_KEY, ECHO_PHASEWALKER);
        Registry.register(BuiltInRegistries.ENTITY_TYPE, ECHO_BLAZEFLY_KEY, ECHO_BLAZEFLY);
        Registry.register(BuiltInRegistries.ENTITY_TYPE, ECHO_FIREBALL_KEY, ECHO_FIREBALL);

        FabricDefaultAttributeRegistry.register(ECHO_WARDEN, Warden.createAttributes()
            .add(Attributes.MAX_HEALTH, 150.0)
            .add(Attributes.ATTACK_DAMAGE, 18.0));
        FabricDefaultAttributeRegistry.register(BELL_WARDEN, Warden.createAttributes()
            .add(Attributes.MAX_HEALTH, 100.0)
            .add(Attributes.ATTACK_DAMAGE, 14.0));

        // New mob attributes
        FabricDefaultAttributeRegistry.register(ECHO_FIREFLY, EchoFirefly.createAttributes());
        FabricDefaultAttributeRegistry.register(ECHO_GLIDER, EchoGlider.createAttributes());
        FabricDefaultAttributeRegistry.register(ECHO_GUARDIAN, EchoGuardian.createAttributes());
        FabricDefaultAttributeRegistry.register(ECHO_WATCHER, EchoWatcher.createAttributes());
        FabricDefaultAttributeRegistry.register(ECHO_STALKER, EchoStalker.createAttributes());
        FabricDefaultAttributeRegistry.register(ECHO_SHADE, EchoShade.createAttributes());
        FabricDefaultAttributeRegistry.register(ECHO_SCREAMER, EchoScreamer.createAttributes());
        FabricDefaultAttributeRegistry.register(ECHO_DRIFTER, EchoDrifter.createAttributes());
        FabricDefaultAttributeRegistry.register(ECHO_PHASEWALKER, EchoPhasewalker.createAttributes());
        FabricDefaultAttributeRegistry.register(ECHO_BLAZEFLY, EchoBlazefly.createAttributes());
    }

    private ModEntities() {
    }

    /** Calling this loads the class, and the static block above registers everything. */
    public static void initialize() {
    }
}