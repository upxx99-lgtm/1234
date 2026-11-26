package dev.echoabyss;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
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
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class EchoShade extends Monster {
    int teleportCooldown = 0;
    private int ambushTimer = 0;
    private Vec3 ambushPos = null;

    public EchoShade(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, 18.0)
            .add(Attributes.MOVEMENT_SPEED, 0.35F)
            .add(Attributes.ATTACK_DAMAGE, 7.0)
            .add(Attributes.FOLLOW_RANGE, 36.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new ShadeMeleeAttackGoal());
        this.goalSelector.addGoal(2, new ShadeTeleportGoal());
        this.goalSelector.addGoal(3, new ShadeAmbushGoal());
        this.goalSelector.addGoal(4, new RandomStrollGoal(this, 0.9));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    public void aiStep() {
        super.aiStep();
        if (this.teleportCooldown > 0) {
            this.teleportCooldown--;
        }

        if (this.ambushTimer > 0) {
            this.ambushTimer--;
        }

        if (!this.level().isClientSide() && this.tickCount % 25 == 0) {
            this.level().addParticle(ParticleTypes.SOUL_FIRE_FLAME, this.getX(), this.getY() + 1.0, this.getZ(), 0, 0.1, 0);
        }
    }

    protected SoundEvent getAmbientSound() {
        return ModSounds.ECHO_SHADE_AMBIENT;
    }

    protected SoundEvent getHurtSound(DamageSource source) {
        if (this.teleportCooldown <= 0 && this.random.nextFloat() < 0.3F) {
            this.teleportRandomly();
        }
        return ModSounds.ECHO_SHADE_HURT;
    }

    protected SoundEvent getDeathSound() {
        return ModSounds.ECHO_SHADE_DEATH;
    }

    private void teleportRandomly() {
        if (this.level().isClientSide()) return;

        for (int i = 0; i < 16; i++) {
            double x = this.getX() + (this.random.nextDouble() - 0.5) * 32;
            double y = this.getY() + (this.random.nextDouble() - 0.5) * 16;
            double z = this.getZ() + (this.random.nextDouble() - 0.5) * 32;

            BlockPos pos = new BlockPos((int) x, (int) y, (int) z);
            if (this.level().getBlockState(pos).canBeReplaced() && this.level().getBlockState(pos.below()).isSolid()) {
                this.teleportTo(x, y, z);
                this.playSound(ModSounds.ECHO_SHADE_TELEPORT, 1.0F, 1.0F);
                this.level().addParticle(ParticleTypes.SOUL_FIRE_FLAME, this.getX(), this.getY(), this.getZ(), 0, 0, 0);
                this.teleportCooldown = 80 + this.random.nextInt(40);
                break;
            }
        }
    }

    class ShadeMeleeAttackGoal extends MeleeAttackGoal {
        public ShadeMeleeAttackGoal() {
            super(EchoShade.this, 1.5, true);
        }

        protected double getAttackReachSqr(net.minecraft.world.entity.LivingEntity target) {
            return 2.5;
        }
    }

    class ShadeTeleportGoal extends Goal {
        public ShadeTeleportGoal() {
            this.setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return EchoShade.this.getTarget() != null && EchoShade.this.teleportCooldown <= 0 && EchoShade.this.random.nextFloat() < 0.1F;
        }

        @Override
        public void start() {
            EchoShade.this.teleportRandomly();
        }
    }

    class ShadeAmbushGoal extends Goal {
        public ShadeAmbushGoal() {
            this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            if (EchoShade.this.getTarget() instanceof Player player && EchoShade.this.ambushTimer <= 0 && EchoShade.this.random.nextFloat() < 0.05F) {
                EchoShade.this.ambushPos = player.position();
                EchoShade.this.ambushTimer = 60 + EchoShade.this.random.nextInt(60);
                return true;
            }
            return false;
        }

        @Override
        public boolean canContinueToUse() {
            return EchoShade.this.ambushTimer > 0 && EchoShade.this.ambushPos != null;
        }

        @Override
        public void tick() {
            if (EchoShade.this.ambushPos != null) {
                EchoShade.this.getNavigation().moveTo(EchoShade.this.ambushPos.x, EchoShade.this.ambushPos.y, EchoShade.this.ambushPos.z, 1.5);
            }
        }

        @Override
        public void stop() {
            EchoShade.this.ambushTimer = 0;
            EchoShade.this.ambushPos = null;
        }
    }
}