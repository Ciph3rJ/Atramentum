package io.github.ciph3rj.atramentum.spells;

import io.github.ciph3rj.atramentum.content.AtramentumEntities;
import io.github.ciph3rj.atramentum.entity.InkBlob;
import io.github.ciph3rj.atramentum.entity.Inkologer;
import io.github.ciph3rj.atramentum.util.InkSpell;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.Level;

import java.util.List;

public class TrapTargetsSpell implements InkSpell {
    @Override
    public void scrollCast() {}

    @Override
    public void inkologerCast(Level level, Inkologer caster, List<LivingEntity> targets) {
        for (LivingEntity target : targets) {
            if (level instanceof ServerLevel serverLevel && target.onGround() && !target.isPassenger()) {
                InkBlob blob = AtramentumEntities.INK_BLOB.spawn(serverLevel, target.blockPosition(), EntitySpawnReason.MOB_SUMMONED);
                serverLevel.addFreshEntity(blob);
                target.startRiding(blob);
                target.setPose(Pose.STANDING);
            }
        }
        Inkologer.spellCooldown = 125;
    }

    @Override
    public boolean inkologerCheck(Level level, Inkologer caster, List<LivingEntity> targets) {
        if (caster.isCastingSpell() || Inkologer.spellCooldown > 0) {
            return false;
        } else {
            return !caster.targets.isEmpty();
        }
    }
}
