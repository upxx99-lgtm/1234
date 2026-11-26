package dev.echoabyss;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class EchoBlazefly extends Monster {
    private int attackCooldown = 0;
    private float flapProgress;
    private float prevFlapProgress;
    private float flapSpeed = 1.0F;

    public EchoBlazefly(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.moveControl = new FlyingMoveControl(this, 20, true);
        this.setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, 20.0)
            .add(Attributes.FLYING_SPEED, 0.5F)
            .add(Attributes.MOVEMENT_SPEED, 0.2F)
            .add(Attributes.ATTACK_DAMAGE, 6.0)
            .add(Attributes.FOLLOW_RANGE, 48.0);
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
        this.goalSelector.addGoal(1, new BlazeflyAttackGoal());
        this.goalSelector.addGoal(2, new BlazeflyFlyGoal());
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        this.prevFlapProgress = this.flapProgress;
        this.flapProgress += this.flapSpeed;

        if (this.attackCooldown > 0) {
            this.attackCooldown--;
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            this.level().addParticle(ParticleTypes.FLAME,
                this.getX() + (this.random.nextDouble() - 0.5) * this.getBbWidth(),
                this.getY() + this.random.nextDouble() * this.getBbHeight(),
                this.getZ() + (this.random.nextDouble() - 0.5) * this.getBbWidth(),
                0, 0.05, 0);
            if (this.random.nextFloat() < 0.1F) {
                this.level().addParticle(ParticleTypes.SMOKE,
                    this.getX() + (this.random.nextDouble() - 0.5) * this.getBbWidth(),
                    this.getY() + this.random.nextDouble() * this.getBbHeight(),
                    this.getZ() + (this.random.nextDouble() - 0.5) * this.getBbWidth(),
                    0, 0.02, 0);
            }
        }
    }

    public float getFlapProgress(float partialTick) {
        return Mth.lerp(partialTick, this.prevFlapProgress, this.flapProgress);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.ECHO_BLAZEFLY_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.ECHO_BLAZEFLY_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.ECHO_BLAZEFLY_DEATH;
    }

    class BlazeflyAttackGoal extends Goal {
        public BlazeflyAttackGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            return EchoBlazefly.this.getTarget() != null && EchoBlazefly.this.attackCooldown <= 0
                && EchoBlazefly.this.distanceToSqr(EchoBlazefly.this.getTarget()) < 1600; // 40 blocks
        }

        @Override
        public void start() {
            EchoBlazefly.this.attackCooldown = 60 + EchoBlazefly.this.random.nextInt(40);
            EchoBlazefly.this.flapSpeed = 2.0F;
            performAttack();
        }

        @Override
        public void stop() {
            EchoBlazefly.this.flapSpeed = 1.0F;
        }

        @Override
        public void tick() {
            if (EchoBlazefly.this.getTarget() != null) {
                EchoBlazefly.this.getLookControl().setLookAt(EchoBlazefly.this.getTarget(), 30.0F, 30.0F);
            }
        }

        private void performAttack() {
            if (!EchoBlazefly.this.level().isClientSide() && EchoBlazefly.this.getTarget() != null) {
                Vec3 targetPos = EchoBlazefly.this.getTarget().position();
                Vec3 direction = targetPos.subtract(EchoBlazefly.this.position()).normalize();

                // Shoot a custom fireball
                EchoFireball fireball = new EchoFireball(EchoBlazefly.this.level(), EchoBlazefly.this, direction);
                EchoBlazefly.this.level().addFreshEntity(fireball);

                EchoBlazefly.this.playSound(ModSounds.ECHO_BLAZEFLY_SHOOT, 1.0F, 1.0F);
            }
        }
    }

    class BlazeflyFlyGoal extends Goal {
        public BlazeflyFlyGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return EchoBlazefly.this.getTarget() == null && EchoBlazefly.this.getNavigation().isDone()
                && EchoBlazefly.this.random.nextInt(10) == 0;
        }

        @Override
        public boolean canContinueToUse() {
            return !EchoBlazefly.this.getNavigation().isDone();
        }

        @Override
        public void start() {
            Vec3 pos = EchoBlazefly.this.position();
            Vec3 target = pos.add(
                (EchoBlazefly.this.random.nextDouble() - 0.5) * 20,
                (EchoBlazefly.this.random.nextDouble() - 0.5) * 10,
                (EchoBlazefly.this.random.nextDouble() - 0.5) * 20
            );
            EchoBlazefly.this.getNavigation().moveTo(target.x, target.y, target.z, 1.0);
            EchoBlazefly.this.flapSpeed = 1.5F;
        }

        @Override
        public void stop() {
            EchoBlazefly.this.flapSpeed = 1.0F;
        }
    }
}