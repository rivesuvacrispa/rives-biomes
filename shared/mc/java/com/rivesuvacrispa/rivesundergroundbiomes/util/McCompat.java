package com.rivesuvacrispa.rivesundergroundbiomes.util;

import com.rivesuvacrispa.rivesundergroundbiomes.block.BiomeChestBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BeehiveBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Objects;
import java.util.function.BiPredicate;

public final class McCompat
{
    public interface Impl
    {
        BlockBehaviour.Properties copyProperties(BlockBehaviour block);

        Block sandBlock(int color, BlockBehaviour.Properties properties);

        Block stairBlock(BlockState baseState, BlockBehaviour.Properties properties);

        Block dropExperienceBlock(BlockBehaviour.Properties properties, IntProvider xp);

        Block amethystCluster(int height, int offset, BlockBehaviour.Properties properties);

        Block smallPlant(
                BlockBehaviour.Properties properties,
                VoxelShape shape,
                BiPredicate<BlockState, BlockGetter> ground);

        Block anthill(
                BlockBehaviour.Properties properties,
                VoxelShape shape,
                BiPredicate<BlockState, BlockGetter> ground);

        Block quicksand(BlockBehaviour.Properties properties);

        Item chestItem(Block block, Item.Properties properties);

        BlockEntityType<BiomeChestBlockEntity> biomeChestBlockEntityType(Block... blocks);

        Holder<Biome> biomeAt(WorldGenLevel level, BlockPos pos);

        void storeBee(BeehiveBlockEntity hive, int ticksInHive);

        boolean isFeaturesOrAfter(ChunkAccess chunk);

        void setLootTable(WorldGenLevel level, RandomSource random, BlockPos pos, ResourceLocation lootTableId);

        StructureProcessor ruinProcessor(float decay, float prismarine);

        StructureProcessor floodProcessor();

        EntityType<?> jungleSpiderType();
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
