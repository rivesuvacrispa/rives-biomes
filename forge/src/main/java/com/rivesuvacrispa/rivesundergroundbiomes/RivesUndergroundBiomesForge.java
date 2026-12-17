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
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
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
        modBus.addListener(ModEntities::createAttributes);
        modBus.addListener(ModEntities::registerSpawnPlacements);
        modBus.addListener(RivesUndergroundBiomesForge::addBuiltinPacks);
        modBus.addListener((FMLCommonSetupEvent event) -> Conversions.build());
    }

    private static void register(RegisterEvent event)
    {
        event.register(Registries.BLOCK, helper -> ModBlocks.registerBlocks(helper::register));
        event.register(Registries.ENTITY_TYPE, ModEntities::registerTypes);
        event.register(Registries.ITEM, helper ->
        {
            ModBlocks.registerItems(helper::register);
            ModEntities.registerSpawnEggs(helper);
        });
        event.register(Registries.BLOCK_ENTITY_TYPE, helper -> ModBlockEntities.register(helper::register));
        event.register(Registries.FEATURE, ModFeatures::registerFeatures);
        event.register(Registries.STRUCTURE_PROCESSOR, ModFeatures::registerProcessors);
        event.register(
                Registries.CREATIVE_MODE_TAB,
                helper -> helper.register(
                        ModIds.id("main"),
                        CreativeModeTab.builder()
                                .title(Component.translatable("itemGroup." + ModConstants.MOD_ID))
                                .icon(() -> new ItemStack(ModBlocks.GLOWSHROOM))
                                .displayItems((params, output) -> ModBlocks.ALL_ITEMS.forEach(output::accept))
                                .build()));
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
