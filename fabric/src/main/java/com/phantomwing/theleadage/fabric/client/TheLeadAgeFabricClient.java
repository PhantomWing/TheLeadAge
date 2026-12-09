package com.phantomwing.theleadage.fabric.client;

import com.phantomwing.theleadage.TheLeadAge;
import com.phantomwing.theleadage.block.ModBlocks;
import com.phantomwing.theleadage.block.entity.ModBlockEntities;
import com.phantomwing.theleadage.client.LeadFumesParticles;
import com.phantomwing.theleadage.client.LeadSpeckParticle;
import com.phantomwing.theleadage.client.LeadedGlassDoorRenderer;
import com.phantomwing.theleadage.client.LeadedGlassItemModels;
import com.phantomwing.theleadage.client.LeadedGlassTrapdoorRenderer;
import com.phantomwing.theleadage.client.ModColorHandlers;
import com.phantomwing.theleadage.compat.ModIds;
import com.phantomwing.theleadage.particle.ModParticles;
import com.phantomwing.theleadage.entity.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.FallingBlockRenderer;
import net.minecraft.core.Registry;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Block;

/**
 * Fabric client entrypoint (registered as the {@code "client"} entrypoint in
 * {@code fabric.mod.json}). Fabric has no {@code FMLClientSetupEvent}; client-only
 * setup runs from a {@link ClientModInitializer}.
 *
 * <p>1.21.4: item colors, item-model predicates and the builtin item renderer are gone —
 * the pane/door/trapdoor item models are data-driven ({@code items/*.json}), with the custom
 * property/tint/special types registered by {@link LeadedGlassItemModels#registerTypes()}
 * straight into the vanilla mappers (NeoForge uses its dedicated events instead).</p>
 */
public final class TheLeadAgeFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        LeadedGlassItemModels.registerTypes();
        MurkyWaterFabric.register();

        // The lead torch flame: vanilla flame behaviour over the gray-white sprite.
        ParticleProviderRegistry.getInstance().register(ModParticles.LEAD_FLAME.get(), FlameParticle.Provider::new);
        ParticleProviderRegistry.getInstance().register(ModParticles.LEAD_SPECK.get(), LeadSpeckParticle.Speck::new);
        ParticleProviderRegistry.getInstance().register(ModParticles.LEAD_DUST.get(), LeadSpeckParticle.Dust::new);
        ParticleProviderRegistry.getInstance().register(ModParticles.LEAD_FUMES.get(), LeadFumesParticles.Provider::new);
        // 26.4: renderers are entries of vanilla's client registries, under their entity or block entity type's id.
        EntityRendererProvider<FallingBlockEntity> weightRenderer = FallingBlockRenderer::new;
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.LEAD_WEIGHT.getId(), weightRenderer);

        // Pane tint sources (block side only - item tints are data-driven now). 26.1: one list of
        // per-region BlockTintSources per block, replacing the single tint function.
        ModColorHandlers.forEachPane((block, sources) -> BlockColorRegistry.register(sources, block));
        ModColorHandlers.forEachStainedGlass((block, sources) -> BlockColorRegistry.register(sources, block));

        // Dynamic (grid/lattice) panes: wrap their block-state models so clear cells are retextured
        // from the block entity at mesh time (Fabric twin of the NeoForge ModifyBakingResult wrap).
        // 1.21.5: the after-bake context identifies the model by its BlockState directly.
        ModelLoadingPlugin.register(ctx -> ctx.modifyBlockModelAfterBake().register((model, context) -> {
            Block block = context.state().getBlock();
            if (model != null && !(model instanceof LeadedGlassPaneModelFabric)
                    && (block == ModBlocks.LEADED_GLASS_PANE_GRID.get() || block == ModBlocks.LEADED_GLASS_PANE_LATTICE.get())) {
                return new LeadedGlassPaneModelFabric(model);
            }
            return model;
        }));

        // Leaded glass door + trapdoor renderers.
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.LEADED_GLASS_DOOR.getId(),
                renderer(LeadedGlassDoorRenderer::new));
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.LEADED_GLASS_TRAPDOOR.getId(),
                renderer(LeadedGlassTrapdoorRenderer::new));

        // The Lead Grappling Hook's items/ definition names Grappling Hooks' own condition property, which fails to
        // parse, with an error in the log, wherever that mod isn't installed; so it is in a pack of its own.
        if (FabricLoader.getInstance().isModLoaded(ModIds.GRAPPLING_HOOKS)) {
            FabricLoader.getInstance().getModContainer(TheLeadAge.MOD_ID).ifPresent(container ->
                    ResourceManagerHelper.registerBuiltinResourcePack(
                            TheLeadAge.resourceLocation("lead_grappling_hook"), container,
                            Component.literal("The Lead Age: Lead Grappling Hook"),
                            ResourcePackActivationType.ALWAYS_ENABLED));
        }
    }

    // Gives a renderer's constructor its own types, which a provider of any block entity can't take.
    private static <T extends BlockEntity, S extends BlockEntityRenderState> BlockEntityRendererProvider<T, S> renderer(
            BlockEntityRendererProvider<T, S> provider) {
        return provider;
    }
}
