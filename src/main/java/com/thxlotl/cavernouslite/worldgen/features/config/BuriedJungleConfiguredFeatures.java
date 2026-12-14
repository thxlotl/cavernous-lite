package com.thxlotl.cavernouslite.worldgen.features.config;

import com.thxlotl.cavernouslite.tag.ModBlockTags;
import com.thxlotl.cavernouslite.worldgen.features.CLFeatureUtil;
import com.thxlotl.cavernouslite.worldgen.features.ModBlockStateProviders;
import com.thxlotl.cavernouslite.worldgen.features.ModConfiguredFeatures;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.BiasedToBottomInt;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.CherryFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.SimpleStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.LeaveVineDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TrunkVineDecorator;
import net.minecraft.world.level.levelgen.feature.trunkplacers.UpwardsBranchingTrunkPlacer;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.List;

public class BuriedJungleConfiguredFeatures {

    // Feature Declarations
    public static final ResourceKey<Feature> MUD_POOL = ModConfiguredFeatures.registerKey("mud_pool");
    public static final ResourceKey<Feature> BIG_DRIPLEAF = ModConfiguredFeatures.registerKey("big_dripleaf");
    public static final ResourceKey<Feature> SMALL_DRIPLEAF = ModConfiguredFeatures.registerKey("small_dripleaf");
    public static final ResourceKey<Feature> TREE = ModConfiguredFeatures.registerKey("jungle_tree");
    public static final ResourceKey<Feature> RED_TREE = ModConfiguredFeatures.registerKey("jungle_tree_red");
    public static final ResourceKey<Feature> VEGETATION = ModConfiguredFeatures.registerKey("jungle_vegetation");
    public static final ResourceKey<Feature> COARSE_DIRT_PATCH = ModConfiguredFeatures.registerKey("coarse_dirt_patch");

    public static void bootstrap(BootstrapContext<Feature> context) {

        // Registries
        HolderGetter<BlockStateProvider> blockStateProviders = context.lookup(Registries.BLOCK_STATE_PROVIDER);
        HolderGetter<Block> blocks = context.lookup(Registries.BLOCK);
        HolderGetter<Feature> features = context.lookup(Registries.FEATURE);

        // BIG DRIPLEAF
        // Uses boolean selectors to randomize direction of placement
        context.register(
                BIG_DRIPLEAF,
                new RandomBooleanSelectorFeature(
                        PlacementUtils.inlinePlaced(
                                new RandomBooleanSelectorFeature(
                                        dripleaf(Direction.NORTH),
                                        dripleaf(Direction.SOUTH)
                                )
                        ),
                        PlacementUtils.inlinePlaced(
                                new RandomBooleanSelectorFeature(
                                        dripleaf(Direction.EAST),
                                        dripleaf(Direction.WEST)
                                )
                        )
                )
        );

        // SMALL DRIPLEAF
        // Uses boolean selectors to randomize direction
        context.register(
                SMALL_DRIPLEAF,
                new RandomBooleanSelectorFeature(
                        PlacementUtils.inlinePlaced(
                                new RandomBooleanSelectorFeature(
                                        smallDripleaf(Direction.NORTH),
                                        smallDripleaf(Direction.SOUTH)
                                )
                        ),
                        PlacementUtils.inlinePlaced(
                                new RandomBooleanSelectorFeature(
                                        smallDripleaf(Direction.EAST),
                                        smallDripleaf(Direction.WEST)
                                )
                        )
                )
        );

        // MUD POOL
        // Waterlogged mud vegetation pool
        context.register(
                MUD_POOL,
                new WaterloggedVegetationPatchFeature(
                        blocks.getOrThrow(ModBlockTags.MUD),
                        CLFeatureUtil.simpleBlockStateProviderHolder(Blocks.MUD),
                        PlacementUtils.inlinePlaced(
                                new WeightedRandomSelectorFeature(
                                        WeightedList.of(
                                                CLFeatureUtil.weighted(features.getOrThrow(BIG_DRIPLEAF), 3),
                                                CLFeatureUtil.weighted(features.getOrThrow(SMALL_DRIPLEAF), 7)
                                        )
                                )
                        ),
                        CaveSurface.FLOOR,
                        ConstantInt.of(2),
                        0.8f,
                        5,
                        0.35f,
                        UniformInt.of(1, 2),
                        0.55f
                )
        );


        // TREE
        // Normal jungle tree
        context.register(
                TREE,
                (new TreeFeature.Builder(
                        new SimpleStateProvider(Blocks.MANGROVE_LOG.defaultBlockState()),
                        new UpwardsBranchingTrunkPlacer(
                                3, 3, 6,
                                ConstantInt.of(1),
                                0,
                                ConstantInt.of(0),
                                blocks.getOrThrow(ModBlockTags.JUNGLE_BRANCH_CAN_GROW_THROUGH)
                        ),
                        new SimpleStateProvider(Blocks.AZALEA_LEAVES.defaultBlockState()),
                        new CherryFoliagePlacer(
                                ConstantInt.of(3),
                                ConstantInt.of(0),
                                ConstantInt.of(5),
                                0.001f,
                                0.2f,
                                0.55f,
                                0.5f
                        ),
                        new TwoLayersFeatureSize(0, 0, 0),
                        CLFeatureUtil.simpleBlockStateProviderHolder(Blocks.MOSS_BLOCK)
                ))
                        .decorators(List.of(
                                new LeaveVineDecorator(0.2f),
                                new TrunkVineDecorator()
                        ))
                        .ignoreVines()
                        .build()
        );

        // RED TREE
        // Red jungle tree
        context.register(
                RED_TREE,
                (new TreeFeature.Builder(
                        new SimpleStateProvider(Blocks.STRIPPED_MANGROVE_LOG.defaultBlockState()),
                        new UpwardsBranchingTrunkPlacer(
                                4, 1, 5,
                                UniformInt.of(2, 5),
                                0.5f,
                                UniformInt.of(2, 5),
                                blocks.getOrThrow(ModBlockTags.JUNGLE_BRANCH_CAN_GROW_THROUGH)
                        ),
                        new SimpleStateProvider(Blocks.ACACIA_LEAVES.defaultBlockState()),
                        new CherryFoliagePlacer(
                                ConstantInt.of(2),
                                ConstantInt.of(1),
                                ConstantInt.of(4),
                                0.001f,
                                0.5f,
                                0.5f,
                                0.25f
                        ),
                        new TwoLayersFeatureSize(0, 0, 0),
                        CLFeatureUtil.simpleBlockStateProviderHolder(Blocks.MOSS_BLOCK)
                ))
                        .ignoreVines()
                        .build()
        );

        // JUNGLE VEGETATION
        // Simple vegetation with ferns & bushes
        context.register(
                VEGETATION,
                new SimpleBlockFeature(blockStateProviders.getOrThrow(ModBlockStateProviders.JUNGLE_VEGETATION))
        );

        // COARSE DIRT PATCH
        // Splotches of coarse dirt on the ground
        context.register(
                COARSE_DIRT_PATCH,
                CLFeatureUtil.groundSplotch(
                        blocks.getOrThrow(ModBlockTags.MOSS_BLOCK),
                        Blocks.COARSE_DIRT,
                        2, 3
                )
        );
    }


    // Helper Functions

    // Dripleaf by direction
    private static Holder<PlacedFeature> dripleaf(Direction direction) {

        return PlacementUtils.inlinePlaced(Holder.direct(new BlockColumnFeature(
                List.of(
                        BlockColumnFeature.layer(BiasedToBottomInt.of(1, 8), new SimpleStateProvider(Blocks.BIG_DRIPLEAF_STEM.defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, direction))),
                        BlockColumnFeature.layer(ConstantInt.of(1), new SimpleStateProvider(Blocks.BIG_DRIPLEAF.defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, direction)))
                ),
                Direction.UP,
                BlockPredicate.matchesBlocks(Blocks.AIR, Blocks.WATER),
                true
        )));
    }

    // Small dripleaf by direction
    private static Holder<PlacedFeature> smallDripleaf(Direction direction) {

        return PlacementUtils.inlinePlaced(
                new SimpleBlockFeature(
                        new SimpleStateProvider(Blocks.SMALL_DRIPLEAF.defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, direction))
                )
        );
    }

}
