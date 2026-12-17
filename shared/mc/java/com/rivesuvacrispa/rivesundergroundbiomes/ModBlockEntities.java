package com.rivesuvacrispa.rivesundergroundbiomes;

import com.rivesuvacrispa.rivesundergroundbiomes.block.BiomeChestBlockEntity;
import com.rivesuvacrispa.rivesundergroundbiomes.util.McCompat;
import com.rivesuvacrispa.rivesundergroundbiomes.util.ModIds;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.function.BiConsumer;

public final class ModBlockEntities
{
    public static BlockEntityType<BiomeChestBlockEntity> BIOME_CHEST;

    public static void register(BiConsumer<ResourceLocation, BlockEntityType<?>> registrar)
    {
        BIOME_CHEST = McCompat.get().biomeChestBlockEntityType(ModBlocks.chests().toArray(new Block[0]));
        registrar.accept(ModIds.id("biome_chest"), BIOME_CHEST);
    }

    private ModBlockEntities()
    {
    }
}
