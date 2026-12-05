package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.ByteBuffer;
import java.util.Objects;
import net.minecraft.class_3532;
import org.lwjgl.opengl.GL11;

public class Cls_349 {
    public static final Cls_349 Cls_121 = new Cls_349(0.0F, 0.0F, 0.0F);
    public static final Cls_349 id_2368 = new Cls_349(0.0F, 0.0F, 0.0F);
    public static final Cls_349 id_2768 = new Cls_349(0.0F, 0.0F, 0.0F);
    public static final Cls_349 id_6164 = new Cls_349(0.0F, 0.0F, 0.0F);
    public static final Cls_349 id_0247 = new Cls_349(0.0F, 0.0F, 0.0F);
    public static final Cls_349 id_2160 = new Cls_349(0.0F, 0.0F, 0.0F);
    private transient float[] id_6165;
    private final float id_6166;
    private final float id_4610;
    private final float id_3292;
    private final float id_6167;
    private static final ByteBuffer id_6168 = null;
    private static final int xirkm717v = 807729797;
    private static final int dq6g42h = 1637771073;

    public Cls_349(float var1, float var2, float var3) {
        this(var1, var2, var3, 255.0F);
    }

    public Cls_349(float var1, float var2, float var3, float var4) {
        var1 = class_3532.method_15363(var1, 0.0F, 255.0F);
        var2 = class_3532.method_15363(var2, 0.0F, 255.0F);
        var3 = class_3532.method_15363(var3, 0.0F, 255.0F);
        var4 = class_3532.method_15363(var4, 0.0F, 255.0F);
        this.id_6166 = var1;
        this.id_4610 = var2;
        this.id_3292 = var3;
        this.id_6167 = var4;
    }



    public float id_0326() {
        return this.id_6167;
    }

    private static CallSite nk26xvjopd7c10(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ xirkm717v ^ var1.hashCode()) + var5 + dq6g42h + var8 ^ xirkm717v, 24) + dq6g42h);
            }

            String[] var9 = b8re4a3u69(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public Cls_349 id_0249(float var1) {
        return new Cls_349(this.id_6166, this.id_4610, this.id_3292, var1);
    }

    public int Cls_623() {
        int var1 = Math.round(this.id_1724(this.id_6167));
        int var2 = Math.round(this.id_1724(this.id_6166));
        int var3 = Math.round(this.id_1724(this.id_4610));
        int var4 = Math.round(this.id_1724(this.id_3292));
        return (var1 & 0xFF) << 24 | (var2 & 0xFF) << 16 | (var3 & 0xFF) << 8 | var4 & 0xFF;
    }

    public float id_0349() {
        return this.id_6166;
    }

    public float id_0325() {
        return this.id_4610;
    }

    public float id_0352() {
        return this.id_3292;
    }

    private float id_1724(float var1) {
        return Math.max(0.0F, Math.min(255.0F, var1));
    }

    public String id_2385() {
        return String.format(
            "#%02x%02x%02x%02x", Math.round(this.id_1724(this.id_6166)), Math.round(this.id_1724(this.id_4610)), Math.round(this.id_1724(this.id_3292)), Math.round(this.id_1724(this.id_6167))
        );
    }

    public Cls_349 id_0248(Cls_349 var1, float var2) {
        var2 = Math.min(1.0F, Math.max(0.0F, var2));
        return new Cls_349(
            Cls_478.id_3554(this.id_0349(), var1.id_0349(), var2),
            Cls_478.id_3554(this.id_0325(), var1.id_0325(), var2),
            Cls_478.id_3554(this.id_0352(), var1.id_0352(), var2),
            Cls_478.id_3554(this.id_0326(), var1.id_0326(), var2)
        );
    }

    private float[] id_4787() {
        float var1 = this.id_6166 / 255.0F;
        float var2 = this.id_4610 / 255.0F;
        float var3 = this.id_3292 / 255.0F;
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

    public float id_2353() {
        return this.id_6169()[0];
    }

    public int id_6170() {
        return Objects.hash(this.id_6166, this.id_4610, this.id_3292, this.id_6167);
    }

    public boolean id_6171(Object var1) {
        if (this == var1) {
            return true;
        } else if (var1 != null && this.getClass() == var1.getClass()) {
            Cls_349 var2 = (Cls_349)var1;
            return Float.compare(this.id_6166, var2.id_6166) == 0
                && Float.compare(this.id_4610, var2.id_4610) == 0
                && Float.compare(this.id_3292, var2.id_3292) == 0
                && Float.compare(this.id_6167, var2.id_6167) == 0;
        } else {
            return false;
        }
    }

    public float id_2354() {
        return this.id_6169()[1];
    }

    public static Cls_349 id_2361(float var0, float var1) {
        id_6168.clear();
        GL11.glReadPixels((int)var0, (int)var1, 1, 1, 6408, 5121, id_6168);
        int var2 = id_6168.get(0) & 255;
        int var3 = id_6168.get(1) & 255;
        int var4 = id_6168.get(2) & 255;
        return new Cls_349(var2, var3, var4);
    }

    public float id_6172(Cls_349 var1) {
        return Math.abs(this.id_2353() - var1.id_2353()) + Math.abs(this.id_2354() - var1.id_2354()) + Math.abs(this.id_2355() - var1.id_2355());
    }

    private float[] id_6169() {
        if (this.id_6165 == null) {
            this.id_6165 = this.id_4787();
        }

        return this.id_6165;
    }

    public Cls_349 id_0251(float var1) {
        return this.id_0249(this.id_6167 * var1);
    }

    public static Cls_349 id_0686(float var0, float var1, float var2) {
        if (var1 == 0.0F) {
            int var11 = (int)(var2 * 255.0F + 0.5F);
            return new Cls_349(var11, var11, var11);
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

        return new Cls_349(var8 * 255.0F, var9 * 255.0F, var10 * 255.0F);
    }

    public float id_2355() {
        return this.id_6169()[2];
    }

    public static Cls_349 id_2386(String var0) {
        String var1 = var0.startsWith("#") ? var0.substring(1) : var0;
        if (var1.length() != 6 && var1.length() != 8) {
            throw new IllegalArgumentException("Hex color must be in the format #RRGGBB or #RRGGBBAA");
        }

        float var2 = Integer.parseInt(var1.substring(0, 2), 16);
        float var3 = Integer.parseInt(var1.substring(2, 4), 16);
        float var4 = Integer.parseInt(var1.substring(4, 6), 16);
        float var5 = var1.length() == 8 ? Integer.parseInt(var1.substring(6, 8), 16) : 255.0F;
        return new Cls_349(var2, var3, var4, var5);
    }

    public static Cls_349 id_1261(int var0) {
        float var1 = var0 >> 24 & 0xFF;
        float var2 = var0 >> 16 & 0xFF;
        float var3 = var0 >> 8 & 0xFF;
        float var4 = var0 & 0xFF;
        return new Cls_349(var2, var3, var4, var1);
    }

    private static String[] b8re4a3u69(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public String id_6173() {
        return String.format("RGBA(%.1f, %.1f, %.1f, %.1f)", this.id_6166, this.id_4610, this.id_3292, this.id_6167);
    }
}
