package com.phantomwing.theleadage.gametest;

import com.phantomwing.theleadage.TheLeadAge;
import com.phantomwing.theleadage.block.ModBlocks;
import com.phantomwing.theleadage.block.custom.LeadedGlassPaneBlock;
import com.phantomwing.theleadage.block.custom.LeadedGlassShatter;
import com.phantomwing.theleadage.block.entity.LeadedGlassPanelBlockEntity;
import com.phantomwing.theleadage.component.LeadedGlassConfig;
import com.phantomwing.theleadage.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.pathfinder.PathComputationType;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static com.phantomwing.theleadage.gametest.TestCompat.IMMOVABLE;
import static com.phantomwing.theleadage.gametest.TestCompat.blockEntity;
import static com.phantomwing.theleadage.gametest.TestCompat.drops;
import static com.phantomwing.theleadage.gametest.TestCompat.fail;
import static com.phantomwing.theleadage.gametest.TestCompat.isPathfindable;
import static com.phantomwing.theleadage.gametest.TestCompat.leadedGlassConfig;
import static com.phantomwing.theleadage.gametest.TestCompat.mockPlayer;
import static com.phantomwing.theleadage.gametest.TestCompat.shownAs;
import static com.phantomwing.theleadage.gametest.TestCompat.textureDiffuseColor;

/**
 * Game tests for lead blocks: the Lead Bulb's redstone toggle, a dyed leaded glass pane tinting a beacon's beam, and
 * solid lead too heavy for a piston. Listed in {@link GameTests}.
 */
public final class LeadBlocksGameTest {
    private LeadBlocksGameTest() {
    }

    /** The Lead Bulb flips on a redstone pulse and keeps its state, as the copper bulb does. */
    public static void leadBulbTogglesOnEachPulse(GameTestHelper helper) {
        BlockPos bulb = new BlockPos(1, 2, 1);
        BlockPos power = bulb.above();
        helper.setBlock(bulb, ModBlocks.LEAD_BULB.get());
        helper.setBlock(power, Blocks.REDSTONE_BLOCK);
        helper.runAfterDelay(2, () -> {
            if (!helper.getBlockState(bulb).getValue(BlockStateProperties.LIT)) {
                fail(helper, "A redstone pulse didn't turn the Lead Bulb on");
                return;
            }
            helper.setBlock(power, Blocks.AIR);
            helper.runAfterDelay(2, () -> {
                if (!helper.getBlockState(bulb).getValue(BlockStateProperties.LIT)) {
                    fail(helper, "The Lead Bulb turned off when its power went");
                    return;
                }
                helper.setBlock(power, Blocks.REDSTONE_BLOCK);
                helper.runAfterDelay(2, () -> {
                    if (helper.getBlockState(bulb).getValue(BlockStateProperties.LIT)) {
                        fail(helper, "A second redstone pulse didn't turn the Lead Bulb off");
                    } else {
                        helper.succeed();
                    }
                });
            });
        });
    }

    /**
     * A beacon's beam through a red leaded glass pane turns red, as through a red stained glass pane: the colour
     * the modloader's beacon asks each block above it for. A clear pane leaves the beam as it is.
     */
    public static void beaconBeamTakesThePaneColor(GameTestHelper helper) {
        BlockPos beacon = new BlockPos(1, 2, 1);
        BlockPos pane = beacon.above();
        helper.setBlock(pane, ModBlocks.LEADED_GLASS_PANEL.get());
        Integer clear = TestLoader.beaconColor(helper, pane, beacon);
        blockEntity(helper, pane, LeadedGlassPanelBlockEntity.class)
                .setColors(Collections.nCopies(64, DyeColor.RED.getId()));
        Integer color = TestLoader.beaconColor(helper, pane, beacon);
        int red = 0xFF000000 | textureDiffuseColor(DyeColor.RED);
        if (clear != null) {
            fail(helper, "A clear leaded glass pane tints the beam #" + Integer.toHexString(clear));
        } else if (color == null || color != red) {
            fail(helper, "A red leaded glass pane tints the beam " + (color == null ? "nothing" : "#" + Integer.toHexString(color))
                    + ", not red #" + Integer.toHexString(red));
        } else {
            helper.succeed();
        }
    }

    /** Solid lead is too heavy for a piston to push. */
    public static void pistonsCantPushSolidLead(GameTestHelper helper) {
        PushReaction reaction = ModBlocks.LEAD_BLOCK.get().defaultBlockState().getPistonPushReaction();
        if (reaction == IMMOVABLE) {
            helper.succeed();
        } else {
            fail(helper, "A Block of Lead reacts to a piston with " + reaction + ", not " + IMMOVABLE);
        }
    }

    /** Lead stairs stand a blast as the lead blocks they are made of do, not as iron. */
    public static void leadStairsResistBlastsAsLead(GameTestHelper helper) {
        float brickStairs = ModBlocks.LEAD_BRICK_STAIRS.get().getExplosionResistance();
        float cutStairs = ModBlocks.CUT_LEAD_STAIRS.get().getExplosionResistance();
        if (brickStairs != ModBlocks.LEAD_BRICKS.get().getExplosionResistance()
                || cutStairs != ModBlocks.CUT_LEAD.get().getExplosionResistance()) {
            fail(helper, "Lead stairs resist blasts at " + brickStairs + " and " + cutStairs + ", their blocks at "
                    + ModBlocks.LEAD_BRICKS.get().getExplosionResistance());
        } else {
            helper.succeed();
        }
    }

    /**
     * Every block is named by its own key, the one its lang files name, or by its item's, as a wall torch is named after
     * the torch on 1.21.1: from 1.21.2 the copy of vanilla's wall torch took the torch's name with its properties, and
     * showed as "Torch".
     */
    public static void blocksAreNamedByTheirOwnKeys(GameTestHelper helper) {
        List<String> misnamed = new ArrayList<>();
        for (Block block : BuiltInRegistries.BLOCK) {
            var id = BuiltInRegistries.BLOCK.getKey(block);
            // Util.makeDescriptionId's key, written out: Util moved package in 1.21.11.
            String own = "block." + id.getNamespace() + "." + id.getPath().replace('/', '.');
            String name = block.getDescriptionId();
            if (id.getNamespace().equals(TheLeadAge.MOD_ID) && !name.equals(own)
                    && !name.equals(block.asItem().getDescriptionId())) {
                misnamed.add(id + " is named " + name);
            }
        }
        if (misnamed.isEmpty()) {
            helper.succeed();
        } else {
            fail(helper, String.join(", ", misnamed));
        }
    }

    /** A lead torch on a wall drops a lead torch: the copy of vanilla's wall torch carried a torch's drop on Fabric. */
    public static void leadWallTorchDropsALeadTorch(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        List<ItemStack> drops = drops(ModBlocks.LEAD_WALL_TORCH.get().defaultBlockState(), level,
                helper.absolutePos(new BlockPos(1, 2, 1)), null);
        if (drops.size() == 1 && drops.get(0).is(ModItems.LEAD_TORCH.get())) {
            helper.succeed();
        } else {
            fail(helper, "A lead wall torch drops " + drops + ", not a lead torch");
        }
    }

    /** A wooden pickaxe takes the Lead Chain, Lead Bars and Lead Lantern as it takes vanilla's chain, iron bars and lantern. */
    public static void woodenPickaxeTakesLeadFittingsAsVanillas(GameTestHelper helper) {
        ItemStack wood = new ItemStack(Items.WOODEN_PICKAXE);
        Block[][] pairs = {{ModBlocks.LEAD_CHAIN.get(), TestCompat.vanillaChain()}, {ModBlocks.LEAD_BARS.get(), Blocks.IRON_BARS},
                {ModBlocks.LEAD_LANTERN.get(), Blocks.LANTERN}};
        List<String> wrong = new ArrayList<>();
        for (Block[] pair : pairs) {
            BlockState lead = pair[0].defaultBlockState();
            BlockState vanilla = pair[1].defaultBlockState();
            boolean leadDrops = !lead.requiresCorrectToolForDrops() || wood.isCorrectToolForDrops(lead);
            boolean vanillaDrops = !vanilla.requiresCorrectToolForDrops() || wood.isCorrectToolForDrops(vanilla);
            if (leadDrops != vanillaDrops || wood.getDestroySpeed(lead) != wood.getDestroySpeed(vanilla)) {
                wrong.add(BuiltInRegistries.BLOCK.getKey(pair[0]) + " (drops " + leadDrops + ", speed " + wood.getDestroySpeed(lead)
                        + ") against " + BuiltInRegistries.BLOCK.getKey(pair[1]) + " (drops " + vanillaDrops + ", speed "
                        + wood.getDestroySpeed(vanilla) + ")");
            }
        }
        if (wrong.isEmpty()) {
            helper.succeed();
        } else {
            fail(helper, "A wooden pickaxe takes " + String.join("; ", wrong));
        }
    }

    /**
     * Lead bars, chain and lantern break as vanilla's do, as copper's bars and chain keep iron's hardness though copper is
     * softer, and stand up to a blast at least as well.
     */
    public static void leadFittingsAreAsHardAsVanillas(GameTestHelper helper) {
        Block[][] pairs = {{ModBlocks.LEAD_BARS.get(), Blocks.IRON_BARS}, {ModBlocks.LEAD_CHAIN.get(), TestCompat.vanillaChain()},
                {ModBlocks.LEAD_LANTERN.get(), Blocks.LANTERN}};
        List<String> wrong = new ArrayList<>();
        for (Block[] pair : pairs) {
            if (pair[0].defaultDestroyTime() != pair[1].defaultDestroyTime()
                    || pair[0].getExplosionResistance() < pair[1].getExplosionResistance()) {
                wrong.add(BuiltInRegistries.BLOCK.getKey(pair[0]) + " (" + pair[0].defaultDestroyTime() + ", "
                        + pair[0].getExplosionResistance() + ") against " + BuiltInRegistries.BLOCK.getKey(pair[1]) + " ("
                        + pair[1].defaultDestroyTime() + ", " + pair[1].getExplosionResistance() + ")");
            }
        }
        if (wrong.isEmpty()) {
            helper.succeed();
        } else {
            fail(helper, "Hardness or blast resistance short of vanilla's: " + String.join("; ", wrong));
        }
    }

    /** A pane in a wall is in a mob's way, as a glass pane is, and turns with a build; one on the floor is walked over. */
    public static void wallPanesBlockPathsAndTurnWithTheBuild(GameTestHelper helper) {
        BlockState wall = ModBlocks.LEADED_GLASS_PANEL.get().defaultBlockState().setValue(LeadedGlassPaneBlock.FACING, Direction.NORTH);
        if (isPathfindable(wall, PathComputationType.LAND)) {
            fail(helper, "Mobs plan paths through a leaded glass pane in a wall");
            return;
        }
        if (!isPathfindable(wall.setValue(LeadedGlassPaneBlock.FACE, AttachFace.FLOOR), PathComputationType.LAND)) {
            fail(helper, "Mobs won't walk over a leaded glass pane on the floor");
            return;
        }
        Direction turned = wall.rotate(Rotation.CLOCKWISE_90).getValue(LeadedGlassPaneBlock.FACING);
        Direction mirrored = wall.mirror(Mirror.LEFT_RIGHT).getValue(LeadedGlassPaneBlock.FACING);
        if (turned != Direction.EAST || mirrored != Direction.SOUTH) {
            fail(helper, "A north pane turned a quarter faces " + turned + " and mirrored " + mirrored + ", not east and south");
            return;
        }
        helper.succeed();
    }

    /**
     * Leaded glass shatters into plain glass's break only under a player without a pickaxe, or in creative. Destroyed
     * with no one breaking it - /setblock or /fill with destroy, a Wither - it breaks as itself, as a pickaxe pries it.
     */
    public static void leadedGlassShattersOnlyUnderAPlayer(GameTestHelper helper) {
        BlockState glass = ModBlocks.LEADED_GLASS.get().defaultBlockState();
        if (shownAs(null, glass, LeadedGlassShatter.shatteredGlass(null)).isEmpty()) {
            // Nothing to ask where only a player's break comes to the glass's destroy hook.
            helper.succeed();
            return;
        }
        Player bare = mockPlayer(helper, GameType.SURVIVAL);
        Player miner = mockPlayer(helper, GameType.SURVIVAL);
        miner.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.IRON_PICKAXE));
        Player creative = mockPlayer(helper, GameType.CREATIVE);
        creative.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.IRON_PICKAXE));
        String problem = shatters(null) ? "destroyed with no one breaking it shatters"
                : shatters(miner) ? "pried out with a pickaxe shatters"
                : !shatters(bare) ? "knocked out by hand comes away whole"
                : !shatters(creative) ? "broken in creative comes away whole"
                : null;
        if (problem == null) {
            helper.succeed();
        } else {
            fail(helper, "Leaded glass " + problem);
        }
    }

    private static boolean shatters(@Nullable Player breaker) {
        BlockState glass = ModBlocks.LEADED_GLASS.get().defaultBlockState();
        return shownAs(breaker, glass, LeadedGlassShatter.shatteredGlass(null)).orElse(glass) != glass;
    }

    /** A pane drops as its loot table says, with its design on it. */
    public static void paneDropsKeepTheirDesign(GameTestHelper helper) {
        BlockPos pos = new BlockPos(1, 2, 1);
        helper.setBlock(pos, ModBlocks.LEADED_GLASS_PANEL.get());
        LeadedGlassPanelBlockEntity pane = blockEntity(helper, pos, LeadedGlassPanelBlockEntity.class);
        List<Integer> red = List.of(DyeColor.RED.getId());
        pane.setColors(red);
        List<ItemStack> drops = drops(helper.getBlockState(pos), helper.getLevel(), helper.absolutePos(pos), pane);
        LeadedGlassConfig config = drops.size() == 1 ? leadedGlassConfig(drops.get(0)) : null;
        if (config != null && config.colors().equals(red)) {
            helper.succeed();
        } else {
            fail(helper, "A red leaded glass pane drops " + drops + ", not one red pane");
        }
    }
}
