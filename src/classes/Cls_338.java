package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_338 extends Cls_627 {
    private static Cls_338 id_6054 = new Cls_338();
    private static final int gfjh54iok = -1684325743;
    private static final int xcpntb10as = 638117981;



    public static Cls_338 id_6055() {
        int var0 = 1468695646;
        var0 = Integer.rotateLeft(var0 * 1716149539, 14) ^ 315134321;
        int var1 = var0 ^ 2053818224;
        if ((var1 ^ var0) != 2053818224) {
            int var10000 = (769671982 ^ var0) + -260602286;
        }

        return id_6054;
    }

    private static CallSite obycewra93rot(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ gfjh54iok ^ var1.hashCode() ^ var5 + xcpntb10as + var8 * -172630141) + gfjh54iok) ^ xcpntb10as
                );
            }

            String[] var9 = uilfhp46ubod2(new String(var7));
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

    private static String[] uilfhp46ubod2(String var0) {
        return var0.split("\u0001\u001f", -1);
    }
}
