package io.github.ciph3rj.atramentum.content;

import io.github.ciph3rj.atramentum.spells.*;
import io.github.ciph3rj.atramentum.util.InkSpell;
import io.github.ciph3rj.atramentum.util.Range;

import java.util.Map;

public interface AtramentumInkSpells {
    InkSpell INKLING_RISE = new InklingRiseSpell();
    InkSpell INKLING_CAST = new InklingCastSpell();
    InkSpell VANISH = new VanishSpell();
    InkSpell RISE_PILLARS = new RisePillarsSpell();
    InkSpell TRAP_TARGETS = new TrapTargetsSpell();
    InkSpell SHOOT_INK_BLAST = new ShootInkBlastSpell();
    InkSpell RAIN_INK_BLAST = new RainInkBlastSpell();

    Map<InkSpell, Range> SPELL_MAP = Map.of(INKLING_RISE, Range.create(0, 5), INKLING_CAST, Range.create(6, 8), VANISH, Range.create(9,13), RISE_PILLARS, Range.create(14, 18),
            TRAP_TARGETS, Range.create(19, 24), SHOOT_INK_BLAST, Range.create(25, 28), RAIN_INK_BLAST, Range.create(29, 31));
}
