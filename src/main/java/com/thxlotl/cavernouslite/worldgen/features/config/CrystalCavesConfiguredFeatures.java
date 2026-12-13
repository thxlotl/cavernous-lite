package com.thxlotl.cavernouslite.worldgen.features.config;

import com.thxlotl.cavernouslite.tag.ModBlockTags;
import com.thxlotl.cavernouslite.util.CFeatureUtil;
import com.thxlotl.cavernouslite.util.WeightedBlockState;
import com.thxlotl.cavernouslite.worldgen.features.FeatureUtil2;
import com.thxlotl.cavernouslite.worldgen.features.ModConfiguredFeatures;
import net.minecraft.core.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.GeodeBlockSettings;
import net.minecraft.world.level.levelgen.GeodeCrackSettings;
import net.minecraft.world.level.levelgen.GeodeLayerSettings;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.GeodeFeature;
import net.minecraft.world.level.levelgen.feature.SimpleBlockFeature;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.RandomSpreadFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.SimpleStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.ForkingTrunkPlacer;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;

public class CrystalCavesConfiguredFeatures {

    // Feature Declarations
    public static final ResourceKey<Feature> BUD_UP = ModConfiguredFeatures.registerKey("bud_up");
    public static final ResourceKey<Feature> BUD_DOWN = ModConfiguredFeatures.registerKey("bud_down");
    public static final ResourceKey<Feature> BUD_NORTH = ModConfiguredFeatures.registerKey("bud_north");
    public static final ResourceKey<Feature> BUD_EAST  = ModConfiguredFeatures.registerKey("bud_east");
    public static final ResourceKey<Feature> BUD_SOUTH = ModConfiguredFeatures.registerKey("bud_south");
    public static final ResourceKey<Feature> BUD_WEST  = ModConfiguredFeatures.registerKey("bud_west");
    public static final ResourceKey<Feature> BIG_GEODE  = ModConfiguredFeatures.registerKey("big_geode");

    // Block State Declarations
    public static final BlockState smallBud = Blocks.SMALL_AMETHYST_BUD.defaultBlockState();
    public static final BlockState medBud = Blocks.MEDIUM_AMETHYST_BUD.defaultBlockState();
    public static final BlockState largeBud = Blocks.LARGE_AMETHYST_BUD.defaultBlockState();
    public static final BlockState cluster = Blocks.AMETHYST_CLUSTER.defaultBlockState();

    public static void bootstrap(BootstrapContext<Feature> context) {

        // Registries
        HolderGetter<Block> blocks = context.lookup(Registries.BLOCK);

        // Register wall crystal features
        registerCrystalFeature(context, BUD_UP, Direction.UP);
        registerCrystalFeature(context, BUD_DOWN, Direction.DOWN);
        registerCrystalFeature(context, BUD_NORTH, Direction.NORTH);
        registerCrystalFeature(context, BUD_EAST, Direction.EAST);
        registerCrystalFeature(context, BUD_SOUTH, Direction.SOUTH);
        registerCrystalFeature(context, BUD_WEST, Direction.WEST);

        // BIG GEODE
        // A big geode
        context.register(
                BIG_GEODE,
                new GeodeFeature(
                        new GeodeBlockSettings(
                                FeatureUtil2.simpleBlockStateProviderHolder(Blocks.AIR),
                                FeatureUtil2.simpleBlockStateProviderHolder(Blocks.AMETHYST_BLOCK),
                                FeatureUtil2.simpleBlockStateProviderHolder(Blocks.BUDDING_AMETHYST),
                                FeatureUtil2.simpleBlockStateProviderHolder(Blocks.CALCITE),
                                FeatureUtil2.simpleBlockStateProviderHolder(Blocks.SMOOTH_BASALT),
                                List.of(
                                        smallBud,
                                        medBud,
                                        largeBud,
                                        cluster
                                ),
                                blocks.getOrThrow(BlockTags.FEATURES_CANNOT_REPLACE),
                                blocks.getOrThrow(BlockTags.GEODE_INVALID_BLOCKS)
                        ),
                        new GeodeLayerSettings(2.55, 3.3, 4.8, 6.3),
                        new GeodeCrackSettings(0.95, 3, 2),
                        0.4f,
                        0.09f,
                        true,
                        UniformInt.of(5, 6),
                        UniformInt.of(3, 4),
                        UniformInt.of(1, 2),
                        -16,
                        16,
                        0.05,
                        1
                )
        );

    }

    // Helper function to register crystal bud wall feature by direction
    private static void registerCrystalFeature(BootstrapContext<Feature> context, ResourceKey<Feature> key, Direction direction) {

        BlockState smallBudState = smallBud.setValue(BlockStateProperties.FACING, direction);
        BlockState medBudState = medBud.setValue(BlockStateProperties.FACING, direction);
        BlockState largeBudState = largeBud.setValue(BlockStateProperties.FACING, direction);
        BlockState clusterState = cluster.setValue(BlockStateProperties.FACING, direction);

        context.register(
                key,
                new SimpleBlockFeature(FeatureUtil2.weightedBlockStateProvider(
                        FeatureUtil2.weighted(smallBudState, 5),
                        FeatureUtil2.weighted(medBudState, 4),
                        FeatureUtil2.weighted(largeBudState, 3),
                        FeatureUtil2.weighted(clusterState, 2)
                ))
        );

    }

}
