package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_2960;
import us.movy.moondlc.Moondlc;

public class Cls_496 implements Cls_412 {
    private static final Cls_740 id_3586 = new Cls_740(500L, Cls_546.id_8789);
    private static boolean id_0172;
    private static boolean id_6811;
    private static boolean id_8383;
    private final Cls_255<Cls_757> id_8384 = Cls_496::id_8385;
    private final Cls_255<Cls_166> Cls_510 = Cls_496::id_7834;
    private static final int Cls_152 = -328780068;
    private static final int id_8386 = -1578209006;
    private static final int ndlkkwk1zrk = -187563994;
    private static final int f9dwhb8g1 = -1147128514;

    public Cls_496() {
        Moondlc.getInstance().getEventManager().id_3618(this);
    }



    private static void id_7834(Cls_166 var0) {
        int var5 = -1211369863;
        var5 = Integer.rotateLeft(var5 * 1662426509, 12) ^ 626364209;
        int var6 = var5 ^ 1158872339;
        if ((var6 ^ var5) != 1158872339) {
            int var10000 = (-220656790 ^ var5) - -639903390;
        }

        if (id_3586.id_0228() == 1.0 && !id_0172) {
            id_0172 = true;
        }

        id_3586.id_0255(id_0172 ? 0.0F : 1.0F);
        if (id_3586.id_0228() != 0.0F || !id_0172) {
            float var1 = Float.intBitsToFloat(-462312579 - -1591104643);
            float var2 = (mc.method_22683().method_4486() - var1) / 2.0F;
            float var3 = (mc.method_22683().method_4502() - var1) / 2.0F;
            class_2960 var4 = Moondlc.id("icons/poshalko.png");
            var0.id_3160().drawTexture(var4, var2, var3, var1, var1, Cls_312.id_1988.id_0249(Float.intBitsToFloat(-880489236 - -2012885780) * id_3586.id_0228()));
        }
    }

    private static CallSite dryev93195dfy(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ ndlkkwk1zrk ^ var1.hashCode()) + var5 + f9dwhb8g1 + var8 ^ ndlkkwk1zrk, 14) + f9dwhb8g1
                );
            }

            String[] var9 = og5uhgx9k(new String(var7));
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

    private static String[] og5uhgx9k(String var0) {
        return var0.split("\u0007\u0014", -1);
    }

    private static String id_8387(String var0, int var1, int var2, int var3) {
        int var6 = -597425896;
        var6 = Integer.rotateLeft(var6 * -705465467, 11) ^ 1808280419;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = Integer.rotateRight(var3 ^ var6, 26);
        int var7 = var6 ^ -2054087900;
        if ((var7 ^ var6) != -2054087900) {
            int var10000 = (1509235260 ^ var6) - -1005127694;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -799742445 ^ var2 ^ var5 * -7831087 ^ Cls_152, 16) ^ id_8386);
        }

        return new String(var4);
    }

    private static void id_8385(Cls_757 var0) {
        int var3 = -1484537578;
        var3 = Integer.rotateLeft(var3 * -491804393, 24) ^ -247430464;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        int var4 = var3 ^ -1153952340;
        if ((var4 ^ var3) != -1153952340) {
            int var10000 = (482071738 ^ var3) - -782474783;
        }

        int var1 = var0.id_2836();
        int var2 = var0.id_2835();
        if (var1 == (1442774849 ^ 1442774811)) {
            id_6811 = var2 != 0;
        } else if (var1 == (Integer.reverse(482764686) ^ 1910924142)) {
            id_8383 = var2 != 0;
        }

        if (id_6811 && id_8383) {
            id_0172 = false;
            id_3586.id_0255(1.0F);
        }
    }
}
