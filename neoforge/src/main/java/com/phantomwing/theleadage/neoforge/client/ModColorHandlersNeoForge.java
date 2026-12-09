package com.phantomwing.theleadage.neoforge.client;

import com.phantomwing.theleadage.TheLeadAge;
import com.phantomwing.theleadage.block.ModBlocks;
import com.phantomwing.theleadage.block.entity.ModBlockEntities;
import com.phantomwing.theleadage.client.LeadFumesParticles;
import com.phantomwing.theleadage.client.LeadSpeckParticle;
import com.phantomwing.theleadage.client.LeadedGlassDoorRenderer;
import com.phantomwing.theleadage.client.LeadedGlassItemModels;
import com.phantomwing.theleadage.client.LeadedGlassPaneItemSpecialRenderer;
import com.phantomwing.theleadage.client.LeadedGlassTrapdoorRenderer;
import com.phantomwing.theleadage.client.LeadedGlassTrapdoorSpecialRenderer;
import com.phantomwing.theleadage.client.ModColorHandlers;
import com.phantomwing.theleadage.particle.ModParticles;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

import java.util.Map;

/**
 * Leaded glass client hooks on NeoForge: block tints, the pane/trapdoor special model renderers, the door +
 * trapdoor renderers, and particles. From 26.4 the last three are entries of client registries, which NeoForge
 * fills only through its {@code RegisterEvent}, before item models are parsed; its client datagen fires it too.
 */
@EventBusSubscriber(modid = TheLeadAge.MOD_ID, value = Dist.CLIENT)
public final class ModColorHandlersNeoForge {
    private ModColorHandlersNeoForge() {
    }

    // 26.1: tints register as a per-tint-index list of BlockTintSources, one call per block.
    @SubscribeEvent
    static void blockColors(RegisterColorHandlersEvent.BlockTintSources event) {
        ModColorHandlers.forEachPane((block, sources) -> event.register(sources, block));
        ModColorHandlers.forEachStainedGlass((block, sources) -> event.register(sources, block));
    }

    @SubscribeEvent
    static void registerClientObjects(RegisterEvent event) {
        event.register(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, LeadedGlassItemModels.TRAPDOOR_SPECIAL_ID,
                () -> LeadedGlassTrapdoorSpecialRenderer.Unbaked.MAP_CODEC);
        event.register(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, LeadedGlassItemModels.PANE_SPECIAL_ID,
                () -> LeadedGlassPaneItemSpecialRenderer.Unbaked.MAP_CODEC);

        // The lead torch flame: vanilla flame behaviour over the gray-white sprite.
        event.register(ClientRegistries.PARTICLE_PROVIDER, ModParticles.LEAD_FLAME.getId(),
                () -> ParticleResources.instantiateSpriteParticleRegistration(ModParticles.LEAD_FLAME.get(), FlameParticle.Provider::new));
        event.register(ClientRegistries.PARTICLE_PROVIDER, ModParticles.LEAD_SPECK.getId(),
                () -> ParticleResources.instantiateSpriteParticleRegistration(ModParticles.LEAD_SPECK.get(), LeadSpeckParticle.Speck::new));
        event.register(ClientRegistries.PARTICLE_PROVIDER, ModParticles.LEAD_DUST.getId(),
                () -> ParticleResources.instantiateSpriteParticleRegistration(ModParticles.LEAD_DUST.get(), LeadSpeckParticle.Dust::new));
        event.register(ClientRegistries.PARTICLE_PROVIDER, ModParticles.LEAD_FUMES.getId(),
                () -> ParticleResources.instantiateSpriteParticleRegistration(ModParticles.LEAD_FUMES.get(), LeadFumesParticles.Provider::new));

        event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.LEADED_GLASS_DOOR.getId(),
                () -> renderer(LeadedGlassDoorRenderer::new));
        event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.LEADED_GLASS_TRAPDOOR.getId(),
                () -> renderer(LeadedGlassTrapdoorRenderer::new));
    }

    // Gives a renderer's constructor its own types, which a provider of any block entity can't take.
    private static <T extends BlockEntity, S extends BlockEntityRenderState> BlockEntityRendererProvider<T, S> renderer(
            BlockEntityRendererProvider<T, S> provider) {
        return provider;
    }

    @SubscribeEvent
    static void modifyModels(ModelEvent.ModifyBakingResult event) {
        // Dynamic (grid/lattice) panes: wrap their baked models so clear cells are retextured from the
        // block entity at mesh time (see LeadedGlassPaneModel). Other pane types stay on block states.
        wrapPane(event, ModBlocks.LEADED_GLASS_PANE_GRID.get());
        wrapPane(event, ModBlocks.LEADED_GLASS_PANE_LATTICE.get());
    }

    private static void wrapPane(ModelEvent.ModifyBakingResult event, Block block) {
        // 1.21.5: block-state models are keyed by BlockState directly.
        for (Map.Entry<BlockState, BlockStateModel> e : event.getBakingResult().blockStateModels().entrySet()) {
            if (e.getKey().getBlock() == block && !(e.getValue() instanceof LeadedGlassPaneModel)) {
                e.setValue(new LeadedGlassPaneModel(e.getValue()));
            }
        }
    }


}
