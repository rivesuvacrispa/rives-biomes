package com.rivesuvacrispa.rivesundergroundbiomes.datagen;

import com.rivesuvacrispa.rivesundergroundbiomes.world.Zone;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;

import java.util.concurrent.CompletableFuture;

public class LangProvider extends FabricLanguageProvider
{
    public LangProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registries)
    {
        super(output, registries);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registries, TranslationBuilder builder)
    {
        builder.add(biomeKey(Zone.DESERT.biome), "Underground Desert");
        builder.add(biomeKey(Zone.JUNGLE.biome), "Underground Jungle");
        builder.add(biomeKey(Zone.ICE.biome), "Ice Caves");
        builder.add(biomeKey(Zone.REEF.biome), "Underground Reef");
    }

    private static String biomeKey(ResourceKey<Biome> biome)
    {
        return "biome." + biome.location().getNamespace() + "." + biome.location().getPath();
    }
}
