package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.AbstractClientPlayerEntity;

public final class PositionGhost {
    public final AbstractClientPlayerEntity player;
    public final PlayerEntityRenderer renderer;
    public final PlayerEntityRenderState state;
    public final Vec3d position;
    public final PositionTargetKind target;
    public final String name;
    public final long spawnTime;

    public PositionGhost(AbstractClientPlayerEntity player, PlayerEntityRenderer renderer, PlayerEntityRenderState state, Vec3d position, PositionTargetKind target, String name, long spawnTime) {
        this.player = player;
        this.renderer = renderer;
        this.state = state;
        this.position = position;
        this.target = target;
        this.name = name;
        this.spawnTime = spawnTime;
    }

    public String name() {
        return this.name;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof PositionGhost that)) return false;
        return java.util.Objects.equals(this.player, that.player) && java.util.Objects.equals(this.renderer, that.renderer) && java.util.Objects.equals(this.state, that.state) && java.util.Objects.equals(this.position, that.position) && java.util.Objects.equals(this.target, that.target) && java.util.Objects.equals(this.name, that.name) && java.util.Objects.equals(this.spawnTime, that.spawnTime);
    }

    public PositionTargetKind target() {
        return this.target;
    }

    @Override
    public final String toString() {
        return "PositionGhost[player=" + this.player + ", " + "renderer=" + this.renderer + ", " + "state=" + this.state + ", " + "position=" + this.position + ", " + "target=" + this.target + ", " + "name=" + this.name + ", " + "spawnTime=" + this.spawnTime + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.player, this.renderer, this.state, this.position, this.target, this.name, this.spawnTime);
    }

    public Vec3d position() {
        return this.position;
    }

    public PlayerEntityRenderState state() {
        return this.state;
    }

    public AbstractClientPlayerEntity player() {
        return this.player;
    }

    public PlayerEntityRenderer renderer() {
        return this.renderer;
    }

    public float alphaFactor(long now, long durationMillis, float fadeTimeMs) {
        float var6 = Math.max(0.0F, (float)(now - this.spawnTime));
        float var7 = Math.max(0.0F, (float)durationMillis - var6);
        float fadeTimeMs2 = Math.max(1.0F, fadeTimeMs);
        float var9 = fadeTimeMs <= 0.0F ? 1.0F : MathHelper.clamp(var6 / fadeTimeMs2, 0.0F, 1.0F);
        float var10 = fadeTimeMs <= 0.0F ? 1.0F : MathHelper.clamp(var7 / fadeTimeMs2, 0.0F, 1.0F);
        return PositionRenderModule.id_10134(Math.min(var9, var10));
    }

    public long spawnTime() {
        return this.spawnTime;
    }
}
