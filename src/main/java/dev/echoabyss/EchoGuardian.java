package dev.echoabyss;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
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
import net.minecraft.world.level.block.state.BlockState;

import java.util.EnumSet;

public class EchoGuardian extends Monster {
    private int angryTimer = 0;
    private boolean wasAngry = false;

    public EchoGuardian(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, 30.0)
            .add(Attributes.MOVEMENT_SPEED, 0.25F)
            .add(Attributes.ATTACK_DAMAGE, 6.0)
            .add(Attributes.ARMOR, 4.0)
            .add(Attributes.FOLLOW_RANGE, 24.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new GuardianMeleeAttackGoal());
        this.goalSelector.addGoal(2, new GuardianProtectCrystalsGoal());
        this.goalSelector.addGoal(3, new RandomStrollGoal(this, 0.8));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 12.0F));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    public void aiStep() {
        super.aiStep();
        if (this.angryTimer > 0) {
            this.angryTimer--;
            if (!this.wasAngry) {
                this.wasAngry = true;
                this.playSound(ModSounds.ECHO_GUARDIAN_ANGRY, 1.0F, 1.0F);
            }
        } else if (this.wasAngry) {
            this.wasAngry = false;
        }

        if (!this.level().isClientSide() && this.tickCount % 40 == 0) {
            this.level().addParticle(ParticleTypes.END_ROD, this.getX(), this.getY() + 1.5, this.getZ(), 0, 0.1, 0);
        }
    }

    protected SoundEvent getAmbientSound() {
        return ModSounds.ECHO_GUARDIAN_AMBIENT;
    }

    protected SoundEvent getHurtSound(DamageSource source) {
        this.angryTimer = 400;
        return ModSounds.ECHO_GUARDIAN_HURT;
    }

    protected SoundEvent getDeathSound() {
        return ModSounds.ECHO_GUARDIAN_DEATH;
    }

    public boolean isAggressive() {
        return this.getTarget() != null || this.angryTimer > 0;
    }

    class GuardianMeleeAttackGoal extends MeleeAttackGoal {
        public GuardianMeleeAttackGoal() {
            super(EchoGuardian.this, 1.2, true);
        }

        protected double getAttackReachSqr(net.minecraft.world.entity.LivingEntity target) {
            return 2.5;
        }
    }

    class GuardianProtectCrystalsGoal extends Goal {
        public GuardianProtectCrystalsGoal() {
            this.setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (EchoGuardian.this.getTarget() != null) {
                return false;
            }
            BlockPos pos = EchoGuardian.this.blockPosition();
            for (BlockPos checkPos : BlockPos.betweenClosed(pos.offset(-16, -8, -16), pos.offset(16, 8, 16))) {
                BlockState state = EchoGuardian.this.level().getBlockState(checkPos);
                if (state.is(ModItems.ECHO_BLOCK)) {
                    EchoGuardian.this.getNavigation().moveTo(checkPos.getX() + 0.5, checkPos.getY() + 0.5, checkPos.getZ() + 0.5, 1.0);
                    return true;
                }
            }
            return false;
        }

        @Override
        public boolean canContinueToUse() {
            return EchoGuardian.this.getNavigation().isInProgress() && EchoGuardian.this.getTarget() == null;
        }
    }
}