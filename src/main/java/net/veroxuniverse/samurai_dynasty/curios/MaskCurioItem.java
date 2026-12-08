package net.veroxuniverse.samurai_dynasty.curios;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.function.Consumer;

public class MaskCurioItem extends Item implements ICurioItem {

    private static final Identifier SPEED_ID = Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "mask_speed");

    private static final Identifier KNOCKBACK_ID = Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "mask_knockback_resistance");

    private final MaskKind kind;

    public MaskCurioItem(MaskKind kind, Properties properties) {
        super(properties);
        this.kind = kind;
    }

    public MaskKind getKind() {
        return this.kind;
    }

    public static boolean isWearing(LivingEntity entity, MaskKind kind) {
        return CuriosApi.getCuriosInventory(entity)
                .map(inventory -> inventory.isEquipped(stack -> stack.getItem() instanceof MaskCurioItem mask && mask.kind == kind))
                .orElse(false);
    }

    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {
        LivingEntity entity = slotContext.entity();
        if (entity.level().isClientSide()) {
            return;
        }
        switch (this.kind) {
            case ONI_MENPO -> {
                entity.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
                addModifier(entity, Attributes.MOVEMENT_SPEED, SPEED_ID, 0.1D, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);
            }
            case ONI -> {
                entity.removeEffect(MobEffects.WITHER);
                entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 240, 0, false, false, false));
                addModifier(entity, Attributes.KNOCKBACK_RESISTANCE, KNOCKBACK_ID, 0.1D, AttributeModifier.Operation.ADD_VALUE);
            }
            case KITSUNE -> {
                entity.removeEffect(MobEffects.BLINDNESS);
                entity.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 20, 0, false, false, false));
            }
            case TENGU -> {
            }
        }
    }

    @Override
    public void onUnequip(SlotContext slotContext, ItemStack newStack, ItemStack stack) {
        LivingEntity entity = slotContext.entity();
        removeModifier(entity, Attributes.MOVEMENT_SPEED, SPEED_ID);
        removeModifier(entity, Attributes.KNOCKBACK_RESISTANCE, KNOCKBACK_ID);
    }

    private static void addModifier(LivingEntity entity, Holder<Attribute> attribute, Identifier id, double amount, AttributeModifier.Operation operation) {
        AttributeInstance instance = entity.getAttribute(attribute);
        if (instance != null && !instance.hasModifier(id)) {
            instance.addTransientModifier(new AttributeModifier(id, amount, operation));
        }
    }

    private static void removeModifier(LivingEntity entity, Holder<Attribute> attribute, Identifier id) {
        AttributeInstance instance = entity.getAttribute(attribute);
        if (instance != null) {
            instance.removeModifier(id);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> components, TooltipFlag flag) {
        components.accept(Component.translatable("curios.samurai_dynasty.summary"));
        if (Minecraft.getInstance().hasShiftDown()) {
            components.accept(Component.literal(""));
            for (String key : this.kind.tooltipKeys()) {
                components.accept(Component.translatable(key).withStyle(ChatFormatting.GRAY));
            }
        }
        super.appendHoverText(stack, context, display, components, flag);
    }

    @Override
    public boolean canEquip(SlotContext slotContext, ItemStack stack) {
        return true;
    }

    @Override
    public boolean canEquipFromUse(SlotContext slotContext, ItemStack stack) {
        return true;
    }
}
