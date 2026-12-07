package io.github.ciph3rj.atramentum.block.head;

import io.github.ciph3rj.atramentum.content.AtramentumEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;

public class InklingHeadBlockEntity extends BlockEntity {
    private @Nullable ResolvableProfile owner;
    private @Nullable Identifier noteBlockSound;
    private @Nullable Component customName;

    public InklingHeadBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(AtramentumEntities.INKLING_HEAD_BE, blockPos, blockState);
    }

    protected void saveAdditional(ValueOutput valueOutput) {
        super.saveAdditional(valueOutput);
        valueOutput.storeNullable("profile", ResolvableProfile.CODEC, this.owner);
        valueOutput.storeNullable("note_block_sound", Identifier.CODEC, this.noteBlockSound);
        valueOutput.storeNullable("custom_name", ComponentSerialization.CODEC, this.customName);
    }

    protected void loadAdditional(ValueInput valueInput) {
        super.loadAdditional(valueInput);
        this.owner = valueInput.read("profile", ResolvableProfile.CODEC).orElse(null);
        this.noteBlockSound = valueInput.read("note_block_sound", Identifier.CODEC).orElse(null);
        this.customName = parseCustomNameSafe(valueInput, "custom_name");
    }
    public @Nullable ResolvableProfile getOwnerProfile() {
        return this.owner;
    }

    public @Nullable Identifier getNoteBlockSound() {
        return this.noteBlockSound;
    }

    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    public CompoundTag getUpdateTag(HolderLookup.Provider provider) {
        return this.saveCustomOnly(provider);
    }

    protected void applyImplicitComponents(DataComponentGetter dataComponentGetter) {
        super.applyImplicitComponents(dataComponentGetter);
        this.owner = dataComponentGetter.get(DataComponents.PROFILE);
        this.noteBlockSound = dataComponentGetter.get(DataComponents.NOTE_BLOCK_SOUND);
        this.customName = dataComponentGetter.get(DataComponents.CUSTOM_NAME);
    }

    protected void collectImplicitComponents(DataComponentMap.Builder builder) {
        super.collectImplicitComponents(builder);
        builder.set(DataComponents.PROFILE, this.owner);
        builder.set(DataComponents.NOTE_BLOCK_SOUND, this.noteBlockSound);
        builder.set(DataComponents.CUSTOM_NAME, this.customName);
    }

    public void removeComponentsFromTag(ValueOutput valueOutput) {
        super.removeComponentsFromTag(valueOutput);
        valueOutput.discard("profile");
        valueOutput.discard("note_block_sound");
        valueOutput.discard("custom_name");
    }
}
