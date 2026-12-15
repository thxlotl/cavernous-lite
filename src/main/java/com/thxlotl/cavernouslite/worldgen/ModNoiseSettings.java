package com.thxlotl.cavernouslite.worldgen;

//import com.terraformersmc.biolith.impl.Biolith;
import com.thxlotl.cavernouslite.worldgen.biome.BiolithBiomePlacement;
import com.thxlotl.cavernouslite.worldgen.biome.ModBiomeMaterialRules;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;

public class ModNoiseSettings {

    public static MaterialRule FUNGAL_RULES;
    public static MaterialRule ARID_RULES;
    public static MaterialRule VOLCANIC_RULES;
    public static MaterialRule CRYSTAL_RULES;
    public static MaterialRule MARBLED_RULES;
    public static MaterialRule ICY_RULES;
    public static MaterialRule JUNGLE_RULES;

    public static void bootstrap(BootstrapContext<?> context) {
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);

        FUNGAL_RULES = ModBiomeMaterialRules.fungalRules(biomes);
        ARID_RULES = ModBiomeMaterialRules.aridRules(biomes);
        VOLCANIC_RULES = ModBiomeMaterialRules.volcanicRules(biomes);
        CRYSTAL_RULES = ModBiomeMaterialRules.crystalRules(biomes);
        MARBLED_RULES = ModBiomeMaterialRules.marbledRules(biomes);
        ICY_RULES = ModBiomeMaterialRules.icyRules(biomes);
        JUNGLE_RULES = ModBiomeMaterialRules.jungleRules(biomes);

        BiolithBiomePlacement.createBiomePlacementsAndMaterialRules();
    }

}
