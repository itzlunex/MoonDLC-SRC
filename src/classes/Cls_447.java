package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_447 {
    private long id_2144;
    private static final int id_4398 = -921394183;
    private static final int id_5210 = -1311379735;
    private static final int y57e6nntjh = -1549309264;
    private static final int k2j05vpv1v = -1264609626;

    public Cls_447() {
        this.id_0237();
    }



    public boolean Cls_363(long var1) {
        try {
            int var3 = 1731271888;
            var3 = Integer.rotateLeft(var3 * -1191195109, 16) ^ 188090657;
            var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 8);
            var3 = (int)var1 ^ var3;
            int var4 = var3 ^ -621545534;
            if ((var4 ^ var3) != -621545534) {
                int var10000 = (-1111299310 ^ var3) - 179859393;
            }

            if ((413 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (id_7794()) {
            throw null;
        } else {
            return System.currentTimeMillis() - var1 >= this.id_2144;
        }
    }

    private static String[] ybp7fcrelll0h(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite unev0y51hr4y6a(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ y57e6nntjh ^ var1.hashCode() ^ var5 + k2j05vpv1v ^ var8 * -2126631577 ^ y57e6nntjh, 27) ^ k2j05vpv1v
                );
            }

            String[] var9 = ybp7fcrelll0h(new String(var7));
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

    public void id_0237() {
        int var1 = -519229890;
        var1 = Integer.rotateLeft(var1 * -1427119141, 8) ^ 1861276743;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 7);
        int var2 = var1 ^ -263414870;
        if ((var2 ^ var1) != -263414870) {
            int var10000 = (289518996 ^ var1) - -497082281;
        }

        this.id_2144 = id_7795();
    }

    private static String[] id_1413(String var0) {
        int var1 = 125891237;
        var1 = Integer.rotateLeft(var1 * -464525801, 14) ^ -2074538982;
        int var2 = var1 ^ -1851391900;
        if ((var2 ^ var1) != -1851391900) {
            int var10000 = (-1775832383 ^ var1) + 1101788069;
        }

        return var0.split("\u0006\u0011", -1);
    }

    private static CallSite id_3864(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 666698256;
            var15 = Integer.rotateLeft(var15 * -1316474405, 26) ^ 800340650;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = Integer.rotateLeft(var4 ^ var15, 27);
            int var16 = var15 ^ 1878942666;
            if ((var16 ^ var15) != 1878942666) {
                int var10000 = (1212375514 ^ var15) - 528370393;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_4398 ^ var1.hashCode()) + var5 + id_5210 + var8 ^ id_4398, 23) + id_5210);
            }

            String[] var9 = id_1413(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static long id_7795() {
        int var0 = Cls_132.id_2683(-460903555);
        int var1 = var0 ^ -685038654;
        if ((var1 ^ var0) != -685038654) {
            int var10000 = (Integer.rotateRight(866912447 ^ var0, 9) - 1177726556) * 866912447;
        }

        return System.currentTimeMillis();
    }

    private static boolean id_7794() {
        int var0 = 1866494307;
        var0 = Integer.rotateLeft(var0 * -787735461, 26) ^ 1831760931;
        int var1 = var0 ^ -2132061934;
        if ((var1 ^ var0) != -2132061934) {
            int var10000 = (-273997711 ^ var0) - 897776595;
        }

        return Cls_834.id_0025();
    }

    public long id_7796() {
        int var1 = -138718485;
        var1 = Integer.rotateLeft(var1 * -1716653279, 11) ^ -813232458;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1979556678;
        if ((var2 ^ var1) != 1979556678) {
            int var10000 = (-2109279827 ^ var1) - 756848312;
        }

        return System.currentTimeMillis() - this.id_2144;
    }

    public void id_3862(long var1) {
        int var3 = 1820972866;
        var3 = Integer.rotateLeft(var3 * -394281075, 19) ^ 64264842;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 25);
        int var4 = var3 ^ -1758519651;
        if ((var4 ^ var3) != -1758519651) {
            int var10000 = (-72955425 ^ var3) + -263464126;
        }

        this.id_2144 = var1;
    }

    public long id_3041() {
        int var1 = 1015142552;
        var1 = Integer.rotateLeft(var1 * -738689111, 19) ^ -14162878;
        int var2 = var1 ^ 1090826692;
        if ((var2 ^ var1) != 1090826692) {
            int var10000 = (2105895260 ^ var1) + 967655937;
        }

        return this.id_2144;
    }
}
