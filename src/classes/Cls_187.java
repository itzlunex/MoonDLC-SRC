package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1303;
import net.minecraft.class_1542;
import net.minecraft.class_2246;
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
    private static final int id_3579 = 2058831895;
    private static final int id_3580 = -377963144;
    private static final int wnmkyf00yd = 1091395361;
    private static final int sp18e26el2t = 918660214;



    public static void id_3581() {
        int var0 = -1619573604;
        var0 = Integer.rotateLeft(var0 * -2049898427, 14) ^ -1797897123;
        int var1 = var0 ^ 1053834672;
        if ((var1 ^ var0) != 1053834672) {
            int var10000 = (-1582859988 ^ var0) + 1029528917;
        }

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

    private static String[] id_3589(String var0) {
        int var5 = -1524763789;
        var5 = Integer.rotateLeft(var5 * 855716747, 5) ^ -871741772;
        int var6 = var5 ^ 43959181;
        if ((var6 ^ var5) != 43959181) {
            int var10000 = (-1484574466 ^ var5) - -1464957639;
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
        int var2 = id_3593.id_3594(-1778944766);
        int var3 = var2 ^ 1096382866;
        if ((var3 ^ var2) != 1096382866) {
            int var10000 = (Integer.rotateLeft(-726791024 ^ var2, 13) + -982440789) * -726791023;
        }

        long var0 = System.currentTimeMillis();
        id_3574.entrySet().removeIf(entry -> id_3595(var0, entry));
    }

    public static float id_3562(class_243 var0) {
        double var1 = 0.0;
        double var3 = 0.0;
        double var5 = 0.0;
        float var7 = 0.0F;
        int var10 = 0;
        int var8 = 1834387152;
        var8 = Integer.rotateLeft(var8 * 579161173, 19) ^ -2066683531;
        int var9 = (int)(850170638 + var8 ^ 6842160105192335452L ^ 6842160105192335452L);

        while (true) {
            var10 = var9 - var8;
            if (var10 == -1235060111) {
                int var10000 = Integer.rotateRight(1212686374 ^ var8, 12) - -988183595;
                var9 = (int)(393725010 + var8 ^ -6458315435730385286L ^ -6458315435730385286L);
                var10000 = (Integer.rotateLeft(-1587605923 ^ var8, 7) - -1897898882) * -1587605923;
                var10000 = (int)(7200587714080861007L ^ var8 ^ -4778175056180581878L);
                var9 = -17691466 + var8;
                var10000 = (Integer.rotateLeft(352351185 ^ var8, 5) + -1888770678) * 352351185;
                var10000 = (int)(-2904014803350262961L ^ var8 ^ 5091463527201768116L);
                var9 = (int)(850170638 + var8 ^ 2920767876465511550L ^ 2920767876465511550L);
                var10 -= 4;
            } else if (var10 != 1102733972) {
                int var46 = Integer.rotateRight(-1952960149 ^ var8, 4) + -338978000;
                if (var10 != 1984108601) {
                    switch (var10) {
                        case -1722806609:
                            var46 = (Integer.rotateLeft(-814265355 ^ var8, 12) - 600822246) * -814265355;
                            var46 = (int)(992451940729547599L ^ var8 ^ 3954304621290829402L);

                            try {
                                if ((-1491080248854270637L ^ var8 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var9 = (int)(850170638 + var8 ^ 1681628218937905345L ^ 1681628218937905345L);
                            } catch (UnsupportedOperationException var13) {
                                var9 = (int)(850170638 + var8 ^ -1010922649127306516L ^ -1010922649127306516L);
                            }
                            break;
                        case -1720569153:
                            var46 = (Integer.rotateLeft(-1682475472 ^ var8, 6) + -543887605) * -1682475471;
                            var9 = (int)(850170638 + var8 ^ -3831875404209013758L ^ -3831875404209013758L);
                            var10++;
                            break;
                        case -1615385199:
                            var46 = (Integer.rotateLeft(-534643148 ^ var8, 15) - 679176071) * -534643147;
                            var9 = -16609129 + var8;
                            var46 = Integer.rotateLeft(218577416 ^ var8, 4) + -1740790221;

                            try {
                                var10 -= 5;
                                if ((-5964414386734715609L ^ var8 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var9 = 850170638 + var8 + -522383567 - -522383567;
                            } catch (UnsupportedOperationException var14) {
                                var9 = Integer.reverse(Integer.reverse(850170638 + var8));
                            }

                            var10--;
                            break;
                        case -1452927920:
                            var46 = Integer.rotateRight(1269799466 ^ var8, 12) + 782322257;

                            try {
                                var9 = 850170638 + var8 + 977101770 - 977101770;
                            } catch (ArithmeticException var11) {
                                var9 = 850170638 + var8 + -1957184907 - -1957184907;
                            }

                            var10 -= 3;
                            break;
                        case -1243976288:
                            return var7;
                        case -990338581:
                            var46 = Integer.rotateRight(422722350 ^ var8, 6) - 292735437;
                            var9 = (int)(-834858652 + var8 ^ 6218095969871304291L ^ 6218095969871304291L);
                            var46 = Integer.rotateRight(-232475697 ^ var8, 17) - 1456432460;
                            var9 = Integer.reverse(Integer.reverse(850170638 + var8));
                            var46 = Integer.rotateLeft(383553768 ^ var8, 5) + -921490605;
                            var10 -= 5;
                            break;
                        case -591362677:
                            var46 = Integer.rotateRight(601491234 ^ var8, 7) + 1539603545;
                            var9 = (int)(850170638 + var8 ^ -3110227871732830560L ^ -3110227871732830560L);
                            var46 = Integer.rotateRight(1505354319 ^ var8, 14) - -505411892;
                            break;
                        case -465274066:
                            var46 = (Integer.rotateLeft(-451426051 ^ var8, 15) - -1036061218) * -451426051;
                            var46 = (int)(2856802514124467023L ^ var8 ^ 3526462656690643611L);
                            var9 = -1126190742 + var8;
                            var46 = (Integer.rotateRight(-1600862442 ^ var8, 7) - 1986116325) * -1600862441;

                            try {
                                if ((-8328830404120247221L ^ var8 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var9 = Integer.reverse(Integer.reverse(850170638 + var8));
                            } catch (IllegalStateException var12) {
                                var9 = 850170638 + var8 + 546184320 - 546184320;
                            }

                            var10 += 2;
                            break;
                        case 800427893:
                            var46 = Integer.rotateRight(2039135119 ^ var8, 18) - -1138076276;
                            var9 = 850170638 + var8 + -1482888955 - -1482888955;
                            var46 = (Integer.rotateRight(544010686 ^ var8, 7) - -242293443) * 544010687;
                            var10 += 3;
                            break;
                        case 802927893:
                            var46 = (Integer.rotateRight(1087790815 ^ var8, 11) - -564978628) * 1087790815;
                            var9 = -1813617513 + var8 + 2111918289 - 2111918289;
                            var46 = Integer.rotateRight(-1723592122 ^ var8, 6) - -1818503755;
                            var9 = 850170638 + var8 + 1141910611 - 1141910611;
                            var10--;
                            break;
                        case 850170638:
                            var46 = (Integer.rotateLeft(-2113937455 ^ var8, 3) + -1034307190) * -2113937455;
                            var46 = (int)(4849657632842378063L ^ var8 ^ 2209159765684726603L);
                            if (mc.field_1724 == null) {
                                var46 = (int)(-2832761806026350345L ^ var8 ^ -488066952816223055L);
                                var9 = Integer.reverse(Integer.reverse(1741074873 + var8));
                                var10 -= 5;
                            } else {
                                try {
                                    var10 += 3;
                                    if ((1763747056340027171L ^ var8 | 1L) == 0L) {
                                        throw new IllegalArgumentException();
                                    }

                                    var9 = 1984108601 + var8 + -1772758498 - -1772758498;
                                } catch (IllegalArgumentException var16) {
                                    var9 = Integer.reverse(Integer.reverse(1984108601 + var8));
                                }

                                var10 += 5;
                            }
                            break;
                        case 1741074873:
                            var46 = (Integer.rotateRight(930729822 ^ var8, 9) - -1138902115) * 930729823;
                            var7 = Float.intBitsToFloat(-1382925688 + -772946569);

                            try {
                                var10 += 2;
                                var9 = (int)(-1243976288 + var8 ^ 7992380477264084303L ^ 7992380477264084303L);
                            } catch (IllegalStateException var15) {
                                var9 = -1243976288 + var8 ^ -852924772 ^ -852924772;
                            }

                            var10 += 5;
                            break;
                        default:
                            var46 = (Integer.rotateLeft(-908720528 ^ var8, 12) + 1967679179) * -908720527;
                            var9 = Integer.reverse(Integer.reverse(850170638 + var8));
                    }
                } else {
                    var46 = (Integer.rotateLeft(1152151537 ^ var8, 11) + 1430203754) * 1152151537;
                    var46 = (int)(-8782369140740134065L ^ var8 ^ 9144703191835255276L);
                    var1 = var0.field_1352 - mc.field_1724.method_23317();
                    var3 = var0.field_1350 - id_3596(mc.field_1724);
                    var5 = var0.field_1351 - (id_3597(mc.field_1724) + mc.field_1724.method_18381(id_3598(mc.field_1724)));
                    var7 = (float)(var1 * var1 + var3 * var3 + var5 * var5);
                    var9 = 2029542625 + var8;
                    var46 = Integer.rotateRight(-632005082 ^ var8, 14) - 1955923413;
                    var9 = (int)(-1243976288 + var8 ^ 501657575465702430L ^ 501657575465702430L);
                }
            } else {
                int var73 = (Integer.rotateLeft(1988623228 ^ var8, 17) - 1591022399) * 1988623229;
                var9 = (int)(-1933822244 + var8 ^ -2963368146984186288L ^ -2963368146984186288L);
                var73 = Integer.rotateRight(393945519 ^ var8, 5) - -599346324;
                var9 = 850170638 + var8;
                var73 = Integer.rotateRight(-696680341 ^ var8, 13) + -49009616;
                var10 += 3;
            }
        }
    }

    public static class_243 id_2172(class_1297 var0) {
        try {
            int var1 = -1543409684;
            var1 = Integer.rotateLeft(var1 * 1900953955, 7) ^ 476680497;
            var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 24);
            int var2 = var1 ^ -88518710;
            if ((var2 ^ var1) != -88518710) {
                int var10000 = (1589125158 ^ var1) + -1008276010;
            }

            if ((689 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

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
        int var1 = id_3593.id_3594(1839238462);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 481924964;
        if ((var2 ^ var1) != 481924964) {
            int var10000 = (Integer.rotateRight(1897470554 ^ var1, 17) + -1234710495) * 1897470555;
        }

        Cls_430.id_3510(var0);
    }

    public static float[] Cls_784(class_243 var0) {
        return id_3603(id_2172(mc.field_1724), var0);
    }

    public static void id_0613(float var0, float var1) {
        int var2 = -1234893226;
        var2 = Integer.rotateLeft(var2 * -2039761233, 14) ^ -812541749;
        var2 = Integer.rotateRight(Float.floatToIntBits(var0) ^ var2, 15);
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ -219670466;
        if ((var3 ^ var2) != -219670466) {
            int var10000 = (1150099048 ^ var2) + -964135242;
        }

        id_3123 = new float[]{
            var0, class_3532.method_15363(var1, id_3604(975761606 - 2004152518), Float.intBitsToFloat(Integer.rotateLeft(1221499225 ^ 1212936537, 7)))
        };
        id_3576 = var0;
    }

    public static boolean id_3605(class_2338 var0) {
        int var6 = id_3593.id_3594(-1368940117);
        int var7 = var6 ^ 721105137;
        if ((var7 ^ var6) != 721105137) {
            int var10000 = (Integer.rotateRight(-2070113958 ^ var6, 3) + 324221217) * -2070113957;
        }

        if (mc.field_1687 == null) {
            return false;
        }

        class_2680 var1 = id_3606(mc.field_1687, var0);
        if (var1.method_26204() instanceof class_2478) {
            return false;
        }

        String var2 = id_3607(var1.method_26204().getClass());
        if (var2.contains("SignBlock") || var2.contains(id_3608("䁓♵\uef60諅", -1342353232 - -1326902707, 932748085 ^ 1983289247, id_3609(999931995) ^ -281231823))) {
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
        if (var4 > (4178838357107528543L ^ 4178838357107528613L)) {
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

    private static CallSite fw01uq5vn(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ wnmkyf00yd ^ var1.hashCode()) + var5 + sp18e26el2t + var8 ^ wnmkyf00yd, 15) + sp18e26el2t
                );
            }

            String[] var9 = t65sm6pacg(new String(var7));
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
                id_0432.id_3491(var4);
                boolean var9 = id_3621(var0, var1, var2, var3, var6, var7);
                if (var5) {
                    id_0432.id_3491(var8);
                }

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
        int var2 = id_3593.id_3594(1382587419);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 1011227193;
        if ((var3 ^ var2) != 1011227193) {
            int var10000 = Integer.rotateRight(1848542754 ^ var2, 16) + 1543495001;
        }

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
        int var3 = id_3593.id_3594(-200379949);
        var3 = (int)var0 ^ var3;
        var3 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var3;
        int var4 = var3 ^ 714676805;
        if ((var4 ^ var3) != 714676805) {
            int var10000 = (Integer.rotateRight(-560501866 ^ var3, 14) - -122444187) * -560501865;
        }

        if (var0 - (Long)var2.getValue() > (-5124338906743114176L ^ -5124338906743114578L)) {
            return true;
        } else {
            return mc.field_1687 == null ? false : !mc.field_1687.method_8320((class_2338)var2.getKey()).method_45474();
        }
    }

    private static float id_3604(int var0) {
        int var1 = 1240088034;
        var1 = Integer.rotateLeft(var1 * -1862903659, 22) ^ 22867675;
        var1 = Integer.rotateLeft(var0 ^ var1, 24);
        int var2 = var1 ^ 1836596523;
        if ((var2 ^ var1) != 1836596523) {
            int var10000 = (613548233 ^ var1) + -1200523413;
        }

        return Float.intBitsToFloat(var0);
    }

    private static String id_3607(Class var0) {
        int var1 = 1122585373;
        var1 = Integer.rotateLeft(var1 * 973199667, 9) ^ -251921177;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1729075330;
        if ((var2 ^ var1) != -1729075330) {
            int var10000 = (-635884445 ^ var1) - -1763929731;
        }

        return var0.getSimpleName();
    }

    private static class_2680 id_3606(class_638 var0, class_2338 var1) {
        int var2 = -762655742;
        var2 = Integer.rotateLeft(var2 * 336667507, 11) ^ 1362469399;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 9);
        int var3 = var2 ^ -2062864234;
        if ((var3 ^ var2) != -2062864234) {
            int var10000 = (1468136596 ^ var2) + -2070001822;
        }

        return var0.method_8320(var1);
    }

    private static float id_3600(class_1297 var0, class_4050 var1) {
        int var2 = 220196928;
        var2 = Integer.rotateLeft(var2 * 1694190079, 7) ^ 2098339659;
        int var3 = var2 ^ -1640658230;
        if ((var3 ^ var2) != -1640658230) {
            int var10000 = (-1825932662 ^ var2) + 996611726;
        }

        return var0.method_18381(var1);
    }

    private static int id_3609(int var0) {
        int var1 = -1564884168;
        var1 = Integer.rotateLeft(var1 * -1980831217, 10) ^ 251176983;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 597074437;
        if ((var2 ^ var1) != 597074437) {
            int var10000 = (-2127601347 ^ var1) - -2119597352;
        }

        return Integer.reverse(var0);
    }

    private static String id_3608(String var0, int var1, int var2, int var3) {
        int var4 = -1885069484;
        var4 = Integer.rotateLeft(var4 * 1803351979, 16) ^ 414272961;
        var4 = var1 ^ var4;
        var4 = Integer.rotateLeft(var2 ^ var4, 5);
        int var5 = var4 ^ -1196222875;
        if ((var5 ^ var4) != -1196222875) {
            int var10000 = (924256561 ^ var4) + -1066929762;
        }

        return id_3635(var0, var1, var2, var3);
    }

    private static double id_3597(class_746 var0) {
        int var1 = 1781448533;
        var1 = Integer.rotateLeft(var1 * -1637873955, 12) ^ -681758908;
        int var2 = var1 ^ 1807926423;
        if ((var2 ^ var1) != 1807926423) {
            int var10000 = (32275394 ^ var1) + 872466411;
        }

        return var0.method_23318();
    }

    private static String[] t65sm6pacg(String var0) {
        return var0.split("\u0004\u001b", -1);
    }

    private static CallSite id_1048(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1928448717;
            var15 = Integer.rotateLeft(var15 * 915782207, 17) ^ 1775270144;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 26);
            var15 = Integer.rotateRight(var4 ^ var15, 3);
            int var16 = var15 ^ -835517835;
            if ((var16 ^ var15) != -835517835) {
                int var10000 = (1128085318 ^ var15) - 1404849609;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_3579 ^ var1.hashCode() ^ var5 + id_3580 + var8 * -56246933) + id_3579) ^ id_3580);
            }

            String[] var9 = id_3589(new String(var7));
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

    private static long Cls_496() {
        int var0 = id_3593.id_3594(1527298511);
        int var1 = var0 ^ -626741703;
        if ((var1 ^ var0) != -626741703) {
            int var10000 = (Integer.rotateRight(-2119428106 ^ var0, 3) - -1204517371) * -2119428105;
        }

        return System.currentTimeMillis();
    }

    private static class_4050 id_3598(class_746 var0) {
        int var1 = 222127310;
        var1 = Integer.rotateLeft(var1 * 982956863, 8) ^ -729206858;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -583691865;
        if ((var2 ^ var1) != -583691865) {
            int var10000 = (-804719255 ^ var1) + -867373596;
        }

        return var0.method_18376();
    }

    private static double id_3596(class_746 var0) {
        int var1 = -1088121604;
        var1 = Integer.rotateLeft(var1 * -1936067727, 28) ^ 1092146930;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1988587408;
        if ((var2 ^ var1) != -1988587408) {
            int var10000 = (912000140 ^ var1) + 2055426578;
        }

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
        int var6 = -1729675371;
        var6 = Integer.rotateLeft(var6 * 239594797, 28) ^ 2008249505;
        var6 = Integer.rotateRight(var3 ^ var6, 8);
        int var7 = var6 ^ 706126605;
        if ((var7 ^ var6) != 706126605) {
            int var10000 = (-1292788584 ^ var6) - 1436865953;
        }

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
        int var0 = 1214763053;
        var0 = Integer.rotateLeft(var0 * -214400871, 14) ^ -1140808560;
        int var1 = var0 ^ -340626569;
        if ((var1 ^ var0) != -340626569) {
            int var10000 = (-1546280102 ^ var0) - -862487660;
        }

        return Cls_834.id_0025();
    }

    private static boolean id_3610(class_2680 var0) {
        int var1 = 1538470342;
        var1 = Integer.rotateLeft(var1 * 655519661, 26) ^ -1699987391;
        int var2 = var1 ^ -311337645;
        if ((var2 ^ var1) != -311337645) {
            int var10000 = (-1228772203 ^ var1) + 663707290;
        }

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
