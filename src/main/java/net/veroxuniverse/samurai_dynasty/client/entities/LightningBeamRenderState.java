package net.veroxuniverse.samurai_dynasty.client.entities;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.phys.Vec3;

public class LightningBeamRenderState extends EntityRenderState {
    public int entityId;
    public float lifetime;
    public float beamHeight;
    public Vec3 direction = Vec3.ZERO;
}
