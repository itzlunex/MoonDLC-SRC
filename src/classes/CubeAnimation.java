package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;

public class CubeAnimation {
    public Vec3d position;
    public Vec3d position2;
    public Vec3d position3;
    public Vec3d position4;
    public Vec3d vec;
    public Vec3d vec2;
    public final long id_1324;
    public final long id_1325 = 500L;
    public final long id_1326 = 500L;
    public float id_1327;
    public float id_1328 = 0.0F;
    public final long lastTime;

    public CubeAnimation(Vec3d position3, Vec3d zero, Vec3d position, Vec3d position2, long var5, float var7) {
        this.position3 = position3;
        this.position4 = zero;
        this.vec = position.multiply(0.04);
        this.vec2 = position2.multiply(0.04);
        this.id_1324 = var5;
        this.id_1327 = var7;
        this.position2 = zero;
        this.position = position3;
        this.lastTime = System.currentTimeMillis();
    }

    public void id_1332() {
        long age = this.getAge();
        if (age < 500L) {
            this.id_1328 = Math.min(1.0F, (float)age / 500.0F);
        } else if (age > this.id_1324 - 500L) {
            long var3 = this.id_1324 - age;
            this.id_1328 = Math.max(0.0F, (float)var3 / 500.0F);
        } else {
            this.id_1328 = 1.0F;
        }
    }

    public void id_1334() {
        this.position = this.position3;
        this.position2 = this.position4;
        this.position3 = this.position3.add(this.vec);
        this.position4 = this.position4.add(this.vec2);
        this.vec = this.vec.multiply(0.98);
        this.vec2 = this.vec2.multiply(0.98);
    }

    public long getAge() {
        return System.currentTimeMillis() - this.lastTime;
    }
}
