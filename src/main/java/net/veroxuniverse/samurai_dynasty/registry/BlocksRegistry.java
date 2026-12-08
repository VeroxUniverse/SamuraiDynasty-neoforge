package net.veroxuniverse.samurai_dynasty.registry;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.data.worldgen.features.CaveFeatures;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.block.*;
import net.veroxuniverse.samurai_dynasty.item.LampBlockItem;
import net.veroxuniverse.samurai_dynasty.worldgen.ModTreeGrowers;

import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;

public class BlocksRegistry {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(SamuraiDynastyMod.MOD_ID);

    public static final DeferredBlock<Block> JADE_ORE = registerBlock("jade_ore",
            p -> new DropExperienceBlock(UniformInt.of(3, 7) ,p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_ORE)
                    .strength(4f).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> DEEPSLATE_JADE_ORE = registerBlock("deepslate_jade_ore",
            p -> new DropExperienceBlock(UniformInt.of(3, 7) ,p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_DIAMOND_ORE)
                    .strength(4f).requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> JADE_BLOCK = registerBlock("jade_block",
            p -> new Block(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_BLOCK)
                    .strength(4f).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> STEEL_BLOCK = registerBlock("steel_block",
            p -> new RotatedPillarBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_BLOCK)
                    .strength(4f).requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> SPIRIT_STONE = registerBlock("spirit_stone",
            p -> new Block(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .strength(4f).requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> SPIRIT_STONE_BRICKS = registerBlock("spirit_stone_bricks",
            p -> new Block(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .strength(4f).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> SPIRIT_STONE_BRICKS_STAIRS = registerBlock("spirit_stone_bricks_stairs",
            p -> new StairBlock(BlocksRegistry.SPIRIT_STONE_BRICKS.get().defaultBlockState(),
                    p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_STAIRS)
                            .strength(4f).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> SPIRIT_STONE_BRICKS_SLAB = registerBlock("spirit_stone_bricks_slab",
            p -> new SlabBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .strength(4f).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> SPIRIT_STONE_BRICKS_WALL = registerBlock("spirit_stone_bricks_wall",
            p -> new WallBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLESTONE_WALL));
    public static final DeferredBlock<Block> MOSSY_SPIRIT_STONE_BRICKS = registerBlock("mossy_spirit_stone_bricks",
            p -> new Block(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .strength(4f).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> MOSSY_SPIRIT_STONE_BRICK_STAIRS = registerBlock("mossy_spirit_stone_brick_stairs",
            p -> new StairBlock(BlocksRegistry.MOSSY_SPIRIT_STONE_BRICKS.get().defaultBlockState(),
                    p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_STAIRS)
                            .strength(4f).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> MOSSY_SPIRIT_STONE_BRICK_SLAB = registerBlock("mossy_spirit_stone_brick_slab",
            p -> new SlabBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .strength(4f).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> MOSSY_SPIRIT_STONE_BRICK_WALL = registerBlock("mossy_spirit_stone_brick_wall",
            p -> new WallBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLESTONE_WALL));
    public static final DeferredBlock<Block> DRAGON_SPIRIT_STONE = registerBlock("dragon_spirit_stone",
            p -> new DragonBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .strength(4f).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> POLISHED_SPIRIT_STONE = registerBlock("polished_spirit_stone",
            p -> new Block(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .strength(4f).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> POLISHED_SPIRIT_STONE_STAIRS = registerBlock("polished_spirit_stone_stairs",
            p -> new StairBlock(BlocksRegistry.POLISHED_SPIRIT_STONE.get().defaultBlockState(),
                    p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_STAIRS)
                            .strength(4f).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> POLISHED_SPIRIT_STONE_SLAB = registerBlock("polished_spirit_stone_slab",
            p -> new SlabBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .strength(4f).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> POLISHED_SPIRIT_STONE_WALL = registerBlock("polished_spirit_stone_wall",
            p -> new WallBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLESTONE_WALL));
    public static final DeferredBlock<Block> CHISELED_SPIRIT_STONE_BRICKS = registerBlock("chiseled_spirit_stone_bricks",
            p -> new Block(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .strength(4f).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> CHISELED_PATTERN_SPIRIT_STONE_BRICKS = registerBlock("chiseled_pattern_spirit_stone_bricks",
            p -> new Block(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .strength(4f).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> MOSAIC_SPIRIT_STONE_BRICKS = registerBlock("mosaic_spirit_stone_bricks",
            p -> new Block(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .strength(4f).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> PATTERN_SPIRIT_STONE_BRICKS = registerBlock("pattern_spirit_stone_bricks",
            p -> new Block(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .strength(4f).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> PATTERN_MOSSY_SPIRIT_STONE_BRICKS = registerBlock("pattern_mossy_spirit_stone_bricks",
            p -> new Block(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .strength(4f).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> PATH_SPIRIT_STONE_BRICKS = registerBlock("path_spirit_stone_bricks",
            p -> new Block(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .strength(4f).requiresCorrectToolForDrops());

    //* WORK IN PROGRESS *//

    public static final DeferredBlock<Block> TANUKI_STATUE = registerBlock("tanuki_statue",
            p -> new StatueBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).noOcclusion()
                    .strength(4f).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> KOMAINU_STATUE = registerBlock("komainu_statue",
            p -> new StatueBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).noOcclusion()
                    .strength(4f).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> KAWAUSO_STATUE = registerBlock("kawauso_statue",
            p -> new StatueBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).noOcclusion()
                    .strength(4f).requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> SPIRIT_STONE_ROOF = registerBlock("spirit_stone_roof",
            p -> new RoofSlopeBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).noOcclusion()
                    .strength(4f).requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> SPIRIT_STONE_ROOF_TOP = registerBlock("spirit_stone_roof_top",
            p -> new RoofTopBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).noOcclusion()
                    .strength(4f).requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> SPIRIT_STONE_ROOF_TIP = registerBlock("spirit_stone_roof_tip",
            p -> new RoofBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).noOcclusion()
                    .strength(4f).requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> BLACKSTONE_ROOF = registerBlock("blackstone_roof",
            p -> new RoofSlopeBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BLACKSTONE).noOcclusion()
                    .strength(4f).requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> BLACKSTONE_ROOF_TOP = registerBlock("blackstone_roof_top",
            p -> new RoofTopBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BLACKSTONE).noOcclusion()
                    .strength(4f).requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> BLACKSTONE_ROOF_TIP = registerBlock("blackstone_roof_tip",
            p -> new RoofBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BLACKSTONE).noOcclusion()
                    .strength(4f).requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> DEEPSLATE_ROOF = registerBlock("deepslate_roof",
            p -> new RoofSlopeBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE).noOcclusion()
                    .strength(4f).requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> DEEPSLATE_ROOF_TOP = registerBlock("deepslate_roof_top",
            p -> new RoofTopBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE).noOcclusion()
                    .strength(4f).requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> DEEPSLATE_ROOF_TIP = registerBlock("deepslate_roof_tip",
            p -> new RoofBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE).noOcclusion()
                    .strength(4f).requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> MUD_BRICKS_ROOF = registerBlock("mud_bricks_roof",
            p -> new RoofSlopeBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.MUD_BRICKS).noOcclusion()
                    .strength(4f).requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> MUD_BRICKS_ROOF_TOP = registerBlock("mud_bricks_roof_top",
            p -> new RoofTopBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.MUD_BRICKS).noOcclusion()
                    .strength(4f).requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> MUD_BRICKS_ROOF_TIP = registerBlock("mud_bricks_roof_tip",
            p -> new RoofBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.MUD_BRICKS).noOcclusion()
                    .strength(4f).requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> SPIRIT_LAMP = registerBlock("spirit_lamp",
            p -> new LampBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).lightLevel(p_152607_ -> 14));

    public static final DeferredBlock<Block> STONE_LAMP = registerBlock("stone_lamp",
            p -> new LampBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).lightLevel(p_152607_ -> 14));

    public static final DeferredBlock<Block> ANDESITE_LAMP = registerBlock("andesite_lamp",
            p -> new LampBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).lightLevel(p_152607_ -> 14));

    public static final DeferredBlock<Block> DIORITE_LAMP = registerBlock("diorite_lamp",
            p -> new LampBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).lightLevel(p_152607_ -> 14));

    public static final DeferredBlock<Block> GRANITE_LAMP = registerBlock("granite_lamp",
            p -> new LampBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).lightLevel(p_152607_ -> 14));

    public static final DeferredBlock<Block> DEEPSLATE_LAMP = registerBlock("deepslate_lamp",
            p -> new LampBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).lightLevel(p_152607_ -> 14));

    public static final DeferredBlock<Block> TAIKO_DRUM = registerBlock("taiko_drum",
            p -> new TaikoDrumBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).strength(-1.0F, 3600000.0F).noOcclusion());
    public static final DeferredBlock<Block> DECORATIVE_TAIKO_DRUM = registerBlock("decorative_taiko_drum",
            p -> new DecorativeTaikoDrumBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion());
    public static final DeferredBlock<Block> STORM_TOTEM = registerBlock("storm_totem",
            p -> new StormTotemBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS).noOcclusion().lightLevel(state -> 4));

    public static final DeferredBlock<Block> SPIRIT_BLOSSOM_LOG = registerBlock("spirit_blossom_log",
            p -> new ModFlammableRotatedPillarBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG));
    public static final DeferredBlock<Block> STRIPPED_SPIRIT_BLOSSOM_LOG = registerBlock("stripped_spirit_blossom_log",
            p -> new ModFlammableRotatedPillarBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG));
    public static final DeferredBlock<Block> SPIRIT_BLOSSOM_WOOD = registerBlock("spirit_blossom_wood",
            p -> new ModFlammableRotatedPillarBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG));
    public static final DeferredBlock<Block> STRIPPED_SPIRIT_BLOSSOM_WOOD = registerBlock("stripped_spirit_blossom_wood",
            p -> new ModFlammableRotatedPillarBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG));

    public static final DeferredBlock<Block> SPIRIT_BLOSSOM_PLANKS = registerBlock("spirit_blossom_planks",
            p -> new Block(p) {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 20;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 5;
                }
            },
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS));

    public static final DeferredBlock<Block> SPIRIT_BLOSSOM_STAIRS = registerBlock("spirit_blossom_stairs",
            p -> new StairBlock(BlocksRegistry.SPIRIT_BLOSSOM_PLANKS.get().defaultBlockState(),
                    p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> SPIRIT_BLOSSOM_SLAB = registerBlock("spirit_blossom_slab",
            p -> new SlabBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> SPIRIT_BLOSSOM_FENCE = registerBlock("spirit_blossom_fence",
            p -> new FenceBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> SPIRIT_BLOSSOM_FENCE_GATE = registerBlock("spirit_blossom_fence_gate",
            p -> new FenceGateBlock(WoodType.OAK, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> SPIRIT_BLOSSOM_BUTTON = registerBlock("spirit_blossom_button",
            p -> new ButtonBlock(BlockSetType.OAK, 10, p),
            () -> BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops().noCollision());
    public static final DeferredBlock<Block> SPIRIT_BLOSSOM_PRESSURE_PLATE = registerBlock("spirit_blossom_pressure_plate",
            p -> new PressurePlateBlock(BlockSetType.OAK, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PRESSURE_PLATE).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> SPIRIT_BLOSSOM_DOOR = registerBlock("spirit_blossom_door",
            p -> new DoorBlock(BlockSetType.OAK, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> SPIRIT_BLOSSOM_TRAPDOOR = registerBlock("spirit_blossom_trapdoor",
            p -> new TrapDoorBlock(BlockSetType.OAK, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> SPIRIT_BLOSSOM_LEAVES = registerBlock("spirit_blossom_leaves",
            p -> new SpiritBlossomLeavesBlock(p) {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 60;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 30;
                }
            },
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES));

    public static final DeferredBlock<Block> SPIRIT_BLOSSOM_SAPLING = registerBlock("spirit_blossom_sapling",
            p -> new SaplingBlock(ModTreeGrowers.SPIRIT_BLOSSOM_TREE_GROWER, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING));

    public static final DeferredBlock<Block> SPIRIT_BLOSSOM_ROOTS = registerBlock("spirit_blossom_roots",
            p -> new ModHorizontalBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.VINE).noOcclusion().noCollision());
    public static final DeferredBlock<Block> SPIRIT_BLOSSOM_BRANCH = registerBlock("spirit_blossom_branch",
            p -> new ModHorizontalBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.VINE).noOcclusion().noCollision());


    public static final DeferredBlock<Block> SPIRIT_MOSS_BLOCK = registerBlock("spirit_moss_block",
            p -> new BonemealableFeaturePlacerBlock(CaveFeatures.MOSS_PATCH_BONEMEAL, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.MOSS_BLOCK)
                    .strength(0.2f));

    public static final DeferredBlock<Block> SPIDER_LILLY = registerBlock("spider_lilly",
            p -> new FlowerBlock(MobEffects.POISON, 2, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.ALLIUM));
    public static final DeferredBlock<Block> POTTED_SPIDER_LILLY = registerBlockWithoutItem("potted_spider_lilly",
            p -> new FlowerPotBlock(() -> ((FlowerPotBlock) Blocks.FLOWER_POT), SPIDER_LILLY, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM));

    public static final DeferredBlock<Block> TWISTTHORN_PETALS = registerBlock("twistthorn_petals",
            p -> new CarpetBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.MOSS_CARPET)
                    .strength(4f).noOcclusion().instabreak());

    public static final DeferredBlock<Block> SPIRIT_BLOSSOM_PETALS = registerBlock("spirit_blossom_petals",
            p -> new CarpetBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.MOSS_CARPET)
                    .strength(4f).noOcclusion().instabreak());

    public static final DeferredBlock<Block> TWISTTHORN_LOG = registerBlock("twistthorn_log",
            p -> new ModFlammableRotatedPillarBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG));
    public static final DeferredBlock<Block> STRIPPED_TWISTTHORN_LOG = registerBlock("stripped_twistthorn_log",
            p -> new ModFlammableRotatedPillarBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG));
    public static final DeferredBlock<Block> TWISTTHORN_WOOD = registerBlock("twistthorn_wood",
            p -> new ModFlammableRotatedPillarBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD));
    public static final DeferredBlock<Block> STRIPPED_TWISTTHORN_WOOD = registerBlock("stripped_twistthorn_wood",
            p -> new ModFlammableRotatedPillarBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD));

    public static final DeferredBlock<Block> TWISTTHORN_PLANKS = registerBlock("twistthorn_planks",
            p -> new Block(p) {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 20;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 5;
                }
            },
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS));

    public static final DeferredBlock<Block> TWISTTHORN_STAIRS = registerBlock("twistthorn_stairs",
            p -> new StairBlock(BlocksRegistry.TWISTTHORN_PLANKS.get().defaultBlockState(),
                    p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> TWISTTHORN_SLAB = registerBlock("twistthorn_slab",
            p -> new SlabBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> TWISTTHORN_FENCE = registerBlock("twistthorn_fence",
            p -> new FenceBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> TWISTTHORN_FENCE_GATE = registerBlock("twistthorn_fence_gate",
            p -> new FenceGateBlock(WoodType.OAK, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> TWISTTHORN_BUTTON = registerBlock("twistthorn_button",
            p -> new ButtonBlock(BlockSetType.OAK, 10, p),
            () -> BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops().noCollision());
    public static final DeferredBlock<Block> TWISTTHORN_PRESSURE_PLATE = registerBlock("twistthorn_pressure_plate",
            p -> new PressurePlateBlock(BlockSetType.OAK, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PRESSURE_PLATE).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> TWISTTHORN_DOOR = registerBlock("twistthorn_door",
            p -> new DoorBlock(BlockSetType.OAK, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> TWISTTHORN_TRAPDOOR = registerBlock("twistthorn_trapdoor",
            p -> new TrapDoorBlock(BlockSetType.OAK, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> TWISTTHORN_LEAVES = registerBlock("twistthorn_leaves",
            p -> new ThwistthornLeavesBlock(p) {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 60;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 30;
                }
            },
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES));

    public static final DeferredBlock<Block> TWISTTHORN_SAPLING = registerBlock("twistthorn_sapling",
            p -> new SaplingBlock(ModTreeGrowers.TWISTTHORN_TREE_GROWER, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING));

    public static final DeferredBlock<Block> TWISTTHORN_ROOTS = registerBlock("twistthorn_roots",
            p -> new ModHorizontalBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.VINE).noOcclusion().noCollision());
    public static final DeferredBlock<Block> TWISTTHORN_BRANCH = registerBlock("twistthorn_branch",
            p -> new ModHorizontalBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.VINE).noOcclusion().noCollision());

    public static final DeferredBlock<Block> CLOUD = registerBlockWithoutItem("cloud",
            p -> new CloudBlock(p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()).dynamicShape().mapColor(MapColor.WOOL).noOcclusion());

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> block, Supplier<BlockBehaviour.Properties> properties) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, block, properties);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> DeferredBlock<T> registerBlockWithoutItem(String name, Function<BlockBehaviour.Properties, T> block, Supplier<BlockBehaviour.Properties> properties) {
        return BLOCKS.registerBlock(name, block, properties);
    }

    private static ToIntFunction<BlockState> litBlockEmission(int pLightValue) {
        return state -> state.getValue(BlockStateProperties.LIT) ? pLightValue : 0;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ItemsRegistry.ITEMS_BUILDING.registerItem(name, p -> block.get() instanceof LampBlock ? new LampBlockItem(block.get(), p) : new BlockItem(block.get(), p), p -> p.useBlockDescriptionPrefix());
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}