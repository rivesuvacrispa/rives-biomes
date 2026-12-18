package com.rivesuvacrispa.rivesundergroundbiomes.block;

import com.rivesuvacrispa.rivesundergroundbiomes.util.ModIds;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public final class ModBlockTags
{
    public static final TagKey<Block> ROOT_PIERCEABLE = TagKey.create(Registries.BLOCK, ModIds.id("root_pierceable"));
    public static final TagKey<Block> REEF_BARE = TagKey.create(Registries.BLOCK, ModIds.id("reef_bare"));
    public static final TagKey<Block> REEF_STRUCTURE = TagKey.create(Registries.BLOCK, ModIds.id("reef_structure"));
    // blocks that form reef structures; reef carpet grows on them and the ruins decay them
    public static final TagKey<Block> PRISMARINE_MASONRY = TagKey.create(Registries.BLOCK,
            ModIds.id("prismarine_masonry"));

    private ModBlockTags()
    {
    }
}
