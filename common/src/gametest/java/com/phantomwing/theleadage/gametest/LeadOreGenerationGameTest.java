package com.phantomwing.theleadage.gametest;

import com.phantomwing.theleadage.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static com.phantomwing.theleadage.gametest.TestCompat.fail;
import static com.phantomwing.theleadage.gametest.TestCompat.modFeaturesIn;
import static com.phantomwing.theleadage.gametest.TestCompat.placeFeature;

/** Game tests for the blocks lead ore grows in, and the biomes that have it. Listed in {@link GameTests}. */
public final class LeadOreGenerationGameTest {
    private static final BlockPos FROM = new BlockPos(0, 2, 0);
    private static final BlockPos TO = new BlockPos(4, 6, 4);

    private LeadOreGenerationGameTest() {
    }

    /** Lead ore replaces tuff as vanilla's ores do, which 26.3 took out of what the deepslate ones replace. */
    public static void leadOreGrowsInTuff(GameTestHelper helper) {
        List<String> problems = new ArrayList<>();
        for (String feature : List.of("ore_lead", "ore_lead_small")) {
            growIn(helper, feature, Blocks.TUFF, problems);
        }
        report(helper, problems);
    }

    /**
     * The Ice Caves, 26.4's, have walls of packed ice and calcite that no ore of the overworld replaces: they get their own
     * lead ore, in a lump of stone in the ice as vanilla's are, and none of the overworld's.
     */
    public static void iceCavesHaveTheirOwnLeadOre(GameTestHelper helper) {
        List<String> problems = new ArrayList<>();
        Set<String> plains = modFeaturesIn(helper.getLevel(), "plains").orElseThrow();
        if (!plains.equals(Set.of("ore_lead"))) {
            problems.add("the plains have " + plains);
        }
        modFeaturesIn(helper.getLevel(), "ice_caves").ifPresent(iceCaves -> {
            if (!iceCaves.equals(Set.of("ice_cave_ore_lead"))) {
                problems.add("the Ice Caves have " + iceCaves);
            }
            growIn(helper, "ice_cave_ore_lead", Blocks.PACKED_ICE, problems);
            growIn(helper, "ice_cave_ore_lead", Blocks.CALCITE, problems);
        });
        report(helper, problems);
    }

    /** Places {@code feature} twenty times in a box of {@code wall}, and expects a fair number of lead ores from it. */
    private static void growIn(GameTestHelper helper, String feature, Block wall, List<String> problems) {
        ServerLevel level = helper.getLevel();
        BlockPos middle = helper.absolutePos(new BlockPos(2, 5, 2));
        int ores = 0;
        for (int i = 0; i < 20; i++) {
            fill(helper, wall);
            placeFeature(level, feature, RandomSource.create(i), middle);
            for (BlockPos pos : BlockPos.betweenClosed(FROM, TO)) {
                Block found = helper.getBlockState(pos).getBlock();
                ores += found == ModBlocks.LEAD_ORE.get() || found == ModBlocks.DEEPSLATE_LEAD_ORE.get() ? 1 : 0;
            }
        }
        fill(helper, Blocks.AIR);
        if (ores < 20) {
            problems.add(feature + " made " + ores + " ores of 20 veins in " + wall);
        }
    }

    private static void fill(GameTestHelper helper, Block block) {
        for (BlockPos pos : BlockPos.betweenClosed(FROM, TO)) {
            helper.getLevel().setBlock(helper.absolutePos(pos), block.defaultBlockState(), Block.UPDATE_CLIENTS);
        }
    }

    private static void report(GameTestHelper helper, List<String> problems) {
        if (problems.isEmpty()) {
            helper.succeed();
        } else {
            fail(helper, String.join("; ", problems));
        }
    }
}
