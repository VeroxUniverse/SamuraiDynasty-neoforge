package net.veroxuniverse.samurai_dynasty.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.veroxuniverse.samurai_dynasty.entity.custom.NetheriteKunaiEntity;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class NetheriteKunaiItem extends ESWeaponItem implements ProjectileItem{

    public static final float BASE_DAMAGE = 8.0F;

    public NetheriteKunaiItem(ToolMaterial tier, Properties properties) {
        super(tier, properties);
    }
    public int getUseDuration(ItemStack pStack, LivingEntity pEntity) {
        return 300;
    }

    @Override
    public @NotNull InteractionResult use(Level pLevel, Player pPlayer, InteractionHand pHand) {
        ItemStack itemstack = pPlayer.getItemInHand(pHand);
        pPlayer.getCooldowns().addCooldown(itemstack, 20);
        pLevel.playSound((Player)null, pPlayer.getX(), pPlayer.getY(), pPlayer.getZ(), SoundEvents.TRIDENT_THROW, SoundSource.NEUTRAL, 0.5F, 0.4F / (pLevel.getRandom().nextFloat() * 0.4F + 0.8F));
        if (!pLevel.isClientSide()) {
            NetheriteKunaiEntity netheriteKunaiEntity = new NetheriteKunaiEntity(pLevel, pPlayer);
            netheriteKunaiEntity.setItem(itemstack);
            netheriteKunaiEntity.shootFromRotation(pPlayer, pPlayer.getXRot(), pPlayer.getYRot(), 0.0F, 2.5F, 2.0F);
            pLevel.addFreshEntity(netheriteKunaiEntity);
        }

        pPlayer.awardStat(Stats.ITEM_USED.get(this));
        if (!pPlayer.getAbilities().instabuild) {
            itemstack.hurtAndBreak(5, pPlayer, EquipmentSlot.MAINHAND);
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull TooltipDisplay display, @NotNull Consumer<Component> components, @NotNull TooltipFlag flag) {

        components.accept(Component.literal("Throwable Item:").withStyle(ChatFormatting.GRAY));
        components.accept(Component.literal(" " + 8 + " Ranged Damage").withStyle(ChatFormatting.DARK_GREEN));

        super.appendHoverText(stack, context, display, components, flag);
    }

    @Override
    public void hurtEnemy(ItemStack pStack, LivingEntity pTarget, LivingEntity pAttacker) {
        pStack.hurtAndBreak(1, pAttacker, (EquipmentSlot.MAINHAND));
    }


    @Override
    public boolean mineBlock(ItemStack pStack, Level pLevel, BlockState pState, BlockPos pPos, LivingEntity pEntityLiving) {
        if ((double)pState.getDestroySpeed(pLevel, pPos) != 0.0D) {
            pStack.hurtAndBreak(2, pEntityLiving, (EquipmentSlot.MAINHAND));
        }

        return true;
    }

    @Override
    public Projectile asProjectile(Level level, Position position, ItemStack itemStack, Direction direction) {
        NetheriteKunaiEntity kunaiEntity = new NetheriteKunaiEntity(level, position.x(), position.y(), position.z(), itemStack.copyWithCount(1));
        return kunaiEntity;
    }

}


