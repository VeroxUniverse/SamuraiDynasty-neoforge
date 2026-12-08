package net.veroxuniverse.samurai_dynasty.client.entities;

import mod.azure.azurelib.common.animation.dispatch.command.AzCommand;
import mod.azure.azurelib.common.animation.play_behavior.AzPlayBehaviors;
import net.veroxuniverse.samurai_dynasty.entity.custom.KodamaEntity;

public class KodamaDispatcher {
    private static final AzCommand IDLE_COMMAND = AzCommand.create(
            "base_controller",
            "idle",
            AzPlayBehaviors.LOOP
    );

    private static final AzCommand WALK_COMMAND = AzCommand.create(
            "base_controller",
            "walk",
            AzPlayBehaviors.LOOP
    );

    private static final AzCommand RATTLE_COMMAND = AzCommand.create(
            "head_controller",
            "rattle",
            AzPlayBehaviors.PLAY_ONCE
    );

    private final KodamaEntity entity;

    public KodamaDispatcher(KodamaEntity animatable) {
        this.entity = animatable;
    }

    public void idle() {
        IDLE_COMMAND.sendForEntity(entity);
    }

    public void walk() {
        WALK_COMMAND.sendForEntity(entity);
    }

    public void rattle() {
        RATTLE_COMMAND.sendForEntity(entity);
    }

}