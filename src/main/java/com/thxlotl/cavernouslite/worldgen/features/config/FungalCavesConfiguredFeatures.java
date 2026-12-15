package com.thxlotl.cavernouslite.worldgen.features.config;

import com.thxlotl.cavernouslite.tag.ModBlockTags;
import com.thxlotl.cavernouslite.worldgen.features.CLFeatureUtil;
import com.thxlotl.cavernouslite.worldgen.features.ModBlockStateProviders;
import com.thxlotl.cavernouslite.worldgen.features.ModConfiguredFeatures;
import net.minecraft.core.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.blockpredicates.AllOfPredicate;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.AcaciaFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.AttachedToLeavesDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.LeaveVineDecorator;
import net.minecraft.world.level.levelgen.feature.trunkplacers.CherryTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.ForkingTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.EnvironmentScanPlacement;
import net.minecraft.world.level.levelgen.placement.OffsetPlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.ArrayList;
import java.util.List;

public class FungalCavesConfiguredFeatures {

    // Static block state references
    private static final BlockState mossCarpet = Blocks.MOSS_CARPET.defaultBlockState();
    private static final BlockState shortGrass = Blocks.SHORT_GRASS.defaultBlockState();
    private static final BlockState shortFern = Blocks.FERN.defaultBlockState();
    private static final BlockState brownMushroom = Blocks.BROWN_MUSHROOM.defaultBlockState();
    private static final BlockState redMushroom = Blocks.RED_MUSHROOM.defaultBlockState();
    private static final BlockState crimsonFungus = Blocks.CRIMSON_FUNGUS.defaultBlockState();
    private static final BlockState crimsonRoots = Blocks.CRIMSON_ROOTS.defaultBlockState();
    private static final BlockState warpedRoots = Blocks.WARPED_ROOTS.defaultBlockState();

    // Feature Declarations
    public static final ResourceKey<Feature> MOSS_VEGETATION = ModConfiguredFeatures.registerKey("fungal_moss_vegetation");
    public static final ResourceKey<Feature> MOSS_PATCH = ModConfiguredFeatures.registerKey("fungal_moss_patch");
    public static final ResourceKey<Feature> MYCELIUM_VEGETATION = ModConfiguredFeatures.registerKey("fungal_mycelium_vegetation");
    public static final ResourceKey<Feature> MYCELIUM_PATCH = ModConfiguredFeatures.registerKey("fungal_mycelium_patch");
    public static final ResourceKey<Feature> BROWN_1 = ModConfiguredFeatures.registerKey("fungal_tree_brown_1");
    public static final ResourceKey<Feature> RED_1 = ModConfiguredFeatures.registerKey("fungal_tree_red_1");
    public static final ResourceKey<Feature> BROWN_2 = ModConfiguredFeatures.registerKey("fungal_tree_brown_2");
    public static final ResourceKey<Feature> RED_2 = ModConfiguredFeatures.registerKey("fungal_tree_red_2");
    public static final ResourceKey<Feature> GLOWSHROOM = ModConfiguredFeatures.registerKey("glowshroom");
    public static final ResourceKey<Feature> FLIPPED_SHROOM_CAP = ModConfiguredFeatures.registerKey("flipped_shroom_cap");
    public static final ResourceKey<Feature> FLIPPED_SHROOM_STEM = ModConfiguredFeatures.registerKey("flipped_shroom_stem");
    public static final ResourceKey<Feature> FLIPPED_SHROOM = ModConfiguredFeatures.registerKey("flipped_shroom");

    public static void bootstrap(BootstrapContext<Feature> context) {

        // Registries
        HolderGetter<Block> blocks = context.lookup(Registries.BLOCK);
        HolderGetter<BlockStateProvider> blockStateProviders = context.lookup(Registries.BLOCK_STATE_PROVIDER);
        HolderGetter<Feature> features = context.lookup(Registries.FEATURE);

        // MOSS VEGETATION
        // Vegetation block for on top of moss
        context.register(
                MOSS_VEGETATION,
                new SimpleBlockFeature(blockStateProviders.getOrThrow(ModBlockStateProviders.FUNGAL_MOSS_VEGETATION))
        );

        // MOSS PATCH
        // Patch of moss with vegetation on it
        context.register(
                MOSS_PATCH,
                CLFeatureUtil.simpleVegetationPatch(
                        context,
                        blocks.getOrThrow(ModBlockTags.MOSS_BLOCK),
                        Blocks.MOSS_BLOCK,
                        MOSS_VEGETATION,
                        0.5f,
                        2, 3
                )
        );

        // MYCELIUM VEGETATION
        // Vegetation block for on top of mycelium
        context.register(
                MYCELIUM_VEGETATION,
                new SimpleBlockFeature(blockStateProviders.getOrThrow(ModBlockStateProviders.MYCELIUM_VEGETATION))
        );

        // MYCELIUM PATCH
        // Patch of mycelium with vegetation on it
        context.register(
                MYCELIUM_PATCH,
                CLFeatureUtil.simpleVegetationPatch(
                        context,
                        blocks.getOrThrow(ModBlockTags.MYCELIUM),
                        Blocks.MYCELIUM,
                        MYCELIUM_VEGETATION,
                        0.1f,
                        2, 4
                )
        );

        // GIANT MUSHROOMS
        // There are two trunk types and 2 cap types
        registerForkingMushroom(context, BROWN_1, Blocks.BROWN_MUSHROOM_BLOCK);
        registerForkingMushroom(context, RED_1, Blocks.RED_MUSHROOM_BLOCK);
        registerCherryTrunkMushroom(context, BROWN_2, Blocks.BROWN_MUSHROOM_BLOCK);
        registerCherryTrunkMushroom(context, RED_2, Blocks.RED_MUSHROOM_BLOCK);

        // GLOWSHROOM
        // Giant shroomlight capped mushroom tree
        context.register(
                GLOWSHROOM,
                new TreeFeature.Builder(
                        CLFeatureUtil.simpleBlockStateProvider(Blocks.MUSHROOM_STEM),
                        new StraightTrunkPlacer(4, 1, 4),
                        CLFeatureUtil.simpleBlockStateProvider(Blocks.SHROOMLIGHT),
                        new AcaciaFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(0, 0, 0),
                        CLFeatureUtil.simpleBlockStateProviderHolder(Blocks.MOSS_BLOCK)
                )
                        .ignoreVines()
                        .build()
        );

        // FLIPPED SHROOM STEM
        // Stem pillar of flipped shroom
        List<Block> air = List.of(Blocks.AIR);
        context.register(
                FLIPPED_SHROOM_STEM,
                new BlockColumnFeature(
                        List.of(
                                BlockColumnFeature.layer(UniformInt.of(4, 10), CLFeatureUtil.simpleBlockStateProvider(Blocks.MUSHROOM_STEM)),
                                BlockColumnFeature.layer(ConstantInt.of(1), CLFeatureUtil.simpleBlockStateProvider(Blocks.CONCRETE.red()))
                        ),
                        Direction.DOWN,
                        new AllOfPredicate(List.of(
                                BlockPredicate.matchesBlocks(new Vec3i(0, 0, 0), air),
                                BlockPredicate.matchesBlocks(new Vec3i(-1, -2, -1), air),
                                BlockPredicate.matchesBlocks(new Vec3i(-1, -2, 1), air),
                                BlockPredicate.matchesBlocks(new Vec3i(1, -2, 1), air),
                                BlockPredicate.matchesBlocks(new Vec3i(1, -2, -1), air)
                        )),
                        true
                )
        );
        // FLIPPED SHROOM CAP
        // Cap block of the flipshroom
        Block capBlock = Blocks.BROWN_MUSHROOM_BLOCK;
        List<Holder<PlacedFeature>> capPlacements = new ArrayList<>();
        for (int i = -2; i < 3; i++) {
            for (int j = -2; j < 3; j++) {

                if (!(Math.abs(i) == 2 && Math.abs(j) == 2)) {

                    capPlacements.add(
                            PlacementUtils.inlinePlaced(
                                    new SimpleBlockFeature(CLFeatureUtil.simpleBlockStateProvider(capBlock)),
                                    OffsetPlacement.of(i, 0, j),
                                    BlockPredicateFilter.forPredicate(BlockPredicate.matchesBlocks(Blocks.AIR, Blocks.CONCRETE.red()))
                                    )
                    );

                }

            }
        }
        context.register(
                FLIPPED_SHROOM_CAP,
                new OverlayFeature(HolderSet.direct(capPlacements))
        );

        // FLIPPED SHROOM
        // Mushes the other two bits together
        context.register(
                FLIPPED_SHROOM,
                new OverlayFeature(
                HolderSet.direct(
                        PlacementUtils.inlinePlaced(
                                features.getOrThrow(FLIPPED_SHROOM_STEM)
                        ),
                        PlacementUtils.inlinePlaced(
                                features.getOrThrow(FLIPPED_SHROOM_CAP),
                                EnvironmentScanPlacement.scanningFor(
                                        Direction.DOWN,
                                        BlockPredicate.matchesBlocks(new Vec3i(0, 0, 0), List.of(Blocks.CONCRETE.red())),
                                        32
                                )
                        )
                )
                )
        );



//        FeatureUtils.register(context, FLIPPED_SHROOM_CAP, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(SimpleStateProvider.simple(Blocks.BROWN_MUSHROOM_BLOCK)));
////        FeatureUtils.register(context, FLIPPED_SHROOM_CAP, Feature.RANDOM_PATCH, new RandomPatchConfiguration(200, 2, 1, PlacementUtils.inlinePlaced(
////                Holder.direct(new ConfiguredFeature<>(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(SimpleStateProvider.simple(Blocks.BROWN_MUSHROOM_BLOCK)))),
////                BlockPredicateFilter.forPredicate(BlockPredicate.allOf(
////                        BlockPredicate.matchesBlocks(Vec3i.ZERO, Blocks.AIR),
////                        BlockPredicate.anyOf(
////                                BlockPredicate.matchesBlocks(new Vec3i(-1, 0, 2), Blocks.RED_CONCRETE),
////                                BlockPredicate.matchesBlocks(new Vec3i(0, 0, 2), Blocks.RED_CONCRETE),
////                                BlockPredicate.matchesBlocks(new Vec3i(1, 0, 2), Blocks.RED_CONCRETE),
////
////                                BlockPredicate.matchesBlocks(new Vec3i(-2, 0, 1), Blocks.RED_CONCRETE),
////                                BlockPredicate.matchesBlocks(new Vec3i(-1, 0, 1), Blocks.RED_CONCRETE),
////                                BlockPredicate.matchesBlocks(new Vec3i(0, 0, 1), Blocks.RED_CONCRETE),
////                                BlockPredicate.matchesBlocks(new Vec3i(1, 0, 1), Blocks.RED_CONCRETE),
////                                BlockPredicate.matchesBlocks(new Vec3i(2, 0, 1), Blocks.RED_CONCRETE),
////
////                                BlockPredicate.matchesBlocks(new Vec3i(-2, 0, 0), Blocks.RED_CONCRETE),
////                                BlockPredicate.matchesBlocks(new Vec3i(-1, 0, 0), Blocks.RED_CONCRETE),
////                                BlockPredicate.matchesBlocks(new Vec3i(1, 0, 0), Blocks.RED_CONCRETE),
////                                BlockPredicate.matchesBlocks(new Vec3i(2, 0, 0), Blocks.RED_CONCRETE),
////
////                                BlockPredicate.matchesBlocks(new Vec3i(-2, 0, -1), Blocks.RED_CONCRETE),
////                                BlockPredicate.matchesBlocks(new Vec3i(-1, 0, -1), Blocks.RED_CONCRETE),
////                                BlockPredicate.matchesBlocks(new Vec3i(0, 0, -1), Blocks.RED_CONCRETE),
////                                BlockPredicate.matchesBlocks(new Vec3i(1, 0, -1), Blocks.RED_CONCRETE),
////                                BlockPredicate.matchesBlocks(new Vec3i(2, 0, -1), Blocks.RED_CONCRETE),
////
////                                BlockPredicate.matchesBlocks(new Vec3i(-1, 0, -2), Blocks.RED_CONCRETE),
////                                BlockPredicate.matchesBlocks(new Vec3i(0, 0, -2), Blocks.RED_CONCRETE),
////                                BlockPredicate.matchesBlocks(new Vec3i(1, 0, -2), Blocks.RED_CONCRETE)
////                        )
////                ))
////        )));
//        FeatureUtils.register(context, FLIPPED_SHROOM_STEM, Feature.BLOCK_COLUMN, new BlockColumnConfiguration(
//                List.of(
//                        new BlockColumnConfiguration.Layer(UniformInt.of(4, 10), SimpleStateProvider.simple(Blocks.MUSHROOM_STEM)),
//                        new BlockColumnConfiguration.Layer(ConstantInt.of(1), SimpleStateProvider.simple(Blocks.CONCRETE.red()))
//                ),
//                Direction.DOWN,
//                BlockPredicate.allOf(
//                        BlockPredicate.matchesBlocks(new Vec3i(0, 0, 0), Blocks.AIR),
//                        BlockPredicate.matchesBlocks(new Vec3i(-1, -2, -1), Blocks.AIR),
//                        BlockPredicate.matchesBlocks(new Vec3i(-1, -2, 1), Blocks.AIR),
//                        BlockPredicate.matchesBlocks(new Vec3i(1, -2, 1), Blocks.AIR),
//                        BlockPredicate.matchesBlocks(new Vec3i(1, -2, -1), Blocks.AIR)
//                ),
//                true
//        ));



    }

    // Helper functions
    // Create mushroom tree features by cap block and trunk design

    private static void registerForkingMushroom(BootstrapContext<Feature> context, ResourceKey<Feature> key, Block capBlock) {

        TreeFeature feature = new TreeFeature.Builder(
                CLFeatureUtil.simpleBlockStateProvider(Blocks.MUSHROOM_STEM),
                new ForkingTrunkPlacer(3, 2, 3),
                CLFeatureUtil.simpleBlockStateProvider(capBlock),
                new AcaciaFoliagePlacer(ConstantInt.of(1), ConstantInt.of(0)),
                new TwoLayersFeatureSize(0, 0, 0),
                CLFeatureUtil.simpleBlockStateProviderHolder(Blocks.MOSS_BLOCK)
        )
                .decorators(List.of(
                        new AttachedToLeavesDecorator(
                                1,
                                0,
                                0,
                                CLFeatureUtil.simpleBlockStateProviderHolder(Blocks.MOSS_CARPET),
                                1,
                                List.of(Direction.UP)
                        ),
                        new LeaveVineDecorator(0.25f)
                ))
                .ignoreVines()
                .build();

        context.register(key, feature);
    }

    private static void registerCherryTrunkMushroom(BootstrapContext<Feature> context, ResourceKey<Feature> key, Block capBlock) {

        TreeFeature feature = new TreeFeature.Builder(
                CLFeatureUtil.simpleBlockStateProvider(Blocks.MUSHROOM_STEM),
                new CherryTrunkPlacer(
                        6, 2, 3,
                        new WeightedListInt(
                                WeightedList.<IntProvider>builder()
                                        .add(ConstantInt.of(2), 2)
                                        .add(ConstantInt.of(3), 5)
                                        .build()
                        ),
                        BiasedToBottomInt.of(3, 5),
                        UniformInt.of(-6, -5),
                        UniformInt.of(-2, 0)
                ),
                CLFeatureUtil.simpleBlockStateProvider(capBlock),
                new AcaciaFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0)),
                new TwoLayersFeatureSize(0, 0, 0),
                CLFeatureUtil.simpleBlockStateProviderHolder(Blocks.MOSS_BLOCK)
        )
                .decorators(List.of(
                        new AttachedToLeavesDecorator(
                                1,
                                0,
                                0,
                                CLFeatureUtil.simpleBlockStateProviderHolder(Blocks.MOSS_CARPET),
                                1,
                                List.of(Direction.UP)
                        ),
                        new LeaveVineDecorator(0.25f)
                ))
                .ignoreVines()
                .build();

        context.register(key, feature);
    }

}
