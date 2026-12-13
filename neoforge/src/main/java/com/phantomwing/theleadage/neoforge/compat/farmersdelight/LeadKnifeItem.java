package com.phantomwing.theleadage.neoforge.compat.farmersdelight;

import com.phantomwing.theleadage.TheLeadAge;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.block.Block;
import vectorwing.farmersdelight.common.item.KnifeItem;

/**
 * Lead Knife when Farmer's Delight is present: a real FD {@link KnifeItem}, so it gains the Cutting
 * Board {@code KNIFE_DIG}/{@code KNIFE_HARVEST} item abilities and the {@code MINEABLE_WITH_KNIFE}
 * mining tag for free.
 *
 * <p>Farmer's Delight has no NeoForge build past 1.21.1, only unofficial ports, and those needn't
 * agree on {@code KnifeItem}'s constructor: Farmer's Delight's own took a tool tier and the properties,
 * and on 26.3 one port takes the properties alone and another the tool material too. Calling the one a
 * port lacks throws {@code NoSuchMethodError} at item registration, which stops the game. So this has a
 * constructor for each, and {@link #create} calls the one the installed port has; with a port that has
 * neither, the knife is a plain item with a knife's properties.</p>
 *
 * <p>This class references FD types, so it is only ever classloaded when FD is installed —
 * {@code KnifePlatformImpl} guards construction behind {@code isModLoaded("farmersdelight")} and
 * otherwise builds a plain SwordItem.</p>
 */
public class LeadKnifeItem extends KnifeItem {
    private static final TagKey<Block> MINEABLE_WITH_KNIFE = TagKey.create(Registries.BLOCK,
            ResourceLocation.fromNamespaceAndPath("farmersdelight", "mineable/knife"));

    private LeadKnifeItem(ToolMaterial material, Item.Properties properties) {
        super(material, properties);
    }

    private LeadKnifeItem(Item.Properties properties) {
        super(properties);
    }

    /**
     * Factory used by {@code KnifePlatformImpl} behind the {@code isModLoaded} guard. The
     * {@code new LeadKnifeItem} MUST live here, not inline in the caller: the JVM verifier loads the
     * classes named by a {@code new} instruction when it verifies the <em>enclosing method</em>, so an
     * inline {@code new LeadKnifeItem} would force-load the FD-only {@code KnifeItem} superclass — and
     * crash — even when FD is absent and the branch never runs. Reached via {@code invokestatic}, this
     * class only loads when the call actually executes. Returns {@link Item} so the caller's method
     * descriptor never names this class either.
     */
    public static Item create(ToolMaterial material, Item.Properties properties) {
        // A port's constructor may apply the knife's tool and attack properties from the material, as a
        // DiggerItem knife does, or ignore the material, so they go on here first; a port applying its
        // own only replaces them.
        Item.Properties knife = material.applyToolProperties(properties, MINEABLE_WITH_KNIFE, 0.5f, -2.2f);
        if (hasConstructor(ToolMaterial.class, Item.Properties.class)) {
            return new LeadKnifeItem(material, knife);
        }
        if (hasConstructor(Item.Properties.class)) {
            return new LeadKnifeItem(knife);
        }
        TheLeadAge.LOGGER.warn("This Farmer's Delight's knife can't be built on, so the Lead Knife is a plain knife item");
        return new Item(knife);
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
