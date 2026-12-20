package com.phantomwing.theleadage.platform;

import dev.architectury.injectables.annotations.ExpectPlatform;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import java.util.function.Consumer;
import java.util.function.Predicate;

/**
 * {@code @ExpectPlatform} bridge that adds to an existing creative tab. Architectury's
 * {@code CreativeTabRegistry.modify} listens on Architectury's own mod bus on NeoForge, so it runs before the mods
 * whose items {@code VanillaTabs} inserts after (Farmer's Delight's knives, Create's sheets) have filled their tabs, whatever
 * {@code neoforge.mods.toml} orders. NeoForge's implementation listens on this mod's bus instead.
 */
public final class CreativeTabPlatform {
    private CreativeTabPlatform() {
    }

    /** Puts one stack after another in a tab; throws {@link IllegalArgumentException} where NeoForge's tab doesn't list the anchor. */
    public interface Inserter {
        void insertAfter(ItemStack anchor, ItemStack stack);
    }

    @ExpectPlatform
    public static void modify(ResourceKey<CreativeModeTab> tab, Consumer<Inserter> contents) {
        throw new AssertionError("@ExpectPlatform stub – replaced per loader at build time");
    }

    /** Takes the stacks {@code hidden} picks out of a tab, once the mod that owns it has filled it. */
    @ExpectPlatform
    public static void remove(ResourceKey<CreativeModeTab> tab, Predicate<ItemStack> hidden) {
        throw new AssertionError("@ExpectPlatform stub – replaced per loader at build time");
    }
}
