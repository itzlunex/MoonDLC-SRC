package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2833;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_2828.class_2829;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

@ModuleInfo(name = "Boat Tp", category = ModuleCategory.id_2773, desc = "Teleports player and boat to looked block on key press")
public class BoatTpModule extends ModuleBase {
    public final Cls_095 id_2819 = new Cls_095(this, "Tele".concat("port Key")).id_1937(-1);
    public final Cls_366 id_2820 = new Cls_366(this, "Range")
        .id_0154(Float.intBitsToFloat(2053991562 + -961375370))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(1989368196 ^ 1989376057, 17)))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(1301596640 ^ 496290240, 25)))
        .id_0157(Float.intBitsToFloat(Integer.reverse(-202873800) ^ 1592661967));
    public final Cls_366 id_2821 = new Cls_366(this, "Step Size")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(-1257799474 ^ -190349106))
        .id_0156(Float.intBitsToFloat(479384296 ^ 596824808))
        .id_0157(Float.intBitsToFloat(Integer.reverse(413659939) ^ -2049972968));
    private final Cls_255<Cls_757> id_2822 = this::id_2823;
    private static final int id_2824 = 112925214;
    private static final int id_2825 = -628429150;
    private static final int id_2826 = -18996468;
    private static final int id_1592 = -1624532736;
    private static final int mvew199g = 953068366;
    private static final int newntjl = -1471657810;



    private static class_2338 id_2827(class_3965 var0) {
        int var1 = -229131347;
        var1 = Integer.rotateLeft(var1 * 444994555, 17) ^ 598514967;
        int var2 = var1 ^ 239611539;
        if ((var2 ^ var1) != 239611539) {
            int var10000 = (-65039042 ^ var1) + -2073066047;
        }

        return var0.method_17777();
    }

    private static CallSite id_2828(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1577671751;
            var15 = Integer.rotateLeft(var15 * 236202857, 20) ^ -1412767244;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 10);
            var15 = var4 ^ var15;
            int var16 = var15 ^ 346738354;
            if ((var16 ^ var15) != 346738354) {
                int var10000 = (-1252233973 ^ var15) - 477540951;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_2826 ^ var1.hashCode()) + var5 + id_1592 + var8 ^ id_2826, 24) + id_1592);
            }

            String[] var9 = id_0169(new String(var7));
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

    private static CallSite e6zum1lil2(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ mvew199g ^ var1.hashCode() ^ var5 + newntjl + var8 * -689186587) + mvew199g) ^ newntjl);
            }

            String[] var9 = csrv44p5mspw(new String(var7));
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

    private static String[] id_0169(String var0) {
        int var5 = -1512073913;
        var5 = Integer.rotateLeft(var5 * 1364542781, 9) ^ -1699900051;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -2047698857;
        if ((var6 ^ var5) != -2047698857) {
            int var10000 = (539823376 ^ var5) - 1464421094;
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

    private static class_310 id_2829() {
        int var0 = id_2830.id_2831(1613629807);
        int var1 = var0 ^ 2107693707;
        if ((var1 ^ var0) != 2107693707) {
            int var10000 = Integer.rotateLeft(495899620 ^ var0, 6) - -1733736489;
        }

        return class_310.method_1551();
    }

    private static String id_2832(String var0, int var1, int var2, int var3) {
        int var6 = 769236829;
        var6 = Integer.rotateLeft(var6 * 2086684257, 6) ^ -280113117;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = Integer.rotateRight(var2 ^ var6, 22);
        int var7 = var6 ^ 821409672;
        if ((var7 ^ var6) != 821409672) {
            int var10000 = (489433301 ^ var6) + 1152461652;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 671689750) + id_2824 ^ Integer.reverse(var2 + var5 * -37515153), 14) - id_2825);
        }

        return new String(var4);
    }

    private static class_243 id_2833(class_746 var0) {
        int var1 = 1824364617;
        var1 = Integer.rotateLeft(var1 * 1704171721, 25) ^ 156159331;
        int var2 = var1 ^ 1550304871;
        if ((var2 ^ var1) != 1550304871) {
            int var10000 = (819617326 ^ var1) + 595085491;
        }

        return var0.method_33571();
    }

    private class_243 id_2834(double var1) {
        int var10 = id_2830.id_2831(1064970472);
        var10 = Integer.rotateRight(System.identityHashCode(this) ^ var10, 23);
        int var11 = var10 ^ -1987723153;
        if ((var11 ^ var10) != -1987723153) {
            int var10000 = Integer.rotateRight(-1224742777 ^ var10, 9) - 760924052;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            class_310 var3 = id_2829();
            if (var3.field_1724 == null) {
                return null;
            } else {
                class_243 var4 = id_2833(var3.field_1724);
                class_243 var5 = var3.field_1724.method_5828(1.0F);
                class_243 var6 = var4.method_1019(var5.method_1021(var1));
                class_3965 var7 = var3.field_1687.method_17742(new class_3959(var4, var6, class_3960.field_17558, class_242.field_1348, var3.field_1724));
                if (var7 != null && var7.method_17783() == class_240.field_1332) {
                    class_2338 var8 = id_2827(var7);
                    class_2338 var9 = var8.method_10093(var7.method_17780());
                    return class_243.method_24955(var9);
                } else {
                    return null;
                }
            }
        }
    }

    private void id_2823(Cls_757 var1) {
        int var19 = 411675490;
        var19 = Integer.rotateLeft(var19 * -561883019, 15) ^ 220801265;
        var19 = Integer.rotateLeft(System.identityHashCode(this) ^ var19, 10);
        var19 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var19, 16);
        int var20 = var19 ^ -1912816525;
        if ((var20 ^ var19) != -1912816525) {
            int var10000 = (-1787488495 ^ var19) + 1255272370;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (var1.id_2835() == 1 && this.id_2819.id_1934() != -1 && var1.id_2836() == this.id_2819.id_1934()) {
                class_1297 var2 = mc.field_1724.method_5854();
                if (var2 != null) {
                    class_243 var3 = this.id_2834(this.id_2820.id_0175());
                    if (var3 != null) {
                        class_243 var4 = var2.method_19538();
                        double var5 = var4.method_1022(var3);
                        double var7 = this.id_2821.id_0175();
                        int var9 = (int)Math.ceil(var5 / var7);

                        for (int var10 = 1; var10 <= var9; var10++) {
                            double var11 = (double)var10 / var9;
                            double var13 = var4.field_1352 + (var3.field_1352 - var4.field_1352) * var11;
                            double var15 = var4.field_1351 + (var3.field_1351 - var4.field_1351) * var11;
                            double var17 = var4.field_1350 + (var3.field_1350 - var4.field_1350) * var11;
                            var2.method_5814(var13, var15, var17);
                            mc.field_1724.method_5814(var13, var15, var17);
                            mc.field_1724
                                .field_3944
                                .method_52787(new class_2833(var2.method_19538(), var2.method_36454(), var2.method_36455(), var2.method_24828()));
                            mc.field_1724.field_3944.method_52787(new class_2829(var13, var15, var17, true, false));
                        }

                        id_0847.id_0848(class_2561.method_30163("Â§a[BoatTp] Teleported " + String.format("%.1f", var5) + " blocks."));
                    } else {
                        id_0847.id_0848(class_2561.method_30163("Â§c[BoatTp] Cannot find ta".concat("rget block to teleport to.")));
                    }
                } else {
                    id_0847.id_0848(class_2561.method_30163("Â§c[BoatTp] You must be in a ".concat("boat/vehicle to teleport.")));
                }
            }
        }
    }

    private static String[] csrv44p5mspw(String var0) {
        return var0.split("\u0006\u000e", -1);
    }
}
