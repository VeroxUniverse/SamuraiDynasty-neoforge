package net.veroxuniverse.samurai_dynasty.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.registry.BlocksRegistry;
import net.veroxuniverse.samurai_dynasty.registry.ItemsRegistry;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, net.neoforged.neoforge.common.data.ExistingFileHelper existingFileHelper) {
        super(output, SamuraiDynastyMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        wallItem(BlocksRegistry.SPIRIT_STONE_BRICKS_WALL, BlocksRegistry.SPIRIT_STONE_BRICKS);
        wallItem(BlocksRegistry.POLISHED_SPIRIT_STONE_WALL, BlocksRegistry.POLISHED_SPIRIT_STONE);
        wallItem(BlocksRegistry.MOSSY_SPIRIT_STONE_BRICK_WALL, BlocksRegistry.MOSSY_SPIRIT_STONE_BRICKS);
        basicItem(ItemsRegistry.LIGHT_SAMURAI_BOOTS.get());
        basicItem(ItemsRegistry.LIGHT_SAMURAI_CHESTPLATE.get());
        basicItem(ItemsRegistry.LIGHT_SAMURAI_LEGGINGS.get());
        basicItem(ItemsRegistry.LIGHT_SAMURAI_HELMET.get());
        basicItem(ItemsRegistry.MASTER_SAMURAI_BOOTS.get());
        basicItem(ItemsRegistry.MASTER_SAMURAI_CHESTPLATE.get());
        basicItem(ItemsRegistry.MASTER_SAMURAI_LEGGINGS.get());
        basicItem(ItemsRegistry.MASTER_SAMURAI_HELMET.get());
        basicItem(ItemsRegistry.RAIJIN_SAMURAI_BOOTS.get());
        basicItem(ItemsRegistry.RAIJIN_SAMURAI_CHESTPLATE.get());
        basicItem(ItemsRegistry.RAIJIN_SAMURAI_LEGGINGS.get());
        basicItem(ItemsRegistry.RAIJIN_SAMURAI_HELMET.get());
        basicItem(ItemsRegistry.CLOUD_BUCKET.get());

        buttonItem(BlocksRegistry.SPIRIT_BLOSSOM_BUTTON, BlocksRegistry.SPIRIT_BLOSSOM_PLANKS);
        fenceItem(BlocksRegistry.SPIRIT_BLOSSOM_FENCE, BlocksRegistry.SPIRIT_BLOSSOM_PLANKS);
        basicItem(BlocksRegistry.SPIRIT_BLOSSOM_DOOR.asItem());

        buttonItem(BlocksRegistry.TWISTTHORN_BUTTON, BlocksRegistry.TWISTTHORN_PLANKS);
        fenceItem(BlocksRegistry.TWISTTHORN_FENCE, BlocksRegistry.TWISTTHORN_PLANKS);
        basicItem(BlocksRegistry.TWISTTHORN_DOOR.asItem());

        saplingItem(BlocksRegistry.TWISTTHORN_SAPLING);
        saplingItem(BlocksRegistry.SPIRIT_BLOSSOM_SAPLING);
        saplingItem(BlocksRegistry.SPIDER_LILLY);
    }

    private ItemModelBuilder saplingItem(DeferredBlock<Block> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID,"block/" + item.getId().getPath()));
    }

    public void flowerItem(DeferredBlock<Block> block) {
        this.withExistingParent(block.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0",  ResourceLocation.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID,
                        "block/" + block.getId().getPath()));
    }

    public void buttonItem(DeferredBlock<Block> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/button_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }

    public void fenceItem(DeferredBlock<Block> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/fence_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }

    public void wallItem(DeferredBlock<Block> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/wall_inventory"))
                .texture("wall",  ResourceLocation.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }
}