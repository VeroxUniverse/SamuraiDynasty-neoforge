package net.veroxuniverse.samurai_dynasty.datagen;

import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SingleItemRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.registry.BlocksRegistry;

import java.util.List;
import java.util.function.Supplier;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    @Override
    protected void buildRecipes() {

        slab(RecipeCategory.BUILDING_BLOCKS, BlocksRegistry.SPIRIT_BLOSSOM_SLAB.get(), BlocksRegistry.SPIRIT_BLOSSOM_PLANKS);
        stairBuilder(BlocksRegistry.SPIRIT_BLOSSOM_STAIRS.get(), Ingredient.of(BlocksRegistry.SPIRIT_BLOSSOM_PLANKS.get())).group("spirit_blossom_stairs")
                .unlockedBy("has_spirit_blossom_planks", has(BlocksRegistry.SPIRIT_BLOSSOM_PLANKS.get())).save(output);
        doorBuilder(BlocksRegistry.SPIRIT_BLOSSOM_DOOR.get(), Ingredient.of(BlocksRegistry.SPIRIT_BLOSSOM_PLANKS.get())).group("spirit_blossom_door")
                .unlockedBy("has_spirit_blossom_planks", has(BlocksRegistry.SPIRIT_BLOSSOM_PLANKS.get())).save(output);
        trapdoorBuilder(BlocksRegistry.SPIRIT_BLOSSOM_TRAPDOOR.get(), Ingredient.of(BlocksRegistry.SPIRIT_BLOSSOM_PLANKS.get())).group("spirit_blossom_trapdoor")
                .unlockedBy("has_spirit_blossom_planks", has(BlocksRegistry.SPIRIT_BLOSSOM_PLANKS.get())).save(output);
        pressurePlate(BlocksRegistry.SPIRIT_BLOSSOM_PRESSURE_PLATE.get(), BlocksRegistry.SPIRIT_BLOSSOM_PLANKS.get());
        buttonBuilder(BlocksRegistry.SPIRIT_BLOSSOM_BUTTON.get(), Ingredient.of(BlocksRegistry.SPIRIT_BLOSSOM_PLANKS.get())).group("spirit_blossom_button")
                .unlockedBy("has_spirit_blossom_planks", has(BlocksRegistry.SPIRIT_BLOSSOM_PLANKS.get())).save(output);
        fenceBuilder(BlocksRegistry.SPIRIT_BLOSSOM_FENCE.get(), Ingredient.of(BlocksRegistry.SPIRIT_BLOSSOM_PLANKS.get())).group("spirit_blossom_fence")
                .unlockedBy("has_spirit_blossom_planks", has(BlocksRegistry.SPIRIT_BLOSSOM_PLANKS.get())).save(output);
        fenceGateBuilder(BlocksRegistry.SPIRIT_BLOSSOM_FENCE_GATE.get(), Ingredient.of(BlocksRegistry.SPIRIT_BLOSSOM_PLANKS.get())).group("spirit_blossom_fence_gate")
                .unlockedBy("has_spirit_blossom_planks", has(BlocksRegistry.SPIRIT_BLOSSOM_PLANKS.get())).save(output);


        slab(RecipeCategory.BUILDING_BLOCKS, BlocksRegistry.TWISTTHORN_SLAB.get(), BlocksRegistry.TWISTTHORN_PLANKS);
        stairBuilder(BlocksRegistry.TWISTTHORN_STAIRS.get(), Ingredient.of(BlocksRegistry.TWISTTHORN_PLANKS.get())).group("twistthorn_stairs")
                .unlockedBy("has_twistthorn_planks", has(BlocksRegistry.TWISTTHORN_PLANKS.get())).save(output);
        doorBuilder(BlocksRegistry.TWISTTHORN_DOOR.get(), Ingredient.of(BlocksRegistry.TWISTTHORN_PLANKS.get())).group("twistthorn_door")
                .unlockedBy("has_twistthorn_planks", has(BlocksRegistry.TWISTTHORN_PLANKS.get())).save(output);
        trapdoorBuilder(BlocksRegistry.TWISTTHORN_TRAPDOOR.get(), Ingredient.of(BlocksRegistry.TWISTTHORN_PLANKS.get())).group("twistthorn_trapdoor")
                .unlockedBy("has_twistthorn_planks", has(BlocksRegistry.TWISTTHORN_PLANKS.get())).save(output);
        pressurePlate(BlocksRegistry.TWISTTHORN_PRESSURE_PLATE.get(), BlocksRegistry.TWISTTHORN_PLANKS.get());
        buttonBuilder(BlocksRegistry.TWISTTHORN_BUTTON.get(), Ingredient.of(BlocksRegistry.TWISTTHORN_PLANKS.get())).group("twistthorn_button")
                .unlockedBy("has_twistthorn_planks", has(BlocksRegistry.TWISTTHORN_PLANKS.get())).save(output);
        fenceBuilder(BlocksRegistry.TWISTTHORN_FENCE.get(), Ingredient.of(BlocksRegistry.TWISTTHORN_PLANKS.get())).group("twistthorn_fence")
                .unlockedBy("has_twistthorn_planks", has(BlocksRegistry.TWISTTHORN_PLANKS.get())).save(output);
        fenceGateBuilder(BlocksRegistry.TWISTTHORN_FENCE_GATE.get(), Ingredient.of(BlocksRegistry.TWISTTHORN_PLANKS.get())).group("twistthorn_fence_gate")
                .unlockedBy("has_twistthorn_planks", has(BlocksRegistry.TWISTTHORN_PLANKS.get())).save(output);

        for (RoofMaterial roofMaterial : ROOF_MATERIALS) {
            Block base = roofMaterial.base().get();
            roofStonecuttingRecipe(base, roofMaterial.roof().get(), roofMaterial.name() + "_roof");
            roofStonecuttingRecipe(base, roofMaterial.roofTop().get(), roofMaterial.name() + "_roof_top");
            roofStonecuttingRecipe(base, roofMaterial.roofTip().get(), roofMaterial.name() + "_roof_tip");
        }

    }

    private record RoofMaterial(String name, Supplier<Block> base, Supplier<Block> roof,
                                Supplier<Block> roofTop, Supplier<Block> roofTip) {
    }

    private static final List<RoofMaterial> ROOF_MATERIALS = List.of(
            new RoofMaterial("spirit_stone",
                    () -> BlocksRegistry.SPIRIT_STONE_BRICKS.get(),
                    () -> BlocksRegistry.SPIRIT_STONE_ROOF.get(),
                    () -> BlocksRegistry.SPIRIT_STONE_ROOF_TOP.get(),
                    () -> BlocksRegistry.SPIRIT_STONE_ROOF_TIP.get()),
            new RoofMaterial("blackstone",
                    () -> Blocks.POLISHED_BLACKSTONE_BRICKS,
                    () -> BlocksRegistry.BLACKSTONE_ROOF.get(),
                    () -> BlocksRegistry.BLACKSTONE_ROOF_TOP.get(),
                    () -> BlocksRegistry.BLACKSTONE_ROOF_TIP.get()),
            new RoofMaterial("deepslate",
                    () -> Blocks.DEEPSLATE_BRICKS,
                    () -> BlocksRegistry.DEEPSLATE_ROOF.get(),
                    () -> BlocksRegistry.DEEPSLATE_ROOF_TOP.get(),
                    () -> BlocksRegistry.DEEPSLATE_ROOF_TIP.get()),
            new RoofMaterial("mud_bricks",
                    () -> Blocks.MUD_BRICKS,
                    () -> BlocksRegistry.MUD_BRICKS_ROOF.get(),
                    () -> BlocksRegistry.MUD_BRICKS_ROOF_TOP.get(),
                    () -> BlocksRegistry.MUD_BRICKS_ROOF_TIP.get())
    );

    private void roofStonecuttingRecipe(ItemLike base, ItemLike result, String resultName) {
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(base), RecipeCategory.BUILDING_BLOCKS, result, 1)
                .unlockedBy(getHasName(base), has(base))
                .save(output, SamuraiDynastyMod.MOD_ID + ":stones/" + resultName + "_from_" + getItemName(base) + "_stonecutting");
    }
}
