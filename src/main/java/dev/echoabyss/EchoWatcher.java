package dev.echoabyss;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class EchoWatcher extends Monster {
    int stareTimer = 0;
    private Player staredPlayer = null;

    public EchoWatcher(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, 20.0)
            .add(Attributes.MOVEMENT_SPEED, 0.2F)
            .add(Attributes.ATTACK_DAMAGE, 4.0)
            .add(Attributes.FOLLOW_RANGE, 32.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new WatcherStareGoal());
        this.goalSelector.addGoal(2, new RandomStrollGoal(this, 0.6));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 16.0F));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.stareTimer > 0) {
            this.stareTimer--;
            if (this.staredPlayer != null && this.staredPlayer.isAlive()) {
                Vec3 lookVec = this.staredPlayer.position().subtract(this.position()).normalize();
                this.setYRot((float) (Mth.atan2(lookVec.z, lookVec.x) * Mth.RAD_TO_DEG - 90.0));
                this.setXRot((float) (Mth.atan2(lookVec.y, Math.sqrt(lookVec.x * lookVec.x + lookVec.z * lookVec.z)) * Mth.RAD_TO_DEG));

                if (!this.level().isClientSide() && this.tickCount % 10 == 0) {
                    this.level().addParticle(ParticleTypes.SONIC_BOOM, this.getX(), this.getY() + 1.2, this.getZ(), 0, 0, 0);
                }
            }
        }

        if (!this.level().isClientSide() && this.tickCount % 60 == 0) {
            this.level().addParticle(ParticleTypes.END_ROD, this.getX(), this.getY() + 1.0, this.getZ(), 0, 0.1, 0);
        }
    }

    protected SoundEvent getAmbientSound() {
        return ModSounds.ECHO_WATCHER_AMBIENT;
    }

    protected SoundEvent getHurtSound(DamageSource source) {
        this.stareTimer = 0;
        this.staredPlayer = null;
        return ModSounds.ECHO_WATCHER_HURT;
    }

    protected SoundEvent getDeathSound() {
        return ModSounds.ECHO_WATCHER_DEATH;
    }

    class WatcherStareGoal extends Goal {
        public WatcherStareGoal() {
            this.setFlags(EnumSet.of(Goal.Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            if (EchoWatcher.this.getTarget() instanceof Player player) {
                EchoWatcher.this.staredPlayer = player;
                EchoWatcher.this.stareTimer = 100 + EchoWatcher.this.random.nextInt(100);
                EchoWatcher.this.playSound(ModSounds.ECHO_WATCHER_STARE, 0.8F, 1.2F);
                return true;
            }
            return false;
        }

        @Override
        public boolean canContinueToUse() {
            return EchoWatcher.this.stareTimer > 0 && EchoWatcher.this.staredPlayer != null && EchoWatcher.this.staredPlayer.isAlive();
        }

        @Override
        public void stop() {
            EchoWatcher.this.stareTimer = 0;
            EchoWatcher.this.staredPlayer = null;
        }
    }
}