package com.thxlotl.cavernouslite.worldgen.features.config;

import com.thxlotl.cavernouslite.tag.ModBlockTags;
import com.thxlotl.cavernouslite.worldgen.features.FeatureUtil2;
import com.thxlotl.cavernouslite.worldgen.features.ModConfiguredFeatures;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.VegetationPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FancyFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.RandomSpreadFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.SimpleStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.ForkingTrunkPlacer;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;

public class VolcanicCavesConfiguredFeatures {

    // Feature Declarations
    public static final ResourceKey<Feature> LAVA_POOL = ModConfiguredFeatures.registerKey("lava_pool");
    public static final ResourceKey<Feature> DIAMOND_EXTRA = ModConfiguredFeatures.registerKey("diamond_extra");
    public static final ResourceKey<Feature> SCORCHED_TREE = ModConfiguredFeatures.registerKey("scorched_tree");

    public static void bootstrap(BootstrapContext<Feature> context) {

        // Registries
        HolderGetter<Block> blocks = context.lookup(Registries.BLOCK);

        // LAVA POOL
        // Lava pool to fill in the magma blocks
        context.register(
                LAVA_POOL,
                new WaterloggedVegetationPatchFeature(
                        blocks.getOrThrow(ModBlockTags.MAGMA),
                        FeatureUtil2.simpleBlockStateProviderHolder(Blocks.MAGMA_BLOCK),
                        PlacementUtils.inlinePlaced(new SimpleBlockFeature(FeatureUtil2.simpleBlockStateProviderHolder(Blocks.LAVA))),
                        CaveSurface.FLOOR,
                        ConstantInt.of(1),
                        0,
                        5,
                        1f,
                        UniformInt.of(2, 6),
                        0.35f
                )
        );


        // EXTRA DIAMOND ORE
        // Adds extra diamond ore to the biome
        context.register(
                DIAMOND_EXTRA,
                new OreFeature(
                        List.of(
                                FeatureUtil2.tagMatchBlockReplacement(ModBlockTags.STONE_ORE_REPLACEABLE_UNDERGROUND, Blocks.DIAMOND_ORE.defaultBlockState()),
                                FeatureUtil2.tagMatchBlockReplacement(ModBlockTags.DEEPSLATE_ORE_REPLACEABLE_UNDERGROUND, Blocks.DEEPSLATE_DIAMOND_ORE.defaultBlockState())
                        ),
                        4,
                        0.1f
                )
        );


        // SCORCHED TREE
        // Basalt Tree
        context.register(
                SCORCHED_TREE,
                new TreeFeature.Builder(
                        FeatureUtil2.simpleBlockStateProvider(Blocks.BASALT),
                        new ForkingTrunkPlacer(4, 1, 1),
                        FeatureUtil2.simpleBlockStateProvider(Blocks.AIR),
                        new RandomSpreadFoliagePlacer(ConstantInt.of(1), ConstantInt.of(1), ConstantInt.of(1), 0),
                        new TwoLayersFeatureSize(0, 0, 0),
                        FeatureUtil2.simpleBlockStateProviderHolder(Blocks.BASALT)
                )
                        .belowTrunkProvider(FeatureUtil2.simpleBlockStateProviderHolder(Blocks.BASALT))
                        .ignoreVines()
                        .build()
        );

    }

}
