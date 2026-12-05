package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_1675;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public class Cls_613 implements Cls_595 {
    private static final int nl6lvl7gcy2h = -1734419758;
    private static final int l4tk8awr94ck = 1248417773;



    private static boolean id_9475(Predicate var0, class_1297 var1) {
        return var1.method_5863() && var1.method_5805() && !var1.method_7325() && var0.test(var1);
    }

    private static boolean id_9476(class_1297 var0) {
        return true;
    }

    private static CallSite v2v42d24s1xogr(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ nl6lvl7gcy2h ^ var1.hashCode()) + var5 + l4tk8awr94ck + var8 ^ nl6lvl7gcy2h, 18) + l4tk8awr94ck
                );
            }

            String[] var9 = hfedq8i5(new String(var7));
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

    private static class_2338 id_3043(class_3965 var0) {
        int var1 = -1129802813;
        var1 = Integer.rotateLeft(var1 * 877708841, 3) ^ 1744703524;
        int var2 = var1 ^ 1956566159;
        if ((var2 ^ var1) != 1956566159) {
            int var10000 = (-935966900 ^ var1) + 1963500749;
        }

        return var0.method_17777();
    }

    public static class_3965 id_9477(double var0, boolean var2, class_243 var3, class_243 var4, class_1297 var5) {
        class_243 var6 = var3.method_1031(var4.field_1352 * var0, var4.field_1351 * var0, var4.field_1350 * var0);
        return mc.field_1687.method_17742(new class_3959(var3, var6, class_3960.field_17559, var2 ? class_242.field_1347 : class_242.field_1348, var5));
    }

    private static class_243 id_9478(class_3965 var0) {
        int var1 = id_9479.id_9480(91871278);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1647139290;
        if ((var2 ^ var1) != -1647139290) {
            int var10000 = Integer.rotateLeft(-1733591544 ^ var1, 6) + -2128485837;
        }

        return var0.method_17784();
    }

    public static class_3965 id_2413(Cls_356 var0, double var1, boolean var3, float var4) {
        return id_9477(var1, var3, mc.field_1724.method_5836(var4), var0.id_6265(), mc.field_1719);
    }

    private static boolean id_9481(class_1297 var0) {
        return true;
    }

    private static class_240 id_9482(class_3965 var0) {
        int var1 = id_9479.id_9480(-203849694);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 6);
        int var2 = var1 ^ -1727341756;
        if ((var2 ^ var1) != -1727341756) {
            int var10000 = Integer.rotateRight(1792236390 ^ var1, 16) - -202002283;
        }

        return var0.method_17783();
    }

    private static boolean id_9483(class_243 var0, class_243 var1, class_3965 var2) {
        int var5 = id_9479.id_9480(-331277130);
        var5 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var5;
        var5 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var5;
        int var6 = var5 ^ 436403219;
        if ((var6 ^ var5) != 436403219) {
            int var10000 = Integer.rotateLeft(-163323739 ^ var5, 17) - -694824138;
            var10000 = (int)(3814916774769781583L ^ var5 ^ 6935687574610101299L);
        }

        if (var2 == null || id_9482(var2) != class_240.field_1332) {
            return false;
        } else if (mc.field_1687 == null) {
            return false;
        } else {
            class_2680 var3 = mc.field_1687.method_8320(var2.method_17777());
            if (var3 == null) {
                return false;
            } else if (!id_9484(id_9485(var3, mc.field_1687, id_3043(var2)))) {
                class_243 var4 = id_9478(var2);
                return var4.method_1025(var0) < var1.method_1025(var0);
            } else {
                return false;
            }
        }
    }

    private static class_265 id_9485(class_2680 var0, class_1922 var1, class_2338 var2) {
        int var3 = 1998812972;
        var3 = Integer.rotateLeft(var3 * -1759403249, 9) ^ 64856082;
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 18);
        var3 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var3;
        int var4 = var3 ^ 1553128912;
        if ((var4 ^ var3) != 1553128912) {
            int var10000 = (733063932 ^ var3) - 384157509;
        }

        return var0.method_26220(var1, var2);
    }

    private static boolean Cls_409(Predicate var0, class_1297 var1) {
        return var1.method_5863() && var1.method_5805() && !var1.method_7325() && var0.test(var1);
    }

    private static boolean id_9484(class_265 var0) {
        int var1 = -2016892606;
        var1 = Integer.rotateLeft(var1 * -679548871, 18) ^ 799762751;
        int var2 = var1 ^ -62925125;
        if ((var2 ^ var1) != -62925125) {
            int var10000 = (2079817721 ^ var1) - -408222228;
        }

        return var0.method_1110();
    }

    private static String[] hfedq8i5(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static class_3966 id_9486(double var0, Cls_356 var2, boolean var3, float var4) {
        return id_9487(var0, var2, var3, x -> Cls_613.id_9481((class_1297)x), var4);
    }

    private static class_3966 id_9488(class_1297 var0, class_243 var1, class_243 var2, class_238 var3, Predicate var4, float var5, double var6) {
        class_3966 var8 = null;
        double var9 = var6;

        for (class_1297 var12 : mc.field_1687.method_8333(var0, var3, x -> Cls_613.id_9475(var4, x))) {
            class_238 var13 = var12.method_5829().method_1014(var12.method_5871() + var5);
            double var14;
            class_243 var16;
            if (var13.method_1006(var1)) {
                var14 = 0.0;
                var16 = var1;
            } else {
                Optional var17 = var13.method_992(var1, var2);
                if (var17.isEmpty()) {
                    continue;
                }

                var16 = (class_243)var17.get();
                var14 = var1.method_1025(var16);
            }

            if (var14 < var9) {
                var9 = var14;
                var8 = new class_3966(var12, var16);
            }
        }

        return var8;
    }

    public static class_3966 id_9487(double var0, Cls_356 var2, boolean var3, Predicate var4, float var5) {
        class_1297 var6 = mc.method_1560();
        if (var6 == null) {
            return null;
        }

        class_243 var7 = var6.method_33571();
        class_243 var8 = var2.id_6265();
        class_243 var9 = var7.method_1031(var8.field_1352 * var0, var8.field_1351 * var0, var8.field_1350 * var0);
        class_238 var10 = var6.method_5829().method_18804(var8.method_1021(var0)).method_1009(1.0, 1.0, 1.0);
        class_3966 var11 = var5 <= 0.0F
            ? class_1675.method_18075(var6, var7, var9, var10, x -> Cls_613.Cls_409(var4, x), var0 * var0)
            : id_9488(var6, var7, var9, var10, var4, var5, var0 * var0);
        if (var11 == null) {
            return null;
        }

        if (var3) {
            return var11;
        }

        class_243 var12 = var11.method_17782().method_5829().method_992(var7, var9).orElse(var11.method_17782().method_19538());
        class_3965 var13 = mc.field_1687 != null
            ? mc.field_1687.method_17742(new class_3959(var7, var12, class_3960.field_17558, class_242.field_1347, mc.field_1724))
            : null;
        return id_9483(var7, var12, var13) ? null : var11;
    }

    public static class_3966 id_9489(double var0, Cls_356 var2, boolean var3) {
        return id_9487(var0, var2, var3, x -> Cls_613.id_9476((class_1297)x), 0.0F);
    }
}
