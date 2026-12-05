package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10142;
import net.minecraft.class_1296;
import net.minecraft.class_1309;
import net.minecraft.class_1421;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Hit Marker", category = ModuleCategory.Cls_213, desc = "Draws a cube attached to the hit position")
public class HitMarkerModule extends ModuleBase {
    private final Cls_575 id_9491 = new Cls_575(this, "Style");
    private final Cls_743 id_9492 = new Cls_743(this.id_9491, "Filled");
    private final Cls_743 id_9493 = new Cls_743(this.id_9491, "Outline");
    private final Cls_743 id_9494 = new Cls_743(this.id_9491, "Mixed").id_1416();
    private final Cls_575 id_1207 = new Cls_575(this, "Color");
    private final Cls_743 id_9495 = new Cls_743(this.id_1207, "Theme").id_1416();
    private final Cls_743 id_4662 = new Cls_743(this.id_1207, "Custom");
    private final Cls_743 id_9496 = new Cls_743(this.id_1207, "Rainbow");
    private final Cls_019 id_8167 = new Cls_019(this, "Targets");
    private final Cls_658 id_9497 = new Cls_658(this.id_8167, "Players").id_0577();
    private final Cls_658 id_2644 = new Cls_658(this.id_8167, "Mobs").id_0577();
    private final Cls_658 Cls_135 = new Cls_658(this.id_8167, "Animals").id_0577();
    private final Cls_208 id_3770 = new Cls_208(this, "Custom Color", this::id_9498)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(-1732066992) ^ 1241269017),
                Float.intBitsToFloat(Integer.rotateLeft(1043442475 ^ 527149867, 1)),
                Float.intBitsToFloat(1374626893 - 251601997),
                Float.intBitsToFloat(962262981 + 170133563)
            )
        );
    private final Cls_366 id_4306 = new Cls_366(this, "Lifetime")
        .id_0154(Float.intBitsToFloat(449916220 + 675599044))
        .id_0155(Float.intBitsToFloat(-1968267392 + -1165172608))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-1324169170 ^ 554879146, 23)))
        .id_0157(Float.intBitsToFloat(-1209929241 - 1940287975))
        .id_4266("ms");
    private final Cls_366 id_6005 = new Cls_366(this, "Size")
        .id_0154(Float.intBitsToFloat(Integer.reverse(570501270) ^ 1412912974))
        .id_0155(Float.intBitsToFloat(Integer.reverse(-1568182417) ^ -906567355))
        .id_0156(Float.intBitsToFloat(1641180942 ^ 1576122372))
        .id_0157(Float.intBitsToFloat(-77036204 - -1119572406));
    private final Cls_366 id_9499 = new Cls_366(this, "Grow")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-522874836 ^ -525823956, 7)))
        .id_0156(Float.intBitsToFloat(417016070 ^ 620297740))
        .id_0157(Float.intBitsToFloat(705344674 + 320414312));
    private final Cls_366 NoHurtCamModule = new Cls_366(this, "Opacity")
        .id_0154(Float.intBitsToFloat(Integer.reverse(-1345619173) ^ -1724984331))
        .id_0155(Float.intBitsToFloat(-647009754 + 1779406298))
        .id_0156(Float.intBitsToFloat(250731725 ^ 1313987789))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(807033876 ^ -266709896, 19)));
    private final Cls_366 id_9500 = new Cls_366(this, "Outline Width", this::Cls_502)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(-2039796148 + -1173040716))
        .id_0156(Float.intBitsToFloat(Integer.reverse(225250718) ^ 1185986224))
        .id_0157(Float.intBitsToFloat(969423525 ^ 101202597));
    private final Cls_366 id_9391 = new Cls_366(this, "Spin")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(-1697009542 ^ -647122822))
        .id_0156(Float.intBitsToFloat(1382671961 + -298444377))
        .id_0157(0.0F);
    private final Cls_214 id_9501 = new Cls_214(this, "Body Ro".concat("tation")).id_0305(true);
    private final Cls_214 id_3684 = new Cls_214(this, "Random".concat(" Rotation")).id_0305(false);
    private final Cls_214 id_9502 = new Cls_214(this, "Throug".concat("h Walls")).id_0305(false);
    private final CopyOnWriteArrayList<Cls_102> id_9503 = new CopyOnWriteArrayList<>();
    private int id_2215;
    private final Cls_255<Cls_764> id_9504 = this::id_9332;
    private final Cls_255<Cls_657> id_9306 = this::id_9505;
    private static final int PhysicsAuditorModule = 168618295;
    private static final int id_9506 = -1390123759;
    private static final int id_6827 = 1868390843;
    private static final int id_9507 = 479751648;
    private static final int ohe5tdj8j = -1435240069;
    private static final int v90nq0v = -607400025;



    @Override
    public void nc() {
        int var1 = id_4437.id_7632(87794827);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ 873369577;
        if ((var2 ^ var1) != 873369577) {
            int var10000 = Integer.rotateRight(825568098 ^ var1, 9) + -103948263;
        }

        this.id_9503.clear();
    }

    private static double id_9249(class_1309 var0) {
        int var1 = id_4437.id_7632(1109422397);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 24);
        int var2 = var1 ^ 168589669;
        if ((var2 ^ var1) != 168589669) {
            int var10000 = (Integer.rotateLeft(1210845272 ^ var1, 12) + -1045257757) * 1210845273;
        }

        return var0.method_23321();
    }

    private static double id_9240(double var0, double var2, double var4) {
        int var6 = -1043773431;
        var6 = Integer.rotateLeft(var6 * 1153257239, 23) ^ 100159627;
        var6 = Integer.rotateRight((int)Double.doubleToLongBits(var0) ^ var6, 6);
        var6 = (int)Double.doubleToLongBits(var2) ^ var6;
        int var7 = var6 ^ -1147679803;
        if ((var7 ^ var6) != -1147679803) {
            int var10000 = (2053014476 ^ var6) + -1109727418;
        }

        return class_3532.method_15350(var0, var2, var4);
    }

    private static double id_3036(double var0, double var2) {
        int var4 = 76724384;
        var4 = Integer.rotateLeft(var4 * 972780895, 19) ^ 219295522;
        int var5 = var4 ^ 1971217485;
        if ((var5 ^ var4) != 1971217485) {
            int var10000 = (1911348461 ^ var4) - 602829123;
        }

        return Math.max(var0, var2);
    }

    private static String[] ptgo7xsnbe8cy(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_9332(Cls_764 var1) {
        int var4 = id_4437.id_7632(-313092180);
        var4 = System.identityHashCode(this) ^ var4;
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = var4 ^ 1889033436;
        if ((var5 ^ var4) != 1889033436) {
            int var10000 = (Integer.rotateLeft(-1647391888 ^ var4, 6) + 543703499) * -1647391887;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null && mc.field_1687 != null && var1.id_4200() instanceof class_1309 var2) {
            if (var2 != mc.field_1724 && this.FreeLookModule(var2)) {
                this.id_9508(var2);
            }
        }
    }

    private void id_9087(class_287 var1, Matrix4f var2, float var3, int var4) {
        int var6 = id_4437.id_7632(-619563258);
        var6 = Integer.rotateRight(System.identityHashCode(this) ^ var6, 29);
        var6 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var6;
        int var7 = var6 ^ -1395127857;
        if ((var7 ^ var6) != -1395127857) {
            int var10000 = Integer.rotateLeft(2009743049 ^ var6, 17) + -2049230446;
            var10000 = (int)(-5370383177324631217L ^ var6 ^ -2551145040445913312L);
        }

        float var5 = var3 * Float.intBitsToFloat(Integer.reverse(719446423) ^ -695761068);
        this.id_9509(var1, var2, -var5, -var5, -var5, var5, -var5, -var5, var4);
        this.id_9509(var1, var2, var5, -var5, -var5, var5, -var5, var5, var4);
        this.id_9509(var1, var2, var5, -var5, var5, -var5, -var5, var5, var4);
        this.id_9509(var1, var2, -var5, -var5, var5, -var5, -var5, -var5, var4);
        this.id_9509(var1, var2, -var5, var5, -var5, var5, var5, -var5, var4);
        this.id_9509(var1, var2, var5, var5, -var5, var5, var5, var5, var4);
        this.id_9509(var1, var2, var5, var5, var5, -var5, var5, var5, var4);
        this.id_9509(var1, var2, -var5, var5, var5, -var5, var5, -var5, var4);
        this.id_9509(var1, var2, -var5, -var5, -var5, -var5, var5, -var5, var4);
        this.id_9509(var1, var2, var5, -var5, -var5, var5, var5, -var5, var4);
        this.id_9509(var1, var2, var5, -var5, var5, var5, var5, var5, var4);
        this.id_9509(var1, var2, -var5, -var5, var5, -var5, var5, var5, var4);
    }

    private static class_1937 id_4925(class_1309 var0) {
        int var1 = -82798687;
        var1 = Integer.rotateLeft(var1 * -238234727, 26) ^ 516171972;
        int var2 = var1 ^ -951366735;
        if ((var2 ^ var1) != -951366735) {
            int var10000 = (1012653072 ^ var1) - -602431267;
        }

        return var0.method_37908();
    }

    private class_243 Cls_001() {
        int var3 = 1977018346;
        var3 = Integer.rotateLeft(var3 * -469965167, 24) ^ -1608353619;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 21);
        int var4 = var3 ^ 304426924;
        if ((var4 ^ var3) != 304426924) {
            int var10000 = (1744029766 ^ var3) - 445086869;
        }

        Cls_802 var1 = Moondlc.getInstance().getRotationHandler();
        if (var1 != null && !id_9510(var1)) {
            Cls_772 var2 = var1.id_0505();
            return id_9511(this, id_9512(var2), var2.id_0029());
        } else {
            return mc.field_1724.method_5828(1.0F);
        }
    }

    private class_243 id_7272(class_1309 var1) {
        int var7 = 692158869;
        var7 = Integer.rotateLeft(var7 * 972498621, 24) ^ -1482824030;
        var7 = Integer.rotateRight(System.identityHashCode(this) ^ var7, 28);
        int var8 = var7 ^ -779456191;
        if ((var8 ^ var7) != -779456191) {
            int var10000 = (-120852268 ^ var7) + -383386225;
        }

        class_243 var2 = mc.field_1724.method_33571();
        class_243 var3 = id_9513(this);
        double var4 = id_3036(Double.longBitsToDouble(6396792407756001759L ^ 1787358189142299103L), var2.method_1022(id_1300(var1.method_5829())) + 1.0);
        class_238 var6 = id_9514(var1).method_1014(var1.method_5871() + Double.longBitsToDouble(969570417555509189L ^ 3661674751072508862L));
        return id_5571(var6, var2, id_9515(var2, var3.method_1021(var4))).orElse(id_9516(var6));
    }

    private void id_9508(class_1309 var1) {
        int var25 = -1377472040;
        var25 = Integer.rotateLeft(var25 * 1574757525, 18) ^ -751974260;
        var25 = System.identityHashCode(this) ^ var25;
        var25 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var25, 14);
        int var26 = var25 ^ -1770000158;
        if ((var26 ^ var25) != -1770000158) {
            int var10000 = (999981370 ^ var25) - 1634495509;
        }

        class_243 var2 = this.id_7272(var1);
        float var3 = var1.field_6283;
        double var4 = Math.toRadians(var3);
        double var6 = Math.cos(var4);
        double var8 = Math.sin(var4);
        double var10 = -Math.sin(var4);
        double var12 = Cls_621(var4);
        double var14 = var2.field_1352 - id_6434(var1);
        double var16 = var2.field_1350 - var1.method_23321();
        double var18 = var14 * var6 + var16 * var8;
        double var20 = var14 * var10 + var16 * var12;
        double var22 = id_9240(
            var2.field_1351 - id_9517(var1),
            Double.longBitsToDouble(-5852996692764117916L ^ -7967884663952003586L),
            Math.max(id_9518(2698292549444901274L ^ 1935381664144719872L), id_9301(var1) - Double.longBitsToDouble(-7950674831665977466L ^ -5908688879980855780L))
        );
        float var24 = id_9519(this.id_3684)
            ? (float)ThreadLocalRandom.current().nextDouble(0.0, Double.longBitsToDouble(5761230001150781941L ^ 1117596572866734581L))
            : 0.0F;
        this.id_9503.add(new Cls_102(var1, var18, var22, var20, var24, this.id_2215++, var2));
    }

    private class_243 id_0312(float var1, float var2) {
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;
        float var7 = 0.0F;
        float var8 = 0.0F;
        int var11 = 0;
        int var9 = -198853250;
        var9 = Integer.rotateLeft(var9 * 1723863405, 25) ^ 1519924306;
        var9 = Integer.rotateLeft(System.identityHashCode(this) ^ var9, 23);
        int var10 = -581958448 + var9 + 601700834 - 601700834;

        while (true) {
            var11 = var10 - var9;
            switch (var11 & 7) {
                case 0:
                    if (var11 == -581958448) {
                        int var67 = (Integer.rotateRight(1504006559 ^ var9, 14) - -547192452) * 1504006559;
                        if (!Cls_834.id_0025()) {
                            var10 = (int)(538780536 + var9 ^ -3685675593947374537L ^ -3685675593947374537L);
                            var67 = (Integer.rotateLeft(-16582512 ^ var9, 18) + -440813397) * -16582511;
                            var10 = (int)(-476415461 + var9 ^ -1229402861251748768L ^ -1229402861251748768L);
                        } else {
                            var10 = -1155794894 + var9;
                            var67 = (Integer.rotateRight(52007699 ^ var9, 3) + 1685483144) * 52007699;
                            var10 = -1079631782 + var9;
                            var11++;
                        }
                        continue;
                    }
                    break;
                case 1:
                    if (var11 == -554038903) {
                        int var64 = (Integer.rotateRight(-1546699626 ^ var9, 7) - -629803675) * -1546699625;
                        var10 = 1353152052 + var9 + -2014669243 - -2014669243;
                        var64 = Integer.rotateRight(-105612862 ^ var9, 18) + 1094213049;
                        var10 = (int)(-581958448 + var9 ^ -6102342294919737359L ^ -6102342294919737359L);
                        continue;
                    }
                    break;
                case 2:
                    if (var11 == -1079631782) {
                        int var63 = Integer.rotateRight(-279149562 ^ var9, 16) - 9542645;
                        throw null;
                    }

                    if (var11 == -856394998) {
                        int var62 = Integer.rotateRight(334500775 ^ var9, 5) - 1852833908;
                        var10 = -581958448 + var9;
                        var11 -= 4;
                        continue;
                    }
                    break;
                case 3:
                    if (var11 == -1401861965) {
                        int var58 = Integer.rotateLeft(544704773 ^ var9, 7) - -220776746;
                        var58 = (int)(-2106234128585921713L ^ var9 ^ -5548290592461002661L);
                        var10 = -1253899407 + var9 + 342443869 - 342443869;
                        var58 = (Integer.rotateRight(1244274131 ^ var9, 12) + -8963128) * 1244274131;
                        var10 = (int)(-581958448 + var9 ^ -1399440401392815903L ^ -1399440401392815903L);
                        var58 = (Integer.rotateRight(206301303 ^ var9, 4) - -2121349724) * 206301303;
                        continue;
                    }

                    if (var11 == 650424211) {
                        int var55 = (Integer.rotateRight(1686193662 ^ var9, 15) - 805640445) * 1686193663;
                        var10 = Integer.reverse(Integer.reverse(-915813669 + var9));
                        var55 = (Integer.rotateRight(-2022016361 ^ var9, 3) - 1815246724) * -2022016361;
                        var10 = -935583525 + var9 + 957676528 - 957676528;
                        var55 = Integer.rotateLeft(-1266447680 ^ var9, 9) + -531927941;
                        var10 = -581958448 + var9 + -973224517 - -973224517;
                        continue;
                    }

                    int var49 = Integer.rotateRight(-921855825 ^ var9, 12) - 1560484972;
                    if (var11 == 45115915) {
                        var49 = (Integer.rotateLeft(1120070644 ^ var9, 11) - 435696071) * 1120070645;
                        var10 = -581958448 + var9 + -627654911 - -627654911;
                        var11 += 5;
                        continue;
                    }

                    if (var11 == -476415461) {
                        var49 = (Integer.rotateRight(-1814369134 ^ var9, 5) + -337623831) * -1814369133;
                        var3 = var2 * id_9520(-1075177343 + 2091180468);
                        var4 = -var1 * Float.intBitsToFloat(id_6629(-201430922 ^ -1719175806, 7));
                        var5 = class_3532.method_15362(var4);
                        var6 = id_9521(var4);
                        var7 = class_3532.method_15362(var3);
                        var8 = id_9522(var3);
                        return new class_243(var6 * var7, -var8, var5 * var7);
                    }

                    if (var11 == 1524039979) {
                        var49 = Integer.rotateRight(1328597898 ^ var9, 12) + -1689893647;
                        var10 = -2012733366 + var9 ^ 828820992 ^ 828820992;
                        var49 = (Integer.rotateRight(-917064874 ^ var9, 12) - 1709004453) * -917064873;

                        try {
                            var11 += 5;
                            var10 = (int)(-581958448 + var9 ^ 6467804428237720932L ^ 6467804428237720932L);
                        } catch (IllegalStateException var14) {
                            var10 = -581958448 + var9;
                        }

                        var11 -= 4;
                        continue;
                    }

                    if (var11 == 1050814219) {
                        var49 = Integer.rotateLeft(-275848888 ^ var9, 16) + 111863539;

                        try {
                            if ((6625371472229134217L ^ var9 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var10 = -581958448 + var9 ^ 1330042723 ^ 1330042723;
                        } catch (IllegalArgumentException var15) {
                            var10 = Integer.reverse(Integer.reverse(-581958448 + var9));
                        }

                        var11++;
                        continue;
                    }
                    break;
                case 5:
                    if (var11 == -1396611699) {
                        int var48 = Integer.rotateLeft(-1354250652 ^ var9, 8) - 1041147223;
                        var10 = Integer.reverse(Integer.reverse(-581958448 + var9));
                        continue;
                    }

                    if (var11 == 1676110533) {
                        int var43 = (Integer.rotateLeft(1608392913 ^ var9, 14) + -1606182774) * 1608392913;
                        var43 = (int)(-7103145367338423473L ^ var9 ^ -2258411064666843384L);
                        var10 = -1250286902 + var9 + 1314364475 - 1314364475;
                        var43 = Integer.rotateRight(-276878130 ^ var9, 16) - 79957037;
                        var43 = (int)(-1185012550612229897L ^ var9 ^ 561534273057223370L);
                        var10 = 1547861756 + var9 + -1774783535 - -1774783535;
                        var43 = (int)(3858241027061843093L ^ var9 ^ -8143727433375430969L);
                        var10 = -581958448 + var9;
                        continue;
                    }

                    int var42 = (Integer.rotateRight(1496299295 ^ var9, 14) - -786117636) * 1496299295;
                    break;
                case 7:
                    if (var11 == 1067336863) {
                        int var41 = (Integer.rotateLeft(1635643420 ^ var9, 15) - -761417057) * 1635643421;

                        try {
                            var11++;
                            if ((3263950099816197097L ^ var9 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var10 = Integer.reverse(Integer.reverse(-581958448 + var9));
                        } catch (IllegalStateException var13) {
                            var10 = -581958448 + var9;
                        }

                        var11 -= 2;
                        continue;
                    }

                    if (var11 == -510758297) {
                        int var10000 = Integer.rotateRight(-697638066 ^ var9, 13) - -78699091;

                        try {
                            var11 += 2;
                            if ((1923183873205406103L ^ var9 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var10 = Integer.reverse(Integer.reverse(-581958448 + var9));
                        } catch (UnsupportedOperationException var12) {
                            var10 = -581958448 + var9 + -2059809088 - -2059809088;
                        }

                        var11 += 5;
                        continue;
                    }
            }

            int var66 = Integer.rotateRight(1481293122 ^ var9, 14) + -1251308999;
            var10 = Integer.reverse(Integer.reverse(-581958448 + var9));
        }
    }

    private void id_9523(class_287 var1, class_4587 var2, class_243 var3, Cls_102 var4, long var5, long var7, float var9) {
        Cls_204 var10 = this.id_1946(var4, var5, var7, var9);
        if (var10 != null) {
            int var11 = this.id_9524(var4.id_2023, var10.id_4069);
            var2.method_22903();
            this.id_6473(var2, var3, var4, var10);
            this.id_9087(var1, var2.method_23760().method_23761(), var10.Cls_633, var11);
            var2.method_22909();
        }
    }

    private void id_9525(class_287 var1, class_4587 var2, class_243 var3, Cls_102 var4, long var5, long var7, float var9) {
        Cls_204 var10 = this.id_1946(var4, var5, var7, var9);
        if (var10 != null) {
            int var11 = this.id_9524(var4.id_2023, var10.id_4069 * (this.id_9494.id_0328() ? 0.42F : 1.0F));
            int var12 = var11 >> 16 & 0xFF;
            int var13 = var11 >> 8 & 0xFF;
            int var14 = var11 & 0xFF;
            int var15 = var11 >> 24 & 0xFF;
            var2.method_22903();
            this.id_6473(var2, var3, var4, var10);
            this.Cls_759(var1, var2.method_23760().method_23761(), var10.Cls_633, var12, var13, var14, var15);
            var2.method_22909();
        }
    }

    private class_243 id_9526(Cls_102 var1, float var2) {
        int var24 = 1600435833;
        var24 = Integer.rotateLeft(var24 * -497767415, 17) ^ -402905369;
        var24 = System.identityHashCode(this) ^ var24;
        int var25 = var24 ^ -1459321816;
        if ((var25 ^ var24) != -1459321816) {
            int var10000 = (-161467823 ^ var24) + -540407416;
        }

        class_1309 var3 = var1.Cls_321;
        if (var3 != null && !id_4560(var3) && id_4925(var3) == mc.field_1687) {
            double var4 = class_3532.method_16436(var2, var3.field_6014, var3.method_23317());
            double var6 = class_3532.method_16436(var2, var3.field_6036, var3.method_23318());
            double var8 = class_3532.method_16436(var2, var3.field_5969, id_9249(var3));
            float var10 = class_3532.method_17821(var2, var3.field_6220, var3.field_6283);
            double var11 = Math.toRadians(var10);
            double var13 = id_9527(var11);
            double var15 = Math.sin(var11);
            double var17 = -id_7500(var11);
            double var19 = Math.cos(var11);
            double var21 = class_3532.method_15350(
                var1.id_2020,
                Double.longBitsToDouble(-3993482802598121532L ^ -634947701901886529L),
                Math.max(
                    Double.longBitsToDouble(-3359181268209972838L ^ -1241391996533416479L),
                    var3.method_17682() - Double.longBitsToDouble(-4738868795232011285L ^ -9108427916870602864L)
                )
            );
            class_243 var23 = new class_243(var4 + var13 * var1.id_2019 + var17 * var1.id_2021, var6 + var21, var8 + var15 * var1.id_2019 + var19 * var1.id_2021);
            var1.id_2025 = var23;
            var1.id_2026 = var10;
            return var23;
        } else {
            return var1.id_2025;
        }
    }

    private void Cls_759(class_287 var1, Matrix4f var2, float var3, int var4, int var5, int var6, int var7) {
        int var9 = -1271469342;
        var9 = Integer.rotateLeft(var9 * -1100142583, 22) ^ -959131903;
        var9 = System.identityHashCode(this) ^ var9;
        var9 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var9, 10);
        int var10 = var9 ^ -686966649;
        if ((var10 ^ var9) != -686966649) {
            int var10000 = (1664832101 ^ var9) + 16607461;
        }

        float var8 = var3 * Float.intBitsToFloat(Integer.rotateLeft(785488203 ^ 757176651, 4));
        id_9528(
            this,
            var1,
            var2,
            -var8,
            -var8,
            var8,
            var8,
            -var8,
            var8,
            var8,
            var8,
            var8,
            -var8,
            var8,
            var8,
            id_9529(this, var4, Float.intBitsToFloat(Integer.rotateLeft(-426311636 ^ 2095585717, 7))),
            this.id_9530(var5, Float.intBitsToFloat(-821855284 - -1888047361)),
            this.id_9530(var6, Float.intBitsToFloat(Integer.reverse(400904842) ^ 1858497317)),
            var7
        );
        id_9531(
            this,
            var1,
            var2,
            var8,
            -var8,
            -var8,
            -var8,
            -var8,
            -var8,
            -var8,
            var8,
            -var8,
            var8,
            var8,
            -var8,
            this.id_9530(var4, Float.intBitsToFloat(Integer.rotateLeft(1621205543 ^ 1622045223, 10))),
            id_9532(this, var5, Float.intBitsToFloat(-1007002708 - -2068161620)),
            this.id_9530(var6, Float.intBitsToFloat(Integer.rotateLeft(517692066 ^ 517690738, 18))),
            var7
        );
        this.id_9533(
            var1,
            var2,
            -var8,
            -var8,
            -var8,
            -var8,
            -var8,
            var8,
            -var8,
            var8,
            var8,
            -var8,
            var8,
            -var8,
            id_4022(this, var4, Float.intBitsToFloat(-275359153 ^ -789111327)),
            this.id_9530(var5, Float.intBitsToFloat(156944340 ^ 909869178)),
            this.id_9530(var6, Float.intBitsToFloat(Integer.rotateLeft(-943710545 ^ -1501056880, 24))),
            var7
        );
        this.id_9533(
            var1,
            var2,
            var8,
            -var8,
            var8,
            var8,
            -var8,
            -var8,
            var8,
            var8,
            -var8,
            var8,
            var8,
            var8,
            this.id_9530(var4, Float.intBitsToFloat(Integer.reverse(425770503) ^ -552172665)),
            this.id_9530(var5, Float.intBitsToFloat(Integer.rotateLeft(1666469963 ^ 849848051, 12))),
            this.id_9530(var6, Float.intBitsToFloat(Integer.rotateLeft(-791584509 ^ -995255123, 14))),
            var7
        );
        this.id_9533(
            var1,
            var2,
            -var8,
            var8,
            var8,
            var8,
            var8,
            var8,
            var8,
            var8,
            -var8,
            -var8,
            var8,
            -var8,
            this.id_9530(var4, Float.intBitsToFloat(2072696436 + -1005833271)),
            this.id_9530(var5, Float.intBitsToFloat(1063876681 + 2986484)),
            this.id_9530(var6, Float.intBitsToFloat(210968858 ^ 855911207)),
            var7
        );
        this.id_9533(
            var1,
            var2,
            -var8,
            -var8,
            -var8,
            var8,
            -var8,
            -var8,
            var8,
            -var8,
            var8,
            -var8,
            -var8,
            var8,
            this.id_9530(var4, Float.intBitsToFloat(Integer.rotateLeft(-1665016316 ^ 434253807, 12))),
            this.id_9530(var5, Float.intBitsToFloat(Integer.reverse(-1444300922) ^ 1592995783)),
            this.id_9530(var6, Float.intBitsToFloat(Integer.reverse(1386824423) ^ -665047784)),
            var7
        );
    }

    private void id_6473(class_4587 var1, class_243 var2, Cls_102 var3, Cls_204 var4) {
        var1.method_22904(var4.id_0503.field_1352 - var2.field_1352, var4.id_0503.field_1351 - var2.field_1351, var4.id_0503.field_1350 - var2.field_1350);
        if (this.id_9501.id_0179()) {
            var1.method_22907(class_7833.field_40716.rotationDegrees(-var4.id_4070));
        }

        if (var4.id_4071 != 0.0F) {
            var1.method_22907(class_7833.field_40716.rotationDegrees(var4.id_4071));
        }

        var3.id_2026 = var4.id_4070;
    }

    private Cls_204 id_1946(Cls_102 var1, long var2, long var4, float var6) {
        float var7 = class_3532.method_15363((float)(var2 - var1.id_2024) / (float)var4, 0.0F, 1.0F);
        float var8 = 1.0F - (float)Math.pow(1.0F - var7, 3.0);
        float var9 = (float)Math.pow(1.0F - var7, 1.35);
        if (var9 <= 0.01F) {
            return null;
        }

        class_243 var10 = this.id_9526(var1, var6);
        if (var10 == null) {
            return null;
        }

        float var11 = class_3532.method_15363(this.NoHurtCamModule.id_0175() / 255.0F * var9, 0.0F, 1.0F);
        float var12 = this.id_6005.id_0175() + this.id_9499.id_0175() * var8;
        float var13 = var1.id_2026;
        float var14 = var1.id_2022 + this.id_9391.id_0175() * ((float)(var2 - var1.id_2024) / 1000.0F);
        return new Cls_204(var10, var12, var11, var13, var14);
    }

    private int id_9524(int var1, float var2) {
        try {
            int var5 = -1307228683;
            var5 = Integer.rotateLeft(var5 * 679982595, 9) ^ -798863594;
            var5 = System.identityHashCode(this) ^ var5;
            var5 = Integer.rotateRight(var1 ^ var5, 14);
            int var6 = var5 ^ -862230094;
            if ((var6 ^ var5) != -862230094) {
                int var10000 = (2123246663 ^ var5) + 427670246;
            }

            if ((334 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        Cls_349 var3;
        if (this.id_9496.id_0328()) {
            float var4 = (float)(
                    (System.currentTimeMillis() / (-15631645261279878L ^ -15631645261279882L) + var1 * (3546088621462283392L ^ 3546088621462283419L))
                        % (1410535481493415594L ^ 1410535481493415874L)
                )
                / Float.intBitsToFloat(-410918588 ^ -1539972796);
            var3 = Cls_349.id_0686(var4, Float.intBitsToFloat(Integer.rotateLeft(-600682346 ^ 532796808, 4)), 1.0F);
        } else if (this.id_4662.id_0328()) {
            var3 = this.id_3770.id_0337();
        } else {
            var3 = Cls_312.AutoToolModule();
        }

        return var3.id_0249(
                class_3532.method_15363(
                    var2 * Float.intBitsToFloat(Integer.rotateLeft(-1094382856 ^ 2126846503, 18)), 0.0F, Float.intBitsToFloat(346162473 - -786234071)
                )
            )
            .Cls_623();
    }

    private void id_9533(
        class_287 var1,
        Matrix4f var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        float var14,
        int var15,
        int var16,
        int var17,
        int var18
    ) {
        int var19 = id_4437.id_7632(-673613904);
        var19 = Integer.rotateRight(System.identityHashCode(this) ^ var19, 24);
        var19 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var19;
        int var20 = var19 ^ 650475753;
        if ((var20 ^ var19) != 650475753) {
            int var10000 = (Integer.rotateLeft(-249819303 ^ var19, 17) + 918780674) * -249819303;
            var10000 = (int)(3724091393419045711L ^ var19 ^ -4631808068291016052L);
        }

        var1.method_22918(var2, var3, var4, var5).method_1336(var15, var16, var17, var18);
        var1.method_22918(var2, var6, var7, var8).method_1336(var15, var16, var17, var18);
        var1.method_22918(var2, var9, var10, var11).method_1336(var15, var16, var17, var18);
        var1.method_22918(var2, var12, var13, var14).method_1336(var15, var16, var17, var18);
    }

    private void id_9509(class_287 var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
        int var10 = id_4437.id_7632(-480870974);
        var10 = Integer.rotateLeft(System.identityHashCode(this) ^ var10, 19);
        var10 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var10;
        int var11 = var10 ^ 1214185783;
        if ((var11 ^ var10) != 1214185783) {
            int var10000 = (Integer.rotateLeft(-1425441547 ^ var10, 8) - -1165770522) * -1425441547;
            var10000 = (int)(7618914951730883407L ^ var10 ^ 6404262818580364966L);
        }

        var1.method_22918(var2, var3, var4, var5).method_39415(var9);
        var1.method_22918(var2, var6, var7, var8).method_39415(var9);
    }

    private int id_9530(int var1, float var2) {
        int var3 = 0;
        int var6 = 0;
        int var4 = 776624072;
        var4 = Integer.rotateLeft(var4 * 128862011, 17) ^ 1283044624;
        var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 28);
        var4 = var1 ^ var4;
        int var5 = (int)(var4 ^ -438826841 ^ -4412073225558853442L ^ -4412073225558853442L);

        while (true) {
            var6 = var5 ^ var4;
            if (var6 > -961546115) {
                if (var6 > -92201359) {
                    if (var6 > 147179125) {
                        if (var6 == 185842017) {
                            int var41 = (Integer.rotateRight(1574469855 ^ var4, 14) - 1637169724) * 1574469855;
                            var5 = Integer.reverse(Integer.reverse(var4 ^ -2066715548));
                            var41 = Integer.rotateRight(366204802 ^ var4, 5) + -1459308551;

                            try {
                                var5 = (var4 ^ -438826841) + 1306573294 - 1306573294;
                            } catch (IllegalArgumentException var10) {
                                var5 = (int)(var4 ^ -438826841 ^ 4593016561378313944L ^ 4593016561378313944L);
                            }

                            var6 += 4;
                            continue;
                        }

                        if (var6 == 1004810411) {
                            int var37 = (Integer.rotateLeft(-17334891 ^ var4, 18) - -464137146) * -17334891;
                            var37 = (int)(4343110134844943183L ^ var4 ^ 6494334811127797082L);
                            var5 = (int)(var4 ^ 520241862 ^ 1459466924975362206L ^ 1459466924975362206L);
                            var37 = (Integer.rotateRight(-892553962 ^ var4, 12) - -1826124571) * -892553961;
                            var5 = (int)(var4 ^ -1510185393 ^ 9009621580933763669L ^ 9009621580933763669L);
                            var37 = (Integer.rotateRight(207389270 ^ var4, 4) - -2087622747) * 207389271;
                            var5 = var4 ^ -438826841;
                            var6--;
                            continue;
                        }

                        int var10000 = (Integer.rotateRight(1134606931 ^ var4, 11) + 886320968) * 1134606931;
                    } else {
                        if (var6 == 69730864) {
                            int var45 = (Integer.rotateLeft(797107345 ^ var4, 8) + -986231606) * 797107345;
                            var45 = (int)(-1355501384575423665L ^ var4 ^ 7505392927472383921L);
                            var5 = (int)(var4 ^ 1577407918 ^ 3610553521547301801L ^ 3610553521547301801L);
                            var45 = (Integer.rotateRight(-756447918 ^ var4, 13) + -1901804503) * -756447917;
                            var5 = (var4 ^ -438826841) + 1984453791 - 1984453791;
                            var6 -= 2;
                            continue;
                        }

                        if (var6 == 147179125) {
                            int var43 = (Integer.rotateRight(-1918221578 ^ var4, 4) - 737917701) * -1918221577;
                            var5 = (int)(var4 ^ 310187229 ^ 2264710304513248957L ^ 2264710304513248957L);
                            var43 = Integer.rotateRight(-2095923985 ^ var4, 3) - -475889620;

                            try {
                                if ((1392319815609057327L ^ var4 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var5 = var4 ^ -438826841 ^ -996822618 ^ -996822618;
                            } catch (IllegalStateException var8) {
                                var5 = var4 ^ -438826841 ^ 1905351163 ^ 1905351163;
                            }
                            continue;
                        }
                    }
                } else {
                    if (var6 == -843539230) {
                        int var53 = Integer.rotateLeft(-1646317399 ^ var4, 6) + 577012658;
                        var53 = (int)(6876326565225229135L ^ var4 ^ -4586772072017358070L);
                        var5 = Integer.reverse(Integer.reverse(var4 ^ -119680280));
                        var53 = Integer.rotateRight(1415290307 ^ var4, 13) + 997571032;

                        try {
                            var6++;
                            if ((-570714973377874467L ^ var4 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var5 = var4 ^ -438826841;
                        } catch (IllegalArgumentException var7) {
                            var5 = Integer.reverse(Integer.reverse(var4 ^ -438826841));
                        }

                        var6 += 2;
                        continue;
                    }

                    if (var6 == -438826841) {
                        id_4437.id_5777(-2041251872, var4);
                        int var50 = (int)(1757404794643446805L ^ var4 ^ -2179124126557561578L);
                        if (Cls_834.id_0021()) {
                            var5 = var4 ^ -86766666;
                            var50 = Integer.rotateLeft(1050986500 ^ var4, 10) - -1705912393;
                            var5 = var4 ^ -1737283943 ^ 1223035509 ^ 1223035509;
                            var6 += 4;
                        } else {
                            var50 = (int)(7543421323163390933L ^ var4 ^ -4178003214579434354L);
                            var5 = Integer.reverse(Integer.reverse(var4 ^ -2043617528));
                            var6++;
                        }
                        continue;
                    }

                    if (var6 == -92201359) {
                        int var48 = (Integer.rotateLeft(1490675732 ^ var4, 14) - -960448089) * 1490675733;
                        var5 = var4 ^ -1093228678 ^ -782463219 ^ -782463219;
                        var48 = (Integer.rotateRight(-365279790 ^ var4, 16) + 1634472873) * -365279789;

                        try {
                            if ((895867181344347147L ^ var4 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var5 = Integer.reverse(Integer.reverse(var4 ^ -438826841));
                        } catch (ArithmeticException var9) {
                            var5 = (int)(var4 ^ -438826841 ^ 3587198487747493642L ^ 3587198487747493642L);
                        }

                        var6--;
                        continue;
                    }
                }
            } else if (var6 > -1940022149) {
                if (var6 > -1737283943) {
                    if (var6 == -1596789470) {
                        int var59 = (Integer.rotateLeft(1497951089 ^ var4, 14) + -734912022) * 1497951089;
                        var59 = (int)(-7207372060264961201L ^ var4 ^ 8640300033569757733L);
                        var5 = var4 ^ 1803062374;
                        var59 = (Integer.rotateRight(1858612023 ^ var4, 16) - 1855642340) * 1858612023;
                        var5 = var4 ^ -438826841 ^ -975798381 ^ -975798381;
                        var6++;
                        continue;
                    }

                    if (var6 == -961546115) {
                        int var57 = (Integer.rotateLeft(-225065891 ^ var4, 17) - 1686136446) * -225065891;
                        var57 = (int)(3469858999129926479L ^ var4 ^ 3004045099915660703L);
                        var5 = Integer.reverse(Integer.reverse(var4 ^ -438826841));
                        var6 -= 5;
                        continue;
                    }

                    int var56 = (Integer.rotateRight(1941440274 ^ var4, 17) + 128350825) * 1941440275;
                } else {
                    if (var6 == -1748882632) {
                        int var65 = (Integer.rotateLeft(187955197 ^ var4, 4) - 1604888286) * 187955197;
                        var65 = (int)(-3926758718253503665L ^ var4 ^ 5688190477828374227L);
                        var5 = Integer.reverse(Integer.reverse(var4 ^ 455363658));
                        var65 = (Integer.rotateRight(-1439397546 ^ var4, 8) - -1598406491) * -1439397545;
                        var5 = Integer.reverse(Integer.reverse(var4 ^ -872970042));
                        var65 = Integer.rotateRight(1724706530 ^ var4, 15) + 1999539353;
                        var5 = var4 ^ -438826841;
                        var6 += 3;
                        continue;
                    }

                    if (var6 == -1737283943) {
                        int var63 = Integer.rotateRight(-1498337626 ^ var4, 7) - 869418325;
                        var3 = class_3532.method_15340(Math.round(var1 * var2), 0, 1757519463 ^ 1757519512);
                        var63 = (int)(-1597717890118234919L ^ var4 ^ 8459524667694415478L);
                        var5 = var4 ^ -1940022149 ^ 1039846892 ^ 1039846892;
                        continue;
                    }

                    int var62 = (Integer.rotateRight(-340448782 ^ var4, 16) + -1890733175) * -340448781;
                }
            } else {
                if (var6 == -2058028130) {
                    int var73 = Integer.rotateLeft(-555834743 ^ var4, 14) + 22236626;
                    var73 = (int)(2048025898448644943L ^ var4 ^ -2010713085161401079L);
                    var5 = Integer.reverse(Integer.reverse(var4 ^ -438826841));
                    var6--;
                    continue;
                }

                if (var6 == -2043617528) {
                    int var72 = (Integer.rotateRight(-351149989 ^ var4, 16) + 2072496704) * -351149989;
                    Cls_834.id_0022();
                    throw null;
                }

                int var69 = Integer.rotateLeft(604090892 ^ var4, 7) - 1620192943;
                if (var6 == -1940022149) {
                    return var3;
                }
            }

            int var70 = Integer.rotateLeft(-1942240019 ^ var4, 4) - -6653970;
            var70 = (int)(5659171849021745999L ^ var4 ^ 2940994705132433603L);
            var5 = (int)(var4 ^ -438826841 ^ -3912033375216824318L ^ -3912033375216824318L);
        }
    }

    private static class_243 id_9513(HitMarkerModule var0) {
        int var1 = id_4437.id_7632(-1240219406);
        int var2 = var1 ^ 1877517558;
        if ((var2 ^ var1) != 1877517558) {
            int var10000 = Integer.rotateLeft(-637836284 ^ var1, 14) - 1775156151;
        }

        return var0.Cls_001();
    }

    private static class_243 id_1300(class_238 var0) {
        int var1 = id_4437.id_7632(2134858097);
        int var2 = var1 ^ 1726095037;
        if ((var2 ^ var1) != 1726095037) {
            int var10000 = Integer.rotateLeft(433932236 ^ var1, 6) - 640241903;
        }

        return var0.method_1005();
    }

    private static class_238 id_9514(class_1309 var0) {
        int var1 = id_4437.id_7632(-1635523050);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -70069137;
        if ((var2 ^ var1) != -70069137) {
            int var10000 = (Integer.rotateLeft(1699820153 ^ var1, 15) + 1228061666) * 1699820153;
            var10000 = (int)(-6349059233122292913L ^ var1 ^ -4181448105554025962L);
        }

        return var0.method_5829();
    }

    private static float id_9520(int var0) {
        int var1 = 1844374874;
        var1 = Integer.rotateLeft(var1 * -1154361377, 25) ^ 394896756;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 1022584250;
        if ((var2 ^ var1) != 1022584250) {
            int var10000 = (1360890080 ^ var1) + 836026726;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_9522(float var0) {
        int var1 = -1163961432;
        var1 = Integer.rotateLeft(var1 * 535799993, 18) ^ 257366738;
        var1 = Float.floatToIntBits(var0) ^ var1;
        int var2 = var1 ^ -1909315717;
        if ((var2 ^ var1) != -1909315717) {
            int var10000 = (883784915 ^ var1) + 802033948;
        }

        return class_3532.method_15374(var0);
    }

    private static double id_7500(double var0) {
        int var2 = id_4437.id_7632(-707548866);
        var2 = Integer.rotateRight((int)Double.doubleToLongBits(var0) ^ var2, 20);
        int var3 = var2 ^ -958107495;
        if ((var3 ^ var2) != -958107495) {
            int var10000 = Integer.rotateRight(322427303 ^ var2, 5) - 1478556276;
        }

        return Math.sin(var0);
    }

    private static void id_9531(
        HitMarkerModule var0,
        class_287 var1,
        Matrix4f var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        float var14,
        int var15,
        int var16,
        int var17,
        int var18
    ) {
        int var19 = id_4437.id_7632(-1865600175);
        var19 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var19;
        var19 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var19;
        int var20 = var19 ^ -727579848;
        if ((var20 ^ var19) != -727579848) {
            int var10000 = Integer.rotateLeft(1148137577 ^ var19, 11) + 1305770994;
            var10000 = (int)(-8728646418491446449L ^ var19 ^ -4478685680960495510L);
        }

        var0.id_9533(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18);
    }

    private static int id_4022(HitMarkerModule var0, int var1, float var2) {
        int var3 = id_4437.id_7632(113047722);
        var3 = var1 ^ var3;
        int var4 = var3 ^ 968591793;
        if ((var4 ^ var3) != 968591793) {
            int var10000 = (Integer.rotateRight(1057452315 ^ var3, 10) + -1505472128) * 1057452315;
        }

        return var0.id_9530(var1, var2);
    }

    private static String[] id_9534(String var0) {
        int var1 = -731404691;
        var1 = Integer.rotateLeft(var1 * -1814587955, 15) ^ -396431778;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 572065209;
        if ((var2 ^ var1) != 572065209) {
            int var10000 = (-159472684 ^ var1) + 1852896596;
        }

        return var0.split("\u0001\u0012", -1);
    }

    private static float id_9521(float var0) {
        int var1 = -395121463;
        var1 = Integer.rotateLeft(var1 * 192219785, 7) ^ 465603157;
        var1 = Float.floatToIntBits(var0) ^ var1;
        int var2 = var1 ^ -1240557734;
        if ((var2 ^ var1) != -1240557734) {
            int var10000 = (1585216403 ^ var1) - 150801318;
        }

        return class_3532.method_15374(var0);
    }

    private static boolean id_9535(Cls_658 var0) {
        int var1 = 662916374;
        var1 = Integer.rotateLeft(var1 * -389814637, 14) ^ -135047007;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1999883576;
        if ((var2 ^ var1) != 1999883576) {
            int var10000 = (1353744430 ^ var1) - -2047331278;
        }

        return var0.id_0525();
    }

    private static double id_9517(class_1309 var0) {
        int var1 = 1087114165;
        var1 = Integer.rotateLeft(var1 * 1591950879, 3) ^ 1219520689;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -280760090;
        if ((var2 ^ var1) != -280760090) {
            int var10000 = (-1349518509 ^ var1) + -1597864717;
        }

        return var0.method_23318();
    }

    private static double Cls_621(double var0) {
        int var2 = -490663950;
        var2 = Integer.rotateLeft(var2 * 858240193, 12) ^ -411574575;
        var2 = (int)Double.doubleToLongBits(var0) ^ var2;
        int var3 = var2 ^ 1276198346;
        if ((var3 ^ var2) != 1276198346) {
            int var10000 = (-1362087368 ^ var2) + -50300712;
        }

        return Math.cos(var0);
    }

    private static boolean id_4560(class_1309 var0) {
        int var1 = -1478214310;
        var1 = Integer.rotateLeft(var1 * 2011821525, 15) ^ 845580940;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -136280840;
        if ((var2 ^ var1) != -136280840) {
            int var10000 = (1342486946 ^ var1) + 96154225;
        }

        return var0.method_31481();
    }

    private static float id_9512(Cls_772 var0) {
        int var1 = -1478587854;
        var1 = Integer.rotateLeft(var1 * -1155524779, 7) ^ -1370098011;
        int var2 = var1 ^ 1895014686;
        if ((var2 ^ var1) != 1895014686) {
            int var10000 = (-684905684 ^ var1) + 1360893952;
        }

        return var0.id_0036();
    }

    private static String id_6620(String var0, int var1, int var2, int var3) {
        int var6 = 2140022466;
        var6 = Integer.rotateLeft(var6 * -172930893, 3) ^ -1556991535;
        var6 = var3 ^ var6;
        int var7 = var6 ^ 285758657;
        if ((var7 ^ var6) != 285758657) {
            int var10000 = (1854304771 ^ var6) - -847368367;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -754880051 ^ var2 - var5) + id_9506, 26) ^ PhysicsAuditorModule + var5 * -655907051);
        }

        return new String(var4);
    }

    private static double id_9527(double var0) {
        int var2 = id_4437.id_7632(1883468997);
        var2 = Integer.rotateLeft((int)Double.doubleToLongBits(var0) ^ var2, 28);
        int var3 = var2 ^ 441629918;
        if ((var3 ^ var2) != 441629918) {
            int var10000 = (Integer.rotateRight(1779550235 ^ var2, 16) + -595273088) * 1779550235;
        }

        return Math.cos(var0);
    }

    private static int id_9529(HitMarkerModule var0, int var1, float var2) {
        int var3 = id_4437.id_7632(-548698493);
        var3 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 13);
        var3 = var1 ^ var3;
        int var4 = var3 ^ 2041478492;
        if ((var4 ^ var3) != 2041478492) {
            int var10000 = (Integer.rotateRight(-1494877217 ^ var3, 7) - 976691004) * -1494877217;
        }

        return var0.id_9530(var1, var2);
    }

    private static class_243 id_9515(class_243 var0, class_243 var1) {
        int var2 = id_4437.id_7632(990863752);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1438264045;
        if ((var3 ^ var2) != -1438264045) {
            int var10000 = (Integer.rotateRight(-1857375077 ^ var2, 5) + -1670808064) * -1857375077;
        }

        return var0.method_1019(var1);
    }

    private static double id_9518(long var0) {
        int var2 = 2047248495;
        var2 = Integer.rotateLeft(var2 * -1670044583, 10) ^ -748176742;
        var2 = Integer.rotateLeft((int)var0 ^ var2, 22);
        int var3 = var2 ^ -1710331258;
        if ((var3 ^ var2) != -1710331258) {
            int var10000 = (-536288535 ^ var2) - 1932504500;
        }

        return Double.longBitsToDouble(var0);
    }

    private static class_243 id_9511(HitMarkerModule var0, float var1, float var2) {
        int var3 = 1410973991;
        var3 = Integer.rotateLeft(var3 * -1020449657, 28) ^ 95972065;
        var3 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 13);
        var3 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var3, 25);
        int var4 = var3 ^ 296342103;
        if ((var4 ^ var3) != 296342103) {
            int var10000 = (1169167216 ^ var3) - -858226311;
        }

        return var0.id_0312(var1, var2);
    }

    private static class_243 id_9516(class_238 var0) {
        int var1 = 569129082;
        var1 = Integer.rotateLeft(var1 * 661977097, 15) ^ -905271619;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 2);
        int var2 = var1 ^ -1361428889;
        if ((var2 ^ var1) != -1361428889) {
            int var10000 = (-1892284899 ^ var1) + 1128930590;
        }

        return var0.method_1005();
    }

    private static boolean id_9510(Cls_802 var0) {
        int var1 = -323452457;
        var1 = Integer.rotateLeft(var1 * 1246234965, 4) ^ 890288539;
        int var2 = var1 ^ -876655166;
        if ((var2 ^ var1) != -876655166) {
            int var10000 = (654822421 ^ var1) - -639433869;
        }

        return var0.id_0504();
    }

    private static void id_9528(
        HitMarkerModule var0,
        class_287 var1,
        Matrix4f var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        float var14,
        int var15,
        int var16,
        int var17,
        int var18
    ) {
        int var19 = 720477626;
        var19 = Integer.rotateLeft(var19 * -1837255301, 21) ^ 1783764374;
        var19 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var19, 25);
        var19 = Integer.rotateRight(Float.floatToIntBits(var3) ^ var19, 28);
        int var20 = var19 ^ 236329745;
        if ((var20 ^ var19) != 236329745) {
            int var10000 = (619153067 ^ var19) - 1918819647;
        }

        var0.id_9533(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18);
    }

    private static int id_9532(HitMarkerModule var0, int var1, float var2) {
        int var3 = -509741117;
        var3 = Integer.rotateLeft(var3 * 893179907, 12) ^ -399878896;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = Float.floatToIntBits(var2) ^ var3;
        int var4 = var3 ^ -1251859076;
        if ((var4 ^ var3) != -1251859076) {
            int var10000 = (1426051775 ^ var3) - -903161414;
        }

        return var0.id_9530(var1, var2);
    }

    private static float id_9301(class_1309 var0) {
        int var1 = id_4437.id_7632(1860562101);
        int var2 = var1 ^ 516463565;
        if ((var2 ^ var1) != 516463565) {
            int var10000 = (Integer.rotateLeft(1882027896 ^ var1, 17) + -1713432893) * 1882027897;
        }

        return var0.method_17682();
    }

    private static boolean id_9519(Cls_214 var0) {
        int var1 = id_4437.id_7632(-1607234250);
        int var2 = var1 ^ -316763680;
        if ((var2 ^ var1) != -316763680) {
            int var10000 = (Integer.rotateRight(1294802134 ^ var1, 12) - 1557404965) * 1294802135;
        }

        return var0.id_0179();
    }

    private static Optional<class_243> id_5571(class_238 var0, class_243 var1, class_243 var2) {
        int var3 = -860691198;
        var3 = Integer.rotateLeft(var3 * 428553857, 20) ^ -245993998;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var3, 23);
        int var4 = var3 ^ -838271431;
        if ((var4 ^ var3) != -838271431) {
            int var10000 = (45751099 ^ var3) - 1466713344;
        }

        return var0.method_992(var1, var2);
    }

    private static double id_6434(class_1309 var0) {
        int var1 = id_4437.id_7632(438664122);
        int var2 = var1 ^ -1970230723;
        if ((var2 ^ var1) != -1970230723) {
            int var10000 = Integer.rotateRight(-1867132537 ^ var1, 5) - -1973289324;
        }

        return var0.method_23317();
    }

    private void id_9505(Cls_657 var1) {
        if (!this.id_9503.isEmpty() && mc.field_1687 != null && mc.field_1773 != null) {
            long var2 = System.currentTimeMillis();
            long var4 = Math.max(1L, Math.round(this.id_4306.id_0175()));

            for (Cls_102 var7 : this.id_9503) {
                if (var2 - var7.id_2024 >= var4) {
                    this.id_9503.remove(var7);
                }
            }

            if (!this.id_9503.isEmpty()) {
                RenderSystem.enableBlend();
                RenderSystem.blendFuncSeparate(class_4535.SRC_ALPHA, class_4534.ONE_MINUS_SRC_ALPHA, class_4535.ONE, class_4534.ONE_MINUS_SRC_ALPHA);
                RenderSystem.disableCull();
                RenderSystem.depthMask(false);
                if (this.id_9502.id_0179()) {
                    RenderSystem.disableDepthTest();
                } else {
                    RenderSystem.enableDepthTest();
                }

                RenderSystem.setShader(class_10142.field_53876);
                class_4184 var14 = var1.id_2095();
                class_243 var8 = var14.method_19326();
                boolean var9 = this.id_9492.id_0328() || this.id_9494.id_0328();
                boolean var10 = this.id_9493.id_0328() || this.id_9494.id_0328();
                if (var9) {
                    class_287 var11 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);

                    for (Cls_102 var13 : this.id_9503) {
                        this.id_9525(var11, var1.id_0335(), var8, var13, var2, var4, var1.id_0333());
                    }

                    class_286.method_43433(var11.method_60800());
                }

                if (var10) {
                    RenderSystem.lineWidth(this.id_9500.id_0175());
                    class_287 var15 = class_289.method_1348().method_60827(class_5596.field_29344, class_290.field_1576);

                    for (Cls_102 var17 : this.id_9503) {
                        this.id_9523(var15, var1.id_0335(), var8, var17, var2, var4, var1.id_0333());
                    }

                    class_286.method_43433(var15.method_60800());
                    RenderSystem.lineWidth(1.0F);
                }

                RenderSystem.defaultBlendFunc();
                RenderSystem.depthMask(true);
                RenderSystem.enableDepthTest();
                RenderSystem.enableCull();
                RenderSystem.disableBlend();
            }
        }
    }

    private boolean FreeLookModule(class_1309 var1) {
        boolean var2 = false;
        int var5 = 0;
        int var3 = 2027339736;
        var3 = Integer.rotateLeft(var3 * 723334843, 24) ^ -795028299;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = Integer.reverse(Integer.reverse((var3 ^ -1686172379 ^ 1312882044) + 1312882044));

        while (true) {
            var5 = var4 - 1312882044 ^ 1312882044 ^ var3;
            if (var5 == 521922775) {
                int var10000 = Integer.rotateLeft(-1743981600 ^ var3, 6) + 1844389723;
                var4 = Integer.reverse(Integer.reverse((var3 ^ 1311807848 ^ 1312882044) + 1312882044));
                var10000 = (Integer.rotateRight(-1125738349 ^ var3, 10) + -464905976) * -1125738349;

                try {
                    var5 -= 2;
                    if ((-2325590955533565853L ^ var3 | 1L) == 0L) {
                        throw new IllegalStateException();
                    }

                    var4 = (var3 ^ -1686172379 ^ 1312882044) + 1312882044 + 235735025 - 235735025;
                } catch (IllegalStateException var11) {
                    var4 = Integer.reverse(Integer.reverse((var3 ^ -1686172379 ^ 1312882044) + 1312882044));
                }
            } else if (var5 != -1556410149) {
                int var62 = (Integer.rotateRight(-1404294725 ^ var3, 8) + -510219040) * -1404294725;
                if (var5 != 267194403) {
                    if (var5 != 1419015655) {
                        if (var5 != -2064612998) {
                            var62 = Integer.rotateLeft(-352266783 ^ var3, 16) + 2037876090;
                            var62 = (int)(3004600086900829007L ^ var3 ^ 777015084180962997L);
                            if (var5 != 1420657393) {
                                if (var5 != -1474059600) {
                                    if (var5 != -790843594) {
                                        if (var5 == 1770659617) {
                                            return var2;
                                        }

                                        if (var5 != -1021474621) {
                                            if (var5 != -1354757364) {
                                                var62 = Integer.rotateLeft(293444361 ^ var3, 5) + 580085074;
                                                var62 = (int)(-3184267913404814513L ^ var3 ^ -7559147826081953201L);
                                                if (var5 != -1686172379) {
                                                    if (var5 != 243651411) {
                                                        if (var5 != -409496522) {
                                                            if (var5 != -2134562695) {
                                                                if (var5 != 1119102519) {
                                                                    if (var5 != -782120863) {
                                                                        var62 = (Integer.rotateRight(1836876026 ^ var3, 16) + 1181826433) * 1836876027;
                                                                        if (var5 != -302102077) {
                                                                            if (var5 != -1149592207) {
                                                                                if (var5 != -556266413) {
                                                                                    if (var5 != 1040273704) {
                                                                                        if (var5 != 856347462) {
                                                                                            var62 = (Integer.rotateLeft(1922216176 ^ var3, 17) + -467596213)
                                                                                                * 1922216177;
                                                                                            var4 = (var3 ^ -1686172379 ^ 1312882044) + 1312882044;
                                                                                        } else {
                                                                                            var62 = Integer.rotateLeft(-531804507 ^ var3, 15) - 767173942;
                                                                                            var62 = (int)(2521981260458683215L ^ var3 ^ 4341614189244704814L);
                                                                                            var4 = (var3 ^ 593828249 ^ 1312882044) + 1312882044
                                                                                                ^ -1212825645
                                                                                                ^ -1212825645;
                                                                                            var62 = (Integer.rotateLeft(211350296 ^ var3, 4) + -1964830941)
                                                                                                * 211350297;

                                                                                            try {
                                                                                                var5 += 3;
                                                                                                var4 = (int)(
                                                                                                    (var3 ^ -1686172379 ^ 1312882044) + 1312882044
                                                                                                        ^ -5027094652550908886L
                                                                                                        ^ -5027094652550908886L
                                                                                                );
                                                                                            } catch (ArithmeticException var8) {
                                                                                                var4 = (var3 ^ -1686172379 ^ 1312882044) + 1312882044
                                                                                                    ^ -147789100
                                                                                                    ^ -147789100;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        var62 = (Integer.rotateRight(-947063305 ^ var3, 11) - 779053092)
                                                                                            * -947063305;
                                                                                        var4 = (var3 ^ -13439414 ^ 1312882044) + 1312882044
                                                                                            ^ 1233382325
                                                                                            ^ 1233382325;
                                                                                        var62 = (Integer.rotateRight(1520927798 ^ var3, 14) - -22634043)
                                                                                            * 1520927799;

                                                                                        try {
                                                                                            var5 += 4;
                                                                                            if ((-5873272587566063801L ^ var3 | 1L) == 0L) {
                                                                                                throw new IllegalArgumentException();
                                                                                            }

                                                                                            var4 = Integer.reverse(
                                                                                                Integer.reverse((var3 ^ -1686172379 ^ 1312882044) + 1312882044)
                                                                                            );
                                                                                        } catch (IllegalArgumentException var10) {
                                                                                            var4 = Integer.reverse(
                                                                                                Integer.reverse((var3 ^ -1686172379 ^ 1312882044) + 1312882044)
                                                                                            );
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    var62 = Integer.rotateRight(480754019 ^ var3, 6) + 2091717176;
                                                                                    var4 = (int)(
                                                                                        (var3 ^ 43779030 ^ 1312882044) + 1312882044
                                                                                            ^ -4457899819685230517L
                                                                                            ^ -4457899819685230517L
                                                                                    );
                                                                                    var62 = (Integer.rotateRight(-806088302 ^ var3, 12) + 854310889)
                                                                                        * -806088301;

                                                                                    try {
                                                                                        if ((4484300508769460225L ^ var3 | 1L) == 0L) {
                                                                                            throw new UnsupportedOperationException();
                                                                                        }

                                                                                        var4 = (var3 ^ -1686172379 ^ 1312882044)
                                                                                            + 1312882044
                                                                                            + -2065095583
                                                                                            - -2065095583;
                                                                                    } catch (UnsupportedOperationException var6) {
                                                                                        var4 = (var3 ^ -1686172379 ^ 1312882044)
                                                                                            + 1312882044
                                                                                            + 742617519
                                                                                            - 742617519;
                                                                                    }

                                                                                    var5 += 4;
                                                                                }
                                                                            } else {
                                                                                var62 = Integer.rotateLeft(2104087468 ^ var3, 18) - 875446543;
                                                                                var62 = (int)(7266369516481192557L ^ var3 ^ 6077561099962377343L);
                                                                                var4 = (int)(
                                                                                    (var3 ^ -1686172379 ^ 1312882044) + 1312882044
                                                                                        ^ 1694698141209036848L
                                                                                        ^ 1694698141209036848L
                                                                                );
                                                                                var5 += 4;
                                                                            }
                                                                        } else {
                                                                            var62 = (Integer.rotateLeft(-1974718255 ^ var3, 4) + -1013479286) * -1974718255;
                                                                            var62 = (int)(5259816151933053775L ^ var3 ^ -4564254073880495060L);

                                                                            try {
                                                                                var4 = (var3 ^ -1686172379 ^ 1312882044) + 1312882044 + 1265589507 - 1265589507;
                                                                            } catch (UnsupportedOperationException var9) {
                                                                                var4 = (var3 ^ -1686172379 ^ 1312882044) + 1312882044;
                                                                            }

                                                                            var5 -= 2;
                                                                        }
                                                                    } else {
                                                                        var62 = Integer.rotateRight(1483504802 ^ var3, 14) + -1182746919;
                                                                        var2 = id_9535(this.id_2644);
                                                                        var4 = (var3 ^ -1669504239 ^ 1312882044) + 1312882044;
                                                                        var62 = (Integer.rotateRight(-1626295329 ^ var3, 6) - 1197696828) * -1626295329;
                                                                        var4 = (int)(
                                                                            (var3 ^ 1770659617 ^ 1312882044) + 1312882044
                                                                                ^ -411116634181906860L
                                                                                ^ -411116634181906860L
                                                                        );
                                                                        var5 -= 2;
                                                                    }
                                                                } else {
                                                                    var62 = (Integer.rotateRight(-484726945 ^ var3, 15) - -2068388932) * -484726945;

                                                                    try {
                                                                        var5 += 5;
                                                                        if ((6234998105034742699L ^ var3 | 1L) == 0L) {
                                                                            throw new UnsupportedOperationException();
                                                                        }

                                                                        var4 = (var3 ^ -1686172379 ^ 1312882044) + 1312882044 + -1143731330 - -1143731330;
                                                                    } catch (UnsupportedOperationException var7) {
                                                                        var4 = (var3 ^ -1686172379 ^ 1312882044) + 1312882044;
                                                                    }
                                                                }
                                                            } else {
                                                                var62 = Integer.rotateLeft(1628975433 ^ var3, 15) + -968124654;
                                                                var62 = (int)(-6653330178253198513L ^ var3 ^ -4352584891394102652L);
                                                                var4 = (var3 ^ -2123353495 ^ 1312882044) + 1312882044;
                                                                var62 = (Integer.rotateRight(1407517110 ^ var3, 13) - 756601925) * 1407517111;
                                                                var4 = Integer.reverse(Integer.reverse((var3 ^ -1248288872 ^ 1312882044) + 1312882044));
                                                                var62 = (Integer.rotateRight(905368562 ^ var3, 9) + -1925101175) * 905368563;
                                                                var4 = (int)(
                                                                    (var3 ^ -1686172379 ^ 1312882044) + 1312882044
                                                                        ^ -6540504127288764050L
                                                                        ^ -6540504127288764050L
                                                                );
                                                                var5 -= 5;
                                                            }
                                                        } else {
                                                            var62 = Integer.rotateLeft(1086119852 ^ var3, 11) - -616778481;
                                                            var4 = (var3 ^ 1191132948 ^ 1312882044) + 1312882044 ^ -519228561 ^ -519228561;
                                                            var62 = (Integer.rotateRight(399611095 ^ var3, 5) - -423713468) * 399611095;
                                                            var4 = (var3 ^ 532330555 ^ 1312882044) + 1312882044 + -2014433363 - -2014433363;
                                                            var62 = Integer.rotateLeft(-2113247323 ^ var3, 3) - -1012913098;
                                                            var62 = (int)(4663699069482625871L ^ var3 ^ 7944493891141053600L);
                                                            var4 = Integer.reverse(Integer.reverse((var3 ^ -1686172379 ^ 1312882044) + 1312882044));
                                                        }
                                                    } else {
                                                        var62 = (Integer.rotateRight(338579575 ^ var3, 5) - 1979276708) * 338579575;
                                                        var4 = (var3 ^ -2146456039 ^ 1312882044) + 1312882044 + 640077698 - 640077698;
                                                        var62 = Integer.rotateLeft(1647711241 ^ var3, 15) + -387314606;
                                                        var62 = (int)(-6880169597545944241L ^ var3 ^ -8567954142612886312L);
                                                        var4 = (var3 ^ -1686172379 ^ 1312882044) + 1312882044 ^ 53195658 ^ 53195658;
                                                        var62 = Integer.rotateRight(-1561840913 ^ var3, 7) - -1099183572;
                                                        var5++;
                                                    }
                                                } else {
                                                    var62 = (Integer.rotateRight(-1684453922 ^ var3, 6) - -605219555) * -1684453921;
                                                    if (!(var1 instanceof class_1657)) {
                                                        try {
                                                            var5 += 3;
                                                            if ((8587746337197428045L ^ var3 | 1L) == 0L) {
                                                                throw new IllegalArgumentException();
                                                            }

                                                            var4 = (var3 ^ 1420657393 ^ 1312882044) + 1312882044 ^ 592663911 ^ 592663911;
                                                        } catch (IllegalArgumentException var13) {
                                                            var4 = (var3 ^ 1420657393 ^ 1312882044) + 1312882044;
                                                        }

                                                        var5++;
                                                    } else {
                                                        try {
                                                            var5 += 5;
                                                            if ((1479178840029936575L ^ var3 | 1L) == 0L) {
                                                                throw new ArithmeticException();
                                                            }

                                                            var4 = (var3 ^ -1021474621 ^ 1312882044) + 1312882044;
                                                        } catch (ArithmeticException var12) {
                                                            var4 = (var3 ^ -1021474621 ^ 1312882044) + 1312882044;
                                                        }

                                                        var5 += 2;
                                                    }
                                                }
                                            } else {
                                                var62 = (Integer.rotateRight(-370526054 ^ var3, 16) + 1471838689) * -370526053;
                                                var2 = this.Cls_135.id_0525();
                                                var4 = (var3 ^ 427234129 ^ 1312882044) + 1312882044 + 24950703 - 24950703;
                                                var62 = (Integer.rotateRight(-1280999177 ^ var3, 9) - -983024348) * -1280999177;
                                                var4 = (int)((var3 ^ 1770659617 ^ 1312882044) + 1312882044 ^ 3616469501124583051L ^ 3616469501124583051L);
                                                var5 -= 2;
                                            }
                                        } else {
                                            var62 = (Integer.rotateLeft(-982984300 ^ var3, 11) - -334497753) * -982984299;
                                            var2 = this.id_9497.id_0525();

                                            try {
                                                if ((2254122906201675831L ^ var3 | 1L) == 0L) {
                                                    throw new ArithmeticException();
                                                }

                                                var4 = Integer.reverse(Integer.reverse((var3 ^ 1770659617 ^ 1312882044) + 1312882044));
                                            } catch (ArithmeticException var14) {
                                                var4 = (var3 ^ 1770659617 ^ 1312882044) + 1312882044 + 1647482763 - 1647482763;
                                            }

                                            var5 += 5;
                                        }
                                    } else {
                                        var62 = (Integer.rotateLeft(512447573 ^ var3, 6) - -1220749946) * 512447573;
                                        var62 = (int)(-2577753986441090225L ^ var3 ^ 693698491074483618L);
                                        var4 = (var3 ^ 2006302492 ^ 1312882044) + 1312882044 + -2019145902 - -2019145902;
                                        var62 = Integer.rotateRight(1274291046 ^ var3, 12) - 921561237;
                                        var4 = (int)((var3 ^ 1622531171 ^ 1312882044) + 1312882044 ^ -4162548108173651263L ^ -4162548108173651263L);
                                        var62 = Integer.rotateLeft(-878147767 ^ var3, 12) + -1379532526;
                                        var62 = (int)(655882274597038927L ^ var3 ^ -5793736772152606747L);
                                        var4 = (int)((var3 ^ -1686172379 ^ 1312882044) + 1312882044 ^ -5735649848962078723L ^ -5735649848962078723L);
                                        var5 -= 3;
                                    }
                                } else {
                                    var62 = Integer.rotateLeft(-1856165052 ^ var3, 5) - -1633297289;
                                    var4 = (var3 ^ -1686172379 ^ 1312882044) + 1312882044;
                                    var62 = (Integer.rotateLeft(-488029324 ^ var3, 15) - 2124204615) * -488029323;
                                    var5 -= 3;
                                }
                            } else {
                                var62 = Integer.rotateRight(-10588317 ^ var3, 18) + -254993352;
                                if (var1 instanceof class_1296) {
                                    try {
                                        var5--;
                                        if ((2010222027664841569L ^ var3 | 1L) == 0L) {
                                            throw new UnsupportedOperationException();
                                        }

                                        var4 = (int)((var3 ^ -1354757364 ^ 1312882044) + 1312882044 ^ 4973377602203375499L ^ 4973377602203375499L);
                                    } catch (UnsupportedOperationException var16) {
                                        var4 = (var3 ^ -1354757364 ^ 1312882044) + 1312882044 + 1899980595 - 1899980595;
                                    }

                                    var5 += 4;
                                } else {
                                    try {
                                        var5 += 3;
                                        if ((7382027543963092357L ^ var3 | 1L) == 0L) {
                                            throw new ArithmeticException();
                                        }

                                        var4 = (var3 ^ -1556410149 ^ 1312882044) + 1312882044 + -849515925 - -849515925;
                                    } catch (ArithmeticException var15) {
                                        var4 = (var3 ^ -1556410149 ^ 1312882044) + 1312882044;
                                    }
                                }
                            }
                        } else {
                            var62 = (Integer.rotateLeft(-1168811748 ^ var3, 10) - -1800181345) * -1168811747;
                            var2 = this.id_9497.id_0525();
                            var4 = (var3 ^ 1770659617 ^ 1312882044) + 1312882044;
                            var62 = (Integer.rotateRight(-177010630 ^ var3, 17) + -1119117759) * -177010629;
                        }
                    } else {
                        var62 = Integer.rotateLeft(-67958400 ^ var3, 18) + -2033465925;
                        var4 = (var3 ^ -586530716 ^ 1312882044) + 1312882044 + 436213481 - 436213481;
                        var62 = Integer.rotateLeft(-1093626196 ^ var3, 10) - 530570767;
                        var4 = (var3 ^ 107643480 ^ 1312882044) + 1312882044 + -370038909 - -370038909;
                        var62 = (Integer.rotateRight(-177455661 ^ var3, 17) + -1132913720) * -177455661;
                        var4 = (var3 ^ -1686172379 ^ 1312882044) + 1312882044 + 1919137918 - 1919137918;
                        var5--;
                    }
                } else {
                    var62 = Integer.rotateRight(-1977145310 ^ var3, 4) + -1088717991;
                    var62 = (int)(-513995457062729964L ^ var3 ^ 3081877813403212906L);
                    var4 = (int)((var3 ^ -1942101697 ^ 1312882044) + 1312882044 ^ 6416751718754544659L ^ 6416751718754544659L);
                    var62 = (int)(-1286955666877495971L ^ var3 ^ 6644982761563910550L);
                    var4 = (var3 ^ -1686172379 ^ 1312882044) + 1312882044 ^ 543347410 ^ 543347410;
                    var5--;
                }
            } else {
                int var115 = Integer.rotateRight(-1448692469 ^ var3, 8) + -1886549104;
                if (!(var1 instanceof class_1421)) {
                    try {
                        if ((-107115037418132525L ^ var3 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var4 = (var3 ^ -782120863 ^ 1312882044) + 1312882044 + -1163634389 - -1163634389;
                    } catch (UnsupportedOperationException var18) {
                        var4 = (int)((var3 ^ -782120863 ^ 1312882044) + 1312882044 ^ 3288840921516276239L ^ 3288840921516276239L);
                    }

                    var5 -= 4;
                } else {
                    try {
                        if ((-4513815741293206383L ^ var3 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var4 = (var3 ^ -1354757364 ^ 1312882044) + 1312882044 + -1731512777 - -1731512777;
                    } catch (IllegalArgumentException var17) {
                        var4 = (int)((var3 ^ -1354757364 ^ 1312882044) + 1312882044 ^ -6697947985303572356L ^ -6697947985303572356L);
                    }

                    var5--;
                }
            }
        }
    }

    private boolean Cls_502() {
        int var1 = id_4437.id_7632(-1535218986);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 27);
        int var2 = var1 ^ -1078037619;
        if ((var2 ^ var1) != -1078037619) {
            int var10000 = (Integer.rotateRight(465574235 ^ var1, 6) + 1621143872) * 465574235;
        }

        return this.id_9492.id_0328();
    }

    private static CallSite guovld2f1(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ ohe5tdj8j ^ var1.hashCode() ^ var5 + v90nq0v ^ var8 * -2098559301 ^ ohe5tdj8j, 17) ^ v90nq0v
                );
            }

            String[] var9 = ptgo7xsnbe8cy(new String(var7));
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

    private static CallSite id_9536(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1235696753;
            var15 = Integer.rotateLeft(var15 * -2090862499, 13) ^ -1697795503;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -1796622341;
            if ((var16 ^ var15) != -1796622341) {
                int var10000 = (-582055030 ^ var15) + 1867702218;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_6827 ^ var1.hashCode()) + var5 + id_9507 + var8 ^ id_6827, 14) + id_9507);
            }

            String[] var9 = id_9534(new String(var7));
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

    private static int id_6629(int var0, int var1) {
        int var2 = -1263060212;
        var2 = Integer.rotateLeft(var2 * -1860217343, 4) ^ 439642950;
        var2 = Integer.rotateRight(var0 ^ var2, 28);
        int var3 = var2 ^ 132269366;
        if ((var3 ^ var2) != 132269366) {
            int var10000 = (-1286242758 ^ var2) + -1026537867;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private boolean id_9498() {
        int var1 = id_4437.id_7632(1659349552);
        int var2 = var1 ^ 1074236280;
        if ((var2 ^ var1) != 1074236280) {
            int var10000 = Integer.rotateLeft(585113928 ^ var1, 7) + 1031907059;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_4662.id_0328();
        }
    }
}
