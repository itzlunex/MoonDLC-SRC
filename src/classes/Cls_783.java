package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_783 {
    id_10100,
    id_9339,
    id_10104;

    private static final Cls_783[] id_6825 = $values();
    private static final int id_5077 = -68315707;
    private static final int id_11254 = -2092342668;
    private static final int hehpz2xxxu = 395600724;
    private static final int h9sfaarmq = 466199405;

    private static Cls_783[] $values() {
        int var0 = id_8810.id_7843(-498913224);
        int var1 = var0 ^ 2082579851;
        if ((var1 ^ var0) != 2082579851) {
            int var10000 = (Integer.rotateRight(-1637706317 ^ var0, 6) + 843956200) * -1637706317;
        }

        return new Cls_783[]{id_10100, id_9339, id_10104};
    }

    private static CallSite x7sbncj71t(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -257554011;
            var15 = Integer.rotateLeft(var15 * 1787412421, 4) ^ 97088394;
            var15 = (var6 != null ? System.identityHashCode(var6) : 0) ^ var15;
            int var16 = var15 ^ -1998519836;
            if ((var16 ^ var15) != -1998519836) {
                int var10000 = (2017921089 ^ var15) + -680384443;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_5077 ^ var1.hashCode() ^ var5 + id_11254 ^ var8 * -625640811 ^ id_5077, 17) ^ id_11254);
            }

            String[] var9 = i0xrxoeghl44w(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] u7idfaqdy2(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite u0f0fgt8o3(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ hehpz2xxxu ^ var1.hashCode()) + var5 + h9sfaarmq + var8 ^ hehpz2xxxu, 22) + h9sfaarmq
                );
            }

            String[] var9 = u7idfaqdy2(new String(var7));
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

    private static String[] i0xrxoeghl44w(String var0) {
        int var1 = id_8810.id_7843(-1051370461);
        int var2 = var1 ^ 1656769969;
        if ((var2 ^ var1) != 1656769969) {
            int var10000 = (Integer.rotateRight(-1550511726 ^ var1, 7) + -747978775) * -1550511725;
        }

        return var0.split("\u0002\u0018", -1);
    }
}
