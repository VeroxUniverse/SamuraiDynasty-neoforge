package net.veroxuniverse.samurai_dynasty.curios;

import java.util.List;

public enum MaskKind {
    ONI_MENPO(List.of("curios.samurai_dynasty.speed", "curios.samurai_dynasty.immune_slowness")),
    ONI(List.of("curios.samurai_dynasty.nightvision", "curios.samurai_dynasty.immune_wither", "curios.samurai_dynasty.knockback_resistance")),
    KITSUNE(List.of("curios.samurai_dynasty.fireres", "curios.samurai_dynasty.immune_blindness", "curios.samurai_dynasty.kitsune_peace")),
    TENGU(List.of("curios.samurai_dynasty.tengu_ignore", "curios.samurai_dynasty.illager_peace", "curios.samurai_dynasty.no_fall"));

    private final List<String> tooltipKeys;

    MaskKind(List<String> tooltipKeys) {
        this.tooltipKeys = tooltipKeys;
    }

    public List<String> tooltipKeys() {
        return this.tooltipKeys;
    }
}
