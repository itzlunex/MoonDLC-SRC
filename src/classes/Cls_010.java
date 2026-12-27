package us.m0vy.moondlc.m0vyguard;

import java.util.SplittableRandom;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;

public final class Cls_010 implements Cls_288 {
    private final SplittableRandom id_0382 = new SplittableRandom();
    private final Cls_638 Cls_723 = new Cls_638(Cls_440.id_0383);
    private boolean id_0384;
    private float id_0385;
    private float id_0386;
    private float id_0387;
    private float id_0388;
    private float id_0389;
    private float id_0390;
    private float id_0391;
    private float id_0392;
    private int id_0393;
    private final Cls_770 Cls_484 = new Cls_770();

    @Override
    public void Cls_787(LivingEntity var1) {
        id_0398(this);
    }

    public Cls_772 id_0399(Cls_772 var1, Cls_772 var2) {
        return this.Cls_484.id_0400(var1, var2);
    }

    @Override
    public void id_0401() {
        this.id_0384 = false;
        this.id_0385 = 0.0F;
        this.id_0386 = 0.0F;
        this.id_0387 = 0.0F;
        this.id_0388 = 0.0F;
        this.id_0389 = 0.0F;
        this.id_0390 = 0.0F;
        this.id_0391 = 0.0F;
        this.id_0392 = 0.0F;
        this.id_0393 = 0;
        id_0402(this.Cls_723);
        this.Cls_484.id_0403();
    }

    @Override
    public Cls_772 Cls_830(Cls_772 var1, Cls_772 var2, LivingEntity var3, boolean var4, boolean var5) {
        if (var1 != null && var2 != null && var3 != null && mc.player != null) {
            boolean var6 = var4 || !var5;
            this.Cls_723.id_0404();
            double var7 = var3.getX() - mc.player.getX();
            double var9 = var3.getZ() - mc.player.getZ();
            double var11 = var7 * var7 + var9 * var9;
            float var13 = this.id_0405(var1, var2, var11, var6);
            var13 = id_0406.id_0407(var1.id_0036(), var13);
            float var14 = MathHelper.clamp(var2.id_0029(), -90.0F, 90.0F);
            float var15 = var13 - var1.id_0036();
            float var16 = var14 - var1.id_0029();
            float var17 = (float)Math.hypot(var15, var16);
            if (var6) {
                this.id_0392 = 0.0F;
                this.id_0393 = 0;
            } else if (var17 > 25.0F && this.id_0393 <= 0 && this.id_0382.nextDouble() < 0.18) {
                this.id_0392 = (float)(this.id_0382.nextDouble() * 2.5 - 1.25);
                this.id_0393 = this.id_0382.nextInt(4, 10);
            } else if (this.id_0393 > 0) {
                this.id_0393--;
                this.id_0392 *= 0.65F;
            } else {
                this.id_0392 = 0.0F;
            }

            float var18 = var6 ? 0.0F : this.id_0408(var17, var11, var4, var5);
            this.id_0409(var18);
            this.id_0410(var3, var13 + this.id_0392, var14, var18);
            float var19 = this.Cls_723.id_0411(var17, var6);
            float var20 = this.Cls_723.id_0412(Cls_325.id_0413) * 0.07F;
            float var21 = this.Cls_723.id_0412(Cls_325.id_0414) * 0.055F;
            float var22 = this.Cls_723.id_0415(Cls_325.id_0413, var6);
            float var23 = this.Cls_723.id_0415(Cls_325.id_0414, var6);
            float var24 = this.id_0416(this.id_0390 - var1.id_0036(), 20.0F, 54.0F, 42.0F, var19, var20, var22, var6, var5);
            float var25 = this.id_0416(this.id_0391 - var1.id_0029(), 14.0F, 42.0F, 28.0F, var19, var21, var23, var6, var5);
            if (!var6) {
                var25 += this.Cls_723.Cls_461(var24);
            }

            float var26 = var1.id_0036() + var24;
            float var27 = MathHelper.clamp(var1.id_0029() + var25, -90.0F, 90.0F);
            return new Cls_772(var26, var27);
        } else {
            return var1 != null ? var1 : var2;
        }
    }

    private float id_0408(float var1, double var2, boolean var4, boolean var5) {
        if (!(var2 < 0.1599999964237213) && (var4 || var5)) {
            float var6 = 1.0F - MathHelper.clamp(var1 / 14.0F, 0.0F, 1.0F);
            return var6 * var6 * (var4 ? 0.35F : 0.65F);
        } else {
            return 0.0F;
        }
    }

    @Override
    public float id_0417() {
        return 14.0F;
    }

    @Override
    public float id_0418() {
        return 22.0F;
    }

    private void id_0410(LivingEntity var1, float var2, float var3, float var4) {
        if (!id_0419()) {
            Cls_834.id_0022();
        }

        if (var4 <= 1.0E-5F) {
            this.id_0390 = var2;
            this.id_0391 = var3;
        } else {
            float var5 = var2 + this.id_0386 * var4;
            float var6 = MathHelper.clamp(
                var3 + this.id_0387 * var4,
                -90.0F,
                90.0F
            );
            if (id_0421(this, var1, var5, var6)) {
                this.id_0390 = var5;
                this.id_0391 = var6;
            } else {
                this.id_0386 = this.id_0386 * 0.5F;
                this.id_0387 = this.id_0387 * 0.5F;
                var5 = var2 + this.id_0386 * var4;
                var6 = MathHelper.clamp(
                    var3 + this.id_0387 * var4, -90.0F, 90.0F
                );
                if (this.id_0423(var1, var5, var6)) {
                    this.id_0390 = var5;
                    this.id_0391 = var6;
                } else {
                    this.id_0386 = 0.0F;
                    this.id_0387 = 0.0F;
                    this.id_0388 = 0.0F;
                    this.id_0389 = 0.0F;
                    this.id_0390 = var2;
                    this.id_0391 = var3;
                }
            }
        }
    }

    private float id_0405(Cls_772 var1, Cls_772 var2, double var3, boolean var5) {
        if (var5) {
            this.id_0385 = var2.id_0036();
            this.id_0384 = true;
            return this.id_0385;
        } else if (var3 >= 0.1599999964237213) {
            this.id_0385 = var2.id_0036();
            this.id_0384 = true;
            return this.id_0385;
        } else {
            return this.id_0384 ? this.id_0385 : var1.id_0036();
        }
    }

    private float Cls_174() {
        return (float)(this.id_0382.nextDouble() * 2.0 - 1.0);
    }

    private float id_0416(float var1, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8, boolean var9) {
        float var10 = Math.abs(var1);
        if (var10 <= 1.0E-5F) {
            return 0.0F;
        }

        float var11 = MathHelper.clamp(var10 / var4, 0.0F, 1.0F);
        float var12 = var11 * var11 * (3.0F - 2.0F * var11);
        float var13 = Math.min(var10, var2 + (var3 - var2) * var12);
        float var14;
        if (!var8 && var9) {
            float var15 = 0.78F + (float)this.id_0382.nextDouble() * 0.22000003F;
            var14 = MathHelper.clamp(var15 * var5 * var7 + var6, 0.65F, 1.08F);
        } else {
            var14 = MathHelper.clamp(var7 + var6 * 0.18F, 0.92F, 1.15F);
        }

        float var17;
        if (!var8 && var9) {
            var17 = Math.min(var10, Math.min(var3, var13 * var14));
        } else {
            float var16 = Math.max(var13 * var14, var10 * 0.93F);
            var17 = Math.min(var10, Math.min(var3, var16));
        }

        return Math.copySign(var17, var1);
    }

    private void id_0409(float var1) {
        if (var1 <= 1.0E-5F) {
            this.id_0386 *= 0.5F;
            this.id_0387 *= 0.5F;
            this.id_0388 = 0.0F;
            this.id_0389 = 0.0F;
        } else {
            float var2 = this.Cls_174() * (0.22F + var1 * 0.22F);
            float var3 = this.Cls_174() * (0.15F + var1 * 0.15F);
            this.id_0388 = MathHelper.clamp(this.id_0388 * 0.68F + var2, -0.65F, 0.65F);
            this.id_0389 = MathHelper.clamp(this.id_0389 * 0.68F + var3, -0.45F, 0.45F);
            this.id_0386 = MathHelper.clamp(this.id_0386 + this.id_0388, -4.1F, 4.1F);
            this.id_0387 = MathHelper.clamp(this.id_0387 + this.id_0389, -2.85F, 2.85F);
        }
    }

    private static void id_0402(Cls_638 var0) {
        var0.id_0426();
    }

    private static boolean id_0419() {
        return Cls_834.id_0021();
    }

    private static boolean id_0421(Cls_010 var0, LivingEntity var1, float var2, float var3) {
        return var0.id_0423(var1, var2, var3);
    }

    private static String[] cqhj5nd8u(String var0) {
        return var0.split("\b\u0019", -1);
    }

    private static void id_0398(Cls_010 var0) {
        var0.id_0401();
    }

    private boolean id_0423(LivingEntity var1, float var2, float var3) {
        Box var4 = var1.getBoundingBox();
        double var5 = Math.min(0.0125, Math.max(0.0, var4.getLengthX() * 0.25));
        double var7 = Math.min(0.0125, Math.max(0.0, var4.getLengthY() * 0.25));
        double var9 = Math.min(0.0125, Math.max(0.0, var4.getLengthZ() * 0.25));
        Box var11 = new Box(
            var4.minX + var5, var4.minY + var7, var4.minZ + var9, var4.maxX - var5, var4.maxY - var7, var4.maxZ - var9
        );
        Vec3d var12 = mc.player.getEyePos();
        if (var11.contains(var12)) {
            return true;
        }

        float var13 = var3 * 0.017453292F;
        float var14 = -var2 * 0.017453292F;
        float var15 = MathHelper.cos(var13);
        Vec3d var16 = new Vec3d(MathHelper.sin(var14) * var15, -MathHelper.sin(var13), MathHelper.cos(var14) * var15);
        double var17 = var12.distanceTo(var11.getCenter()) + Math.max(var11.getLengthX(), Math.max(var11.getLengthY(), var11.getLengthZ())) + 1.0;
        return var11.raycast(var12, var12.add(var16.multiply(var17))).isPresent();
    }
}
