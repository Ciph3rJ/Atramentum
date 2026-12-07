package io.github.ciph3rj.atramentum.spells;

import io.github.ciph3rj.atramentum.content.AtramentumEntities;
import io.github.ciph3rj.atramentum.entity.InkBlast;
import io.github.ciph3rj.atramentum.entity.Inkologer;
import io.github.ciph3rj.atramentum.util.InkSpell;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.level.Level;

import java.util.List;

public class ShootInkBlastSpell implements InkSpell {
    @Override
    public void scrollCast() {}

    @Override
    public void inkologerCast(Level level, Inkologer caster, List<LivingEntity> targets) {
        if (level instanceof ServerLevel serverLevel) {
            InkBlast blast = AtramentumEntities.INK_BLAST.spawn(serverLevel, caster.blockPosition().above(2), EntitySpawnReason.MOB_SUMMONED);
            blast.pickup = AbstractArrow.Pickup.DISALLOWED;
            blast.lookAt(EntityAnchorArgument.Anchor.FEET, caster.getTarget().position().add(0, 1.5, 0));
            blast.setDeltaMovement(blast.getLookAngle().scale(0.65));
            serverLevel.addFreshEntity(blast);
        }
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
