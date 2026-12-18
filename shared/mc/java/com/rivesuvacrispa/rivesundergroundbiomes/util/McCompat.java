package com.rivesuvacrispa.rivesundergroundbiomes.util;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.entity.BeehiveBlockEntity;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;

import java.util.Objects;

public final class McCompat
{
    public interface Impl
    {
        Holder<Biome> biomeAt(WorldGenLevel level, BlockPos pos);

        void storeBee(BeehiveBlockEntity hive, int ticksInHive);

        boolean isFeaturesOrAfter(ChunkAccess chunk);

        void setLootTable(WorldGenLevel level, RandomSource random, BlockPos pos, ResourceLocation lootTableId);

        StructureProcessor ruinProcessor(float decay, float prismarine);

        StructureProcessor floodProcessor();
    }

    private static volatile Impl impl;

    private McCompat()
    {
    }

    public static void init(Impl implementation)
    {
        impl = Objects.requireNonNull(implementation, "implementation");
    }

    public static Impl get()
    {
        Impl current = impl;
        if (current == null)
        {
            throw new IllegalStateException("McCompat has not been initialized yet");
        }
        return current;
    }
}
