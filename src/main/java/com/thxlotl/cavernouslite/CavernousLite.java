package com.thxlotl.cavernouslite;

import com.thxlotl.cavernouslite.worldgen.biome.terrablender.ModRegions;
import com.thxlotl.cavernouslite.worldgen.biome.terrablender.TerrablenderBiomePlacement;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(CavernousLite.MODID)
public class CavernousLite {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "cavernouslite";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public CavernousLite(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (CavernousLite) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        TerrablenderBiomePlacement.registerMaterialRules();
        ModRegions.register();

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.SYNCED, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

        ///BiolithBiomePlacement.createBiomePlacementsAndMaterialRules();
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }
}
