package io.github.ciph3rj.atramentum.block;

import io.github.ciph3rj.atramentum.content.AtramentumUnvariedRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public class BrittleInkBlock extends Block {
    public static final IntegerProperty DECAY_PHASE = AtramentumUnvariedRegistries.DECAY_PHASE;

    public BrittleInkBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(DECAY_PHASE);
        super.createBlockStateDefinition(builder);
    }

    @Override
    protected void onPlace(BlockState blockState, Level level, BlockPos blockPos, BlockState blockState2, boolean bl) {
        level.scheduleTick(blockPos, this, 60);
        super.onPlace(blockState, level, blockPos, blockState2, bl);
    }

    @Override
    protected void tick(BlockState blockState, ServerLevel serverLevel, BlockPos blockPos, RandomSource randomSource) {
        if (blockState.getValue(DECAY_PHASE) == 0) {
            serverLevel.setBlockAndUpdate(blockPos, blockState.setValue(DECAY_PHASE, 1));
            serverLevel.scheduleTick(blockPos, this, 80);
        } else if (blockState.getValue(DECAY_PHASE) == 1) {
            serverLevel.setBlockAndUpdate(blockPos, blockState.setValue(DECAY_PHASE, 2));
            serverLevel.scheduleTick(blockPos, this, 60);
        } else {
            serverLevel.destroyBlock(blockPos, false);
        }
        super.tick(blockState, serverLevel, blockPos, randomSource);
    }
}
