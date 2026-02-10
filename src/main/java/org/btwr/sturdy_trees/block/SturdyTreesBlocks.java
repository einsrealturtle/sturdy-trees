package org.btwr.sturdy_trees.block;

import org.btwr.sturdy_trees.SturdyTreesMod;
import net.minecraft.block.*;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import org.btwr.sturdy_trees.block.blocks.*;

public class SturdyTreesBlocks {

    /** STUMP BLOCKS **/

    public static final Block STUMP_OAK = registerBlockWithoutItem(
            "stump_oak", createStump(MapColor.OAK_TAN, BlockSoundGroup.WOOD)
    );
    public static final Block STUMP_SPRUCE = registerBlockWithoutItem(
            "stump_spruce", createStump(MapColor.OAK_TAN, BlockSoundGroup.WOOD)
    );
    public static final Block STUMP_BIRCH = registerBlockWithoutItem(
            "stump_birch", createStump(MapColor.OAK_TAN, BlockSoundGroup.WOOD)
    );
    public static final Block STUMP_JUNGLE = registerBlockWithoutItem(
            "stump_jungle", createStump(MapColor.OAK_TAN, BlockSoundGroup.WOOD)
    );
    public static final Block STUMP_ACACIA = registerBlockWithoutItem(
            "stump_acacia", createStump(MapColor.OAK_TAN, BlockSoundGroup.WOOD)
    );
    public static final Block STUMP_DARK_OAK = registerBlockWithoutItem(
            "stump_dark_oak", createStump(MapColor.OAK_TAN, BlockSoundGroup.WOOD)
    );
    public static final Block STUMP_MANGROVE = registerBlockWithoutItem(
            "stump_mangrove", createStump(MapColor.OAK_TAN, BlockSoundGroup.WOOD)
    );
    public static final Block STUMP_CHERRY = registerBlockWithoutItem(
            "stump_cherry", createStump(MapColor.OAK_TAN, BlockSoundGroup.CHERRY_WOOD)
    );

    public static final Block STUMP_OAK_CRAFTING = registerBlockWithoutItem(
            "stump_oak_crafting", createStumpCrafting(MapColor.OAK_TAN)
    );
    public static final Block STUMP_SPRUCE_CRAFTING = registerBlockWithoutItem(
            "stump_spruce_crafting", createStumpCrafting(MapColor.SPRUCE_BROWN)
    );
    public static final Block STUMP_BIRCH_CRAFTING = registerBlockWithoutItem(
            "stump_birch_crafting", createStumpCrafting(MapColor.PALE_YELLOW)
    );
    public static final Block STUMP_JUNGLE_CRAFTING = registerBlockWithoutItem(
            "stump_jungle_crafting", createStumpCrafting(MapColor.DIRT_BROWN)
    );
    public static final Block STUMP_ACACIA_CRAFTING = registerBlockWithoutItem(
            "stump_acacia_crafting", createStumpCrafting(MapColor.ORANGE)
    );
    public static final Block STUMP_DARK_OAK_CRAFTING = registerBlockWithoutItem(
            "stump_dark_oak_crafting", createStumpCrafting(MapColor.BROWN)
    );
    public static final Block STUMP_MANGROVE_CRAFTING = registerBlockWithoutItem(
            "stump_mangrove_crafting", createStumpCrafting(MapColor.RED)
    );
    public static final Block STUMP_CHERRY_CRAFTING = registerBlockWithoutItem(
            "stump_cherry_crafting", createStumpCrafting(MapColor.TERRACOTTA_WHITE)
    );

    /** LOG BLOCKS **/

    // Spike
    public static final Block LOG_OAK_SPIKE = registerBlockWithoutItem(
            "log_oak_spike", createSpike(MapColor.OAK_TAN, MapColor.SPRUCE_BROWN)
    );
    public static final Block LOG_SPRUCE_SPIKE = registerBlockWithoutItem(
            "log_spruce_spike", createSpike(MapColor.SPRUCE_BROWN, MapColor.BROWN)
    );
    public static final Block LOG_BIRCH_SPIKE = registerBlockWithoutItem(
            "log_birch_spike", createSpike(MapColor.PALE_YELLOW, MapColor.OFF_WHITE)
    );
    public static final Block LOG_JUNGLE_SPIKE = registerBlockWithoutItem(
            "log_jungle_spike", createSpike(MapColor.DIRT_BROWN, MapColor.SPRUCE_BROWN)
    );
    public static final Block LOG_ACACIA_SPIKE = registerBlockWithoutItem(
            "log_acacia_spike", createSpike(MapColor.ORANGE, MapColor.STONE_GRAY)
    );
    public static final Block LOG_DARK_OAK_SPIKE = registerBlockWithoutItem(
            "log_dark_oak_spike", createSpike(MapColor.BROWN, MapColor.BROWN)
    );
    public static final Block LOG_MANGROVE_SPIKE = registerBlockWithoutItem(
            "log_mangrove_spike", createSpike(MapColor.RED, MapColor.SPRUCE_BROWN)
    );
    public static final Block LOG_CHERRY_SPIKE = registerBlockWithoutItem(
            "log_cherry_spike", createSpike(
                    MapColor.TERRACOTTA_WHITE, MapColor.TERRACOTTA_GRAY, BlockSoundGroup.CHERRY_WOOD)
    );

    // Chewed
    public static final Block LOG_OAK_CHEWED = registerBlockWithoutItem(
            "log_oak_chewed", createChewed(MapColor.OAK_TAN, MapColor.SPRUCE_BROWN, LOG_OAK_SPIKE)
    );
    public static final Block LOG_SPRUCE_CHEWED = registerBlockWithoutItem(
            "log_spruce_chewed", createChewed(MapColor.SPRUCE_BROWN, MapColor.BROWN, LOG_SPRUCE_SPIKE)
    );
    public static final Block LOG_BIRCH_CHEWED = registerBlockWithoutItem(
            "log_birch_chewed", createChewed(MapColor.PALE_YELLOW, MapColor.OFF_WHITE, LOG_BIRCH_SPIKE)
    );
    public static final Block LOG_JUNGLE_CHEWED = registerBlockWithoutItem(
            "log_jungle_chewed", createChewed(MapColor.DIRT_BROWN, MapColor.SPRUCE_BROWN, LOG_JUNGLE_SPIKE)
    );
    public static final Block LOG_ACACIA_CHEWED = registerBlockWithoutItem(
            "log_acacia_chewed", createChewed(MapColor.ORANGE, MapColor.STONE_GRAY, LOG_ACACIA_SPIKE)
    );
    public static final Block LOG_DARK_OAK_CHEWED = registerBlockWithoutItem(
            "log_dark_oak_chewed", createChewed(MapColor.BROWN, MapColor.BROWN, LOG_DARK_OAK_SPIKE)
    );
    public static final Block LOG_MANGROVE_CHEWED = registerBlockWithoutItem(
            "log_mangrove_chewed", createChewed(MapColor.RED, MapColor.SPRUCE_BROWN, LOG_MANGROVE_SPIKE)
    );
    public static final Block LOG_CHERRY_CHEWED = registerBlockWithoutItem(
            "log_cherry_chewed", createChewed(
                    MapColor.TERRACOTTA_WHITE, MapColor.TERRACOTTA_GRAY, BlockSoundGroup.CHERRY_WOOD, LOG_CHERRY_SPIKE)
    );

    // Stripped
    public static final Block LOG_OAK_STRIPPED = registerBlockWithoutItem(
            "log_oak_stripped", createStripped(MapColor.OAK_TAN, MapColor.SPRUCE_BROWN, LOG_OAK_CHEWED)
    );
    public static final Block LOG_BIRCH_STRIPPED = registerBlockWithoutItem(
            "log_birch_stripped", createStripped(MapColor.SPRUCE_BROWN, MapColor.BROWN, LOG_BIRCH_CHEWED)
    );
    public static final Block LOG_SPRUCE_STRIPPED = registerBlockWithoutItem(
            "log_spruce_stripped", createStripped(MapColor.PALE_YELLOW, MapColor.OFF_WHITE, LOG_SPRUCE_CHEWED)
    );
    public static final Block LOG_JUNGLE_STRIPPED = registerBlockWithoutItem(
            "log_jungle_stripped", createStripped(MapColor.DIRT_BROWN, MapColor.SPRUCE_BROWN, LOG_JUNGLE_CHEWED)
    );
    public static final Block LOG_ACACIA_STRIPPED = registerBlockWithoutItem(
            "log_acacia_stripped", createStripped(MapColor.ORANGE, MapColor.STONE_GRAY, LOG_ACACIA_CHEWED)
    );
    public static final Block LOG_DARK_OAK_STRIPPED = registerBlockWithoutItem(
            "log_dark_oak_stripped", createStripped(MapColor.BROWN, MapColor.BROWN, LOG_DARK_OAK_CHEWED)
    );
    public static final Block LOG_MANGROVE_STRIPPED = registerBlockWithoutItem(
            "log_mangrove_stripped", createStripped(MapColor.RED, MapColor.SPRUCE_BROWN, LOG_MANGROVE_CHEWED)
    );
    public static final Block LOG_CHERRY_STRIPPED = registerBlockWithoutItem(
            "log_cherry_stripped", createStripped(
                    MapColor.TERRACOTTA_WHITE, MapColor.TERRACOTTA_GRAY, BlockSoundGroup.CHERRY_WOOD, LOG_CHERRY_CHEWED)
    );

    public static StumpBlock createStump(MapColor mapColor, BlockSoundGroup soundGroup) {
        return new StumpBlock(AbstractBlock.Settings.create().strength(50f,2f).sounds(soundGroup)
                .mapColor(mapColor).instrument(NoteBlockInstrument.BASS));
    }

    public static CraftingTableBlock createStumpCrafting(MapColor mapColor) {
        return new StumpCraftingTableBlock(AbstractBlock.Settings.create().strength(50f,2f)
                .sounds(BlockSoundGroup.WOOD).mapColor(mapColor).instrument(NoteBlockInstrument.BASS));
    }

    public static LogStrippedBlock createStripped(MapColor topMapColor, MapColor sideMapColor, Block chewedVariant) {
        return new LogStrippedBlock(AbstractBlock.Settings.create().mapColor((state) ->
                        state.get(PillarBlock.AXIS) == Direction.Axis.Y ? topMapColor : sideMapColor)
                .instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).nonOpaque().burnable(), chewedVariant);
    }

    public static LogStrippedBlock createStripped(MapColor topMapColor, MapColor sideMapColor, BlockSoundGroup soundGroup, Block chewedVariant) {
        return new LogStrippedBlock(AbstractBlock.Settings.create().mapColor((state) ->
                        state.get(PillarBlock.AXIS) == Direction.Axis.Y ? topMapColor : sideMapColor)
                .instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(soundGroup).nonOpaque().burnable(), chewedVariant);
    }

    public static LogChewedBlock createChewed(MapColor topMapColor, MapColor sideMapColor, Block spikeVariant) {
        return new LogChewedBlock(AbstractBlock.Settings.create().mapColor((state) ->
                        state.get(PillarBlock.AXIS) == Direction.Axis.Y ? topMapColor : sideMapColor)
                .instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).nonOpaque().burnable(), spikeVariant);
    }

    public static LogChewedBlock createChewed(MapColor topMapColor, MapColor sideMapColor, BlockSoundGroup soundGroup, Block spikeVariant) {
        return new LogChewedBlock(AbstractBlock.Settings.create().mapColor((state) ->
                        state.get(PillarBlock.AXIS) == Direction.Axis.Y ? topMapColor : sideMapColor)
                .instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(soundGroup).nonOpaque().burnable(), spikeVariant);
    }

    public static LogSpikeBlock createSpike(MapColor topMapColor, MapColor sideMapColor) {
        return new LogSpikeBlock(AbstractBlock.Settings.create().mapColor((state) ->
                        state.get(PillarBlock.AXIS) == Direction.Axis.Y ? topMapColor : sideMapColor)
                .instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).nonOpaque().burnable());
    }

    public static LogSpikeBlock createSpike(MapColor topMapColor, MapColor sideMapColor, BlockSoundGroup soundGroup) {
        return new LogSpikeBlock(AbstractBlock.Settings.create().mapColor((state) ->
                        state.get(PillarBlock.AXIS) == Direction.Axis.Y ? topMapColor : sideMapColor)
                .instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(soundGroup).nonOpaque().burnable());
    }

    private static Block registerBlockWithoutItem(String name, Block block) {
        return Registry.register(Registries.BLOCK, Identifier.of(SturdyTreesMod.MOD_ID, name), block);
    }

    private static Block registerBlock(String name, Block block, ItemGroup tab) {
        registerBlockItem(name, block, tab);
        return Registry.register(Registries.BLOCK, Identifier.of(SturdyTreesMod.MOD_ID, name), block);
    }

    private static Item registerBlockItem(String name, Block block, ItemGroup tab) {
        return Registry.register(Registries.ITEM, Identifier.of(SturdyTreesMod.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void register() {
        SturdyTreesMod.LOGGER.debug("Registering ModBlocks for " + SturdyTreesMod.MOD_ID);
    }

}