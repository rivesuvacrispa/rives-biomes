package com.rivesuvacrispa.rivesundergroundbiomes.util;

import com.rivesuvacrispa.rivesundergroundbiomes.ModEntities;
import com.rivesuvacrispa.rivesundergroundbiomes.block.AnthillBlock;
import com.rivesuvacrispa.rivesundergroundbiomes.block.BiomeChestBlockEntity;
import com.rivesuvacrispa.rivesundergroundbiomes.block.QuicksandBlock;
import com.rivesuvacrispa.rivesundergroundbiomes.block.SmallPlantBlock;
import com.rivesuvacrispa.rivesundergroundbiomes.world.WorldGenBiomes;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.FloodProcessor;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.RuinProcessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ColorRGBA;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ColoredFallingBlock;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.entity.BeehiveBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.function.BiPredicate;
import java.util.function.Function;

public final class McCompat121 implements McCompat.Impl
{
    private final Function<Block[], BlockEntityType<BiomeChestBlockEntity>> chestBlockEntityFactory;

    public McCompat121(Function<Block[], BlockEntityType<BiomeChestBlockEntity>> chestBlockEntityFactory)
    {
        this.chestBlockEntityFactory = chestBlockEntityFactory;
    }

    @Override
    public BlockBehaviour.Properties copyProperties(BlockBehaviour block)
    {
        return BlockBehaviour.Properties.ofLegacyCopy(block);
    }

    @Override
    public Block sandBlock(int color, BlockBehaviour.Properties properties)
    {
        return new ColoredFallingBlock(new ColorRGBA(color), properties);
    }

    @Override
    public Block stairBlock(BlockState baseState, BlockBehaviour.Properties properties)
    {
        return new StairBlock(baseState, properties)
        {
        };
    }

    @Override
    public Block dropExperienceBlock(BlockBehaviour.Properties properties, IntProvider xp)
    {
        return new DropExperienceBlock(xp, properties);
    }

    @Override
    public Block amethystCluster(int height, int offset, BlockBehaviour.Properties properties)
    {
        return new AmethystClusterBlock(height, offset, properties);
    }

    @Override
    public Block smallPlant(
            BlockBehaviour.Properties properties,
            VoxelShape shape,
            BiPredicate<BlockState, BlockGetter> ground)
    {
        return new SmallPlantBlock(properties, shape, ground);
    }

    @Override
    public Block anthill(
            BlockBehaviour.Properties properties,
            VoxelShape shape,
            BiPredicate<BlockState, BlockGetter> ground)
    {
        return new AnthillBlock(properties, shape, ground);
    }

    @Override
    public Block quicksand(BlockBehaviour.Properties properties)
    {
        return new QuicksandBlock(properties);
    }

    @Override
    public Item chestItem(Block block, Item.Properties properties)
    {
        return new BlockItem(block, properties);
    }

    @Override
    public BlockEntityType<BiomeChestBlockEntity> biomeChestBlockEntityType(Block... blocks)
    {
        return chestBlockEntityFactory.apply(blocks);
    }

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

    @Override
    public EntityType<?> jungleSpiderType()
    {
        return ModEntities.JUNGLE_SPIDER;
    }
}
