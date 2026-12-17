package com.rivesuvacrispa.rivesundergroundbiomes;

import com.rivesuvacrispa.rivesundergroundbiomes.block.BiomeChestBlockEntity;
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
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

import java.nio.file.Path;
import java.util.Optional;

@Mod(ModConstants.MOD_ID)
public final class RivesUndergroundBiomesNeoForge
{
    public RivesUndergroundBiomesNeoForge(IEventBus modBus, ModContainer modContainer)
    {
        RivesUndergroundBiomes.init(new NeoForgePlatformHelper());
        McCompat.init(new McCompat121(
                blocks -> BlockEntityType.Builder.of(BiomeChestBlockEntity::new, blocks).build(null)));

        modBus.addListener(RivesUndergroundBiomesNeoForge::register);
        modBus.addListener(RivesUndergroundBiomesNeoForge::createAttributes);
        modBus.addListener(RivesUndergroundBiomesNeoForge::registerSpawnPlacements);
        modBus.addListener(RivesUndergroundBiomesNeoForge::addBuiltinPacks);
        modBus.addListener(RubDataGenerator::gatherData);
        modBus.addListener((FMLCommonSetupEvent event) -> Conversions.build());
    }

    private static void register(RegisterEvent event)
    {
        event.register(Registries.BLOCK, helper -> ModBlocks.registerBlocks(helper::register));
        event.register(Registries.ENTITY_TYPE, helper -> ModEntities.registerTypes(helper::register));
        event.register(Registries.ITEM, helper ->
        {
            ModBlocks.registerItems(helper::register);
            ModEntities.registerSpawnEggs(helper::register, DeferredSpawnEggItem::new);
        });
        event.register(Registries.BLOCK_ENTITY_TYPE, helper -> ModBlockEntities.register(helper::register));
        event.register(Registries.FEATURE, helper -> ModFeatures.registerFeatures(helper::register));
        event.register(Registries.STRUCTURE_PROCESSOR, helper -> ModFeatures.registerProcessors(helper::register));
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

    private static void createAttributes(EntityAttributeCreationEvent event)
    {
        ModEntities.registerAttributes(event::put);
    }

    private static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event)
    {
        ModEntities.registerSpawnPlacements(new ModEntities.SpawnPlacementRegistrar()
        {
            @Override
            public <T extends Mob> void register(
                    EntityType<T> type,
                    SpawnPlacementType placementType,
                    Heightmap.Types heightmap,
                    SpawnPlacements.SpawnPredicate<T> predicate)
            {
                event.register(type, placementType, heightmap, predicate,
                        RegisterSpawnPlacementsEvent.Operation.REPLACE);
            }
        });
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
