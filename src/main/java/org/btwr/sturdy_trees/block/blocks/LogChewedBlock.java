package org.btwr.sturdy_trees.block.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

import static org.btwr.sturdy_trees.block.blocks.LogSpikeBlock.FACING;

public class LogChewedBlock extends AbstractLogBlock {

    Block spikeVariant;

    private boolean tempPosNarrow = false;
    private boolean tempNegNarrow = false;

    public LogChewedBlock(Settings settings, Block spikeVariant) {
        super(settings);
        this.spikeVariant = spikeVariant;
    }

    @Override
    protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, BlockPos sourcePos, boolean notify) {
        this.checkForReplaceWithSpike(world, pos, state);
    }

    @Override
    protected int getOutlineOffset() {
        return 2;
    }

    @Override
    protected void convertBlock(World world, BlockPos pos, BlockState state, PlayerEntity player) {
        int variation = state.get(VARIATION);

        if (variation < this.getMaxVariation()) {
            variation++;

            this.setVariation(world, pos, state, variation);

            if (!world.isClient) {
                if (variation == 0 || variation == this.getMaxVariation()) {
                    // TODO: Replace with the tool break based sound like BTW CE does
                    world.playSound(null, pos, SoundEvents.ENTITY_ZOMBIE_BREAK_WOODEN_DOOR, SoundCategory.BLOCKS, 0.1F,
                            1.25F + (player.getWorld().random.nextFloat() * 0.25F));

                }
                else {
                    world.playSound(null, pos, SoundEvents.ENTITY_ZOMBIE_BREAK_WOODEN_DOOR, SoundCategory.BLOCKS, 0.1F,
                            1.25F + (player.getWorld().random.nextFloat() * 0.25F));
                }

            }
        }
        else if (!world.isClient) {
            world.playSound(null, pos, SoundEvents.ENTITY_ZOMBIE_BREAK_WOODEN_DOOR, SoundCategory.BLOCKS, 0.1F,
                    1.25F + (player.getWorld().random.nextFloat() * 0.25F));

        }
    }

    public void setVariation(World world, BlockPos pos, BlockState state, int variation) {
        int clampedLevel = MathHelper.clamp(variation, 0 ,3);

        if (!checkForReplaceWithSpike(world, pos, state)) {
            world.setBlockState(pos, state.with(VARIATION, clampedLevel));
        }
    }

    private boolean checkForReplaceWithSpike(World world, BlockPos pos, BlockState state) {
        if (state.get(VARIATION) == 3 && !isStump(state, world, pos)) {
            Direction facing = setConnectionFlagsForBlock(world, pos, state);

            // if the narrow/connection logic indicates we should place a spike
            if (tempPosNarrow != tempNegNarrow) {
                BlockPos targetPos = pos.offset(facing);

                BlockState targetState = world.getBlockState(targetPos);
                Block targetBlock = targetState.getBlock();

                if (targetBlock != this || state.get(AXIS) != targetState.get(AXIS)) {
                    // replace with spike block
                    world.setBlockState(pos, this.spikeVariant.getDefaultState().with(FACING, facing), 3);
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * Determines which Direction a log should “point” for connections (e.g., spike placement)
     * and updates tempPosNarrow / tempNegNarrow flags based on neighboring blocks.
     */
    private Direction setConnectionFlagsForBlock(BlockView world, BlockPos pos, BlockState state) {
        Direction facing = Direction.UP; // default

        Direction.Axis orientation = world.getBlockState(pos).get(AXIS);
        if (orientation.ordinal() == 1) facing = Direction.EAST;
        else if (orientation.ordinal() == 2) facing = Direction.SOUTH;

        tempPosNarrow = true;
        tempNegNarrow = true;

        // positive side check
        BlockPos posPos = pos.offset(facing);
        if (doesTargetBlockConnectToFacing(orientation, world, posPos, facing.getOpposite())) {
            tempPosNarrow = false;
        }

        // negative side check
        BlockPos posNeg = pos.offset(facing.getOpposite());
        if (isStump(state, world, pos) || doesTargetBlockConnectToFacing(orientation, world, posNeg, facing)) {
            tempNegNarrow = false;
        }

        // adjust facing if only negative side is connected
        if (!tempPosNarrow && tempNegNarrow) {
            facing = facing.getOpposite();
            tempPosNarrow = true;
            tempNegNarrow = false;
        }

        return facing;
    }

    public boolean doesTargetBlockConnectToFacing(Direction.Axis axis, BlockView world, BlockPos pos, Direction facing) {
        BlockState state = world.getBlockState(pos);
        Block block = state.getBlock();

        return switch (block) {
            case LogChewedBlock l -> state.get(LogChewedBlock.VARIATION) == 0 && state.get(AXIS) == axis;
            case LogSpikeBlock l -> state.get(LogSpikeBlock.FACING) == facing.getOpposite();
            default -> state.isIn(BlockTags.LOGS);
        };
    }


    @Override
    public int getMaxVariation() {
        return 2;
    }
}