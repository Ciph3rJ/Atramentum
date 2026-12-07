package io.github.ciph3rj.atramentum.spells;

import io.github.ciph3rj.atramentum.content.AtramentumEntities;
import io.github.ciph3rj.atramentum.entity.InkBlast;
import io.github.ciph3rj.atramentum.entity.Inkologer;
import io.github.ciph3rj.atramentum.util.InkSpell;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class RainInkBlastSpell implements InkSpell {
    @Override
    public void scrollCast() {}

    @Override
    public void inkologerCast(Level level, Inkologer caster, List<LivingEntity> targets) {
        for (int k = 0; k < 5; k++) {
            int x = caster.getRandom().nextInt(-7, 7);
            int z = caster.getRandom().nextInt(-7, 7);
            for (LivingEntity target : targets) {
                BlockPos blastPos = new BlockPos(target.blockPosition().getX() + x, target.blockPosition().getY() + 10, target.blockPosition().getZ() + z);
                if (level instanceof ServerLevel serverLevel) {
                    InkBlast blast = AtramentumEntities.INK_BLAST.spawn(serverLevel, blastPos, EntitySpawnReason.MOB_SUMMONED);
                    blast.pickup = AbstractArrow.Pickup.DISALLOWED;
                    blast.setDeltaMovement(new Vec3(0, -0.15, 0));
                    serverLevel.addFreshEntity(blast);
                }
            }
        }
        Inkologer.spellCooldown = 175;
        return;
    }

    @Override
    public boolean inkologerCheck(Level level, Inkologer caster, List<LivingEntity> targets) {
        return Inkologer.spellCooldown <= 0 && !caster.targets.isEmpty();
    }
}
