package com.phantomwing.theleadage.neoforge.client;

import com.phantomwing.theleadage.TheLeadAge;
import com.phantomwing.theleadage.entity.ModEntities;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.FallingBlockRenderer;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;

/**
 * Registers the Lead Weight entity's renderer on NeoForge. It reuses the vanilla
 * {@link FallingBlockRenderer} (the weight is a {@code FallingBlockEntity}), so the
 * falling weight draws its block model automatically. From 26.4 a renderer is an entry of a client registry, which
 * NeoForge fills through its {@code RegisterEvent}.
 */
@EventBusSubscriber(modid = TheLeadAge.MOD_ID, value = Dist.CLIENT)
public final class ModEntityRenderers {
    private ModEntityRenderers() {
    }

    @SubscribeEvent
    static void registerRenderers(RegisterEvent event) {
        EntityRendererProvider<FallingBlockEntity> renderer = FallingBlockRenderer::new;
        event.register(ClientRegistries.ENTITY_RENDERER, ModEntities.LEAD_WEIGHT.getId(), () -> renderer);
    }
}
