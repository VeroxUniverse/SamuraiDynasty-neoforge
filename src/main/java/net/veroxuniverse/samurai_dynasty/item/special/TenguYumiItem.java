package net.veroxuniverse.samurai_dynasty.item.special;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.item.YumiBow;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class TenguYumiItem extends YumiBow {

    public static final String WIND_ARROW_KEY = SamuraiDynastyMod.MOD_ID + ":tengu_wind_arrow";

    public TenguYumiItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull AbstractArrow customArrow(@NotNull AbstractArrow arrow, @NotNull ItemStack projectileStack, @NotNull ItemStack weaponStack) {
        arrow.getPersistentData().putBoolean(WIND_ARROW_KEY, true);
        arrow.setNoGravity(true);
        return arrow;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull List<Component> tooltip, @NotNull TooltipFlag flag) {
        SpecialTooltip.append(SpecialWeaponKind.TENGU, tooltip);
        super.appendHoverText(stack, context, tooltip, flag);
    }
}
