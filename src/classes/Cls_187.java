package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1303;
import net.minecraft.class_1542;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2478;
import net.minecraft.class_2596;
import net.minecraft.class_2680;
import net.minecraft.class_2848;
import net.minecraft.class_2879;
import net.minecraft.class_2885;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4050;
import net.minecraft.class_638;
import net.minecraft.class_7204;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_2828.class_2830;
import net.minecraft.class_2828.class_2831;
import net.minecraft.class_2848.class_2849;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class Cls_187 {
    private static class_310 mc = class_310.method_1551();
    private static List id_3573 = new java.util.concurrent.CopyOnWriteArrayList<>();
    public static Map<class_2338, Long> id_3574 = new java.util.concurrent.ConcurrentHashMap<>();
    public static float[] id_3123 = new float[0];
    public static Boolean id_3575;
    public static Float id_3576;
    private static final int id_3577 = 1546094096;
    private static final int id_3578 = -569734110;

    public static void id_3581() {
        id_3123 = null;
        id_3575 = null;
        id_3576 = null;
    }

    public static boolean id_3582(class_2338 var0, class_3965 var1, boolean var2) {
        if (var1 != null && mc.field_1687 != null && mc.field_1761 != null && mc.field_1724 != null) {
            class_2680 var3 = mc.field_1687.method_8320(var1.method_17777());
            if ((var3.method_26215() || var3.method_51176()) && !id_3574.containsKey(var1.method_17777())) {
                return false;
            }

            boolean var4 = id_3509(mc.field_1687.method_8320(var1.method_17777()).method_26204()) && !mc.field_1724.method_5715();
            if (var4) {
                mc.field_1724.field_3944.method_52787(new class_2848(mc.field_1724, class_2849.field_12979));
            }

            id_3583(seq -> id_3584(var1, seq));
            id_3574.put(var0, System.currentTimeMillis());
            if (var4) {
                mc.field_1724.field_3944.method_52787(new class_2848(mc.field_1724, class_2849.field_12984));
            }

            if (var2) {
                mc.field_1724.method_6104(class_1268.field_5808);
            }

            return true;
        } else {
            return false;
        }
    }

    public static float[] id_1224(class_243 var0, class_243 var1) {
        double var2 = var1.field_1352 - var0.field_1352;
        double var4 = (var1.field_1351 - var0.field_1351) * -1.0;
        double var6 = var1.field_1350 - var0.field_1350;
        double var8 = class_3532.method_15355((float)(var2 * var2 + var6 * var6));
        float var10 = (float)class_3532.method_15338(Math.toDegrees(Math.atan2(var6, var2)) - 90.0);
        float var11 = (float)class_3532.method_15350(class_3532.method_15338(Math.toDegrees(Math.atan2(var4, var8))), -90.0, 90.0);
        float var12 = class_3532.method_15393(var10 - mc.field_1724.method_36454());
        var10 = mc.field_1724.method_36454() + var12;
        return new float[]{var10, var11};
    }

    public static boolean id_3585(class_2338 var0, Cls_670 var1, boolean var2) {
        return id_3586(var0, var1, var2, true);
    }

    public static boolean Cls_309(class_2338 var0, Cls_670 var1, boolean var2) {
        class_3965 var3 = id_3587(var0, var1, var2);
        if (var3 != null && mc.field_1687 != null && mc.field_1761 != null && mc.field_1724 != null) {
            boolean var4 = id_3509(mc.field_1687.method_8320(var3.method_17777()).method_26204()) && !mc.field_1724.method_5715();
            if (var4) {
                Cls_430.Cls_598(new class_2848(mc.field_1724, class_2849.field_12979));
            }

            Cls_430.id_3510(seq -> id_3588(var3, seq));
            id_3574.put(var0, System.currentTimeMillis());
            Cls_430.Cls_598(new class_2879(class_1268.field_5808));
            if (var4) {
                Cls_430.Cls_598(new class_2848(mc.field_1724, class_2849.field_12984));
            }

            return true;
        } else {
            return false;
        }
    }

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private static class_238 Cls_334(class_2350 var0) {
        return switch (var0) {
            case field_11036 -> new class_238(0.15000000596046448, 1.0, 0.15000000596046448, 0.8500000238418579, 1.0, 0.8500000238418579);
            case field_11033 -> new class_238(0.15000000596046448, 0.0, 0.15000000596046448, 0.8500000238418579, 0.0, 0.8500000238418579);
            case field_11034 -> new class_238(1.0, 0.15000000596046448, 0.15000000596046448, 1.0, 0.8500000238418579, 0.8500000238418579);
            case field_11039 -> new class_238(0.0, 0.15000000596046448, 0.15000000596046448, 0.0, 0.8500000238418579, 0.8500000238418579);
            case field_11043 -> new class_238(0.15000000596046448, 0.15000000596046448, 0.0, 0.8500000238418579, 0.8500000238418579, 0.0);
            case field_11035 -> new class_238(0.15000000596046448, 0.15000000596046448, 1.0, 0.8500000238418579, 0.8500000238418579, 1.0);
        };
    }

    public static boolean id_2653(class_2338 var0, Cls_801 var1, Cls_670 var2, Cls_526 var3) {
        return id_3591(var0, var1, var2, var3, true);
    }

    public static void id_3592() {
        long var0 = System.currentTimeMillis();
        id_3574.entrySet().removeIf(entry -> id_3595(var0, entry));
    }

    public static float id_3562(class_243 var0) {
        double var1 = 0.0;
        double var3 = 0.0;
        double var5 = 0.0;
        float var7 = 0.0F;

        if (mc.field_1724 == null) {
            var7 = 3.4028235E38F;
        } else {
            var1 = var0.field_1352 - mc.field_1724.method_23317();
            var3 = var0.field_1350 - id_3596(mc.field_1724);
            var5 = var0.field_1351 - (id_3597(mc.field_1724) + mc.field_1724.method_18381(id_3598(mc.field_1724)));
            var7 = (float)(var1 * var1 + var3 * var3 + var5 * var5);
        }

        return var7;
    }

    public static class_243 id_2172(class_1297 var0) {
        if (id_3599()) {
            throw null;
        } else {
            return var0.method_19538().method_1031(0.0, id_3600(var0, var0.method_18376()), 0.0);
        }
    }

    public static class_243 id_3601(class_2350 var0, class_2338 var1, float var2, float var3) {
        class_238 var4 = Cls_334(var0);
        double var5 = (var4.field_1323 + var4.field_1320) / 2.0;
        double var7 = (var4.field_1322 + var4.field_1325) / 2.0;
        double var9 = (var4.field_1321 + var4.field_1324) / 2.0;
        class_243 var11 = new class_243(var1.method_10263() + var5, var1.method_10264() + var7, var1.method_10260() + var9);
        if (!id_3602(var11, var1, var0, var2, var3)) {
            return var11;
        }

        if (var4.field_1320 - var4.field_1323 == 0.0) {
            for (double var12 = var4.field_1322; var12 < var4.field_1325; var12 += 0.10000000149011612) {
                for (double var14 = var4.field_1321; var14 < var4.field_1324; var14 += 0.10000000149011612) {
                    class_243 var16 = new class_243(var1.method_10263() + var4.field_1323, var1.method_10264() + var12, var1.method_10260() + var14);
                    if (!id_3602(var16, var1, var0, var2, var3)) {
                        return var16;
                    }
                }
            }
        }

        if (var4.field_1325 - var4.field_1322 == 0.0) {
            for (double var17 = var4.field_1323; var17 < var4.field_1320; var17 += 0.10000000149011612) {
                for (double var19 = var4.field_1321; var19 < var4.field_1324; var19 += 0.10000000149011612) {
                    class_243 var21 = new class_243(var1.method_10263() + var17, var1.method_10264() + var4.field_1322, var1.method_10260() + var19);
                    if (!id_3602(var21, var1, var0, var2, var3)) {
                        return var21;
                    }
                }
            }
        }

        if (var4.field_1324 - var4.field_1321 == 0.0) {
            for (double var18 = var4.field_1323; var18 < var4.field_1320; var18 += 0.10000000149011612) {
                for (double var20 = var4.field_1322; var20 < var4.field_1325; var20 += 0.10000000149011612) {
                    class_243 var22 = new class_243(var1.method_10263() + var18, var1.method_10264() + var20, var1.method_10260() + var4.field_1321);
                    if (!id_3602(var22, var1, var0, var2, var3)) {
                        return var22;
                    }
                }
            }
        }

        return null;
    }

    public static void id_3583(class_7204 var0) {
        Cls_430.id_3510(var0);
    }

    public static float[] Cls_784(class_243 var0) {
        return id_3603(id_2172(mc.field_1724), var0);
    }

    public static void id_0613(float var0, float var1) {
        id_3123 = new float[]{
            var0, class_3532.method_15363(var1, -90.0F, 90.0F)
        };
        id_3576 = var0;
    }

    public static boolean id_3605(class_2338 var0) {
        if (mc.field_1687 == null) {
            return false;
        }

        class_2680 var1 = id_3606(mc.field_1687, var0);
        if (var1.method_26204() instanceof class_2478) {
            return false;
        }

        String var2 = id_3607(var1.method_26204().getClass());
        if (var2.contains("SignBlock") || var2.contains(id_3608("䁓♵\uef60諅", -15450525, 1101925546, id_3609(999931995) ^ -281231823))) {
            return false;
        }

        if (id_3610(var1)) {
            return true;
        }

        Long var3 = (Long)id_3574.get(var0);
        if (var3 == null) {
            return false;
        }

        long var4 = Cls_496() - var3;
        if (var4 > (250L)) {
            if (mc.field_1687.method_8320(var0).method_45474()) {
                id_3574.remove(var0);
            }

            return false;
        } else {
            return true;
        }
    }

    public static class_3965 id_3587(class_2338 var0, Cls_670 var1, boolean var2) {
        if (mc.field_1687 != null && mc.field_1724 != null) {
            id_3592();
            if (!var2) {
                for (class_1297 var4 : new ArrayList<class_1297>(mc.field_1687.method_18467(class_1297.class, new class_238(var0)))) {
                    if (!(var4 instanceof class_1542) && !(var4 instanceof class_1303)) {
                        return null;
                    }
                }
            }

            if (!mc.field_1687.method_8320(var0).method_45474()) {
                return null;
            }

            if (var1 == Cls_670.id_3611) {
                return id_3612.id_3613(new class_3959(id_2172(mc.field_1724), var0.method_46558(), class_3960.field_17558, class_242.field_1348, mc.field_1724), var0);
            }

            ArrayList var17 = id_3614(var0);
            Iterator var18 = var17.iterator();

            id_2946 var5;
            List var6;
            do {
                if (!var18.hasNext()) {
                    return null;
                }

                var5 = (id_2946)var18.next();
                if (var1 == Cls_670.Cls_576) {
                    break;
                }

                var6 = id_3615(var0);
                if (var6.isEmpty()) {
                    return null;
                }
            } while (!var6.contains(var5.id_3616));

            class_3965 var19 = null;
            if (var1 == Cls_670.id_3617) {
                class_243 var7 = id_3601(var5.id_3616, var5.id_3618, 0.0F, 6.0F);
                if (var7 != null) {
                    return new class_3965(var7, var5.id_3616, var5.id_3618, false);
                }
            } else {
                double var20 = (Math.random() - 0.5) * 0.02;
                double var9 = (Math.random() - 0.5) * 0.02;
                double var11 = (Math.random() - 0.5) * 0.02;
                int var13 = var5.id_3616.method_62675().method_10263();
                int var14 = var5.id_3616.method_62675().method_10264();
                int var15 = var5.id_3616.method_62675().method_10260();
                class_243 var16 = new class_243(
                    var5.id_3618.method_10263() + 0.5 + var13 * 0.5 + (var13 == 0 ? var20 : 0.0),
                    var5.id_3618.method_10264() + 0.5 + var14 * 0.5 + (var14 == 0 ? var9 : 0.0),
                    var5.id_3618.method_10260() + 0.5 + var15 * 0.5 + (var15 == 0 ? var11 : 0.0)
                );
                var19 = new class_3965(var16, var5.id_3616, var5.id_3618, false);
            }

            return var19;
        } else {
            return null;
        }
    }

    private static class_2596 id_3584(class_3965 var0, int var1) {
        return new class_2885(class_1268.field_5808, var0, var1);
    }

    public static boolean id_3619(class_2338 var0, Cls_670 var1, boolean var2, boolean var3) {
        class_3965 var4 = id_3587(var0, var1, var2);
        return id_3582(var0, var4, var3);
    }

    public static float[] id_3603(class_243 var0, class_243 var1) {
        double var2 = var1.field_1352 - var0.field_1352;
        double var4 = (var1.field_1351 - var0.field_1351) * -1.0;
        double var6 = var1.field_1350 - var0.field_1350;
        double var8 = class_3532.method_15355((float)(var2 * var2 + var6 * var6));
        float var10 = (float)class_3532.method_15338(Math.toDegrees(Math.atan2(var6, var2)) - 90.0);
        float var11 = (float)class_3532.method_15350(class_3532.method_15338(Math.toDegrees(Math.atan2(var4, var8))), -90.0, 90.0);
        float var12 = Cls_009.id_0282();
        float var13 = var10 - mc.field_1724.method_36454();
        float var14 = var11 - mc.field_1724.method_36455();
        var13 = class_3532.method_15393(var13);
        var13 = Math.round(var13 / var12) * var12;
        var14 = Math.round(var14 / var12) * var12;
        return new float[]{mc.field_1724.method_36454() + var13, mc.field_1724.method_36455() + var14};
    }

    public static boolean id_3620(class_2338 var0, Cls_670 var1, boolean var2) {
        return id_3619(var0, var1, var2, true);
    }

    public static boolean id_3591(class_2338 var0, Cls_801 var1, Cls_670 var2, Cls_526 var3, boolean var4) {
        return id_3621(var0, var1, var2, var3, var4, true);
    }

    private static class_2596 id_3622(class_3965 var0, int var1) {
        return new class_2885(class_1268.field_5808, var0, var1);
    }

    public static boolean id_3623(class_2338 var0, Cls_801 var1, Cls_670 var2, Cls_526 var3, int var4, boolean var5, boolean var6, boolean var7) {
        if (mc.field_1724 != null && mc.field_1761 != null) {
            int var8 = mc.field_1724.method_31548().field_7545;
            if (var4 != -1) {
                boolean var9 = id_3621(var0, var1, var2, var3, var6, var7);

                return var9;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    private static class_2596 id_3624(class_3965 var0, int var1) {
        return new class_2885(class_1268.field_5808, var0, var1);
    }

    public static boolean id_3621(class_2338 var0, Cls_801 var1, Cls_670 var2, Cls_526 var3, boolean var4, boolean var5) {
        class_3965 var6 = id_3587(var0, var2, var4);
        if (var6 != null && mc.field_1687 != null && mc.field_1761 != null && mc.field_1724 != null) {
            boolean var7 = mc.field_1724.method_5624();
            boolean var8 = id_3509(mc.field_1687.method_8320(var6.method_17777()).method_26204()) && !mc.field_1724.method_5715();
            if (var1 == Cls_801.id_3625) {
                float[] var13 = id_3626(var6.method_17784());
                float var10 = mc.field_1724.method_36454();
                float var11 = mc.field_1724.method_36455();
                mc.field_1724.method_36456(var13[0]);
                mc.field_1724.method_36457(var13[1]);
                if (var8) {
                    mc.field_1724.field_3944.method_52787(new class_2848(mc.field_1724, class_2849.field_12979));
                }

                id_3583(seq -> id_3627(var6, seq));
                id_3574.put(var0, System.currentTimeMillis());
                if (var8) {
                    mc.field_1724.field_3944.method_52787(new class_2848(mc.field_1724, class_2849.field_12984));
                }

                mc.field_1724.method_36456(var10);
                mc.field_1724.method_36457(var11);
                if (var5) {
                    mc.field_1724.method_6104(class_1268.field_5808);
                }

                return true;
            } else if (var1 == Cls_801.id_3628) {
                float[] var12 = Cls_784(var6.method_17784());
                if (var7) {
                    mc.field_1724.field_3944.method_52787(new class_2848(mc.field_1724, class_2849.field_12985));
                }

                if (var8) {
                    mc.field_1724.field_3944.method_52787(new class_2848(mc.field_1724, class_2849.field_12979));
                }

                mc.field_1724
                    .field_3944
                    .method_52787(
                        new class_2830(
                            mc.field_1724.method_23317(),
                            mc.field_1724.method_23318(),
                            mc.field_1724.method_23321(),
                            var12[0],
                            var12[1],
                            mc.field_1724.method_24828(),
                            mc.field_1724.field_5976
                        )
                    );
                id_3583(seq -> id_3624(var6, seq));
                id_3574.put(var0, System.currentTimeMillis());
                mc.field_1724
                    .field_3944
                    .method_52787(
                        new class_2830(
                            mc.field_1724.method_23317(),
                            mc.field_1724.method_23318(),
                            mc.field_1724.method_23321(),
                            mc.field_1724.method_36454(),
                            mc.field_1724.method_36455(),
                            mc.field_1724.method_24828(),
                            mc.field_1724.field_5976
                        )
                    );
                if (var8) {
                    mc.field_1724.field_3944.method_52787(new class_2848(mc.field_1724, class_2849.field_12984));
                }

                if (var7) {
                    mc.field_1724.field_3944.method_52787(new class_2848(mc.field_1724, class_2849.field_12981));
                }

                if (var5) {
                    mc.field_1724.method_6104(class_1268.field_5808);
                }

                return true;
            } else {
                if (var7) {
                    mc.field_1724.field_3944.method_52787(new class_2848(mc.field_1724, class_2849.field_12985));
                }

                if (var8) {
                    mc.field_1724.field_3944.method_52787(new class_2848(mc.field_1724, class_2849.field_12979));
                }

                float[] var9 = Cls_784(var6.method_17784());
                switch (var1.ordinal()) {
                    case 1:
                        mc.field_1724.field_3944.method_52787(new class_2831(var9[0], var9[1], mc.field_1724.method_24828(), mc.field_1724.field_5976));
                    case 0:
                    default:
                        if (var3 == Cls_526.id_3629) {
                            mc.field_1761.method_2896(mc.field_1724, class_1268.field_5808, var6);
                        } else if (var3 == Cls_526.id_3630) {
                            id_3583(seq -> id_3631(var6, seq));
                        }

                        id_3574.put(var0, System.currentTimeMillis());
                        if (var8) {
                            mc.field_1724.field_3944.method_52787(new class_2848(mc.field_1724, class_2849.field_12984));
                        }

                        if (var7) {
                            mc.field_1724.field_3944.method_52787(new class_2848(mc.field_1724, class_2849.field_12981));
                        }

                        if (var5) {
                            mc.field_1724.method_6104(class_1268.field_5808);
                        }

                        return true;
                }
            }
        } else {
            return false;
        }
    }

    public static boolean id_3632(class_2338 var0, Cls_670 var1, boolean var2) {
        return id_3633(var0, var1, var2) != null;
    }

    private static class_2596 id_3588(class_3965 var0, int var1) {
        return new class_2885(class_1268.field_5808, var0, var1);
    }

    private static class_2596 id_3627(class_3965 var0, int var1) {
        return new class_2885(class_1268.field_5808, var0, var1);
    }

    private static class_2596 id_3631(class_3965 var0, int var1) {
        return new class_2885(class_1268.field_5808, var0, var1);
    }

    public static boolean id_3634(class_2338 var0, Cls_801 var1, Cls_670 var2, Cls_526 var3, int var4, boolean var5, boolean var6) {
        return id_3623(var0, var1, var2, var3, var4, var5, var6, true);
    }

    public static class_3965 id_3633(class_2338 var0, Cls_670 var1, boolean var2) {
        id_3592();
        if (id_3574.containsKey(var0)) {
            long var3 = System.currentTimeMillis() - (Long)id_3574.get(var0);
            if (var3 <= 50L || mc.field_1687 == null || !mc.field_1687.method_8320(var0).method_45474()) {
                return null;
            }

            id_3574.remove(var0);
        }

        return id_3587(var0, var1, var2);
    }

    private static boolean id_3602(class_243 var0, class_2338 var1, class_2350 var2, float var3, float var4) {
        class_3959 var5 = new class_3959(id_2172(mc.field_1724), var0, class_3960.field_17558, class_242.field_1348, mc.field_1724);
        class_3965 var6 = mc.field_1687.method_17742(var5);
        float var7 = id_3562(var0);
        return var6 != null && var6.method_17783() == class_240.field_1332 && !var6.method_17777().equals(var1) && var7 > var3 * var3
            ? true
            : var7 > var4 * var4;
    }

    public static ArrayList id_3614(class_2338 var0) {
        ArrayList var1 = new ArrayList();
        if (mc.field_1687 == null) {
            return var1;
        }

        id_3592();
        if (id_3605(var0.method_10069(0, -1, 0))) {
            var1.add(new id_2946(var0.method_10069(0, -1, 0), class_2350.field_11036));
        }

        if (id_3605(var0.method_10069(0, 1, 0))) {
            var1.add(new id_2946(var0.method_10069(0, 1, 0), class_2350.field_11033));
        }

        if (id_3605(var0.method_10069(-1, 0, 0))) {
            var1.add(new id_2946(var0.method_10069(-1, 0, 0), class_2350.field_11034));
        }

        if (id_3605(var0.method_10069(1, 0, 0))) {
            var1.add(new id_2946(var0.method_10069(1, 0, 0), class_2350.field_11039));
        }

        if (id_3605(var0.method_10069(0, 0, 1))) {
            var1.add(new id_2946(var0.method_10069(0, 0, 1), class_2350.field_11043));
        }

        if (id_3605(var0.method_10069(0, 0, -1))) {
            var1.add(new id_2946(var0.method_10069(0, 0, -1), class_2350.field_11035));
        }

        return var1;
    }

    public static List id_3615(class_2338 var0) {
        ArrayList var1 = new ArrayList();
        if (mc.field_1724 == null) {
            return var1;
        }

        class_243 var2 = var0.method_46558();
        class_243 var3 = id_2172(mc.field_1724);
        double var4 = var3.field_1352 - var2.method_1031(0.5, 0.0, 0.0).field_1352;
        double var6 = var3.field_1352 - var2.method_1031(-0.5, 0.0, 0.0).field_1352;
        double var8 = var3.field_1350 - var2.method_1031(0.0, 0.0, 0.5).field_1350;
        double var10 = var3.field_1350 - var2.method_1031(0.0, 0.0, -0.5).field_1350;
        double var12 = var3.field_1351 - var2.method_1031(0.0, 0.5, 0.0).field_1351;
        double var14 = var3.field_1351 - var2.method_1031(0.0, -0.5, 0.0).field_1351;
        if (var4 > 0.0 && id_3605(var0.method_10067())) {
            var1.add(class_2350.field_11034);
        }

        if (var6 < 0.0 && id_3605(var0.method_10078())) {
            var1.add(class_2350.field_11039);
        }

        if (var8 > 0.0 && id_3605(var0.method_10095())) {
            var1.add(class_2350.field_11035);
        }

        if (var10 < 0.0 && id_3605(var0.method_10072())) {
            var1.add(class_2350.field_11043);
        }

        if (var12 < 0.0 && id_3605(var0.method_10084())) {
            var1.add(class_2350.field_11033);
        }

        if (var14 > 0.0 && id_3605(var0.method_10074())) {
            var1.add(class_2350.field_11036);
        }

        return var1;
    }

    public static boolean id_3509(class_2248 var0) {
        if (id_3573.contains(var0)) {
            return true;
        }

        if (var0 instanceof class_2478) {
            return true;
        }

        String var1 = var0.getClass().getSimpleName();
        return var1.contains("SignBlock") || var1.contains("Sign");
    }

    private static boolean id_3595(long var0, Entry var2) {
        if (var0 - (Long)var2.getValue() > (750L)) {
            return true;
        } else {
            return mc.field_1687 == null ? false : !mc.field_1687.method_8320((class_2338)var2.getKey()).method_45474();
        }
    }

    private static String id_3607(Class var0) {
        return var0.getSimpleName();
    }

    private static class_2680 id_3606(class_638 var0, class_2338 var1) {
        return var0.method_8320(var1);
    }

    private static float id_3600(class_1297 var0, class_4050 var1) {
        return var0.method_18381(var1);
    }

    private static int id_3609(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_3608(String var0, int var1, int var2, int var3) {
        return id_3635(var0, var1, var2, var3);
    }

    private static double id_3597(class_746 var0) {
        return var0.method_23318();
    }

    private static String[] t65sm6pacg(String var0) {
        return var0.split("\u0004\u001b", -1);
    }

    private static long Cls_496() {
        return System.currentTimeMillis();
    }

    private static class_4050 id_3598(class_746 var0) {
        return var0.method_18376();
    }

    private static double id_3596(class_746 var0) {
        return var0.method_23321();
    }

    public static boolean id_3636(class_2338 var0, Cls_801 var1, Cls_670 var2, Cls_526 var3, int var4, boolean var5) {
        return id_3634(var0, var1, var2, var3, var4, var5, true);
    }

    public static float[] id_3637(class_2338 var0, Cls_670 var1, boolean var2) {
        class_3965 var3 = id_3587(var0, var1, var2);
        return var3 != null ? Cls_784(var3.method_17784()) : null;
    }

    private static String id_3635(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 1971701509) + id_3577 ^ Integer.reverse(var2 + var5 * -835656521), 25) - id_3578);
        }

        return new String(var4);
    }

    public static float[] id_3626(class_243 var0) {
        return id_1224(id_2172(mc.field_1724), var0);
    }

    private static boolean id_3599() {
        return Cls_834.id_0025();
    }

    private static boolean id_3610(class_2680 var0) {
        return var0.method_51367();
    }

    public static boolean id_3586(class_2338 var0, Cls_670 var1, boolean var2, boolean var3) {
        class_3965 var4 = id_3587(var0, var1, var2);
        if (var4 != null && mc.field_1687 != null && mc.field_1761 != null && mc.field_1724 != null) {
            boolean var5 = id_3509(mc.field_1687.method_8320(var4.method_17777()).method_26204()) && !mc.field_1724.method_5715();
            if (var5) {
                mc.field_1724.field_3944.method_52787(new class_2848(mc.field_1724, class_2849.field_12979));
            }

            float[] var6 = Cls_784(var4.method_17784());
            mc.field_1724
                .field_3944
                .method_52787(
                    new class_2830(
                        mc.field_1724.method_23317(),
                        mc.field_1724.method_23318(),
                        mc.field_1724.method_23321(),
                        var6[0],
                        var6[1],
                        mc.field_1724.method_24828(),
                        mc.field_1724.field_5976
                    )
                );
            id_3583(seq -> id_3622(var4, seq));
            id_3574.put(var0, System.currentTimeMillis());
            if (var5) {
                mc.field_1724.field_3944.method_52787(new class_2848(mc.field_1724, class_2849.field_12984));
            }

            if (var3) {
                mc.field_1724.method_6104(class_1268.field_5808);
            }

            return true;
        } else {
            return false;
        }
    }
}
