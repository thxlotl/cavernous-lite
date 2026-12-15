package com.thxlotl.cavernouslite.worldgen.biome.terrablender;

import com.thxlotl.cavernouslite.worldgen.biome.ModBiomeMaterialRules;
import net.minecraft.core.HolderGetter;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.material.MaterialRules;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;

public class SurfaceRuleData {

    public static MaterialRule overworld(HolderGetter<Biome> biomes) {

        MaterialRule rules = createOverworldMaterialRules(biomes);

        return rules;
    }

    private static MaterialRule createOverworldMaterialRules(HolderGetter<Biome> biomes) {

        return MaterialRules.sequence(
                ModBiomeMaterialRules.fungalRules(biomes),
                ModBiomeMaterialRules.crystalRules(biomes),
                ModBiomeMaterialRules.aridRules(biomes),
                ModBiomeMaterialRules.jungleRules(biomes),
                ModBiomeMaterialRules.marbledRules(biomes),
                ModBiomeMaterialRules.volcanicRules(biomes),
                ModBiomeMaterialRules.icyRules(biomes)
        );
    }
}
