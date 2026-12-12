package com.thxlotl.cavernouslite.worldgen.features;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.tags.TagKey;
import net.minecraft.util.random.Weighted;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.BlockReplacement;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.NoOpFeature;
import net.minecraft.world.level.levelgen.feature.VegetationPatchFeature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.SimpleStateProvider;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;

public class FeatureUtil2 {

    // Simple State Provider Holder
    public static Holder<BlockStateProvider> simpleBlockStateProviderHolder(Block block) {
        return Holder.direct(new SimpleStateProvider(block.defaultBlockState()));
    }

    // Simple State Provider
    public static BlockStateProvider simpleBlockStateProvider(Block block) {
        return new SimpleStateProvider(block.defaultBlockState());
    }

    // Creates block replacement with tag
    public static BlockReplacement tagMatchBlockReplacement(TagKey<Block> tag, BlockState state) {
        return BlockReplacement.replace(new TagMatchTest(tag), state);
    }

    // Weighted
    // Creates Weighted<T> for a weighted list (placed feature)
    public static <T> Weighted<T> weighted(T value, int weight) {
        return new Weighted<>(value, weight);
    }
    public static Weighted<Holder<PlacedFeature>> weighted(Holder<Feature> value, int weight) {
        return new Weighted<>(PlacementUtils.inlinePlaced(value), weight);
    }

    //region Vegetation Patches
    // For my style of worldgen, the design often uses very specific types of vegetation patches

    public static VegetationPatchFeature groundSplotch(HolderSet<Block> replaceable, Block block, int rMin, int rMax) {
        return new VegetationPatchFeature(
                replaceable,
                simpleBlockStateProviderHolder(block),
                PlacementUtils.inlinePlaced(Holder.direct(new NoOpFeature())),
                CaveSurface.FLOOR,
                ConstantInt.of(1),
                0f,
                6,
                0,
                UniformInt.of(rMin, rMax),
                0.75f
        );
    }

    //endregion

}
