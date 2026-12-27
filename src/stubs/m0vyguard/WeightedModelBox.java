package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;

public class WeightedModelBox {
    public final float minX;
    public final float minY;
    public final float minZ;
    public final float maxX;
    public final float maxY;
    public final float maxZ;
    public final float weight;

    public WeightedModelBox(float minX, float minY, float minZ, float maxX, float maxY, float maxZ, float weight) {
        this.minX = minX;
        this.minY = minY;
        this.minZ = minZ;
        this.maxX = maxX;
        this.maxY = maxY;
        this.maxZ = maxZ;
        this.weight = weight;
    }

    public Vec3d createPosition() {
        return new Vec3d((minX + maxX) * 0.5, (minY + maxY) * 0.5, (minZ + maxZ) * 0.5);
    }
}
