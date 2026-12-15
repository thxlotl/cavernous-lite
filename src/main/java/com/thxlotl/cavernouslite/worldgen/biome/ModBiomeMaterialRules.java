package com.thxlotl.cavernouslite.worldgen.biome;

import com.thxlotl.cavernouslite.CavernousLite;
import com.thxlotl.cavernouslite.worldgen.ModNoises;
import com.thxlotl.cavernouslite.worldgen.features.config.*;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.material.MaterialRules;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.placement.CaveSurface;

public class ModBiomeMaterialRules {

    public static final ResourceKey<MaterialRule> FUNGAL_RULE = registerKey("fungal_rule");
    public static final ResourceKey<MaterialRule> VOLCANIC_RULE = registerKey("volcanic_rule");
    public static final ResourceKey<MaterialRule> CRYSTAL_RULE = registerKey("crystal_rule");
    public static final ResourceKey<MaterialRule> MARBLED_RULE = registerKey("marbled_rule");
    public static final ResourceKey<MaterialRule> ARID_RULE = registerKey("arid_rule");
    public static final ResourceKey<MaterialRule> ICY_RULE = registerKey("icy_rule");
    public static final ResourceKey<MaterialRule> JUNGLE_RULE = registerKey("jungle_rule");
    public static final ResourceKey<MaterialRule> CAVERNOUS_OVERWORLD_RULE = registerKey("cavernous_overworld_rule");

    // Register Material Rules
    public static void bootstrap(BootstrapContext<MaterialRule> context) {

        HolderGetter<Biome> biomeHolderGetter = context.lookup(Registries.BIOME);

        context.register(FUNGAL_RULE, fungalRules(biomeHolderGetter));
        context.register(VOLCANIC_RULE, volcanicRules(biomeHolderGetter));
        context.register(CRYSTAL_RULE, crystalRules(biomeHolderGetter));
        context.register(MARBLED_RULE, marbledRules(biomeHolderGetter));
        context.register(ARID_RULE, aridRules(biomeHolderGetter));
        context.register(ICY_RULE, icyRules(biomeHolderGetter));
        context.register(JUNGLE_RULE, jungleRules(biomeHolderGetter));
        context.register(CAVERNOUS_OVERWORLD_RULE, cavernousOverworld(biomeHolderGetter));
    }

    // Register resource Key
    public static ResourceKey<MaterialRule> registerKey(String name) {
        return ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath(CavernousLite.MODID, name));
    }

    // Helper functions for states that are commonly used in the material rules
    private static BlockState getBlockState(Block block) {
        return block.defaultBlockState();
    }

    private static final BlockState moss = getBlockState(Blocks.MOSS_BLOCK);
    private static final BlockState mycelium = getBlockState(Blocks.MYCELIUM);
    private static final BlockState dirt = getBlockState(Blocks.DIRT);
    private static final BlockState packedMud = getBlockState(Blocks.PACKED_MUD);


    private static MaterialRule cavernousOverworld(HolderGetter<Biome> biomes) {

        return MaterialRules.sequence(
                fungalRules(biomes),
                crystalRules(biomes),
                aridRules(biomes),
                jungleRules(biomes),
                marbledRules(biomes),
                volcanicRules(biomes),
                icyRules(biomes)
        );
    }

    public static MaterialRule fungalRules(HolderGetter<Biome> biomes)
    {
        MaterialRule fungalCaves =
                MaterialRules.sequence(
                        MaterialRules.ifTrue(
                                MaterialRules.noiseCondition2d(ModNoises.FUNGAL_SURFACE, -0.13, 0.15),
                                MaterialRules.sequence(
                                        MaterialRules.ifTrue(
                                                MaterialRules.stoneDepthCheck(0, false, CaveSurface.FLOOR),
                                                MaterialRules.ifTrue(
                                                        MaterialRules.noiseCondition2d(ModNoises.FUNGAL_SURFACE, -0.13, 0.15),
                                                        MaterialRules.state(mycelium))
                                        ),
                                        MaterialRules.ifTrue(
                                                MaterialRules.stoneDepthCheck(0, true, CaveSurface.FLOOR),
                                                MaterialRules.ifTrue(
                                                        MaterialRules.noiseCondition2d(ModNoises.FUNGAL_SURFACE, -0.13, 0.15),
                                                        MaterialRules.state(dirt))
                                        )
                                )
                        ),
                        MaterialRules.ifTrue(
                                MaterialRules.stoneDepthCheck(0, false, CaveSurface.FLOOR),
                                MaterialRules.ifTrue(
                                        MaterialRules.noiseCondition2d(ModNoises.FUNGAL_SURFACE, -0.23, 0.25),
                                        MaterialRules.state(packedMud))
                        ),
                        MaterialRules.ifTrue(
                                MaterialRules.stoneDepthCheck(0, false, 1, CaveSurface.FLOOR),
                                MaterialRules.state(moss)
                        ),
                        MaterialRules.ifTrue(
                                MaterialRules.stoneDepthCheck(0, true, 1, CaveSurface.FLOOR),
                                MaterialRules.state(packedMud)
                        )
                );

        return MaterialRules.ifTrue(
                MaterialRules.isBiome(biomes, ModBiomes.FUNGAL_CAVES),
                MaterialRules.ifTrue(
                        MaterialRules.not(MaterialRules.abovePreliminarySurface()),
                        fungalCaves
                ));
    }

    public static MaterialRule volcanicRules(HolderGetter<Biome> biomes)
    {
        MaterialRule volcanicCaves =
                MaterialRules.sequence(
//                        MaterialRules.ifTrue(
//                                MaterialRules.noiseCondition(ModNoises.VOLCANIC, -0.03f, 0.03f),
//                                MaterialRules.ifTrue(
//                                        MaterialRules.stoneDepthCheck(0, false, 1, CaveSurface.FLOOR),
//                                        MaterialRules.state(Blocks.LAVA.defaultBlockState())
//                                )
//                        ),
                        MaterialRules.ifTrue(
                                MaterialRules.stoneDepthCheck(0, true, 3, CaveSurface.FLOOR),
                                MaterialRules.sequence(
                                        MaterialRules.ifTrue(
                                                MaterialRules.noiseCondition2d(ModNoises.VOLCANIC, -0.1f, 0.1f),
                                                MaterialRules.state(Blocks.MAGMA_BLOCK.defaultBlockState())
                                        ),
                                        MaterialRules.ifTrue(
                                                MaterialRules.noiseCondition2d(ModNoises.VOLCANIC, -0.2f, 0.2f),
                                                MaterialRules.state(Blocks.BASALT.defaultBlockState())
                                        ),
                                        MaterialRules.ifTrue(
                                                MaterialRules.noiseCondition2d(ModNoises.VOLCANIC, -0.25f, 0.25f),
                                                MaterialRules.state(Blocks.SMOOTH_BASALT.defaultBlockState())
                                        )
                                )
                        ),
                        MaterialRules.state(Blocks.BLACKSTONE.defaultBlockState())
                );

        return MaterialRules.ifTrue(MaterialRules.isBiome(biomes, ModBiomes.VOLCANIC_CAVES), volcanicCaves);
    }

    public static MaterialRule crystalRules(HolderGetter<Biome> biomes)
    {
        MaterialRule rule =
                MaterialRules.sequence(
                        MaterialRules.ifTrue(
                                MaterialRules.noiseCondition2d(ModNoises.STRIPEY, -0.1f, 0.1f),
                                MaterialRules.state(Blocks.AMETHYST_BLOCK.defaultBlockState())
                        ),
                        MaterialRules.ifTrue(
                                MaterialRules.noiseCondition2d(ModNoises.STRIPEY, -0.14f, 0.14f),
                                MaterialRules.state(Blocks.CALCITE.defaultBlockState())
                        ),
                        MaterialRules.ifTrue(
                                MaterialRules.noiseCondition2d(ModNoises.STRIPEY, -0.18f, 0.18f),
                                MaterialRules.state(Blocks.SMOOTH_BASALT.defaultBlockState())
                        )
                );

        return MaterialRules.ifTrue(MaterialRules.isBiome(biomes, ModBiomes.CRYSTAL_CAVES), rule);
    }

    public static MaterialRule marbledRules(HolderGetter<Biome> biomes)
    {
        MaterialRule rule =
                MaterialRules.sequence(
                        MaterialRules.ifTrue(
                                MaterialRules.noiseCondition2d(ModNoises.STRIPEY, -0.085f, 0.075f),
                                MaterialRules.state(Blocks.CALCITE.defaultBlockState())
                        ),
                        MaterialRules.ifTrue(
                                MaterialRules.noiseCondition2d(ModNoises.SCATTERED, -0.1f, 0.1f),
                                MaterialRules.state(Blocks.CALCITE.defaultBlockState())
                        ),
                        MaterialRules.state(Blocks.DIORITE.defaultBlockState())
                );

        return MaterialRules.ifTrue(MaterialRules.isBiome(biomes, ModBiomes.MARBLED_CAVES), rule);
    }

    public static MaterialRule aridRules(HolderGetter<Biome> biomes)
    {
        MaterialRule rule = MaterialRules.sequence(
                MaterialRules.ifTrue(
                        MaterialRules.stoneDepthCheck(0, false, CaveSurface.FLOOR),
                        MaterialRules.sequence(
                                MaterialRules.ifTrue(
                                        MaterialRules.noiseCondition2d(ModNoises.STRIPEY, -0.08, 0.08),
                                        MaterialRules.state(Blocks.RED_SAND.defaultBlockState())
                                ),
                                MaterialRules.ifTrue(
                                        MaterialRules.noiseCondition2d(ModNoises.STRIPEY, 0.5, 0.55),
                                        MaterialRules.state(Blocks.RED_SAND.defaultBlockState())
                                ),
                                MaterialRules.ifTrue(
                                        MaterialRules.noiseCondition2d(ModNoises.STRIPEY, -0.55, -0.5),
                                        MaterialRules.state(Blocks.RED_SAND.defaultBlockState())
                                ),
                                MaterialRules.state(Blocks.SAND.defaultBlockState())
                        )
                ),
                MaterialRules.ifTrue(
                        MaterialRules.noiseCondition2d(ModNoises.STRIPEY, -0.1, 0.1),
                        MaterialRules.state(Blocks.RED_SANDSTONE.defaultBlockState())
                ),
                MaterialRules.ifTrue(
                        MaterialRules.noiseCondition2d(ModNoises.STRIPEY, 0.5, 0.6),
                        MaterialRules.state(Blocks.DYED_TERRACOTTA.orange().defaultBlockState())
                ),
                MaterialRules.ifTrue(
                        MaterialRules.noiseCondition2d(ModNoises.STRIPEY, -0.6, -0.5),
                        MaterialRules.state(Blocks.DYED_TERRACOTTA.orange().defaultBlockState())
                ),
                MaterialRules.state(Blocks.TERRACOTTA.defaultBlockState())
        );

        return MaterialRules.ifTrue(MaterialRules.isBiome(biomes, ModBiomes.ARID_CAVES), rule);
    }

    public static MaterialRule icyRules(HolderGetter<Biome> biomes)
    {
        MaterialRule rule =
                MaterialRules.sequence(
                        MaterialRules.ifTrue(
                                MaterialRules.stoneDepthCheck(0, true, 2, CaveSurface.FLOOR),
                                MaterialRules.sequence(
                                        MaterialRules.ifTrue(
                                                MaterialRules.noiseCondition2d(ModNoises.STRIPEY, -0.008, 0.008),
                                                MaterialRules.state(Blocks.POWDER_SNOW.defaultBlockState())
                                        ),
                                        MaterialRules.ifTrue(
                                                MaterialRules.noiseCondition2d(ModNoises.STRIPEY, -0.085, 0.085),
                                                MaterialRules.state(Blocks.SNOW_BLOCK.defaultBlockState())
                                        )
                                )
                        ),
                        MaterialRules.ifTrue(
                                MaterialRules.stoneDepthCheck(0, false, 1, CaveSurface.FLOOR),
                                MaterialRules.state(Blocks.ICE.defaultBlockState())
                        ),
                        MaterialRules.ifTrue(
                                MaterialRules.noiseCondition2d(ModNoises.SCATTERED, -0.05, 0.05),
                                MaterialRules.state(Blocks.CALCITE.defaultBlockState())
                        ),
                        MaterialRules.ifTrue(
                                MaterialRules.noiseCondition2d(ModNoises.SCATTERED, 0.4, 0.45),
                                MaterialRules.state(Blocks.CALCITE.defaultBlockState())
                        ),
                        MaterialRules.ifTrue(
                                MaterialRules.noiseCondition2d(ModNoises.SCATTERED, -0.45, -0.4),
                                MaterialRules.state(Blocks.CALCITE.defaultBlockState())
                        ),
                        MaterialRules.ifTrue(
                                MaterialRules.noiseCondition2d(ModNoises.STRIPEY, -0.5, -0.4),
                                MaterialRules.state(Blocks.PACKED_ICE.defaultBlockState())
                        ),
                        MaterialRules.ifTrue(
                                MaterialRules.noiseCondition2d(ModNoises.STRIPEY, 0.4, 0.5),
                                MaterialRules.state(Blocks.PACKED_ICE.defaultBlockState())
                        ),
                        MaterialRules.state(Blocks.BLUE_ICE.defaultBlockState())
                );

        return MaterialRules.ifTrue(MaterialRules.isBiome(biomes, ModBiomes.ICY_CAVES), rule);
    }

    public static MaterialRule jungleRules(HolderGetter<Biome> biomes)
    {
        MaterialRule rule = MaterialRules.sequence(
            MaterialRules.ifTrue(
                    MaterialRules.waterBlockCheck(0, 0),
                    MaterialRules.ifTrue(
                            MaterialRules.stoneDepthCheck(0, false, 1, CaveSurface.FLOOR),
                            MaterialRules.sequence(
                                    MaterialRules.ifTrue(
                                            MaterialRules.noiseCondition2d(ModNoises.STRIPEY_SMALL, -0.18, 0.18),
                                            MaterialRules.state(Blocks.MUD.defaultBlockState())
                                    ),
                                    MaterialRules.ifTrue(
                                            MaterialRules.noiseCondition2d(ModNoises.STRIPEY, -1000, -0.15),
                                            MaterialRules.state(Blocks.MOSS_BLOCK.defaultBlockState())
                                    ),
                                    MaterialRules.ifTrue(
                                            MaterialRules.noiseCondition2d(ModNoises.STRIPEY, 0.15, 1000),
                                            MaterialRules.state(Blocks.MOSS_BLOCK.defaultBlockState())
                                    )
                            )
                    )
            ),
            MaterialRules.ifTrue(
                    MaterialRules.stoneDepthCheck(0, true, 2, CaveSurface.FLOOR),
                    MaterialRules.state(Blocks.MUD.defaultBlockState())
            )
        );

        return MaterialRules.ifTrue(MaterialRules.isBiome(biomes, ModBiomes.BURIED_JUNGLE), rule);
    }
}
