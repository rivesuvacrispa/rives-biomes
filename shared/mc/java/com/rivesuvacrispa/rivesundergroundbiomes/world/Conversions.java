package com.rivesuvacrispa.rivesundergroundbiomes.world;

import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Set;

public final class Conversions
{
    @SuppressWarnings("unchecked")
    private static final Reference2ObjectOpenHashMap<Block, BlockState>[] BY_ZONE = new Reference2ObjectOpenHashMap[Zone.VALUES.length];
    // only inside the zone biome itself, not under its surface biomes
    @SuppressWarnings("unchecked")
    private static final Reference2ObjectOpenHashMap<Block, BlockState>[] BIOME_ONLY = new Reference2ObjectOpenHashMap[Zone.VALUES.length];
    // features place this where water has to survive the conversion
    // like desert water into sand or ice caves water into ice
    // the converter turns it into water after converting the chunk
    public static final BlockState WATER_MARKER = Blocks.STRUCTURE_VOID.defaultBlockState();
    // lets the converter skip sections without any
    private static final Set<Block> SOURCES = new ReferenceOpenHashSet<>();

    public static void build()
    {
        SOURCES.clear();
        for (Zone zone : Zone.VALUES)
        {
            BY_ZONE[zone.ordinal()] = new Reference2ObjectOpenHashMap<>();
            BIOME_ONLY[zone.ordinal()] = new Reference2ObjectOpenHashMap<>();
        }

        putZone(Zone.DESERT, Blocks.STONE, Blocks.SANDSTONE);
        putZone(Zone.DESERT, Blocks.DEEPSLATE, Blocks.SANDSTONE);
        putZone(Zone.JUNGLE, Blocks.STONE, Blocks.MUD);
        putZone(Zone.JUNGLE, Blocks.DEEPSLATE, Blocks.PACKED_MUD);
        putZone(Zone.ICE, Blocks.STONE, Blocks.PACKED_ICE);
        putZone(Zone.ICE, Blocks.DEEPSLATE, Blocks.BLUE_ICE);
        putZone(Zone.REEF, Blocks.STONE, Blocks.SANDSTONE);
        putBiomeOnly(Zone.REEF, Blocks.STONE, Blocks.SANDSTONE);
        putBiomeOnly(Zone.REEF, Blocks.DEEPSLATE, Blocks.SANDSTONE);

        putBiomeOnly(Zone.ICE, Blocks.WATER, Blocks.ICE);
        putBiomeOnly(Zone.ICE, Blocks.LAVA, Blocks.POWDER_SNOW);
        // replace water with sand in the desert
        putBiomeOnly(Zone.DESERT, Blocks.WATER, Blocks.SAND);
        // replace lava with water because lava would burn the jungle down
        putBiomeOnly(Zone.JUNGLE, Blocks.LAVA, Blocks.WATER);

        for (Zone zone : Zone.VALUES)
        {
            SOURCES.addAll(BY_ZONE[zone.ordinal()].keySet());
            SOURCES.addAll(BIOME_ONLY[zone.ordinal()].keySet());
        }
    }

    private static void putZone(Zone zone, Block from, Block to)
    {
        BY_ZONE[zone.ordinal()].put(from, to.defaultBlockState());
    }

    private static void putBiomeOnly(Zone zone, Block from, Block to)
    {
        BIOME_ONLY[zone.ordinal()].put(from, to.defaultBlockState());
    }

    public static boolean isSource(BlockState state)
    {
        return SOURCES.contains(state.getBlock());
    }

    // inBiome = the zone biome, not under its surface biome
    // null = the zone leaves the state alone
    public static BlockState convert(Zone zone, boolean inBiome, BlockState state)
    {
        if (inBiome)
        {
            BlockState converted = BIOME_ONLY[zone.ordinal()].get(state.getBlock());
            if (converted != null)
                return converted;
        }
        return BY_ZONE[zone.ordinal()].get(state.getBlock());
    }

    private Conversions()
    {
    }
}
