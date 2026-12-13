package com.phantomwing.theleadage.neoforge.compat.farmersdelight;

import com.phantomwing.theleadage.TheLeadAge;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import vectorwing.farmersdelight.common.item.KnifeItem;

/**
 * Lead Knife when Farmer's Delight is present: a real FD {@link KnifeItem}, so it gains the Cutting
 * Board {@code KNIFE_DIG}/{@code KNIFE_HARVEST} item abilities and the {@code MINEABLE_WITH_KNIFE}
 * mining tag for free.
 *
 * <p>Farmer's Delight has no NeoForge build past 1.21.1, only unofficial ports, and they don't agree
 * on {@code KnifeItem}'s constructor: jexxme's "Farmer's Delight Neoforged" takes the properties alone,
 * as Farmer's Delight Refabricated does, and BuaichiZY's "Farmer's Delight 26 Neo Ver" the tool material
 * too, which it doesn't use. Calling the one a port lacks threw {@code NoSuchMethodError} at item
 * registration and stopped the game (The Lead Age #10). So this has a constructor for each, and
 * {@link #create} calls the one the installed port has; with a port that has neither, the knife is a
 * plain item with the same knife properties.</p>
 *
 * <p>This class references FD types, so it is only ever classloaded when FD is installed —
 * {@code KnifePlatformImpl} guards construction behind {@code isModLoaded("farmersdelight")} and
 * otherwise builds a plain sword-statted item.</p>
 */
public class LeadKnifeItem extends KnifeItem {
    private LeadKnifeItem(Item.Properties properties) {
        super(properties);
    }

    private LeadKnifeItem(ToolMaterial material, Item.Properties properties) {
        super(material, properties);
    }

    /**
     * Factory used by {@code KnifePlatformImpl} behind the {@code isModLoaded} guard. The
     * {@code new LeadKnifeItem} MUST live here, not inline in the caller: the JVM verifier loads the
     * classes named by a {@code new} instruction when it verifies the <em>enclosing method</em>, so an
     * inline {@code new LeadKnifeItem} would force-load the FD-only {@code KnifeItem} superclass — and
     * crash — even when FD is absent and the branch never runs. Reached via {@code invokestatic}, this
     * class only loads when the call actually executes. Returns {@link Item} so the caller's method
     * descriptor never names this class either.
     *
     * @param properties the item's properties, with the knife properties already applied
     */
    public static Item create(Item.Properties properties, ToolMaterial material) {
        if (hasConstructor(Item.Properties.class)) {
            return new LeadKnifeItem(properties);
        }
        if (hasConstructor(ToolMaterial.class, Item.Properties.class)) {
            return new LeadKnifeItem(material, properties);
        }
        TheLeadAge.LOGGER.warn("This Farmer's Delight's knife can't be built on, so the Lead Knife is a plain knife item");
        return new Item(properties);
    }

    /** Only the constructor that is called is ever linked, so asking first is all it takes. */
    private static boolean hasConstructor(Class<?>... parameters) {
        try {
            KnifeItem.class.getConstructor(parameters);
            return true;
        } catch (NoSuchMethodException e) {
            return false;
        }
    }
}
