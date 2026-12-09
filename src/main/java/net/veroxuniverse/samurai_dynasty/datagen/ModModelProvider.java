package net.veroxuniverse.samurai_dynasty.datagen;

import mod.azure.azurelib.render.item.AzItemSpecialRenderer;
import net.minecraft.client.color.item.ItemTintSource;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.properties.numeric.UseDuration;
import net.minecraft.client.renderer.item.properties.select.DisplayContext;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.block.Block;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.client.color.BaseColorTint;
import net.veroxuniverse.samurai_dynasty.client.color.ClothColorTint;
import net.veroxuniverse.samurai_dynasty.registry.BlocksRegistry;
import net.veroxuniverse.samurai_dynasty.registry.ItemsRegistry;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class ModModelProvider extends ModelProvider {

    private static final float KIMONO_ITEM_BRIGHTNESS = 1.41F;

    private final Set<Block> generatedBlocks = new LinkedHashSet<>();

    public ModModelProvider(PackOutput output) {
        super(output, SamuraiDynastyMod.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        registerBlockModels(blockModels);
        registerItemModels(itemModels);
    }

    private void registerBlockModels(BlockModelGenerators blockModels) {
        blockModels.family(track(BlocksRegistry.SPIRIT_STONE_BRICKS.get()))
                .stairs(track(BlocksRegistry.SPIRIT_STONE_BRICKS_STAIRS.get()))
                .slab(track(BlocksRegistry.SPIRIT_STONE_BRICKS_SLAB.get()))
                .wall(track(BlocksRegistry.SPIRIT_STONE_BRICKS_WALL.get()));

        blockModels.family(track(BlocksRegistry.MOSSY_SPIRIT_STONE_BRICKS.get()))
                .stairs(track(BlocksRegistry.MOSSY_SPIRIT_STONE_BRICK_STAIRS.get()))
                .slab(track(BlocksRegistry.MOSSY_SPIRIT_STONE_BRICK_SLAB.get()))
                .wall(track(BlocksRegistry.MOSSY_SPIRIT_STONE_BRICK_WALL.get()));

        blockModels.family(track(BlocksRegistry.POLISHED_SPIRIT_STONE.get()))
                .stairs(track(BlocksRegistry.POLISHED_SPIRIT_STONE_STAIRS.get()))
                .slab(track(BlocksRegistry.POLISHED_SPIRIT_STONE_SLAB.get()))
                .wall(track(BlocksRegistry.POLISHED_SPIRIT_STONE_WALL.get()));

        cube(blockModels, BlocksRegistry.SPIRIT_STONE.get());
        cube(blockModels, BlocksRegistry.CHISELED_SPIRIT_STONE_BRICKS.get());
        cube(blockModels, BlocksRegistry.CHISELED_PATTERN_SPIRIT_STONE_BRICKS.get());
        cube(blockModels, BlocksRegistry.MOSAIC_SPIRIT_STONE_BRICKS.get());
        cube(blockModels, BlocksRegistry.PATH_SPIRIT_STONE_BRICKS.get());
        cube(blockModels, BlocksRegistry.PATTERN_MOSSY_SPIRIT_STONE_BRICKS.get());
        cube(blockModels, BlocksRegistry.PATTERN_SPIRIT_STONE_BRICKS.get());
        cube(blockModels, BlocksRegistry.SPIRIT_MOSS_BLOCK.get());

        woodBlocks(blockModels,
                BlocksRegistry.TWISTTHORN_LOG.get(), BlocksRegistry.TWISTTHORN_WOOD.get(),
                BlocksRegistry.STRIPPED_TWISTTHORN_LOG.get(), BlocksRegistry.STRIPPED_TWISTTHORN_WOOD.get(),
                BlocksRegistry.TWISTTHORN_LEAVES.get(), BlocksRegistry.TWISTTHORN_SAPLING.get());

        woodBlocks(blockModels,
                BlocksRegistry.SPIRIT_BLOSSOM_LOG.get(), BlocksRegistry.SPIRIT_BLOSSOM_WOOD.get(),
                BlocksRegistry.STRIPPED_SPIRIT_BLOSSOM_LOG.get(), BlocksRegistry.STRIPPED_SPIRIT_BLOSSOM_WOOD.get(),
                BlocksRegistry.SPIRIT_BLOSSOM_LEAVES.get(), BlocksRegistry.SPIRIT_BLOSSOM_SAPLING.get());

        blockModels.createPlantWithDefaultItem(track(BlocksRegistry.SPIDER_LILLY.get()), track(BlocksRegistry.POTTED_SPIDER_LILLY.get()),
                BlockModelGenerators.PlantType.NOT_TINTED);

        plankBlocks(blockModels,
                BlocksRegistry.SPIRIT_BLOSSOM_PLANKS.get(), BlocksRegistry.SPIRIT_BLOSSOM_STAIRS.get(), BlocksRegistry.SPIRIT_BLOSSOM_SLAB.get(),
                BlocksRegistry.SPIRIT_BLOSSOM_PRESSURE_PLATE.get(), BlocksRegistry.SPIRIT_BLOSSOM_BUTTON.get(), BlocksRegistry.SPIRIT_BLOSSOM_FENCE.get(),
                BlocksRegistry.SPIRIT_BLOSSOM_FENCE_GATE.get(), BlocksRegistry.SPIRIT_BLOSSOM_DOOR.get(), BlocksRegistry.SPIRIT_BLOSSOM_TRAPDOOR.get());

        plankBlocks(blockModels,
                BlocksRegistry.TWISTTHORN_PLANKS.get(), BlocksRegistry.TWISTTHORN_STAIRS.get(), BlocksRegistry.TWISTTHORN_SLAB.get(),
                BlocksRegistry.TWISTTHORN_PRESSURE_PLATE.get(), BlocksRegistry.TWISTTHORN_BUTTON.get(), BlocksRegistry.TWISTTHORN_FENCE.get(),
                BlocksRegistry.TWISTTHORN_FENCE_GATE.get(), BlocksRegistry.TWISTTHORN_DOOR.get(), BlocksRegistry.TWISTTHORN_TRAPDOOR.get());
    }

    private void cube(BlockModelGenerators blockModels, Block block) {
        blockModels.createTrivialCube(track(block));
    }

    private void woodBlocks(BlockModelGenerators blockModels, Block log, Block wood, Block strippedLog, Block strippedWood, Block leaves, Block sapling) {
        blockModels.woodProvider(track(log)).logWithHorizontal(log);
        woodWithHorizontal(blockModels, log, track(wood));
        blockModels.woodProvider(track(strippedLog)).logWithHorizontal(strippedLog);
        woodWithHorizontal(blockModels, strippedLog, track(strippedWood));
        blockModels.createTrivialBlock(track(leaves), TexturedModel.LEAVES);
        blockModels.createCrossBlockWithDefaultItem(track(sapling), BlockModelGenerators.PlantType.NOT_TINTED);
    }

    private void woodWithHorizontal(BlockModelGenerators blockModels, Block log, Block wood) {
        TextureMapping logMapping = TextureMapping.logColumn(log);
        TextureMapping woodMapping = logMapping.copyAndUpdate(TextureSlot.END, logMapping.get(TextureSlot.SIDE));
        Identifier model = ModelTemplates.CUBE_COLUMN.create(wood, woodMapping, blockModels.modelOutput);
        Identifier horizontalModel = ModelTemplates.CUBE_COLUMN_HORIZONTAL.create(wood, woodMapping, blockModels.modelOutput);
        blockModels.blockStateOutput.accept(BlockModelGenerators.createRotatedPillarWithHorizontalVariant(wood,
                BlockModelGenerators.plainVariant(model), BlockModelGenerators.plainVariant(horizontalModel)));
    }

    private void plankBlocks(BlockModelGenerators blockModels, Block planks, Block stairs, Block slab, Block pressurePlate, Block button,
                             Block fence, Block fenceGate, Block door, Block trapdoor) {
        blockModels.family(track(planks))
                .stairs(track(stairs))
                .slab(track(slab))
                .pressurePlate(track(pressurePlate))
                .button(track(button))
                .fence(track(fence))
                .fenceGate(track(fenceGate))
                .door(track(door))
                .trapdoor(track(trapdoor));
    }

    private Block track(Block block) {
        this.generatedBlocks.add(block);
        return block;
    }

    private void registerItemModels(ItemModelGenerators itemModels) {
        Set<Item> handled = new LinkedHashSet<>();

        for (Block block : this.generatedBlocks) {
            handled.add(block.asItem());
        }

        for (Supplier<? extends Item> item : List.of(
                ItemsRegistry.LIGHT_SAMURAI_HELMET, ItemsRegistry.LIGHT_SAMURAI_CHESTPLATE,
                ItemsRegistry.LIGHT_SAMURAI_LEGGINGS, ItemsRegistry.LIGHT_SAMURAI_BOOTS,
                ItemsRegistry.MASTER_SAMURAI_HELMET, ItemsRegistry.MASTER_SAMURAI_CHESTPLATE,
                ItemsRegistry.MASTER_SAMURAI_LEGGINGS, ItemsRegistry.MASTER_SAMURAI_BOOTS,
                ItemsRegistry.RAIJIN_SAMURAI_HELMET, ItemsRegistry.RAIJIN_SAMURAI_CHESTPLATE,
                ItemsRegistry.RAIJIN_SAMURAI_LEGGINGS, ItemsRegistry.RAIJIN_SAMURAI_BOOTS,
                ItemsRegistry.CLOUD_BUCKET)) {
            itemModels.generateFlatItem(item.get(), ModelTemplates.FLAT_ITEM);
            handled.add(item.get());
        }

        for (Supplier<? extends Item> item : List.of(
                ItemsRegistry.STEEL_SAMURAI_HELMET, ItemsRegistry.STEEL_SAMURAI_CHESTPLATE,
                ItemsRegistry.STEEL_SAMURAI_LEGGINGS, ItemsRegistry.STEEL_SAMURAI_BOOTS)) {
            tinted(itemModels, handled, item.get(), new BaseColorTint(DyeColor.RED), ItemModelUtils.constantTint(-1));
        }

        for (Supplier<? extends Item> item : List.of(
                ItemsRegistry.NETHERITE_SAMURAI_HELMET, ItemsRegistry.NETHERITE_SAMURAI_CHESTPLATE,
                ItemsRegistry.NETHERITE_SAMURAI_LEGGINGS, ItemsRegistry.NETHERITE_SAMURAI_BOOTS)) {
            tinted(itemModels, handled, item.get(), new BaseColorTint(DyeColor.GRAY), ItemModelUtils.constantTint(-1));
        }

        tinted(itemModels, handled, ItemsRegistry.KIMONO.get(), ItemModelUtils.constantTint(-1), new ClothColorTint(KIMONO_ITEM_BRIGHTNESS));

        for (Supplier<? extends Item> item : List.of(
                ItemsRegistry.STEEL_NINJA_HELMET, ItemsRegistry.STEEL_NINJA_CHESTPLATE,
                ItemsRegistry.NINJA_LEGGINGS, ItemsRegistry.STEEL_NINJA_BOOTS,
                ItemsRegistry.NETHERITE_NINJA_HELMET, ItemsRegistry.NETHERITE_NINJA_CHESTPLATE,
                ItemsRegistry.NETHERITE_NINJA_BOOTS)) {
            tinted(itemModels, handled, item.get(), ItemModelUtils.constantTint(-1), new ClothColorTint(1.0F));
        }

        bow(itemModels, handled, ItemsRegistry.YUMI.get());
        bow(itemModels, handled, ItemsRegistry.YUMI_TENGU.get());

        for (Supplier<? extends Item> item : List.of(
                ItemsRegistry.KABUTOWARI, ItemsRegistry.KABUTOWARI_NETHERITE,
                ItemsRegistry.KAMAYARI, ItemsRegistry.KAMAYARI_NETHERITE,
                ItemsRegistry.KATANA, ItemsRegistry.KATANA_NETHERITE,
                ItemsRegistry.ODACHI_ONI, ItemsRegistry.KATANA_KITSUNE,
                ItemsRegistry.KATANA_KITSUNE_BLUE, ItemsRegistry.NAGAMAKI_ONIBI,
                ItemsRegistry.KUNAI, ItemsRegistry.KUNAI_NETHERITE,
                ItemsRegistry.MASAKARI, ItemsRegistry.MASAKARI_NETHERITE,
                ItemsRegistry.NAGAMAKI, ItemsRegistry.NAGAMAKI_NETHERITE,
                ItemsRegistry.NAGINATA, ItemsRegistry.NAGINATA_NETHERITE,
                ItemsRegistry.ODACHI, ItemsRegistry.ODACHI_NETHERITE,
                ItemsRegistry.SHUKO, ItemsRegistry.SHUKO_NETHERITE,
                ItemsRegistry.TETSUBO, ItemsRegistry.TETSUBO_NETHERITE,
                ItemsRegistry.TONBUKIRI, ItemsRegistry.TONBUKIRI_NETHERITE,
                ItemsRegistry.WAKIZASHI, ItemsRegistry.WAKIZASHI_NETHERITE)) {
            Item weapon = item.get();
            itemModels.itemModelOutput.accept(weapon, ItemModelUtils.specialModel(itemModel(weapon), new AzItemSpecialRenderer.Unbaked()));
            handled.add(weapon);
        }

        for (Supplier<? extends Item> item : List.of(
                ItemsRegistry.ONI_MASK, ItemsRegistry.ONI_MASK_RED,
                ItemsRegistry.ONI_MASK_WHITE, ItemsRegistry.ONI_MASK_BLUE,
                ItemsRegistry.ONI_FACE_MASK, ItemsRegistry.ONI_FACE_MASK_BLACK,
                ItemsRegistry.ONI_FACE_MASK_WHITE, ItemsRegistry.ONI_FACE_MASK_BLUE,
                ItemsRegistry.KITSUNE_MASK, ItemsRegistry.KITSUNE_MASK_RED,
                ItemsRegistry.KITSUNE_MASK_BLACK, ItemsRegistry.KITSUNE_MASK_BLUE,
                ItemsRegistry.TENGU_MASK, ItemsRegistry.TENGU_MASK_BLACK,
                ItemsRegistry.TENGU_MASK_WHITE, ItemsRegistry.TENGU_MASK_BLUE)) {
            mask(itemModels, handled, item.get());
        }

        getKnownItems().map(Holder::value)
                .filter(item -> !handled.contains(item))
                .forEach(item -> itemModels.itemModelOutput.accept(item, ItemModelUtils.plainModel(itemModel(item))));
    }

    private void tinted(ItemModelGenerators itemModels, Set<Item> handled, Item item, ItemTintSource... tints) {
        itemModels.itemModelOutput.accept(item, ItemModelUtils.tintedModel(itemModel(item), tints));
        handled.add(item);
    }

    private void mask(ItemModelGenerators itemModels, Set<Item> handled, Item item) {
        ItemModel.Unbaked flat = ItemModelUtils.plainModel(itemModel(item, "2d"));
        ItemModel.Unbaked worn = ItemModelUtils.plainModel(itemModel(item, "3d"));
        itemModels.itemModelOutput.accept(item,
                ItemModelUtils.select(new DisplayContext(), worn,
                        ItemModelUtils.when(List.of(ItemDisplayContext.GUI, ItemDisplayContext.GROUND), flat)));
        handled.add(item);
    }

    private void bow(ItemModelGenerators itemModels, Set<Item> handled, Item item) {
        ItemModel.Unbaked bowModel = ItemModelUtils.plainModel(itemModel(item));
        ItemModel.Unbaked pulling0 = ItemModelUtils.plainModel(itemModel(item, "_pulling_0"));
        ItemModel.Unbaked pulling1 = ItemModelUtils.plainModel(itemModel(item, "_pulling_1"));
        ItemModel.Unbaked pulling2 = ItemModelUtils.plainModel(itemModel(item, "_pulling_2"));
        itemModels.itemModelOutput.accept(item,
                ItemModelUtils.conditional(
                        ItemModelUtils.isUsingItem(),
                        ItemModelUtils.rangeSelect(new UseDuration(false), 0.05F, pulling0,
                                ItemModelUtils.override(pulling1, 0.65F), ItemModelUtils.override(pulling2, 0.9F)),
                        bowModel));
        handled.add(item);
    }

    private static Identifier itemModel(Item item) {
        return itemModel(item, "");
    }

    private static Identifier itemModel(Item item, String suffix) {
        Identifier id = BuiltInRegistries.ITEM.getKey(item);
        return Identifier.fromNamespaceAndPath(id.getNamespace(), "item/" + id.getPath() + suffix);
    }

    @Override
    protected Stream<? extends Holder<Block>> getKnownBlocks() {
        return this.generatedBlocks.stream().map(Block::builtInRegistryHolder);
    }

    @Override
    protected Stream<? extends Holder<Item>> getKnownItems() {
        return super.getKnownItems().filter(holder -> !holder.key().identifier().getPath().endsWith("_spawn_egg"));
    }
}
