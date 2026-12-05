package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.class_2960;
import net.minecraft.class_3300;
import us.movy.moondlc.Moondlc;

public class Cls_712 implements SimpleSynchronousResourceReloadListener {
    private static final int id_4780 = 1574843066;
    private static final int id_10516 = 598986102;
    private static final int tpfrfz8a7c = -1790452376;
    private static final int svhqjl17w02 = -167642357;

    public Cls_712(Moondlc var1) {
    }



    public void method_14491(class_3300 var1) {
        int var2 = -1947930070;
        var2 = Integer.rotateLeft(var2 * -1591336501, 10) ^ 1208501931;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 11);
        int var3 = var2 ^ -1704021433;
        if ((var3 ^ var2) != -1704021433) {
            int var10000 = (294273133 ^ var2) - -346287297;
        }

        id_10517(id_10518());
        Cls_733.id_7020();
        id_0050();
    }

    private static String id_9235(String var0, int var1, int var2, int var3) {
        int var6 = Cls_792.id_8690(1116976442);
        var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 10);
        var6 = var1 ^ var6;
        int var7 = var6 ^ -311649020;
        if ((var7 ^ var6) != -311649020) {
            int var10000 = (Integer.rotateRight(-1342232514 ^ var6, 8) - 1413709501) * -1342232513;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1602553082 ^ var2 ^ var5 * 190426957 ^ id_4780, 20) ^ id_10516);
        }

        return new String(var4);
    }

    private static String id_10350(String var0, int var1, int var2, int var3) {
        int var4 = Cls_792.id_8690(-216657626);
        var4 = var3 ^ var4;
        int var5 = var4 ^ 1808661477;
        if ((var5 ^ var4) != 1808661477) {
            int var10000 = Integer.rotateRight(-1730417981 ^ var4, 6) + -2030105384;
        }

        return id_9235(var0, var1, var2, var3);
    }

    public class_2960 getFabricId() {
        int var1 = Cls_792.id_8690(1142596290);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 60896934;
        if ((var2 ^ var1) != 60896934) {
            int var10000 = Integer.rotateLeft(1203475556 ^ var1, 11) - -1273718953;
        }

        return id_4026("after_shader_load");
    }

    private static void id_0050() {
        int var0 = -774399034;
        var0 = Integer.rotateLeft(var0 * -593509011, 16) ^ 1495752435;
        int var1 = var0 ^ -369648761;
        if ((var1 ^ var0) != -369648761) {
            int var10000 = (941621313 ^ var0) + 458078384;
        }

        Cls_603.id_9382();
    }

    private static class_2960 id_4026(String var0) {
        int var1 = Cls_792.id_8690(2000848142);
        int var2 = var1 ^ -2073374134;
        if ((var2 ^ var1) != -2073374134) {
            int var10000 = Integer.rotateLeft(-215460028 ^ var1, 17) - 1983918199;
        }

        return Moondlc.id(var0);
    }

    private static String[] vb2pi0397fqs(String var0) {
        return var0.split("\u0003\u0018", -1);
    }

    private static CallSite hmvrogj7e(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ tpfrfz8a7c ^ var1.hashCode()) + var5 + svhqjl17w02 + var8 ^ tpfrfz8a7c, 10) + svhqjl17w02
                );
            }

            String[] var9 = vb2pi0397fqs(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static void id_10517(Cls_535 var0) {
        int var1 = -2133407834;
        var1 = Integer.rotateLeft(var1 * -1533838647, 23) ^ -1291031943;
        int var2 = var1 ^ 1235121638;
        if ((var2 ^ var1) != 1235121638) {
            int var10000 = (-917982656 ^ var1) - -941031318;
        }

        var0.id_5301();
    }

    private static Cls_535 id_10518() {
        int var0 = Cls_792.id_8690(-1972014569);
        int var1 = var0 ^ -229042414;
        if ((var1 ^ var0) != -229042414) {
            int var10000 = Integer.rotateLeft(2016175365 ^ var0, 18) - -1849828650;
            var10000 = (int)(-4999335094287799473L ^ var0 ^ 7710306710517766380L);
        }

        return Cls_535.id_5300();
    }
}
