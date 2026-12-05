package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

@ModuleInfo(name = "See Invisibles", category = ModuleCategory.Cls_213, desc = "Shows invisible entities")
public class SeeInvisiblesModule extends ModuleBase {
    private final Cls_366 id_1337 = new Cls_366(this, "Alpha")
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(1411656977 + -374825028))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(443298404 ^ -2081058419, 20)));
    private final Cls_255<Cls_156> id_1338 = this::id_1339;
    private static final int id_1340 = -992402132;
    private static final int id_1341 = 504648557;
    private static final int id_1342 = 1325761836;
    private static final int id_1343 = 1571397777;
    private static final int gdfgx7vh = -1438350777;
    private static final int dkm0bpy5fyc = 830245446;



    private static String[] id_1344(String var0) {
        int var5 = 85177132;
        var5 = Integer.rotateLeft(var5 * -718827847, 22) ^ 1183791392;
        int var6 = var5 ^ 1833510104;
        if ((var6 ^ var5) != 1833510104) {
            int var10000 = (1750767604 ^ var5) + 1605420647;
        }

        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] yde7h1rbp513(String var0) {
        return var0.split("\u0004\u0015", -1);
    }

    private static String id_1345(String var0, int var1, int var2, int var3) {
        int var6 = -1612864053;
        var6 = Integer.rotateLeft(var6 * 1661304371, 3) ^ 1782930525;
        var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 15);
        var6 = var1 ^ var6;
        int var7 = var6 ^ -1986830785;
        if ((var7 ^ var6) != -1986830785) {
            int var10000 = (374275060 ^ var6) - -1204436404;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 423447353 ^ var2 - var5) + id_1341, 9) ^ id_1340 + var5 * -935007267);
        }

        return new String(var4);
    }

    private void id_1339(Cls_156 var1) {
        int var3 = -1683631363;
        var3 = Integer.rotateLeft(var3 * -165518567, 19) ^ -502150223;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 13);
        int var4 = var3 ^ 1551054676;
        if ((var4 ^ var3) != 1551054676) {
            int var10000 = (-942217815 ^ var3) + -197589004;
        }

        Cls_349 var2 = Cls_349.id_1261(var1.id_1346());
        var1.id_1347(var2.id_0249(this.id_1337.id_0175() * Float.intBitsToFloat(1802749090 - 670352546)).Cls_623());
    }

    public float id_1348() {
        int var1 = 649171420;
        var1 = Integer.rotateLeft(var1 * -884251841, 20) ^ -1452970589;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 27);
        int var2 = var1 ^ 436383885;
        if ((var2 ^ var1) != 436383885) {
            int var10000 = (1018372433 ^ var1) + -472306114;
        }

        return this.id_1337.id_0175();
    }

    private static CallSite id_1349(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1101529994;
            var15 = Integer.rotateLeft(var15 * 1795917415, 7) ^ 1739382763;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -1813966191;
            if ((var16 ^ var15) != -1813966191) {
                int var10000 = (-766963429 ^ var15) - -569954731;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_1342 ^ var1.hashCode()) + var5 + id_1343 + var8 ^ id_1342, 22) + id_1343);
            }

            String[] var9 = id_1344(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static CallSite ogls5lcof(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ gdfgx7vh ^ var1.hashCode() ^ var5 + dkm0bpy5fyc ^ var8 * 950726943 ^ gdfgx7vh, 15) ^ dkm0bpy5fyc
                );
            }

            String[] var9 = yde7h1rbp513(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
