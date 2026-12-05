package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_4588;
import org.joml.Matrix4f;

public final class Cls_688 {
    private final int id_10286;
    private final float id_10287;
    private final float id_10288;
    private final float Cls_402;
    private final float id_10289;
    private final float id_10290;
    private final float id_10291;
    private final float id_10292;
    private final float id_3650;
    private static final int a2w6ktptqd = -865040160;
    private static final int nvnw62wdyqb = 276420081;

    public Cls_688(Cls_075 var1, float var2, float var3) {
        this.id_10286 = var1.unicode();
        this.id_10290 = var1.advance();
        Cls_275 var4 = var1.atlasBounds();
        if (var4 != null) {
            this.id_10287 = var4.left() / var2;
            this.id_10288 = var4.right() / var2;
            this.Cls_402 = 1.0F - var4.top() / var3;
            this.id_10289 = 1.0F - var4.bottom() / var3;
        } else {
            this.id_10287 = this.id_10288 = this.Cls_402 = this.id_10289 = 0.0F;
        }

        Cls_275 var5 = var1.planeBounds();
        if (var5 != null) {
            this.id_10292 = var5.right() - var5.left();
            this.id_3650 = var5.top() - var5.bottom();
            this.id_10291 = var5.top();
        } else {
            this.id_10292 = this.id_3650 = this.id_10291 = 0.0F;
        }
    }



    public float id_2879(Matrix4f var1, class_4588 var2, float var3, float var4, float var5, float var6, int var7) {
        var5 -= this.id_10291 * var3;
        float var8 = this.id_10292 * var3;
        float var9 = this.id_3650 * var3;
        var2.method_22918(var1, var4, var5, var6).method_22913(this.id_10287, this.Cls_402).method_39415(var7);
        var2.method_22918(var1, var4, var5 + var9, var6).method_22913(this.id_10287, this.id_10289).method_39415(var7);
        var2.method_22918(var1, var4 + var8, var5 + var9, var6).method_22913(this.id_10288, this.id_10289).method_39415(var7);
        var2.method_22918(var1, var4 + var8, var5, var6).method_22913(this.id_10288, this.Cls_402).method_39415(var7);
        return this.id_10290 * var3;
    }

    public float id_2877(float var1) {
        return this.id_10290 * var1;
    }

    public int id_10293() {
        return this.id_10286;
    }

    private static String[] yjk422dxf640nn(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite gpezou9waejv12(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ a2w6ktptqd ^ var1.hashCode()) + var5 + nvnw62wdyqb + var8 ^ a2w6ktptqd, 3) + nvnw62wdyqb
                );
            }

            String[] var9 = yjk422dxf640nn(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
