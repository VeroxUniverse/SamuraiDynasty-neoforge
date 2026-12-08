package net.veroxuniverse.samurai_dynasty.item.special;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.veroxuniverse.samurai_dynasty.item.ESWeaponItem;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class SpecialWeaponItem extends ESWeaponItem {

    private final SpecialWeaponKind kind;

    public SpecialWeaponItem(Tier tier, Properties properties, SpecialWeaponKind kind) {
        super(tier, properties);
        this.kind = kind;
    }

    public SpecialWeaponKind getKind() {
        return this.kind;
    }

    @Override
    public boolean hurtEnemy(@NotNull ItemStack stack, @NotNull LivingEntity target, @NotNull LivingEntity attacker) {
        if (!attacker.level().isClientSide()) {
            this.kind.applyOnHit(target, attacker);
        }
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull List<Component> tooltip, @NotNull TooltipFlag flag) {
        SpecialTooltip.append(this.kind, tooltip);
        super.appendHoverText(stack, context, tooltip, flag);
    }
}
