package io.github.ciph3rj.atramentum.content;

import com.mojang.serialization.MapCodec;
import io.github.ciph3rj.atramentum.Atramentum;
import io.github.ciph3rj.atramentum.client.particle.DyedInkFootstepParticleOptions;
import net.enderboy500.enderlib.effect.BasicStatusEffect;
import net.enderboy500.enderlib.registry.template.EUnvariedRegistry;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

import java.util.function.Function;

public interface AtramentumUnvariedRegistries {
    EUnvariedRegistry registry = new EUnvariedRegistry(Atramentum.MOD_ID);

    ResourceKey<DamageType> DISSOLVED = registry.registerDamageType("dissolved");

    IntegerProperty DECAY_PHASE = IntegerProperty.create("decay_phase", 0, 2);

    Holder<MobEffect> INKED = registry.registerEffect("inked", new BasicStatusEffect(MobEffectCategory.NEUTRAL, 0));

    ParticleType<DyedInkFootstepParticleOptions> DYED_INK_FOOTSTEPS = register("dyed_ink_footsteps", true,
            particle -> DyedInkFootstepParticleOptions.CODEC, particle -> DyedInkFootstepParticleOptions.STREAM_CODEC);
    SimpleParticleType GLOW_INK_FOOTSTEPS = registry.registerParticleType("glow_ink_footsteps", FabricParticleTypes.simple(true));

    private static <T extends ParticleOptions> ParticleType<T> register(String string, boolean bl, final Function<ParticleType<T>, MapCodec<T>> function, final Function<ParticleType<T>, StreamCodec<? super RegistryFriendlyByteBuf, T>> function2) {
        return Registry.register(BuiltInRegistries.PARTICLE_TYPE, string, new ParticleType<T>(bl) {
            public MapCodec<T> codec() {
                return function.apply(this);
            }

            public StreamCodec<? super RegistryFriendlyByteBuf, T> streamCodec() {
                return function2.apply(this);
            }
        });
    }

    static void init() {}
}
