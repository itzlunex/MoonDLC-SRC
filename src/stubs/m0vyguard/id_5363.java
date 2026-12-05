package us.m0vy.moondlc.m0vyguard;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public class id_5363 {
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

    public id_5363(DashTrailModule module) {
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

    public class_243 id_3146(float tickDelta) {
        return new class_243(
            class_3532.method_16436(tickDelta, this.prevX, this.x),
            class_3532.method_16436(tickDelta, this.prevY, this.y),
            class_3532.method_16436(tickDelta, this.prevZ, this.z)
        );
    }

    public double id_8788() {
        return Math.max(0.0, 1.0 - (double) this.age / (double) this.maxAge);
    }
}
