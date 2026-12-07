package io.github.ciph3rj.atramentum.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

public class InkBlob extends AgeableMob {
    public int life;
    public final AnimationState blobAnimationState = new AnimationState();
    private int blobAnimationTimeout = 0;

    public InkBlob(EntityType<? extends AgeableMob> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel serverLevel, AgeableMob ageableMob) {
        return null;
    }

    @Override
    public boolean isAttackable() {
        return false;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public boolean isPushedByFluid() {
        return false;
    }

    @Override
    protected boolean isImmobile() {
        return true;
    }

    @Override
    public void handleDamageEvent(DamageSource damageSource) {
        return;
    }

    @Override
    public void tick() {
        this.blobAnimationState.start(this.age);
        if (this.level().getBlockState(this.blockPosition().below(1)).isAir() || life > 200) this.discard();
        life++;
        super.tick();
    }
}
