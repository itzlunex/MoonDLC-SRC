package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_402 {
    id_0232(0),
    id_5396(1),
    id_0843(2),
    id_6994(3),
    id_6995(4),
    id_6996(5),
    id_6997(6);

    private final int id_6998;
    private static final Cls_402[] id_1847 = $values();
    private static final int id_0895 = -915139330;
    private static final int Cls_475 = 1710180380;
    private static final int f6e5eholz0v5 = -1337128434;
    private static final int l6wbf2iza9 = -264280096;

    Cls_402(int var3) {
        this.id_6998 = var3;
    }

    private static Cls_402[] $values() {
        int var0 = Cls_014.id_0463(-1881550278);
        int var1 = var0 ^ 994688308;
        if ((var1 ^ var0) != 994688308) {
            int var10000 = Integer.rotateRight(-1265602802 ^ var0, 9) - -505736723;
        }

        Cls_402[] var2 = new Cls_402[Integer.rotateLeft(-69630114 ^ -70940834, 14)];
        var2[0] = id_0232;
        var2[1] = id_5396;
        var2[2] = id_0843;
        var2[3] = id_6994;
        var2[4] = id_6995;
        var2[5] = id_6996;
        var2[Integer.rotateLeft(654466707 ^ 654466723, 29)] = id_6997;
        return var2;
    }

    public static Cls_402 fromButtonIndex(int var0) {
        int var5 = Cls_014.id_0463(957910904);
        int var6 = var5 ^ -1994122236;
        if ((var6 ^ var5) != -1994122236) {
            int var10000 = (Integer.rotateLeft(-1338207364 ^ var5, 9) - 1538489151) * -1338207363;
        }

        for (Cls_402 var4 : values()) {
            if (var4.getButtonIndex() == var0) {
                return var4;
            }
        }

        return id_0232;
    }

    public int getButtonIndex() {
        int var1 = -1786169702;
        var1 = Integer.rotateLeft(var1 * 1301613315, 14) ^ -387108739;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 28);
        int var2 = var1 ^ -625662014;
        if ((var2 ^ var1) != -625662014) {
            int var10000 = (1329336664 ^ var1) - 1221729859;
        }

        return this.id_6998;
    }

    private static CallSite a36qy9s07w1hat(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ f6e5eholz0v5 ^ var1.hashCode() ^ var5 + l6wbf2iza9 + var8 * 463727731) + f6e5eholz0v5) ^ l6wbf2iza9
                );
            }

            String[] var9 = u3skld3g(new String(var7));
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

    private static CallSite hojvps9702rqg6(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1105161798;
            var15 = Integer.rotateLeft(var15 * -811671027, 12) ^ 878524876;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 25);
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ -272568227;
            if ((var16 ^ var15) != -272568227) {
                int var10000 = (1373659623 ^ var15) - 1131412818;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_0895 ^ var1.hashCode() ^ var5 + Cls_475 + var8 * -614540859) + id_0895) ^ Cls_475);
            }

            String[] var9 = hhsof2uzcx(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] hhsof2uzcx(String var0) {
        int var1 = 1811338801;
        var1 = Integer.rotateLeft(var1 * 1863541799, 9) ^ -1146055018;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 24);
        int var2 = var1 ^ 1131174541;
        if ((var2 ^ var1) != 1131174541) {
            int var10000 = (681217212 ^ var1) + 488819212;
        }

        return var0.split("\u0001\u000f", -1);
    }

    private static String[] u3skld3g(String var0) {
        return var0.split("\u0002\u0012", -1);
    }
}
