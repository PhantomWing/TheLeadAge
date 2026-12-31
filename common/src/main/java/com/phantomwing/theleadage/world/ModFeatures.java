package com.phantomwing.theleadage.world;

import com.phantomwing.theleadage.TheLeadAge;
import com.phantomwing.theleadage.block.ModBlocks;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.BlockReplacement;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.feature.SequenceFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.HeightMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;

/**
 * 26.3 folded ConfiguredFeature into Feature: a Feature instance carries its own configuration and
 * is registered directly in {@code Registries.FEATURE}. This was {@code ModConfiguredFeatures}.
 */
public class ModFeatures {
    public static final ResourceKey<Feature> ORE_LEAD = registerKey("ore_lead");
    public static final ResourceKey<Feature> ORE_LEAD_SMALL = registerKey("ore_lead_small");
    public static final ResourceKey<Feature> ICE_CAVE_ORE_LEAD = registerKey("ice_cave_ore_lead");

    /** Where vanilla's ores in tuff turn from deepslate to stone. */
    private static final int STONE_ORE_FROM = 4;
    /** The size of the lump vanilla hosts an ore of the Ice Caves in. */
    private static final int ICE_CAVE_HOST_SIZE = 20;

    public static void bootstrap(BootstrapContext<Feature> context) {
        RuleTest tuff = new TagMatchTest(BlockTags.HEIGHT_SPECIFIC_ORE_REPLACEABLES);
        List<BlockReplacement> targets = replacements(ModBlocks.LEAD_ORE.get(), ModBlocks.DEEPSLATE_LEAD_ORE.get(), tuff);

        // Main veins: size 8 (iron is 9); no air-discard.
        OreFeature main = new OreFeature(targets, 8);
        context.register(ORE_LEAD, main);
        // Small veins for the lead-rich "extra" band (size 4, like iron/copper small).
        context.register(ORE_LEAD_SMALL, new OreFeature(targets, 4));

        // The Ice Caves' walls hold hardly any stone: a lump of stone or deepslate in the ice, and the ore in that, as
        // vanilla hosts its own there.
        RuleTest walls = RuleTest.anyOf(tuff, new TagMatchTest(BlockTags.ICE_CAVE_ORE_REPLACEABLES));
        context.register(ICE_CAVE_ORE_LEAD, new SequenceFeature(HolderSet.direct(
                PlacementUtils.inlinePlaced(new OreFeature(replacements(Blocks.STONE, Blocks.DEEPSLATE, walls), ICE_CAVE_HOST_SIZE)),
                PlacementUtils.inlinePlaced(main))));
    }

    /**
     * What each block of a vein becomes. {@code eitherOre}, tuff and the walls of the Ice Caves, takes the stone ore from y {@value #STONE_ORE_FROM} up and the
     * deepslate ore below, as vanilla's ores do: 26.3 took tuff out of the deepslate ones' blocks.
     */
    private static List<BlockReplacement> replacements(Block stoneOre, Block deepslateOre, RuleTest eitherOre) {
        return List.of(
                BlockReplacement.replace(new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES), stoneOre.defaultBlockState()),
                BlockReplacement.replace(new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES), deepslateOre.defaultBlockState()),
                BlockReplacement.replace(RuleTest.allOf(HeightMatchTest.min(STONE_ORE_FROM), eitherOre), stoneOre.defaultBlockState()),
                BlockReplacement.replace(eitherOre, deepslateOre.defaultBlockState()));
    }

    private static ResourceKey<Feature> registerKey(String name) {
        return ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(TheLeadAge.MOD_ID, name));
    }
}
