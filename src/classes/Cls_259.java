package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.ByteBuffer;
import java.util.Objects;
import net.minecraft.class_3532;

public class Cls_259 {
    public static final Cls_259 id_4219 = new Cls_259(255, 255, 255, 1.0F);
    public static final Cls_259 id_5152 = new Cls_259(255, 255, 255, 1.0F);
    public static final Cls_259 id_1897 = new Cls_259(255, 255, 255, 1.0F);
    public static final Cls_259 id_5153 = new Cls_259(255, 255, 255, 1.0F);
    public static final Cls_259 id_5154 = new Cls_259(255, 255, 255, 1.0F);
    public static final Cls_259 id_0577 = new Cls_259(255, 255, 255, 1.0F);
    public static final Cls_259 id_5155 = new Cls_259(255, 255, 255, 1.0F);
    public static final Cls_259 id_5156 = new Cls_259(255, 255, 255, 1.0F);
    private transient float[] id_5157;
    private final int id_5158;
    private final int id_5159;
    private final int id_3131;
    private final int id_5160;
    private static final ByteBuffer id_5161 = ByteBuffer.allocateDirect(4);
    private static final int zz6ou2hvcx4z = 415406722;
    private static final int qhdeo77w = -1428568946;

    public Cls_259(int var1, int var2, int var3, float var4) {
        var1 = class_3532.method_15340(var1, 0, 255);
        var2 = class_3532.method_15340(var2, 0, 255);
        var3 = class_3532.method_15340(var3, 0, 255);
        var4 = class_3532.method_15363(var4, 0.0F, 255.0F);
        this.id_5158 = var1;
        this.id_5159 = var2;
        this.id_3131 = var3;
        this.id_5160 = (int)var4;
    }

    public Cls_259(int var1, int var2, int var3, int var4) {
        var1 = class_3532.method_15340(var1, 0, 255);
        var2 = class_3532.method_15340(var2, 0, 255);
        var3 = class_3532.method_15340(var3, 0, 255);
        var4 = class_3532.method_15340(var4, 0, 255);
        this.id_5158 = var1;
        this.id_5159 = var2;
        this.id_3131 = var3;
        this.id_5160 = var4;
    }

    public Cls_259(int var1, int var2, int var3) {
        this(var1, var2, var3, 255);
    }

    public Cls_259(Color var1) {
        this(var1.getRed(), var1.getGreen(), var1.getBlue(), var1.getAlpha());
    }

    public Cls_259(int var1) {
        this(Cls_424.id_5162(var1), Cls_424.id_5163(var1), Cls_424.id_5164(var1), Cls_424.id_5165(var1));
    }



    public Cls_259 id_5166(float var1) {
        var1 = class_3532.method_15363(var1, 0.0F, 1.0F);
        return new Cls_259(
            (int)(this.id_5158 + (255.0F - this.id_5158) * var1), (int)(this.id_5159 + (255.0F - this.id_5159) * var1), (int)(this.id_3131 + (255.0F - this.id_3131) * var1), this.id_5160
        );
    }

    public int id_2231() {
        int var1 = Math.round(this.id_0088(this.id_5160));
        int var2 = Math.round(this.id_0088(this.id_5158));
        int var3 = Math.round(this.id_0088(this.id_5159));
        int var4 = Math.round(this.id_0088(this.id_3131));
        return (var1 & 0xFF) << 24 | (var2 & 0xFF) << 16 | (var3 & 0xFF) << 8 | var4 & 0xFF;
    }

    private static CallSite g2t3ccs3wc(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ zz6ou2hvcx4z ^ var1.hashCode() ^ var5 + qhdeo77w + var8 * 163240261) + zz6ou2hvcx4z) ^ qhdeo77w
                );
            }

            String[] var9 = snz04y4eg6r2(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public int id_4873() {
        return this.id_5158;
    }

    public Cls_259 id_5167(int var1) {
        return new Cls_259(this.id_5158, this.id_5159, this.id_3131, var1);
    }

    public float id_5168() {
        return this.id_5169()[2];
    }

    public int id_5117() {
        return this.id_3131;
    }

    public boolean id_5170(Object var1) {
        if (this == var1) {
            return true;
        } else if (var1 != null && this.getClass() == var1.getClass()) {
            Cls_259 var2 = (Cls_259)var1;
            return Float.compare(this.id_5158, var2.id_5158) == 0
                && Float.compare(this.id_5159, var2.id_5159) == 0
                && Float.compare(this.id_3131, var2.id_3131) == 0
                && Float.compare(this.id_5160, var2.id_5160) == 0;
        } else {
            return false;
        }
    }

    public Cls_259 id_5171(Cls_259 var1, float var2) {
        var2 = Math.min(1.0F, Math.max(0.0F, var2));
        return new Cls_259(
            (int)id_1757.id_5172(this.id_4873(), var1.id_4873(), var2),
            (int)id_1757.id_5172(this.id_4102(), var1.id_4102(), var2),
            (int)id_1757.id_5172(this.id_5117(), var1.id_5117(), var2),
            (int)id_1757.id_5172(this.id_5121(), var1.id_5121(), var2)
        );
    }

    public float id_5173() {
        return this.id_5169()[0];
    }

    public int id_5121() {
        return this.id_5160;
    }

    public int id_2353() {
        return this.id_4873();
    }

    public int id_2354() {
        return this.id_5117();
    }

    public int id_2355() {
        return this.id_4102();
    }

    private float[] id_5169() {
        if (this.id_5157 == null) {
            this.id_5157 = this.id_5174();
        }

        return this.id_5157;
    }

    public int Cls_472() {
        return Objects.hash(this.id_5158, this.id_5159, this.id_3131, this.id_5160);
    }

    public static Cls_259 id_5175(float var0, float var1, float var2) {
        if (var1 == 0.0F) {
            int var11 = (int)(var2 * 255.0F + 0.5F);
            return new Cls_259(var11, var11, var11);
        }

        float var3 = (var0 - (float)Math.floor(var0)) * 6.0F;
        float var4 = var3 - (float)Math.floor(var3);
        float var5 = var2 * (1.0F - var1);
        float var6 = var2 * (1.0F - var1 * var4);
        float var7 = var2 * (1.0F - var1 * (1.0F - var4));
        float var8 = 0.0F;
        float var9 = 0.0F;
        float var10 = 0.0F;
        switch ((int)var3) {
            case 0:
                var8 = var2;
                var9 = var7;
                var10 = var5;
                break;
            case 1:
                var8 = var6;
                var9 = var2;
                var10 = var5;
                break;
            case 2:
                var8 = var5;
                var9 = var2;
                var10 = var7;
                break;
            case 3:
                var8 = var5;
                var9 = var6;
                var10 = var2;
                break;
            case 4:
                var8 = var7;
                var9 = var5;
                var10 = var2;
                break;
            case 5:
                var8 = var2;
                var9 = var5;
                var10 = var6;
        }

        return new Cls_259((int)(var8 * 255.0F), (int)(var9 * 255.0F), (int)(var10 * 255.0F));
    }

    public float id_5176() {
        return this.id_5169()[1];
    }

    private static String[] snz04y4eg6r2(String var0) {
        return var0.split("\u0005\u001f", -1);
    }

    public Cls_259 id_5177(float var1) {
        return new Cls_259(this.id_5158, this.id_5159, this.id_3131, (int)var1);
    }

    private float[] id_5174() {
        float var1 = this.id_5158 / 255.0F;
        float var2 = this.id_5159 / 255.0F;
        float var3 = this.id_3131 / 255.0F;
        float var4 = Math.max(var1, Math.max(var2, var3));
        float var5 = Math.min(var1, Math.min(var2, var3));
        float var6 = var4 - var5;
        float var7 = 0.0F;
        if (var6 != 0.0F) {
            if (var4 == var1) {
                var7 = (var2 - var3) / var6;
            } else if (var4 == var2) {
                var7 = (var3 - var1) / var6 + 2.0F;
            } else {
                var7 = (var1 - var2) / var6 + 4.0F;
            }

            var7 /= 6.0F;
            if (var7 < 0.0F) {
                var7++;
            }
        }

        float var8 = var4 == 0.0F ? 0.0F : var6 / var4;
        return new float[]{var7, var8, var4};
    }

    public int id_4102() {
        return this.id_5159;
    }

    public float id_0161(Cls_259 var1) {
        return Math.abs(this.id_5173() - var1.id_5173()) + Math.abs(this.id_5176() - var1.id_5176()) + Math.abs(this.id_5168() - var1.id_5168());
    }

    public Cls_259 id_5178(float var1) {
        var1 = class_3532.method_15363(var1, 0.0F, 1.0F);
        return new Cls_259((int)(this.id_5158 * (1.0F - var1)), (int)(this.id_5159 * (1.0F - var1)), (int)(this.id_3131 * (1.0F - var1)), this.id_5160);
    }

    public static Cls_259 id_5179(int var0) {
        int var1 = var0 >> 24 & 0xFF;
        int var2 = var0 >> 16 & 0xFF;
        int var3 = var0 >> 8 & 0xFF;
        int var4 = var0 & 0xFF;
        return new Cls_259(var2, var3, var4, var1);
    }

    public static Cls_259 id_0379(String var0) {
        String var1 = var0.startsWith("#") ? var0.substring(1) : var0;
        if (var1.length() != 6 && var1.length() != 8) {
            throw new IllegalArgumentException("Hex color must be in the format #RRGGBB or #RRGGBBAA");
        }

        int var2 = Integer.parseInt(var1.substring(0, 2), 16);
        int var3 = Integer.parseInt(var1.substring(2, 4), 16);
        int var4 = Integer.parseInt(var1.substring(4, 6), 16);
        int var5 = var1.length() == 8 ? Integer.parseInt(var1.substring(6, 8), 16) : 255;
        return new Cls_259(var2, var3, var4, var5);
    }

    public Cls_259 id_0724(float var1) {
        return this.id_5167((int)(this.id_5160 * var1));
    }

    private int id_0088(float var1) {
        return (int)Math.max(0.0F, Math.min(255.0F, var1));
    }

    public static Cls_259 id_5180(Cls_259 var0, Cls_259 var1, float var2) {
        float var3 = Math.max(0.0F, Math.min(1.0F, var2));
        int var4 = (int)(var0.id_4873() + (var1.id_4873() - var0.id_4873()) * var3);
        int var5 = (int)(var0.id_4102() + (var1.id_4102() - var0.id_4102()) * var3);
        int var6 = (int)(var0.id_5117() + (var1.id_5117() - var0.id_5117()) * var3);
        int var7 = (int)(var0.id_5121() + (var1.id_5121() - var0.id_5121()) * var3);
        return new Cls_259(var4, var5, var6, var7);
    }
}
