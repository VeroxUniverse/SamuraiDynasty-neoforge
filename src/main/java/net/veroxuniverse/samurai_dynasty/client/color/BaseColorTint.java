package net.veroxuniverse.samurai_dynasty.client.color;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.color.item.ItemTintSource;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

public record BaseColorTint(DyeColor defaultColor) implements ItemTintSource {

    public static final MapCodec<BaseColorTint> MAP_CODEC = RecordCodecBuilder.mapCodec(
            i -> i.group(DyeColor.CODEC.fieldOf("default").forGetter(BaseColorTint::defaultColor)).apply(i, BaseColorTint::new));

    @Override
    public int calculate(ItemStack itemStack, @Nullable ClientLevel level, @Nullable LivingEntity owner) {
        DyeColor color = itemStack.get(DataComponents.BASE_COLOR);
        return color != null ? color.getTextureDiffuseColor() : this.defaultColor.getTextureDiffuseColor();
    }

    @Override
    public MapCodec<BaseColorTint> type() {
        return MAP_CODEC;
    }
}
