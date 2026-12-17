package com.rivesuvacrispa.rivesundergroundbiomes.util;

import com.rivesuvacrispa.rivesundergroundbiomes.ModConstants;
import net.minecraft.resources.ResourceLocation;

import java.util.Objects;

public final class ModIds
{
    private ModIds()
    {
    }

    public static ResourceLocation id(String path)
    {
        return Objects.requireNonNull(
                ResourceLocation.tryBuild(ModConstants.MOD_ID, path),
                "Invalid resource path: " + path);
    }
}
