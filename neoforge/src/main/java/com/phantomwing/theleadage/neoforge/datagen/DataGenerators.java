package com.phantomwing.theleadage.neoforge.datagen;

import com.phantomwing.theleadage.TheLeadAgeCommon;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.advancements.AdvancementProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

import java.nio.file.Path;
import java.util.List;
import java.util.Set;

// GatherDataEvent is a MOD-bus event. 1.21.4 reworked it: no more includeServer()/includeClient()
// gating or ExistingFileHelper — just event.addProvider(...), and the run args decide what emits.
// The event is abstract now; subscribe to the concrete Client subclass (fired by the clientData
// run), whose environment is a full client, so the server data providers run fine alongside the
// model providers.
@EventBusSubscriber(modid = TheLeadAgeCommon.MOD_ID)
public class DataGenerators {
    // World data: worldgen, trim materials, damage types, block sound sets and biome modifiers.
    @SubscribeEvent
    public static void gatherRegistries(GatherDataRegistryEntriesEvent event) {
        ModDatapackProvider.gather(event);
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        // Recipes, loot tables and advancements go in a pack of their own. The set every mod shares holds NeoForge's
        // overrides of vanilla's recipes too, and takes no recipe twice, so an override of one of those would clash there.
        event.subpack("", registries -> {
            // Only the namespaces listed are written: minecraft's too, for what the mod overrides of vanilla's.
            registries.gatherFor(TheLeadAgeCommon.MOD_ID, "minecraft")
                    .add(ModRecipeProvider.create())
                    .add(Registries.LOOT_TABLE, new LootTableProvider(
                            Set.of(),
                            List.of(new LootTableProvider.SubProviderEntry(
                                    ModBlockLootTableProvider::new, LootContextParamSets.BLOCK))))
                    .add(Registries.ADVANCEMENT, new AdvancementProvider(
                            List.of(ModAdvancementProvider::new)));
        });

        event.addProvider(ModDamageTypeTagsProvider::new);
        event.addProvider(ModBlockTagsProvider::new);
        event.addProvider(ModItemTagsProvider::new);
        event.addProvider(ModBiomeTagsProvider::new);
        event.addProvider(ModEntityTypeTagsProvider::new);
        event.addProvider(ModGlobalLootModifierProvider::new);
        // Villager trades (26.1 data-driven villager_trade registry + smith pool tags). Emits a
        // neoforge:conditions gate, so it must run BEFORE FabricConditionsProvider.
        event.addProvider(ModVillagerTradeProvider::new);
        // 1.21.4: block + item models (and the items/ client item definitions) come from a single
        // vanilla-style ModelProvider.
        event.addProvider(ModModelProvider::new);
        // Writes its JSON by hand into the Fabric jar's own folder, so it takes that output rather than the event's.
        event.addProvider(output -> new CreateFlyRecipeProvider(fabricOutput()));

        // MUST run last: post-processes the generated recipe JSON, adding a
        // translated fabric:load_conditions block beside every neoforge:conditions
        // block so the conditional/fallback recipes gate identically on both loaders.
        event.addProvider(FabricConditionsProvider::new);
    }

    /** Where what the Fabric jar alone carries goes, which the data run names: {@code fabric/src/generated/resources}. */
    private static PackOutput fabricOutput() {
        String folder = System.getProperty("theleadage.datagen.fabricOutput");
        if (folder == null) {
            throw new IllegalStateException("The data run names no theleadage.datagen.fabricOutput (neoforge/build.gradle)");
        }
        return new PackOutput(Path.of(folder));
    }
}
