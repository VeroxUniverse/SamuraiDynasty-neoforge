package net.veroxuniverse.samurai_dynasty.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.veroxuniverse.samurai_dynasty.entity.ModEntityTypes;
import net.veroxuniverse.samurai_dynasty.entity.boss.DuoBossPair;
import net.veroxuniverse.samurai_dynasty.entity.custom.FujinEntity;
import net.veroxuniverse.samurai_dynasty.entity.custom.RaijinEntity;
import net.veroxuniverse.samurai_dynasty.entity.custom.StormCrystalEntity;
import net.veroxuniverse.samurai_dynasty.registry.BlocksRegistry;

import java.util.List;

public class TaikoDrumBlock extends HorizontalDirectionalBlock {

    public static final MapCodec<TaikoDrumBlock> CODEC = simpleCodec(TaikoDrumBlock::new);
    public static final IntegerProperty RITUAL_STAGE = IntegerProperty.create("ritual_stage", 0, 6);

    public static final int TOTEM_DISTANCE = 4;
    private static final int TOTEM_STAGE_DELAY = 15;
    private static final int WIND_STAGE_DELAY = 30;
    private static final int SPAWN_STAGE_DELAY = 30;
    private static final int STAGE_WIND = 5;
    private static final int STAGE_SPAWN = 6;
    private static final double BOSS_SEARCH_RADIUS = 64.0D;
    private static final double MESSAGE_RADIUS = 32.0D;
    private static final double WIND_RADIUS = 10.0D;
    private static final double WIND_PUSH = 0.9D;
    private static final double BOSS_SPAWN_HEIGHT = 8.0D;
    private static final double BOSS_SPAWN_OFFSET = 6.0D;
    private static final int STORM_DURATION = 12000;
    private static final int CRYSTAL_RADIUS = 10;
    private static final int CRYSTAL_PILLAR_HEIGHT = 4;

    private static final VoxelShape SHAPE = Block.box(1.0D, 0.0D, 1.0D, 15.0D, 16.0D, 15.0D);

    public TaikoDrumBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH)
                .setValue(RITUAL_STAGE, 0));
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, RITUAL_STAGE);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        ServerLevel serverLevel = (ServerLevel) level;
        playDrumHit(serverLevel, pos);

        if (state.getValue(RITUAL_STAGE) > 0) {
            return InteractionResult.CONSUME;
        }

        if (bossesNearby(serverLevel, pos)) {
            player.displayClientMessage(Component.translatable("message.samurai_dynasty.taiko_drum.storm_active"), true);
            return InteractionResult.CONSUME;
        }

        int totems = countTotems(serverLevel, pos);
        if (totems < 4) {
            player.displayClientMessage(Component.translatable("message.samurai_dynasty.taiko_drum.missing_totems", totems), true);
            return InteractionResult.CONSUME;
        }

        serverLevel.setBlock(pos, state.setValue(RITUAL_STAGE, 1), 3);
        serverLevel.scheduleTick(pos, this, TOTEM_STAGE_DELAY);
        serverLevel.playSound(null, pos, SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.BLOCKS, 1.5F, 0.6F);
        return InteractionResult.CONSUME;
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int stage = state.getValue(RITUAL_STAGE);
        if (stage == 0) {
            return;
        }

        if (stage <= 4) {
            BlockPos totem = totemPositions(pos).get(stage - 1);
            if (!level.getBlockState(totem).is(BlocksRegistry.STORM_TOTEM.get())) {
                abortRitual(level, pos, state);
                return;
            }
            strikeTotem(level, pos, totem);
            int next = stage + 1;
            level.setBlock(pos, state.setValue(RITUAL_STAGE, next), 3);
            level.scheduleTick(pos, this, next == STAGE_WIND ? WIND_STAGE_DELAY : TOTEM_STAGE_DELAY);
            return;
        }

        if (stage == STAGE_WIND) {
            releaseWind(level, pos);
            level.setBlock(pos, state.setValue(RITUAL_STAGE, STAGE_SPAWN), 3);
            level.scheduleTick(pos, this, SPAWN_STAGE_DELAY);
            return;
        }

        spawnBosses(level, pos);
        level.setBlock(pos, state.setValue(RITUAL_STAGE, 0), 3);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (state.getValue(RITUAL_STAGE) == 0) {
            return;
        }
        for (int i = 0; i < 3; i++) {
            double angle = random.nextDouble() * Math.PI * 2.0D;
            double radius = 1.0D + random.nextDouble() * 2.5D;
            level.addParticle(ParticleTypes.CLOUD,
                    pos.getX() + 0.5D + Math.cos(angle) * radius,
                    pos.getY() + 0.2D + random.nextDouble() * 2.0D,
                    pos.getZ() + 0.5D + Math.sin(angle) * radius,
                    -Math.sin(angle) * 0.15D, 0.02D, Math.cos(angle) * 0.15D);
        }
    }

    public static List<BlockPos> totemPositions(BlockPos drum) {
        return List.of(
                drum.north(TOTEM_DISTANCE),
                drum.east(TOTEM_DISTANCE),
                drum.south(TOTEM_DISTANCE),
                drum.west(TOTEM_DISTANCE)
        );
    }

    private static int countTotems(Level level, BlockPos drum) {
        int count = 0;
        for (BlockPos totem : totemPositions(drum)) {
            if (level.getBlockState(totem).is(BlocksRegistry.STORM_TOTEM.get())) {
                count++;
            }
        }
        return count;
    }

    private static boolean bossesNearby(ServerLevel level, BlockPos pos) {
        AABB area = new AABB(pos).inflate(BOSS_SEARCH_RADIUS);
        return !level.getEntitiesOfClass(RaijinEntity.class, area).isEmpty()
                || !level.getEntitiesOfClass(FujinEntity.class, area).isEmpty();
    }

    private static void playDrumHit(ServerLevel level, BlockPos pos) {
        level.playSound(null, pos, SoundEvents.NOTE_BLOCK_BASEDRUM.value(), SoundSource.BLOCKS, 2.0F, 0.5F);
        level.sendParticles(ParticleTypes.NOTE, pos.getX() + 0.5D, pos.getY() + 1.2D, pos.getZ() + 0.5D,
                1, 0.0D, 0.0D, 0.0D, 0.0D);
    }

    private static void strikeTotem(ServerLevel level, BlockPos drum, BlockPos totem) {
        LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(level);
        if (bolt != null) {
            bolt.snapTo(Vec3.atBottomCenterOf(totem.above()));
            bolt.setVisualOnly(true);
            level.addFreshEntity(bolt);
        }

        Vec3 from = Vec3.atCenterOf(totem).add(0.0D, 0.6D, 0.0D);
        Vec3 to = Vec3.atCenterOf(drum).add(0.0D, 0.4D, 0.0D);
        int steps = 16;
        for (int i = 0; i <= steps; i++) {
            Vec3 point = from.lerp(to, (double) i / steps);
            level.sendParticles(ParticleTypes.ELECTRIC_SPARK, point.x, point.y, point.z, 2, 0.05D, 0.05D, 0.05D, 0.0D);
        }
        playDrumHit(level, drum);
    }

    private static void releaseWind(ServerLevel level, BlockPos pos) {
        for (BlockPos totem : totemPositions(pos)) {
            level.destroyBlock(totem, false);
            level.sendParticles(ParticleTypes.GUST, totem.getX() + 0.5D, totem.getY() + 0.5D, totem.getZ() + 0.5D,
                    1, 0.0D, 0.0D, 0.0D, 0.0D);
        }

        Vec3 center = Vec3.atCenterOf(pos);
        for (int i = 0; i < 48; i++) {
            double angle = (Math.PI * 2.0D / 48.0D) * i;
            level.sendParticles(ParticleTypes.CLOUD,
                    center.x + Math.cos(angle) * 2.0D, center.y, center.z + Math.sin(angle) * 2.0D,
                    0, Math.cos(angle), 0.1D, Math.sin(angle), 0.6D);
        }

        AABB area = new AABB(pos).inflate(WIND_RADIUS);
        for (ServerPlayer player : level.getEntitiesOfClass(ServerPlayer.class, area)) {
            Vec3 push = player.position().subtract(center).multiply(1.0D, 0.0D, 1.0D);
            if (push.lengthSqr() < 1.0E-4D) {
                continue;
            }
            player.push(push.normalize().x * WIND_PUSH, 0.35D, push.normalize().z * WIND_PUSH);
            player.syncVelocity = true;
        }

        level.playSound(null, pos, SoundEvents.BREEZE_SHOOT, SoundSource.HOSTILE, 2.5F, 0.6F);
    }

    private static void spawnBosses(ServerLevel level, BlockPos pos) {
        RaijinEntity raijin = ModEntityTypes.RAIJIN.get().create(level);
        FujinEntity fujin = ModEntityTypes.FUJIN.get().create(level);
        if (raijin == null || fujin == null) {
            return;
        }

        double x = pos.getX() + 0.5D;
        double y = pos.getY() + BOSS_SPAWN_HEIGHT;
        double z = pos.getZ() + 0.5D;
        raijin.snapTo(x - BOSS_SPAWN_OFFSET, y, z, 0.0F, 0.0F);
        fujin.snapTo(x + BOSS_SPAWN_OFFSET, y, z, 0.0F, 0.0F);

        DuoBossPair pair = new DuoBossPair();
        pair.link(raijin, fujin);
        raijin.setDuoPair(pair);
        fujin.setDuoPair(pair);

        level.addFreshEntity(raijin);
        level.addFreshEntity(fujin);

        LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(level);
        if (bolt != null) {
            bolt.snapTo(x - BOSS_SPAWN_OFFSET, y, z);
            bolt.setVisualOnly(true);
            level.addFreshEntity(bolt);
        }
        level.sendParticles(ParticleTypes.GUST_EMITTER_LARGE, x + BOSS_SPAWN_OFFSET, y, z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
        level.playSound(null, pos, SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.HOSTILE, 4.0F, 0.5F);

        level.setWeatherParameters(0, STORM_DURATION, true, true);
        spawnStormCrystals(level, pos);
    }

    private static void spawnStormCrystals(ServerLevel level, BlockPos center) {
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            int px = center.getX() + direction.getStepX() * CRYSTAL_RADIUS;
            int pz = center.getZ() + direction.getStepZ() * CRYSTAL_RADIUS;
            int groundY = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, px, pz);
            BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos(px, groundY, pz);
            for (int i = 0; i < CRYSTAL_PILLAR_HEIGHT; i++) {
                if (level.getBlockState(cursor).canBeReplaced()) {
                    level.setBlock(cursor, BlocksRegistry.POLISHED_SPIRIT_STONE.get().defaultBlockState(), 3);
                }
                cursor.move(Direction.UP);
            }
            StormCrystalEntity crystal = ModEntityTypes.STORM_CRYSTAL.get().create(level);
            if (crystal == null) {
                continue;
            }
            crystal.snapTo(px + 0.5D, cursor.getY(), pz + 0.5D, 0.0F, 0.0F);
            level.addFreshEntity(crystal);
            LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(level);
            if (bolt != null) {
                bolt.snapTo(px + 0.5D, cursor.getY(), pz + 0.5D);
                bolt.setVisualOnly(true);
                level.addFreshEntity(bolt);
            }
        }
    }

    private static void abortRitual(ServerLevel level, BlockPos pos, BlockState state) {
        level.setBlock(pos, state.setValue(RITUAL_STAGE, 0), 3);
        AABB area = new AABB(pos).inflate(MESSAGE_RADIUS);
        for (ServerPlayer player : level.getEntitiesOfClass(ServerPlayer.class, area)) {
            player.displayClientMessage(Component.translatable("message.samurai_dynasty.taiko_drum.ritual_broken"), true);
        }
        level.playSound(null, pos, SoundEvents.NOTE_BLOCK_BASEDRUM.value(), SoundSource.BLOCKS, 1.0F, 0.3F);
    }
}
