package com.rivesuvacrispa.rivesundergroundbiomes.datagen;

import com.rivesuvacrispa.rivesundergroundbiomes.ModBlocks;
import com.rivesuvacrispa.rivesundergroundbiomes.block.Host;
import com.rivesuvacrispa.rivesundergroundbiomes.block.OreKind;
import com.rivesuvacrispa.rivesundergroundbiomes.util.ModIds;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.ICondition;
import org.jetbrains.annotations.Nullable;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class RecipeProvider extends net.minecraft.data.recipes.RecipeProvider
{
    public RecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries)
    {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output)
    {
        generate(new OwnNamespace(output));
    }

    private void generate(RecipeOutput exporter)
    {
        for (Host host : Host.VALUES)
        {
            for (OreKind kind : OreKind.VALUES)
            {
                cook(exporter, ModBlocks.ore(host, kind), kind.smeltResult, kind.smeltXp);
            }
        }

        oneToOneConversionRecipe(exporter, Items.SANDSTONE, ModBlocks.SANDSLATE, null, 2);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, Items.GLOW_ITEM_FRAME)
                .requires(Items.ITEM_FRAME)
                .requires(ModBlocks.GLOWSHROOM)
                .unlockedBy(getHasName(ModBlocks.GLOWSHROOM), has(ModBlocks.GLOWSHROOM))
                .save(exporter, ModIds.id("glow_item_frame_from_glowshroom"));
        oneToOneConversionRecipe(exporter, Items.PACKED_MUD, ModBlocks.MUDSTONE, null, 2);
        oneToOneConversionRecipe(exporter, ModBlocks.PERMAFROST, ModBlocks.GLACISLATE, null, 2);
        oreSmelting(
                exporter,
                List.of(ModBlocks.PERMAFROST),
                RecipeCategory.BUILDING_BLOCKS,
                Items.STONE,
                0.1F,
                200,
                "stone");

        RecipeCategory blocks = RecipeCategory.BUILDING_BLOCKS;
        polished(exporter, blocks, ModBlocks.PERMAFROST_BRICKS, ModBlocks.PERMAFROST);
        stairBuilder(ModBlocks.PERMAFROST_BRICK_STAIRS, Ingredient.of(ModBlocks.PERMAFROST_BRICKS))
                .unlockedBy(getHasName(ModBlocks.PERMAFROST_BRICKS), has(ModBlocks.PERMAFROST_BRICKS))
                .save(exporter);
        slab(exporter, blocks, ModBlocks.PERMAFROST_BRICK_SLAB, ModBlocks.PERMAFROST_BRICKS);
        wall(exporter, RecipeCategory.DECORATIONS, ModBlocks.PERMAFROST_BRICK_WALL, ModBlocks.PERMAFROST_BRICKS);
        stonecutterResultFromBase(exporter, blocks, ModBlocks.PERMAFROST_BRICKS, ModBlocks.PERMAFROST);
        for (ItemLike base : List.of(ModBlocks.PERMAFROST, ModBlocks.PERMAFROST_BRICKS))
        {
            stonecutterResultFromBase(exporter, blocks, ModBlocks.PERMAFROST_BRICK_STAIRS, base);
            stonecutterResultFromBase(exporter, blocks, ModBlocks.PERMAFROST_BRICK_SLAB, base, 2);
            stonecutterResultFromBase(exporter, RecipeCategory.DECORATIONS, ModBlocks.PERMAFROST_BRICK_WALL, base);
        }

        polished(exporter, blocks, ModBlocks.PEARLSTONE_BRICKS, ModBlocks.PEARLSTONE);
        stairBuilder(ModBlocks.PEARLSTONE_BRICK_STAIRS, Ingredient.of(ModBlocks.PEARLSTONE_BRICKS))
                .unlockedBy(getHasName(ModBlocks.PEARLSTONE_BRICKS), has(ModBlocks.PEARLSTONE_BRICKS))
                .save(exporter);
        slab(exporter, blocks, ModBlocks.PEARLSTONE_BRICK_SLAB, ModBlocks.PEARLSTONE_BRICKS);
        wall(exporter, RecipeCategory.DECORATIONS, ModBlocks.PEARLSTONE_BRICK_WALL, ModBlocks.PEARLSTONE_BRICKS);
        stonecutterResultFromBase(exporter, blocks, ModBlocks.PEARLSTONE_BRICKS, ModBlocks.PEARLSTONE);
        chiseled(exporter, blocks, ModBlocks.CHISELED_PEARLSTONE, ModBlocks.PEARLSTONE_BRICK_SLAB);
        ShapedRecipeBuilder.shaped(blocks, ModBlocks.PEARLSTONE_PILLAR, 2)
                .define('#', ModBlocks.PEARLSTONE_BRICKS)
                .pattern("#")
                .pattern("#")
                .unlockedBy(getHasName(ModBlocks.PEARLSTONE_BRICKS), has(ModBlocks.PEARLSTONE_BRICKS))
                .save(exporter);
        smeltingResultFromBase(exporter, ModBlocks.SMOOTH_PEARLSTONE, ModBlocks.PEARLSTONE);
        smeltingResultFromBase(exporter, Items.GLASS, ModBlocks.PEARL_SAND);
        stairBuilder(ModBlocks.SMOOTH_PEARLSTONE_STAIRS, Ingredient.of(ModBlocks.SMOOTH_PEARLSTONE))
                .unlockedBy(getHasName(ModBlocks.SMOOTH_PEARLSTONE), has(ModBlocks.SMOOTH_PEARLSTONE))
                .save(exporter);
        slab(exporter, blocks, ModBlocks.SMOOTH_PEARLSTONE_SLAB, ModBlocks.SMOOTH_PEARLSTONE);
        wall(exporter, RecipeCategory.DECORATIONS, ModBlocks.SMOOTH_PEARLSTONE_WALL, ModBlocks.SMOOTH_PEARLSTONE);
        stonecutterResultFromBase(exporter, blocks, ModBlocks.SMOOTH_PEARLSTONE_STAIRS, ModBlocks.SMOOTH_PEARLSTONE);
        stonecutterResultFromBase(exporter, blocks, ModBlocks.SMOOTH_PEARLSTONE_SLAB, ModBlocks.SMOOTH_PEARLSTONE, 2);
        stonecutterResultFromBase(
                exporter, RecipeCategory.DECORATIONS, ModBlocks.SMOOTH_PEARLSTONE_WALL, ModBlocks.SMOOTH_PEARLSTONE);
        for (ItemLike base : List.of(ModBlocks.PEARLSTONE, ModBlocks.PEARLSTONE_BRICKS))
        {
            stonecutterResultFromBase(exporter, blocks, ModBlocks.PEARLSTONE_BRICK_STAIRS, base);
            stonecutterResultFromBase(exporter, blocks, ModBlocks.PEARLSTONE_BRICK_SLAB, base, 2);
            stonecutterResultFromBase(exporter, RecipeCategory.DECORATIONS, ModBlocks.PEARLSTONE_BRICK_WALL, base);
            stonecutterResultFromBase(exporter, blocks, ModBlocks.CHISELED_PEARLSTONE, base);
            stonecutterResultFromBase(exporter, blocks, ModBlocks.PEARLSTONE_PILLAR, base);
        }
    }

    private record OwnNamespace(RecipeOutput delegate) implements RecipeOutput
    {
        @Override
        public void accept(
                ResourceLocation id,
                Recipe<?> recipe,
                @Nullable AdvancementHolder advancement,
                ICondition... conditions)
        {
            ResourceLocation ownId = own(id);
            delegate.accept(ownId, recipe, advancement == null ? null : rewrite(advancement, id, ownId), conditions);
        }

        @Override
        public Advancement.Builder advancement()
        {
            return delegate.advancement();
        }

        private static AdvancementHolder rewrite(
                AdvancementHolder holder, ResourceLocation oldId, ResourceLocation newId)
        {
            Advancement value = holder.value();
            AdvancementRewards oldRewards = value.rewards();
            AdvancementRewards rewards = new AdvancementRewards(
                    oldRewards.experience(),
                    oldRewards.loot(),
                    oldRewards.recipes().stream()
                            .map(r -> r.equals(oldId) ? newId : r)
                            .toList(),
                    oldRewards.function());
            Map<String, Criterion<?>> criteria = new LinkedHashMap<>();
            value.criteria().forEach((name, criterion) ->
            {
                if (criterion.triggerInstance() instanceof RecipeUnlockedTrigger.TriggerInstance trigger
                        && trigger.recipe().equals(oldId))
                {
                    criteria.put(name, RecipeUnlockedTrigger.unlocked(newId));
                }
                else
                {
                    criteria.put(name, criterion);
                }
            });
            return new AdvancementHolder(
                    own(holder.id()),
                    new Advancement(
                            value.parent(),
                            value.display(),
                            rewards,
                            criteria,
                            value.requirements(),
                            value.sendsTelemetryEvent(),
                            value.name()));
        }

        private static ResourceLocation own(ResourceLocation id)
        {
            return ModIds.id(id.getPath());
        }
    }

    private static void cook(RecipeOutput exporter, ItemLike input, Item result, float xp)
    {
        String group = getItemName(result);
        oreSmelting(exporter, List.of(input), RecipeCategory.MISC, result, xp, 200, group);
        oreBlasting(exporter, List.of(input), RecipeCategory.MISC, result, xp, 100, group);
    }
}
