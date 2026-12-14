package com.thxlotl.cavernouslite.worldgen.features.config;

import com.thxlotl.cavernouslite.tag.ModBlockTags;
import com.thxlotl.cavernouslite.util.OreFeatureTypes;
import com.thxlotl.cavernouslite.worldgen.features.CLFeatureUtil;
import com.thxlotl.cavernouslite.worldgen.features.ModConfiguredFeatures;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.BlockReplacement;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.OreFeature;

import java.util.List;

public class OreConfiguredFeatures {

    /*
    These features are used in place of vanilla ore features in cavernous biomes, so that there is no overlaps
    or incompatibilities between them.
    They match vanilla generation exactly, and should be used when a biome is supposed to have normal amounts of ore.
     */

    // Prefix for ore key
    // *** I'm pretty sure this is just a remnant from porting this methodology from Unearthed
    private static final String pre = "underground";

    // Feature Declarations
    public static final ResourceKey<Feature> UNDERGROUND_ORE_COAL = ModConfiguredFeatures.oreKey(pre, OreFeatureTypes.COAL);
    public static final ResourceKey<Feature> UNDERGROUND_ORE_COAL_BURIED = ModConfiguredFeatures.oreKey(pre, OreFeatureTypes.COAL_BURIED);
    public static final ResourceKey<Feature> UNDERGROUND_ORE_COPPER_LARGE = ModConfiguredFeatures.oreKey(pre, OreFeatureTypes.COPPER_LARGE);
    public static final ResourceKey<Feature> UNDERGROUND_ORE_COPPER_SMALL = ModConfiguredFeatures.oreKey(pre, OreFeatureTypes.COPPER_SMALL);
    public static final ResourceKey<Feature> UNDERGROUND_ORE_IRON = ModConfiguredFeatures.oreKey(pre, OreFeatureTypes.IRON);
    public static final ResourceKey<Feature> UNDERGROUND_ORE_IRON_SMALL = ModConfiguredFeatures.oreKey(pre, OreFeatureTypes.IRON_SMALL);
    public static final ResourceKey<Feature> UNDERGROUND_ORE_GOLD = ModConfiguredFeatures.oreKey(pre, OreFeatureTypes.GOLD);
    public static final ResourceKey<Feature> UNDERGROUND_ORE_GOLD_BURIED = ModConfiguredFeatures.oreKey(pre, OreFeatureTypes.GOLD_BURIED);
    public static final ResourceKey<Feature> UNDERGROUND_ORE_REDSTONE = ModConfiguredFeatures.oreKey(pre, OreFeatureTypes.REDSTONE);
    public static final ResourceKey<Feature> UNDERGROUND_ORE_LAPIS = ModConfiguredFeatures.oreKey(pre, OreFeatureTypes.LAPIS);
    public static final ResourceKey<Feature> UNDERGROUND_ORE_LAPIS_BURIED = ModConfiguredFeatures.oreKey(pre, OreFeatureTypes.LAPIS_BURIED);
    public static final ResourceKey<Feature> UNDERGROUND_ORE_DIAMOND_BURIED = ModConfiguredFeatures.oreKey(pre, OreFeatureTypes.DIAMOND_BURIED);
    public static final ResourceKey<Feature> UNDERGROUND_ORE_DIAMOND_LARGE = ModConfiguredFeatures.oreKey(pre, OreFeatureTypes.DIAMOND_LARGE);
    public static final ResourceKey<Feature> UNDERGROUND_ORE_DIAMOND_MEDIUM = ModConfiguredFeatures.oreKey(pre, OreFeatureTypes.DIAMOND_MEDIUM);
    public static final ResourceKey<Feature> UNDERGROUND_ORE_DIAMOND_SMALL = ModConfiguredFeatures.oreKey(pre, OreFeatureTypes.DIAMOND_SMALL);
    public static final ResourceKey<Feature> UNDERGROUND_ORE_EMERALD = ModConfiguredFeatures.oreKey(pre, OreFeatureTypes.EMERALD);

    public static void bootstrap(BootstrapContext<Feature> context)
    {
        // Replace Tags
        TagKey<Block> stone = ModBlockTags.STONE_ORE_REPLACEABLE_UNDERGROUND;
        TagKey<Block> deepslate = ModBlockTags.DEEPSLATE_ORE_REPLACEABLE_UNDERGROUND;

        // Block Replacement Lists
        // Tells each ore what to replace stone or deepslate with
        List<BlockReplacement> coal = List.of(
                CLFeatureUtil.tagMatchBlockReplacement(stone, Blocks.COAL_ORE.defaultBlockState()),
                CLFeatureUtil.tagMatchBlockReplacement(deepslate, Blocks.DEEPSLATE_COAL_ORE.defaultBlockState())
        );
        List<BlockReplacement> copper = List.of(
                CLFeatureUtil.tagMatchBlockReplacement(stone, Blocks.COPPER_ORE.defaultBlockState()),
                CLFeatureUtil.tagMatchBlockReplacement(deepslate, Blocks.DEEPSLATE_COPPER_ORE.defaultBlockState())
        );
        List<BlockReplacement> iron = List.of(
                CLFeatureUtil.tagMatchBlockReplacement(stone, Blocks.IRON_ORE.defaultBlockState()),
                CLFeatureUtil.tagMatchBlockReplacement(deepslate, Blocks.DEEPSLATE_IRON_ORE.defaultBlockState())
        );
        List<BlockReplacement> gold = List.of(
                CLFeatureUtil.tagMatchBlockReplacement(stone, Blocks.GOLD_ORE.defaultBlockState()),
                CLFeatureUtil.tagMatchBlockReplacement(deepslate, Blocks.DEEPSLATE_GOLD_ORE.defaultBlockState())
        );
        List<BlockReplacement> redstone = List.of(
                CLFeatureUtil.tagMatchBlockReplacement(stone, Blocks.REDSTONE_ORE.defaultBlockState()),
                CLFeatureUtil.tagMatchBlockReplacement(deepslate, Blocks.DEEPSLATE_REDSTONE_ORE.defaultBlockState())
        );
        List<BlockReplacement> lapis = List.of(
                CLFeatureUtil.tagMatchBlockReplacement(stone, Blocks.LAPIS_ORE.defaultBlockState()),
                CLFeatureUtil.tagMatchBlockReplacement(deepslate, Blocks.DEEPSLATE_LAPIS_ORE.defaultBlockState())
        );
        List<BlockReplacement> diamond = List.of(
                CLFeatureUtil.tagMatchBlockReplacement(stone, Blocks.DIAMOND_ORE.defaultBlockState()),
                CLFeatureUtil.tagMatchBlockReplacement(deepslate, Blocks.DEEPSLATE_DIAMOND_ORE.defaultBlockState())
        );
        List<BlockReplacement> emerald = List.of(
                CLFeatureUtil.tagMatchBlockReplacement(stone, Blocks.EMERALD_ORE.defaultBlockState()),
                CLFeatureUtil.tagMatchBlockReplacement(deepslate, Blocks.DEEPSLATE_EMERALD_ORE.defaultBlockState())
        );

        // Register Features

        context.register(
                UNDERGROUND_ORE_COAL,
                new OreFeature(
                        coal,
                        17,
                        0.0f
                )
        );

        context.register(
                UNDERGROUND_ORE_COAL_BURIED,
                new OreFeature(
                        coal,
                        17,
                        0.5f
                )
        );

        context.register(
                UNDERGROUND_ORE_COPPER_LARGE,
                new OreFeature(
                        copper,
                        20,
                        0.0f
                )
        );

        context.register(
                UNDERGROUND_ORE_COPPER_SMALL,
                new OreFeature(
                        copper,
                        10,
                        0.0f
                )
        );

        context.register(
                UNDERGROUND_ORE_IRON,
                new OreFeature(
                        iron,
                        9,
                        0.0f
                )
        );

        context.register(
                UNDERGROUND_ORE_IRON_SMALL,
                new OreFeature(
                        iron,
                        4,
                        0.0f
                )
        );

        context.register(
                UNDERGROUND_ORE_GOLD,
                new OreFeature(
                        gold,
                        9,
                        0.0f
                )
        );

        context.register(
                UNDERGROUND_ORE_GOLD_BURIED,
                new OreFeature(
                        gold,
                        9,
                        0.5f
                )
        );

        context.register(
                UNDERGROUND_ORE_REDSTONE,
                new OreFeature(
                        redstone,
                        8,
                        0.0f
                )
        );

        context.register(
                UNDERGROUND_ORE_LAPIS,
                new OreFeature(
                        lapis,
                        7,
                        0.0f
                )
        );

        context.register(
                UNDERGROUND_ORE_LAPIS_BURIED,
                new OreFeature(
                        lapis,
                        7,
                        1.0f
                )
        );

        context.register(
                UNDERGROUND_ORE_DIAMOND_BURIED,
                new OreFeature(
                        diamond,
                        8,
                        1.0f
                )
        );

        context.register(
                UNDERGROUND_ORE_DIAMOND_LARGE,
                new OreFeature(
                        diamond,
                        12,
                        0.7f
                )
        );

        context.register(
                UNDERGROUND_ORE_DIAMOND_MEDIUM,
                new OreFeature(
                        diamond,
                        8,
                        0.5f
                )
        );

        context.register(
                UNDERGROUND_ORE_DIAMOND_SMALL,
                new OreFeature(
                        diamond,
                        4,
                        0.5f
                )
        );

        context.register(
                UNDERGROUND_ORE_EMERALD,
                new OreFeature(
                        emerald,
                        3,
                        0.0f
                )
        );
    }


}
