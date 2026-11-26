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
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.EnumSet;

public class EchoStalker extends Monster {
    private int stalkTimer = 0;
    Player stalkTarget = null;

    public EchoStalker(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, 25.0)
            .add(Attributes.MOVEMENT_SPEED, 0.3F)
            .add(Attributes.ATTACK_DAMAGE, 8.0)
            .add(Attributes.FOLLOW_RANGE, 40.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new StalkerMeleeAttackGoal());
        this.goalSelector.addGoal(2, new StalkPlayerGoal());
        this.goalSelector.addGoal(3, new RandomStrollGoal(this, 0.8));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    public void aiStep() {
        super.aiStep();
        if (this.stalkTimer > 0) {
            this.stalkTimer--;
        }

        if (!this.level().isClientSide() && this.tickCount % 30 == 0 && this.getTarget() != null) {
            this.level().addParticle(ParticleTypes.SMOKE, this.getX(), this.getY() + 1.0, this.getZ(), 0, 0.05, 0);
        }
    }

    protected SoundEvent getAmbientSound() {
        return ModSounds.ECHO_STALKER_AMBIENT;
    }

    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.ECHO_STALKER_HURT;
    }

    protected SoundEvent getDeathSound() {
        return ModSounds.ECHO_STALKER_DEATH;
    }

    class StalkerMeleeAttackGoal extends MeleeAttackGoal {
        public StalkerMeleeAttackGoal() {
            super(EchoStalker.this, 1.4, true);
        }

        protected double getAttackReachSqr(net.minecraft.world.entity.LivingEntity target) {
            return 3.0;
        }
    }

    class StalkPlayerGoal extends Goal {
        public StalkPlayerGoal() {
            this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            if (EchoStalker.this.getTarget() instanceof Player player) {
                EchoStalker.this.stalkTarget = player;
                EchoStalker.this.stalkTimer = 200 + EchoStalker.this.random.nextInt(200);
                return true;
            }
            return false;
        }

        @Override
        public boolean canContinueToUse() {
            return EchoStalker.this.stalkTimer > 0 && EchoStalker.this.stalkTarget != null && EchoStalker.this.stalkTarget.isAlive();
        }

        @Override
        public void tick() {
            if (EchoStalker.this.stalkTarget != null) {
                EchoStalker.this.getNavigation().moveTo(EchoStalker.this.stalkTarget, 1.2);
            }
        }

        @Override
        public void stop() {
            EchoStalker.this.stalkTimer = 0;
            EchoStalker.this.stalkTarget = null;
        }
    }
}