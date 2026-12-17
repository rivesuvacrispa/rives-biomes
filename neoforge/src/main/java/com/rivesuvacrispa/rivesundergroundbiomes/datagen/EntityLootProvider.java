package com.rivesuvacrispa.rivesundergroundbiomes.datagen;

import com.rivesuvacrispa.rivesundergroundbiomes.ModEntities;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceWithEnchantedBonusCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.function.BiConsumer;

public class EntityLootProvider implements LootTableSubProvider
{
    private final HolderLookup.Provider registries;

    public EntityLootProvider(HolderLookup.Provider registries)
    {
        this.registries = registries;
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> exporter)
    {
        exporter.accept(ModEntities.FROZEN.getDefaultLootTable(), withExtra(EntityType.ZOMBIE, Items.ICE));
        exporter.accept(ModEntities.MUMMY_SKELETON.getDefaultLootTable(), withExtra(EntityType.SKELETON, Items.SAND));
    }

    private LootTable.Builder withExtra(EntityType<?> vanilla, ItemLike extra)
    {
        return LootTable.lootTable()
                .withPool(LootPool.lootPool().add(NestedLootTable.lootTableReference(vanilla.getDefaultLootTable())))
                .withPool(LootPool.lootPool()
                        .add(LootItem.lootTableItem(extra)
                                .apply(EnchantedCountIncreaseFunction.lootingMultiplier(
                                        registries, UniformGenerator.between(0, 1))))
                        .when(LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(
                                registries, 0.65F, 0.1F)));
    }
}
