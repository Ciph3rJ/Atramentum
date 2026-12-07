package io.github.ciph3rj.atramentum.block.head;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SkullBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.RotationSegment;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class InklingHeadBlock extends AbstractInklingHeadBlock {
    public static final MapCodec<InklingHeadBlock> CODEC = RecordCodecBuilder.mapCodec((instance) -> instance.group(SkullBlock.Type.CODEC.fieldOf("kind").forGetter(AbstractInklingHeadBlock::getType), propertiesCodec()).apply(instance, InklingHeadBlock::new));
    public static final int MAX = RotationSegment.getMaxSegmentIndex();
    private static final int ROTATIONS = MAX + 1;
    public static final IntegerProperty ROTATION = BlockStateProperties.ROTATION_16;
    private static final VoxelShape SHAPE = Block.column(10, 0, 5);

    public InklingHeadBlock(SkullBlock.Type type, Properties properties) {
        super(type, properties);
        this.registerDefaultState(this.defaultBlockState().setValue(ROTATION, 0));
    }

    protected VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return SHAPE;
    }

    public BlockState getStateForPlacement(BlockPlaceContext blockPlaceContext) {
        return super.getStateForPlacement(blockPlaceContext).setValue(ROTATION, RotationSegment.convertToSegment(blockPlaceContext.getRotation()));
    }

    protected BlockState rotate(BlockState blockState, Rotation rotation) {
        return blockState.setValue(ROTATION, rotation.rotate(blockState.getValue(ROTATION), ROTATIONS));
    }

    protected BlockState mirror(BlockState blockState, Mirror mirror) {
        return blockState.setValue(ROTATION, mirror.mirror(blockState.getValue(ROTATION), ROTATIONS));
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(ROTATION);
    }

    @Override
    protected MapCodec<? extends AbstractInklingHeadBlock> codec() {
        return CODEC;
    }

    public static enum Types implements SkullBlock.Type {
        INKLING("inkling")
        ;

        private final String name;

        private Types(final String string2) {
            this.name = string2;
            TYPES.put(string2, this);
        }

        @Override
        public String getSerializedName() {
            return this.name;
        }
    }
}
