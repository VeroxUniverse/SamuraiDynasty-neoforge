package net.veroxuniverse.samurai_dynasty.entity.goals;

import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;
import net.veroxuniverse.samurai_dynasty.entity.boss.DuoBossMob;

import java.util.EnumSet;

public class FlyTowardsTargetGoal extends Goal {

    private enum Maneuver {
        CIRCLE(6, 50, 110),
        STRAFE(4, 25, 45),
        LOOM(2, 40, 70),
        SWOOP(2, 35, 55),
        RETREAT(2, 35, 60),
        PINCER(4, 50, 90),
        HOVER(2, 20, 40);

        private final int weight;
        private final int minDuration;
        private final int maxDuration;

        Maneuver(int weight, int minDuration, int maxDuration) {
            this.weight = weight;
            this.minDuration = minDuration;
            this.maxDuration = maxDuration;
        }
    }

    private static final double SMOOTHING = 0.12D;
    private static final double DEFAULT_HOVER = 4.0D;
    private static final double HEIGHT_LERP = 0.06D;
    private static final double RADIUS_LERP = 0.05D;
    private static final double ANGULAR_LERP = 0.08D;
    private static final double SPEED_LERP = 0.1D;
    private static final int PINCER_WEIGHT_WITH_PARTNER = 7;

    private final Mob mob;
    private final double speed;
    private final double baseRadius;
    private final double phaseOffset;

    private Vec3 smoothedTargetPos;
    private Maneuver maneuver = Maneuver.CIRCLE;
    private Maneuver lastManeuver = Maneuver.CIRCLE;
    private int maneuverTicks;
    private int maneuverDuration;

    private double angle;
    private double direction = 1.0D;
    private double radius;
    private double wantedRadius;
    private double height;
    private double wantedHeight;
    private double angularSpeed;
    private double wantedAngularSpeed;
    private double speedFactor = 1.0D;
    private double wantedSpeedFactor = 1.0D;
    private double sweepTarget;

    public FlyTowardsTargetGoal(Mob mob, double speed, double orbitRadius) {
        this(mob, speed, orbitRadius, 0.0D);
    }

    public FlyTowardsTargetGoal(Mob mob, double speed, double orbitRadius, double phaseOffset) {
        this.mob = mob;
        this.speed = speed;
        this.baseRadius = orbitRadius;
        this.phaseOffset = phaseOffset;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive();
    }

    @Override
    public void start() {
        LivingEntity target = mob.getTarget();
        if (target != null) {
            this.angle = Math.atan2(mob.getZ() - target.getZ(), mob.getX() - target.getX()) - phaseOffset;
            this.smoothedTargetPos = target.position();
            this.radius = Math.sqrt(mob.distanceToSqr(target.getX(), mob.getY(), target.getZ()));
            this.height = mob.getY() - target.getY();
        } else {
            this.radius = baseRadius;
            this.height = DEFAULT_HOVER;
        }
        this.angularSpeed = 0.0D;
        this.direction = mob.getRandom().nextBoolean() ? 1.0D : -1.0D;
        beginManeuver(Maneuver.CIRCLE);
    }

    @Override
    public void stop() {
        setHoverOffset(DEFAULT_HOVER);
    }

    @Override
    public void tick() {
        LivingEntity target = mob.getTarget();
        if (target == null) {
            return;
        }

        Vec3 actualPos = target.position();
        this.smoothedTargetPos = this.smoothedTargetPos == null
                ? actualPos
                : this.smoothedTargetPos.lerp(actualPos, SMOOTHING);

        this.maneuverTicks++;
        if (this.maneuverTicks >= this.maneuverDuration) {
            beginManeuver(pickNextManeuver());
        }

        updateManeuver(target);

        this.radius = Mth.lerp(RADIUS_LERP, this.radius, this.wantedRadius);
        this.height = Mth.lerp(HEIGHT_LERP, this.height, this.wantedHeight);
        this.angularSpeed = Mth.lerp(ANGULAR_LERP, this.angularSpeed, this.wantedAngularSpeed);
        this.speedFactor = Mth.lerp(SPEED_LERP, this.speedFactor, this.wantedSpeedFactor);
        this.angle += this.angularSpeed * this.direction;

        double effectiveAngle = this.angle + this.phaseOffset;
        double desiredX = this.smoothedTargetPos.x + Math.cos(effectiveAngle) * this.radius;
        double desiredZ = this.smoothedTargetPos.z + Math.sin(effectiveAngle) * this.radius;
        double sway = Math.sin(this.mob.tickCount * 0.09D + this.phaseOffset) * 0.6D;
        double desiredY = this.smoothedTargetPos.y + this.height + sway;

        setHoverOffset(this.height + sway);
        mob.getMoveControl().setWantedPosition(desiredX, desiredY, desiredZ, this.speed * this.speedFactor);
        mob.getLookControl().setLookAt(target, 30.0F, 30.0F);
    }

    private void beginManeuver(Maneuver next) {
        RandomSource random = mob.getRandom();
        this.lastManeuver = this.maneuver;
        this.maneuver = next;
        this.maneuverTicks = 0;
        this.maneuverDuration = Mth.nextInt(random, next.minDuration, next.maxDuration);

        switch (next) {
            case CIRCLE -> {
                this.wantedRadius = this.baseRadius + (random.nextDouble() - 0.5D) * 6.0D;
                this.wantedHeight = 3.0D + random.nextDouble() * 4.0D;
                this.wantedAngularSpeed = 0.02D + random.nextDouble() * 0.04D;
                this.wantedSpeedFactor = 0.9D + random.nextDouble() * 0.4D;
                if (random.nextInt(3) == 0) {
                    this.direction = -this.direction;
                }
            }
            case STRAFE -> {
                this.direction = random.nextBoolean() ? 1.0D : -1.0D;
                this.wantedRadius = this.radius;
                this.wantedHeight = this.height + (random.nextDouble() - 0.5D) * 2.0D;
                this.wantedAngularSpeed = 0.08D + random.nextDouble() * 0.04D;
                this.wantedSpeedFactor = 1.7D;
            }
            case LOOM -> {
                this.wantedRadius = 3.5D + random.nextDouble() * 2.5D;
                this.wantedHeight = 9.0D + random.nextDouble() * 3.0D;
                this.wantedAngularSpeed = 0.008D;
                this.wantedSpeedFactor = 0.8D;
            }
            case SWOOP -> {
                this.wantedRadius = 4.5D + random.nextDouble() * 2.0D;
                this.wantedHeight = 1.5D + random.nextDouble();
                this.wantedAngularSpeed = 0.06D;
                this.wantedSpeedFactor = 1.5D;
                this.sweepTarget = 0.0D;
            }
            case RETREAT -> {
                this.wantedRadius = 16.0D + random.nextDouble() * 4.0D;
                this.wantedHeight = 6.0D + random.nextDouble() * 3.0D;
                this.wantedAngularSpeed = 0.01D;
                this.wantedSpeedFactor = 1.2D;
            }
            case PINCER -> {
                this.wantedRadius = this.baseRadius - 1.0D + random.nextDouble() * 3.0D;
                this.wantedHeight = 3.5D + random.nextDouble() * 3.0D;
                this.wantedAngularSpeed = 0.0D;
                this.wantedSpeedFactor = 1.3D;
            }
            case HOVER -> {
                this.wantedRadius = this.radius;
                this.wantedHeight = this.height;
                this.wantedAngularSpeed = 0.0D;
                this.wantedSpeedFactor = 0.5D;
            }
        }
    }

    private void updateManeuver(LivingEntity target) {
        switch (this.maneuver) {
            case SWOOP -> {
                float progress = (float) this.maneuverTicks / this.maneuverDuration;
                if (progress > 0.55F) {
                    this.wantedHeight = 6.0D;
                    this.wantedRadius = this.baseRadius;
                    this.wantedSpeedFactor = 1.2D;
                }
            }
            case STRAFE -> {
                float progress = (float) this.maneuverTicks / this.maneuverDuration;
                if (progress > 0.7F) {
                    this.wantedAngularSpeed = 0.01D;
                    this.wantedSpeedFactor = 0.8D;
                }
            }
            case PINCER -> {
                LivingEntity partner = getPartner();
                if (partner == null) {
                    this.wantedAngularSpeed = 0.03D;
                    return;
                }
                double partnerAngle = Math.atan2(partner.getZ() - target.getZ(), partner.getX() - target.getX());
                double goal = partnerAngle + Math.PI - this.phaseOffset;
                double diff = Mth.wrapDegrees((goal - this.angle) * Mth.RAD_TO_DEG) * Mth.DEG_TO_RAD;
                this.direction = diff >= 0.0D ? 1.0D : -1.0D;
                this.wantedAngularSpeed = Math.min(0.07D, Math.abs(diff) * 0.08D);
            }
            case LOOM -> {
                if (this.maneuverTicks % 20 == 0 && mob.getRandom().nextInt(3) == 0) {
                    this.direction = -this.direction;
                }
            }
            default -> {
            }
        }
    }

    private Maneuver pickNextManeuver() {
        RandomSource random = mob.getRandom();
        boolean hasPartner = getPartner() != null;
        int total = 0;
        for (Maneuver candidate : Maneuver.values()) {
            total += weightOf(candidate, hasPartner);
        }
        for (int attempt = 0; attempt < 4; attempt++) {
            int roll = random.nextInt(total);
            for (Maneuver candidate : Maneuver.values()) {
                roll -= weightOf(candidate, hasPartner);
                if (roll < 0) {
                    if (candidate != this.maneuver && candidate != this.lastManeuver) {
                        return candidate;
                    }
                    break;
                }
            }
        }
        return this.maneuver == Maneuver.CIRCLE ? Maneuver.STRAFE : Maneuver.CIRCLE;
    }

    private int weightOf(Maneuver maneuver, boolean hasPartner) {
        if (maneuver == Maneuver.PINCER) {
            return hasPartner ? PINCER_WEIGHT_WITH_PARTNER : 0;
        }
        return maneuver.weight;
    }

    private LivingEntity getPartner() {
        if (this.mob instanceof DuoBossMob duoBossMob) {
            LivingEntity partner = duoBossMob.getDuoPair().getPartner(this.mob);
            if (partner != null && partner.isAlive()) {
                return partner;
            }
        }
        return null;
    }

    private void setHoverOffset(double offset) {
        if (this.mob instanceof DuoBossMob duoBossMob) {
            duoBossMob.setPreferredHoverOffset(offset);
        }
    }
}
