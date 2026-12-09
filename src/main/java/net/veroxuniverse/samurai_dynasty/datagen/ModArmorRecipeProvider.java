package net.veroxuniverse.samurai_dynasty.datagen;

import net.minecraft.advancements.Advancement;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.registry.ItemsRegistry;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ModArmorRecipeProvider extends RecipeProvider {

    private static final Map<String, DeferredHolder<Item, ?>> PIECES = new LinkedHashMap<>();
    private static final Map<String, Item> COLOR_DYES = new LinkedHashMap<>();

    static {
        PIECES.put("helmet", ItemsRegistry.NETHERITE_SAMURAI_HELMET);
        PIECES.put("chestplate", ItemsRegistry.NETHERITE_SAMURAI_CHESTPLATE);
        PIECES.put("leggings", ItemsRegistry.NETHERITE_SAMURAI_LEGGINGS);
        PIECES.put("boots", ItemsRegistry.NETHERITE_SAMURAI_BOOTS);

        COLOR_DYES.put("white", Items.DYE.white());
        COLOR_DYES.put("orange", Items.DYE.orange());
        COLOR_DYES.put("magenta", Items.DYE.magenta());
        COLOR_DYES.put("light_blue", Items.DYE.lightBlue());
        COLOR_DYES.put("yellow", Items.DYE.yellow());
        COLOR_DYES.put("lime", Items.DYE.lime());
        COLOR_DYES.put("pink", Items.DYE.pink());
        COLOR_DYES.put("gray", Items.DYE.gray());
        COLOR_DYES.put("light_gray", Items.DYE.lightGray());
        COLOR_DYES.put("cyan", Items.DYE.cyan());
        COLOR_DYES.put("purple", Items.DYE.purple());
        COLOR_DYES.put("blue", Items.DYE.blue());
        COLOR_DYES.put("brown", Items.DYE.brown());
        COLOR_DYES.put("green", Items.DYE.green());
        COLOR_DYES.put("red", Items.DYE.red());
        COLOR_DYES.put("black", Items.DYE.black());
    }

    public ModArmorRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    @Override
    protected void buildRecipes() {
        for (Map.Entry<String, DeferredHolder<Item, ?>> pieceEntry : PIECES.entrySet()) {
            String piece = pieceEntry.getKey();
            Item armorPiece = pieceEntry.getValue().get();

            for (Map.Entry<String, Item> colorEntry : COLOR_DYES.entrySet()) {
                String color = colorEntry.getKey();
                Item dye = colorEntry.getValue();

                buildDyeRecipe(armorPiece, dye, piece, color);
            }
        }
    }

    private void buildDyeRecipe(Item armorPiece, Item dye, String piece, String color) {
        ItemStackTemplate result = new ItemStackTemplate(armorPiece, DataComponentPatch.builder()
                .set(DataComponents.BASE_COLOR, DyeColor.byName(color, DyeColor.WHITE))
                .build());

        ShapelessRecipe recipe = new ShapelessRecipe(
                new Recipe.CommonInfo(true),
                new CraftingRecipe.CraftingBookInfo(CraftingBookCategory.EQUIPMENT, ""),
                result,
                List.of(Ingredient.of(armorPiece), Ingredient.of(dye))
        );

        ResourceKey<Recipe<?>> id = ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID,
                "netherite_samurai_" + piece + "_from_dye_" + color));

        output.accept(id, recipe, null);
    }
}