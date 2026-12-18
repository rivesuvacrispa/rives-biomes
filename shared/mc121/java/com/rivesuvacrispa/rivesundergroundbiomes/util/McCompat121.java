package com.rivesuvacrispa.rivesundergroundbiomes.util;

import com.rivesuvacrispa.rivesundergroundbiomes.world.WorldGenBiomes;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.FloodProcessor;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.RuinProcessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.entity.BeehiveBlockEntity;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;

public final class McCompat121 implements McCompat.Impl
{
    @Override
    public Holder<Biome> biomeAt(WorldGenLevel level, BlockPos pos)
    {
        return WorldGenBiomes.at(level, pos);
    }

    @Override
    public void storeBee(BeehiveBlockEntity hive, int ticksInHive)
    {
        hive.storeBee(BeehiveBlockEntity.Occupant.create(ticksInHive));
    }

    @Override
    public boolean isFeaturesOrAfter(ChunkAccess chunk)
    {
        return chunk.getPersistedStatus().isOrAfter(ChunkStatus.FEATURES);
    }

    @Override
    public void setLootTable(WorldGenLevel level, RandomSource random, BlockPos pos, ResourceLocation lootTableId)
    {
        RandomizableContainer.setBlockEntityLootTable(
                level, random, pos, ResourceKey.create(Registries.LOOT_TABLE, lootTableId));
    }

    @Override
    public StructureProcessor ruinProcessor(float decay, float prismarine)
    {
        return new RuinProcessor(decay, prismarine);
    }

    @Override
    public StructureProcessor floodProcessor()
    {
        return FloodProcessor.INSTANCE;
    }
}
