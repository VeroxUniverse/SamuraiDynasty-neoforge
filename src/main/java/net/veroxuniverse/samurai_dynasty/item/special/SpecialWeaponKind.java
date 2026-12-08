package net.veroxuniverse.samurai_dynasty.item.special;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;

import java.util.function.BiConsumer;

public enum SpecialWeaponKind {
    ONI("oni", (target, attacker) -> {
        target.igniteForSeconds(4.0F);
        target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 0), attacker);
    }),
    KITSUNE("kitsune", (target, attacker) -> {
        target.igniteForSeconds(3.0F);
        target.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40, 0), attacker);
    }),
    KITSUNE_BLUE("kitsune_blue", (target, attacker) -> {
        target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 80, 0), attacker);
        target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 120, 0), attacker);
    }),
    AKANAME("akaname", (target, attacker) -> {
        target.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 0), attacker);
        target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 0), attacker);
    }),
    JOROGUMO("jorogumo", (target, attacker) -> {
        target.addEffect(new MobEffectInstance(MobEffects.WITHER, 60, 0), attacker);
        target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1), attacker);
    }),
    ONIBI("onibi", (target, attacker) -> {
        target.igniteForSeconds(3.0F);
        target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60, 0), attacker);
    }),
    TENGU("tengu", (target, attacker) -> {
    });

    private final String id;
    private final BiConsumer<LivingEntity, LivingEntity> onHit;

    SpecialWeaponKind(String id, BiConsumer<LivingEntity, LivingEntity> onHit) {
        this.id = id;
        this.onHit = onHit;
    }

    public void applyOnHit(LivingEntity target, LivingEntity attacker) {
        this.onHit.accept(target, attacker);
    }

    public String tooltipKey() {
        return "tooltip.samurai_dynasty.special_weapon." + this.id;
    }
}
