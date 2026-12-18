package com.rivesuvacrispa.rivesundergroundbiomes;

import com.rivesuvacrispa.rivesundergroundbiomes.platform.FabricPlatformHelper;
import com.rivesuvacrispa.rivesundergroundbiomes.util.McCompat;
import com.rivesuvacrispa.rivesundergroundbiomes.util.McCompat121;
import com.rivesuvacrispa.rivesundergroundbiomes.util.ModIds;
import com.rivesuvacrispa.rivesundergroundbiomes.world.Conversions;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public final class RivesUndergroundBiomesFabric implements ModInitializer
{
    @Override
    public void onInitialize()
    {
        RivesUndergroundBiomes.init(new FabricPlatformHelper());
        McCompat.init(new McCompat121());

        ModFeatures.registerFeatures((id, feature) -> Registry.register(BuiltInRegistries.FEATURE, id, feature));
        ModFeatures.registerProcessors(
                (id, processor) -> Registry.register(BuiltInRegistries.STRUCTURE_PROCESSOR, id, processor));
        Conversions.build();

        // Built in resource packs to make other cave mods overwrite ours
        ModContainer mod = FabricLoader.getInstance().getModContainer(ModConstants.MOD_ID).orElseThrow();
        ResourceManagerHelper.registerBuiltinResourcePack(
                ModIds.id("keep_terralith_caves"),
                mod,
                "Terralith caves overwrite Rives'",
                ResourcePackActivationType.NORMAL);
        ResourceManagerHelper.registerBuiltinResourcePack(
                ModIds.id("keep_yungs_caves"),
                mod,
                "YUNG's caves overwrite Rives'",
                ResourcePackActivationType.NORMAL);
    }
}
