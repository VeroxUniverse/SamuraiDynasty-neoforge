package net.veroxuniverse.samurai_dynasty.worldgen.structures;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;

import java.util.Optional;

public class DryLandStructure extends Structure {

    public static final MapCodec<DryLandStructure> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            settingsCodec(instance),
            Structure.DIRECT_CODEC.fieldOf("structure").forGetter(structure -> structure.delegate),
            Codec.intRange(0, 32).optionalFieldOf("check_radius", 4).forGetter(structure -> structure.checkRadius),
            Codec.intRange(0, 64).optionalFieldOf("max_height_difference", 4).forGetter(structure -> structure.maxHeightDifference)
    ).apply(instance, DryLandStructure::new));

    private final Structure delegate;
    private final int checkRadius;
    private final int maxHeightDifference;

    public DryLandStructure(StructureSettings settings, Structure delegate, int checkRadius, int maxHeightDifference) {
        super(settings);
        this.delegate = delegate;
        this.checkRadius = checkRadius;
        this.maxHeightDifference = maxHeightDifference;
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
        return this.delegate.findValidGenerationPoint(context)
                .filter(stub -> isDryLand(context, stub.position()));
    }

    private boolean isDryLand(GenerationContext context, BlockPos center) {
        ChunkGenerator generator = context.chunkGenerator();
        LevelHeightAccessor heightAccessor = context.heightAccessor();
        RandomState randomState = context.randomState();
        int r = this.checkRadius;
        int[][] offsets = {{0, 0}, {r, r}, {r, -r}, {-r, r}, {-r, -r}, {r, 0}, {-r, 0}, {0, r}, {0, -r}};

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (int[] offset : offsets) {
            int x = center.getX() + offset[0];
            int z = center.getZ() + offset[1];
            int surface = generator.getFirstOccupiedHeight(x, z, Heightmap.Types.WORLD_SURFACE_WG, heightAccessor, randomState);
            int floor = generator.getFirstOccupiedHeight(x, z, Heightmap.Types.OCEAN_FLOOR_WG, heightAccessor, randomState);
            if (surface != floor) {
                return false;
            }
            min = Math.min(min, floor);
            max = Math.max(max, floor);
        }
        return max - min <= this.maxHeightDifference;
    }

    @Override
    public StructureType<?> type() {
        return ModStructureTypes.DRY_LAND.get();
    }
}
