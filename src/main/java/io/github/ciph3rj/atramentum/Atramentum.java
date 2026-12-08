package io.github.ciph3rj.atramentum;

import io.github.ciph3rj.atramentum.block.BrittleInkBlock;
import io.github.ciph3rj.atramentum.client.InkFogEnvironment;
import io.github.ciph3rj.atramentum.content.*;
import io.github.ciph3rj.atramentum.entity.Inkling;
import io.github.ciph3rj.atramentum.entity.Inkologer;
import io.github.ciph3rj.atramentum.util.AtramentumTags;
import io.github.ciph3rj.atramentum.util.cauldron.AtramentumCauldronInteraction;
import io.github.ciph3rj.atramentum.util.cauldron.ColorDyingUtil;
import io.github.ciph3rj.atramentum.util.inkplayereffects.InkPlayerEffectRegistry;
import net.enderboy500.enderlib.events.DisablePlayerKeyInputEvent;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.client.renderer.fog.environment.AtmosphericFogEnvironment;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.core.dispenser.DispenseItemBehavior;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.DispensibleContainerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Atramentum implements ModInitializer {
	public static final String MOD_ID = "atramentum";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	DispenseItemBehavior bucketDispenseItemBehavior = new DefaultDispenseItemBehavior() {
		private final DefaultDispenseItemBehavior defaultDispenseItemBehavior = new DefaultDispenseItemBehavior();

		public ItemStack execute(BlockSource blockSource, ItemStack itemStack) {
			DispensibleContainerItem dispensibleContainerItem = (DispensibleContainerItem)itemStack.getItem();
			BlockPos blockPos = blockSource.pos().relative(blockSource.state().getValue(DispenserBlock.FACING));
			Level level = blockSource.level();
			if (dispensibleContainerItem.emptyContents(null, level, blockPos, null)) {
				dispensibleContainerItem.checkExtraContent(null, level, itemStack, blockPos);
				return this.consumeWithRemainder(blockSource, itemStack, new ItemStack(Items.BUCKET));
			} else {
				return this.defaultDispenseItemBehavior.dispense(blockSource, itemStack);
			}
		}
	};

	public static final BooleanProperty DRIED = BooleanProperty.create("dried");

	// 1.1 Plans
	// TODO: Fix ink effect not saving and/or loading after leaving world
	// TODO: Add Ink Bottles
	// TODO: Ink Colored Hierarchy
	// TODO: Advancements
	// TODO: Mortar Compatibility

	@Override
	public void onInitialize() {
		LOGGER.info("Initializing Atramentum");

		var atmospheric = FogRenderer.FOG_ENVIRONMENTS.stream().filter(i -> i instanceof AtmosphericFogEnvironment).toList();
		if (Minecraft.getInstance().player != null && Minecraft.getInstance().player.level().getFluidState(BlockPos.containing(Minecraft.getInstance().player.getEyePosition())).is(AtramentumTags.FluidTags.INK)) {
			FogRenderer.FOG_ENVIRONMENTS.add(new InkFogEnvironment());
		} else if (Minecraft.getInstance().player != null && Minecraft.getInstance().player.level().getBlockState(Minecraft.getInstance().player.blockPosition()).getBlock() instanceof BrittleInkBlock) {
			FogRenderer.FOG_ENVIRONMENTS.add(new InkFogEnvironment());
		} else {
			FogRenderer.FOG_ENVIRONMENTS.add(FogRenderer.FOG_ENVIRONMENTS.indexOf(atmospheric.getLast()), new InkFogEnvironment());
		}

		AtramentumBlocks.init();
		AtramentumCauldronInteraction.registerBehavior();
		AtramentumFluids.init();

		AtramentumItems.init();

		AtramentumEntities.init();

		AtramentumUnvariedRegistries.init();

		InkPlayerEffectRegistry.loadAtramentumInkEffects();
		ColorDyingUtil.load();

		AtramentumTags.BlockTags.init();
		AtramentumTags.ItemTags.init();
		AtramentumTags.EntityTypeTags.init();
		AtramentumTags.FluidTags.init();

		//////////////////////////

		FabricDefaultAttributeRegistry.register(AtramentumEntities.INKLING, Inkling.createAttributes());
//		FabricDefaultAttributeRegistry.register(AtramentumEntities.INKOLOGER, Inkologer.createAttributes());
		FabricDefaultAttributeRegistry.register(AtramentumEntities.INK_BLOB, AttributeSupplier.builder().add(Attributes.MAX_HEALTH, 1)
				.add(Attributes.FOLLOW_RANGE, 0).add(Attributes.WAYPOINT_TRANSMIT_RANGE, 0).add(Attributes.STEP_HEIGHT, 0).add(Attributes.MOVEMENT_EFFICIENCY, 0)
				.add(Attributes.GRAVITY, 0).add(Attributes.SCALE, 1).add(Attributes.ARMOR, 0).add(Attributes.ARMOR_TOUGHNESS, 0).add(Attributes.CAMERA_DISTANCE)
				.add(Attributes.MAX_ABSORPTION, 0).add(Attributes.KNOCKBACK_RESISTANCE).add(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE).build());

		//////////////////////////

		DispenserBlock.registerBehavior(AtramentumItems.INK_BUCKET, bucketDispenseItemBehavior);
		DispenserBlock.registerBehavior(AtramentumItems.GLOW_INK_BUCKET, bucketDispenseItemBehavior);
		DispenserBlock.registerBehavior(AtramentumItems.WHITE_INK_BUCKET, bucketDispenseItemBehavior);
		DispenserBlock.registerBehavior(AtramentumItems.LIGHT_GRAY_INK_BUCKET, bucketDispenseItemBehavior);
		DispenserBlock.registerBehavior(AtramentumItems.GRAY_INK_BUCKET, bucketDispenseItemBehavior);
		DispenserBlock.registerBehavior(AtramentumItems.BROWN_INK_BUCKET, bucketDispenseItemBehavior);
		DispenserBlock.registerBehavior(AtramentumItems.RED_INK_BUCKET, bucketDispenseItemBehavior);
		DispenserBlock.registerBehavior(AtramentumItems.ORANGE_INK_BUCKET, bucketDispenseItemBehavior);
		DispenserBlock.registerBehavior(AtramentumItems.YELLOW_INK_BUCKET, bucketDispenseItemBehavior);
		DispenserBlock.registerBehavior(AtramentumItems.LIME_INK_BUCKET, bucketDispenseItemBehavior);
		DispenserBlock.registerBehavior(AtramentumItems.GREEN_INK_BUCKET, bucketDispenseItemBehavior);
		DispenserBlock.registerBehavior(AtramentumItems.CYAN_INK_BUCKET, bucketDispenseItemBehavior);
		DispenserBlock.registerBehavior(AtramentumItems.LIGHT_BLUE_INK_BUCKET, bucketDispenseItemBehavior);
		DispenserBlock.registerBehavior(AtramentumItems.BLUE_INK_BUCKET, bucketDispenseItemBehavior);
		DispenserBlock.registerBehavior(AtramentumItems.PURPLE_INK_BUCKET, bucketDispenseItemBehavior);
		DispenserBlock.registerBehavior(AtramentumItems.MAGENTA_INK_BUCKET, bucketDispenseItemBehavior);
		DispenserBlock.registerBehavior(AtramentumItems.PINK_INK_BUCKET, bucketDispenseItemBehavior);

		//////////////////////////

		DisablePlayerKeyInputEvent.MOVEMENT_KEYS.register(livingEntity -> {
            return livingEntity.getVehicle() != null && livingEntity.getVehicle().getType() == AtramentumEntities.INK_BLOB;
        });

		LOGGER.info("Finished Initializing Atramentum");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
