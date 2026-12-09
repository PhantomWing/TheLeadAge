package com.phantomwing.theleadage.neoforge.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.phantomwing.theleadage.world.vein.LeadVeins;
import net.minecraft.world.level.levelgen.ChunkTerrainBuilder;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.material.MaterialRuleContext;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.material.rule.RuleEvaluator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Adds the lead veins to the material rule a chunk's terrain is built with, right after vanilla's iron vein, so
 * vanilla's veins come first where they meet. From 26.3 vanilla's veins are rules of the noise settings' material rule,
 * tried in order for each solid block, the first block one gives being placed; from 26.4 a chunk's terrain builder
 * compiles that rule once, as it is made, for the whole chunk, what carvers cut included. Optional
 * ({@code require = 0}): a worldgen mod that builds the terrain its own way leaves the world without lead veins, not
 * the game unable to start.
 */
@Mixin(ChunkTerrainBuilder.class)
public abstract class ChunkTerrainBuilderMixin {
    @WrapOperation(method = "<init>", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/levelgen/material/rule/MaterialRule;compile(Lnet/minecraft/world/level/levelgen/material/MaterialRuleContext;)Lnet/minecraft/world/level/levelgen/material/rule/RuleEvaluator;"))
    private RuleEvaluator theleadage$addLeadVeins(MaterialRule rule, MaterialRuleContext context, Operation<RuleEvaluator> original,
                                                  @Local(argsOnly = true) RandomState random) {
        return original.call(LeadVeins.withLeadVeins(rule, random), context);
    }
}
