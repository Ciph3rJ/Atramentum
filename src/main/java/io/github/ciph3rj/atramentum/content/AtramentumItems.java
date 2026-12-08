package io.github.ciph3rj.atramentum.content;

import io.github.ciph3rj.atramentum.Atramentum;
import net.enderboy500.enderlib.registry.template.EItemRegistry;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.*;
import net.minecraft.world.waypoints.Waypoint;

public interface AtramentumItems {
    EItemRegistry registry = new EItemRegistry(Atramentum.MOD_ID);
    
    Item INK_BUCKET = registry.registerItem("ink_bucket", properties -> new BucketItem(AtramentumFluids.INK, properties), new Item.Properties().stacksTo(1));
    Item GLOW_INK_BUCKET = registry.registerItem("glow_ink_bucket", properties -> new BucketItem(AtramentumFluids.GLOW_INK, properties), new Item.Properties().stacksTo(1));
    Item WHITE_INK_BUCKET = registry.registerItem("white_ink_bucket", properties -> new BucketItem(AtramentumFluids.WHITE_INK, properties), new Item.Properties().stacksTo(1));
    Item LIGHT_GRAY_INK_BUCKET = registry.registerItem("light_gray_ink_bucket", properties -> new BucketItem(AtramentumFluids.LIGHT_GRAY_INK, properties), new Item.Properties().stacksTo(1));
    Item GRAY_INK_BUCKET = registry.registerItem("gray_ink_bucket", properties -> new BucketItem(AtramentumFluids.GRAY_INK, properties), new Item.Properties().stacksTo(1));
    Item BROWN_INK_BUCKET = registry.registerItem("brown_ink_bucket", properties -> new BucketItem(AtramentumFluids.BROWN_INK, properties), new Item.Properties().stacksTo(1));
    Item RED_INK_BUCKET = registry.registerItem("red_ink_bucket", properties -> new BucketItem(AtramentumFluids.RED_INK, properties), new Item.Properties().stacksTo(1));
    Item ORANGE_INK_BUCKET = registry.registerItem("orange_ink_bucket", properties -> new BucketItem(AtramentumFluids.ORANGE_INK, properties), new Item.Properties().stacksTo(1));
    Item YELLOW_INK_BUCKET = registry.registerItem("yellow_ink_bucket", properties -> new BucketItem(AtramentumFluids.YELLOW_INK, properties), new Item.Properties().stacksTo(1));
    Item LIME_INK_BUCKET = registry.registerItem("lime_ink_bucket", properties -> new BucketItem(AtramentumFluids.LIME_INK, properties), new Item.Properties().stacksTo(1));
    Item GREEN_INK_BUCKET = registry.registerItem("green_ink_bucket", properties -> new BucketItem(AtramentumFluids.GREEN_INK, properties), new Item.Properties().stacksTo(1));
    Item CYAN_INK_BUCKET = registry.registerItem("cyan_ink_bucket", properties -> new BucketItem(AtramentumFluids.CYAN_INK, properties), new Item.Properties().stacksTo(1));
    Item LIGHT_BLUE_INK_BUCKET = registry.registerItem("light_blue_ink_bucket", properties -> new BucketItem(AtramentumFluids.LIGHT_BLUE_INK, properties), new Item.Properties().stacksTo(1));
    Item BLUE_INK_BUCKET = registry.registerItem("blue_ink_bucket", properties -> new BucketItem(AtramentumFluids.BLUE_INK, properties), new Item.Properties().stacksTo(1));
    Item PURPLE_INK_BUCKET = registry.registerItem("purple_ink_bucket", properties -> new BucketItem(AtramentumFluids.PURPLE_INK, properties), new Item.Properties().stacksTo(1));
    Item MAGENTA_INK_BUCKET = registry.registerItem("magenta_ink_bucket", properties -> new BucketItem(AtramentumFluids.MAGENTA_INK, properties), new Item.Properties().stacksTo(1));
    Item PINK_INK_BUCKET = registry.registerItem("pink_ink_bucket", properties -> new BucketItem(AtramentumFluids.PINK_INK, properties), new Item.Properties().stacksTo(1));
    Item INKLING_HEAD = registry.registerItem("inkling_head", properties -> new StandingAndWallBlockItem(AtramentumBlocks.INKLING_HEAD, AtramentumBlocks.INKLING_WALL_HEAD, Direction.DOWN,  Waypoint.addHideAttribute(properties)), new Item.Properties().equippableUnswappable(EquipmentSlot.HEAD));

    Item INKLING_SPAWN_EGG = registry.registerItem("inkling_spawn_egg", SpawnEggItem::new, new Item.Properties().spawnEgg(AtramentumEntities.INKLING));
//    Item INKOLOGER_SPAWN_EGG = registry.registerItem("inkologer_spawn_egg", SpawnEggItem::new, new Item.Properties().spawnEgg(AtramentumEntities.INKOLOGER));

    static void init() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, Atramentum.id("atramentum"), FabricItemGroup.builder()
                .title(Component.translatable("creativemodetab.atramentum"))
                .icon(AtramentumItems.INK_BUCKET::getDefaultInstance)
                .displayItems(((itemDisplayParameters, output) -> {
                    output.accept(AtramentumItems.INK_BUCKET);
                    output.accept(AtramentumItems.GLOW_INK_BUCKET);
                    output.accept(AtramentumItems.WHITE_INK_BUCKET);
                    output.accept(AtramentumItems.LIGHT_GRAY_INK_BUCKET);
                    output.accept(AtramentumItems.GRAY_INK_BUCKET);
                    output.accept(AtramentumItems.BROWN_INK_BUCKET);
                    output.accept(AtramentumItems.RED_INK_BUCKET);
                    output.accept(AtramentumItems.ORANGE_INK_BUCKET);
                    output.accept(AtramentumItems.YELLOW_INK_BUCKET);
                    output.accept(AtramentumItems.LIME_INK_BUCKET);
                    output.accept(AtramentumItems.GREEN_INK_BUCKET);
                    output.accept(AtramentumItems.CYAN_INK_BUCKET);
                    output.accept(AtramentumItems.LIGHT_BLUE_INK_BUCKET);
                    output.accept(AtramentumItems.BLUE_INK_BUCKET);
                    output.accept(AtramentumItems.PURPLE_INK_BUCKET);
                    output.accept(AtramentumItems.MAGENTA_INK_BUCKET);
                    output.accept(AtramentumItems.PINK_INK_BUCKET);
                    output.accept(AtramentumItems.INKLING_HEAD);
                }))
                .build());

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS).register(entries -> {
            entries.accept(AtramentumItems.INKLING_SPAWN_EGG);
//            entries.accept(AtramentumItems.INKOLOGER_SPAWN_EGG);
        });
    }
}
