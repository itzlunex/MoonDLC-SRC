package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_4587;

public final class Cls_780 {
    private final class_2338 id_10399;
    private final Color Cls_228;
    private final int id_11211;
    private final Color id_11212;
    private final Cls_352 Cls_447;
    private final Cls_489 id_11213;
    public final long id_1912;
    private static final int ejpdxg8nfl2 = 1979024393;
    private static final int y49hlwrkox = 502022397;

    public Cls_780(class_2338 pos, Color lineColor, int lineWidth, Color fillColor, Cls_352 animationMode, Cls_489 renderMode, long effectDuration) {
        this.id_10399 = pos;
        this.Cls_228 = lineColor;
        this.id_11211 = lineWidth;
        this.id_11212 = fillColor;
        this.Cls_447 = animationMode;
        this.id_11213 = renderMode;
        this.id_1912 = effectDuration;
    }



    public class_2338 pos() {
        return this.id_10399;
    }

    public int lineWidth() {
        return this.id_11211;
    }

    private static Color injectAlpha(Color var0, int var1) {
        return new Color(var0.getRed(), var0.getGreen(), var0.getBlue(), Math.max(0, Math.min(255, var1)));
    }

    public void renderWithTime(Long var1, class_4587 var2) {
        float var3 = (float)var1.longValue();
        float var4 = (float)this.id_1912;
        switch (this.Cls_447) {
            case id_6230:
                class_238 var17 = new class_238(
                    this.id_10399.method_10263(),
                    this.id_10399.method_10264(),
                    this.id_10399.method_10260(),
                    this.id_10399.method_10263() + 1,
                    this.id_10399.method_10264() + 1,
                    this.id_10399.method_10260() + 1
                );
                renderBox(var3, var4, var2, var17, this.id_11213, this.Cls_228, this.id_11211, this.id_11212);
                break;
            case id_6231:
                float var16 = var3 / var4;
                float var23 = var16 * 0.3F;
                class_238 var29 = new class_238(
                    this.id_10399.method_10263(),
                    this.id_10399.method_10264() + var23,
                    this.id_10399.method_10260(),
                    this.id_10399.method_10263() + 1,
                    this.id_10399.method_10264() + 1 + var23,
                    this.id_10399.method_10260() + 1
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
                class_238 var28 = new class_238(
                    this.id_10399.method_10263(),
                    this.id_10399.method_10264(),
                    this.id_10399.method_10260(),
                    this.id_10399.method_10263() + 1,
                    this.id_10399.method_10264() + 1,
                    this.id_10399.method_10260() + 1
                );
                double var31 = (1.0 - var22) * 0.5;
                class_238 var38 = new class_238(
                    var28.field_1323 + var31,
                    var28.field_1322 + var31,
                    var28.field_1321 + var31,
                    var28.field_1320 - var31,
                    var28.field_1325 - var31,
                    var28.field_1324 - var31
                );
                queueBox(var38, this.id_11213, this.Cls_228, this.id_11211, injectAlpha(this.id_11212, (int)(this.id_11212.getAlpha() * var22)));
                break;
            case id_5098:
                queueBox(new class_238(this.id_10399), this.id_11213, this.Cls_228, this.id_11211, this.id_11212);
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
                class_238 var35 = new class_238(
                    this.id_10399.method_10263(),
                    this.id_10399.method_10264(),
                    this.id_10399.method_10260(),
                    this.id_10399.method_10263() + 1,
                    this.id_10399.method_10264() + 1,
                    this.id_10399.method_10260() + 1
                );
                class_238 var37 = new class_238(
                    var35.field_1323 + var27,
                    var35.field_1322 + var27,
                    var35.field_1321 + var27,
                    var35.field_1320 - var27,
                    var35.field_1325 - var27,
                    var35.field_1324 - var27
                );
                queueBox(var37, this.id_11213, this.Cls_228, this.id_11211, injectAlpha(this.id_11212, (int)(this.id_11212.getAlpha() * var14)));
                break;
            case id_6234:
                float var13 = var3 / var4;
                float var20 = var13;
                double var26 = (1.0 - var20) * 0.5;
                class_238 var34 = new class_238(
                    this.id_10399.method_10263(),
                    this.id_10399.method_10264(),
                    this.id_10399.method_10260(),
                    this.id_10399.method_10263() + 1,
                    this.id_10399.method_10264() + 1,
                    this.id_10399.method_10260() + 1
                );
                class_238 var36 = new class_238(
                    var34.field_1323 + var26,
                    var34.field_1322 + var26,
                    var34.field_1321 + var26,
                    var34.field_1320 - var26,
                    var34.field_1325 - var26,
                    var34.field_1324 - var26
                );
                queueBox(var36, this.id_11213, this.Cls_228, this.id_11211, injectAlpha(this.id_11212, (int)(this.id_11212.getAlpha() * (1.0F - var13))));
                break;
            case id_6235:
                float var12 = var3 / var4;
                float var19 = var12;
                double var25 = (1.0 - var19) * 0.5;
                class_238 var33 = new class_238(
                    this.id_10399.method_10263(),
                    this.id_10399.method_10264(),
                    this.id_10399.method_10260(),
                    this.id_10399.method_10263() + 1,
                    this.id_10399.method_10264() + 1,
                    this.id_10399.method_10260() + 1
                );
                class_238 var10 = new class_238(
                    var33.field_1323 + var25,
                    var33.field_1322 + var25,
                    var33.field_1321 + var25,
                    var33.field_1320 - var25,
                    var33.field_1325 - var25,
                    var33.field_1324 - var25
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

                class_238 var24 = new class_238(
                    this.id_10399.method_10263(),
                    this.id_10399.method_10264(),
                    this.id_10399.method_10260(),
                    this.id_10399.method_10263() + 1,
                    this.id_10399.method_10264() + 1,
                    this.id_10399.method_10260() + 1
                );
                class_238 var30 = new class_238(
                    var24.field_1323 - var18,
                    var24.field_1322 - var18,
                    var24.field_1321 - var18,
                    var24.field_1320 + var18,
                    var24.field_1325 + var18,
                    var24.field_1324 + var18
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

                class_238 var7 = new class_238(
                    this.id_10399.method_10263(),
                    this.id_10399.method_10264(),
                    this.id_10399.method_10260(),
                    this.id_10399.method_10263() + 1,
                    this.id_10399.method_10264() + 1,
                    this.id_10399.method_10260() + 1
                );
                class_238 var8 = new class_238(
                    var7.field_1323 - var6,
                    var7.field_1322 - var6,
                    var7.field_1321 - var6,
                    var7.field_1320 + var6,
                    var7.field_1325 + var6,
                    var7.field_1324 + var6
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

    private static CallSite tn7rmhnqlm(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ ejpdxg8nfl2 ^ var1.hashCode() ^ var5 + y49hlwrkox ^ var8 * -1515800635 ^ ejpdxg8nfl2, 14)
                        ^ y49hlwrkox
                );
            }

            String[] var9 = xthmnxlnz(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static void renderBox(float var0, float var1, class_4587 var2, class_238 var3, Cls_489 var4, Color var5, int var6, Color var7) {
        float var8 = Math.max(0.0F, 1.0F - var0 / var1);
        queueBox(var3, var4, injectAlpha(var5, (int)(var5.getAlpha() * var8)), var6, injectAlpha(var7, (int)(var7.getAlpha() * var8)));
    }

    private static String[] xthmnxlnz(String var0) {
        return var0.split("\u0004\u001d", -1);
    }

    private static void queueBox(class_238 var0, Cls_489 var1, Color var2, int var3, Color var4) {
        if (var1 == Cls_489.id_8177 || var1 == Cls_489.id_8334) {
            Cls_058.id_1199
                .id_10178(
                    (float)var0.field_1323,
                    (float)var0.field_1322,
                    (float)var0.field_1321,
                    (float)var0.field_1320,
                    (float)var0.field_1325,
                    (float)var0.field_1324,
                    1.0F,
                    var4,
                    Cls_274.id_5374,
                    0.0F
                );
        }

        if (var1 == Cls_489.id_8177 || var1 == Cls_489.id_8335) {
            Cls_058.id_1199
                .id_10178(
                    (float)var0.field_1323,
                    (float)var0.field_1322,
                    (float)var0.field_1321,
                    (float)var0.field_1320,
                    (float)var0.field_1325,
                    (float)var0.field_1324,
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
