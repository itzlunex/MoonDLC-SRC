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

public class Cls_574 {
    public static Cls_574 id_2298 = new Cls_574(255.0F, 255.0F, 255.0F, 255.0F);
    public static Cls_574 id_0755 = new Cls_574(0.0F, 0.0F, 0.0F, 0.0F);
    public static Cls_574 id_9193 = new Cls_574(0.0F, 0.0F, 0.0F, 255.0F);
    public static Cls_574 Cls_828 = new Cls_574(128.0F, 128.0F, 128.0F, 255.0F);
    public static Cls_574 id_8321 = new Cls_574(255.0F, 0.0F, 0.0F, 255.0F);
    public static Cls_574 Cls_649 = new Cls_574(0.0F, 255.0F, 0.0F, 255.0F);
    private transient float[] id_9194;
    private final float id_8345;
    private final float id_9195;
    private final float id_5101;
    private final float id_7999;
    private static ByteBuffer id_2360;
    private static final int qpz678ub = -793557865;
    private static final int dlt0t8gz08ns = 82763719;

    public Cls_574(float var1, float var2, float var3) {
        this(var1, var2, var3, 255.0F);
    }

    public Cls_574(float var1, float var2, float var3, float var4) {
        var1 = class_3532.method_15363(var1, 0.0F, 255.0F);
        var2 = class_3532.method_15363(var2, 0.0F, 255.0F);
        var3 = class_3532.method_15363(var3, 0.0F, 255.0F);
        var4 = class_3532.method_15363(var4, 0.0F, 255.0F);
        this.id_8345 = var1;
        this.id_9195 = var2;
        this.id_5101 = var3;
        this.id_7999 = var4;
    }



    public String id_4675() {
        return String.format("RGBA(%.1f, %.1f, %.1f, %.1f)", this.id_8345, this.id_9195, this.id_5101, this.id_7999);
    }

    public float id_9196() {
        return this.id_9195;
    }

    public Cls_574 id_2315(float var1) {
        return new Cls_574(this.id_8345, this.id_9195, this.id_5101, var1);
    }

    public boolean id_2075(Object var1) {
        if (this == var1) {
            return true;
        } else if (var1 != null && this.getClass() == var1.getClass()) {
            Cls_574 var2 = (Cls_574)var1;
            return Float.compare(this.id_8345, var2.id_8345) == 0
                && Float.compare(this.id_9195, var2.id_9195) == 0
                && Float.compare(this.id_5101, var2.id_5101) == 0
                && Float.compare(this.id_7999, var2.id_7999) == 0;
        } else {
            return false;
        }
    }

    public Cls_574 id_5407(float var1) {
        return this.id_2315(this.id_7999 * var1);
    }

    public static Cls_574 id_4423(float var0, float var1) {
        id_2360.clear();
        GL11.glReadPixels((int)var0, (int)var1, 1, 1, 6408, 5121, id_2360);
        int var2 = id_2360.get(0) & 255;
        int var3 = id_2360.get(1) & 255;
        int var4 = id_2360.get(2) & 255;
        return new Cls_574(var2, var3, var4);
    }

    public Cls_574 id_9197(Cls_574 var1, float var2) {
        var2 = Math.min(1.0F, Math.max(0.0F, var2));
        return new Cls_574(
            Cls_728.id_9198(this.id_2942(), var1.id_2942(), var2),
            Cls_728.id_9198(this.id_9196(), var1.id_9196(), var2),
            Cls_728.id_9198(this.id_9199(), var1.id_9199(), var2),
            Cls_728.id_9198(this.id_2318(), var1.id_2318(), var2)
        );
    }

    private float id_9200(float var1) {
        return Math.max(0.0F, Math.min(255.0F, var1));
    }

    public static Cls_574 id_0824(int var0) {
        float var1 = var0 >> 24 & 0xFF;
        float var2 = var0 >> 16 & 0xFF;
        float var3 = var0 >> 8 & 0xFF;
        float var4 = var0 & 0xFF;
        return new Cls_574(var2, var3, var4, var1);
    }

    public String id_6102() {
        return String.format(
            "#%02x%02x%02x%02x", Math.round(this.id_9200(this.id_8345)), Math.round(this.id_9200(this.id_9195)), Math.round(this.id_9200(this.id_5101)), Math.round(this.id_9200(this.id_7999))
        );
    }

    public int id_2304() {
        int var1 = Math.round(this.id_9200(this.id_7999));
        int var2 = Math.round(this.id_9200(this.id_8345));
        int var3 = Math.round(this.id_9200(this.id_9195));
        int var4 = Math.round(this.id_9200(this.id_5101));
        return (var1 & 0xFF) << 24 | (var2 & 0xFF) << 16 | (var3 & 0xFF) << 8 | var4 & 0xFF;
    }

    private static CallSite id8op221gv(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ qpz678ub ^ var1.hashCode()) + var5 + dlt0t8gz08ns + var8 ^ qpz678ub, 8) + dlt0t8gz08ns
                );
            }

            String[] var9 = y3nc7ekh1(new String(var7));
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

    public static Cls_574 id_1757(String var0) {
        String var1 = var0.startsWith("#") ? var0.substring(1) : var0;
        if (var1.length() != 6 && var1.length() != 8) {
            throw new IllegalArgumentException("Hex color must be in the format #RRGGBB or #RRGGBBAA");
        }

        float var2 = Integer.parseInt(var1.substring(0, 2), 16);
        float var3 = Integer.parseInt(var1.substring(2, 4), 16);
        float var4 = Integer.parseInt(var1.substring(4, 6), 16);
        float var5 = var1.length() == 8 ? Integer.parseInt(var1.substring(6, 8), 16) : 255.0F;
        return new Cls_574(var2, var3, var4, var5);
    }

    private static String[] y3nc7ekh1(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public float id_9201(Cls_574 var1) {
        return Math.abs(this.id_9202() - var1.id_9202()) + Math.abs(this.id_9203() - var1.id_9203()) + Math.abs(this.id_9204() - var1.id_9204());
    }

    public float id_9199() {
        return this.id_5101;
    }

    private float[] id_9205() {
        if (this.id_9194 == null) {
            this.id_9194 = this.id_7475();
        }

        return this.id_9194;
    }

    public int Cls_753() {
        return Objects.hash(this.id_8345, this.id_9195, this.id_5101, this.id_7999);
    }

    public float id_2318() {
        return this.id_7999;
    }

    public float id_9202() {
        return this.id_9205()[0];
    }

    public static Cls_574 id_9206(float var0, float var1, float var2) {
        if (var1 == 0.0F) {
            int var11 = (int)(var2 * 255.0F + 0.5F);
            return new Cls_574(var11, var11, var11);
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

        return new Cls_574(var8 * 255.0F, var9 * 255.0F, var10 * 255.0F);
    }

    private float[] id_7475() {
        float var1 = this.id_8345 / 255.0F;
        float var2 = this.id_9195 / 255.0F;
        float var3 = this.id_5101 / 255.0F;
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

    public float id_2942() {
        return this.id_8345;
    }

    public float id_9203() {
        return this.id_9205()[1];
    }

    public float id_9204() {
        return this.id_9205()[2];
    }
}
