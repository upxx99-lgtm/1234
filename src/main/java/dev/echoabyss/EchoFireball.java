package dev.echoabyss;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class EchoFireball extends Projectile {
    private int life = 0;

    public EchoFireball(EntityType<? extends EchoFireball> type, Level level) {
        super(type, level);
    }

    public EchoFireball(Level level, LivingEntity shooter, Vec3 direction) {
        super(ModEntities.ECHO_FIREBALL, level);
        this.setOwner(shooter);
        this.setDeltaMovement(direction.scale(1.5));
        this.setPos(shooter.getX(), shooter.getEyeY() - 0.1, shooter.getZ());
    }

    @Override
    protected void defineSynchedData(net.minecraft.network.syncher.SynchedEntityData.Builder builder) {
    }

    @Override
    public void tick() {
        super.tick();
        this.life++;
        if (this.life > 1200) {
            this.discard();
        }
        if (this.level().isClientSide()) {
            this.level().addParticle(ParticleTypes.FLAME, this.getX(), this.getY(), this.getZ(), 0, 0, 0);
        }
    }

    @Override
    protected void onHit(HitResult hitResult) {
        super.onHit(hitResult);
        if (!this.level().isClientSide()) {
            if (hitResult.getType() == HitResult.Type.BLOCK) {
                this.level().setBlockAndUpdate(BlockPos.containing(hitResult.getLocation()), net.minecraft.world.level.block.Blocks.FIRE.defaultBlockState());
            }
            this.discard();
        }
    }

    @Override
    protected boolean canHitEntity(net.minecraft.world.entity.Entity entity) {
        return super.canHitEntity(entity) && !entity.noPhysics;
    }
}