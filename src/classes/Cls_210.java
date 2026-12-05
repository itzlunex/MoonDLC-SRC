package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1297;
import net.minecraft.class_243;

public abstract class Cls_210 implements Cls_595, Cls_290 {
    private final String id_4393;
    private static final int v9vxkn1 = 223518758;
    private static final int t6psmode = -1195243058;

    public Cls_210(String var1) {
        this.id_4393 = var1;
    }

    @Override
    public String getName() {
        int var1 = -28574046;
        var1 = Integer.rotateLeft(var1 * -580747521, 14) ^ 1940094760;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 22);
        int var2 = var1 ^ 1608359674;
        if ((var2 ^ var1) != 1608359674) {
            int var10000 = (-1583980456 ^ var1) - -137664947;
        }

        return this.id_4393;
    }

    public Cls_356 id_4394(Cls_356 var1, Cls_356 var2) {
        int var3 = id_4395.id_4396(-664536182);
        var3 = System.identityHashCode(this) ^ var3;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ -1060802853;
        if ((var4 ^ var3) != -1060802853) {
            int var10000 = (Integer.rotateLeft(413570385 ^ var3, 6) + 9024522) * 413570385;
            var10000 = (int)(-2732493738196276401L ^ var3 ^ -8383306557890749959L);
        }

        return id_4397(this, var1, var2, null, null);
    }

    public Cls_356 id_3648(Cls_356 var1, Cls_356 var2, class_243 var3) {
        int var4 = -1575813593;
        var4 = Integer.rotateLeft(var4 * -214759329, 17) ^ 684031815;
        var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 9);
        var4 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var4, 11);
        int var5 = var4 ^ 610813736;
        if ((var5 ^ var4) != 610813736) {
            int var10000 = (-2038777585 ^ var4) - -1656491430;
        }

        return this.id_4398(var1, var2, var3, null);
    }

    public abstract Cls_356 id_4398(Cls_356 var1, Cls_356 var2, class_243 var3, class_1297 var4);

    private static Cls_356 id_4397(Cls_210 var0, Cls_356 var1, Cls_356 var2, class_243 var3, class_1297 var4) {
        int var5 = -764882405;
        var5 = Integer.rotateLeft(var5 * -121093771, 20) ^ -2121960494;
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 9);
        var5 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var5;
        int var6 = var5 ^ -725624633;
        if ((var6 ^ var5) != -725624633) {
            int var10000 = (114756316 ^ var5) - 1065586906;
        }

        return var0.id_4398(var1, var2, var3, var4);
    }

    private static String[] gw90nxb009l(String var0) {
        return var0.split("\u0005\u0010", -1);
    }

    private static CallSite tto1ehslygvvx(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ v9vxkn1 ^ var1.hashCode()) + var5 + t6psmode + var8 ^ v9vxkn1, 11) + t6psmode);
            }

            String[] var9 = gw90nxb009l(new String(var7));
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
