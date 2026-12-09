package net.veroxuniverse.samurai_dynasty.client.color;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.color.item.ItemTintSource;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.veroxuniverse.samurai_dynasty.item.armor.lib.DyeableClothArmor;
import org.jspecify.annotations.Nullable;

public record ClothColorTint(float brightness) implements ItemTintSource {

    public static final MapCodec<ClothColorTint> MAP_CODEC = RecordCodecBuilder.mapCodec(
            i -> i.group(Codec.FLOAT.optionalFieldOf("brightness", 1.0F).forGetter(ClothColorTint::brightness)).apply(i, ClothColorTint::new));

    @Override
    public int calculate(ItemStack itemStack, @Nullable ClientLevel level, @Nullable LivingEntity owner) {
        return this.brightness == 1.0F
                ? DyeableClothArmor.getClothColor(itemStack)
                : DyeableClothArmor.getClothColor(itemStack, this.brightness);
    }

    @Override
    public MapCodec<ClothColorTint> type() {
        return MAP_CODEC;
    }
}
