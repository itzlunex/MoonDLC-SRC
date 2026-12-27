package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.AbstractClientPlayerEntity;

public final class TotemGhost {
    private final AbstractClientPlayerEntity player;
    private final PlayerEntityRenderer renderer;
    private final PlayerEntityRenderState state;
    private final Vec3d position;
    private final TotemTargetKind target;
    private final String name;
    private final long spawnTime;
    private final int index;

    public int index() {
        return this.index;
    }

    public TotemGhost(AbstractClientPlayerEntity player, PlayerEntityRenderer renderer, PlayerEntityRenderState state, Vec3d position, TotemTargetKind target, String name, long spawnTime, int index) {
        this.player = player;
        this.renderer = renderer;
        this.state = state;
        this.position = position;
        this.target = target;
        this.name = name;
        this.spawnTime = spawnTime;
        this.index = index;
    }

    public String name() {
        return this.name;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof TotemGhost that)) return false;
        return java.util.Objects.equals(this.player, that.player) && java.util.Objects.equals(this.renderer, that.renderer) && java.util.Objects.equals(this.state, that.state) && java.util.Objects.equals(this.position, that.position) && java.util.Objects.equals(this.target, that.target) && java.util.Objects.equals(this.name, that.name) && java.util.Objects.equals(this.spawnTime, that.spawnTime) && java.util.Objects.equals(this.index, that.index);
    }

    public TotemTargetKind target() {
        return this.target;
    }

    @Override
    public final String toString() {
        return "TotemGhost[player=" + this.player + ", " + "renderer=" + this.renderer + ", " + "state=" + this.state + ", " + "position=" + this.position + ", " + "target=" + this.target + ", " + "name=" + this.name + ", " + "spawnTime=" + this.spawnTime + ", " + "index=" + this.index + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.player, this.renderer, this.state, this.position, this.target, this.name, this.spawnTime, this.index);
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

    public float alphaFactor(long now, long durationMillis, float fadeTime) {
        float var6 = Math.max(0.0F, (float)(now - this.spawnTime));
        float var7 = Math.max(0.0F, (float)durationMillis - var6);
        float fadeTime2 = Math.max(1.0F, fadeTime);
        float var9 = fadeTime <= 0.0F ? 1.0F : MathHelper.clamp(var6 / fadeTime2, 0.0F, 1.0F);
        float var10 = fadeTime <= 0.0F ? 1.0F : MathHelper.clamp(var7 / fadeTime2, 0.0F, 1.0F);
        return TotemAnimationModule.easeOutCubic(Math.min(var9, var10));
    }

    public long spawnTime() {
        return this.spawnTime;
    }
}
