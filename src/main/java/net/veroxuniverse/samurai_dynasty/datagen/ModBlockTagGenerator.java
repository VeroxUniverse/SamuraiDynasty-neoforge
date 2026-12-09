package net.veroxuniverse.samurai_dynasty.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.registry.BlocksRegistry;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagGenerator extends BlockTagsProvider {
    public ModBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, SamuraiDynastyMod.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {

        var mineableWithAxe = this.tag(BlockTags.MINEABLE_WITH_AXE)
                .add(BlocksRegistry.SPIRIT_BLOSSOM_LOG.key())
                .add(BlocksRegistry.STRIPPED_SPIRIT_BLOSSOM_LOG.key())
                .add(BlocksRegistry.SPIRIT_BLOSSOM_WOOD.key())
                .add(BlocksRegistry.STRIPPED_SPIRIT_BLOSSOM_WOOD.key())
                .add(BlocksRegistry.STRIPPED_TWISTTHORN_LOG.key())
                .add(BlocksRegistry.TWISTTHORN_LOG.key())
                .add(BlocksRegistry.STRIPPED_TWISTTHORN_WOOD.key())
                .add(BlocksRegistry.TWISTTHORN_WOOD.key())
                .add(BlocksRegistry.DECORATIVE_TAIKO_DRUM.key())
                .add(BlocksRegistry.TWISTTHORN_BRANCH.key())
                .add(BlocksRegistry.TWISTTHORN_ROOTS.key())
                .add(BlocksRegistry.SPIRIT_BLOSSOM_BRANCH.key())
                .add(BlocksRegistry.SPIRIT_BLOSSOM_ROOTS.key())
                .add(BlocksRegistry.SPIRIT_BLOSSOM_PLANKS.key())
                .add(BlocksRegistry.TWISTTHORN_PLANKS.key())
                .add(BlocksRegistry.TWISTTHORN_FENCE.key())
                .add(BlocksRegistry.SPIRIT_BLOSSOM_FENCE.key());

        mineableWithAxe
                .add(BlocksRegistry.TWISTTHORN_FENCE_GATE.key())
                .add(BlocksRegistry.SPIRIT_BLOSSOM_FENCE_GATE.key())
                .add(BlocksRegistry.TWISTTHORN_DOOR.key())
                .add(BlocksRegistry.SPIRIT_BLOSSOM_DOOR.key())
                .add(BlocksRegistry.TWISTTHORN_TRAPDOOR.key())
                .add(BlocksRegistry.SPIRIT_BLOSSOM_TRAPDOOR.key())
                .add(BlocksRegistry.TWISTTHORN_SLAB.key())
                .add(BlocksRegistry.SPIRIT_BLOSSOM_SLAB.key())
                .add(BlocksRegistry.TWISTTHORN_STAIRS.key())
                .add(BlocksRegistry.SPIRIT_BLOSSOM_STAIRS.key())
                .add(BlocksRegistry.TWISTTHORN_BUTTON.key())
                .add(BlocksRegistry.SPIRIT_BLOSSOM_BUTTON.key())
                .add(BlocksRegistry.TWISTTHORN_PRESSURE_PLATE.key())
                .add(BlocksRegistry.SPIRIT_BLOSSOM_PRESSURE_PLATE.key());

        this.tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(BlocksRegistry.SPIRIT_MOSS_BLOCK.key());

        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(BlocksRegistry.SPIRIT_STONE_BRICKS.key(),
                        BlocksRegistry.JADE_ORE.key(),
                        BlocksRegistry.DEEPSLATE_JADE_ORE.key(),
                        BlocksRegistry.JADE_BLOCK.key(),
                        BlocksRegistry.STEEL_BLOCK.key(),
                        BlocksRegistry.SPIRIT_STONE_BRICKS_WALL.key(),
                        BlocksRegistry.SPIRIT_STONE_BRICKS_SLAB.key(),
                        BlocksRegistry.SPIRIT_STONE_BRICKS_STAIRS.key(),
                        BlocksRegistry.CHISELED_SPIRIT_STONE_BRICKS.key(),
                        BlocksRegistry.CHISELED_PATTERN_SPIRIT_STONE_BRICKS.key(),
                        BlocksRegistry.MOSAIC_SPIRIT_STONE_BRICKS.key(),
                        BlocksRegistry.MOSSY_SPIRIT_STONE_BRICKS.key(),
                        BlocksRegistry.PATH_SPIRIT_STONE_BRICKS.key(),
                        BlocksRegistry.PATTERN_MOSSY_SPIRIT_STONE_BRICKS.key(),
                        BlocksRegistry.PATTERN_SPIRIT_STONE_BRICKS.key(),
                        BlocksRegistry.POLISHED_SPIRIT_STONE.key(),
                        BlocksRegistry.POLISHED_SPIRIT_STONE_SLAB.key(),
                        BlocksRegistry.POLISHED_SPIRIT_STONE_STAIRS.key(),
                        BlocksRegistry.POLISHED_SPIRIT_STONE_WALL.key(),
                        BlocksRegistry.MOSSY_SPIRIT_STONE_BRICK_WALL.key(),
                        BlocksRegistry.MOSSY_SPIRIT_STONE_BRICK_SLAB.key(),
                        BlocksRegistry.MOSSY_SPIRIT_STONE_BRICK_STAIRS.key(),
                        BlocksRegistry.DRAGON_SPIRIT_STONE.key(),
                        BlocksRegistry.SPIRIT_STONE.key(),
                        BlocksRegistry.TANUKI_STATUE.key(),
                        BlocksRegistry.KOMAINU_STATUE.key(),
                        BlocksRegistry.KAWAUSO_STATUE.key(),
                        BlocksRegistry.SPIRIT_STONE_ROOF.key(),
                        BlocksRegistry.SPIRIT_STONE_ROOF_TOP.key(),
                        BlocksRegistry.DEEPSLATE_LAMP.key(),
                        BlocksRegistry.DIORITE_LAMP.key(),
                        BlocksRegistry.STONE_LAMP.key(),
                        BlocksRegistry.GRANITE_LAMP.key(),
                        BlocksRegistry.ANDESITE_LAMP.key(),
                        BlocksRegistry.SPIRIT_LAMP.key(),
                        BlocksRegistry.SPIRIT_STONE_ROOF_TIP.key(),
                        BlocksRegistry.BLACKSTONE_ROOF.key(),
                        BlocksRegistry.BLACKSTONE_ROOF_TOP.key(),
                        BlocksRegistry.BLACKSTONE_ROOF_TIP.key(),
                        BlocksRegistry.DEEPSLATE_ROOF.key(),
                        BlocksRegistry.DEEPSLATE_ROOF_TOP.key(),
                        BlocksRegistry.DEEPSLATE_ROOF_TIP.key(),
                        BlocksRegistry.MUD_BRICKS_ROOF.key(),
                        BlocksRegistry.MUD_BRICKS_ROOF_TOP.key(),
                        BlocksRegistry.MUD_BRICKS_ROOF_TIP.key(),
                        BlocksRegistry.STORM_TOTEM.key());

        this.tag(BlockTags.MINEABLE_WITH_HOE)
                .add(BlocksRegistry.TWISTTHORN_LEAVES.key())
                .add(BlocksRegistry.SPIRIT_BLOSSOM_LEAVES.key());

        this.tag(BlockTags.NEEDS_IRON_TOOL)
                .add(BlocksRegistry.SPIRIT_STONE_BRICKS.key(),
                        BlocksRegistry.JADE_ORE.key(),
                        BlocksRegistry.DEEPSLATE_JADE_ORE.key(),
                        BlocksRegistry.JADE_BLOCK.key(),
                        BlocksRegistry.STEEL_BLOCK.key(),
                        BlocksRegistry.SPIRIT_STONE_BRICKS_WALL.key(),
                        BlocksRegistry.SPIRIT_STONE_BRICKS_SLAB.key(),
                        BlocksRegistry.SPIRIT_STONE_BRICKS_STAIRS.key(),
                        BlocksRegistry.CHISELED_SPIRIT_STONE_BRICKS.key(),
                        BlocksRegistry.CHISELED_PATTERN_SPIRIT_STONE_BRICKS.key(),
                        BlocksRegistry.MOSAIC_SPIRIT_STONE_BRICKS.key(),
                        BlocksRegistry.MOSSY_SPIRIT_STONE_BRICKS.key(),
                        BlocksRegistry.PATH_SPIRIT_STONE_BRICKS.key(),
                        BlocksRegistry.PATTERN_MOSSY_SPIRIT_STONE_BRICKS.key(),
                        BlocksRegistry.PATTERN_SPIRIT_STONE_BRICKS.key(),
                        BlocksRegistry.POLISHED_SPIRIT_STONE.key(),
                        BlocksRegistry.POLISHED_SPIRIT_STONE_SLAB.key(),
                        BlocksRegistry.POLISHED_SPIRIT_STONE_STAIRS.key(),
                        BlocksRegistry.POLISHED_SPIRIT_STONE_WALL.key(),
                        BlocksRegistry.MOSSY_SPIRIT_STONE_BRICK_WALL.key(),
                        BlocksRegistry.MOSSY_SPIRIT_STONE_BRICK_SLAB.key(),
                        BlocksRegistry.MOSSY_SPIRIT_STONE_BRICK_STAIRS.key(),
                        BlocksRegistry.DRAGON_SPIRIT_STONE.key(),
                        BlocksRegistry.TANUKI_STATUE.key(),
                        BlocksRegistry.KOMAINU_STATUE.key(),
                        BlocksRegistry.KAWAUSO_STATUE.key(),
                        BlocksRegistry.SPIRIT_STONE_ROOF.key(),
                        BlocksRegistry.SPIRIT_STONE_ROOF_TOP.key(),
                        BlocksRegistry.SPIRIT_STONE_ROOF_TIP.key(),
                        BlocksRegistry.SPIRIT_STONE.key());


        this.tag(BlockTags.WALLS)
                .add(BlocksRegistry.SPIRIT_STONE_BRICKS_WALL.key(),
                        BlocksRegistry.MOSSY_SPIRIT_STONE_BRICK_WALL.key(),
                        BlocksRegistry.POLISHED_SPIRIT_STONE_WALL.key());

        this.tag(BlockTags.DIRT)
                .add(BlocksRegistry.SPIRIT_MOSS_BLOCK.key());

        this.tag(BlockTags.LEAVES)
                .add(BlocksRegistry.TWISTTHORN_LEAVES.key())
                .add(BlocksRegistry.SPIRIT_BLOSSOM_LEAVES.key());

        this.tag(BlockItemTags.LOGS_THAT_BURN.block())
                .add(BlocksRegistry.SPIRIT_BLOSSOM_LOG.key())
                .add(BlocksRegistry.STRIPPED_SPIRIT_BLOSSOM_LOG.key())
                .add(BlocksRegistry.SPIRIT_BLOSSOM_WOOD.key())
                .add(BlocksRegistry.STRIPPED_SPIRIT_BLOSSOM_WOOD.key())
                .add(BlocksRegistry.TWISTTHORN_LOG.key())
                .add(BlocksRegistry.STRIPPED_TWISTTHORN_LOG.key())
                .add(BlocksRegistry.TWISTTHORN_WOOD.key())
                .add(BlocksRegistry.STRIPPED_TWISTTHORN_WOOD.key());

       this.tag(BlockTags.FENCES)
                .add(BlocksRegistry.TWISTTHORN_FENCE.key())
                .add(BlocksRegistry.SPIRIT_BLOSSOM_FENCE.key());

       this.tag(BlockTags.WOODEN_FENCES)
                .add(BlocksRegistry.TWISTTHORN_FENCE.key())
                .add(BlocksRegistry.SPIRIT_BLOSSOM_FENCE.key());

       this.tag(BlockTags.FENCE_GATES)
                .add(BlocksRegistry.TWISTTHORN_FENCE_GATE.key())
                .add(BlocksRegistry.SPIRIT_BLOSSOM_FENCE_GATE.key());
    }

    @Override
    public String getName() {
        return "Block Tags";
    }
}