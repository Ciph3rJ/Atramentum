package io.github.ciph3rj.atramentum.util.accessors;

import io.github.ciph3rj.atramentum.util.inkplayereffects.InkPlayerEffect;

public interface LivingEntityAccessor {
    InkPlayerEffect getInkEffect();

    void setInkEffect(InkPlayerEffect inkEffect);
}
