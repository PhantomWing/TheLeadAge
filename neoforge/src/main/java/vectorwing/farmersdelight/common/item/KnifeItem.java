package vectorwing.farmersdelight.common.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

/**
 * COMPILE-TIME STUB of Farmer's Delight's {@code KnifeItem}. NOT the real class, and excluded from
 * the shipped jar (see {@code shadowJar { exclude 'vectorwing/**' }} in {@code neoforge/build.gradle}).
 *
 * <p><b>Why it exists.</b> {@code com.phantomwing.theleadage.neoforge.compat.farmersdelight.LeadKnifeItem}
 * extends FD's {@code KnifeItem}, and this supplies its constructors so the subclass compiles without
 * taking FD on as a dependency.</p>
 *
 * <p><b>Two constructors.</b> Farmer's Delight publishes no NeoForge build past 1.21.1, and the
 * unofficial ports differ: on 26.3 jexxme's "Farmer's Delight Neoforged" has the first, as Farmer's
 * Delight Refabricated does, and BuaichiZY's "Farmer's Delight 26 Neo Ver" the second. A port has one of them, and
 * {@code LeadKnifeItem.create} asks which before calling it, since calling the one it lacks throws
 * {@code NoSuchMethodError} at item registration for players who have it installed, and never in a dev
 * run, which has no Farmer's Delight on NeoForge.</p>
 */
public class KnifeItem extends Item {
    public KnifeItem(Item.Properties properties) {
        super(properties);
    }

    public KnifeItem(ToolMaterial material, Item.Properties properties) {
        super(properties);
    }
}
