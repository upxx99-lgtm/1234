package dev.echoabyss;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

import java.util.EnumSet;

public class EchoPhasewalker extends Monster {
    private int teleportCooldown = 0;
    public int phaseState = 0; // 0 = normal, 1 = phasing (public for renderer access)

    public EchoPhasewalker(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, 20.0)
            .add(Attributes.MOVEMENT_SPEED, 0.3F)
            .add(Attributes.ATTACK_DAMAGE, 4.0)
            .add(Attributes.FOLLOW_RANGE, 16.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PhasewalkerTeleportGoal());
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.2, true));
        this.goalSelector.addGoal(3, new RandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.teleportCooldown > 0) {
            this.teleportCooldown--;
        }
        if (this.phaseState > 0) {
            this.phaseState--;
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide() && this.random.nextFloat() < 0.08F) {
            this.level().addParticle(ParticleTypes.PORTAL,
                this.getX() + (this.random.nextDouble() - 0.5) * this.getBbWidth(),
                this.getY() + this.random.nextDouble() * this.getBbHeight(),
                this.getZ() + (this.random.nextDouble() - 0.5) * this.getBbWidth(),
                (this.random.nextDouble() - 0.5) * 0.5, 0.2, (this.random.nextDouble() - 0.5) * 0.5);
        }
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.ECHO_PHASEWALKER_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        if (this.random.nextFloat() < 0.3F && this.teleportCooldown <= 0) {
            this.teleportRandomly();
        }
        return ModSounds.ECHO_PHASEWALKER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.ECHO_PHASEWALKER_DEATH;
    }

    public boolean isAngry() {
        return this.getTarget() != null;
    }

    private void teleportRandomly() {
        if (!this.level().isClientSide()) {
            for (int i = 0; i < 16; i++) {
                double x = this.getX() + (this.random.nextDouble() - 0.5) * 16;
                double y = this.getY() + (this.random.nextDouble() - 0.5) * 8;
                double z = this.getZ() + (this.random.nextDouble() - 0.5) * 16;
                if (this.randomTeleport(x, y, z, true)) {
                    this.level().broadcastEntityEvent(this, (byte) 46);
                    this.teleportCooldown = 40;
                    this.phaseState = 20;
                    break;
                }
            }
        }
    }

    class PhasewalkerTeleportGoal extends Goal {
        public PhasewalkerTeleportGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return EchoPhasewalker.this.getTarget() != null && EchoPhasewalker.this.teleportCooldown <= 0
                && EchoPhasewalker.this.distanceToSqr(EchoPhasewalker.this.getTarget()) > 4.0
                && EchoPhasewalker.this.random.nextInt(10) == 0;
        }

        @Override
        public void start() {
            EchoPhasewalker.this.teleportRandomly();
        }
    }
}