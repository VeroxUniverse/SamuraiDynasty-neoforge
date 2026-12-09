package net.veroxuniverse.samurai_dynasty.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

public class SpiritWisp extends SingleQuadParticle {

    private static final int FULL_BRIGHT = 0xF000F0;
    private static final float MAX_ALPHA = 0.85F;
    private static final int FADE_TICKS = 20;

    private final float phase;
    private final float baseSize;

    protected SpiritWisp(ClientLevel level, double x, double y, double z, SpriteSet sprites,
                         float red, float green, float blue) {
        super(level, x, y, z, 0.0D, 0.0D, 0.0D, sprites.first());
        this.lifetime = 100 + this.random.nextInt(80);
        this.gravity = 0.0F;
        this.friction = 0.96F;
        this.hasPhysics = false;
        this.phase = this.random.nextFloat() * Mth.TWO_PI;
        this.baseSize = 0.08F + this.random.nextFloat() * 0.06F;
        this.quadSize = this.baseSize;
        this.rCol = red;
        this.gCol = green;
        this.bCol = blue;
        this.alpha = 0.0F;
        this.xd = (this.random.nextDouble() - 0.5D) * 0.01D;
        this.yd = 0.004D + this.random.nextDouble() * 0.006D;
        this.zd = (this.random.nextDouble() - 0.5D) * 0.01D;
        this.setSprite(sprites.get(this.random));
    }

    @Override
    public void tick() {
        super.tick();
        float time = this.age + this.phase * 20.0F;
        this.xd += Mth.sin(time * 0.05F) * 0.0015D;
        this.zd += Mth.cos(time * 0.043F) * 0.0015D;
        this.yd += Mth.sin(time * 0.07F) * 0.0006D;

        float fadeIn = Math.min(1.0F, this.age / (float) FADE_TICKS);
        float fadeOut = Math.min(1.0F, (this.lifetime - this.age) / (float) FADE_TICKS);
        float pulse = 0.75F + 0.25F * Mth.sin(time * 0.15F);
        this.alpha = MAX_ALPHA * Math.min(fadeIn, fadeOut) * pulse;
        this.quadSize = this.baseSize * (0.85F + 0.15F * pulse);
    }

    @Override
    protected int getLightCoords(float partialTick) {
        return FULL_BRIGHT;
    }

    @Override
    protected SingleQuadParticle.Layer getLayer() {
        return SingleQuadParticle.Layer.TRANSLUCENT;
    }

    @OnlyIn(Dist.CLIENT)
    public static class SpiritProvider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public SpiritProvider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level,
                                       double x, double y, double z, double dx, double dy, double dz, @NotNull RandomSource random) {
            return new SpiritWisp(level, x, y, z, this.sprites, 0.55F, 1.0F, 0.95F);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class TwistthornProvider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public TwistthornProvider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level,
                                       double x, double y, double z, double dx, double dy, double dz, @NotNull RandomSource random) {
            return new SpiritWisp(level, x, y, z, this.sprites, 1.0F, 0.45F, 0.5F);
        }
    }
}
