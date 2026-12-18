package com.rivesuvacrispa.rivesundergroundbiomes.util;

import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.FloodProcessor;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.RuinProcessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.entity.BeehiveBlockEntity;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;

public final class McCompat120 implements McCompat.Impl
{
    @Override
    public Holder<Biome> biomeAt(WorldGenLevel level, BlockPos pos)
    {
        return level.getBiome(pos);
    }

    @Override
    public void storeBee(BeehiveBlockEntity hive, int ticksInHive)
    {
        CompoundTag bee = new CompoundTag();
        bee.putString("id", BuiltInRegistries.ENTITY_TYPE.getKey(EntityType.BEE).toString());
        hive.storeBee(bee, ticksInHive, false);
    }

    @Override
    public boolean isFeaturesOrAfter(ChunkAccess chunk)
    {
        return chunk.getStatus().isOrAfter(ChunkStatus.FEATURES);
    }

    @Override
    public void setLootTable(WorldGenLevel level, RandomSource random, BlockPos pos, ResourceLocation lootTableId)
    {
        RandomizableContainerBlockEntity.setLootTable(level, random, pos, lootTableId);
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
