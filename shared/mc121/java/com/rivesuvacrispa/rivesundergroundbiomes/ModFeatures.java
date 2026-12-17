package com.rivesuvacrispa.rivesundergroundbiomes;

import com.rivesuvacrispa.rivesundergroundbiomes.util.ModIds;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.AncientRuinFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.AntBurrowFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.AttachedBlockFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.BeeNestFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.BuriedRelicFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.DungeonFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.FloodProcessor;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.GiantHiveFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.HangingCoralFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.IceBubbleFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.JungleShaftFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.MossCoatFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.NoiseNetFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.PrismarineGrottoFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.ReefCarpetFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.ReefGeodeFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.ReefShrineFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.ReefTempleFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.RibCageFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.RockFormationFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.RootTangleFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.RuinProcessor;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.SpeleothemFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.SpiderNestFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.SunkenSubmarineFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.SupportedBlobFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.UnderwaterGardenFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.VineCurtainFeature;
import com.rivesuvacrispa.rivesundergroundbiomes.world.feature.WaterCoatFeature;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;

import java.util.function.BiConsumer;

public final class ModFeatures
{
    public static SpeleothemFeature SPELEOTHEM;
    public static AttachedBlockFeature ATTACHED_BLOCK;
    public static RootTangleFeature ROOT_TANGLE;
    public static BeeNestFeature BEE_NEST;
    public static GiantHiveFeature GIANT_HIVE;
    public static SpiderNestFeature SPIDER_NEST;
    public static RibCageFeature RIB_CAGE;
    public static BuriedRelicFeature BURIED_RELIC;
    public static NoiseNetFeature NOISE_NET;
    public static MossCoatFeature MOSS_COAT;
    public static VineCurtainFeature VINE_CURTAIN;
    public static UnderwaterGardenFeature UNDERWATER_GARDEN;
    public static DungeonFeature DUNGEON;
    public static JungleShaftFeature JUNGLE_SHAFT;
    public static PrismarineGrottoFeature PRISMARINE_GROTTO;
    public static IceBubbleFeature ICE_BUBBLE;
    public static AntBurrowFeature ANT_BURROW;
    public static SupportedBlobFeature SUPPORTED_BLOB;
    public static WaterCoatFeature WATER_COAT;
    public static HangingCoralFeature HANGING_CORAL;
    public static RockFormationFeature ROCK_FORMATION;
    public static ReefCarpetFeature REEF_CARPET;
    public static ReefShrineFeature REEF_SHRINE;
    public static SunkenSubmarineFeature SUNKEN_SUBMARINE;
    public static ReefTempleFeature REEF_TEMPLE;
    public static AncientRuinFeature ANCIENT_RUIN;
    public static ReefGeodeFeature REEF_GEODE;

    public static StructureProcessorType<FloodProcessor> FLOOD_PROCESSOR;
    public static StructureProcessorType<RuinProcessor> RUIN_PROCESSOR;

    public static void registerFeatures(BiConsumer<ResourceLocation, Feature<?>> registrar)
    {
        SPELEOTHEM = register(registrar, "speleothem", new SpeleothemFeature());
        ATTACHED_BLOCK = register(registrar, "attached_block", new AttachedBlockFeature());
        ROOT_TANGLE = register(registrar, "root_tangle", new RootTangleFeature());
        BEE_NEST = register(registrar, "bee_nest", new BeeNestFeature());
        GIANT_HIVE = register(registrar, "giant_hive", new GiantHiveFeature());
        SPIDER_NEST = register(registrar, "spider_nest", new SpiderNestFeature());
        RIB_CAGE = register(registrar, "rib_cage", new RibCageFeature());
        BURIED_RELIC = register(registrar, "buried_relic", new BuriedRelicFeature());
        NOISE_NET = register(registrar, "noise_net", new NoiseNetFeature());
        MOSS_COAT = register(registrar, "moss_coat", new MossCoatFeature());
        VINE_CURTAIN = register(registrar, "vine_curtain", new VineCurtainFeature());
        UNDERWATER_GARDEN = register(registrar, "underwater_garden", new UnderwaterGardenFeature());
        DUNGEON = register(registrar, "dungeon", new DungeonFeature());
        JUNGLE_SHAFT = register(registrar, "jungle_shaft", new JungleShaftFeature());
        PRISMARINE_GROTTO = register(registrar, "prismarine_grotto", new PrismarineGrottoFeature());
        ICE_BUBBLE = register(registrar, "ice_bubble", new IceBubbleFeature());
        ANT_BURROW = register(registrar, "ant_burrow", new AntBurrowFeature());
        SUPPORTED_BLOB = register(registrar, "supported_blob", new SupportedBlobFeature());
        WATER_COAT = register(registrar, "water_coat", new WaterCoatFeature());
        HANGING_CORAL = register(registrar, "hanging_coral", new HangingCoralFeature());
        ROCK_FORMATION = register(registrar, "rock_formation", new RockFormationFeature());
        REEF_CARPET = register(registrar, "reef_carpet", new ReefCarpetFeature());
        REEF_SHRINE = register(registrar, "reef_shrine", new ReefShrineFeature());
        SUNKEN_SUBMARINE = register(registrar, "sunken_submarine", new SunkenSubmarineFeature());
        REEF_TEMPLE = register(registrar, "reef_temple", new ReefTempleFeature());
        ANCIENT_RUIN = register(registrar, "ancient_ruin", new AncientRuinFeature());
        REEF_GEODE = register(registrar, "reef_geode", new ReefGeodeFeature());
    }

    public static void registerProcessors(BiConsumer<ResourceLocation, StructureProcessorType<?>> registrar)
    {
        FLOOD_PROCESSOR = () -> FloodProcessor.CODEC;
        RUIN_PROCESSOR = () -> RuinProcessor.CODEC;
        registrar.accept(ModIds.id("flood"), FLOOD_PROCESSOR);
        registrar.accept(ModIds.id("ruin"), RUIN_PROCESSOR);
    }

    private static <C extends FeatureConfiguration, F extends Feature<C>> F register(
            BiConsumer<ResourceLocation, Feature<?>> registrar, String name, F feature)
    {
        registrar.accept(ModIds.id(name), feature);
        return feature;
    }

    private ModFeatures()
    {
    }
}
