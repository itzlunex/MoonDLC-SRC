package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_505 {
    private final float[] id_8480;
    private final float id_8481;
    private final float id_8482;
    private static final int g20b007gx9z12 = -2137028601;
    private static final int corm2vzo = -85958269;

    public Cls_505(float[] var1, float var2, float var3) {
        this.id_8480 = var1;
        this.id_8481 = var2;
        this.id_8482 = var3;
    }



    private static CallSite rpoddq2gjem0(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ g20b007gx9z12 ^ var1.hashCode() ^ var5 + corm2vzo + var8 * -846332939) + g20b007gx9z12) ^ corm2vzo
                );
            }

            String[] var9 = b5daiquq97zlt(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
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

    private static String[] b5daiquq97zlt(String var0) {
        return var0.split("\u0003\u001b", -1);
    }

    public float id_3715() {
        int var1 = 266771057;
        var1 = Integer.rotateLeft(var1 * 2009207527, 20) ^ 979747623;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 552459027;
        if ((var2 ^ var1) != 552459027) {
            int var10000 = (789266786 ^ var1) + -1835970512;
        }

        return this.id_8481;
    }

    public float id_3716() {
        int var1 = -274276277;
        var1 = Integer.rotateLeft(var1 * 1219637471, 5) ^ 1559900773;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -2042545627;
        if ((var2 ^ var1) != -2042545627) {
            int var10000 = (1776802414 ^ var1) + 1811263428;
        }

        return this.id_8482;
    }

    public float[] id_3683() {
        int var1 = id_1035.id_8483(-1083280864);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1423015649;
        if ((var2 ^ var1) != 1423015649) {
            int var10000 = Integer.rotateLeft(-339800895 ^ var1, 16) + -1870648678;
            var10000 = (int)(2958199734136007503L ^ var1 ^ -5149722025438609462L);
        }

        return this.id_8480;
    }
}
