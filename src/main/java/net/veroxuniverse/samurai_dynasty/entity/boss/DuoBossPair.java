package net.veroxuniverse.samurai_dynasty.entity.boss;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

import javax.annotation.Nullable;
import java.util.UUID;

public class DuoBossPair {

    private LivingEntity first;
    private LivingEntity second;
    private LivingEntity activeAttacker;
    private int turnCooldown;
    private long lastTickTime = -1L;
    private boolean phaseTwoSpecialInUse = false;

    private LivingEntity pendingComboTarget;
    private boolean comboConsumed = true;

    public boolean isPhaseTwoSpecialInUse() {
        return this.phaseTwoSpecialInUse;
    }

    public void setPhaseTwoSpecialInUse(boolean inUse) {
        this.phaseTwoSpecialInUse = inUse;
    }

    public void signalAirborneTarget(LivingEntity target) {
        this.pendingComboTarget = target;
        this.comboConsumed = false;
    }

    public LivingEntity takeComboTarget() {
        if (this.comboConsumed || this.pendingComboTarget == null || !this.pendingComboTarget.isAlive()) {
            return null;
        }
        this.comboConsumed = true;
        LivingEntity result = this.pendingComboTarget;
        this.pendingComboTarget = null;
        return result;
    }

    public void link(LivingEntity a, LivingEntity b) {
        this.first = a;
        this.second = b;
        this.activeAttacker = a;
        this.turnCooldown = 0;
    }

    public boolean isLinked() {
        return first != null && second != null && first.isAlive() && second.isAlive();
    }

    public boolean isLinkedWith(LivingEntity self, LivingEntity other) {
        return isLinked() && ((first == self && second == other) || (first == other && second == self));
    }

    public LivingEntity getPartner(LivingEntity self) {
        if (first == self) {
            return second;
        }
        if (second == self) {
            return first;
        }
        return null;
    }

    public boolean isTurn(LivingEntity self) {
        if (!isLinked()) {
            return turnCooldown <= 0;
        }
        return activeAttacker == self && turnCooldown <= 0;
    }

    public void passTurn(LivingEntity self, int delayTicks) {
        LivingEntity partner = getPartner(self);
        if (partner != null && partner.isAlive()) {
            this.activeAttacker = partner;
        } else {
            this.activeAttacker = self;
        }
        this.turnCooldown = delayTicks;
    }

    public void tick(long gameTime) {
        if (gameTime == lastTickTime) {
            return;
        }
        lastTickTime = gameTime;
        if (turnCooldown > 0) {
            turnCooldown--;
        }
    }

    @Nullable
    public UUID resolvePartnerUuid(LivingEntity self, @Nullable UUID storedUuid) {
        LivingEntity partner = getPartner(self);
        if (partner == null) {
            return storedUuid;
        }
        if (partner.isDeadOrDying() || (partner.isRemoved() && partner.getRemovalReason() == Entity.RemovalReason.KILLED)) {
            return null;
        }
        return partner.getUUID();
    }

    public static <T extends LivingEntity & DuoBossMob> void restoreLink(T self, @Nullable UUID partnerUuid) {
        if (partnerUuid == null || self.getDuoPair().isLinked()) {
            return;
        }
        if (!(self.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        Entity found = serverLevel.getEntity(partnerUuid);
        if (!(found instanceof LivingEntity partner) || !partner.isAlive() || !(found instanceof DuoBossMob partnerMob)) {
            return;
        }

        DuoBossPair partnerPair = partnerMob.getDuoPair();
        DuoBossPair pair;
        if (partnerPair.isLinkedWith(partner, self)) {
            pair = partnerPair;
        } else {
            pair = new DuoBossPair();
            pair.link(self, partner);
        }
        self.setDuoPair(pair);
        partnerMob.setDuoPair(pair);
    }
}
