package com.rivesuvacrispa.rivesundergroundbiomes.datagen;

import com.rivesuvacrispa.rivesundergroundbiomes.RivesUndergroundBiomes;
import com.rivesuvacrispa.rivesundergroundbiomes.world.Zone;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class LangProvider extends LanguageProvider
{
    public LangProvider(PackOutput output)
    {
        super(output, RivesUndergroundBiomes.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations()
    {
        add(biomeKey(Zone.DESERT.biome), "Underground Desert");
        add(biomeKey(Zone.JUNGLE.biome), "Underground Jungle");
        add(biomeKey(Zone.ICE.biome), "Ice Caves");
        add(biomeKey(Zone.REEF.biome), "Underground Reef");
    }

    private static String biomeKey(ResourceKey<Biome> biome)
    {
        return "biome." + biome.location().getNamespace() + "." + biome.location().getPath();
    }
}
