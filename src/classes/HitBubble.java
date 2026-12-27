package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.Vec3d;

public final class HitBubble {
    public final Vec3d position;
    public final float lifeTime;
    public final float id_6128;
    public final float id_2195;
    public final float size;
    public final float rotationSpeed;
    public final boolean glassAnimation;
    public final HitBubbleSegment[] hitBubbleSegments;
    public final float scatterDistance;
    public final long lastTime;
    public final List<HitBubbleRipple> hitBubbleRipples = new ArrayList<>();
    public long lastTime2;

    public HitBubble(Vec3d position, float lifeTime, float var3, float var4, float size, float rotationSpeed, boolean glassAnimation, HitBubbleSegment[] hitBubbleSegments, float scatterDistance, long now) {
        this.position = position;
        this.lifeTime = lifeTime;
        this.id_6128 = var3;
        this.id_2195 = var4;
        this.size = size;
        this.rotationSpeed = rotationSpeed;
        this.glassAnimation = glassAnimation;
        this.hitBubbleSegments = hitBubbleSegments;
        this.scatterDistance = scatterDistance;
        this.lastTime = now;
        this.lastTime2 = now;
    }

    public float getAge(long lastTime) {
        return (float)(lastTime - this.lastTime);
    }

    public float id_1601() {
        return this.lifeTime - this.id_2195;
    }
}
