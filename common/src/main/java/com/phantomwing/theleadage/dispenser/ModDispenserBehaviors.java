package com.phantomwing.theleadage.dispenser;

import com.mojang.serialization.MapCodec;
import com.phantomwing.theleadage.TheLeadAge;
import com.phantomwing.theleadage.block.custom.LeadWeightBlock;
import dev.architectury.registry.registries.DeferredRegister;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.dispenser.PlaceBlockDispenseBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

/**
 * Dispenser special-cases for the mod's items.
 *
 * <p>A dispenser normally spits an item out as an entity; a handful of items instead <em>do</em>
 * something (TNT primes, shulker boxes place themselves). The Lead Weight joins that second group: a
 * dispenser sets one down in the cell it faces, and clicks when that cell is taken, as a shulker box's does.
 * Because a weight with nothing beneath it falls, a dispenser aimed into open air becomes a drop trap.</p>
 *
 * <p>From 26.4 what a dispenser does with an item is data: the weights name {@link #LEAD_WEIGHT}, a list in the
 * world's data that datagen writes from {@link #bootstrap}, holding this mod's {@code theleadage:place_lead_weight}.</p>
 */
public final class ModDispenserBehaviors {
    public static final ResourceKey<List<DispenseBehavior>> LEAD_WEIGHT =
            ResourceKey.create(Registries.DISPENSE_BEHAVIOR, TheLeadAge.resourceLocation("lead_weight"));

    private static final DeferredRegister<MapCodec<? extends DispenseBehavior>> TYPES =
            DeferredRegister.create(TheLeadAge.MOD_ID, Registries.DISPENSE_BEHAVIOR_TYPE);

    static {
        TYPES.register("place_lead_weight", () -> PlaceLeadWeight.CODEC);
    }

    private ModDispenserBehaviors() {
    }

    public static void register() {
        TYPES.register();
    }

    public static void bootstrap(BootstrapContext<List<DispenseBehavior>> context) {
        context.register(LEAD_WEIGHT, List.of(PlaceLeadWeight.INSTANCE));
    }

    /**
     * Places the weight in the block the dispenser faces, as vanilla's {@code minecraft:place_block} places a shulker
     * box: the placement is treated as coming from above unless the cell below is empty, which keeps the block's own
     * placement rules (the weight hangs from a chain when there is one overhead) working as if a player had placed it.
     */
    public static final class PlaceLeadWeight implements DispenseBehavior {
        public static final PlaceLeadWeight INSTANCE = new PlaceLeadWeight();
        public static final MapCodec<PlaceLeadWeight> CODEC = MapCodec.unit(INSTANCE);

        private PlaceLeadWeight() {
        }

        @Override
        public DispenseResult execute(BlockSource source, ItemStack stack) {
            DispenseResult result = PlaceBlockDispenseBehavior.INSTANCE.execute(source, stack);
            // Facing down, the block over the weight is the dispenser, which it would hang from for good: a
            // dispenser in a ceiling drops it, which is the trap it is built for.
            Direction facing = source.state().getValue(DispenserBlock.FACING);
            BlockPos target = source.pos().relative(facing);
            BlockState placed = source.level().getBlockState(target);
            if (result instanceof DispenseResult.Success && facing == Direction.DOWN && placed.getBlock() instanceof LeadWeightBlock
                    && placed.getValue(LeadWeightBlock.HANGING)) {
                source.level().setBlock(target, placed.setValue(LeadWeightBlock.HANGING, false), Block.UPDATE_ALL);
            }
            return result;
        }

        @Override
        public MapCodec<PlaceLeadWeight> codec() {
            return CODEC;
        }
    }
}
