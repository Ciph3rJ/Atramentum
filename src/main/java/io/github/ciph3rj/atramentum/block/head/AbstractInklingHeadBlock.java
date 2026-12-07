package io.github.ciph3rj.atramentum.block.head;

import com.mojang.serialization.MapCodec;
import io.github.ciph3rj.atramentum.client.particle.DyedInkFootstepParticleOptions;
import io.github.ciph3rj.atramentum.content.AtramentumEntities;
import io.github.ciph3rj.atramentum.entity.Inkling;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SkullBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public abstract class AbstractInklingHeadBlock extends BaseEntityBlock {
    private final SkullBlock.Type type;

    public AbstractInklingHeadBlock(SkullBlock.Type type, Properties properties) {
        super(properties);
        this.type = type;
    }

    public void spawnRadialBurst(Level level, Vec3 center, int count, double speed) {
        RandomSource rand = level.random;
        for (int i = 0; i < count; i++) {
            double theta = rand.nextDouble() * 2 * Math.PI;
            double phi   = Math.acos(2 * rand.nextDouble() - 1);

            double vx = Math.sin(phi) * Math.cos(theta) * speed;
            double vy = Math.sin(phi) * Math.sin(theta) * speed;
            double vz = Math.cos(phi) * speed;

            level.addParticle(new DyedInkFootstepParticleOptions(DyeColor.BLACK.getTextureDiffuseColor(), 1),false, false, center.x, center.y, center.z, vx, vy, vz);
        }
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
        if (itemStack.is(Items.FLINT_AND_STEEL)) {
            spawnRadialBurst(level, blockPos.getBottomCenter(), 10, 0.02f);
            rise(level, player, blockPos);
            return InteractionResult.SUCCESS;
        }

        return super.useItemOn(itemStack, blockState, level, blockPos, player, interactionHand, blockHitResult);
    }

    public void rise(Level level, LivingEntity livingEntity, BlockPos blockPos) {
        if (level instanceof ServerLevel serverLevel) {
            Inkling inkling = AtramentumEntities.INKLING.spawn(serverLevel, blockPos, EntitySpawnReason.TRIGGERED);
            inkling.setOwner(livingEntity);
            serverLevel.addFreshEntity(inkling);
        }
        level.setBlockAndUpdate(blockPos, Blocks.AIR.defaultBlockState());
    }

    protected abstract MapCodec<? extends AbstractInklingHeadBlock> codec();

    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new InklingHeadBlockEntity(blockPos, blockState);
    }

    public SkullBlock.Type getType() {
        return this.type;
    }

    protected boolean isPathfindable(BlockState blockState, PathComputationType pathComputationType) {
        return false;
    }
}
