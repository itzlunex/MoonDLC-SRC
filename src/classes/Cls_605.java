package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_243;

public class Cls_605 {
    private class_243 id_9385;
    private float id_9386;
    private float id_9387;
    private class_243 id_9388;
    private static final int dhrerd1qslul = -336075500;
    private static final int ujq9xz7os0o59 = -1078974582;

    public Cls_605(class_243 var1, float var2, float var3, class_243 var4) {
        this.id_9385 = var1;
        this.id_9386 = var2;
        this.id_9387 = var3;
        this.id_9388 = var4;
    }



    public class_243 id_9389() {
        int var1 = 268798065;
        var1 = Integer.rotateLeft(var1 * 658619331, 13) ^ -1296025526;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1295781761;
        if ((var2 ^ var1) != -1295781761) {
            int var10000 = (-1564051442 ^ var1) + -874086144;
        }

        return this.id_9388;
    }

    public float id_9390() {
        int var1 = -972560587;
        var1 = Integer.rotateLeft(var1 * 1629097279, 11) ^ -138049517;
        int var2 = var1 ^ 1365203990;
        if ((var2 ^ var1) != 1365203990) {
            int var10000 = (-1755792605 ^ var1) + -2044162036;
        }

        return this.id_9387;
    }

    public float id_9391() {
        int var1 = id_1261.Cls_609(727789517);
        int var2 = var1 ^ -1555293723;
        if ((var2 ^ var1) != -1555293723) {
            int var10000 = Integer.rotateLeft(-2010302936 ^ var1, 4) + -2116604397;
        }

        return this.id_9386;
    }

    public void id_9392(class_243 var1) {
        int var2 = -336750718;
        var2 = Integer.rotateLeft(var2 * 105100553, 11) ^ -247126252;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 13);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 25);
        int var3 = var2 ^ -524294021;
        if ((var3 ^ var2) != -524294021) {
            int var10000 = (189956089 ^ var2) - -1335383123;
        }

        this.id_9385 = var1;
    }

    public class_243 id_9393() {
        int var1 = id_1261.Cls_609(-1187236468);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 5);
        int var2 = var1 ^ 2122389375;
        if ((var2 ^ var1) != 2122389375) {
            int var10000 = (Integer.rotateRight(-943906061 ^ var1, 11) + 876927656) * -943906061;
        }

        return this.id_9385;
    }

    public void id_9394(class_243 var1) {
        int var2 = -261974814;
        var2 = Integer.rotateLeft(var2 * 684860667, 22) ^ 641953182;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 4);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 2);
        int var3 = var2 ^ -1167540580;
        if ((var3 ^ var2) != -1167540580) {
            int var10000 = (1242180222 ^ var2) - 593302661;
        }

        this.id_9388 = var1;
    }

    private static String[] ccs7sawbe(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite ry2q871oa1t(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ dhrerd1qslul ^ var1.hashCode()) + var5 + ujq9xz7os0o59 + var8 ^ dhrerd1qslul, 17) + ujq9xz7os0o59
                );
            }

            String[] var9 = ccs7sawbe(new String(var7));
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
