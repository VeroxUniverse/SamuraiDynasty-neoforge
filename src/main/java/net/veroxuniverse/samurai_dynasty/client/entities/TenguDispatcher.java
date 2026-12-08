package net.veroxuniverse.samurai_dynasty.client.entities;

import mod.azure.azurelib.common.animation.dispatch.command.AzCommand;
import mod.azure.azurelib.common.animation.play_behavior.AzPlayBehaviors;
import net.veroxuniverse.samurai_dynasty.entity.custom.TenguEntity;

public class TenguDispatcher {
    private static final AzCommand IDLE_COMMAND = AzCommand.create("base_controller", "idle", AzPlayBehaviors.LOOP);
    private static final AzCommand WALK_COMMAND = AzCommand.create("base_controller", "walk", AzPlayBehaviors.LOOP);
    private static final AzCommand FLY_COMMAND = AzCommand.create("base_controller", "fly", AzPlayBehaviors.LOOP);
    private static final AzCommand AIM_COMMAND = AzCommand.create("arms_controller", "aim", AzPlayBehaviors.LOOP);
    private static final AzCommand ARMS_IDLE_COMMAND = AzCommand.create("arms_controller", "arms_idle", AzPlayBehaviors.LOOP);
    private static final AzCommand ATTACK_COMMAND = AzCommand.create("attack_controller", "attack", AzPlayBehaviors.PLAY_ONCE);

    private final TenguEntity entity;

    public TenguDispatcher(TenguEntity entity) {
        this.entity = entity;
    }

    public void idle() {
        IDLE_COMMAND.sendForEntity(entity);
    }

    public void walk() {
        WALK_COMMAND.sendForEntity(entity);
    }

    public void fly() {
        FLY_COMMAND.sendForEntity(entity);
    }

    public void aim() {
        AIM_COMMAND.sendForEntity(entity);
    }

    public void armsIdle() {
        ARMS_IDLE_COMMAND.sendForEntity(entity);
    }

    public void attack() {
        ATTACK_COMMAND.sendForEntity(entity);
    }
}
