package com.thxlotl.cavernouslite.worldgen.features.config;

import com.thxlotl.cavernouslite.tag.ModBlockTags;
import com.thxlotl.cavernouslite.worldgen.features.CLFeatureUtil;
import com.thxlotl.cavernouslite.worldgen.features.ModBlockStateProviders;
import com.thxlotl.cavernouslite.worldgen.features.ModConfiguredFeatures;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.feature.SimpleBlockFeature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.AcaciaFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FancyFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.RandomSpreadFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.SimpleStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.AttachedToLeavesDecorator;
import net.minecraft.world.level.levelgen.feature.trunkplacers.GiantTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.UpwardsBranchingTrunkPlacer;

import java.util.List;

public class AridCavesConfiguredFeatures {

    // Feature Declarations
    public static final ResourceKey<Feature> VEGETATION = ModConfiguredFeatures.registerKey("arid_vegetation_patch");
    public static final ResourceKey<Feature> HOODOO_1 = ModConfiguredFeatures.registerKey("hoodoo_1");
    public static final ResourceKey<Feature> HOODOO_2 = ModConfiguredFeatures.registerKey("hoodoo_2");
    public static final ResourceKey<Feature> GIANT_DEAD_BUSH = ModConfiguredFeatures.registerKey("giant_dead_bush");
    public static final ResourceKey<Feature> GOLD_EXTRA = ModConfiguredFeatures.registerKey("gold_extra");

    public static void bootstrap(BootstrapContext<Feature> context) {

        // Registries
        HolderGetter<BlockStateProvider> blockStateProviders = context.lookup(Registries.BLOCK_STATE_PROVIDER);
        HolderGetter<Block> blocks = context.lookup(Registries.BLOCK);

        // EXTRA GOLD ORE
        // Adds extra gold ore to the biome like the badlands
        context.register(
                GOLD_EXTRA,
                new OreFeature(
                        List.of(
                                CLFeatureUtil.tagMatchBlockReplacement(ModBlockTags.STONE_ORE_REPLACEABLE_UNDERGROUND, Blocks.GOLD_ORE.defaultBlockState()),
                                CLFeatureUtil.tagMatchBlockReplacement(ModBlockTags.DEEPSLATE_ORE_REPLACEABLE_UNDERGROUND, Blocks.DEEPSLATE_GOLD_ORE.defaultBlockState())
                        ),
                        9,
                        0f
                )
        );

        // ARID VEGETATION
        // Simple vegetation with dry grasses & dead bush
        context.register(
                VEGETATION,
                new SimpleBlockFeature(blockStateProviders.getOrThrow(ModBlockStateProviders.ARID_VEGETATION))
        );

        // HOODOO 1
        // Bigger hoodoo
        context.register(
                HOODOO_1,
                (new TreeFeature.Builder(
                        CLFeatureUtil.simpleBlockStateProvider(Blocks.TERRACOTTA),
                        new GiantTrunkPlacer(2, 4, 0),
                        CLFeatureUtil.simpleBlockStateProvider(Blocks.RED_SANDSTONE),
                        new FancyFoliagePlacer(ConstantInt.of(1), ConstantInt.of(0), 1),
                        new TwoLayersFeatureSize(0, 0, 0),
                        CLFeatureUtil.simpleBlockStateProviderHolder(Blocks.TERRACOTTA)
                ))
                        .belowTrunkProvider(CLFeatureUtil.simpleBlockStateProviderHolder(Blocks.TERRACOTTA))
                        .decorators(List.of(
                                new AttachedToLeavesDecorator(
                                        1,
                                        0,
                                        0,
                                        CLFeatureUtil.simpleBlockStateProviderHolder(Blocks.TERRACOTTA),
                                        1,
                                        List.of(
                                                Direction.UP
                                        )
                                )
                        ))
                        .ignoreVines()
                        .build()
        );

        // HOODOO 2
        // Smaller hoodoo
        context.register(
                HOODOO_2,
                (new TreeFeature.Builder(
                        new SimpleStateProvider(Blocks.TERRACOTTA.defaultBlockState()),
                        new StraightTrunkPlacer(2, 3, 0),
                        new SimpleStateProvider(Blocks.RED_SANDSTONE.defaultBlockState()),
                        new RandomSpreadFoliagePlacer(
                                ConstantInt.of(1),
                                ConstantInt.of(0),
                                UniformInt.of(1, 2),
                                256),
                        new TwoLayersFeatureSize(0, 0, 0),
                        CLFeatureUtil.simpleBlockStateProviderHolder(Blocks.TERRACOTTA)
                ))
                        .belowTrunkProvider(CLFeatureUtil.simpleBlockStateProviderHolder(Blocks.TERRACOTTA))
                        .decorators(List.of(
                                new AttachedToLeavesDecorator(
                                        1,
                                        0,
                                        0,
                                        CLFeatureUtil.simpleBlockStateProviderHolder(Blocks.TERRACOTTA),
                                        1,
                                        List.of(
                                                Direction.UP
                                        )
                                )
                        ))
                        .ignoreVines()
                        .build()
        );


        // GIANT DEAD BUSH
        // Tree sized dead bush
        context.register(
                GIANT_DEAD_BUSH,
                (new TreeFeature.Builder(
                        new SimpleStateProvider(Blocks.OAK_WOOD.defaultBlockState()),
                        new UpwardsBranchingTrunkPlacer(
                                5,
                                3,
                                0,
                                UniformInt.of(3, 4),
                                0.5f,
                                UniformInt.of(3, 4),
                                blocks.getOrThrow(BlockTags.AIR)
                        ),
                        new SimpleStateProvider(Blocks.AIR.defaultBlockState()),
                        new AcaciaFoliagePlacer(
                                ConstantInt.of(0), ConstantInt.of(0)
                        ),
                        new TwoLayersFeatureSize(0, 0, 0),
                        CLFeatureUtil.simpleBlockStateProviderHolder(Blocks.SAND)
                ))
                        .ignoreVines()
                        .build()
        );

    }

}
