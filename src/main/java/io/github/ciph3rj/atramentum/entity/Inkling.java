package io.github.ciph3rj.atramentum.entity;

import com.mojang.serialization.Codec;
import io.github.ciph3rj.atramentum.client.particle.DyedInkFootstepParticleOptions;
import io.github.ciph3rj.atramentum.content.AtramentumBlocks;
import io.github.ciph3rj.atramentum.content.AtramentumUnvariedRegistries;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;


public class Inkling extends TamableAnimal implements NeutralMob {
    public boolean isInMotion;
    public Vec3 savedPos = new Vec3(this.getX(), this.getY(), this.getZ());

    public boolean casted = false;
    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;
    public final AnimationState attackingAnimationState = new AnimationState();
    private int attackingAnimationTimeout = 0;
    public AnimationState summonAnimationState = new AnimationState();
    private static final EntityDataAccessor<Long> DATA_ANGER_END_TIME = SynchedEntityData.defineId(Inkling.class, EntityDataSerializers.LONG);
    private static final UniformInt PERSISTENT_ANGER_TIME = TimeUtil.rangeOfSeconds(20, 39);
    private @Nullable EntityReference<LivingEntity> persistentAngerTarget;

    public Inkling(EntityType<? extends TamableAnimal> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public boolean doHurtTarget(ServerLevel serverLevel, Entity entity) {
        boolean bl = super.doHurtTarget(serverLevel, entity);
        if (bl && this.getMainHandItem().isEmpty() && entity instanceof LivingEntity) {
            float f = serverLevel.getCurrentDifficultyAt(this.blockPosition()).getEffectiveDifficulty();
            ((LivingEntity)entity).addEffect(new MobEffectInstance(AtramentumUnvariedRegistries.INKED, 140 * (int)f), this);
        }

        return bl;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_ANGER_END_TIME, -1L);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput valueOutput) {
        valueOutput.store("Casted", Codec.BOOL, isCasted());
        super.addAdditionalSaveData(valueOutput);
        this.addPersistentAngerSaveData(valueOutput);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput valueInput) {
        valueInput.read("Casted", Codec.BOOL).ifPresent(this::setCasted);
        super.readAdditionalSaveData(valueInput);
        this.readPersistentAngerSaveData(this.level(), valueInput);
    }

    public void setCasted(boolean casted) {
        this.casted = casted;
    }

    public boolean isCasted() {
        return casted;
    }

    private void setupAnimationStates() {
        if (getTarget() != null) {
            if (this.idleAnimationTimeout <= 0) {
                this.idleAnimationTimeout = 40;
                this.idleAnimationState.start(this.age);
            } else {
                this.idleAnimationTimeout--;
            }

        } else {
            if (this.attackingAnimationTimeout <= 0) {
                this.attackingAnimationTimeout = 40;
                this.attackingAnimationState.start(this.age);
            } else {
                this.attackingAnimationTimeout--;
            }
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.getPersistentAngerEndTime() > 0) this.getAttributes().getInstance(Attributes.MOVEMENT_SPEED).setBaseValue(0.5);
        else this.getAttributes().getInstance(Attributes.MOVEMENT_SPEED).setBaseValue(0.35);
        if (getOwner() != null && getOwner().getLastAttacker() != null) setTarget(getOwner().getLastAttacker());
        if (!this.level().isClientSide()) this.updatePersistentAnger((ServerLevel)this.level(), true);
    }

    @Override
    public void die(DamageSource damageSource) {
        if (!this.isCasted()) {
            if (this.level().getBlockState(this.blockPosition()).is(Blocks.AIR)) {
                this.level().setBlockAndUpdate(this.blockPosition(), AtramentumBlocks.INKLING_HEAD.defaultBlockState());
            } else {
                this.level().addFreshEntity(new ItemEntity(this.level(), this.blockPosition().getX(), this.blockPosition().getY(), this.blockPosition().getZ(), AtramentumBlocks.INKLING_HEAD.asItem().getDefaultInstance()));
            }
        }
        spawnRadialBurst(level(), blockPosition().getBottomCenter(), 10, 0.2f);
        super.die(damageSource);
    }

    private void clientDiggingParticles(AnimationState animationState) {
        if ((float)animationState.getTimeInMillis((float)this.tickCount) < 4500.0F) {
            RandomSource randomSource = this.getRandom();
            BlockState blockState = this.getBlockStateOn();
            if (blockState.getRenderShape() != RenderShape.INVISIBLE) {
                for(int i = 0; i < 30; ++i) {
                    double d = this.getX() + (double) Mth.randomBetween(randomSource, -0.7F, 0.7F);
                    double e = this.getY();
                    double f = this.getZ() + (double)Mth.randomBetween(randomSource, -0.7F, 0.7F);
                    this.level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, blockState), d, e, f, (double)0.0F, (double)0.0F, (double)0.0F);
                }
            }
        }
    }

    @Override
    public void tick() {
        super.tick();

        if (this.level().isClientSide()) {
            if (this.getPose() == Pose.EMERGING) {
                this.clientDiggingParticles(this.summonAnimationState);
            }
        }

        if (getTarget() != null) doAutoAttackOnTouch(getTarget());
        this.setupAnimationStates();

        if (this.level() instanceof ServerLevel serverLevel && this.isInWaterOrRain()) {
            this.hurtServer(serverLevel, damageSources().drown(), 3);
        }

        if (this.isInMotion && !this.isInWaterOrRain() && !this.isInPowderSnow && this.onGround()) {
            float particleOffset = (float) this.random.nextInt(-40, 40) / 100;
            int particleAmount = this.random.nextInt(1, 5);

            for (int particle = 0; particle < particleAmount; particle++) {
                this.level().addParticle(new DyedInkFootstepParticleOptions(DyeColor.BLACK.getTextureDiffuseColor(), 1), this.getX() + particleOffset, this.getY() + 0.055, this.getZ() + particleOffset, 0, 0, 0);
            }
        }

        isInMotion = this.getX() != this.savedPos.x() || this.getY() != this.savedPos.y() || this.getZ() != this.savedPos.z();

        this.savedPos = new Vec3(this.getX(), this.getY(), this.getZ());
    }

    @Override
    public boolean canBeLeashed() {
        return getTarget() == null;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 16)
                .add(Attributes.MOVEMENT_SPEED, 0.35)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.FOLLOW_RANGE, 80)
                .add(Attributes.SAFE_FALL_DISTANCE, 8)
                ;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new RandomSwimmingGoal(this, 0.3, 1));
        this.goalSelector.addGoal(0, new MeleeAttackGoal(this, 0.8, true));
        this.goalSelector.addGoal(1, new OwnerHurtTargetGoal(this));
        this.goalSelector.addGoal(0, new OwnerHurtByTargetGoal(this));
        this.goalSelector.addGoal(2, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 5));
        this.goalSelector.addGoal(1, new FollowOwnerGoal(this, 0.4, 20, 4));
        this.goalSelector.addGoal(0, new MoveTowardsTargetGoal(this, 0.4, 20));
        this.goalSelector.addGoal(2, new RandomStrollGoal(this, 0.4, 30));
    }

    public void spawnRadialBurst(Level level, Vec3 center, int count, double speed) {
        RandomSource rand = level().random;
        for (int i = 0; i < count; i++) {
            double theta = rand.nextDouble() * 2 * Math.PI;
            double phi   = Math.acos(2 * rand.nextDouble() - 1);

            double vx = Math.sin(phi) * Math.cos(theta) * speed;
            double vy = Math.sin(phi) * Math.sin(theta) * speed;
            double vz = Math.cos(phi) * speed;

            level.addParticle(new DyedInkFootstepParticleOptions(DyeColor.BLACK.getTextureDiffuseColor(), 1),false, false, center.x, center.y, center.z, vx, vy, vz);
        }
    }

    @Override
    public boolean canStandOnFluid(FluidState fluidState) {
        return fluidState.is(Fluids.WATER) || fluidState.is(Fluids.FLOWING_WATER);
    }

    @Override
    public boolean isFood(ItemStack itemStack) {
        return false;
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel serverLevel, AgeableMob ageableMob) {
        return null;
    }

    @Override
    public long getPersistentAngerEndTime() {
        return this.entityData.get(DATA_ANGER_END_TIME);
    }

    @Override
    public void setPersistentAngerEndTime(long l) {
        this.entityData.set(DATA_ANGER_END_TIME, l);
    }

    @Override
    public @Nullable EntityReference<LivingEntity> getPersistentAngerTarget() {
        return this.persistentAngerTarget;
    }

    @Override
    public void setPersistentAngerTarget(@Nullable EntityReference<LivingEntity> entityReference) {
        this.persistentAngerTarget = entityReference;
    }

    @Override
    public void startPersistentAngerTimer() {
        this.setTimeToRemainAngry(PERSISTENT_ANGER_TIME.sample(this.random));
    }
}