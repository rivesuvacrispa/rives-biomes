package com.rivesuvacrispa.rivesundergroundbiomes;

import com.rivesuvacrispa.rivesundergroundbiomes.platform.ForgePlatformHelper;
import com.rivesuvacrispa.rivesundergroundbiomes.util.McCompat;
import com.rivesuvacrispa.rivesundergroundbiomes.util.McCompat120;
import com.rivesuvacrispa.rivesundergroundbiomes.util.ModIds;
import com.rivesuvacrispa.rivesundergroundbiomes.world.Conversions;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.RegisterEvent;

import java.nio.file.Path;

@Mod(ModConstants.MOD_ID)
public final class RivesUndergroundBiomesForge
{
    public RivesUndergroundBiomesForge(FMLJavaModLoadingContext context)
    {
        RivesUndergroundBiomes.init(new ForgePlatformHelper());
        McCompat.init(new McCompat120());

        IEventBus modBus = context.getModEventBus();
        modBus.addListener(RivesUndergroundBiomesForge::register);
        modBus.addListener(RivesUndergroundBiomesForge::addBuiltinPacks);
        modBus.addListener((FMLCommonSetupEvent event) -> Conversions.build());
    }

    private static void register(RegisterEvent event)
    {
        event.register(Registries.FEATURE, ModFeatures::registerFeatures);
        event.register(Registries.STRUCTURE_PROCESSOR, ModFeatures::registerProcessors);
    }

    // Built in resource packs to make other cave mods overwrite ours
    private static void addBuiltinPacks(AddPackFindersEvent event)
    {
        if (event.getPackType() != PackType.SERVER_DATA)
        {
            return;
        }
        addBuiltinPack(event, "keep_terralith_caves", "Terralith caves overwrite Rives'");
        addBuiltinPack(event, "keep_yungs_caves", "YUNG's caves overwrite Rives'");
    }

    private static void addBuiltinPack(AddPackFindersEvent event, String name, String title)
    {
        Path path = ModList.get().getModFileById(ModConstants.MOD_ID).getFile().findResource("resourcepacks", name);
        Pack pack = Pack.readMetaAndCreate(
                ModIds.id(name).toString(),
                Component.literal(title),
                false,
                packId -> new PathPackResources(packId, path, true),
                PackType.SERVER_DATA,
                Pack.Position.TOP,
                PackSource.FEATURE);
        if (pack == null)
        {
            ModConstants.LOG.error("Built in pack {} has no valid pack.mcmeta", name);
            return;
        }
        event.addRepositorySource(consumer -> consumer.accept(pack));
    }
}
