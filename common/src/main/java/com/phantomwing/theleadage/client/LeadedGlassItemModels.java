package com.phantomwing.theleadage.client;

import com.phantomwing.theleadage.TheLeadAge;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;

/**
 * Loader-agnostic client registration for the leaded glass item models.
 *
 * <p>1.21.4 removed item-model {@code overrides}, item color handlers and BEWLR: the pane, door
 * and trapdoor icons are data-driven {@code items/*.json} definitions backed by two custom special
 * renderers ({@code theleadage:leaded_glass_pane}, {@code theleadage:leaded_glass_trapdoor}) that
 * draw the design from the stack's config. Their types are entries of a client registry from 26.4:
 * Fabric registers them here, NeoForge through its {@code RegisterEvent} ({@code ModColorHandlersNeoForge}),
 * which its client datagen fires too.</p>
 *
 * <p><b>Client-only by call-site isolation.</b> Referenced only from the loaders' client entrypoints,
 * a Dist.CLIENT subscriber and datagen, never from server-reachable code, which is what keeps it off
 * a dedicated server. Deliberately not marked {@code @Environment(CLIENT)}: Architectury rewrites
 * that to NeoForge {@code @OnlyIn}, and TheSilverAge dropped it for the same reason. Keep new call
 * sites client-side.</p>
 */
public final class LeadedGlassItemModels {
    public static final Identifier TRAPDOOR_SPECIAL_ID = TheLeadAge.resourceLocation("leaded_glass_trapdoor");
    public static final Identifier PANE_SPECIAL_ID = TheLeadAge.resourceLocation("leaded_glass_pane");

    private LeadedGlassItemModels() {
    }

    /** Fabric's client setup: the special renderers' types, into vanilla's client registry. */
    public static void registerTypes() {
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, TRAPDOOR_SPECIAL_ID, LeadedGlassTrapdoorSpecialRenderer.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, PANE_SPECIAL_ID, LeadedGlassPaneItemSpecialRenderer.Unbaked.MAP_CODEC);
    }

    // 26.1 removed Architectury's RenderTypeRegistry along with programmatic block render layers.
    // Cutout is now inferred from a texture's binary alpha, and true translucency is opted into per
    // texture with force_translucent in the block model (see ModModelProvider), so there is nothing
    // left to register here.
}
