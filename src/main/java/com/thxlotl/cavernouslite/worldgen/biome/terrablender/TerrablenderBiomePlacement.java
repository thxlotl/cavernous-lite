package com.thxlotl.cavernouslite.worldgen.biome.terrablender;

import com.thxlotl.cavernouslite.CavernousLite;
import com.thxlotl.cavernouslite.worldgen.biome.ModBiomeMaterialRules;
import terrablender.api.MaterialRuleManager;

public class TerrablenderBiomePlacement {

    public static void registerMaterialRules() {

//        MaterialRuleManager.addRules(MaterialRuleManager.RuleCategory.OVERWORLD, CavernousLite.MODID, ModBiomeMaterialRules.FUNGAL_RULE);
//        MaterialRuleManager.addRules(MaterialRuleManager.RuleCategory.OVERWORLD, CavernousLite.MODID, ModBiomeMaterialRules.VOLCANIC_RULE);
//        MaterialRuleManager.addRules(MaterialRuleManager.RuleCategory.OVERWORLD, CavernousLite.MODID, ModBiomeMaterialRules.CRYSTAL_RULE);
//        MaterialRuleManager.addRules(MaterialRuleManager.RuleCategory.OVERWORLD, CavernousLite.MODID, ModBiomeMaterialRules.ARID_RULE);
//        MaterialRuleManager.addRules(MaterialRuleManager.RuleCategory.OVERWORLD, CavernousLite.MODID, ModBiomeMaterialRules.MARBLED_RULE);
//        MaterialRuleManager.addRules(MaterialRuleManager.RuleCategory.OVERWORLD, CavernousLite.MODID, ModBiomeMaterialRules.JUNGLE_RULE);
//        MaterialRuleManager.addRules(MaterialRuleManager.RuleCategory.OVERWORLD, CavernousLite.MODID, ModBiomeMaterialRules.ICY_RULE);
        MaterialRuleManager.addRules(MaterialRuleManager.RuleCategory.OVERWORLD, CavernousLite.MODID, ModBiomeMaterialRules.CAVERNOUS_OVERWORLD_RULE);

    }

}
