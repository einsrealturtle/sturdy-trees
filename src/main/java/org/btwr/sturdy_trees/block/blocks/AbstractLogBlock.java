package org.btwr.sturdy_trees.block.blocks;

import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import org.btwr.sturdy_trees.block.interfaces.ISturdyLogBlock;
import org.jetbrains.annotations.Nullable;

public abstract class AbstractLogBlock extends PillarBlock implements ISturdyLogBlock {

    public static final IntProperty VARIATION = IntProperty.of("variation", 0, 3);
    public static final BooleanProperty IS_STUMP = BooleanProperty.of("is_stump");
    // Charring functionality not implemented yet, so we exclude mentions in code for now
    public static final BooleanProperty CHARRED = BooleanProperty.of("charred");

    public AbstractLogBlock(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(this.getStateManager().getDefaultState()
                .with(VARIATION, 0)
                .with(IS_STUMP, false)
                //.with(CHARRED, false)
        );
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        super.appendProperties(builder);
        builder.add(VARIATION, IS_STUMP /**, CHARRED**/);
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        int var = state.get(VARIATION);
        Direction.Axis axis = state.get(Properties.AXIS);

        double offset = (this.getOutlineOffset() + var) / 16.0;
        double to = 1.0 - offset;

        VoxelShape shape = VoxelShapes.cuboid(offset, 0.0, offset, to, 1.0, to);

        return switch (axis) {
            case X -> rotateYtoX(shape);
            case Z -> rotateYtoZ(shape);
            default -> shape;
        };
    }

    /**
     * Sets the amount to offset the outline shape by
     **/
    protected abstract int getOutlineOffset();

    protected static VoxelShape rotateYtoX(VoxelShape shape) {
        VoxelShape[] buffer = new VoxelShape[]{VoxelShapes.empty()};
        shape.forEachBox((minX, minY, minZ, maxX, maxY, maxZ) -> {
            // Swap Y and X
            buffer[0] = VoxelShapes.union(buffer[0],
                    VoxelShapes.cuboid(minY, minX, minZ, maxY, maxX, maxZ));
        });
        return buffer[0];
    }

    protected static VoxelShape rotateYtoZ(VoxelShape shape) {
        VoxelShape[] buffer = new VoxelShape[]{VoxelShapes.empty()};
        shape.forEachBox((minX, minY, minZ, maxX, maxY, maxZ) -> {
            // Swap Y and Z
            buffer[0] = VoxelShapes.union(buffer[0],
                    VoxelShapes.cuboid(minX, minZ, minY, maxX, maxZ, maxY));
        });
        return buffer[0];
    }

    @Override
    public void afterBreak(World world, PlayerEntity player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack tool) {
        this.convertBlock(world, pos, state, player);
        super.afterBreak(world, player, pos, state, blockEntity, tool);
    }

    @Override
    protected float calcBlockBreakingDelta(BlockState state, PlayerEntity player, BlockView world, BlockPos pos) {
        float currentDelta = super.calcBlockBreakingDelta(state, player, world, pos);
        return calcVariableBlockBreakingDelta(state, player, world, pos, currentDelta);
    }

    @Override
    public boolean isStump(BlockState state, BlockView world, BlockPos pos) {
        return state.get(IS_STUMP);
    }

    protected void convertBlock(World world, BlockPos pos, BlockState state, PlayerEntity player) {}

}