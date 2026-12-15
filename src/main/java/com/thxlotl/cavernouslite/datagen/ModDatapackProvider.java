package com.thxlotl.cavernouslite.datagen;

import com.thxlotl.cavernouslite.CavernousLite;
import com.thxlotl.cavernouslite.worldgen.biome.ModBiomes;
import com.thxlotl.cavernouslite.worldgen.ModNoises;
import com.thxlotl.cavernouslite.worldgen.features.ModBlockStateProviders;
import com.thxlotl.cavernouslite.worldgen.features.ModConfiguredFeatures;
import com.thxlotl.cavernouslite.worldgen.features.ModPlacedFeatures;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.RegistryDataLoader;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;

import java.util.Collection;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class ModDatapackProvider extends DatapackBuiltinEntriesProvider {

    public static final RegistrySetBuilder WORLD_BUILDER = new RegistrySetBuilder()
            .add(Registries.FEATURE, ModConfiguredFeatures::bootstrap)
            .add(Registries.PLACED_FEATURE, ModPlacedFeatures::bootstrap)
            .add(Registries.BIOME, ModBiomes::bootstrap)
            .add(Registries.BLOCK_STATE_PROVIDER, ModBlockStateProviders::bootstrap)
            .add(Registries.NOISE, ModNoises::bootstrap)
            ;

    public ModDatapackProvider(PackOutput output, Collection<RegistryDataLoader.RegistryData<?>> registryData, CompletableFuture<RegistrySetBuilder.PatchedRegistries> registries) {
        super(output, CavernousLite.MODID, registryData, registries, Set.of(CavernousLite.MODID));
    }

}