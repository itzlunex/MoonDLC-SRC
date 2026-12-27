package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;

public final class FireFly {
    public final int count;
    public final int rgb;
    public final long lastTime = System.currentTimeMillis();
    public final Deque<Vec3d> positions = new ArrayDeque<>();
    public final Animation animation = new Animation(500L, 0.0F, Easing.SINE_OUT);
    public Vec3d vec2;
    public Vec3d vec;
    public Vec3d position;
    public boolean id_3317;

    public FireFly(Vec3d vec, Vec3d position, int count, int rgb) {
        this.vec2 = vec;
        this.vec = vec;
        this.position = position;
        this.count = count;
        this.rgb = rgb;
        this.positions.addLast(vec);
        this.animation.animateTo(1.0F);
    }

    public float id_5491() {
        double var1 = (Math.sin(this.getAge() / 300.0) + 1.0)
            * 0.5;
        return (float)Math.min(this.animation.getValue(), var1);
    }

    public long getAge() {
        return System.currentTimeMillis() - this.lastTime;
    }

    public boolean id_3865(float speed, int trailLength, Vec3d pos) {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        double var5 = 0.01;
        double max = speed * 1.5;
        this.vec2 = this.vec;
        this.position = new Vec3d(
            MathHelper.clamp(this.position.x + current.nextDouble(-var5, var5), -max, max),
            MathHelper.clamp(this.position.y + current.nextDouble(-var5, var5), -max, max),
            MathHelper.clamp(this.position.z + current.nextDouble(-var5, var5), -max, max)
        );
        this.vec = this.vec.add(this.position);
        this.positions.addLast(this.vec);

        while (this.positions.size() > Math.max(2, trailLength)) {
            this.positions.removeFirst();
        }

        if (!this.id_3317 && this.getAge() >= 7500L) {
            this.id_3317 = true;
        }

        this.animation.animateTo(this.id_3317 ? 0.0F : 1.0F);
        return this.getAge() >= 8000L || pos.distanceTo(this.vec) >= 60.0;
    }
}
