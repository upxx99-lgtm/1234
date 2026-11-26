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

public class EchoGlider extends PathfinderMob {
    private float flapProgress;
    private float prevFlapProgress;
    private int flapCooldown = 0;

    public EchoGlider(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.moveControl = new FlyingMoveControl(this, 20, true);
        this.setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 8.0)
            .add(Attributes.FLYING_SPEED, 0.8F)
            .add(Attributes.MOVEMENT_SPEED, 0.4F)
            .add(Attributes.ATTACK_DAMAGE, 2.0);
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
        this.goalSelector.addGoal(1, new GliderWanderGoal());
        this.goalSelector.addGoal(2, new RandomLookAroundGoal(this));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        this.prevFlapProgress = this.flapProgress;
        if (this.flapCooldown > 0) {
            this.flapCooldown--;
        } else {
            this.flapProgress += 0.5F;
            if (this.flapProgress > 20) {
                this.flapProgress = 0;
                this.flapCooldown = this.random.nextInt(40) + 20;
            }
        }

        if (!this.level().isClientSide() && this.tickCount % 20 == 0) {
            this.level().addParticle(ParticleTypes.END_ROD, this.getX(), this.getY() + 0.2, this.getZ(), 0, 0, 0);
            this.playSound(ModSounds.ECHO_GLIDER_FLAP, 0.3F, 1.0F);
        }
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.ECHO_GLIDER_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.ECHO_GLIDER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.ECHO_GLIDER_DEATH;
    }

    public float getFlapProgress(float partialTick) {
        return Mth.lerp(partialTick, this.prevFlapProgress, this.flapProgress);
    }

    class GliderWanderGoal extends Goal {
        public GliderWanderGoal() {
            this.setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return EchoGlider.this.getNavigation().isDone() && EchoGlider.this.random.nextInt(20) == 0;
        }

        @Override
        public boolean canContinueToUse() {
            return !EchoGlider.this.getNavigation().isDone();
        }

        @Override
        public void start() {
            Vec3 pos = EchoGlider.this.position();
            Vec3 target = pos.add(
                (EchoGlider.this.random.nextDouble() - 0.5) * 20,
                (EchoGlider.this.random.nextDouble() - 0.5) * 10,
                (EchoGlider.this.random.nextDouble() - 0.5) * 20
            );
            EchoGlider.this.getNavigation().moveTo(target.x, target.y, target.z, 1.0);
        }
    }
}