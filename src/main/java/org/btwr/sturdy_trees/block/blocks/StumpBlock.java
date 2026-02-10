package org.btwr.sturdy_trees.block.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.btwr.sturdy_trees.block.SturdyTreesBlocks;
import org.btwr.sturdy_trees.tag.SturdyTreesTags;

import java.util.Map;

public class StumpBlock extends AbstractLogBlock {

    private static Map<Block, Block> FINISH_MAP;

    public StumpBlock(Settings settings) {
        super(settings);
        this.setDefaultState(getStateManager().getDefaultState().with(IS_STUMP, true));
    }

    private static Map<Block, Block> getFinishMap() {
        if (FINISH_MAP == null) {
            FINISH_MAP = Map.of(
                    SturdyTreesBlocks.STUMP_OAK,      SturdyTreesBlocks.STUMP_OAK_CRAFTING,
                    SturdyTreesBlocks.STUMP_BIRCH,    SturdyTreesBlocks.STUMP_BIRCH_CRAFTING,
                    SturdyTreesBlocks.STUMP_ACACIA,   SturdyTreesBlocks.STUMP_ACACIA_CRAFTING,
                    SturdyTreesBlocks.STUMP_JUNGLE,   SturdyTreesBlocks.STUMP_JUNGLE_CRAFTING,
                    SturdyTreesBlocks.STUMP_SPRUCE,   SturdyTreesBlocks.STUMP_SPRUCE_CRAFTING,
                    SturdyTreesBlocks.STUMP_DARK_OAK, SturdyTreesBlocks.STUMP_DARK_OAK_CRAFTING,
                    SturdyTreesBlocks.STUMP_MANGROVE, SturdyTreesBlocks.STUMP_MANGROVE_CRAFTING,
                    SturdyTreesBlocks.STUMP_CHERRY,   SturdyTreesBlocks.STUMP_CHERRY_CRAFTING
            );
        }

        return FINISH_MAP;
    }

    @Override
    protected int getOutlineOffset() {
        return 1;
    }

    @Override
    protected void convertBlock(World world, BlockPos pos, BlockState state, PlayerEntity player) {
        ItemStack held = player.getMainHandStack();

        if (!isValidTool(held)) {
            return;
        }

        Block next = getFinishMap().get(state.getBlock());

        if (next != null) {
            world.setBlockState(pos, next.getDefaultState());

            world.playSound(null, pos,
                    SoundEvents.ENTITY_ZOMBIE_BREAK_WOODEN_DOOR,
                    SoundCategory.BLOCKS,
                    0.1F,
                    1.25F + (player.getWorld().random.nextFloat() * 0.25F)
            );
        }
    }

    private boolean isValidTool(ItemStack stack) {
        return stack.isIn(SturdyTreesTags.Items.STUMP_EFFECTIVE);
    }

    @Override
    public int getMaxVariation() {
        return 1;
    }
}
