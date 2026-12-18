package com.rivesuvacrispa.rivesundergroundbiomes.datagen;

import com.rivesuvacrispa.rivesundergroundbiomes.block.ModBlockTags;
import com.rivesuvacrispa.rivesundergroundbiomes.world.ModBiomeTags;
import com.rivesuvacrispa.rivesundergroundbiomes.world.ModStructureTags;
import com.rivesuvacrispa.rivesundergroundbiomes.world.Zone;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.structure.BuiltinStructures;
import net.minecraft.world.level.levelgen.structure.Structure;

import java.util.concurrent.CompletableFuture;

public final class TagProviders
{
    static <T> TagKey<T> c(ResourceKey<? extends Registry<T>> registry, String path)
    {
        return TagKey.create(registry, ResourceLocation.fromNamespaceAndPath("c", path));
    }

    static <T> TagKey<T> forge(ResourceKey<? extends Registry<T>> registry, String path)
    {
        return TagKey.create(registry, ResourceLocation.fromNamespaceAndPath("forge", path));
    }

    public static class Blocks extends FabricTagProvider.BlockTagProvider
    {
        public Blocks(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registries)
        {
            super(output, registries);
        }

        @Override
        protected void addTags(HolderLookup.Provider registries)
        {
            getOrCreateTagBuilder(ModBlockTags.REEF_BARE)
                    .forceAddTag(BlockTags.BASE_STONE_OVERWORLD)
                    .forceAddTag(BlockTags.COAL_ORES)
                    .forceAddTag(BlockTags.COPPER_ORES)
                    .forceAddTag(BlockTags.DIAMOND_ORES)
                    .forceAddTag(BlockTags.EMERALD_ORES)
                    .forceAddTag(BlockTags.GOLD_ORES)
                    .forceAddTag(BlockTags.IRON_ORES)
                    .forceAddTag(BlockTags.LAPIS_ORES)
                    .forceAddTag(BlockTags.REDSTONE_ORES);
            getOrCreateTagBuilder(ModBlockTags.REEF_STRUCTURE)
                    .add(
                            net.minecraft.world.level.block.Blocks.CHEST,
                            net.minecraft.world.level.block.Blocks.COPPER_BLOCK,
                            net.minecraft.world.level.block.Blocks.CUT_COPPER,
                            net.minecraft.world.level.block.Blocks.CUT_COPPER_STAIRS,
                            net.minecraft.world.level.block.Blocks.CUT_COPPER_SLAB,
                            net.minecraft.world.level.block.Blocks.WAXED_COPPER_BLOCK,
                            net.minecraft.world.level.block.Blocks.WAXED_CUT_COPPER,
                            net.minecraft.world.level.block.Blocks.WAXED_CUT_COPPER_STAIRS,
                            net.minecraft.world.level.block.Blocks.WAXED_CUT_COPPER_SLAB,
                            net.minecraft.world.level.block.Blocks.EXPOSED_COPPER,
                            net.minecraft.world.level.block.Blocks.EXPOSED_CUT_COPPER,
                            net.minecraft.world.level.block.Blocks.EXPOSED_CUT_COPPER_STAIRS,
                            net.minecraft.world.level.block.Blocks.EXPOSED_CUT_COPPER_SLAB,
                            net.minecraft.world.level.block.Blocks.WAXED_EXPOSED_COPPER,
                            net.minecraft.world.level.block.Blocks.WAXED_EXPOSED_CUT_COPPER,
                            net.minecraft.world.level.block.Blocks.WAXED_EXPOSED_CUT_COPPER_STAIRS,
                            net.minecraft.world.level.block.Blocks.WAXED_EXPOSED_CUT_COPPER_SLAB,
                            net.minecraft.world.level.block.Blocks.WEATHERED_COPPER,
                            net.minecraft.world.level.block.Blocks.WEATHERED_CUT_COPPER,
                            net.minecraft.world.level.block.Blocks.WEATHERED_CUT_COPPER_STAIRS,
                            net.minecraft.world.level.block.Blocks.WEATHERED_CUT_COPPER_SLAB,
                            net.minecraft.world.level.block.Blocks.WAXED_WEATHERED_COPPER,
                            net.minecraft.world.level.block.Blocks.WAXED_WEATHERED_CUT_COPPER,
                            net.minecraft.world.level.block.Blocks.WAXED_WEATHERED_CUT_COPPER_STAIRS,
                            net.minecraft.world.level.block.Blocks.WAXED_WEATHERED_CUT_COPPER_SLAB,
                            net.minecraft.world.level.block.Blocks.OXIDIZED_COPPER,
                            net.minecraft.world.level.block.Blocks.OXIDIZED_CUT_COPPER,
                            net.minecraft.world.level.block.Blocks.OXIDIZED_CUT_COPPER_STAIRS,
                            net.minecraft.world.level.block.Blocks.OXIDIZED_CUT_COPPER_SLAB,
                            net.minecraft.world.level.block.Blocks.WAXED_OXIDIZED_COPPER,
                            net.minecraft.world.level.block.Blocks.WAXED_OXIDIZED_CUT_COPPER,
                            net.minecraft.world.level.block.Blocks.WAXED_OXIDIZED_CUT_COPPER_STAIRS,
                            net.minecraft.world.level.block.Blocks.WAXED_OXIDIZED_CUT_COPPER_SLAB,
                            net.minecraft.world.level.block.Blocks.DARK_PRISMARINE,
                            net.minecraft.world.level.block.Blocks.PRISMARINE_BRICKS,
                            net.minecraft.world.level.block.Blocks.PRISMARINE_BRICK_STAIRS,
                            net.minecraft.world.level.block.Blocks.PRISMARINE_BRICK_SLAB,
                            net.minecraft.world.level.block.Blocks.GLASS,
                            net.minecraft.world.level.block.Blocks.SPAWNER,
                            net.minecraft.world.level.block.Blocks.BARREL,
                            net.minecraft.world.level.block.Blocks.BLAST_FURNACE,
                            net.minecraft.world.level.block.Blocks.REDSTONE_LAMP,
                            net.minecraft.world.level.block.Blocks.LIGHTNING_ROD,
                            net.minecraft.world.level.block.Blocks.LADDER,
                            net.minecraft.world.level.block.Blocks.SPRUCE_STAIRS,
                            net.minecraft.world.level.block.Blocks.DECORATED_POT,
                            net.minecraft.world.level.block.Blocks.GOLD_BLOCK,
                            net.minecraft.world.level.block.Blocks.RAW_GOLD_BLOCK,
                            net.minecraft.world.level.block.Blocks.EMERALD_BLOCK,
                            net.minecraft.world.level.block.Blocks.LAPIS_BLOCK,
                            net.minecraft.world.level.block.Blocks.WET_SPONGE,
                            net.minecraft.world.level.block.Blocks.SEA_LANTERN);
            getOrCreateTagBuilder(ModBlockTags.PRISMARINE_MASONRY)
                    .add(
                            net.minecraft.world.level.block.Blocks.PRISMARINE_BRICKS,
                            net.minecraft.world.level.block.Blocks.PRISMARINE_BRICK_STAIRS,
                            net.minecraft.world.level.block.Blocks.PRISMARINE_BRICK_SLAB,
                            net.minecraft.world.level.block.Blocks.DARK_PRISMARINE);
            getOrCreateTagBuilder(ModBlockTags.ROOT_PIERCEABLE)
                    .forceAddTag(BlockTags.BASE_STONE_OVERWORLD)
                    .forceAddTag(BlockTags.DIRT)
                    .add(net.minecraft.world.level.block.Blocks.GRAVEL, net.minecraft.world.level.block.Blocks.CLAY);
        }
    }

    public static class Biomes extends FabricTagProvider<Biome>
    {
        public Biomes(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registries)
        {
            super(output, Registries.BIOME, registries);
        }

        @Override
        protected void addTags(HolderLookup.Provider registries)
        {
            getOrCreateTagBuilder(Zone.DESERT.surfaceTag)
                    .add(net.minecraft.world.level.biome.Biomes.DESERT)
                    .addOptionalTag(c(Registries.BIOME, "desert"))
                    .addOptionalTag(c(Registries.BIOME, "is_desert"))
                    .addOptionalTag(forge(Registries.BIOME, "is_desert"));
            getOrCreateTagBuilder(Zone.JUNGLE.surfaceTag)
                    .forceAddTag(BiomeTags.IS_JUNGLE)
                    .addOptionalTag(c(Registries.BIOME, "jungle"))
                    .addOptionalTag(c(Registries.BIOME, "is_jungle"))
                    .addOptionalTag(ResourceLocation.fromNamespaceAndPath("natures_spirit", "is_tropical_woods"))
                    .addOptional(ResourceLocation.fromNamespaceAndPath("regions_unexplored", "bamboo_forest"));
            getOrCreateTagBuilder(Zone.ICE.surfaceTag)
                    .add(
                            net.minecraft.world.level.biome.Biomes.SNOWY_PLAINS,
                            net.minecraft.world.level.biome.Biomes.ICE_SPIKES,
                            net.minecraft.world.level.biome.Biomes.SNOWY_TAIGA,
                            net.minecraft.world.level.biome.Biomes.SNOWY_BEACH,
                            net.minecraft.world.level.biome.Biomes.FROZEN_RIVER,
                            net.minecraft.world.level.biome.Biomes.FROZEN_OCEAN,
                            net.minecraft.world.level.biome.Biomes.DEEP_FROZEN_OCEAN,
                            net.minecraft.world.level.biome.Biomes.GROVE,
                            net.minecraft.world.level.biome.Biomes.SNOWY_SLOPES,
                            net.minecraft.world.level.biome.Biomes.FROZEN_PEAKS,
                            net.minecraft.world.level.biome.Biomes.JAGGED_PEAKS)
                    .addOptionalTag(c(Registries.BIOME, "snowy"))
                    .addOptionalTag(c(Registries.BIOME, "icy"))
                    .addOptionalTag(c(Registries.BIOME, "is_snowy"))
                    .addOptionalTag(c(Registries.BIOME, "is_icy"))
                    .addOptionalTag(forge(Registries.BIOME, "is_snowy"))
                    .addOptional(ResourceLocation.fromNamespaceAndPath("biomeswevegone", "frosted_taiga"))
                    .addOptional(ResourceLocation.fromNamespaceAndPath("biomeswevegone", "frosted_coniferous_forest"))
                    .addOptional(ResourceLocation.fromNamespaceAndPath("natures_spirit", "snowy_redwood_forest"));
            getOrCreateTagBuilder(Zone.REEF.surfaceTag).add(net.minecraft.world.level.biome.Biomes.WARM_OCEAN);
            getOrCreateTagBuilder(ModBiomeTags.NO_UNDERGROUND_ZONE)
                    .addOptional(ResourceLocation.fromNamespaceAndPath("natures_spirit", "snowcapped_red_peaks"))
                    .addOptionalTag(c(Registries.BIOME, "caves"))
                    .addOptionalTag(c(Registries.BIOME, "is_cave"))
                    .addOptionalTag(c(Registries.BIOME, "is_underground"))
                    .addOptionalTag(forge(Registries.BIOME, "is_underground"));

            getOrCreateTagBuilder(ModBiomeTags.REPLACEABLE_CAVES)
                    .add(
                            net.minecraft.world.level.biome.Biomes.LUSH_CAVES,
                            net.minecraft.world.level.biome.Biomes.DRIPSTONE_CAVES)
                    .addTag(ModBiomeTags.TERRALITH_CAVES)
                    .addTag(ModBiomeTags.YUNGS_CAVES);
            FabricTagBuilder terralith = getOrCreateTagBuilder(ModBiomeTags.TERRALITH_CAVES);
            for (String cave : new String[]
            {
                    "andesite_caves", "deep_caves", "diorite_caves", "frostfire_caves", "fungal_caves",
                    "granite_caves", "infested_caves", "mantle_caves", "thermal_caves", "tuff_caves"
            })
            {
                terralith.addOptional(ResourceLocation.fromNamespaceAndPath("terralith", "cave/" + cave));
            }
            getOrCreateTagBuilder(ModBiomeTags.YUNGS_CAVES)
                    .addOptional(ResourceLocation.fromNamespaceAndPath("yungscavebiomes", "lost_caves"))
                    .addOptional(ResourceLocation.fromNamespaceAndPath("yungscavebiomes", "frosted_caves"));
            getOrCreateTagBuilder(ModBiomeTags.INHERITS_NEIGHBOURS)
                    .forceAddTag(BiomeTags.IS_RIVER)
                    .forceAddTag(BiomeTags.IS_BEACH);

            for (Zone zone : Zone.VALUES)
            {
                getOrCreateTagBuilder(BiomeTags.IS_OVERWORLD).add(zone.biome);
                getOrCreateTagBuilder(c(Registries.BIOME, "caves")).add(zone.biome);
                if (zone != Zone.REEF)
                    getOrCreateTagBuilder(BiomeTags.HAS_MINESHAFT).add(zone.biome);
            }
            getOrCreateTagBuilder(BiomeTags.PLAYS_UNDERWATER_MUSIC).add(Zone.REEF.biome);
            getOrCreateTagBuilder(BiomeTags.SNOW_GOLEM_MELTS).add(Zone.DESERT.biome);
            getOrCreateTagBuilder(c(Registries.BIOME, "climate_hot")).add(Zone.DESERT.biome, Zone.JUNGLE.biome);
            getOrCreateTagBuilder(c(Registries.BIOME, "climate_dry")).add(Zone.DESERT.biome);
            getOrCreateTagBuilder(c(Registries.BIOME, "climate_wet")).add(Zone.JUNGLE.biome);
            getOrCreateTagBuilder(c(Registries.BIOME, "climate_cold")).add(Zone.ICE.biome);
            getOrCreateTagBuilder(TagKey.create(
                    Registries.BIOME,
                    ResourceLocation.fromNamespaceAndPath("stoneholm", "has_structure/underground_village")))
                    .add(Zone.JUNGLE.biome, Zone.ICE.biome);
        }
    }

    public static class Structures extends FabricTagProvider<Structure>
    {
        public Structures(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registries)
        {
            super(output, Registries.STRUCTURE, registries);
        }

        @Override
        protected void addTags(HolderLookup.Provider registries)
        {
            getOrCreateTagBuilder(ModStructureTags.REEF_AVOIDS)
                    .add(BuiltinStructures.STRONGHOLD, BuiltinStructures.ANCIENT_CITY);
            getOrCreateTagBuilder(ModStructureTags.NOT_IN_REEF)
                    .add(BuiltinStructures.MINESHAFT, BuiltinStructures.MINESHAFT_MESA);
        }
    }

    private TagProviders()
    {
    }
}
