package com.phantomwing.theleadage.sound;

import com.phantomwing.theleadage.TheLeadAge;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.sounds.BlockSoundSet;

/**
 * Lead's block sounds: vanilla's sound sets, a little louder and pitched well down so lead reads deeper and heavier
 * than iron or silver. Every sound in them is vanilla's. From 26.4 a block's sounds are a {@code block_sound_set} in
 * the world's data, written by datagen from {@link #bootstrap}.
 */
public final class ModBlockSoundSets {
    public static final ResourceKey<BlockSoundSet> LEAD = key("lead");
    // No iron grate exists, so the grate keeps the copper grate's sounds, pitched extra low (half) for a notably deeper,
    // heavier grate than silver's.
    public static final ResourceKey<BlockSoundSet> LEAD_GRATE = key("lead_grate");
    // Lead Weight: a netherite block's sounds pitched down, so placing and breaking it reads as a weighty hunk of lead.
    // (Its falling and landing sounds are played in code.)
    public static final ResourceKey<BlockSoundSet> LEAD_WEIGHT = key("lead_weight");
    // Lead Bulb: the copper bulb's click, pitched down to sit with the rest of the lead set.
    public static final ResourceKey<BlockSoundSet> LEAD_BULB = key("lead_bulb");

    private ModBlockSoundSets() {
    }

    public static void bootstrap(BootstrapContext<BlockSoundSet> context) {
        // Vanilla's metal plays at pitch 1.5, the rest at 1; every one at volume 1.
        context.register(LEAD, new BlockSoundSet(1.1f, 1.5f * 0.3f, SoundEvents.METAL));
        context.register(LEAD_GRATE, new BlockSoundSet(1.1f, 0.5f, SoundEvents.COPPER_GRATE));
        context.register(LEAD_WEIGHT, new BlockSoundSet(1.0f, 0.5f, SoundEvents.NETHERITE_BLOCK));
        context.register(LEAD_BULB, new BlockSoundSet(1.1f, 0.5f, SoundEvents.COPPER_BULB));
    }

    private static ResourceKey<BlockSoundSet> key(String name) {
        return ResourceKey.create(Registries.BLOCK_SOUND_SET, TheLeadAge.resourceLocation(name));
    }
}
