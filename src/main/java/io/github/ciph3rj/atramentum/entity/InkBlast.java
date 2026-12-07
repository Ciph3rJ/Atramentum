package io.github.ciph3rj.atramentum.entity;

import io.github.ciph3rj.atramentum.content.AtramentumBlocks;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

public class InkBlast extends AbstractArrow {
    public int life;

    public InkBlast(EntityType<? extends AbstractArrow> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public void tick() {
        super.tick();
        if (life > 100) this.discard();
        life++;

        this.setNoGravity(true);
    }

    @Override
    protected void onHitBlock(BlockHitResult blockHitResult) {
        this.discard();
    }

    @Override
    protected void onHitEntity(EntityHitResult entityHitResult) {
        super.onHitEntity(entityHitResult);
        if (entityHitResult.getEntity() instanceof Player player && player.isCreative() || entityHitResult.getEntity() instanceof Projectile) this.discard();
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return AtramentumBlocks.DRIED_INK_FAMILY.driedInk().asItem().getDefaultInstance();
    }
}
