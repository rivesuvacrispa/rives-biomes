package com.rivesuvacrispa.rivesundergroundbiomes.platform;

import java.nio.file.Path;

public interface PlatformHelper
{
    String getPlatformName();

    String getMinecraftVersion();

    boolean isDevelopmentEnvironment();

    boolean isModLoaded(String modId);

    Path getConfigDirectory();
}
