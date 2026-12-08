package net.veroxuniverse.samurai_dynasty.recipe;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import net.veroxuniverse.samurai_dynasty.item.armor.lib.DyeableClothArmor;

public class ClothDyeRecipe extends CustomRecipe {

    public static final ClothDyeRecipe INSTANCE = new ClothDyeRecipe();
    public static final MapCodec<ClothDyeRecipe> MAP_CODEC = MapCodec.unit(INSTANCE);
    public static final StreamCodec<RegistryFriendlyByteBuf, ClothDyeRecipe> STREAM_CODEC = StreamCodec.unit(INSTANCE);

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
        return DyeableClothArmor.getDye(armor) != dye.get(DataComponents.DYE);
    }

    @Override
    public ItemStack assemble(CraftingInput input) {
        ItemStack armor = ItemStack.EMPTY;
        DyeColor dye = null;
        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (DyeableClothArmor.isDyeable(stack)) {
                armor = stack;
            } else if (stack.getItem() instanceof DyeItem) {
                dye = stack.get(DataComponents.DYE);
            }
        }
        if (armor.isEmpty() || dye == null) {
            return ItemStack.EMPTY;
        }
        ItemStack result = armor.copyWithCount(1);
        result.set(DataComponents.BASE_COLOR, dye);
        return result;
    }

    @Override
    public CraftingBookCategory category() {
        return CraftingBookCategory.EQUIPMENT;
    }

    @Override
    public RecipeSerializer<ClothDyeRecipe> getSerializer() {
        return ModRecipes.CLOTH_DYE.get();
    }
}
