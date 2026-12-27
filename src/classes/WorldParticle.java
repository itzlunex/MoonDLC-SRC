package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class WorldParticle {
    public final ParticleTexture particleTexture;
    public final float id_7253;
    public final float id_9598;
    public final float Cls_358;
    public final float Cls_819;
    public final int id_3692;
    public final double y;
    public double x2;
    public double y2;
    public double z2;
    public double x22;
    public double y22;
    public double z22;
    public double id_9599;
    public double id_9600;
    public double id_4770;
    public float id_7254;
    public int id_7252;

    public WorldParticle(
        ParticleTexture particleTexture, double x, double y, double z, double var8, double var10, double var12, float var14, float var15, float var16, float var17, int var18
    ) {
        this.particleTexture = particleTexture;
        this.x2 = x;
        this.y2 = y;
        this.z2 = z;
        this.x22 = x;
        this.y22 = y;
        this.z22 = z;
        this.id_9599 = var8;
        this.id_9600 = var10;
        this.id_4770 = var12;
        this.id_7253 = var14;
        this.id_7254 = var15;
        this.id_9598 = var16;
        this.Cls_358 = var17;
        this.Cls_819 = (var17 / 6.2831855F + 1.0F) % 1.0F;
        this.id_3692 = var18;
        this.y = y;
    }

    private static double clamp(double var0, double var2, double var4) {
        return Math.max(var2, Math.min(var4, var0));
    }

    public float id_7250() {
        float var1 = Math.min(1.0F, (float)this.id_7252 / Math.min(8, this.id_3692));
        float var2 = Math.min(1.0F, (float)(this.id_3692 - this.id_7252) / Math.min(18, this.id_3692));
        float var3 = 0.84F
            + 0.16F
                * MathHelper.sin(this.id_7252 * 0.18F + this.Cls_358);
        return Math.max(0.0F, var1 * var2 * var3);
    }

    public boolean id_7240(
        World world,
        Entity entity,
        double x3,
        double y3,
        double z3,
        double var9,
        double speed,
        double var13,
        double gravity,
        double airResistance,
        double rotationSpeed,
        boolean blockCollision,
        double bounciness,
        double surfaceFriction
    ) {
        this.x22 = this.x2;
        this.y22 = this.y2;
        this.z22 = this.z2;
        this.id_7252++;
        double var26 = speed * 0.035;
        this.id_9599 = this.id_9599 + Math.sin(this.id_7252 * 0.11 + this.Cls_358) * var26;
        this.id_4770 = this.id_4770 + Math.cos(this.id_7252 * 0.09 + this.Cls_358 * 1.31) * var26;
        double var28 = this.y + Math.sin(this.id_7252 * 0.035 + this.Cls_358) * 1.25;
        this.id_9600 = this.id_9600 + (var28 - this.y2) * 0.014;
        this.id_9600 = this.id_9600 + Math.sin(this.id_7252 * 0.07 + this.Cls_358 * 0.67) * var26 * 0.22;
        this.id_9600 -= gravity;
        this.id_9599 = clamp(this.id_9599, -var13, var13);
        this.id_9600 = clamp(this.id_9600, -var13, var13);
        this.id_4770 = clamp(this.id_4770, -var13, var13);
        double x2 = this.x2 + this.id_9599;
        double y2 = this.y2 + this.id_9600;
        double z2 = this.z2 + this.id_4770;
        if (blockCollision) {
            BlockHitResult blockHitResult = world.raycast(
                new RaycastContext(
                    new Vec3d(this.x2, this.y2, this.z2), new Vec3d(x2, y2, z2), ShapeType.COLLIDER, FluidHandling.NONE, entity
                )
            );
            if (blockHitResult.getType() == Type.BLOCK) {
                Vec3d pos = blockHitResult.getPos();
                Vec3i vector = blockHitResult.getSide().getVector();
                double x = vector.getX();
                double y = vector.getY();
                double z = vector.getZ();
                double var45 = this.id_9599 * x + this.id_9600 * y + this.id_4770 * z;
                if (var45 < 0.0) {
                    double var47 = this.id_9599 - var45 * x;
                    double var49 = this.id_9600 - var45 * y;
                    double var51 = this.id_4770 - var45 * z;
                    this.x2 = pos.x + x * 0.012;
                    this.y2 = pos.y + y * 0.012;
                    this.z2 = pos.z + z * 0.012;
                    this.id_9599 = var47 * surfaceFriction - var45 * bounciness * x;
                    this.id_9600 = var49 * surfaceFriction - var45 * bounciness * y;
                    this.id_4770 = var51 * surfaceFriction - var45 * bounciness * z;
                } else {
                    this.x2 = x2;
                    this.y2 = y2;
                    this.z2 = z2;
                }
            } else {
                this.x2 = x2;
                this.y2 = y2;
                this.z2 = z2;
            }
        } else {
            this.x2 = x2;
            this.y2 = y2;
            this.z2 = z2;
        }

        this.id_9599 *= airResistance;
        this.id_9600 *= airResistance;
        this.id_4770 *= airResistance;
        this.id_7254 = (float)(this.id_7254 + this.id_9598 * rotationSpeed * 0.02500000037252903);
        double var53 = this.x2 - x3;
        double var54 = this.y2 - y3;
        double var40 = this.z2 - z3;
        double var42 = var53 * var53 + var54 * var54 + var40 * var40;
        return this.id_7252 >= this.id_3692 || var42 > var9 || this.y2 < world.getBottomY() - 2.0;
    }
}
