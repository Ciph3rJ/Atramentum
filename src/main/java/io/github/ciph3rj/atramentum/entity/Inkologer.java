package io.github.ciph3rj.atramentum.entity;

import io.github.ciph3rj.atramentum.block.head.AbstractInklingHeadBlock;
import io.github.ciph3rj.atramentum.content.AtramentumBlocks;
import io.github.ciph3rj.atramentum.content.AtramentumEntities;
import io.github.ciph3rj.atramentum.content.AtramentumInkSpells;
import io.github.ciph3rj.atramentum.util.AtramentumTags;
import io.github.ciph3rj.atramentum.util.InkSpell;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.creaking.Creaking;
import net.minecraft.world.entity.monster.illager.SpellcasterIllager;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class Inkologer extends SpellcasterIllager {
    public List<LivingEntity> targets = new ArrayList<>();
    private @Nullable Sheep wololoTarget;
    public static int spellCooldown = 0;
    private List<InkSpell> spells = List.of(AtramentumInkSpells.INKLING_RISE, AtramentumInkSpells.INKLING_CAST, AtramentumInkSpells.RISE_PILLARS, AtramentumInkSpells.SHOOT_INK_BLAST, AtramentumInkSpells.RAIN_INK_BLAST, AtramentumInkSpells.VANISH, AtramentumInkSpells.TRAP_TARGETS);

    public Inkologer(EntityType<? extends SpellcasterIllager> entityType, Level level) {
        super(entityType, level);
        this.xpReward = 10;
    }

    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.targetSelector.addGoal(1, (new HurtByTargetGoal(this, Raider.class)).setAlertOthers(new Class[0]));
        this.targetSelector.addGoal(2, (new NearestAttackableTargetGoal(this, Player.class, true)).setUnseenMemoryTicks(300));
        this.goalSelector.addGoal(3, new AvoidEntityGoal(this, Creaking.class, 8.0F, 0.6, 1.0F));
        this.targetSelector.addGoal(3, (new NearestAttackableTargetGoal(this, AbstractVillager.class, false)).setUnseenMemoryTicks(300));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal(this, IronGolem.class, false));
        this.goalSelector.addGoal(6, new WololoSpellGoal());
        this.goalSelector.addGoal(1, new CastInkSpellGoal());
        this.goalSelector.addGoal(8, new RandomStrollGoal(this, 0.6));
        this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 3.0F, 1.0F));
        this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Mob.class, 8.0F));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes().add(Attributes.MOVEMENT_SPEED, 0.5F).add(Attributes.FOLLOW_RANGE, 12.0F).add(Attributes.MAX_HEALTH, 200);
    }

    @Override
    public void tick() {
        AABB detectionBox = new AABB(position().x() - 20, blockPosition().getY() - 20, blockPosition().getZ() - 20, blockPosition().getX() + 20, blockPosition().getY() + 20, blockPosition().getZ() + 20);
        List<LivingEntity> entities = this.level().getEntitiesOfClass(LivingEntity.class, detectionBox, livingEntity -> !livingEntity.getType().is(AtramentumTags.EntityTypeTags.INK_BORN) && livingEntity.getType().is(AtramentumTags.EntityTypeTags.TARGETABLE_BY_INKOLOGER));

        if (spellCooldown > 0) spellCooldown--;

        if (!entities.isEmpty()) {
            for (LivingEntity livingEntity : entities) {
                if (livingEntity instanceof Player player && !player.isCreative()) {
                    targets.add(player);
                    setTarget(player);
                }
                else if (livingEntity.getType() != EntityType.PLAYER) {
                    this.setTarget(targets.getFirst());
                    targets.add(livingEntity);
                }
            }
        }
        super.tick();
    }

    @Override
    public @Nullable LivingEntity getTarget() {
        if (!targets.isEmpty()) {
            if (targets.getFirst() instanceof Player player) {
                if (!player.isCreative()) return targets.getFirst();
                else if (targets.size() > 1) this.setTarget(targets.get(1));
                else this.setTarget(targets.getFirst());
            }
            return targets.getFirst();
        } else return super.getTarget();
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.EVOKER_AMBIENT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.EVOKER_DEATH;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return SoundEvents.EVOKER_HURT;
    }

    void setWololoTarget(@Nullable Sheep sheep) {
        this.wololoTarget = sheep;
    }

    public @Nullable Sheep getWololoTarget() {
        return this.wololoTarget;
    }

    @Override
    protected SoundEvent getCastingSoundEvent() {
        return SoundEvents.EVOKER_CAST_SPELL;
    }

    @Override
    public void applyRaidBuffs(ServerLevel serverLevel, int i, boolean bl) {}

    @Override
    public SoundEvent getCelebrateSound() {
        return SoundEvents.EVOKER_CELEBRATE;
    }

    @Override
    public boolean hurtServer(ServerLevel serverLevel, DamageSource damageSource, float f) {
        if (isCastingSpell()) f = f * 0.2f;
        return super.hurtServer(serverLevel, damageSource, f);
    }

    public class CastInkSpellGoal extends SpellcasterIllager.SpellcasterUseSpellGoal {
        CastInkSpellGoal() {
            super();
        }

        public boolean canUse() {
            return super.canUse() && !Inkologer.this.isCastingSpell() && !Inkologer.this.targets.isEmpty() && Inkologer.spellCooldown <= 0 && Inkologer.this.tickCount >= this.nextAttackTickCount;
        }

        @Override
        public void tick() {
            super.tick();
            if (Inkologer.spellCooldown > 0) {
                Inkologer.this.setIsCastingSpell(IllagerSpell.NONE);
            }
        }

        @Override
        protected void performSpellCasting() {
            if (this.getSpellByRange() != null && this.getSpellByRange().inkologerCheck(Inkologer.this.level(), Inkologer.this, Inkologer.this.targets)) {
                this.getSpellByRange().inkologerCast(Inkologer.this.level(), Inkologer.this, Inkologer.this.targets);
            }
        }

        public InkSpell getSpellByRange() {
            int spellRange = random.nextInt(0, 31);
            for (InkSpell spell : spells) {
                if (AtramentumInkSpells.SPELL_MAP.get(spell).inInRange(spellRange)) {
                    return spell;
                }
            }
            return null;
        }

        @Override
        protected int getCastingTime() {
            return 40;
        }

        @Override
        protected int getCastingInterval() {
            return 120;
        }

        @Override
        protected @Nullable SoundEvent getSpellPrepareSound() {
            return SoundEvents.EVOKER_CAST_SPELL;
        }

        @Override
        protected IllagerSpell getSpell() {
            return IllagerSpell.FANGS;
        }
    }

    public class RainInkSpellGoal extends SpellcasterIllager.SpellcasterUseSpellGoal {
        RainInkSpellGoal() {
            super();
        }

        @Override
        public boolean canUse() {
            return super.canUse() && Inkologer.spellCooldown <= 0 && !Inkologer.this.targets.isEmpty() && Inkologer.this.tickCount >= this.nextAttackTickCount;
        }

        @Override
        protected void performSpellCasting() {
            for (int k = 0; k < 5; k++) {
                int x = Inkologer.this.random.nextInt(-7, 7);
                int z = Inkologer.this.random.nextInt(-7, 7);
                for (LivingEntity target : targets) {
                    BlockPos blastPos = new BlockPos(target.blockPosition().getX() + x, target.blockPosition().getY() + 10, target.blockPosition().getZ() + z);
                    if (Inkologer.this.level() instanceof ServerLevel serverLevel) {
                        InkBlast blast = AtramentumEntities.INK_BLAST.spawn(serverLevel, blastPos, EntitySpawnReason.MOB_SUMMONED);
                        blast.pickup = AbstractArrow.Pickup.DISALLOWED;
                        blast.setDeltaMovement(new Vec3(0, -0.15, 0));
                        serverLevel.addFreshEntity(blast);
                    }
                }
            }
            Inkologer.this.spellCooldown = 175;
        }

        @Override
        protected int getCastingTime() {
            return 100;
        }

        @Override
        protected int getCastingInterval() {
            return 340;
        }

        @Override
        protected @Nullable SoundEvent getSpellPrepareSound() {
            return SoundEvents.EVOKER_PREPARE_ATTACK;
        }

        @Override
        protected IllagerSpell getSpell() {
            return IllagerSpell.FANGS;
        }
    }

    public class ShootInkBlastSpellGoal extends SpellcasterIllager.SpellcasterUseSpellGoal {
        ShootInkBlastSpellGoal() {
            super();
        }

        @Override
        public boolean canUse() {
            if (Inkologer.this.isCastingSpell() || !super.canUse() || Inkologer.this.tickCount < this.nextAttackTickCount || Inkologer.this.spellCooldown > 0) {
                return false;
            } else {
                return !Inkologer.this.targets.isEmpty();
            }
        }

        @Override
        protected void performSpellCasting() {
            if (Inkologer.this.level() instanceof ServerLevel serverLevel) {
                InkBlast blast = AtramentumEntities.INK_BLAST.spawn(serverLevel, Inkologer.this.blockPosition().above(2), EntitySpawnReason.MOB_SUMMONED);
                blast.pickup = AbstractArrow.Pickup.DISALLOWED;
                blast.lookAt(EntityAnchorArgument.Anchor.FEET, Inkologer.this.getTarget().position().add(0, 2.5, 0));
                blast.setDeltaMovement(blast.getLookAngle().scale(1.68));
                serverLevel.addFreshEntity(blast);
            }
            Inkologer.this.spellCooldown = 125;
        }

        @Override
        protected int getCastingTime() {
            return 100;
        }

        @Override
        protected int getCastingInterval() {
            return 340;
        }

        @Override
        protected @Nullable SoundEvent getSpellPrepareSound() {
            return SoundEvents.EVOKER_PREPARE_ATTACK;
        }

        @Override
        protected IllagerSpell getSpell() {
            return IllagerSpell.FANGS;
        }
    }

    public class TrapTargetsSpellGoal extends SpellcasterIllager.SpellcasterUseSpellGoal {
        public TrapTargetsSpellGoal() {
            super();
        }

        @Override
        public boolean canUse() {
            if (Inkologer.this.isCastingSpell() || !super.canUse() || Inkologer.this.tickCount < this.nextAttackTickCount || spellCooldown > 0) {
                return false;
            } else {
                return !Inkologer.this.targets.isEmpty();
            }
        }

        @Override
        protected void performSpellCasting() {
            for (LivingEntity target : targets) {
                if (Inkologer.this.level() instanceof ServerLevel serverLevel && target.onGround() && !target.isPassenger()) {
                    InkBlob blob = AtramentumEntities.INK_BLOB.spawn(serverLevel, target.blockPosition(), EntitySpawnReason.MOB_SUMMONED);
                    serverLevel.addFreshEntity(blob);
                    target.startRiding(blob);
                    target.setPose(Pose.STANDING);
                }
            }
            Inkologer.this.spellCooldown = 125;
        }

        @Override
        protected int getCastingTime() {
            return 100;
        }

        @Override
        protected int getCastingInterval() {
            return 340;
        }

        @Override
        protected @Nullable SoundEvent getSpellPrepareSound() {
            return SoundEvents.EVOKER_PREPARE_ATTACK;
        }

        @Override
        protected IllagerSpell getSpell() {
            return IllagerSpell.FANGS;
        }
    }

    public class WololoSpellGoal extends SpellcasterIllager.SpellcasterUseSpellGoal {
        private final TargetingConditions wololoTargeting = TargetingConditions.forNonCombat().range(16.0F).selector((livingEntity, serverLevel) -> ((Sheep)livingEntity).getColor() != DyeColor.BLACK);

        public WololoSpellGoal() {
            super();
        }

        public boolean canUse() {
            if (Inkologer.this.isCastingSpell()) {
                return false;
            } else if (Inkologer.this.tickCount < this.nextAttackTickCount) {
                return false;
            } else {
                ServerLevel serverLevel = getServerLevel(Inkologer.this.level());
                if (!(Boolean)serverLevel.getGameRules().get(GameRules.MOB_GRIEFING)) {
                    return false;
                } else {
                    List<Sheep> list = serverLevel.getNearbyEntities(Sheep.class, this.wololoTargeting, Inkologer.this, Inkologer.this.getBoundingBox().inflate(16.0F, 4.0F, 16.0F));
                    if (list.isEmpty()) {
                        return false;
                    } else {
                        Inkologer.this.setWololoTarget(list.get(Inkologer.this.random.nextInt(list.size())));
                        return true;
                    }
                }
            }
        }

        public boolean canContinueToUse() {
            return Inkologer.this.getWololoTarget() != null && this.attackWarmupDelay > 0;
        }

        public void stop() {
            super.stop();
            Inkologer.this.setWololoTarget(null);
        }

        protected void performSpellCasting() {
            Sheep sheep = Inkologer.this.getWololoTarget();
            if (sheep != null && sheep.isAlive()) {
                sheep.setColor(DyeColor.BLACK);
            }

        }

        protected int getCastWarmupTime() {
            return 40;
        }

        protected int getCastingTime() {
            return 60;
        }

        protected int getCastingInterval() {
            return 140;
        }

        protected SoundEvent getSpellPrepareSound() {
            return SoundEvents.EVOKER_PREPARE_WOLOLO;
        }

        protected SpellcasterIllager.IllagerSpell getSpell() {
            return IllagerSpell.WOLOLO;
        }
    }

    class RisingPillarsSpellGoal extends SpellcasterIllager.SpellcasterUseSpellGoal {
        RisingPillarsSpellGoal() {
            super();
        }

        @Override
        public boolean canUse() {
            if (Inkologer.this.getTarget() == null || Inkologer.this.isCastingSpell() || Inkologer.this.tickCount < this.nextAttackTickCount || Inkologer.this.spellCooldown > 0) {
                return false;
            } else {
                ServerLevel serverLevel = getServerLevel(Inkologer.this.level());
                if (!(Boolean)serverLevel.getGameRules().get(GameRules.MOB_GRIEFING)) {
                    return false;
                } else {
                    return true;
                }
            }
        }

        @Override
        protected void performSpellCasting() {
            for (int k = 0; k < 6; k++) {
                int x = Inkologer.this.random.nextInt(-4, 4);
                int z = Inkologer.this.random.nextInt(-4, 4);
                BlockPos pillarPos = new BlockPos(Inkologer.this.blockPosition().getX() + x, Inkologer.this.blockPosition().getY(), Inkologer.this.blockPosition().getZ() + z);
                if (-1 < x || x > 1 || z < -1 || z > 1) {
                    for (int i = 0; i < 3; i++) {
                        Inkologer.this.level().setBlockAndUpdate(pillarPos.above(i), AtramentumBlocks.BRITTLE_INK.defaultBlockState());
                    }
                }
            }
            Inkologer.this.spellCooldown = 165;
        }

        @Override
        protected int getCastingTime() {
            return 100;
        }

        @Override
        protected int getCastingInterval() {
            return 340;
        }

        @Override
        protected @Nullable SoundEvent getSpellPrepareSound() {
            return SoundEvents.EVOKER_PREPARE_SUMMON;
        }

        @Override
        protected IllagerSpell getSpell() {
            return IllagerSpell.FANGS;
        }
    }

    class RaiseInklingSpellGoal extends SpellcasterIllager.SpellcasterUseSpellGoal {
        List<BlockPos> blockPosList = new ArrayList<>();
        RaiseInklingSpellGoal() {
            super();
        }

        public boolean canUse() {
            if (!super.canUse() || spellCooldown > 0) {
                return false;
            } else {
                int v = 10;
                for (int x = -v; x < v; x++) {
                    for (int y = -2; y < 2; y++) {
                        for (int z = -v; z < v; z++) {
                            BlockPos pos = Inkologer.this.blockPosition().offset(x, y, z);
                            if (level().getBlockState(pos).is(AtramentumBlocks.INKLING_HEAD) || level().getBlockState(pos).is(AtramentumBlocks.INKLING_WALL_HEAD)) blockPosList.add(pos);
                        }
                    }
                }
                return !blockPosList.isEmpty();
            }
        }

        @Override
        protected int getCastingTime() {
            return 100;
        }

        @Override
        protected int getCastingInterval() {
            return 340;
        }

        protected void performSpellCasting() {
            for(BlockPos pos : blockPosList) {
               if (Inkologer.this.level().getBlockState(pos).getBlock() instanceof AbstractInklingHeadBlock inklingHeadBlock) {
                   inklingHeadBlock.rise(Inkologer.this.level(), Inkologer.this, pos);
               }
            }
            spellCooldown = 225;
        }

        protected SoundEvent getSpellPrepareSound() {
            return SoundEvents.EVOKER_PREPARE_SUMMON;
        }

        protected SpellcasterIllager.IllagerSpell getSpell() {
            return IllagerSpell.BLINDNESS;
        }
    }

    class CastInklingSpellGoal extends SpellcasterIllager.SpellcasterUseSpellGoal {
        CastInklingSpellGoal() {
            super();
        }

        public boolean canUse() {
            return Inkologer.this.spellCooldown == 0 && Inkologer.this.tickCount >= this.nextAttackTickCount && !Inkologer.this.isCastingSpell() && super.canUse();
        }

        @Override
        protected int getCastingTime() {
            return 100;
        }

        @Override
        protected int getCastingInterval() {
            return 340;
        }

        protected void performSpellCasting() {
            for (int i = 0; i < 1; i++) {
                int pos = random.nextInt(-5, 5);
                BlockPos blockPos = new BlockPos(Inkologer.this.blockPosition().getX() + pos, Inkologer.this.blockPosition().getY() + 1, Inkologer.this.blockPosition().getZ() + pos);

                if (level() instanceof ServerLevel serverLevel) {
                    Inkling inkling = AtramentumEntities.INKLING.spawn(serverLevel, blockPos, EntitySpawnReason.TRIGGERED);
                    inkling.setOwner(Inkologer.this);
                    inkling.setCasted(true);
                    serverLevel.addFreshEntity(inkling);
                }
            }
            Inkologer.this.spellCooldown = 325;
        }

        protected SoundEvent getSpellPrepareSound() {
            return SoundEvents.EVOKER_PREPARE_SUMMON;
        }

        protected SpellcasterIllager.IllagerSpell getSpell() {
            return IllagerSpell.BLINDNESS;
        }
    }

    class VanishSpellGoal extends SpellcasterIllager.SpellcasterUseSpellGoal {
        VanishSpellGoal() {
            super();
        }

        public boolean canUse() {
            if (!super.canUse() || Inkologer.this.spellCooldown > 0) {
                return false;
            } else {
                if (Inkologer.this.getTarget() instanceof Player player && player.isCreative()) return false;
                else return Inkologer.this.getTarget() != null;
            }
        }

        @Override
        protected int getCastingTime() {
            return 100;
        }

        @Override
        protected int getCastingInterval() {
            return 340;
        }

        protected void performSpellCasting() {
            Inkologer inkologer = Inkologer.this;
            inkologer.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 100));
            inkologer.randomTeleport(inkologer.level().getBlockRandomPos(16,16,16,16).getX(), inkologer.level().getBlockRandomPos(16,16,16,16).getY(), inkologer.level().getBlockRandomPos(16,16,16,16).getZ(), true);
            for (LivingEntity livingEntity : targets) {
                livingEntity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 100));
            }
            Inkologer.this.spellCooldown = 125;
        }

        protected SoundEvent getSpellPrepareSound() {
            return SoundEvents.EVOKER_PREPARE_SUMMON;
        }

        protected SpellcasterIllager.IllagerSpell getSpell() {
            return IllagerSpell.BLINDNESS;
        }
    }
}
