package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_221 {
    id_4533,
    id_4534;

    private static final Cls_221[] id_4535 = $values();
    private static final int id_4536 = 828967732;
    private static final int Cls_520 = 1315339137;
    private static final int o81ewf5il2z2r = 1047597313;
    private static final int imxwdxov92ai7 = -1713199864;

    private static Cls_221[] $values() {
        int var0 = Cls_459.id_4537(-160926129);
        int var1 = var0 ^ 300699342;
        if ((var1 ^ var0) != 300699342) {
            int var10000 = Integer.rotateLeft(-410765183 ^ var0, 15) + 224425690;
            var10000 = (int)(2681496363011992399L ^ var0 ^ -3456368565547309124L);
        }

        return new Cls_221[]{id_4533, id_4534};
    }

    private static String[] e5m8xn2e9k(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite d9tr4tgo(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ o81ewf5il2z2r ^ var1.hashCode()) + var5 + imxwdxov92ai7 + var8 ^ o81ewf5il2z2r, 8) + imxwdxov92ai7
                );
            }

            String[] var9 = e5m8xn2e9k(new String(var7));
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

    private static CallSite a3v1afaxkknr11(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 549718910;
            var15 = Integer.rotateLeft(var15 * -2106111879, 24) ^ -1761172547;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ -898763614;
            if ((var16 ^ var15) != -898763614) {
                int var10000 = (-357957668 ^ var15) + 52702242;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_4536 ^ var1.hashCode() ^ var5 + Cls_520 + var8 * 1242738521) + id_4536) ^ Cls_520);
            }

            String[] var9 = xjhw4yg399n6r7(new String(var7));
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

    private static String[] xjhw4yg399n6r7(String var0) {
        int var5 = 747828883;
        var5 = Integer.rotateLeft(var5 * -726020447, 24) ^ 1979326755;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 17);
        int var6 = var5 ^ -1742784842;
        if ((var6 ^ var5) != -1742784842) {
            int var10000 = (-1265778651 ^ var5) + -2050736633;
        }

        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
