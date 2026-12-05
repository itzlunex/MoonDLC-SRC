package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.concurrent.CopyOnWriteArrayList;
import us.movy.moondlc.Moondlc;

public class Cls_176 {
    public float id_3347;
    public float id_3348;
    public float id_3349;
    public float id_3350;
    public float id_3351;
    public float id_3352;
    public float id_3353;
    public float id_1907;
    public float id_3354;
    public Cls_349 id_3355;
    public float id_1961;
    public long id_3356;
    public final CopyOnWriteArrayList Cls_417;
    public final CometsModule id_3357;
    private static final int id_3358 = 1594853649;
    private static final int id_3359 = 110945168;
    private static final int h32j7hijv = -1518969232;
    private static final int d9ldvavm = 689934449;

    public Cls_176(CometsModule var1, float var2, float var3, float var4, float var5, float var6, float var7, Cls_349 var8, float var9) {
        this.id_3357 = var1;
        this.Cls_417 = new CopyOnWriteArrayList();
        this.id_3347 = var2;
        this.id_3348 = var3;
        this.id_3349 = var4;
        this.id_3350 = var2;
        this.id_3351 = var3;
        this.id_3352 = var4;
        this.id_3353 = var5;
        this.id_1907 = var6;
        this.id_3354 = var7;
        this.id_3355 = var8;
        this.id_1961 = var9;
        this.id_3356 = System.currentTimeMillis();
    }



    private static CallSite id_3360(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1169012462;
            var15 = Integer.rotateLeft(var15 * 1618422847, 6) ^ 953171690;
            var15 = (var6 != null ? System.identityHashCode(var6) : 0) ^ var15;
            int var16 = var15 ^ -137745150;
            if ((var16 ^ var15) != -137745150) {
                int var10000 = (-1301832724 ^ var15) - 1976455143;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_3358 ^ var1.hashCode() ^ var5 + id_3359 + var8 * -635840049) + id_3358) ^ id_3359);
            }

            String[] var9 = id_3361(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] id_3361(String var0) {
        int var5 = 33040459;
        var5 = Integer.rotateLeft(var5 * 649332023, 23) ^ -1541021849;
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 18);
        int var6 = var5 ^ -1991249254;
        if ((var6 ^ var5) != -1991249254) {
            int var10000 = (-2001216815 ^ var5) - -1806838423;
        }

        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public float id_3362() {
        try {
            int var1 = 974634040;
            var1 = Integer.rotateLeft(var1 * -946410809, 4) ^ -1576662333;
            int var2 = var1 ^ -1379401338;
            if ((var2 ^ var1) != -1379401338) {
                int var10000 = (-1746944578 ^ var1) - 288046779;
            }

            if ((627 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return (float)(System.currentTimeMillis() - this.id_3356) / (this.id_1961 * Float.intBitsToFloat(648580947 - -500265133));
        }
    }

    public void Cls_722() {
        try {
            this.Cls_417.add(new float[]{this.id_3347, this.id_3348, this.id_3349});
            int var1 = (int)this.id_3357.Cls_444.id_1840();

            while (this.Cls_417.size() > var1) {
                this.Cls_417.remove(0);
            }

            this.id_3350 = this.id_3347;
            this.id_3351 = this.id_3348;
            this.id_3352 = this.id_3349;
            this.id_3347 = this.id_3347 + this.id_3353;
            this.id_3348 = this.id_3348 + this.id_1907;
            this.id_3349 = this.id_3349 + this.id_3354;
        } catch (Exception var2) {
            Moondlc.id_0872.error("Error updating Comet", var2);
        }
    }

    public boolean id_3363() {
        int var1 = id_3364.id_3365(1499204291);
        int var2 = var1 ^ -1083203711;
        if ((var2 ^ var1) != -1083203711) {
            int var10000 = Integer.rotateRight(-432827070 ^ var1, 15) + -459492807;
        }

        return System.currentTimeMillis() - this.id_3356 > (long)(this.id_1961 * Float.intBitsToFloat(-1254421506 - 1891699710));
    }

    private static CallSite sun87v6e6wp(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ h32j7hijv ^ var1.hashCode() ^ var5 + d9ldvavm ^ var8 * -1658492583 ^ h32j7hijv, 16) ^ d9ldvavm
                );
            }

            String[] var9 = h26s5tp6wiraz(new String(var7));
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

    private static String[] h26s5tp6wiraz(String var0) {
        return var0.split("\u0006\u000e", -1);
    }
}
