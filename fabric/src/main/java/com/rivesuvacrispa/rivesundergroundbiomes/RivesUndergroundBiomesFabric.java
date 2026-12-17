package com.rivesuvacrispa.rivesundergroundbiomes;

import com.rivesuvacrispa.rivesundergroundbiomes.block.BiomeChestBlockEntity;
import com.rivesuvacrispa.rivesundergroundbiomes.platform.FabricPlatformHelper;
import com.rivesuvacrispa.rivesundergroundbiomes.util.McCompat;
import com.rivesuvacrispa.rivesundergroundbiomes.util.McCompat121;
import com.rivesuvacrispa.rivesundergroundbiomes.util.ModIds;
import com.rivesuvacrispa.rivesundergroundbiomes.world.Conversions;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.block.entity.BlockEntityType;

public final class RivesUndergroundBiomesFabric implements ModInitializer
{
    @Override
    public void onInitialize()
    {
        RivesUndergroundBiomes.init(new FabricPlatformHelper());
        McCompat.init(new McCompat121(
                blocks -> BlockEntityType.Builder.of(BiomeChestBlockEntity::new, blocks).build(null)));

        ModBlocks.registerBlocks((id, block) -> Registry.register(BuiltInRegistries.BLOCK, id, block));
        ModBlocks.registerItems((id, item) -> Registry.register(BuiltInRegistries.ITEM, id, item));
        ModBlockEntities.register((id, type) -> Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id, type));
        ModEntities.registerTypes((id, type) -> Registry.register(BuiltInRegistries.ENTITY_TYPE, id, type));
        ModEntities.registerSpawnEggs(
                (id, item) -> Registry.register(BuiltInRegistries.ITEM, id, item),
                (type, c1, c2, props) -> new SpawnEggItem(type.get(), c1, c2, props));
        ModEntities.registerAttributes(FabricDefaultAttributeRegistry::register);
        ModEntities.registerSpawnPlacements(SpawnPlacements::register);
        ModFeatures.registerFeatures((id, feature) -> Registry.register(BuiltInRegistries.FEATURE, id, feature));
        ModFeatures.registerProcessors(
                (id, processor) -> Registry.register(BuiltInRegistries.STRUCTURE_PROCESSOR, id, processor));
        Conversions.build();

        Registry.register(
                BuiltInRegistries.CREATIVE_MODE_TAB,
                ModIds.id("main"),
                FabricItemGroup.builder()
                        .title(Component.translatable("itemGroup." + ModConstants.MOD_ID))
                        .icon(() -> new ItemStack(ModBlocks.GLOWSHROOM))
                        .displayItems((params, output) -> ModBlocks.ALL_ITEMS.forEach(output::accept))
                        .build());

        // Built in resource packs to make other cave mods overwrite ours
        ModContainer mod = FabricLoader.getInstance().getModContainer(ModConstants.MOD_ID).orElseThrow();
        ResourceManagerHelper.registerBuiltinResourcePack(
                ModIds.id("keep_terralith_caves"),
                mod,
                "Terralith caves overwrite Rives'",
                ResourcePackActivationType.NORMAL);
        ResourceManagerHelper.registerBuiltinResourcePack(
                ModIds.id("keep_yungs_caves"),
                mod,
                "YUNG's caves overwrite Rives'",
                ResourcePackActivationType.NORMAL);
    }
}
