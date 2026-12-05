package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_790 {
    private final Cls_772 id_9136;
    private final Cls_299 Cls_532;
    private final float id_8867;
    private final float Cls_317;
    private final float id_11264;
    private final int id_4834;
    private static final int tr6eqs0 = 526388979;
    private static final int jmflm48 = -1179244939;

    public Cls_790(Cls_772 var1, Cls_299 var2, float var3, float var4, float var5, int var6) {
        this.id_9136 = var1;
        this.Cls_532 = var2;
        this.id_8867 = var3;
        this.Cls_317 = var4;
        this.id_4834 = var6;
        this.id_11264 = var5;
    }

    public Cls_790(Cls_772 var1, float var2, float var3, long var4, int var6) {
        this(var1, Cls_299.id_2450, var2, var3, (float)var4, var6);
    }



    public Cls_299 id_3662() {
        int var1 = -85332604;
        var1 = Integer.rotateLeft(var1 * 384253889, 5) ^ -1835788322;
        int var2 = var1 ^ 19956094;
        if ((var2 ^ var1) != 19956094) {
            int var10000 = (-69636870 ^ var1) - -227170026;
        }

        return this.Cls_532;
    }

    public int id_11265() {
        int var1 = -281205994;
        var1 = Integer.rotateLeft(var1 * -1523532541, 19) ^ -1667627554;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1134777047;
        if ((var2 ^ var1) != -1134777047) {
            int var10000 = (1398902335 ^ var1) - 327243386;
        }

        return this.id_4834;
    }

    public float Cls_247() {
        int var1 = 459247781;
        var1 = Integer.rotateLeft(var1 * -1916263619, 5) ^ -1087324801;
        int var2 = var1 ^ 612842876;
        if ((var2 ^ var1) != 612842876) {
            int var10000 = (1071164889 ^ var1) + 2046608375;
        }

        return this.id_8867;
    }

    public float id_11266() {
        int var1 = 946939622;
        var1 = Integer.rotateLeft(var1 * 1142791213, 12) ^ 1174890349;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 724727462;
        if ((var2 ^ var1) != 724727462) {
            int var10000 = (323178560 ^ var1) + 1938011721;
        }

        return this.id_11264;
    }

    public float id_11267() {
        int var1 = id_9651.id_8590(450731885);
        int var2 = var1 ^ 2052950757;
        if ((var2 ^ var1) != 2052950757) {
            int var10000 = Integer.rotateLeft(1619006856 ^ var1, 15) + -1277150541;
        }

        return this.Cls_317;
    }

    private static String[] cc79aj83h(String var0) {
        return var0.split("\u0001\u0013", -1);
    }

    public Cls_772 id_5706() {
        int var1 = 27371827;
        var1 = Integer.rotateLeft(var1 * -1988551827, 13) ^ 1293790880;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1181796124;
        if ((var2 ^ var1) != -1181796124) {
            int var10000 = (-1204907561 ^ var1) + -1032323795;
        }

        return this.id_9136;
    }

    private static CallSite fibc2v08p(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ tr6eqs0 ^ var1.hashCode() ^ var5 + jmflm48 ^ var8 * 813016229 ^ tr6eqs0, 3) ^ jmflm48
                );
            }

            String[] var9 = cc79aj83h(new String(var7));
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
}
