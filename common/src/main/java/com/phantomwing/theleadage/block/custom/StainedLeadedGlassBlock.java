package com.phantomwing.theleadage.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.StainedGlassBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

/**
 * Dyed leaded glass. Still a {@link StainedGlassBlock}, so it keeps the beacon-beam tint; it only
 * differs in the break sound (see {@link LeadedGlassShatter}), whose shatter is colour-matched to the
 * equivalent stained glass. One white texture tinted by the dye, as the panes are, so a colour a dye mod
 * adds looks right with no texture of its own.
 */
public class StainedLeadedGlassBlock extends StainedGlassBlock {
    private final DyeColor dye;

    public StainedLeadedGlassBlock(DyeColor color, Properties properties) {
        super(color, properties);
        this.dye = color;
    }

    /**
     * The beacon's tint. 26.4's {@code StainedGlassBlock#getColor} picks it from a table of vanilla's sixteen dyes, which
     * throws for a dye mod's colour, so a beacon under one would crash the game.
     */
    @Override
    public int getColor() {
        return LeadedGlassDyes.tintOf(dye);
    }

    /** Vanilla's sixteen have their own translations; a dye mod's colour is named by pattern. */
    @Override
    public MutableComponent getName() {
        return LeadedGlassDyes.isVanilla(dye)
                ? super.getName()
                : LeadedGlassDyes.name("leaded_glass", dye).copy();
    }

    @Override
    public void spawnDestroyByEntityParticles(Level level, @Nullable Entity breaker, BlockPos pos, BlockState state) {
        LeadedGlassShatter.spawnDestroyEffect(level, breaker, pos, state,
                LeadedGlassShatter.shatteredGlass(dye));
    }
}
