package io.github.ciph3rj.atramentum.util;

import io.github.ciph3rj.atramentum.Atramentum;
import net.enderboy500.enderlib.registry.template.EUnvariedRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;

public class AtramentumTags {
    static EUnvariedRegistry registry = new EUnvariedRegistry(Atramentum.MOD_ID);
    
    public static class BlockTags {
        public static final TagKey<Block> INK = registry.registerBlockTags("ink");

        public static final TagKey<Block> DIRED_INK = registry.registerBlockTags("dried_ink");
        public static final TagKey<Block> CAULDRON_HEAT_SOURCES = registry.registerBlockTags("cauldron_heat_sources");

        public static void init() {}
    }

    public static class ItemTags {
        public static final TagKey<Item> INK_BUCKETS = registry.registerItemTags("ink_buckets");
        public static final TagKey<Item> DYED_INK_BUCKETS = registry.registerItemTags("dyed_ink_buckets");

        public static final TagKey<Item> COVERS_INK_FOOTSTEPS = registry.registerItemTags("covers_ink_footsteps");

        public static final TagKey<Item> WOOL = registry.registerItemTags("wool");
        public static final TagKey<Item> CARPETS = registry.registerItemTags("carpets");
        public static final TagKey<Item> TERRACOTTA = registry.registerItemTags("terracotta");
        public static final TagKey<Item> CONCRETE = registry.registerItemTags("concrete");
        public static final TagKey<Item> CONCRETE_POWDERS = registry.registerItemTags("concrete_powders");
        public static final TagKey<Item> GLASS = registry.registerItemTags("glass");
        public static final TagKey<Item> GLASS_PANES = registry.registerItemTags("glass_panes");
        public static final TagKey<Item> BEDS = registry.registerItemTags("beds");
        public static final TagKey<Item> CANDLES = registry.registerItemTags("candles");
        public static final TagKey<Item> HARNESSES = registry.registerItemTags("harnesses");

        public static void init() {}
    }

    public static class EntityTypeTags {
        public static final TagKey<EntityType<?>> IMMUNE_TO_INKED = TagKey.create(Registries.ENTITY_TYPE, Atramentum.id("immune_to_inked"));
        public static final TagKey<EntityType<?>> ISNT_AFFECTED_BY_INK = TagKey.create(Registries.ENTITY_TYPE, Atramentum.id("isnt_affected_by_ink"));

        public static final TagKey<EntityType<?>> TARGETABLE_BY_INKOLOGER = TagKey.create(Registries.ENTITY_TYPE, Atramentum.id("targetable_by_inkologer"));
        public static final TagKey<EntityType<?>> INK_BORN = TagKey.create(Registries.ENTITY_TYPE, Atramentum.id("ink_born"));

        public static void init() {}
    }

    public static class FluidTags {
        public static final TagKey<Fluid> INK = register("ink");

        private static TagKey<Fluid> register(String id) {
            return TagKey.create(Registries.FLUID, Atramentum.id(id));
        }

        public static void init() {}
    }
}
