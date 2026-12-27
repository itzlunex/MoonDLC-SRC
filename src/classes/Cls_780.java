package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.client.util.math.MatrixStack;

public final class Cls_780 {
    private final BlockPos id_10399;
    private final Color Cls_228;
    private final int id_11211;
    private final Color id_11212;
    private final Cls_352 Cls_447;
    private final Cls_489 id_11213;
    public final long id_1912;

    public Cls_780(BlockPos pos, Color lineColor, int lineWidth, Color fillColor, Cls_352 animationMode, Cls_489 renderMode, long effectDuration) {
        this.id_10399 = pos;
        this.Cls_228 = lineColor;
        this.id_11211 = lineWidth;
        this.id_11212 = fillColor;
        this.Cls_447 = animationMode;
        this.id_11213 = renderMode;
        this.id_1912 = effectDuration;
    }

    public BlockPos pos() {
        return this.id_10399;
    }

    public int lineWidth() {
        return this.id_11211;
    }

    private static Color injectAlpha(Color var0, int var1) {
        return new Color(var0.getRed(), var0.getGreen(), var0.getBlue(), Math.max(0, Math.min(255, var1)));
    }

    public void renderWithTime(Long var1, MatrixStack var2) {
        float var3 = (float)var1.longValue();
        float var4 = (float)this.id_1912;
        switch (this.Cls_447) {
            case id_6230:
                Box var17 = new Box(
                    this.id_10399.getX(),
                    this.id_10399.getY(),
                    this.id_10399.getZ(),
                    this.id_10399.getX() + 1,
                    this.id_10399.getY() + 1,
                    this.id_10399.getZ() + 1
                );
                renderBox(var3, var4, var2, var17, this.id_11213, this.Cls_228, this.id_11211, this.id_11212);
                break;
            case id_6231:
                float var16 = var3 / var4;
                float var23 = var16 * 0.3F;
                Box var29 = new Box(
                    this.id_10399.getX(),
                    this.id_10399.getY() + var23,
                    this.id_10399.getZ(),
                    this.id_10399.getX() + 1,
                    this.id_10399.getY() + 1 + var23,
                    this.id_10399.getZ() + 1
                );
                queueBox(
                    var29,
                    this.id_11213,
                    injectAlpha(this.Cls_228, (int)(this.Cls_228.getAlpha() * (1.0F - var16))),
                    this.id_11211,
                    injectAlpha(this.id_11212, (int)(this.id_11212.getAlpha() * (1.0F - var16)))
                );
                break;
            case id_6232:
                float var15 = var3 / var4;
                float var22 = 1.0F - var15;
                Box var28 = new Box(
                    this.id_10399.getX(),
                    this.id_10399.getY(),
                    this.id_10399.getZ(),
                    this.id_10399.getX() + 1,
                    this.id_10399.getY() + 1,
                    this.id_10399.getZ() + 1
                );
                double var31 = (1.0 - var22) * 0.5;
                Box var38 = new Box(
                    var28.minX + var31,
                    var28.minY + var31,
                    var28.minZ + var31,
                    var28.maxX - var31,
                    var28.maxY - var31,
                    var28.maxZ - var31
                );
                queueBox(var38, this.id_11213, this.Cls_228, this.id_11211, injectAlpha(this.id_11212, (int)(this.id_11212.getAlpha() * var22)));
                break;
            case id_5098:
                queueBox(new Box(this.id_10399), this.id_11213, this.Cls_228, this.id_11211, this.id_11212);
                break;
            case id_6233:
                float var21 = var4 / 3.0F;
                float var14;
                if (var3 > var21) {
                    var14 = 1.0F - (var3 - var21) / (var4 - var21);
                } else {
                    var14 = var3 / var21;
                }

                double var27 = (1.0 - var14) * 0.5;
                Box var35 = new Box(
                    this.id_10399.getX(),
                    this.id_10399.getY(),
                    this.id_10399.getZ(),
                    this.id_10399.getX() + 1,
                    this.id_10399.getY() + 1,
                    this.id_10399.getZ() + 1
                );
                Box var37 = new Box(
                    var35.minX + var27,
                    var35.minY + var27,
                    var35.minZ + var27,
                    var35.maxX - var27,
                    var35.maxY - var27,
                    var35.maxZ - var27
                );
                queueBox(var37, this.id_11213, this.Cls_228, this.id_11211, injectAlpha(this.id_11212, (int)(this.id_11212.getAlpha() * var14)));
                break;
            case id_6234:
                float var13 = var3 / var4;
                float var20 = var13;
                double var26 = (1.0 - var20) * 0.5;
                Box var34 = new Box(
                    this.id_10399.getX(),
                    this.id_10399.getY(),
                    this.id_10399.getZ(),
                    this.id_10399.getX() + 1,
                    this.id_10399.getY() + 1,
                    this.id_10399.getZ() + 1
                );
                Box var36 = new Box(
                    var34.minX + var26,
                    var34.minY + var26,
                    var34.minZ + var26,
                    var34.maxX - var26,
                    var34.maxY - var26,
                    var34.maxZ - var26
                );
                queueBox(var36, this.id_11213, this.Cls_228, this.id_11211, injectAlpha(this.id_11212, (int)(this.id_11212.getAlpha() * (1.0F - var13))));
                break;
            case id_6235:
                float var12 = var3 / var4;
                float var19 = var12;
                double var25 = (1.0 - var19) * 0.5;
                Box var33 = new Box(
                    this.id_10399.getX(),
                    this.id_10399.getY(),
                    this.id_10399.getZ(),
                    this.id_10399.getX() + 1,
                    this.id_10399.getY() + 1,
                    this.id_10399.getZ() + 1
                );
                Box var10 = new Box(
                    var33.minX + var25,
                    var33.minY + var25,
                    var33.minZ + var25,
                    var33.maxX - var25,
                    var33.maxY - var25,
                    var33.maxZ - var25
                );
                queueBox(var10, this.id_11213, this.Cls_228, this.id_11211, injectAlpha(this.id_11212, (int)(this.id_11212.getAlpha() * var19)));
                break;
            case id_3974:
                float var11 = var4 * 0.4F;
                float var18;
                if (var3 < var11) {
                    var18 = 0.0F;
                } else {
                    var18 = (var3 - var11) / (var4 - var11) * 0.5F;
                }

                Box var24 = new Box(
                    this.id_10399.getX(),
                    this.id_10399.getY(),
                    this.id_10399.getZ(),
                    this.id_10399.getX() + 1,
                    this.id_10399.getY() + 1,
                    this.id_10399.getZ() + 1
                );
                Box var30 = new Box(
                    var24.minX - var18,
                    var24.minY - var18,
                    var24.minZ - var18,
                    var24.maxX + var18,
                    var24.maxY + var18,
                    var24.maxZ + var18
                );
                float var32 = Math.max(0.0F, 1.0F - var3 / var4);
                queueBox(var30, this.id_11213, this.Cls_228, this.id_11211, injectAlpha(this.id_11212, (int)(this.id_11212.getAlpha() * var32)));
                break;
            case id_6236:
                float var5 = var4 * 0.4F;
                float var6;
                if (var3 < var5) {
                    var6 = (1.0F - var3 / var5) * 0.25F;
                } else {
                    var6 = 0.0F;
                }

                Box var7 = new Box(
                    this.id_10399.getX(),
                    this.id_10399.getY(),
                    this.id_10399.getZ(),
                    this.id_10399.getX() + 1,
                    this.id_10399.getY() + 1,
                    this.id_10399.getZ() + 1
                );
                Box var8 = new Box(
                    var7.minX - var6,
                    var7.minY - var6,
                    var7.minZ - var6,
                    var7.maxX + var6,
                    var7.maxY + var6,
                    var7.maxZ + var6
                );
                float var9 = Math.max(0.0F, 1.0F - var3 / var4);
                queueBox(var8, this.id_11213, this.Cls_228, this.id_11211, injectAlpha(this.id_11212, (int)(this.id_11212.getAlpha() * var9)));
        }
    }

    public Cls_352 animationMode() {
        return this.Cls_447;
    }

    public long effectDuration() {
        return this.id_1912;
    }

    public Color lineColor() {
        return this.Cls_228;
    }

    private static void renderBox(float var0, float var1, MatrixStack var2, Box var3, Cls_489 var4, Color var5, int var6, Color var7) {
        float var8 = Math.max(0.0F, 1.0F - var0 / var1);
        queueBox(var3, var4, injectAlpha(var5, (int)(var5.getAlpha() * var8)), var6, injectAlpha(var7, (int)(var7.getAlpha() * var8)));
    }

    private static String[] xthmnxlnz(String var0) {
        return var0.split("\u0004\u001d", -1);
    }

    private static void queueBox(Box var0, Cls_489 var1, Color var2, int var3, Color var4) {
        if (var1 == Cls_489.id_8177 || var1 == Cls_489.id_8334) {
            Cls_058.id_1199
                .id_10178(
                    (float)var0.minX,
                    (float)var0.minY,
                    (float)var0.minZ,
                    (float)var0.maxX,
                    (float)var0.maxY,
                    (float)var0.maxZ,
                    1.0F,
                    var4,
                    Cls_274.id_5374,
                    0.0F
                );
        }

        if (var1 == Cls_489.id_8177 || var1 == Cls_489.id_8335) {
            Cls_058.id_1199
                .id_10178(
                    (float)var0.minX,
                    (float)var0.minY,
                    (float)var0.minZ,
                    (float)var0.maxX,
                    (float)var0.maxY,
                    (float)var0.maxZ,
                    var3,
                    var2,
                    Cls_274.id_4411,
                    0.0F
                );
        }
    }

    public Color fillColor() {
        return this.id_11212;
    }

    public Cls_489 renderMode() {
        return this.id_11213;
    }
}
