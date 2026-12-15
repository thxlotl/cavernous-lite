package com.thxlotl.cavernouslite.datagen;

import com.thxlotl.cavernouslite.CavernousLite;
import com.thxlotl.cavernouslite.worldgen.ModNoises;
import com.thxlotl.cavernouslite.worldgen.biome.ModBiomeMaterialRules;
import com.thxlotl.cavernouslite.worldgen.biome.ModBiomes;
import com.thxlotl.cavernouslite.worldgen.features.ModBlockStateProviders;
import com.thxlotl.cavernouslite.worldgen.features.ModConfiguredFeatures;
import com.thxlotl.cavernouslite.worldgen.features.ModPlacedFeatures;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = CavernousLite.MODID)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherDataRegistryEntries(GatherDataRegistryEntriesEvent event) {

        event.gatherFor(CavernousLite.MODID, Identifier.DEFAULT_NAMESPACE)
                .add(Registries.FEATURE, ModConfiguredFeatures::bootstrap)
                .add(Registries.PLACED_FEATURE, ModPlacedFeatures::bootstrap)
                .add(Registries.BIOME, ModBiomes::bootstrap)
                .add(Registries.BLOCK_STATE_PROVIDER, ModBlockStateProviders::bootstrap)
                .add(Registries.NOISE, ModNoises::bootstrap)
                .add(Registries.MATERIAL_RULE, ModBiomeMaterialRules::bootstrap);

    }

    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event)
    {
        event.createProvider(ModBlockTagProvider::new);
    }
//
//    @SubscribeEvent
//    public static void gatherServerData(GatherDataEvent.Server event)
//    {
//
//    }
//
//    private static void registerProviders(GatherDataEvent event)
//    {
//        DataGenerator generator = event.getGenerator();
//        PackOutput packOutput = generator.getPackOutput();
//        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getReloadableLookupProvider();
//
//        event.addProvider(new ModBlockTagProvider(packOutput, lookupProvider));
//        DataGenerator.PackGenerator pack = event.getGenerator()
//                .getBuiltinDatapack(
//                        true,
//                        CavernousLite.MODID,
//                        CavernousLite.MODID
//                );
//
//        pack.addProvider(output ->
//                DatapackBuiltinEntriesProvider.forWorldLayer(
//                        output,
//                        "worldgen",
//                        event.getWorldLookupProvider(),
//                        ModDatapackProvider.WORLD_BUILDER,
//                        Set.of(CavernousLite.MODID)
//                )
//        );
//
//    }
}