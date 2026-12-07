package io.github.ciph3rj.atramentum.content;

import io.github.ciph3rj.atramentum.Atramentum;
import io.github.ciph3rj.atramentum.fluid.*;
import net.enderboy500.enderlib.registry.template.EBlockRegistry;
import net.minecraft.world.level.material.FlowingFluid;

public interface AtramentumFluids {
    EBlockRegistry registry = new EBlockRegistry(Atramentum.MOD_ID);
    
    FlowingFluid INK = registry.registerFluid("ink", new InkFluid.Source());
    FlowingFluid FLOWING_INK = registry.registerFluid("flowing_ink", new InkFluid.Flowing());
    FlowingFluid GLOW_INK = registry.registerFluid("glow_ink", new GlowInkFluid.Source());
    FlowingFluid GLOW_FLOWING_INK = registry.registerFluid("glow_flowing_ink", new GlowInkFluid.Flowing());
    FlowingFluid WHITE_INK = registry.registerFluid("white_ink", new WhiteInkFluid.Source());
    FlowingFluid WHITE_FLOWING_INK = registry.registerFluid("white_flowing_ink", new WhiteInkFluid.Flowing());
    FlowingFluid LIGHT_GRAY_INK = registry.registerFluid("light_gray_ink", new LightGrayInkFluid.Source());
    FlowingFluid LIGHT_GRAY_FLOWING_INK = registry.registerFluid("light_gray_flowing_ink", new LightGrayInkFluid.Flowing());
    FlowingFluid GRAY_INK = registry.registerFluid("gray_ink", new GrayInkFluid.Source());
    FlowingFluid GRAY_FLOWING_INK = registry.registerFluid("gray_flowing_ink", new GrayInkFluid.Flowing());
    FlowingFluid BROWN_INK = registry.registerFluid("brown_ink", new BrownInkFluid.Source());
    FlowingFluid BROWN_FLOWING_INK = registry.registerFluid("brown_flowing_ink", new BrownInkFluid.Flowing());
    FlowingFluid RED_INK = registry.registerFluid("red_ink", new RedInkFluid.Source());
    FlowingFluid RED_FLOWING_INK = registry.registerFluid("red_flowing_ink", new RedInkFluid.Flowing());
    FlowingFluid ORANGE_INK = registry.registerFluid("orange_ink", new OrangeInkFluid.Source());
    FlowingFluid ORANGE_FLOWING_INK = registry.registerFluid("orange_flowing_ink", new OrangeInkFluid.Flowing());
    FlowingFluid YELLOW_INK = registry.registerFluid("yellow_ink", new YellowInkFluid.Source());
    FlowingFluid YELLOW_FLOWING_INK = registry.registerFluid("yellow_flowing_ink", new YellowInkFluid.Flowing());
    FlowingFluid LIME_INK = registry.registerFluid("lime_ink", new LimeInkFluid.Source());
    FlowingFluid LIME_FLOWING_INK = registry.registerFluid("lime_flowing_ink", new LimeInkFluid.Flowing());
    FlowingFluid GREEN_INK = registry.registerFluid("green_ink", new GreenInkFluid.Source());
    FlowingFluid GREEN_FLOWING_INK = registry.registerFluid("green_flowing_ink", new GreenInkFluid.Flowing());
    FlowingFluid CYAN_INK = registry.registerFluid("cyan_ink", new CyanInkFluid.Source());
    FlowingFluid CYAN_FLOWING_INK = registry.registerFluid("cyan_flowing_ink", new CyanInkFluid.Flowing());
    FlowingFluid LIGHT_BLUE_INK = registry.registerFluid("light_blue_ink", new LightBlueInkFluid.Source());
    FlowingFluid LIGHT_BLUE_FLOWING_INK = registry.registerFluid("light_blue_flowing_ink", new LightBlueInkFluid.Flowing());
    FlowingFluid BLUE_INK = registry.registerFluid("blue_ink", new BlueInkFluid.Source());
    FlowingFluid BLUE_FLOWING_INK = registry.registerFluid("blue_flowing_ink", new BlueInkFluid.Flowing());
    FlowingFluid PURPLE_INK = registry.registerFluid("purple_ink", new PurpleInkFluid.Source());
    FlowingFluid PURPLE_FLOWING_INK = registry.registerFluid("purple_flowing_ink", new PurpleInkFluid.Flowing());
    FlowingFluid MAGENTA_INK = registry.registerFluid("magenta_ink", new MagentaInkFluid.Source());
    FlowingFluid MAGENTA_FLOWING_INK = registry.registerFluid("magenta_flowing_ink", new MagentaInkFluid.Flowing());
    FlowingFluid PINK_INK = registry.registerFluid("pink_ink", new PinkInkFluid.Source());
    FlowingFluid PINK_FLOWING_INK = registry.registerFluid("pink_flowing_ink", new PinkInkFluid.Flowing());

    static void init() {}
}
