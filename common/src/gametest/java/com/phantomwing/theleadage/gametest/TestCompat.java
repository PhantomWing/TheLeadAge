package com.phantomwing.theleadage.gametest;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.DyeColor;
import net.minecraft.util.CommonColors;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.PositionalRandomFactory;
import net.minecraft.world.level.levelgen.ChunkTerrainBuilder;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.densityfunction.DensityVolume;
import net.minecraft.world.level.levelgen.material.MaterialRuleContext;
import net.minecraft.world.level.levelgen.material.rule.RuleEvaluator;
import net.minecraft.world.level.block.StainedGlassBlock;
import net.minecraft.world.level.material.Fluids;
import com.phantomwing.theleadage.block.custom.LeadedGlassDyes;
import com.phantomwing.theleadage.world.vein.LeadVeinHolder;
import java.lang.reflect.Field;
import java.util.Set;
import java.util.stream.Collectors;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.material.rule.OreVeinRule;
import net.minecraft.world.level.levelgen.material.rule.SequenceRule;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.util.RandomSource;
import com.phantomwing.theleadage.TheLeadAge;
import com.phantomwing.theleadage.block.custom.LeadedGlassShatter;
import com.phantomwing.theleadage.world.vein.LeadVeins;
import org.jetbrains.annotations.Nullable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.EnumSet;
import java.util.List;
import com.phantomwing.theleadage.item.ModItems;
import com.phantomwing.theleadage.recipe.StainedLeadedGlassRecipe;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.item.trading.TradeSet;
import net.minecraft.world.item.trading.TradeSets;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.trading.VillagerTrade;
import java.io.IOException;
import java.io.Reader;
import java.util.Optional;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.core.Holder;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WeatheringCopper.WeatherState;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.animal.bee.Bee;
import net.minecraft.world.entity.animal.chicken.Chicken;
import net.minecraft.world.entity.animal.fish.Cod;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.zombie.Drowned;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.animal.squid.Squid;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.entity.animal.nautilus.Nautilus;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.item.equipment.trim.ArmorTrim;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import com.mojang.serialization.DataResult;
import com.phantomwing.theleadage.component.LeadedGlassConfig;
import com.phantomwing.theleadage.component.ModDataComponents;
import com.phantomwing.theleadage.network.LeadSettingsPayload;
import io.netty.buffer.Unpooled;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.level.storage.loot.LootTable;

/**
 * The calls a test makes whose shape differs between Minecraft versions, each behind a signature every
 * line shares. This is the one test file that differs from line to line, so the bodies don't have to:
 * when a port turns up another such call, it goes here rather than into a body. A call each modloader
 * answers its own way goes in {@link TestLoader} instead.
 */
public final class TestCompat {
    /** {@code MobEffects.CONFUSION} before 1.21.5. */
    public static final Holder<MobEffect> NAUSEA = MobEffects.NAUSEA;

    /** {@code EntityType.ITEM} until 26.2 moved it to {@code EntityTypes}. */
    public static final EntityType<ItemEntity> ITEM_ENTITY = EntityTypes.ITEM;

    /** {@code EntityType.NAUTILUS} until 26.2 moved it to {@code EntityTypes}. New in 1.21.11. */
    private static final EntityType<Nautilus> NAUTILUS = EntityTypes.NAUTILUS;

    /**
     * Vanilla's entity types the bodies spawn, {@code EntityType}'s constants until 26.2 moved them to
     * {@code EntityTypes}.
     */
    public static final EntityType<Axolotl> AXOLOTL = EntityTypes.AXOLOTL;
    public static final EntityType<Bee> BEE = EntityTypes.BEE;
    public static final EntityType<Chicken> CHICKEN = EntityTypes.CHICKEN;
    public static final EntityType<Cod> COD = EntityTypes.COD;
    public static final EntityType<Creeper> CREEPER = EntityTypes.CREEPER;
    public static final EntityType<Drowned> DROWNED = EntityTypes.DROWNED;
    public static final EntityType<Pig> PIG = EntityTypes.PIG;
    public static final EntityType<Squid> SQUID = EntityTypes.SQUID;
    public static final EntityType<Villager> VILLAGER = EntityTypes.VILLAGER;
    public static final EntityType<Zombie> ZOMBIE = EntityTypes.ZOMBIE;

    /** {@code PushReaction.BLOCK} until 26.3 renamed it {@code IMMOVEABLE}: what a piston can't push or pull. */
    public static final PushReaction IMMOVABLE = PushReaction.IMMOVEABLE;

    /** {@code #minecraft:spears}, which lets a spear take Lunge. Vanilla has neither the tag nor spears before 1.21.11. */
    public static final TagKey<Item> SPEARS = ItemTags.SPEARS;

    /** {@code Items.RED_DYE} until 26.2 gathered the dyes into a colour collection. */
    public static final Item RED_DYE = Items.DYE.pick(DyeColor.RED);

    /** {@code Items.RED_STAINED_GLASS} until 26.2 gathered the stained glass into a colour collection. */
    public static final Item RED_STAINED_GLASS = Items.STAINED_GLASS.pick(DyeColor.RED);

    private TestCompat() {
    }

    /** The id {@code path} in the minecraft namespace. ResourceLocation was renamed Identifier in 1.21.11. */
    public static Identifier vanillaId(String path) {
        return Identifier.withDefaultNamespace(path);
    }

    /** Fails the test. {@code GameTestHelper.fail} takes only a Component from 1.21.5 to 1.21.8. */
    public static void fail(GameTestHelper helper, String message) {
        helper.fail(Component.literal(message));
    }

    /** Fails the test unless {@code condition} holds. {@code GameTestHelper.assertTrue} takes only a Component from 1.21.5 to 1.21.10. */
    public static void assertTrue(GameTestHelper helper, boolean condition, String message) {
        helper.assertTrue(condition, Component.literal(message));
    }

    /** The block entity at {@code pos}, failing the test when there is none of that type. */
    public static <T extends BlockEntity> T blockEntity(GameTestHelper helper, BlockPos pos, Class<T> type) {
        return helper.getBlockEntity(pos, type);
    }

    /**
     * A copy of {@code entity} made from its save data, as loading the world makes it, not yet in the level. Entities save
     * through {@code ValueOutput} from 1.21.6, and {@code EntityType.create} takes a spawn reason from 1.21.3. What
     * couldn't be saved or read back fails the test rather than leaving a field at its default.
     */
    @SuppressWarnings("unchecked")
    public static <T extends Entity> T reloaded(T entity) {
        ProblemReporter.Collector problems = new ProblemReporter.Collector();
        TagValueOutput saved = TagValueOutput.createWithContext(problems, entity.registryAccess());
        entity.saveWithoutId(saved);
        T copy = (T) entity.getType().create(entity.level(), EntitySpawnReason.LOAD);
        copy.load(TagValueInput.create(problems, entity.registryAccess(), saved.buildResult()));
        if (problems.hasAnyProblems()) {
            throw new IllegalStateException("Saving and loading " + entity + " reported: " + problems.getReport());
        }
        return copy;
    }

    /** Puts an entity at {@code at}, looking south and level. {@code moveTo} became {@code snapTo} in 1.21.5. */
    public static void moveTo(Entity entity, Vec3 at) {
        entity.snapTo(at.x, at.y, at.z, 0.0f, 0.0f);
    }

    /** What {@code recipe} makes from {@code input}, crafted or cooked. It no longer takes the registries from 26.1. */
    public static <I extends RecipeInput> ItemStack assemble(Recipe<I> recipe, I input, ServerLevel level) {
        return recipe.assemble(input);
    }

    /** Vanilla's chain, which 1.21.9 renamed the iron chain beside the copper ones. */
    public static Block vanillaChain() {
        return Blocks.IRON_CHAIN;
    }

    /** The block of copper in {@code state}, waxed or not. 26.2 gathered them into a collection on Blocks. */
    public static Block copperBlock(WeatherState state, boolean isWaxed) {
        return (isWaxed ? Blocks.COPPER_BLOCK.waxed() : Blocks.COPPER_BLOCK.weathering()).pick(state);
    }

    /** An item's own attribute modifiers, baked into its components from 1.21.2; the item worked them out before. */
    public static ItemAttributeModifiers defaultModifiers(Item item) {
        return item.components().get(DataComponents.ATTRIBUTE_MODIFIERS);
    }

    /**
     * How much of its durability an item loses for each mob it hits. From 1.21.5 that is its weapon component; before,
     * its class: a sword loses 1 a hit, a digger 2, anything else nothing.
     */
    public static int itemDamagePerAttack(Item item) {
        Weapon weapon = item.components().get(DataComponents.WEAPON);
        return weapon == null ? 0 : weapon.itemDamagePerAttack();
    }

    /**
     * Whether a mock player can be made yet. On 1.21.6 to 1.21.8 placing one waits for the entities
     * around the world spawn, so the tests wait for them first. Here placing a player waits for nothing
     * (a login waits in PrepareSpawnTask, which a mock player skips), and nothing keeps the spawn area
     * loaded, so waiting for it can only time out.
     */
    public static boolean entitiesLoadedAroundSpawn(ServerLevel level, int radius) {
        return true;
    }

    /** The recipe that crafts dyed leaded glass in a dye mod's colour. Its constructor lost the category in 26.1. */
    public static StainedLeadedGlassRecipe stainedLeadedGlassRecipe() {
        return new StainedLeadedGlassRecipe();
    }

    /** Places the mod's feature of that name around {@code pos}. 26.3 made a configured feature a feature of its own. */
    public static void placeFeature(ServerLevel level, String path, RandomSource random, BlockPos pos) {
        // An ore asks how high the ground is, which a chunk reads once and doesn't follow.
        for (BlockPos corner : List.of(pos.offset(-8, 0, -8), pos.offset(-8, 0, 8), pos.offset(8, 0, -8), pos.offset(8, 0, 8))) {
            Heightmap.primeHeightmaps(level.getChunkAt(corner), EnumSet.of(Heightmap.Types.OCEAN_FLOOR_WG));
        }
        level.registryAccess().lookupOrThrow(Registries.FEATURE)
                .getValueOrThrow(ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(TheLeadAge.MOD_ID, path)))
                .place(level, level.getChunkSource().getGenerator(), random, pos);
    }

    /** The mod's placed features vanilla's biome of that name has, once the loader has put them in, or none without the biome. */
    public static Optional<Set<String>> modFeaturesIn(ServerLevel level, String biome) {
        return level.registryAccess().lookupOrThrow(Registries.BIOME).getOptional(vanillaId(biome))
                .map(found -> found.getGenerationSettings().features().stream().flatMap(HolderSet::stream)
                        .flatMap(feature -> feature.unwrapKey().stream()).map(ResourceKey::identifier)
                        .filter(id -> id.getNamespace().equals(TheLeadAge.MOD_ID)).map(Identifier::getPath)
                        .collect(Collectors.toSet()));
    }

    /** The level's noise settings of that name. Registry lookups were renamed in 1.21.2. */
    public static NoiseGeneratorSettings noiseSettings(ServerLevel level, ResourceKey<NoiseGeneratorSettings> key) {
        return level.registryAccess().lookupOrThrow(Registries.NOISE_SETTINGS).getValueOrThrow(key);
    }

    /**
     * A level's noises seeded from {@code seed}, as the level makes its own. 26.3 takes the noises first, and 26.4 makes a
     * test's apart from a chunk generator's.
     */
    public static RandomState randomState(ServerLevel level, NoiseGeneratorSettings settings, long seed) {
        return RandomState.createForTesting(level.registryAccess().lookupOrThrow(Registries.NOISE), seed, settings);
    }

    /** One ore vein's blocks read at single points, as its rule places them in a chunk; null where it places none. */
    @FunctionalInterface
    public interface VeinSampler {
        @Nullable
        BlockState at(int x, int y, int z);
    }

    /**
     * The lead veins of the level {@code random} was made for, read at single points: vanilla's ore vein rule over their
     * density functions, as 26.3 places every vein, outside a chunk so with no caches to fill. Null where the level's
     * registries have no lead vein rule. Before 26.3 the veins are a NoiseChunk filler of the mod's own.
     */
    @Nullable
    public static VeinSampler leadVeins(ServerLevel level, RandomState random) {
        return oreVein(level, random, LeadVeins.RULE);
    }

    /** The ore vein whose rule is {@code key}, vanilla's or the mod's, read as {@link #leadVeins} reads the lead veins. */
    @Nullable
    public static VeinSampler oreVein(ServerLevel level, RandomState random, ResourceKey<MaterialRule> key) {
        MaterialRule rule = level.registryAccess().lookupOrThrow(Registries.MATERIAL_RULE).getOptional(key).orElse(null);
        if (!(rule instanceof OreVeinRule veins)) {
            return null;
        }
        PositionalRandomFactory ore = random.getOrCreateRandomFactory(Identifier.withDefaultNamespace("ore"));
        return (x, y, z) -> {
            float density = random.sampleBlockValueUncached(veins.density(), x, y, z);
            if (density <= 0.0F) {
                return null;
            }
            RandomSource roll = ore.at(x, y, z);
            if (roll.nextFloat() > density) {
                return null;
            }
            if (roll.nextFloat() < random.sampleBlockValueUncached(veins.richness(), x, y, z)
                    && random.sampleBlockValueUncached(veins.fillerGap(), x, y, z) < 0.0F) {
                return roll.nextFloat() < veins.rawOreChance() ? veins.rawOreBlock() : veins.oreBlock();
            }
            return veins.fillerBlock();
        };
    }

    /**
     * Vanilla's vein noise at a block: copper's veins lie where it is over 0.4, iron's where it is under -0.4. The noise
     * router's vein toggle before 26.3, the density function {@code minecraft:overworld/ore_vein/toggle} from 26.3.
     */
    public static float vanillaVeinToggle(ServerLevel level, RandomState random, int x, int y, int z) {
        DensityFunction toggle = level.registryAccess().lookupOrThrow(Registries.DENSITY_FUNCTION).getValueOrThrow(
                ResourceKey.create(Registries.DENSITY_FUNCTION, Identifier.withDefaultNamespace("overworld/ore_vein/toggle")));
        return random.sampleBlockValueUncached(toggle, x, y, z);
    }

    /**
     * What is wrong with where a chunk's terrain is given the lead veins, or null where they come after vanilla's ore
     * veins. From 26.3 a chunk's material rule is where its ore veins are, which the mod's {@code MaterialSystemMixin}
     * adds the lead veins to right after vanilla's iron vein: the overworld's rule, and a rule of that vein alone, place
     * {@code expected} at the lead vein at {@code vein}. Before 26.3 the veins are a NoiseChunk's fillers, read in order.
     */
    @Nullable
    public static String leadVeinsOutOfPlace(ServerLevel level, RandomState random, NoiseGeneratorSettings settings,
            BlockPos vein, BlockState expected) {
        MaterialRule overworld = settings.materialRule().value();
        MaterialRule iron = new MaterialRule.HolderHolder(level.registryAccess().lookupOrThrow(Registries.MATERIAL_RULE)
                .getOrThrow(LeadVeins.IRON_ORE_VEIN));
        Optional<BlockState> inOverworld = terrainMaterial(level, random, settings, overworld, vein);
        Optional<BlockState> afterIron = terrainMaterial(level, random, settings, new SequenceRule(List.of(iron)), vein);
        List<MaterialRule> rules = LeadVeins.withLeadVeins(overworld, random) instanceof SequenceRule(List<MaterialRule> sequence)
                ? sequence : List.of();
        int ironAt = rules.indexOf(iron);
        if (((LeadVeinHolder) (Object) level.getChunkSource().randomState()).theleadage$leadVeins() == null) {
            return "the level's own RandomState has no lead veins bound, so its chunks are built without them";
        } else if (!inOverworld.equals(Optional.of(expected))) {
            return "the overworld's material rule placed " + inOverworld + " at the lead vein at " + vein + ", not " + expected;
        } else if (!afterIron.equals(Optional.of(expected))) {
            return "a rule of vanilla's iron vein alone placed " + afterIron + " at " + vein + ", not the lead vein's " + expected;
        } else if (ironAt < 1 || ironAt + 1 >= rules.size()
                || !(rules.get(ironAt + 1) instanceof MaterialRule.HolderHolder(var veinRule) && veinRule.is(LeadVeins.RULE))) {
            return "expected the lead veins right after vanilla's iron vein in the overworld's rule, found " + rules;
        }
        return null;
    }

    /**
     * The block a chunk's terrain builder makes of {@code rule} at {@code pos}, deep underground; empty where no rule of
     * it places one. From 26.4 a chunk's terrain builder compiles the chunk's material rule as it is made, which is where
     * the mod's {@code ChunkTerrainBuilderMixin} adds the lead veins, and it keeps the compiled rule and the context the
     * rule reads to itself, so they are taken from it here.
     */
    private static Optional<BlockState> terrainMaterial(ServerLevel level, RandomState random, NoiseGeneratorSettings settings,
            MaterialRule rule, BlockPos pos) {
        Holder<Biome> plains = level.registryAccess().lookupOrThrow(Registries.BIOME).getOrThrow(Biomes.PLAINS);
        NoiseSettings noise = settings.noiseSettings();
        ChunkPos chunk = ChunkPos.containing(pos);
        DensityVolume volume = new DensityVolume(16, noise.height(), 16, chunk.getMinBlockX(), noise.minY(), chunk.getMinBlockZ());
        ChunkTerrainBuilder builder = new ChunkTerrainBuilder(random, random.samplersWithContext(SamplerContext.EMPTY_UNCACHED),
                volume, rule, (x, y, z) -> plains, Set.of(plains));
        MaterialRuleContext context = privateField(builder, "ruleContext", MaterialRuleContext.class);
        RuleEvaluator evaluator = privateField(builder, "ruleEvaluator", RuleEvaluator.class);
        // Columns are built from the top down, so deep underground stone lies many blocks below and above, with no water.
        context.updateXZ(pos.getX(), pos.getZ(), 0, 0);
        context.updateY(64, 64, Integer.MIN_VALUE, pos.getY());
        return Optional.ofNullable(evaluator.tryApply(pos.getX(), pos.getY(), pos.getZ()));
    }

    private static <T> T privateField(Object owner, String name, Class<T> type) {
        try {
            Field field = owner.getClass().getDeclaredField(name);
            field.setAccessible(true);
            return type.cast(field.get(owner));
        } catch (ReflectiveOperationException exception) {
            throw new IllegalStateException("No field " + name + " in " + owner.getClass().getName(), exception);
        }
    }

    /**
     * The trim of vanilla's material and pattern of those names. Registry lookups were renamed in 1.21.2, and trims
     * moved package.
     */
    public static ArmorTrim trim(ServerLevel level, String material, String pattern) {
        return new ArmorTrim(level.registryAccess().lookupOrThrow(Registries.TRIM_MATERIAL)
                        .getOrThrow(ResourceKey.create(Registries.TRIM_MATERIAL, vanillaId(material))),
                level.registryAccess().lookupOrThrow(Registries.TRIM_PATTERN)
                        .getOrThrow(ResourceKey.create(Registries.TRIM_PATTERN, vanillaId(pattern))));
    }

    /**
     * The palette a trim of {@code material} draws with on worn {@code armor}, "null" for its own. Empty on 1.20.1,
     * which names a darker palette only by vanilla's armour materials.
     */
    public static Optional<String> trimPalette(ServerLevel level, ResourceKey<TrimMaterial> material, Item armor) {
        return Optional.of(String.valueOf(paletteOf(level, material, armor)));
    }

    /**
     * The palette a trim of {@code material} draws with on worn {@code armor}. Before 1.21.2 a trim material named it by
     * the armour's material, its registry holder; from 1.21.2 by the armour's equipment model, which 1.21.4 made an
     * equipment asset. 1.21.5 moved the palettes into the material's asset group, which answers its base palette where
     * the armour has none of its own. 26.3 left the material one palette and moved the armour's own into the equipment
     * asset's {@code trim_overrides}, a client asset, read here from the mod's resources as the client reads it: the first
     * override for this material, else the material's palette, each named as before, without {@code trim/}.
     */
    private static String paletteOf(ServerLevel level, ResourceKey<TrimMaterial> material, Item armor) {
        Identifier asset = armor.components().get(DataComponents.EQUIPPABLE).assetId().orElseThrow().identifier();
        String file = "/assets/" + asset.getNamespace() + "/equipment/" + asset.getPath() + ".json";
        Identifier palette = level.registryAccess().lookupOrThrow(Registries.TRIM_MATERIAL).getValueOrThrow(material).paletteId();
        try (InputStream in = ModItems.class.getResourceAsStream(file)) {
            if (in == null) {
                throw new IllegalStateException("no equipment asset " + file);
            }
            JsonElement overrides = JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8))
                    .getAsJsonObject().get("trim_overrides");
            if (overrides != null) {
                for (JsonElement override : overrides.getAsJsonArray()) {
                    String when = override.getAsJsonObject().getAsJsonObject("when").get("material").getAsString();
                    if (Identifier.parse(when).equals(material.identifier())) {
                        palette = Identifier.parse(override.getAsJsonObject().get("palette").getAsString());
                        break;
                    }
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("can't read " + file, e);
        }
        return palette.getPath().replaceFirst("^trim/", "");
    }

    /** Whether the recipe {@code id} is loaded. Recipes are found by a ResourceKey from 1.21.2. */
    public static boolean hasRecipe(RecipeManager recipes, Identifier id) {
        return recipes.byKey(ResourceKey.create(Registries.RECIPE, id)).isPresent();
    }

    /** Every recipe of {@code type} that takes {@code input}. RecipeManager#getRecipesFor went in 1.21.2. */
    @SuppressWarnings("unchecked")
    public static <I extends RecipeInput, T extends Recipe<I>> List<RecipeHolder<T>> recipesFor(RecipeManager recipes,
            RecipeType<T> type, I input, Level level) {
        return recipes.getRecipes().stream()
                .filter(holder -> holder.value().getType() == type)
                .map(holder -> (RecipeHolder<T>) holder)
                .filter(holder -> holder.value().matches(input, level))
                .toList();
    }

    /** What using {@code item} in the air does. Item#use returns the InteractionResult itself from 1.21.2. */
    public static InteractionResult use(Item item, Level level, Player player, InteractionHand hand) {
        return item.use(level, player, hand);
    }

    /**
     * The lead gear of kinds vanilla added after 1.21.1, which the gear tests hold to what the rest of the set does: the
     * spear and the nautilus armor, from 1.21.11. None before.
     */
    public static List<Item> newerGear() {
        return List.of(ModItems.LEAD_SPEAR.get(), ModItems.LEAD_NAUTILUS_ARMOR.get());
    }

    /** The Lead Spear, from 1.21.11, which brought spears. None before. */
    public static Optional<Item> leadSpear() {
        return Optional.of(ModItems.LEAD_SPEAR.get());
    }

    /** The Lead Nautilus Armor, from 1.21.11, which brought the nautilus. None before. */
    public static Optional<Item> leadNautilusArmor() {
        return Optional.of(ModItems.LEAD_NAUTILUS_ARMOR.get());
    }

    /** Whether {@code stack} charges as a spear does, with a kinetic weapon component from 1.21.11. Nothing does before. */
    public static boolean chargesAsASpear(ItemStack stack) {
        return stack.get(DataComponents.KINETIC_WEAPON) != null;
    }

    /**
     * Whether {@code stack} goes on a nautilus's body. There is no nautilus before 1.21.11, and Equippable#canBeEquippedBy
     * takes the type's holder from 26.1.
     */
    public static boolean fitsTheNautilus(ItemStack stack) {
        Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
        return equippable != null && equippable.slot() == EquipmentSlot.BODY
                && equippable.canBeEquippedBy(NAUTILUS.builtInRegistryHolder());
    }

    /**
     * Whether an apprentice armorer buys {@code item} in a world with the Villager Trade Rebalance experiment on. Empty
     * on 1.20.1, which has no such experiment (1.20.2's).
     */
    public static Optional<Boolean> rebalancedApprenticeArmorerBuys(ServerLevel level, Villager villager, Item item) {
        return Optional.of(rebalancedArmorerBuys(level, villager, item));
    }

    /**
     * Whether an apprentice armorer buys {@code item} in a world with the Villager Trade Rebalance experiment on. Up to
     * 1.21.11 the experiment's trades are code, VillagerTrades.EXPERIMENTAL_TRADES, whose listings make the offers. From
     * 26.1 trades are data, and the experiment is a datapack the world loads after every mod's, which replaces the
     * minecraft:armorer/level_2 tag: a trade survives it only listed in a tag of another namespace that the armorer's level
     * 2 trade set draws from, which is what this reads.
     */
    private static boolean rebalancedArmorerBuys(ServerLevel level, Villager villager, Item item) {
        HolderSet<VillagerTrade> trades = trades(level.registryAccess().lookupOrThrow(Registries.TRADE_SET)
                .getValueOrThrow(TradeSets.ARMORER_LEVEL_2));
        Optional<TagKey<VillagerTrade>> tag = trades.unwrapKey();
        if (tag.isEmpty() || tag.get().location().getNamespace().equals(Identifier.DEFAULT_NAMESPACE)) {
            return false;
        }
        Identifier file = tag.get().location().withPath(path -> "tags/villager_trade/" + path + ".json");
        String wanted = BuiltInRegistries.ITEM.getKey(item).toString();
        var registry = level.registryAccess().lookupOrThrow(Registries.VILLAGER_TRADE);
        var ops = level.registryAccess().createSerializationContext(JsonOps.INSTANCE);
        for (Resource resource : level.getServer().getResourceManager().getResourceStack(file)) {
            try (Reader reader = resource.openAsReader()) {
                for (JsonElement value : JsonParser.parseReader(reader).getAsJsonObject().getAsJsonArray("values")) {
                    String id = value.isJsonObject() ? value.getAsJsonObject().get("id").getAsString() : value.getAsString();
                    if (id.startsWith("#")) {
                        continue;
                    }
                    Optional<VillagerTrade> trade = registry.getOptional(Identifier.parse(id));
                    if (trade.isPresent() && wanted.equals(VillagerTrade.CODEC.encodeStart(ops, trade.get()).getOrThrow()
                            .getAsJsonObject().getAsJsonObject("wants").get("id").getAsString())) {
                        return true;
                    }
                }
            } catch (IOException e) {
                throw new IllegalStateException("can't read " + file, e);
            }
        }
        return false;
    }

    /**
     * Whether the smith of that name - armorer, toolsmith or weaponsmith - buys lead ingots at level 2. Up to 1.21.11 its
     * trades are listings in VillagerTrades.TRADES, which the mod adds to through its modloader; from 26.1 a trade set
     * draws them from a tag, and the lead trade is the mod's {@code <smith>/2/lead_ingot_emerald}.
     */
    public static boolean apprenticeSmithBuysLead(ServerLevel level, Villager villager, String smith) {
        HolderSet<VillagerTrade> trades = trades(level.registryAccess().lookupOrThrow(Registries.TRADE_SET)
                .getValueOrThrow(ResourceKey.create(Registries.TRADE_SET, vanillaId(smith + "/level_2"))));
        Identifier lead = TheLeadAge.resourceLocation(smith + "/2/lead_ingot_emerald");
        return trades.stream().anyMatch(trade -> trade.unwrapKey().map(key -> key.identifier().equals(lead)).orElse(false));
    }

    /** The trades a trade set draws from. It was {@code getTrades} until 26.3 made the trade set a record. */
    private static HolderSet<VillagerTrade> trades(TradeSet set) {
        return set.trades();
    }

    /**
     * Whether the overworld's caves and canyons cut through {@code state}. Before 26.3 a carver replaced only the blocks
     * in {@code #overworld_carver_replaceables}; from 26.3 it cuts everything but {@code #uncarvable}.
     */
    public static boolean carvedByCaves(BlockState state) {
        return !state.is(BlockTags.UNCARVABLE);
    }

    /**
     * What a break of leaded glass shows and sounds as under {@code breaker}: the glass itself, or the glass it shattered
     * into. From 26.3, whose Level#destroyBlock first hands the glass's destroy hook no breaker. Empty before, where only
     * a player's break comes there.
     */
    public static Optional<BlockState> shownAs(@Nullable Player breaker, BlockState state, BlockState shattered) {
        return Optional.of(LeadedGlassShatter.shownAs(breaker, state, shattered));
    }

    /** The direction nearest a vector. {@code Direction.getNearest} took floats until 1.21.2 renamed it. */
    public static Direction nearestDirection(float x, float y, float z) {
        return Direction.getApproximateNearest(x, y, z);
    }

    /** Whether {@code pack} has the file {@code id}. 26.3's Pack#open gives a stream of the pack's parts. */
    public static boolean serves(Pack pack, PackType type, Identifier id) {
        return pack.open().anyMatch(resources -> {
            try (resources) {
                return resources.getResource(type, id) != null;
            }
        });
    }

    /** A player not in the level, in {@code mode}. {@code GameTestHelper.makeMockPlayer} takes the game mode from 1.20.5. */
    public static Player mockPlayer(GameTestHelper helper, GameType mode) {
        return helper.makeMockPlayer(mode);
    }

    /**
     * Wears {@code stack}, worn in {@code slot} by {@code wearer}, by {@code amount}, breaking it as wear does. Before
     * 1.20.5 a break is told through a callback.
     */
    public static void hurtAndBreak(ItemStack stack, int amount, LivingEntity wearer, EquipmentSlot slot) {
        stack.hurtAndBreak(amount, wearer, slot);
    }

    /** {@code stack} named {@code name}, as an anvil names it. A name is a component from 1.20.5, a tag before. */
    public static void setCustomName(ItemStack stack, String name) {
        stack.set(DataComponents.CUSTOM_NAME, Component.literal(name));
    }

    /** Whether {@code stack} carries a name it was given. A name is a component from 1.20.5, a tag before. */
    public static boolean hasCustomName(ItemStack stack) {
        return stack.has(DataComponents.CUSTOM_NAME);
    }

    /** {@code stack} given {@code trim}. A trim is a component from 1.20.5, a tag before. */
    public static void setTrim(ServerLevel level, ItemStack stack, ArmorTrim trim) {
        stack.set(DataComponents.TRIM, trim);
    }

    /** The trim {@code stack} carries, or null. A trim is a component from 1.20.5, a tag before. */
    @Nullable
    public static ArmorTrim trimOf(ServerLevel level, ItemStack stack) {
        return stack.get(DataComponents.TRIM);
    }

    /** Whether two stacks are the same item with the same data. 1.20.5's components are a stack's tag before. */
    public static boolean isSameItemSameComponents(ItemStack a, ItemStack b) {
        return ItemStack.isSameItemSameComponents(a, b);
    }

    /**
     * A dye's colour as {@code 0xFFRRGGBB}. {@code DyeColor.getTextureDiffuseColor} gives three floats before 1.20.5, and
     * from 26.4 the colours are a table, {@code CommonColors.TEXTURE_TINT_COLORS}.
     */
    public static int textureDiffuseColor(DyeColor color) {
        return CommonColors.TEXTURE_TINT_COLORS.pick(color);
    }

    /** The dye a stained glass block is of. {@code getColor} gives its tint from 26.4, which only the beacon reads. */
    public static DyeColor stainedGlassColor(StainedGlassBlock glass) {
        return LeadedGlassDyes.colorOf(glass);
    }

    /**
     * What {@code state} drops at {@code pos}, with {@code blockEntity} in it, broken by nothing. 26.4 asks for the
     * breaker and its tool too.
     */
    public static List<ItemStack> drops(BlockState state, ServerLevel level, BlockPos pos, @Nullable BlockEntity blockEntity) {
        return Block.getDrops(state, level, pos, blockEntity, null, ItemStack.EMPTY);
    }

    /**
     * Water falling straight down. From 26.4 that is flowing water of the full amount, where it was a state of its own
     * before, {@code FlowingFluid.FALLING}.
     */
    public static BlockState fallingWater() {
        return Fluids.WATER.getFlowing(8).createLegacyBlock();
    }

    /** Water flowing on level ground, {@code amount} of 8. 26.4 takes the amount alone. */
    public static BlockState flowingWater(int amount) {
        return Fluids.WATER.getFlowing(amount).createLegacyBlock();
    }

    /** Whether a mob plans a path through {@code state}. It takes the level and place before 1.20.5. */
    public static boolean isPathfindable(BlockState state, PathComputationType type) {
        return state.isPathfindable(type);
    }

    /** What a codec read or wrote, or an exception saying why it couldn't. DataResult's getOrThrow takes no arguments from DFU 7. */
    public static <T> T orThrow(DataResult<T> result) {
        return result.getOrThrow();
    }

    /** The leaded glass design {@code stack} carries, or null. A component from 1.20.5, kept in the stack's tag before. */
    @Nullable
    public static LeadedGlassConfig leadedGlassConfig(ItemStack stack) {
        return stack.get(ModDataComponents.LEADED_GLASS_CONFIG.get());
    }

    /** {@code stack} enchanted with {@code enchantment}. Enchantments are a registry of data from 1.21. */
    public static void enchant(ServerLevel level, ItemStack stack, ResourceKey<Enchantment> enchantment, int enchantmentLevel) {
        Holder<Enchantment> holder = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(enchantment);
        stack.enchant(holder, enchantmentLevel);
    }

    /**
     * The attribute modifiers an item has in the hand. A component of its own from 1.20.5, which 1.21.1's
     * {@code getDefaultAttributeModifiers} doesn't read for a tool; the main hand's on 1.20.1.
     */
    @Nullable
    public static ItemAttributeModifiers heldModifiers(Item item) {
        return item.components().get(DataComponents.ATTRIBUTE_MODIFIERS);
    }

    /**
     * The armour and knockback resistance modifiers a horse wearing {@code item} has: the armour's own from 1.20.5,
     * whose body slot carries them. 1.20.1's horse armour has none, and the horse is asked.
     */
    public static ItemAttributeModifiers horseArmorModifiers(GameTestHelper helper, Item item) {
        return defaultModifiers(item);
    }

    /** Whether {@code modifiers} change {@code attribute}. They are a component of their own from 1.20.5. */
    public static boolean hasModifier(@Nullable ItemAttributeModifiers modifiers, Attribute attribute) {
        return modifiers != null && modifiers.modifiers().stream().anyMatch(e -> e.attribute().value() == attribute);
    }

    /** Whether {@code modifiers} change {@code attribute}, vanilla's attributes being registry holders from 1.20.5. */
    public static boolean hasModifier(@Nullable ItemAttributeModifiers modifiers, Holder<Attribute> attribute) {
        return hasModifier(modifiers, attribute.value());
    }

    /** Whether {@code instance} has the mod's modifier {@code id}. A modifier is known by a UUID before 1.21. */
    public static boolean hasModifier(AttributeInstance instance, Identifier id) {
        return instance.hasModifier(id);
    }

    /** The mod's modifier {@code id} on {@code instance}, or null. A modifier is known by a UUID before 1.21. */
    @Nullable
    public static AttributeModifier getModifier(AttributeInstance instance, Identifier id) {
        return instance.getModifier(id);
    }

    /** Whether {@code item} is a tool, which 1.20.5 gave a tool component of its own. */
    public static boolean isTool(Item item) {
        return item.components().get(DataComponents.TOOL) != null;
    }

    /** A vanilla loot table by its path, e.g. {@code chests/village/village_weaponsmith}. Loot tables are a registry from 1.20.5. */
    public static LootTable lootTable(ServerLevel level, String path) {
        return level.getServer().reloadableRegistries().getLootTable(ResourceKey.create(Registries.LOOT_TABLE, vanillaId(path)));
    }

    /** The loot table of a trial chamber vault's rewards. Empty before 1.21, which brought trial chambers. */
    public static Optional<String> trialVaultRewards() {
        return Optional.of("chests/trial_chambers/reward");
    }

    /** A crafting grid {@code width} by {@code height} holding {@code items} row by row, as a recipe matches it. */
    public static CraftingInput craftingInput(int width, int height, List<ItemStack> items) {
        return CraftingInput.of(width, height, items);
    }

    /** One stack, as a furnace or a stonecutter matches it. */
    public static SingleRecipeInput singleInput(ItemStack item) {
        return new SingleRecipeInput(item);
    }

    /** The first recipe of {@code type} that takes {@code input}, with its id. A 1.20.1 recipe matches a container. */
    public static <I extends RecipeInput, T extends Recipe<I>> Optional<RecipeHolder<T>> recipeFor(RecipeManager recipes,
            RecipeType<T> type, I input, Level level) {
        return recipes.getRecipeFor(type, input, level);
    }

    /** Whether {@code recipe} takes {@code input}. A 1.20.1 recipe matches a container rather than a recipe input. */
    public static <I extends RecipeInput> boolean matches(Recipe<I> recipe, I input, Level level) {
        return recipe.matches(input, level);
    }

    /** The advancement {@code id}, or null. 1.20.2 gave advancements a holder with their id. */
    @Nullable
    public static AdvancementHolder advancement(MinecraftServer server, Identifier id) {
        return server.getAdvancements().get(id);
    }

    /**
     * A buffer the raw lead settings can be written to and read back from, as they go to a client. 1.20.5's payloads
     * write to a buffer that carries the registries.
     */
    public static RegistryFriendlyByteBuf wire(ServerLevel level) {
        return new RegistryFriendlyByteBuf(Unpooled.buffer(), level.registryAccess());
    }

    /** Writes {@code settings} to {@code wire}. A payload has a stream codec from 1.20.5. */
    public static void writeSettings(RegistryFriendlyByteBuf wire, LeadSettingsPayload settings) {
        LeadSettingsPayload.CODEC.encode(wire, settings);
    }

    /** Reads the raw lead settings from {@code wire}. A payload has a stream codec from 1.20.5. */
    public static LeadSettingsPayload readSettings(RegistryFriendlyByteBuf wire) {
        return LeadSettingsPayload.CODEC.decode(wire);
    }
}
