package dev.echoabyss;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

/** Own sounds. The files are in assets/echo_abyss/sounds and are listed in sounds.json. */
public final class ModSounds {
    public static final SoundEvent ECHO_FORK = register("echo_fork");
    public static final SoundEvent ECHO_BELL = register("echo_bell");
    public static final SoundEvent ECHO_WAVE = register("echo_wave");
    public static final SoundEvent ECHO_PORTAL = register("echo_portal");
    public static final SoundEvent ECHO_WARDEN_AMBIENT = register("echo_warden_ambient");
    public static final SoundEvent ECHO_WARDEN_HURT = register("echo_warden_hurt");
    public static final SoundEvent ECHO_WARDEN_ROAR = register("echo_warden_roar");
    public static final SoundEvent ECHO_WARDEN_DEATH = register("echo_warden_death");
    public static final SoundEvent BELL_WARDEN_AMBIENT = register("bell_warden_ambient");
    public static final SoundEvent BELL_WARDEN_HURT = register("bell_warden_hurt");
    public static final SoundEvent BELL_WARDEN_ROAR = register("bell_warden_roar");
    public static final SoundEvent BELL_WARDEN_DEATH = register("bell_warden_death");

    // Echo Ore sounds
    public static final SoundEvent ECHO_ORE_BREAK = register("echo_ore_break");
    public static final SoundEvent ECHO_ORE_STEP = register("echo_ore_step");
    public static final SoundEvent ECHO_ORE_PLACE = register("echo_ore_place");
    public static final SoundEvent ECHO_ORE_HIT = register("echo_ore_hit");
    public static final SoundEvent ECHO_ORE_FALL = register("echo_ore_fall");

    // Echo Block sounds
    public static final SoundEvent ECHO_BLOCK_BREAK = register("echo_block_break");
    public static final SoundEvent ECHO_BLOCK_STEP = register("echo_block_step");
    public static final SoundEvent ECHO_BLOCK_PLACE = register("echo_block_place");
    public static final SoundEvent ECHO_BLOCK_HIT = register("echo_block_hit");
    public static final SoundEvent ECHO_BLOCK_FALL = register("echo_block_fall");

    // Echo Firefly sounds
    public static final SoundEvent ECHO_FIREFLY_AMBIENT = register("echo_firefly_ambient");
    public static final SoundEvent ECHO_FIREFLY_DEATH = register("echo_firefly_death");

    // Echo Glider sounds
    public static final SoundEvent ECHO_GLIDER_AMBIENT = register("echo_glider_ambient");
    public static final SoundEvent ECHO_GLIDER_HURT = register("echo_glider_hurt");
    public static final SoundEvent ECHO_GLIDER_DEATH = register("echo_glider_death");
    public static final SoundEvent ECHO_GLIDER_FLAP = register("echo_glider_flap");

    // Echo Guardian sounds
    public static final SoundEvent ECHO_GUARDIAN_AMBIENT = register("echo_guardian_ambient");
    public static final SoundEvent ECHO_GUARDIAN_HURT = register("echo_guardian_hurt");
    public static final SoundEvent ECHO_GUARDIAN_DEATH = register("echo_guardian_death");
    public static final SoundEvent ECHO_GUARDIAN_ANGRY = register("echo_guardian_angry");

    // Echo Watcher sounds
    public static final SoundEvent ECHO_WATCHER_AMBIENT = register("echo_watcher_ambient");
    public static final SoundEvent ECHO_WATCHER_HURT = register("echo_watcher_hurt");
    public static final SoundEvent ECHO_WATCHER_DEATH = register("echo_watcher_death");
    public static final SoundEvent ECHO_WATCHER_STARE = register("echo_watcher_stare");

    // Echo Stalker sounds
    public static final SoundEvent ECHO_STALKER_AMBIENT = register("echo_stalker_ambient");
    public static final SoundEvent ECHO_STALKER_HURT = register("echo_stalker_hurt");
    public static final SoundEvent ECHO_STALKER_DEATH = register("echo_stalker_death");
    public static final SoundEvent ECHO_STALKER_ATTACK = register("echo_stalker_attack");

    // Echo Shade sounds
    public static final SoundEvent ECHO_SHADE_AMBIENT = register("echo_shade_ambient");
    public static final SoundEvent ECHO_SHADE_HURT = register("echo_shade_hurt");
    public static final SoundEvent ECHO_SHADE_DEATH = register("echo_shade_death");
    public static final SoundEvent ECHO_SHADE_TELEPORT = register("echo_shade_teleport");

    // Echo Screamer sounds
    public static final SoundEvent ECHO_SCREAMER_AMBIENT = register("echo_screamer_ambient");
    public static final SoundEvent ECHO_SCREAMER_HURT = register("echo_screamer_hurt");
    public static final SoundEvent ECHO_SCREAMER_DEATH = register("echo_screamer_death");
    public static final SoundEvent ECHO_SCREAMER_SCREAM = register("echo_screamer_scream");

    // Echo Drifter sounds
    public static final SoundEvent ECHO_DRIFTER_AMBIENT = register("echo_drifter_ambient");
    public static final SoundEvent ECHO_DRIFTER_HURT = register("echo_drifter_hurt");
    public static final SoundEvent ECHO_DRIFTER_DEATH = register("echo_drifter_death");

    // Echo Phasewalker sounds
    public static final SoundEvent ECHO_PHASEWALKER_AMBIENT = register("echo_phasewalker_ambient");
    public static final SoundEvent ECHO_PHASEWALKER_HURT = register("echo_phasewalker_hurt");
    public static final SoundEvent ECHO_PHASEWALKER_DEATH = register("echo_phasewalker_death");
    public static final SoundEvent ECHO_PHASEWALKER_TELEPORT = register("echo_phasewalker_teleport");

    // Echo Blazefly sounds
    public static final SoundEvent ECHO_BLAZEFLY_AMBIENT = register("echo_blazefly_ambient");
    public static final SoundEvent ECHO_BLAZEFLY_HURT = register("echo_blazefly_hurt");
    public static final SoundEvent ECHO_BLAZEFLY_DEATH = register("echo_blazefly_death");
    public static final SoundEvent ECHO_BLAZEFLY_SHOOT = register("echo_blazefly_shoot");

    private ModSounds() {
    }

    private static SoundEvent register(String name) {
        Identifier id = EchoAbyss.id(name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    /** Calling this loads the class, which registers every sound. */
    public static void initialize() {
    }
}