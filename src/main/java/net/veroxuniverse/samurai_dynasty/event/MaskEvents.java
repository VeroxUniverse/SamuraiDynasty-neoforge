package net.veroxuniverse.samurai_dynasty.event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.illager.AbstractIllager;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;
import net.neoforged.neoforge.event.entity.living.LivingFallEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.curios.MaskCurioItem;
import net.veroxuniverse.samurai_dynasty.curios.MaskKind;
import net.veroxuniverse.samurai_dynasty.entity.custom.TenguEntity;

@EventBusSubscriber(modid = SamuraiDynastyMod.MOD_ID)
public class MaskEvents {

    private static final String BETRAYAL_KEY = SamuraiDynastyMod.MOD_ID + ":tengu_mask_betrayal";
    private static final int BETRAYAL_TICKS = 600;

    @SubscribeEvent
    public static void onChangeTarget(LivingChangeTargetEvent event) {
        if (!(event.getNewAboutToBeSetTarget() instanceof Player player)) {
            return;
        }
        LivingEntity mob = event.getEntity();
        if (!isCalmedByTenguMask(mob) || !MaskCurioItem.isWearing(player, MaskKind.TENGU)) {
            return;
        }
        if (mob.getLastHurtByMob() == player || hasBetrayed(player)) {
            return;
        }
        event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        if (event.getSource().getEntity() instanceof Player player && isCalmedByTenguMask(event.getEntity())) {
            player.getPersistentData().putLong(BETRAYAL_KEY, player.level().getGameTime() + BETRAYAL_TICKS);
        }
    }

    @SubscribeEvent
    public static void onFall(LivingFallEvent event) {
        if (MaskCurioItem.isWearing(event.getEntity(), MaskKind.TENGU)) {
            event.setCanceled(true);
        }
    }

    private static boolean isCalmedByTenguMask(LivingEntity mob) {
        return mob instanceof TenguEntity || mob instanceof AbstractIllager;
    }

    private static boolean hasBetrayed(Player player) {
        return player.getPersistentData().getLongOr(BETRAYAL_KEY, 0L) > player.level().getGameTime();
    }
}
