package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1297;

public class Cls_764 extends Cls_395 {
    private final class_1297 id_11013;
    private static final int f4qoxwn1xvxx = -1928138660;
    private static final int nkvp427z = -514260089;

    public Cls_764(class_1297 var1) {
        this.id_11013 = var1;
    }



    private static CallSite mhs08v3cz(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ f4qoxwn1xvxx ^ var1.hashCode() ^ var5 + nkvp427z ^ var8 * -956020013 ^ f4qoxwn1xvxx, 20) ^ nkvp427z
                );
            }

            String[] var9 = rg06rh8he(new String(var7));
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

    public class_1297 id_4200() {
        int var1 = -1156194804;
        var1 = Integer.rotateLeft(var1 * -1551155291, 13) ^ 2087104868;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 24);
        int var2 = var1 ^ -869998592;
        if ((var2 ^ var1) != -869998592) {
            int var10000 = (1999715852 ^ var1) + 234325513;
        }

        return this.id_11013;
    }

    private static String[] rg06rh8he(String var0) {
        return var0.split("\u0003\u0016", -1);
    }
}
