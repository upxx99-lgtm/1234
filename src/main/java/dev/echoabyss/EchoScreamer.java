package dev.echoabyss;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;
import java.util.List;

public class EchoScreamer extends Monster {
    private int screamCooldown = 0;
    private int screamCharge = 0;
    boolean isCharging = false;

    public EchoScreamer(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, 22.0)
            .add(Attributes.MOVEMENT_SPEED, 0.28F)
            .add(Attributes.ATTACK_DAMAGE, 6.0)
            .add(Attributes.FOLLOW_RANGE, 40.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new ScreamerScreamGoal());
        this.goalSelector.addGoal(2, new ScreamerMeleeAttackGoal());
        this.goalSelector.addGoal(3, new RandomStrollGoal(this, 0.7));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    public void aiStep() {
        super.aiStep();
        if (this.screamCooldown > 0) {
            this.screamCooldown--;
        }

        if (this.isCharging) {
            this.screamCharge++;
            if (!this.level().isClientSide() && this.screamCharge % 5 == 0) {
                this.level().addParticle(ParticleTypes.SONIC_BOOM, this.getX(), this.getY() + 1.2, this.getZ(), 0, 0.2, 0);
            }
            if (this.screamCharge >= 40) {
                this.unleashScream();
            }
        }

        if (!this.level().isClientSide() && this.tickCount % 50 == 0) {
            this.level().addParticle(ParticleTypes.END_ROD, this.getX(), this.getY() + 1.0, this.getZ(), 0, 0.1, 0);
        }
    }

    private void unleashScream() {
        this.isCharging = false;
        this.screamCharge = 0;
        this.screamCooldown = 100 + this.random.nextInt(80);

        if (!this.level().isClientSide()) {
            this.playSound(ModSounds.ECHO_SCREAMER_SCREAM, 2.0F, 0.7F);

            AABB area = this.getBoundingBox().inflate(8.0);
            List<LivingEntity> targets = this.level().getEntitiesOfClass(LivingEntity.class, area, e -> e != this && e.isAlive());
            for (LivingEntity target : targets) {
                double dist = this.distanceTo(target);
                float damage = (float) Mth.clamp(12.0 - dist, 4.0, 12.0);
                target.hurt(this.damageSources().source(DamageTypes.SONIC_BOOM), damage);
                target.invulnerableTime = 0;

                Vec3 knockback = target.position().subtract(this.position()).normalize().scale(0.5);
                target.push(knockback.x, 0.3, knockback.z);
            }

            this.level().addParticle(ParticleTypes.SONIC_BOOM, this.getX(), this.getY() + 1.0, this.getZ(), 0, 0, 0);
        }
    }

    protected SoundEvent getAmbientSound() {
        return ModSounds.ECHO_SCREAMER_AMBIENT;
    }

    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.ECHO_SCREAMER_HURT;
    }

    protected SoundEvent getDeathSound() {
        return ModSounds.ECHO_SCREAMER_DEATH;
    }

    class ScreamerMeleeAttackGoal extends MeleeAttackGoal {
        public ScreamerMeleeAttackGoal() {
            super(EchoScreamer.this, 1.2, true);
        }

        protected double getAttackReachSqr(net.minecraft.world.entity.LivingEntity target) {
            return 2.5;
        }
    }

    class ScreamerScreamGoal extends Goal {
        public ScreamerScreamGoal() {
            this.setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return EchoScreamer.this.getTarget() != null && EchoScreamer.this.screamCooldown <= 0 && EchoScreamer.this.random.nextFloat() < 0.15F;
        }

        @Override
        public void start() {
            EchoScreamer.this.isCharging = true;
            EchoScreamer.this.screamCharge = 0;
        }

        @Override
        public void stop() {
            EchoScreamer.this.isCharging = false;
            EchoScreamer.this.screamCharge = 0;
        }
    }
}