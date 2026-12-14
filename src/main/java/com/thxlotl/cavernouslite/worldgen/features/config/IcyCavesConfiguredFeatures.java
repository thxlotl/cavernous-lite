package com.thxlotl.cavernouslite.worldgen.features.config;

import com.thxlotl.cavernouslite.tag.ModBlockTags;
import com.thxlotl.cavernouslite.worldgen.features.CLFeatureUtil;
import com.thxlotl.cavernouslite.worldgen.features.ModConfiguredFeatures;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.BlockColumnFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.OreFeature;

import java.util.List;

public class IcyCavesConfiguredFeatures {

    // Feature Declarations
    public static final ResourceKey<Feature> ICE_PILLAR = ModConfiguredFeatures.registerKey("ice_pillar");
    public static final ResourceKey<Feature> DIAMOND_EXTRA = ModConfiguredFeatures.registerKey("diamond_extra_icy");

    public static void bootstrap(BootstrapContext<Feature> context) {

        // ICE PILLAR
        context.register(
                ICE_PILLAR,
                new BlockColumnFeature(
                        List.of(
                                BlockColumnFeature.layer(UniformInt.of(3, 5), CLFeatureUtil.simpleBlockStateProvider(Blocks.BLUE_ICE)),
                                BlockColumnFeature.layer(UniformInt.of(2, 3), CLFeatureUtil.simpleBlockStateProvider(Blocks.PACKED_ICE)),
                                BlockColumnFeature.layer(UniformInt.of(20, 25), CLFeatureUtil.simpleBlockStateProvider(Blocks.ICE))
                        ),
                        Direction.DOWN,
                        BlockPredicate.matchesBlocks(new Vec3i(0, 0, 0), List.of(
                                Blocks.AIR, Blocks.WATER, Blocks.ICE
                        )),
                        false
                )
        );

        // EXTRA DIAMOND ORE
        // Adds extra diamond ore to the biome
        // Covered up so that it can be seen through the ice
        context.register(
                DIAMOND_EXTRA,
                new OreFeature(
                        List.of(
                                CLFeatureUtil.tagMatchBlockReplacement(ModBlockTags.STONE_ORE_REPLACEABLE_UNDERGROUND, Blocks.DIAMOND_ORE.defaultBlockState()),
                                CLFeatureUtil.tagMatchBlockReplacement(ModBlockTags.DEEPSLATE_ORE_REPLACEABLE_UNDERGROUND, Blocks.DEEPSLATE_DIAMOND_ORE.defaultBlockState())
                        ),
                        5,
                        1f
                )
        );
    }

}
