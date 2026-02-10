package org.btwr.sturdy_trees.block.blocks;

import net.minecraft.block.BlockState;
import net.minecraft.block.CraftingTableBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import org.btwr.sturdy_trees.block.interfaces.ISturdyLogBlock;

public class StumpCraftingTableBlock extends CraftingTableBlock implements ISturdyLogBlock {

    public StumpCraftingTableBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected float calcBlockBreakingDelta(BlockState state, PlayerEntity player, BlockView world, BlockPos pos) {
        float currentDelta = super.calcBlockBreakingDelta(state, player, world, pos);
        return this.calcVariableBlockBreakingDelta(state, player, world, pos, currentDelta);
    }

    @Override
    public boolean isStump(BlockState state, BlockView world, BlockPos pos) {
        return true;
    }
}
