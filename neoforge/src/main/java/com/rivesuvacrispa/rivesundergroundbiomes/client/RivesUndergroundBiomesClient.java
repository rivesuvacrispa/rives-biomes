package com.rivesuvacrispa.rivesundergroundbiomes.client;

import com.rivesuvacrispa.rivesundergroundbiomes.ModBlockEntities;
import com.rivesuvacrispa.rivesundergroundbiomes.ModBlocks;
import com.rivesuvacrispa.rivesundergroundbiomes.ModEntities;
import com.rivesuvacrispa.rivesundergroundbiomes.RivesUndergroundBiomes;
import com.rivesuvacrispa.rivesundergroundbiomes.entity.JungleSpider;
import com.rivesuvacrispa.rivesundergroundbiomes.util.ModIds;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.entity.SilverfishRenderer;
import net.minecraft.client.renderer.entity.SkeletonRenderer;
import net.minecraft.client.renderer.entity.SpiderRenderer;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.minecraft.world.entity.monster.Silverfish;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.block.Block;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = RivesUndergroundBiomes.MOD_ID, dist = Dist.CLIENT)
public final class RivesUndergroundBiomesClient
{
    private static final ResourceLocation ANT = ModIds.id("textures/entity/ant.png");
    private static final ResourceLocation MUMMY_SKELETON = ModIds.id("textures/entity/mummy_skeleton.png");
    private static final ResourceLocation FROZEN = ModIds.id("textures/entity/frozen.png");
    private static final ResourceLocation JUNGLE_SPIDER = ModIds.id("textures/entity/jungle_spider.png");

    public RivesUndergroundBiomesClient(IEventBus modBus)
    {
        modBus.addListener(RivesUndergroundBiomesClient::registerRenderers);
        modBus.addListener(RivesUndergroundBiomesClient::registerLayers);
        modBus.addListener(RivesUndergroundBiomesClient::registerClientExtensions);
        NeoForge.EVENT_BUS.addListener(QuicksandFog::fogColor);
        NeoForge.EVENT_BUS.addListener(QuicksandFog::fog);
    }

    private static void registerRenderers(EntityRenderersEvent.RegisterRenderers event)
    {
        event.registerBlockEntityRenderer(ModBlockEntities.BIOME_CHEST, BiomeChestRenderer::new);

        event.registerEntityRenderer(ModEntities.ANT, context -> new SilverfishRenderer(context)
        {
            @Override
            public ResourceLocation getTextureLocation(Silverfish entity)
            {
                return ANT;
            }
        });
        event.registerEntityRenderer(
                ModEntities.MUMMY_SKELETON, context -> new SkeletonRenderer<AbstractSkeleton>(context)
                {
                    @Override
                    public ResourceLocation getTextureLocation(AbstractSkeleton entity)
                    {
                        return MUMMY_SKELETON;
                    }
                });
        event.registerEntityRenderer(ModEntities.FROZEN, context -> new ZombieRenderer(context)
        {
            @Override
            public ResourceLocation getTextureLocation(Zombie entity)
            {
                return FROZEN;
            }
        });
        event.registerEntityRenderer(ModEntities.JUNGLE_SPIDER, context -> new SpiderRenderer<JungleSpider>(context)
        {
            @Override
            public ResourceLocation getTextureLocation(JungleSpider entity)
            {
                return JUNGLE_SPIDER;
            }
        });
        event.registerEntityRenderer(ModEntities.JUNGLE_SLIME, JungleSlimeRenderer::new);
    }

    private static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event)
    {
        event.registerLayerDefinition(JungleSlimeRenderer.SPIKES, JungleSlimeRenderer::createSpikesLayer);
    }

    private static void registerClientExtensions(RegisterClientExtensionsEvent event)
    {
        for (Block chest : ModBlocks.chests())
        {
            event.registerItem(
                    new IClientItemExtensions()
                    {
                        private BiomeChestItemRenderer renderer;

                        @Override
                        public BlockEntityWithoutLevelRenderer getCustomRenderer()
                        {
                            if (renderer == null)
                                renderer = new BiomeChestItemRenderer(chest);
                            return renderer;
                        }
                    },
                    chest.asItem());
        }
    }
}
