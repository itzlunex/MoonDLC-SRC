package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_435 extends Cls_395 {
    private final float id_7433;
    private final float id_6484;
    private final int id_7434;
    private static final int iy6o9wd0yybkc = -978446886;
    private static final int va58wpzl1 = 614845515;

    public Cls_435(float var1, float var2, int var3) {
        this.id_7433 = var1;
        this.id_6484 = var2;
        this.id_7434 = var3;
    }



    public float id_1817() {
        int var1 = -548772398;
        var1 = Integer.rotateLeft(var1 * -1696195525, 24) ^ -1270831681;
        int var2 = var1 ^ 217236003;
        if ((var2 ^ var1) != 217236003) {
            int var10000 = (-742873103 ^ var1) - -603965157;
        }

        return this.id_7433;
    }

    public int id_1928() {
        int var1 = id_2267.id_1343(356341870);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 4);
        int var2 = var1 ^ -1644979828;
        if ((var2 ^ var1) != -1644979828) {
            int var10000 = Integer.rotateRight(-1999715870 ^ var1, 4) + -1788405351;
        }

        return this.id_7434;
    }

    public float id_7435() {
        int var1 = 1667480499;
        var1 = Integer.rotateLeft(var1 * -1628824343, 24) ^ 1290090920;
        int var2 = var1 ^ 1270892613;
        if ((var2 ^ var1) != 1270892613) {
            int var10000 = (681833462 ^ var1) - 1936124471;
        }

        return this.id_6484;
    }

    private static String[] ieh0qhy9oeo0wl(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite hxhypo4mb53(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ iy6o9wd0yybkc ^ var1.hashCode()) + var5 + va58wpzl1 + var8 ^ iy6o9wd0yybkc, 19) + va58wpzl1
                );
            }

            String[] var9 = ieh0qhy9oeo0wl(new String(var7));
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
}
