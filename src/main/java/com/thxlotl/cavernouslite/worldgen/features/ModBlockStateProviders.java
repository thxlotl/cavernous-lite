package com.thxlotl.cavernouslite.worldgen.features;

import com.thxlotl.cavernouslite.CavernousLite;
import com.thxlotl.cavernouslite.util.WeightedBlockState;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.InclusiveRange;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CaveVines;
import net.minecraft.world.level.block.CaveVinesBlock;
import net.minecraft.world.level.block.MangrovePropaguleBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.SimpleBlockFeature;
import net.minecraft.world.level.levelgen.feature.stateproviders.*;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

import java.util.List;

public interface ModBlockStateProviders {

    ResourceKey<BlockStateProvider> ARID_PATCH = key("arid_patch");
    ResourceKey<BlockStateProvider> JUNGLE_PATCH = key("jungle_patch");

    static void bootstrap(BootstrapContext<BlockStateProvider> context) {

        // Arid Patch
        context.register(
                ARID_PATCH,
                createWeightedStateProvider(
                        WeightedBlockState.of(Blocks.SHORT_DRY_GRASS.defaultBlockState(), 20),
                        WeightedBlockState.of(Blocks.TALL_DRY_GRASS.defaultBlockState(), 5),
                        WeightedBlockState.of(Blocks.DEAD_BUSH.defaultBlockState(), 1)
                )
        );

        // Jungle Patch
        context.register(
                JUNGLE_PATCH,
                createWeightedStateProvider(
                        WeightedBlockState.of(Blocks.BUSH.defaultBlockState(), 10),
                        WeightedBlockState.of(Blocks.FERN.defaultBlockState(), 4)
                )
        );

    }

    private static ResourceKey<BlockStateProvider> key(String id) {
        return ResourceKey.create(Registries.BLOCK_STATE_PROVIDER, Identifier.fromNamespaceAndPath(CavernousLite.MODID, id));
    }

    private static WeightedStateProvider createWeightedStateProvider(WeightedBlockState... weightedBlockStates){

        WeightedList.Builder<BlockState> listBuilder = WeightedList.builder();
        for (WeightedBlockState wbs : weightedBlockStates) {
            listBuilder.add(wbs.state, wbs.weight);
        }
        return new WeightedStateProvider(listBuilder.build());

    }


}
