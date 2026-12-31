package com.phantomwing.theleadage.neoforge.world;

import com.mojang.serialization.MapCodec;
import com.phantomwing.theleadage.TheLeadAgeCommon;
import com.phantomwing.theleadage.tags.ModTags;
import com.phantomwing.theleadage.world.ModPlacedFeatures;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.holdersets.AndHolderSet;

import java.util.Set;
import java.util.function.Supplier;

public class ModBiomeModifiers {
    // Serializer registry (runtime).
    public static final DeferredRegister<MapCodec<? extends BiomeModifier>> SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, TheLeadAgeCommon.MOD_ID);

    public static final Supplier<MapCodec<LeadOreBiomeModifier>> LEAD_ORE =
            SERIALIZERS.register("lead_ore", () -> LeadOreBiomeModifier.CODEC);

    // The biome-modifier instances (data, emitted by ModDatapackProvider).
    public static final ResourceKey<BiomeModifier> ADD_LEAD_ORE = ResourceKey.create(
            NeoForgeRegistries.Keys.BIOME_MODIFIERS, Identifier.fromNamespaceAndPath(TheLeadAgeCommon.MOD_ID, "add_lead_ore"));
    public static final ResourceKey<BiomeModifier> ADD_LEAD_ORE_EXTRA = ResourceKey.create(
            NeoForgeRegistries.Keys.BIOME_MODIFIERS, Identifier.fromNamespaceAndPath(TheLeadAgeCommon.MOD_ID, "add_lead_ore_extra"));
    public static final ResourceKey<BiomeModifier> ADD_ICE_CAVE_LEAD_ORE = ResourceKey.create(
            NeoForgeRegistries.Keys.BIOME_MODIFIERS, Identifier.fromNamespaceAndPath(TheLeadAgeCommon.MOD_ID, "add_ice_cave_lead_ore"));
    public static final ResourceKey<BiomeModifier> ICE_CAVES_WITHOUT_LEAD_ORE = ResourceKey.create(
            NeoForgeRegistries.Keys.BIOME_MODIFIERS, Identifier.fromNamespaceAndPath(TheLeadAgeCommon.MOD_ID, "ice_caves_without_lead_ore"));

    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);

        // Main band: every overworld biome.
        context.register(ADD_LEAD_ORE, new LeadOreBiomeModifier(
                biomes.getOrThrow(ModTags.Biomes.HAS_LEAD_ORE),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.ORE_LEAD))));

        // Extra dense small-vein band: only the lead-rich biomes (swamps), on top of the main band.
        context.register(ADD_LEAD_ORE_EXTRA, new LeadOreBiomeModifier(
                biomes.getOrThrow(ModTags.Biomes.HAS_EXTRA_LEAD_ORE),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.ORE_LEAD_EXTRA))));

        // The Ice Caves take the ore made for their walls in place of the overworld's: NeoForge removes after it has added.
        HolderSet<Biome> iceCaves = HolderSet.direct(biomes.getOrThrow(Biomes.ICE_CAVES));
        context.register(ADD_ICE_CAVE_LEAD_ORE, new LeadOreBiomeModifier(
                new AndHolderSet<>(iceCaves, biomes.getOrThrow(ModTags.Biomes.HAS_LEAD_ORE)),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.ICE_CAVE_ORE_LEAD))));
        context.register(ICE_CAVES_WITHOUT_LEAD_ORE, new BiomeModifiers.RemoveFeaturesBiomeModifier(iceCaves,
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.ORE_LEAD)),
                Set.of(GenerationStep.Decoration.UNDERGROUND_ORES)));
    }

    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
    }
}
