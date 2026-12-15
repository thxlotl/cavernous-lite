package com.thxlotl.cavernouslite.worldgen;

import com.thxlotl.cavernouslite.CavernousLite;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

public class ModNoises {

    public static final ResourceKey<NormalNoise> FUNGAL_SURFACE = createKey("fungal_surface");
    public static final ResourceKey<NormalNoise> VOLCANIC = createKey("volcanic");
    public static final ResourceKey<NormalNoise> STRIPEY = createKey("stripey");
    public static final ResourceKey<NormalNoise> STRIPEY_SMALL = createKey("stripey_small");
    public static final ResourceKey<NormalNoise> SCATTERED = createKey("scattered");

    public static void bootstrap(BootstrapContext<NormalNoise> context) {

        register(context, FUNGAL_SURFACE, -6,
                2, 2, 4);
        register(context, VOLCANIC, -5,
                1, 2, 1);
        register(context, STRIPEY, -6,
                1.1, 1);
        register(context, SCATTERED, -6,
                1.5, 1, 1, 2.5);
        register(context, STRIPEY_SMALL, -3,
                1.1, 1);

        //context.register(FUNGAL_SURFACE, NormalNoise.builder().setBaseOctave(-6).setBaseAmplitude(2).setAmplitudeModifier(1, 2).setAmplitudeModifier(2, 4).build());
    }

    private static ResourceKey<NormalNoise> createKey(String key) {
        return ResourceKey.create(Registries.NOISE, Identifier.fromNamespaceAndPath(CavernousLite.MODID, key));
    }

    private static void register(
            BootstrapContext<NormalNoise> context,
            ResourceKey<NormalNoise> key,
            int baseOctave,
            double baseAmplitude,
            double... amplitudes
    ) {

        // Create noise builder & set parameters
        NormalNoise.Builder noise =
                NormalNoise.builder()
                        .setBaseOctave(baseOctave)
                        .setBaseAmplitude(baseAmplitude)
                        .setOctaveCount(amplitudes.length);

        // Iterate to add other amplitudes
        for (int i = 0; i < amplitudes.length; i++)
        {
            noise = noise.setAmplitudeModifier(i, amplitudes[i]);
        }

        // Register final
        context.register(key, noise.build());
    }

}
