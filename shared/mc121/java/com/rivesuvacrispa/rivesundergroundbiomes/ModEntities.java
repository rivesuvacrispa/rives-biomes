package com.rivesuvacrispa.rivesundergroundbiomes;

import com.rivesuvacrispa.rivesundergroundbiomes.entity.Ant;
import com.rivesuvacrispa.rivesundergroundbiomes.entity.Frozen;
import com.rivesuvacrispa.rivesundergroundbiomes.entity.JungleSlime;
import com.rivesuvacrispa.rivesundergroundbiomes.entity.JungleSpider;
import com.rivesuvacrispa.rivesundergroundbiomes.entity.MummySkeleton;
import com.rivesuvacrispa.rivesundergroundbiomes.util.ModIds;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Silverfish;
import net.minecraft.world.entity.monster.Spider;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.levelgen.Heightmap;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

public final class ModEntities
{
    @FunctionalInterface
    public interface SpawnEggFactory
    {
        SpawnEggItem create(
                Supplier<EntityType<? extends Mob>> type,
                int backgroundColor,
                int highlightColor,
                Item.Properties properties);
    }

    @FunctionalInterface
    public interface SpawnPlacementRegistrar
    {
        <T extends Mob> void register(
                EntityType<T> type,
                SpawnPlacementType placementType,
                Heightmap.Types heightmap,
                SpawnPlacements.SpawnPredicate<T> predicate);
    }

    public static final List<SpawnEggItem> SPAWN_EGGS = new ArrayList<>();

    public static EntityType<Ant> ANT;
    public static EntityType<MummySkeleton> MUMMY_SKELETON;
    public static EntityType<Frozen> FROZEN;
    public static EntityType<JungleSlime> JUNGLE_SLIME;
    public static EntityType<JungleSpider> JUNGLE_SPIDER;

    public static void registerTypes(BiConsumer<ResourceLocation, EntityType<?>> registrar)
    {
        ANT = register(
                registrar,
                "ant",
                EntityType.Builder.of(Ant::new, MobCategory.MONSTER)
                        .sized(0.4F, 0.3F)
                        .eyeHeight(0.13F)
                        .passengerAttachments(0.2375F)
                        .clientTrackingRange(8));
        MUMMY_SKELETON = register(
                registrar,
                "mummy_skeleton",
                EntityType.Builder.of(MummySkeleton::new, MobCategory.MONSTER)
                        .sized(0.6F, 1.99F)
                        .eyeHeight(1.74F)
                        .ridingOffset(-0.7F)
                        .clientTrackingRange(8));
        FROZEN = register(
                registrar,
                "frozen",
                EntityType.Builder.of(Frozen::new, MobCategory.MONSTER)
                        .sized(0.6F, 1.95F)
                        .eyeHeight(1.74F)
                        .passengerAttachments(2.0125F)
                        .ridingOffset(-0.7F)
                        .clientTrackingRange(8));
        JUNGLE_SLIME = register(
                registrar,
                "jungle_slime",
                EntityType.Builder.of(JungleSlime::new, MobCategory.MONSTER)
                        .sized(0.52F, 0.52F)
                        .eyeHeight(0.325F)
                        .spawnDimensionsScale(4.0F)
                        .clientTrackingRange(10));
        JUNGLE_SPIDER = register(
                registrar,
                "jungle_spider",
                EntityType.Builder.of(JungleSpider::new, MobCategory.MONSTER)
                        .sized(1.4F, 0.9F)
                        .eyeHeight(0.65F)
                        .passengerAttachments(0.765F)
                        .clientTrackingRange(8));
    }

    public static void registerSpawnEggs(BiConsumer<ResourceLocation, Item> registrar, SpawnEggFactory factory)
    {
        spawnEgg(registrar, factory, "ant", () -> ANT, 0x4A2414, 0xB0562E);
        spawnEgg(registrar, factory, "mummy_skeleton", () -> MUMMY_SKELETON, 0xD9C9A0, 0x6B5636);
        spawnEgg(registrar, factory, "frozen", () -> FROZEN, 0x8CC4DE, 0x2E5A73);
        spawnEgg(registrar, factory, "jungle_slime", () -> JUNGLE_SLIME, 0x4F8A2C, 0x8C6B2E);
        spawnEgg(registrar, factory, "jungle_spider", () -> JUNGLE_SPIDER, 0x2F3D1C, 0x8BBF3A);
    }

    public static void registerAttributes(BiConsumer<EntityType<? extends LivingEntity>, AttributeSupplier> registrar)
    {
        registrar.accept(ANT, Silverfish.createAttributes().build());
        registrar.accept(MUMMY_SKELETON, AbstractSkeleton.createAttributes().build());
        registrar.accept(
                FROZEN,
                Zombie.createAttributes()
                        .add(Attributes.MAX_HEALTH, 24.0)
                        .add(Attributes.MOVEMENT_SPEED, 0.21)
                        .build());
        registrar.accept(JUNGLE_SLIME, Monster.createMonsterAttributes().build());
        registrar.accept(JUNGLE_SPIDER, Spider.createAttributes().build());
    }

    // ants only come out of anthills so no spawn restriction
    public static void registerSpawnPlacements(SpawnPlacementRegistrar registrar)
    {
        registrar.register(
                MUMMY_SKELETON,
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules);
        registrar.register(
                FROZEN,
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules);
        registrar.register(
                JUNGLE_SLIME,
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                JungleSlime::checkJungleSlimeSpawnRules);
        registrar.register(
                JUNGLE_SPIDER,
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules);
    }

    private static <T extends Mob> EntityType<T> register(
            BiConsumer<ResourceLocation, EntityType<?>> registrar, String name, EntityType.Builder<T> builder)
    {
        EntityType<T> type = builder.build(ModIds.id(name).toString());
        registrar.accept(ModIds.id(name), type);
        return type;
    }

    private static void spawnEgg(
            BiConsumer<ResourceLocation, Item> registrar,
            SpawnEggFactory factory,
            String name,
            Supplier<EntityType<? extends Mob>> type,
            int eggColor,
            int eggSpots)
    {
        SpawnEggItem egg = factory.create(type, eggColor, eggSpots, new Item.Properties());
        registrar.accept(ModIds.id(name + "_spawn_egg"), egg);
        SPAWN_EGGS.add(egg);
        ModBlocks.ALL_ITEMS.add(egg);
    }

    private ModEntities()
    {
    }
}
