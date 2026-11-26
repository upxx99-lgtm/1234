package dev.echoabyss;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class EchoDrifter extends PathfinderMob {
    private float flapProgress;
    private float prevFlapProgress;
    private float flapSpeed = 1.0F;

    public EchoDrifter(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.moveControl = new FlyingMoveControl(this, 20, true);
        this.setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 12.0)
            .add(Attributes.FLYING_SPEED, 0.4F)
            .add(Attributes.MOVEMENT_SPEED, 0.2F);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        FlyingPathNavigation nav = new FlyingPathNavigation(this, level);
        nav.setCanOpenDoors(false);
        nav.setCanFloat(true);
        return nav;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new DrifterFloatGoal());
        this.goalSelector.addGoal(2, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, net.minecraft.world.entity.player.Player.class, 8.0F));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        this.prevFlapProgress = this.flapProgress;
        this.flapProgress += this.flapSpeed;
    }

    public float getFlapProgress(float partialTick) {
        return Mth.lerp(partialTick, this.prevFlapProgress, this.flapProgress);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide() && this.random.nextFloat() < 0.05F) {
            this.level().addParticle(ParticleTypes.END_ROD,
                this.getX() + (this.random.nextDouble() - 0.5) * this.getBbWidth(),
                this.getY() + this.random.nextDouble() * this.getBbHeight(),
                this.getZ() + (this.random.nextDouble() - 0.5) * this.getBbWidth(),
                0, 0.1, 0);
        }
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.ECHO_DRIFTER_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.ECHO_DRIFTER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.ECHO_DRIFTER_DEATH;
    }

    class DrifterFloatGoal extends Goal {
        private float targetYaw;
        private int idleTime;

        public DrifterFloatGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return EchoDrifter.this.getTarget() == null && EchoDrifter.this.random.nextInt(10) == 0;
        }

        @Override
        public boolean canContinueToUse() {
            return this.idleTime > 0;
        }

        @Override
        public void start() {
            this.targetYaw = (float) (EchoDrifter.this.random.nextDouble() * 2 * Math.PI);
            this.idleTime = 60 + EchoDrifter.this.random.nextInt(60);
            EchoDrifter.this.flapSpeed = 1.5F;
        }

        @Override
        public void stop() {
            EchoDrifter.this.flapSpeed = 1.0F;
        }

        @Override
        public void tick() {
            this.idleTime--;
            EchoDrifter.this.setYRot(this.targetYaw * (180F / (float) Math.PI));
            EchoDrifter.this.setYHeadRot(EchoDrifter.this.getYRot());
            Vec3 move = new Vec3(Math.cos(this.targetYaw), 0, Math.sin(this.targetYaw)).scale(0.3);
            EchoDrifter.this.setDeltaMovement(EchoDrifter.this.getDeltaMovement().add(move.x, 0, move.z));
        }
    }
}