package net.veroxuniverse.samurai_dynasty.recipe;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import net.veroxuniverse.samurai_dynasty.item.armor.lib.DyeableClothArmor;

public class ClothDyeRecipe extends CustomRecipe {

    public ClothDyeRecipe(CraftingBookCategory category) {
        super(category);
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        ItemStack armor = ItemStack.EMPTY;
        ItemStack dye = ItemStack.EMPTY;
        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (stack.isEmpty()) {
                continue;
            }
            if (DyeableClothArmor.isDyeable(stack)) {
                if (!armor.isEmpty()) {
                    return false;
                }
                armor = stack;
            } else if (stack.getItem() instanceof DyeItem) {
                if (!dye.isEmpty()) {
                    return false;
                }
                dye = stack;
            } else {
                return false;
            }
        }
        if (armor.isEmpty() || dye.isEmpty()) {
            return false;
        }
        return DyeableClothArmor.getDye(armor) != ((DyeItem) dye.getItem()).getDyeColor();
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        ItemStack armor = ItemStack.EMPTY;
        DyeItem dye = null;
        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (DyeableClothArmor.isDyeable(stack)) {
                armor = stack;
            } else if (stack.getItem() instanceof DyeItem dyeItem) {
                dye = dyeItem;
            }
        }
        if (armor.isEmpty() || dye == null) {
            return ItemStack.EMPTY;
        }
        ItemStack result = armor.copyWithCount(1);
        result.set(DataComponents.BASE_COLOR, dye.getDyeColor());
        return result;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.CLOTH_DYE.get();
    }
}
