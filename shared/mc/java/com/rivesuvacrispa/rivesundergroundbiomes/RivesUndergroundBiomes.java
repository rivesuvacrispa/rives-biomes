package com.rivesuvacrispa.rivesundergroundbiomes;

import com.rivesuvacrispa.rivesundergroundbiomes.platform.PlatformHelper;

import java.util.Objects;

public final class RivesUndergroundBiomes
{
    public static final String MOD_ID = ModConstants.MOD_ID;

    private static volatile PlatformHelper platform;

    private RivesUndergroundBiomes()
    {
    }

    public static void init(PlatformHelper platformHelper)
    {
        platform = Objects.requireNonNull(platformHelper, "platformHelper");
        ModConstants.LOG.info(
                "Initializing {} on {} (Minecraft {}, dev={})",
                ModConstants.MOD_NAME,
                platform.getPlatformName(),
                platform.getMinecraftVersion(),
                platform.isDevelopmentEnvironment());
    }

    public static PlatformHelper platform()
    {
        PlatformHelper current = platform;
        if (current == null)
        {
            throw new IllegalStateException(ModConstants.MOD_NAME + " has not been initialized yet");
        }
        return current;
    }
}
