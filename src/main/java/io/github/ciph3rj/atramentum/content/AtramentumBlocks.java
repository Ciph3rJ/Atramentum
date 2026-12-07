package io.github.ciph3rj.atramentum.content;

import io.github.ciph3rj.atramentum.Atramentum;
import io.github.ciph3rj.atramentum.block.BrittleInkBlock;
import io.github.ciph3rj.atramentum.block.DriedInkBlockFamily;
import io.github.ciph3rj.atramentum.block.InkCauldronBlock;
import io.github.ciph3rj.atramentum.block.head.InklingHeadBlock;
import io.github.ciph3rj.atramentum.block.head.WallInklingHeadBlock;
import io.github.ciph3rj.atramentum.util.cauldron.AtramentumCauldronInteraction;
import net.enderboy500.enderlib.registry.template.EBlockRegistry;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public interface AtramentumBlocks {
    EBlockRegistry registry = new EBlockRegistry(Atramentum.MOD_ID);
    
    Block INK = registry.registerBlock("ink", properties -> new LiquidBlock(AtramentumFluids.INK, properties), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).replaceable().noCollision().strength(100.0F).pushReaction(PushReaction.DESTROY).noLootTable().liquid().sound(SoundType.EMPTY), false);
    Block GLOW_INK = registry.registerBlock("glow_ink", properties -> new LiquidBlock(AtramentumFluids.GLOW_INK, properties), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).replaceable().noCollision().strength(100.0F).pushReaction(PushReaction.DESTROY).noLootTable().liquid().sound(SoundType.EMPTY), false);
    Block WHITE_INK = registry.registerBlock("white_ink", properties -> new LiquidBlock(AtramentumFluids.WHITE_INK, properties), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).replaceable().noCollision().strength(100.0F).pushReaction(PushReaction.DESTROY).noLootTable().liquid().sound(SoundType.EMPTY), false);
    Block LIGHT_GRAY_INK = registry.registerBlock("light_gray_ink", properties -> new LiquidBlock(AtramentumFluids.LIGHT_GRAY_INK, properties), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).replaceable().noCollision().strength(100.0F).pushReaction(PushReaction.DESTROY).noLootTable().liquid().sound(SoundType.EMPTY), false);
    Block GRAY_INK = registry.registerBlock("gray_ink", properties -> new LiquidBlock(AtramentumFluids.GRAY_INK, properties), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).replaceable().noCollision().strength(100.0F).pushReaction(PushReaction.DESTROY).noLootTable().liquid().sound(SoundType.EMPTY), false);
    Block BROWN_INK = registry.registerBlock("brown_ink", properties -> new LiquidBlock(AtramentumFluids.BROWN_INK, properties), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).replaceable().noCollision().strength(100.0F).pushReaction(PushReaction.DESTROY).noLootTable().liquid().sound(SoundType.EMPTY), false);
    Block RED_INK = registry.registerBlock("red_ink", properties -> new LiquidBlock(AtramentumFluids.RED_INK, properties), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).replaceable().noCollision().strength(100.0F).pushReaction(PushReaction.DESTROY).noLootTable().liquid().sound(SoundType.EMPTY), false);
    Block ORANGE_INK = registry.registerBlock("orange_ink", properties -> new LiquidBlock(AtramentumFluids.ORANGE_INK, properties), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).replaceable().noCollision().strength(100.0F).pushReaction(PushReaction.DESTROY).noLootTable().liquid().sound(SoundType.EMPTY), false);
    Block YELLOW_INK = registry.registerBlock("yellow_ink", properties -> new LiquidBlock(AtramentumFluids.YELLOW_INK, properties), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).replaceable().noCollision().strength(100.0F).pushReaction(PushReaction.DESTROY).noLootTable().liquid().sound(SoundType.EMPTY), false);
    Block LIME_INK = registry.registerBlock("lime_ink", properties -> new LiquidBlock(AtramentumFluids.LIME_INK, properties), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).replaceable().noCollision().strength(100.0F).pushReaction(PushReaction.DESTROY).noLootTable().liquid().sound(SoundType.EMPTY), false);
    Block GREEN_INK = registry.registerBlock("green_ink", properties -> new LiquidBlock(AtramentumFluids.GREEN_INK, properties), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).replaceable().noCollision().strength(100.0F).pushReaction(PushReaction.DESTROY).noLootTable().liquid().sound(SoundType.EMPTY), false);
    Block CYAN_INK = registry.registerBlock("cyan_ink", properties -> new LiquidBlock(AtramentumFluids.CYAN_INK, properties), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).replaceable().noCollision().strength(100.0F).pushReaction(PushReaction.DESTROY).noLootTable().liquid().sound(SoundType.EMPTY), false);
    Block LIGHT_BLUE_INK = registry.registerBlock("light_blue_ink", properties -> new LiquidBlock(AtramentumFluids.LIGHT_BLUE_INK, properties), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).replaceable().noCollision().strength(100.0F).pushReaction(PushReaction.DESTROY).noLootTable().liquid().sound(SoundType.EMPTY), false);
    Block BLUE_INK = registry.registerBlock("blue_ink", properties -> new LiquidBlock(AtramentumFluids.BLUE_INK, properties), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).replaceable().noCollision().strength(100.0F).pushReaction(PushReaction.DESTROY).noLootTable().liquid().sound(SoundType.EMPTY), false);
    Block PURPLE_INK = registry.registerBlock("purple_ink", properties -> new LiquidBlock(AtramentumFluids.PURPLE_INK, properties), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).replaceable().noCollision().strength(100.0F).pushReaction(PushReaction.DESTROY).noLootTable().liquid().sound(SoundType.EMPTY), false);
    Block MAGENTA_INK = registry.registerBlock("magenta_ink", properties -> new LiquidBlock(AtramentumFluids.MAGENTA_INK, properties), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).replaceable().noCollision().strength(100.0F).pushReaction(PushReaction.DESTROY).noLootTable().liquid().sound(SoundType.EMPTY), false);
    Block PINK_INK = registry.registerBlock("pink_ink", properties -> new LiquidBlock(AtramentumFluids.PINK_INK, properties), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).replaceable().noCollision().strength(100.0F).pushReaction(PushReaction.DESTROY).noLootTable().liquid().sound(SoundType.EMPTY), false);

    Block INK_CAULDRON = registry.registerBlock("ink_cauldron", properties -> new InkCauldronBlock(properties, AtramentumCauldronInteraction.inkBehavior), BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON), false);
    Block GLOW_INK_CAULDRON = registry.registerBlock("glow_ink_cauldron", settings -> new InkCauldronBlock(settings, AtramentumCauldronInteraction.glowInkBehavior), BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON), false);
    Block WHITE_INK_CAULDRON = registry.registerBlock("white_ink_cauldron", settings -> new InkCauldronBlock(settings, AtramentumCauldronInteraction.whiteInkBehavior), BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON), false);
    Block LIGHT_GRAY_INK_CAULDRON = registry.registerBlock("light_gray_ink_cauldron", settings -> new InkCauldronBlock(settings, AtramentumCauldronInteraction.lightGrayInkBehavior), BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON), false);
    Block GRAY_INK_CAULDRON = registry.registerBlock("gray_ink_cauldron", settings -> new InkCauldronBlock(settings, AtramentumCauldronInteraction.grayInkBehavior), BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON), false);
    Block BROWN_INK_CAULDRON = registry.registerBlock("brown_ink_cauldron", settings -> new InkCauldronBlock(settings, AtramentumCauldronInteraction.brownInkBehavior), BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON), false);
    Block RED_INK_CAULDRON = registry.registerBlock("red_ink_cauldron", settings -> new InkCauldronBlock(settings, AtramentumCauldronInteraction.redInkBehavior), BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON), false);
    Block ORANGE_INK_CAULDRON = registry.registerBlock("orange_ink_cauldron", settings -> new InkCauldronBlock(settings, AtramentumCauldronInteraction.orangeInkBehavior), BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON), false);
    Block YELLOW_INK_CAULDRON = registry.registerBlock("yellow_ink_cauldron", settings -> new InkCauldronBlock(settings, AtramentumCauldronInteraction.yellowInkBehavior), BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON), false);
    Block LIME_INK_CAULDRON = registry.registerBlock("lime_ink_cauldron", settings -> new InkCauldronBlock(settings, AtramentumCauldronInteraction.limeInkBehavior), BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON), false);
    Block GREEN_INK_CAULDRON = registry.registerBlock("green_ink_cauldron", settings -> new InkCauldronBlock(settings, AtramentumCauldronInteraction.greenInkBehavior), BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON), false);
    Block CYAN_INK_CAULDRON = registry.registerBlock("cyan_ink_cauldron", settings -> new InkCauldronBlock(settings, AtramentumCauldronInteraction.cyanInkBehavior), BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON), false);
    Block LIGHT_BLUE_INK_CAULDRON = registry.registerBlock("light_blue_ink_cauldron", settings -> new InkCauldronBlock(settings, AtramentumCauldronInteraction.lightBlueInkBehavior), BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON), false);
    Block BLUE_INK_CAULDRON = registry.registerBlock("blue_ink_cauldron", settings -> new InkCauldronBlock(settings, AtramentumCauldronInteraction.blueInkBehavior), BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON), false);
    Block PURPLE_INK_CAULDRON = registry.registerBlock("purple_ink_cauldron", settings -> new InkCauldronBlock(settings, AtramentumCauldronInteraction.purpleInkBehavior), BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON), false);
    Block MAGENTA_INK_CAULDRON = registry.registerBlock("magenta_ink_cauldron", settings -> new InkCauldronBlock(settings, AtramentumCauldronInteraction.magentaInkBehavior), BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON), false);
    Block PINK_INK_CAULDRON = registry.registerBlock("pink_ink_cauldron", settings -> new InkCauldronBlock(settings, AtramentumCauldronInteraction.pinkInkBehavior), BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON), false);

    Block DRIED_GLOW_INK = registry.registerBlockWithItem("dried_glow_ink", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_CYAN), false);
    Block DRIED_GLOW_INK_STAIRS = registry.registerBlockWithItem("dried_glow_ink_stairs", properties -> new StairBlock(DRIED_GLOW_INK.defaultBlockState(), properties),
            BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_STAIRS).mapColor(MapColor.COLOR_CYAN), false);
    Block DRIED_GLOW_INK_SLAB = registry.registerBlockWithItem("dried_glow_ink_slab", SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_SLAB).mapColor(MapColor.COLOR_CYAN), false);
    Block DRIED_GLOW_INK_WALL = registry.registerBlockWithItem("dried_glow_ink_wall", WallBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL).mapColor(MapColor.COLOR_CYAN), false);
    Block DRIED_GLOW_INK_BRICKS = registry.registerBlockWithItem("dried_glow_ink_bricks", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS).mapColor(MapColor.COLOR_CYAN), false);
    Block DRIED_GLOW_INK_BRICK_STAIRS = registry.registerBlockWithItem("dried_glow_ink_brick_stairs", properties -> new StairBlock(DRIED_GLOW_INK_BRICKS.defaultBlockState(), properties),
            BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_STAIRS).mapColor(MapColor.COLOR_CYAN), false);
    Block DRIED_GLOW_INK_BRICK_SLAB = registry.registerBlockWithItem("dried_glow_ink_brick_slab", SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_SLAB).mapColor(MapColor.COLOR_CYAN), false);
    Block DRIED_GLOW_INK_BRICK_WALL = registry.registerBlockWithItem("dried_glow_ink_brick_wall", WallBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL).mapColor(MapColor.COLOR_CYAN), false);
    Block DRIED_GLOW_INK_TILES = registry.registerBlockWithItem("dried_glow_ink_tiles", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS).mapColor(MapColor.COLOR_CYAN), false);
    Block DRIED_GLOW_INK_TILE_STAIRS = registry.registerBlockWithItem("dried_glow_ink_tile_stairs", properties -> new StairBlock(DRIED_GLOW_INK_BRICKS.defaultBlockState(), properties),
            BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_STAIRS).mapColor(MapColor.COLOR_CYAN), false);
    Block DRIED_GLOW_INK_TILE_SLAB = registry.registerBlockWithItem("dried_glow_ink_tile_slab", SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_SLAB).mapColor(MapColor.COLOR_CYAN), false);
    Block DRIED_GLOW_INK_TILE_WALL = registry.registerBlockWithItem("dried_glow_ink_tile_wall", WallBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL).mapColor(MapColor.COLOR_CYAN), false);

    DriedInkBlockFamily DRIED_WHITE_INK_FAMILY = DriedInkBlockFamily.create("white", DyeColor.WHITE);
    DriedInkBlockFamily DRIED_LIGHT_GRAY_INK_FAMILY = DriedInkBlockFamily.create("light_gray", DyeColor.LIGHT_GRAY);
    DriedInkBlockFamily DRIED_GRAY_INK_FAMILY = DriedInkBlockFamily.create("gray", DyeColor.GRAY);
    DriedInkBlockFamily DRIED_INK_FAMILY = DriedInkBlockFamily.create("black", DyeColor.BLACK);
    DriedInkBlockFamily DRIED_BROWN_INK_FAMILY = DriedInkBlockFamily.create("brown", DyeColor.BROWN);
    DriedInkBlockFamily DRIED_RED_INK_FAMILY = DriedInkBlockFamily.create("red", DyeColor.RED);
    DriedInkBlockFamily DRIED_ORANGE_INK_FAMILY = DriedInkBlockFamily.create("orange", DyeColor.ORANGE);
    DriedInkBlockFamily DRIED_YELLOW_INK_FAMILY = DriedInkBlockFamily.create("yellow", DyeColor.YELLOW);
    DriedInkBlockFamily DRIED_LIME_INK_FAMILY = DriedInkBlockFamily.create("lime", DyeColor.LIME);
    DriedInkBlockFamily DRIED_GREEN_INK_FAMILY = DriedInkBlockFamily.create("green", DyeColor.GREEN);
    DriedInkBlockFamily DRIED_CYAN_INK_FAMILY = DriedInkBlockFamily.create("cyan", DyeColor.CYAN);
    DriedInkBlockFamily DRIED_LIGHT_BLUE_INK_FAMILY = DriedInkBlockFamily.create("light_blue", DyeColor.LIGHT_BLUE);
    DriedInkBlockFamily DRIED_BLUE_INK_FAMILY = DriedInkBlockFamily.create("blue", DyeColor.BLUE);
    DriedInkBlockFamily DRIED_PURPLE_INK_FAMILY = DriedInkBlockFamily.create("purple", DyeColor.PURPLE);
    DriedInkBlockFamily DRIED_MAGENTA_INK_FAMILY = DriedInkBlockFamily.create("magenta", DyeColor.MAGENTA);
    DriedInkBlockFamily DRIED_PINK_INK_FAMILY = DriedInkBlockFamily.create("pink", DyeColor.PINK);

    Block INKLING_HEAD = registry.registerBlock("inkling_head", properties -> new InklingHeadBlock(InklingHeadBlock.Types.INKLING, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.PIGLIN_HEAD), false);
    Block INKLING_WALL_HEAD = registry.registerBlock("inkling_wall_head", properties -> new WallInklingHeadBlock(InklingHeadBlock.Types.INKLING, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.PIGLIN_WALL_HEAD), false);

    Block BRITTLE_INK = registry.registerBlock("brittle_ink", BrittleInkBlock::new, BlockBehaviour.Properties.ofFullCopy(AtramentumBlocks.DRIED_INK_FAMILY.driedInk()).noOcclusion(), false);

    static void init() {
        DriedInkBlockFamily.addToCreativeModeTab(DRIED_INK_FAMILY);

        ItemGroupEvents.modifyEntriesEvent(ResourceKey.create(Registries.CREATIVE_MODE_TAB, Atramentum.id("atramentum"))).register(entries -> {
            entries.accept(DRIED_GLOW_INK);
            entries.accept(DRIED_GLOW_INK_STAIRS);
            entries.accept(DRIED_GLOW_INK_SLAB);
            entries.accept(DRIED_GLOW_INK_WALL);
            entries.accept(DRIED_GLOW_INK_BRICKS);
            entries.accept(DRIED_GLOW_INK_BRICK_STAIRS);
            entries.accept(DRIED_GLOW_INK_BRICK_SLAB);
            entries.accept(DRIED_GLOW_INK_BRICK_WALL);
            entries.accept(DRIED_GLOW_INK_TILES);
            entries.accept(DRIED_GLOW_INK_TILE_STAIRS);
            entries.accept(DRIED_GLOW_INK_TILE_SLAB);
            entries.accept(DRIED_GLOW_INK_TILE_WALL);
        });

        DriedInkBlockFamily.addToCreativeModeTab(DRIED_WHITE_INK_FAMILY);
        DriedInkBlockFamily.addToCreativeModeTab(DRIED_LIGHT_GRAY_INK_FAMILY);
        DriedInkBlockFamily.addToCreativeModeTab(DRIED_GRAY_INK_FAMILY);
        DriedInkBlockFamily.addToCreativeModeTab(DRIED_BROWN_INK_FAMILY);
        DriedInkBlockFamily.addToCreativeModeTab(DRIED_RED_INK_FAMILY);
        DriedInkBlockFamily.addToCreativeModeTab(DRIED_ORANGE_INK_FAMILY);
        DriedInkBlockFamily.addToCreativeModeTab(DRIED_YELLOW_INK_FAMILY);
        DriedInkBlockFamily.addToCreativeModeTab(DRIED_LIME_INK_FAMILY);
        DriedInkBlockFamily.addToCreativeModeTab(DRIED_GREEN_INK_FAMILY);
        DriedInkBlockFamily.addToCreativeModeTab(DRIED_CYAN_INK_FAMILY);
        DriedInkBlockFamily.addToCreativeModeTab(DRIED_LIGHT_BLUE_INK_FAMILY);
        DriedInkBlockFamily.addToCreativeModeTab(DRIED_BLUE_INK_FAMILY);
        DriedInkBlockFamily.addToCreativeModeTab(DRIED_PURPLE_INK_FAMILY);
        DriedInkBlockFamily.addToCreativeModeTab(DRIED_MAGENTA_INK_FAMILY);
        DriedInkBlockFamily.addToCreativeModeTab(DRIED_PINK_INK_FAMILY);
    }
}
