package us.m0vy.moondlc.m0vyguard;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;

public class DashSpark {
    private double prevX;
    private double prevY;
    private double prevZ;
    private double x;
    private double y;
    private double z;
    private final double vx;
    private final double vy;
    private final double vz;
    private int age;
    private final int maxAge;

    public DashSpark(DashTrailModule module) {
        ThreadLocalRandom rng = ThreadLocalRandom.current();
        this.x = rng.nextDouble(-0.18, 0.18);
        this.y = rng.nextDouble(-0.18, 0.18);
        this.z = rng.nextDouble(-0.18, 0.18);
        this.prevX = this.x;
        this.prevY = this.y;
        this.prevZ = this.z;
        this.vx = rng.nextDouble(-0.025, 0.025);
        this.vy = rng.nextDouble(-0.015, 0.03);
        this.vz = rng.nextDouble(-0.025, 0.025);
        this.maxAge = rng.nextInt(12, 24);
    }

    public void id_5745() {
        this.prevX = this.x;
        this.prevY = this.y;
        this.prevZ = this.z;
        this.x += this.vx;
        this.y += this.vy;
        this.z += this.vz;
        this.age++;
    }

    public boolean id_5746() {
        return this.age >= this.maxAge;
    }

    public Vec3d createPosition(float tickDelta) {
        return new Vec3d(
            MathHelper.lerp(tickDelta, this.prevX, this.x),
            MathHelper.lerp(tickDelta, this.prevY, this.y),
            MathHelper.lerp(tickDelta, this.prevZ, this.z)
        );
    }

    public double getRemainingLife() {
        return Math.max(0.0, 1.0 - (double) this.age / (double) this.maxAge);
    }
}
