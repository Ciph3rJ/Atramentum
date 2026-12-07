package io.github.ciph3rj.atramentum.spells;

import io.github.ciph3rj.atramentum.content.AtramentumEntities;
import io.github.ciph3rj.atramentum.entity.Inkling;
import io.github.ciph3rj.atramentum.entity.Inkologer;
import io.github.ciph3rj.atramentum.util.InkSpell;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

import java.util.List;

public class InklingCastSpell implements InkSpell {
    @Override
    public void scrollCast() {}

    @Override
    public void inkologerCast(Level level, Inkologer caster, List<LivingEntity> targets) {
        for (int i = 0; i < 1; i++) {
            int pos = caster.getRandom().nextInt(-5, 5);
            BlockPos blockPos = new BlockPos(caster.blockPosition().getX() + pos, caster.blockPosition().getY() + 1, caster.blockPosition().getZ() + pos);

            if (level instanceof ServerLevel serverLevel) {
                Inkling inkling = AtramentumEntities.INKLING.spawn(serverLevel, blockPos, EntitySpawnReason.TRIGGERED);
                inkling.setOwner(caster);
                inkling.setCasted(true);
                serverLevel.addFreshEntity(inkling);
            }
        }
        Inkologer.spellCooldown = 325;
    }

    @Override
    public boolean inkologerCheck(Level level, Inkologer caster, List<LivingEntity> targets) {
        return Inkologer.spellCooldown == 0 && !caster.isCastingSpell();
    }
}
