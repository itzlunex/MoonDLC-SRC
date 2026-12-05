package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1713;

public class Cls_249 extends Cls_384 {
    private final class_1713 id_5030;
    private final int id_5031;
    private final int Cls_073;
    private final int id_5032;
    private static final int scnzycyyx1zr = 1993533172;
    private static final int lah109y9wjs = 697125494;

    public Cls_249(class_1713 var1, int var2, int var3, int var4) {
        this.id_5030 = var1;
        this.id_5031 = var2;
        this.Cls_073 = var3;
        this.id_5032 = var4;
    }



    public int id_5033() {
        int var1 = -1871020666;
        var1 = Integer.rotateLeft(var1 * -798871681, 12) ^ 101283140;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ 1491647869;
        if ((var2 ^ var1) != 1491647869) {
            int var10000 = (-929906437 ^ var1) + 1407242330;
        }

        return this.id_5032;
    }

    public int id_0165() {
        int var1 = -230702220;
        var1 = Integer.rotateLeft(var1 * 647855453, 4) ^ 1769971190;
        int var2 = var1 ^ -535576046;
        if ((var2 ^ var1) != -535576046) {
            int var10000 = (304873830 ^ var1) + -752348598;
        }

        return this.id_5031;
    }

    public class_1713 Cls_279() {
        int var1 = -1756698163;
        var1 = Integer.rotateLeft(var1 * 160853885, 20) ^ -1422715066;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 8);
        int var2 = var1 ^ 1726806788;
        if ((var2 ^ var1) != 1726806788) {
            int var10000 = (-240774455 ^ var1) - 1928918453;
        }

        return this.id_5030;
    }

    public int id_5034() {
        int var1 = 215583110;
        var1 = Integer.rotateLeft(var1 * 755141517, 23) ^ 1855869167;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 4);
        int var2 = var1 ^ -1141706735;
        if ((var2 ^ var1) != -1141706735) {
            int var10000 = (-1221887593 ^ var1) + 1818970953;
        }

        return this.Cls_073;
    }

    private static String[] rmh730f9ui(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite jrs2mu3ny57(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ scnzycyyx1zr ^ var1.hashCode() ^ var5 + lah109y9wjs ^ var8 * -330716143 ^ scnzycyyx1zr, 5)
                        ^ lah109y9wjs
                );
            }

            String[] var9 = rmh730f9ui(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
