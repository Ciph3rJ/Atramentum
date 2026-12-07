package io.github.ciph3rj.atramentum.spells;

import io.github.ciph3rj.atramentum.content.AtramentumBlocks;
import io.github.ciph3rj.atramentum.entity.Inkologer;
import io.github.ciph3rj.atramentum.util.InkSpell;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRules;

import java.util.List;

public class RisePillarsSpell implements InkSpell {
    @Override
    public void scrollCast() {}

    @Override
    public void inkologerCast(Level level, Inkologer caster, List<LivingEntity> targets) {
        for (int k = 0; k < 6; k++) {
            int x = caster.getRandom().nextInt(-4, 4);
            int z = caster.getRandom().nextInt(-4, 4);
            BlockPos pillarPos = new BlockPos(caster.blockPosition().getX() + x, caster.blockPosition().getY(), caster.blockPosition().getZ() + z);
            if (-1 < x || x > 1 || z < -1 || z > 1) {
                for (int i = 0; i < 3; i++) {
                    level.setBlockAndUpdate(pillarPos.above(i), AtramentumBlocks.BRITTLE_INK.defaultBlockState());
                }
            }
        }
        Inkologer.spellCooldown = 165;
    }

    @Override
    public boolean inkologerCheck(Level level, Inkologer caster, List<LivingEntity> targets) {
        if (caster.getTarget() == null || caster.isCastingSpell() || Inkologer.spellCooldown > 0) {
            return false;
        } else {
            if (level instanceof ServerLevel serverLevel) {
                if (!(Boolean)serverLevel.getGameRules().get(GameRules.MOB_GRIEFING)) {
                    return false;
                } else {
                    return true;
                }
            }
            return false;
        }
    }
}
