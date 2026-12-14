package com.thxlotl.cavernouslite.worldgen.features.config;

import com.thxlotl.cavernouslite.tag.ModBlockTags;
import com.thxlotl.cavernouslite.worldgen.features.CLFeatureUtil;
import com.thxlotl.cavernouslite.worldgen.features.ModConfiguredFeatures;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.RandomSpreadFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.ForkingTrunkPlacer;
import net.minecraft.world.level.levelgen.placement.CaveSurface;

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
                        CLFeatureUtil.simpleBlockStateProviderHolder(Blocks.MAGMA_BLOCK),
                        PlacementUtils.inlinePlaced(new SimpleBlockFeature(CLFeatureUtil.simpleBlockStateProviderHolder(Blocks.LAVA))),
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
                                CLFeatureUtil.tagMatchBlockReplacement(ModBlockTags.STONE_ORE_REPLACEABLE_UNDERGROUND, Blocks.DIAMOND_ORE.defaultBlockState()),
                                CLFeatureUtil.tagMatchBlockReplacement(ModBlockTags.DEEPSLATE_ORE_REPLACEABLE_UNDERGROUND, Blocks.DEEPSLATE_DIAMOND_ORE.defaultBlockState())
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
                        CLFeatureUtil.simpleBlockStateProvider(Blocks.BASALT),
                        new ForkingTrunkPlacer(4, 1, 1),
                        CLFeatureUtil.simpleBlockStateProvider(Blocks.AIR),
                        new RandomSpreadFoliagePlacer(ConstantInt.of(1), ConstantInt.of(1), ConstantInt.of(1), 0),
                        new TwoLayersFeatureSize(0, 0, 0),
                        CLFeatureUtil.simpleBlockStateProviderHolder(Blocks.BASALT)
                )
                        .belowTrunkProvider(CLFeatureUtil.simpleBlockStateProviderHolder(Blocks.BASALT))
                        .ignoreVines()
                        .build()
        );

    }

}
