package com.rivesuvacrispa.rivesundergroundbiomes.world.feature;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

final class PrismarineGeode
{
    static final double SHELL = 2;

    static void place(
            WorldGenLevel level, BlockPos center, double core, double gap, boolean open, RandomSource random)
    {
        double radius = core + gap + SHELL;
        int reach = (int) Math.ceil(radius + 0.5);
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int dx = -reach; dx <= reach; dx++)
        {
            for (int dy = -reach; dy <= reach; dy++)
            {
                for (int dz = -reach; dz <= reach; dz++)
                {
                    double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
                    double r = distance + (random.nextDouble() - 0.5) * 0.5;
                    if (distance > core && r > radius)
                        continue;
                    BlockState state = level.getBlockState(pos.setWithOffset(center, dx, dy, dz));
                    if (!Carving.canOverwrite(state))
                        continue;
                    if (distance <= core)
                    {
                        Carving.set(level, pos, Blocks.PRISMARINE.defaultBlockState());
                    }
                    else if (r <= core + gap)
                    {
                        Carving.setWater(level, pos);
                    }
                    else if (!open || !isCave(state))
                    {
                        Carving.set(
                                level,
                                pos,
                                r <= core + gap + 1
                                        ? Blocks.PRISMARINE.defaultBlockState()
                                        : Blocks.DARK_PRISMARINE.defaultBlockState());
                    }
                }
            }
        }
    }

    private static boolean isCave(BlockState state)
    {
        return state.isAir() || !state.getFluidState().isEmpty();
    }

    private PrismarineGeode()
    {
    }
}
