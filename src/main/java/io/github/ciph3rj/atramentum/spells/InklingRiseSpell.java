package io.github.ciph3rj.atramentum.spells;

import io.github.ciph3rj.atramentum.block.head.AbstractInklingHeadBlock;
import io.github.ciph3rj.atramentum.content.AtramentumBlocks;
import io.github.ciph3rj.atramentum.entity.Inkologer;
import io.github.ciph3rj.atramentum.util.InkSpell;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;

public class InklingRiseSpell implements InkSpell {
    List<BlockPos> blockPosList = new ArrayList<>();

    @Override
    public void scrollCast() {}

    @Override
    public void inkologerCast(Level level, Inkologer caster, List<LivingEntity> targets) {
        for(BlockPos pos : blockPosList) {
            if (level.getBlockState(pos).getBlock() instanceof AbstractInklingHeadBlock inklingHeadBlock) {
                inklingHeadBlock.rise(level, caster, pos);
            }
        }
        Inkologer.spellCooldown = 225;
    }

    @Override
    public boolean inkologerCheck(Level level, Inkologer caster, List<LivingEntity> targets) {
        if (Inkologer.spellCooldown > 0) {
            return false;
        } else {
            int v = 10;
            for (int x = -v; x < v; x++) {
                for (int y = -2; y < 2; y++) {
                    for (int z = -v; z < v; z++) {
                        BlockPos pos = caster.blockPosition().offset(x, y, z);
                        if (caster.level().getBlockState(pos).is(AtramentumBlocks.INKLING_HEAD) || caster.level().getBlockState(pos).is(AtramentumBlocks.INKLING_WALL_HEAD)) blockPosList.add(pos);
                    }
                }
            }
            return !blockPosList.isEmpty();
        }
    }
}
