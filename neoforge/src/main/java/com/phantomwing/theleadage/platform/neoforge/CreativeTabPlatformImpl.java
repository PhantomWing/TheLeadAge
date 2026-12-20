package com.phantomwing.theleadage.platform.neoforge;

import com.phantomwing.theleadage.platform.CreativeTabPlatform;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public final class CreativeTabPlatformImpl {
    private record Modification(ResourceKey<CreativeModeTab> tab, Consumer<CreativeTabPlatform.Inserter> contents) {
    }

    private record Removal(ResourceKey<CreativeModeTab> tab, Predicate<ItemStack> hidden) {
    }

    private static final List<Modification> MODIFICATIONS = new ArrayList<>();
    private static final List<Removal> REMOVALS = new ArrayList<>();

    private CreativeTabPlatformImpl() {
    }

    public static void modify(ResourceKey<CreativeModeTab> tab, Consumer<CreativeTabPlatform.Inserter> contents) {
        MODIFICATIONS.add(new Modification(tab, contents));
    }

    public static void remove(ResourceKey<CreativeModeTab> tab, Predicate<ItemStack> hidden) {
        REMOVALS.add(new Removal(tab, hidden));
    }

    /** On the mod's own bus, so it runs after the mods {@code neoforge.mods.toml} orders before it. */
    public static void buildContents(BuildCreativeModeTabContentsEvent event) {
        for (Modification modification : MODIFICATIONS) {
            if (event.getTabKey().equals(modification.tab())) {
                modification.contents().accept((anchor, stack) -> event.insertAfter(anchor, stack,
                        CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS));
            }
        }
        // A tab's own items are in its entries before any listener runs, so they can be taken out here.
        for (Removal removal : REMOVALS) {
            if (event.getTabKey().equals(removal.tab())) {
                List<ItemStack> parent = event.getParentEntries().stream().filter(removal.hidden()).toList();
                List<ItemStack> search = event.getSearchEntries().stream().filter(removal.hidden()).toList();
                parent.forEach(stack -> event.remove(stack, CreativeModeTab.TabVisibility.PARENT_TAB_ONLY));
                search.forEach(stack -> event.remove(stack, CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY));
            }
        }
    }
}
