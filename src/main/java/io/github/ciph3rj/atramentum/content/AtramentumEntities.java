package io.github.ciph3rj.atramentum.content;

import io.github.ciph3rj.atramentum.Atramentum;
import io.github.ciph3rj.atramentum.block.head.InklingHeadBlockEntity;
import io.github.ciph3rj.atramentum.entity.InkBlast;
import io.github.ciph3rj.atramentum.entity.InkBlob;
import io.github.ciph3rj.atramentum.entity.Inkling;
import net.enderboy500.enderlib.registry.template.EEntityRegistry;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.block.entity.BlockEntityType;

public interface AtramentumEntities {
    EEntityRegistry registry = new EEntityRegistry(Atramentum.MOD_ID);

    EntityType<Inkling> INKLING = registry.registerEntity("inkling", EntityType.Builder.of(Inkling::new, MobCategory.MISC).sized(0.675f, 1.25f), false);
    BlockEntityType<InklingHeadBlockEntity> INKLING_HEAD_BE = registry.registerBlockEntity("inkling_head_be", InklingHeadBlockEntity::new, AtramentumBlocks.INKLING_HEAD, AtramentumBlocks.INKLING_WALL_HEAD);

//    EntityType<Inkologer> INKOLOGER = registry.registerEntity("inkologer", EntityType.Builder.of(Inkologer::new, MobCategory.MONSTER).sized(0.65f, 2), false);
    EntityType<InkBlob> INK_BLOB = registry.registerEntity("ink_blob", EntityType.Builder.of(InkBlob::new, MobCategory.MISC).sized(1, 1).passengerAttachments(0.7f), false);
    EntityType<InkBlast> INK_BLAST = registry.registerEntity("ink_blast", EntityType.Builder.of(InkBlast::new, MobCategory.MISC).sized(0.5f, 0.5f), false);

    static void init() {}
}
