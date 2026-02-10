package org.btwr.sturdy_trees.block.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.PillarBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.btwr.sturdy_trees.block.interfaces.ISturdyLogBlock;
import org.btwr.sturdy_trees.tag.SturdyTreesTags;

/** Main implementation block that gets set when a vanilla log is broken partially
 * <p>This block is already one layer thinner than the full log block.</p>
 * **/
public class LogStrippedBlock extends AbstractLogBlock implements ISturdyLogBlock {

    private Block chewedVariant;

    public LogStrippedBlock(Settings settings, Block chewedVariant) {
        super(settings);
        this.chewedVariant = chewedVariant;
    }

    @Override
    protected int getOutlineOffset() {
        return 1;
    }

    protected void convertBlock(World world, BlockPos pos, BlockState state, PlayerEntity player) {
        // If this block is a stump
        if (this.isStump(state, world, pos)) {
            if (player.getMainHandStack().isIn(SturdyTreesTags.Items.STUMP_EFFECTIVE)) {
                if (!world.isClient) {
                    // TODO: Replace with another sound like it's in BTW
                    world.playSound(null, pos, SoundEvents.ENTITY_ZOMBIE_BREAK_WOODEN_DOOR, SoundCategory.BLOCKS,
                            0.1F, 1.25F + (player.getWorld().random.nextFloat() * 0.25F)
                    );
                }

                // Convert this block into a work stump
                world.setBlockState(pos, new StumpBlock(Settings.copy(this)).getDefaultState());
            }
            else {
                // Convert stump to chewed variant
                if (!world.isClient) {
                    world.playSound(null, pos, SoundEvents.ENTITY_ZOMBIE_BREAK_WOODEN_DOOR, SoundCategory.BLOCKS, 0.1F,
                            1.25F + (player.getWorld().random.nextFloat() * 0.25F));
                }

                world.setBlockState(pos, chewedVariant.getDefaultState().with(IS_STUMP, true));
            }
        }
        else {
            // Normal log conversion
            if (!world.isClient) {
                world.playSound(null, pos, SoundEvents.ENTITY_ZOMBIE_BREAK_WOODEN_DOOR, SoundCategory.BLOCKS, 0.1F,
                        1.25F + (player.getWorld().random.nextFloat() * 0.25F));
            }

            world.setBlockState(pos, chewedVariant.getDefaultState().with(PillarBlock.AXIS, state.get(PillarBlock.AXIS)));
        }
    }

}