package com.rivesuvacrispa.rivesundergroundbiomes;

import com.rivesuvacrispa.rivesundergroundbiomes.datagen.RubDataGenerator;
import com.rivesuvacrispa.rivesundergroundbiomes.platform.NeoForgePlatformHelper;
import com.rivesuvacrispa.rivesundergroundbiomes.util.McCompat;
import com.rivesuvacrispa.rivesundergroundbiomes.util.McCompat121;
import com.rivesuvacrispa.rivesundergroundbiomes.util.ModIds;
import com.rivesuvacrispa.rivesundergroundbiomes.world.Conversions;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackSelectionConfig;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

import java.nio.file.Path;
import java.util.Optional;

@Mod(ModConstants.MOD_ID)
public final class RivesUndergroundBiomesNeoForge
{
    public RivesUndergroundBiomesNeoForge(IEventBus modBus, ModContainer modContainer)
    {
        RivesUndergroundBiomes.init(new NeoForgePlatformHelper());
        McCompat.init(new McCompat121());

        modBus.addListener(RivesUndergroundBiomesNeoForge::register);
        modBus.addListener(RivesUndergroundBiomesNeoForge::addBuiltinPacks);
        modBus.addListener(RubDataGenerator::gatherData);
        modBus.addListener((FMLCommonSetupEvent event) -> Conversions.build());
    }

    private static void register(RegisterEvent event)
    {
        event.register(Registries.FEATURE, helper -> ModFeatures.registerFeatures(helper::register));
        event.register(Registries.STRUCTURE_PROCESSOR, helper -> ModFeatures.registerProcessors(helper::register));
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
                new PackLocationInfo(
                        ModIds.id(name).toString(), Component.literal(title), PackSource.FEATURE, Optional.empty()),
                new PathPackResources.PathResourcesSupplier(path),
                PackType.SERVER_DATA,
                new PackSelectionConfig(false, Pack.Position.TOP, false));
        if (pack == null)
        {
            ModConstants.LOG.error("Built in pack {} has no valid pack.mcmeta", name);
            return;
        }
        event.addRepositorySource(consumer -> consumer.accept(pack));
    }
}
