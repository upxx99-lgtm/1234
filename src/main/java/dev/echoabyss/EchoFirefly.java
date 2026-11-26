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
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class EchoFirefly extends PathfinderMob {
    private float flapProgress;
    private float prevFlapProgress;
    private float flapSpeed = 1.0F;

    public EchoFirefly(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.moveControl = new FlyingMoveControl(this, 20, true);
        this.setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 2.0)
            .add(Attributes.FLYING_SPEED, 0.6F)
            .add(Attributes.MOVEMENT_SPEED, 0.3F);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        FlyingPathNavigation navigation = new FlyingPathNavigation(this, level);
        navigation.setCanOpenDoors(false);
        navigation.setCanFloat(true);
        return navigation;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new FireflyWanderGoal());
        this.goalSelector.addGoal(2, new RandomLookAroundGoal(this));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        this.prevFlapProgress = this.flapProgress;
        this.flapProgress += this.flapSpeed;

        if (!this.level().isClientSide() && this.tickCount % 10 == 0) {
            this.level().addParticle(ParticleTypes.END_ROD, this.getX(), this.getY() + 0.1, this.getZ(), 0, 0, 0);
        }
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.ECHO_FIREFLY_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.BEE_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.ECHO_FIREFLY_DEATH;
    }

    public float getFlapProgress(float partialTick) {
        return Mth.lerp(partialTick, this.prevFlapProgress, this.flapProgress);
    }

    class FireflyWanderGoal extends Goal {
        public FireflyWanderGoal() {
            this.setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return EchoFirefly.this.getNavigation().isDone() && EchoFirefly.this.random.nextInt(10) == 0;
        }

        @Override
        public boolean canContinueToUse() {
            return !EchoFirefly.this.getNavigation().isDone();
        }

        @Override
        public void start() {
            Vec3 pos = EchoFirefly.this.position();
            Vec3 target = pos.add(
                (EchoFirefly.this.random.nextDouble() - 0.5) * 10,
                (EchoFirefly.this.random.nextDouble() - 0.5) * 6,
                (EchoFirefly.this.random.nextDouble() - 0.5) * 10
            );
            EchoFirefly.this.getNavigation().moveTo(target.x, target.y, target.z, 1.0);
        }
    }
}