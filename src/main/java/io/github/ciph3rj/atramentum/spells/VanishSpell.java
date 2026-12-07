package io.github.ciph3rj.atramentum.spells;

import io.github.ciph3rj.atramentum.entity.Inkologer;
import io.github.ciph3rj.atramentum.util.InkSpell;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.List;

public class VanishSpell implements InkSpell {
    @Override
    public void scrollCast() {}

    @Override
    public void inkologerCast(Level level, Inkologer caster, List<LivingEntity> targets) {
        caster.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 100));
        caster.randomTeleport(level.getBlockRandomPos(16,16,16,16).getX(), level.getBlockRandomPos(16,16,16,16).getY(), level.getBlockRandomPos(16,16,16,16).getZ(), true);
        for (LivingEntity livingEntity : targets) {
            livingEntity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 100));
        }
        Inkologer.spellCooldown = 125;
    }

    @Override
    public boolean inkologerCheck(Level level, Inkologer caster, List<LivingEntity> targets) {
        if (Inkologer.spellCooldown > 0) {
            return false;
        } else {
            if (caster.getTarget() instanceof Player player && player.isCreative()) return false;
            else return caster.getTarget() != null;
        }
    }
}
