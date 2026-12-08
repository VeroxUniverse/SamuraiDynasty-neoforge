package net.veroxuniverse.samurai_dynasty.recipe;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;

public class ModRecipes {

    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, SamuraiDynastyMod.MOD_ID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<ClothDyeRecipe>> CLOTH_DYE =
            SERIALIZERS.register("cloth_dye", () -> new RecipeSerializer<>(ClothDyeRecipe.MAP_CODEC, ClothDyeRecipe.STREAM_CODEC));

    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
    }
}
