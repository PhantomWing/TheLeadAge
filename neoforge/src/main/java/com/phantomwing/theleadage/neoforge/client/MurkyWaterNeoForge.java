package com.phantomwing.theleadage.neoforge.client;

import com.phantomwing.theleadage.TheLeadAge;
import com.phantomwing.theleadage.client.LeadWaterParticles;
import com.phantomwing.theleadage.client.MurkyWater;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.minecraft.client.core.registries.ClientRegistries;

/**
 * Registers the sprite sources contaminated water's textures are made by ({@link MurkyWater}), and its splashes' and
 * bubbles' ({@link LeadWaterParticles}), before the atlases load, into the client registry of sprite source types (26.4); the water's textures are swapped in by
 * {@code FluidRendererMixin}, the particles' by {@code ParticleEngineMixin}.
 */
@EventBusSubscriber(modid = TheLeadAge.MOD_ID, value = Dist.CLIENT)
public final class MurkyWaterNeoForge {
    private MurkyWaterNeoForge() {
    }

    @SubscribeEvent
    public static void registerSpriteSources(RegisterEvent event) {
        event.register(ClientRegistries.SPRITE_SOURCE_TYPE, MurkyWater.TYPE_ID, () -> MurkyWater.CODEC);
        event.register(ClientRegistries.SPRITE_SOURCE_TYPE, LeadWaterParticles.TYPE_ID, () -> LeadWaterParticles.CODEC);
    }
}
