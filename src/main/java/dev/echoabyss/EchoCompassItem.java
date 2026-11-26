package dev.echoabyss;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CompassItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class EchoCompassItem extends CompassItem {
    private static final ResourceKey<Level> ABYSS_DIM = ResourceKey.create(Registries.DIMENSION, EchoAbyss.id("echo_abyss"));

    public EchoCompassItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }

    // In 1.20.2, CompassItem doesn't have getCompassTarget to override.
    // We override the method that determines the compass target position.
    public Vec3 getCompassTarget(ItemStack stack, Level level, Player player) {
        if (level instanceof ServerLevel serverLevel && level.dimension() == ABYSS_DIM) {
            // Find nearest dungeon structure
            var structureRegistry = serverLevel.registryAccess().lookupOrThrow(Registries.STRUCTURE);
            ResourceKey<net.minecraft.world.level.levelgen.structure.Structure> dungeonKey = ResourceKey.create(Registries.STRUCTURE, EchoAbyss.id("echo_dungeon"));
            var holder = structureRegistry.get(dungeonKey);
            if (holder.isPresent()) {
                var holderSet = net.minecraft.core.HolderSet.direct(holder.get());
                var structure = serverLevel.getChunkSource().getGenerator()
                    .findNearestMapStructure(serverLevel, holderSet, player.blockPosition(), 5000, false);

                if (structure != null) {
                    return Vec3.atCenterOf(structure.getFirst());
                }
            }
        }
        // Fallback to world spawn (0,0,0) - Level.getSpawnPos() not available in 1.20.2 mappings
        return Vec3.ZERO;
    }
}