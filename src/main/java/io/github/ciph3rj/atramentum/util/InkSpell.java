package io.github.ciph3rj.atramentum.util;

import io.github.ciph3rj.atramentum.entity.Inkologer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

import java.util.List;

public interface InkSpell {
    void scrollCast();
    void inkologerCast(Level level, Inkologer caster, List<LivingEntity> targets);
    boolean inkologerCheck(Level level, Inkologer caster, List<LivingEntity> targets);
}
