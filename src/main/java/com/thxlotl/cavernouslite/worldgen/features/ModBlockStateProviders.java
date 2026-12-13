package com.thxlotl.cavernouslite.worldgen.features;

import com.thxlotl.cavernouslite.CavernousLite;
import com.thxlotl.cavernouslite.util.WeightedBlockState;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.stateproviders.*;

public interface ModBlockStateProviders {

    ResourceKey<BlockStateProvider> ARID_VEGETATION = key("arid_vegetation");
    ResourceKey<BlockStateProvider> JUNGLE_VEGETATION = key("jungle_vegetation");
    ResourceKey<BlockStateProvider> FUNGAL_MOSS_VEGETATION = key("fungal_moss_vegetation");
    ResourceKey<BlockStateProvider> MYCELIUM_VEGETATION = key("mycelium_vegetation");

    static void bootstrap(BootstrapContext<BlockStateProvider> context) {

        // Arid Vegetation
        context.register(
                ARID_VEGETATION,
                createWeightedStateProvider(
                        WeightedBlockState.of(Blocks.SHORT_DRY_GRASS.defaultBlockState(), 20),
                        WeightedBlockState.of(Blocks.TALL_DRY_GRASS.defaultBlockState(), 5),
                        WeightedBlockState.of(Blocks.DEAD_BUSH.defaultBlockState(), 1)
                )
        );

        // Jungle Vegetation
        context.register(
                JUNGLE_VEGETATION,
                createWeightedStateProvider(
                        WeightedBlockState.of(Blocks.BUSH.defaultBlockState(), 10),
                        WeightedBlockState.of(Blocks.FERN.defaultBlockState(), 4)
                )
        );

        // Fungal Moss Vegetation
        context.register(
                FUNGAL_MOSS_VEGETATION,
                createWeightedStateProvider(
                        WeightedBlockState.of(Blocks.FERN.defaultBlockState(), 2),
                        WeightedBlockState.of(Blocks.MOSS_CARPET.defaultBlockState(), 2),
                        WeightedBlockState.of(Blocks.SHORT_GRASS.defaultBlockState(), 12),
                        WeightedBlockState.of(Blocks.RED_MUSHROOM.defaultBlockState(), 2),
                        WeightedBlockState.of(Blocks.BROWN_MUSHROOM.defaultBlockState(), 2)
                )
        );

        // Fungal Mycelium Vegetation
        context.register(
                MYCELIUM_VEGETATION,
                createWeightedStateProvider(
                        WeightedBlockState.of(Blocks.WARPED_ROOTS.defaultBlockState(), 3),
                        WeightedBlockState.of(Blocks.CRIMSON_FUNGUS.defaultBlockState(), 3),
                        WeightedBlockState.of(Blocks.CRIMSON_ROOTS.defaultBlockState(), 20)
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
