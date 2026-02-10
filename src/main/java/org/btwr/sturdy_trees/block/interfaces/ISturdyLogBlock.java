package org.btwr.sturdy_trees.block.interfaces;

import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

public interface ISturdyLogBlock {

    /** The maximum variation amount that a log/stump block can have **/
    default int getMaxVariation() {
        return 3;
    }

    boolean isStump(BlockState state, BlockView world, BlockPos pos);

    default float calcVariableBlockBreakingDelta(BlockState state, PlayerEntity player, BlockView world, BlockPos pos, float delta) {
        if (this.isStump(state, world, pos)) {
            delta /= 3f; // harder to break
        }

        return delta;
    }
}
