package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2533;
import net.minecraft.class_2561;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_329;
import net.minecraft.class_337;
import net.minecraft.class_345;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_9779;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class Cls_728 implements Cls_596 {
    private static final int Cls_129 = 65536;
    private static final double id_10661 = 6.283185307179586;
    private static double[] id_9536 = new double[65536];
    static {
        for (int i = 0; i < 65536; i++) {
            id_9536[i] = Math.sin(i * 6.283185307179586 / 65536.0);
        }
    }
    private static final int id_3079 = -1191520000;
    private static final int id_10618 = -298013416;
    private static final int CameraClipModule = 1003098701;
    private static final int id_7959 = 1891573508;
    private static final int m8pml400 = 1284243752;
    private static final int su5v78wwywm5o = -329990166;

    private Cls_728() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }



    private static float id_10628(class_1297 var0) {
        int var1 = id_3644.id_10662(-12906516);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -996709833;
        if ((var2 ^ var1) != -996709833) {
            int var10000 = (Integer.rotateRight(1001154011 ^ var1, 10) + 1044247744) * 1001154011;
        }

        return var0.method_5871();
    }

    private static class_9779 id_6182(class_310 var0) {
        int var1 = 1796651934;
        var1 = Integer.rotateLeft(var1 * 1940479581, 9) ^ 1849864541;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 21);
        int var2 = var1 ^ -1946864668;
        if ((var2 ^ var1) != -1946864668) {
            int var10000 = (-521959302 ^ var1) + 811884928;
        }

        return var0.method_61966();
    }

    private static double id_8976(long var0) {
        int var2 = -1818303605;
        var2 = Integer.rotateLeft(var2 * -554631361, 21) ^ 742647401;
        var2 = (int)var0 ^ var2;
        int var3 = var2 ^ -232269419;
        if ((var3 ^ var2) != -232269419) {
            int var10000 = (1639528990 ^ var2) + -1290171497;
        }

        return Double.longBitsToDouble(var0);
    }

    private static double id_7850(long var0) {
        int var2 = id_3644.id_10662(1916068053);
        int var3 = var2 ^ 122651821;
        if ((var3 ^ var2) != 122651821) {
            int var10000 = (Integer.rotateLeft(1971020920 ^ var2, 17) + 1045350851) * 1971020921;
        }

        return Double.longBitsToDouble(var0);
    }

    private static CallSite jewdzviajgjw(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ m8pml400 ^ var1.hashCode()) + var5 + su5v78wwywm5o + var8 ^ m8pml400, 14) + su5v78wwywm5o
                );
            }

            String[] var9 = vnt5lbso8gca(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] vnt5lbso8gca(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static class_243 id_8774(class_243 var0, class_243 var1) {
        int var2 = id_3644.id_10662(1345615123);
        int var3 = var2 ^ -349189308;
        if ((var3 ^ var2) != -349189308) {
            int var10000 = (Integer.rotateRight(-1155809705 ^ var2, 10) - -1397118012) * -1155809705;
        }

        return var0.method_1020(var1);
    }

    public static boolean id_10663(class_243 var0) {
        int var18 = 1243029534;
        var18 = Integer.rotateLeft(var18 * 1064049859, 8) ^ 1421320469;
        var18 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var18;
        int var19 = var18 ^ -716499787;
        if ((var19 ^ var18) != -716499787) {
            int var10000 = (-1621347157 ^ var18) + 2087106111;
        }

        class_243 var1 = mc.field_1724.method_33571();
        class_243 var2 = id_8774(var0, var1);
        double var3 = id_1763(var2);
        var2 = id_10664(var2);
        HashSet var5 = new HashSet();
        int var6 = 0;
        double var7 = Double.longBitsToDouble(3516172897332539685L ^ 1088732698179842341L);

        for (double var9 = 0.0; var9 <= var3; var9 += var7) {
            class_243 var11 = var1.method_1019(var2.method_1021(var9));
            class_2338 var12 = class_2338.method_49638(var11);
            if (!var5.contains(var12)) {
                var5.add(var12);
                class_2680 var13 = id_1006(mc.field_1687, var12);
                if (!var13.method_26215()) {
                    class_2248 var14 = id_10665(var13);
                    if (!var13.method_27852(class_2246.field_10033)
                        && !var13.method_27852(class_2246.field_10285)
                        && !(var13.method_26204() instanceof class_2533)) {
                        class_265 var15 = var13.method_26220(mc.field_1687, var12);
                        if (!var15.method_1110()) {
                            var6++;
                        }
                    }
                }
            }
        }

        AtomicBoolean var22 = new AtomicBoolean(false);
        class_337 var10 = id_10666(mc.field_1705);
        if (var10 != null) {
            Class<class_337> var23 = class_337.class;

            try {
                Field var24 = var23.getDeclaredField("byName");
                Map<UUID, class_345> var25 = (Map<UUID, class_345>)var24.get(var10);

                for (UUID var27 : var25.keySet()) {
                    class_345 var16 = var25.get(var27);
                    List<class_2561> var17 = id_9507(var16).method_10855();
                    var17.stream().allMatch(varC -> id_8495(var22, varC));
                }
            } catch (Exception var20) {
            }
        }

        return var6 <= (var22.get() ? 3 : (mc.field_1724.method_31548().field_7545 == 0 ? 2 : 1));
    }

    private static CallSite NametagsModule(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -589413168;
            var15 = Integer.rotateLeft(var15 * -769813949, 9) ^ -193596203;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 19);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -854660446;
            if ((var16 ^ var15) != -854660446) {
                int var10000 = (298888818 ^ var15) + -91599042;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ CameraClipModule ^ var1.hashCode()) + var5 + id_7959 + var8 ^ CameraClipModule, 8) + id_7959);
            }

            String[] var9 = id_10669(new String(var7));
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

    private static class_2561 id_9507(class_345 var0) {
        int var1 = id_3644.id_10662(-497730004);
        int var2 = var1 ^ 395648912;
        if ((var2 ^ var1) != 395648912) {
            int var10000 = (Integer.rotateLeft(-171957828 ^ var1, 17) - -962480897) * -171957827;
        }

        return var0.method_5414();
    }

    public static boolean id_6630(class_1297 var0, class_243 var1, class_243 var2, class_238 var3, Predicate<class_1297> var4, double var5, class_1297 var7) {
        try {
            int var18 = -297459911;
            var18 = Integer.rotateLeft(var18 * -1200390077, 25) ^ 929640038;
            var18 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var18, 25);
            var18 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var18;
            int var19 = var18 ^ 2086990460;
            if ((var19 ^ var18) != 2086990460) {
                int var10000 = (-1843270331 ^ var18) + -1417490971;
            }

            if ((147 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var20) {
            throw null;
        }

        class_1937 var8 = var0.method_37908();
        double var9 = var5;

        for (class_1297 var12 : var8.method_8333(var0, var3, var4)) {
            class_238 var13 = id_10670(var12).method_1014(id_10628(var12));
            Optional var14 = var13.method_992(var1, var2);
            if (id_10671(var13, var1)) {
                if (var9 >= 0.0) {
                    if (var12 == var7) {
                        return true;
                    }

                    var9 = 0.0;
                }
            } else if (var14.isPresent()) {
                class_243 var15 = (class_243)id_10672(var14);
                double var16 = id_10571(var1, var15);
                if (var12.method_5668() == var0.method_5668()) {
                    if (var9 == 0.0 && var12 == var7) {
                        return true;
                    }
                } else {
                    if (var12 == var7) {
                        return true;
                    }

                    var9 = var16;
                }
            }
        }

        return false;
    }

    public static boolean id_0444(class_243 var0) {
        int var1 = id_3644.id_10662(897614519);
        int var2 = var1 ^ -1209829874;
        if ((var2 ^ var1) != -1209829874) {
            int var10000 = (Integer.rotateLeft(-2107378503 ^ var1, 3) + -830979678) * -2107378503;
            var10000 = (int)(4670613812210363215L ^ var1 ^ 5222067916395588723L);
        }

        return Cls_024(id_10673(mc.field_1687, new class_3959(mc.field_1724.method_33571(), var0, class_3960.field_17558, class_242.field_1348, mc.field_1724)))
            == class_240.field_1333;
    }

    private static class_243 Cls_823(class_238 var0) {
        int var1 = id_3644.id_10662(-1614565936);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 39959270;
        if ((var2 ^ var1) != 39959270) {
            int var10000 = (Integer.rotateRight(-1650321610 ^ var1, 6) - 452882117) * -1650321609;
        }

        return var0.method_1005();
    }

    private static boolean id_7337() {
        int var0 = 1808968363;
        var0 = Integer.rotateLeft(var0 * -844491781, 12) ^ 1424095120;
        int var1 = var0 ^ -1611885115;
        if ((var1 ^ var0) != -1611885115) {
            int var10000 = (-197247122 ^ var0) - -623851158;
        }

        return Cls_834.id_0021();
    }

    public static double id_8097(double var0, double var2, double var4, double var6, double var8) {
        int var10 = id_3644.id_10662(-695393376);
        var10 = (int)Double.doubleToLongBits(var2) ^ var10;
        var10 = Integer.rotateLeft((int)Double.doubleToLongBits(var4) ^ var10, 7);
        int var11 = var10 ^ -1146615420;
        if ((var11 ^ var10) != -1146615420) {
            int var10000 = Integer.rotateLeft(1831152164 ^ var10, 16) - 1004386711;
        }

        return Math.pow(1.0 - var0, Double.longBitsToDouble(-8914660555788658777L ^ -4305226337174956121L)) * var2
            + Double.longBitsToDouble(-2446883825758389122L ^ -7060821643999462274L)
                * var0
                * Math.pow(1.0 - var0, Double.longBitsToDouble(3786275676293289550L ^ 8397961694720677454L))
                * var4
            + Double.longBitsToDouble(-697103143525025466L ^ -5306537362138728122L)
                * id_10674(var0, Double.longBitsToDouble(-3568458435282221661L ^ -8180144453709609565L))
                * (1.0 - var0)
                * var6
            + Math.pow(var0, id_10675(-7307583721038325509L ^ -2693645902797252357L)) * var8;
    }

    private static class_238 id_10434(class_1297 var0) {
        int var1 = -305365329;
        var1 = Integer.rotateLeft(var1 * 2050934529, 13) ^ 2001950035;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -472990053;
        if ((var2 ^ var1) != -472990053) {
            int var10000 = (235061300 ^ var1) - -1490064465;
        }

        return var0.method_5829();
    }

    public static float id_3199(double var0, double var2) {
        int var4 = 1340682433;
        var4 = Integer.rotateLeft(var4 * 1935697035, 12) ^ -1427326298;
        int var5 = var4 ^ -1402062313;
        if ((var5 ^ var4) != -1402062313) {
            int var10000 = (-477689130 ^ var4) - -2022769489;
        }

        return (float)(var0 + (var2 - var0) * Math.random());
    }

    private static int id_10104() {
        int var0 = id_3644.id_10662(-749855965);
        int var1 = var0 ^ 1944965983;
        if ((var1 ^ var0) != 1944965983) {
            int var10000 = (Integer.rotateLeft(-1599879044 ^ var0, 7) - 2016601663) * -1599879043;
        }

        return Cls_834.id_0661();
    }

    private static class_238 id_2057(class_238 var0, double var1) {
        int var3 = id_3644.id_10662(732995813);
        int var4 = var3 ^ -1348914296;
        if ((var4 ^ var3) != -1348914296) {
            int var10000 = Integer.rotateLeft(-2077650067 ^ var3, 3) - 90601838;
            var10000 = (int)(5087727618520050511L ^ var3 ^ -8660277934973968153L);
        }

        return var0.method_1014(var1);
    }

    public static float id_3740(float var0, float var1) {
        try {
            int var3 = 1043297738;
            var3 = Integer.rotateLeft(var3 * -1058596253, 19) ^ -323974284;
            var3 = Float.floatToIntBits(var1) ^ var3;
            int var4 = var3 ^ 1613274231;
            if ((var4 ^ var3) != 1613274231) {
                int var10000 = (1577576893 ^ var3) + -570435855;
            }

            if ((442 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        float var2 = (var0 - var1) % Float.intBitsToFloat(Integer.reverse(-1251578591) ^ -956143955);
        if (var2 < Float.intBitsToFloat(Integer.rotateLeft(1431248392 ^ 1434440456, 10))) {
            var2 += Float.intBitsToFloat(Integer.rotateLeft(50812219 ^ 50844243, 15));
        } else if (var2 > Float.intBitsToFloat(-983144631 ^ -2041419959)) {
            var2 -= Float.intBitsToFloat(-396744584 - -1532614536);
        }

        return var2;
    }

    private static void CustomFogModule() {
        int var0 = 227839100;
        var0 = Integer.rotateLeft(var0 * 167877085, 17) ^ -158561550;
        int var1 = var0 ^ -668181482;
        if ((var1 ^ var0) != -668181482) {
            int var10000 = (-709308310 ^ var0) - 1250352288;
        }

        Cls_834.id_0022();
    }

    public static double id_2992(double var0) {
        try {
            int var3 = -548024280;
            var3 = Integer.rotateLeft(var3 * -857325309, 21) ^ -1077161013;
            var3 = (int)Double.doubleToLongBits(var0) ^ var3;
            int var4 = var3 ^ 1591393679;
            if ((var4 ^ var3) != 1591393679) {
                int var10000 = (-2121306713 ^ var3) + 976911865;
            }

            if ((777 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (!id_10676()) {
            Cls_834.id_0022();
        }

        int var2 = (int)(var0 * id_8976(8621149671166969036L ^ 3990231887010057295L) + id_7850(-5470738516024789387L ^ -809512901696326027L)) & 795841383 - 795775848;
        return id_9536[var2];
    }

    public static double id_0904(double var0) {
        int var3 = id_3644.id_10662(-1815790487);
        int var4 = var3 ^ 425625247;
        if ((var4 ^ var3) != 425625247) {
            int var10000 = (Integer.rotateRight(-1969505546 ^ var3, 4) - -851885307) * -1969505545;
        }

        int var2 = (int)(var0 * Double.longBitsToDouble(-6219885506896175175L ^ -1627250659431311558L)) & (Integer.reverse(-2006732052) ^ 927807982);
        return id_9536[var2];
    }

    private static double id_1763(class_243 var0) {
        int var1 = -1490131626;
        var1 = Integer.rotateLeft(var1 * 1811186809, 14) ^ -1018335889;
        int var2 = var1 ^ -589924083;
        if ((var2 ^ var1) != -589924083) {
            int var10000 = (2079857755 ^ var1) + 909766497;
        }

        return var0.method_1033();
    }

    private static class_243 Cls_328(class_1297 var0, float var1) {
        int var2 = id_3644.id_10662(-2012856439);
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ 1917002560;
        if ((var3 ^ var2) != 1917002560) {
            int var10000 = Integer.rotateLeft(-96133943 ^ var2, 18) + 1388059538;
            var10000 = (int)(4104946347081526095L ^ var2 ^ -7451061435024942018L);
        }

        return var0.method_5836(var1);
    }

    private static class_2680 id_1006(class_638 var0, class_2338 var1) {
        int var2 = -1803137903;
        var2 = Integer.rotateLeft(var2 * -413681033, 27) ^ 970909616;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 23);
        int var3 = var2 ^ 876701181;
        if ((var3 ^ var2) != 876701181) {
            int var10000 = (-1597560468 ^ var2) - 1422638907;
        }

        return var0.method_8320(var1);
    }

    public static float id_9198(double var0, double var2, double var4) {
        int var8 = 0;
        int var6 = -718750491;
        var6 = Integer.rotateLeft(var6 * -1690825329, 19) ^ 647746827;
        int var7 = Integer.reverse(Integer.reverse(var6 - 630210865));

        while (true) {
            var8 = var6 - var7;
            if (var8 > -707765039) {
                if (var8 > -484923969) {
                    if (var8 > -273205428) {
                        if (var8 == 630210865) {
                            int var39 = (Integer.rotateRight(1581120539 ^ var6, 14) + 1843340928) * 1581120539;
                            if (!Cls_834.id_0021()) {
                                try {
                                    var7 = var6 - -323207994;
                                } catch (ArithmeticException var12) {
                                    var7 = var6 - -323207994 ^ -1311131676 ^ -1311131676;
                                }

                                var8 -= 2;
                            } else {
                                var7 = var6 - -1894028726;
                                var39 = (Integer.rotateLeft(-1284333223 ^ var6, 9) + -1086379774) * -1284333223;
                                var39 = (int)(8196568244653714255L ^ var6 ^ -2037734682925642159L);
                                var7 = var6 - -273205428 ^ -1930516437 ^ -1930516437;
                                var8 += 2;
                            }
                            continue;
                        }

                        if (var8 == 1188968115) {
                            int var37 = Integer.rotateLeft(-990613216 ^ var6, 11) + -570994149;
                            var37 = (int)(374299617146782006L ^ var6 ^ 8248698415870617522L);
                            var7 = var6 - 630210865 + 819574316 - 819574316;
                            var8 += 5;
                            continue;
                        }

                        int var10000 = Integer.rotateLeft(792547429 ^ var6, 8) - -1127589002;
                        var10000 = (int)(-1328563710472164529L ^ var6 ^ 126244938025825998L);
                    } else {
                        if (var8 == -323207994) {
                            int var44 = Integer.rotateRight(-413236925 ^ var6, 15) + 147801688;
                            CustomFogModule();
                            throw null;
                        }

                        if (var8 == -273205428) {
                            int var43 = (Integer.rotateRight(74522427 ^ var6, 3) + -1911527584) * 74522427;
                            return (float)(var0 + (var2 - var0) * var4);
                        }

                        int var42 = Integer.rotateRight(261214914 ^ var6, 4) + -419027783;
                    }
                } else {
                    if (var8 == -534893402) {
                        int var53 = (Integer.rotateRight(1934652446 ^ var6, 17) - -82071843) * 1934652447;
                        var7 = Integer.reverse(Integer.reverse(var6 - 312053574));
                        var53 = (Integer.rotateLeft(1406940852 ^ var6, 13) - 738737927) * 1406940853;

                        try {
                            var8 -= 2;
                            var7 = var6 - 630210865 + 1097760694 - 1097760694;
                        } catch (NoSuchElementException var10) {
                            var7 = Integer.reverse(Integer.reverse(var6 - 630210865));
                        }

                        var8 += 2;
                        continue;
                    }

                    if (var8 == -528646903) {
                        int var51 = (Integer.rotateRight(2113491198 ^ var6, 18) - 1166962173) * 2113491199;
                        var7 = var6 - 630210865 ^ -1422245691 ^ -1422245691;
                        var51 = (Integer.rotateRight(1000170963 ^ var6, 10) + 1013773256) * 1000170963;
                        continue;
                    }

                    int var45 = Integer.rotateRight(-1343384245 ^ var6, 8) + 1378005840;
                    if (var8 == -484923969) {
                        var45 = Integer.rotateRight(-1120520822 ^ var6, 10) + -303162639;
                        var7 = var6 - 443130595;
                        var45 = (Integer.rotateLeft(129176857 ^ var6, 3) + -217240254) * 129176857;
                        var45 = (int)(-4250910809299555505L ^ var6 ^ -8414831755282339886L);
                        var7 = var6 - 1416917855 + 1626289489 - 1626289489;
                        var45 = Integer.rotateLeft(-1084648859 ^ var6, 10) - 808868214;
                        var45 = (int)(9073412223591050063L ^ var6 ^ -8808896722677180921L);
                        var7 = var6 - 630210865;
                        var8 -= 4;
                        continue;
                    }
                }
            } else if (var8 > -1885862906) {
                if (var8 == -1284786102) {
                    int var62 = Integer.rotateLeft(-459527095 ^ var6, 15) + -1287193582;
                    var62 = (int)(2751279857766034255L ^ var6 ^ -461474813345930868L);
                    var62 = (int)(7263892880658491398L ^ var6 ^ -1342810507779021748L);
                    var7 = (int)(var6 - -677452294 ^ 3905807213896453234L ^ 3905807213896453234L);
                    var62 = (int)(-3912400206771577106L ^ var6 ^ 4903167503476866745L);
                    var7 = (int)(var6 - 630210865 ^ -3052615484535011384L ^ -3052615484535011384L);
                    var8 += 5;
                    continue;
                }

                if (var8 == -819849879) {
                    int var60 = (Integer.rotateRight(-873086593 ^ var6, 12) - -1222636132) * -873086593;
                    var7 = var6 - 899929802 + -1689282166 - -1689282166;
                    var60 = Integer.rotateLeft(387663692 ^ var6, 5) - -794082961;

                    try {
                        var7 = Integer.reverse(Integer.reverse(var6 - 630210865));
                    } catch (IllegalArgumentException var11) {
                        var7 = (int)(var6 - 630210865 ^ 100066588027230980L ^ 100066588027230980L);
                    }

                    var8 -= 2;
                    continue;
                }

                int var55 = (Integer.rotateLeft(408754808 ^ var6, 6) + -140258365) * 408754809;
                if (var8 == -707765039) {
                    var55 = (Integer.rotateLeft(1683878044 ^ var6, 15) - 733856287) * 1683878045;
                    var7 = Integer.reverse(Integer.reverse(var6 - -61120849));
                    var55 = (Integer.rotateRight(-454294917 ^ var6, 15) + -1124996064) * -454294917;
                    var55 = (int)(-6343326686264953467L ^ var6 ^ 1047572227759596094L);
                    var7 = Integer.reverse(Integer.reverse(var6 - 1855191024));
                    var55 = (int)(380941797132883693L ^ var6 ^ 4352562856143464259L);
                    var7 = var6 - 630210865 ^ -2010723891 ^ -2010723891;
                    continue;
                }
            } else {
                if (var8 == -2079862295) {
                    int var78 = (Integer.rotateRight(701342994 ^ var6, 8) + 340040809) * 701342995;

                    try {
                        if ((-1465151038036125057L ^ var6 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var7 = var6 - 630210865 ^ -240775964 ^ -240775964;
                    } catch (IllegalStateException var9) {
                        var7 = var6 - 630210865;
                    }

                    var8 += 5;
                    continue;
                }

                if (var8 == -1935050849) {
                    int var74 = (Integer.rotateLeft(-1349539564 ^ var6, 8) - 1187190951) * -1349539563;
                    var7 = Integer.reverse(Integer.reverse(var6 - 1673104448));
                    var74 = Integer.rotateLeft(853571620 ^ var6, 9) - 764160919;
                    var7 = var6 - -642196162 + 1980348436 - 1980348436;
                    var74 = (Integer.rotateLeft(447749629 ^ var6, 6) - 1068581086) * 447749629;
                    var74 = (int)(-2881543173680338097L ^ var6 ^ -7282176448998662700L);
                    var7 = var6 - 630210865 + -1060709415 - -1060709415;
                    continue;
                }

                int var66 = Integer.rotateLeft(-1682525368 ^ var6, 6) + -545434381;
                if (var8 == -1885862906) {
                    var66 = (Integer.rotateLeft(-1574704324 ^ var6, 7) - -1497949313) * -1574704323;
                    var7 = Integer.reverse(Integer.reverse(var6 - -515675423));
                    var66 = (Integer.rotateLeft(1788586205 ^ var6, 16) - -315158018) * 1788586205;
                    var66 = (int)(-6329520241481815217L ^ var6 ^ -1103237760246284925L);
                    var66 = (int)(3660134474572261429L ^ var6 ^ 3216672562579621959L);
                    var7 = var6 - -850927315 ^ -282673123 ^ -282673123;
                    var66 = (int)(-3542170617267180942L ^ var6 ^ -6890873160573243266L);
                    var7 = var6 - 630210865 ^ 1516886730 ^ 1516886730;
                    var8 -= 5;
                    continue;
                }
            }

            int var67 = (Integer.rotateLeft(63026577 ^ var6, 3) + 2027068362) * 63026577;
            var67 = (int)(-4507228375851144369L ^ var6 ^ -3879706930520248521L);
            var7 = var6 - 630210865 ^ 652818287 ^ 652818287;
        }
    }

    private static boolean id_8495(AtomicBoolean var0, class_2561 var1) {
        int var4 = 0;
        int var2 = 484331619;
        var2 = Integer.rotateLeft(var2 * -1520264717, 20) ^ 1647978;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 18);
        int var3 = var2 ^ -1809007837;

        while (true) {
            var4 = var3 ^ var2;
            if (var4 == 1265089943) {
                int var92 = (Integer.rotateLeft(-1846385988 ^ var2, 5) - -1330146305) * -1846385987;
                throw null;
            }

            if (var4 == -1120102150) {
                int var91 = (Integer.rotateRight(487298262 ^ var2, 6) - -2000378587) * 487298263;
                return true;
            }

            int var10000 = Integer.rotateLeft(-548304023 ^ var2, 14) + 255688946;
            var10000 = (int)(2153606090188974927L ^ var2 ^ -5199261621339711977L);
            if (var4 != -925309076) {
                if (var4 != 1868720904) {
                    if (var4 != -1809007837) {
                        if (var4 != 1303061860) {
                            if (var4 != 206280660) {
                                if (var4 != 917514743) {
                                    if (var4 != 92455620) {
                                        if (var4 != 702643044) {
                                            if (var4 != 363758877) {
                                                if (var4 != 642040807) {
                                                    if (var4 != 1911018578) {
                                                        if (var4 != -1284246425) {
                                                            var10000 = (Integer.rotateLeft(1328095509 ^ var2, 12) - -1705467706) * 1328095509;
                                                            var10000 = (int)(-8242837290341831857L ^ var2 ^ -2080518879385700634L);
                                                            if (var4 != 1307276108) {
                                                                if (var4 != 393835439) {
                                                                    if (var4 != -1472918878) {
                                                                        var10000 = (Integer.rotateLeft(-1924250535 ^ var2, 4) + 551020034) * -1924250535;
                                                                        var10000 = (int)(5763739339013286735L ^ var2 ^ 3006296899729306152L);
                                                                        if (var4 != -1229499816) {
                                                                            var10000 = Integer.rotateLeft(2142461856 ^ var2, 18) + 2065052571;
                                                                            var3 = var2 ^ -1809007837;
                                                                        } else {
                                                                            var10000 = Integer.rotateLeft(-339521147 ^ var2, 16) - -1861976490;
                                                                            var10000 = (int)(2986449194330680143L ^ var2 ^ 144259336535408434L);
                                                                            var3 = Integer.reverse(Integer.reverse(var2 ^ -1158790545));
                                                                            var10000 = Integer.rotateRight(467084775 ^ var2, 6) - 1667970612;
                                                                            var3 = var2 ^ -1016101187 ^ 35368567 ^ 35368567;
                                                                            var10000 = Integer.rotateRight(-605558389 ^ var2, 14) + -1519196400;
                                                                            var3 = (var2 ^ -1809007837) + 2049458630 - 2049458630;
                                                                        }
                                                                    } else {
                                                                        var10000 = Integer.rotateLeft(-829124376 ^ var2, 12) + 140192595;
                                                                        var3 = Integer.reverse(Integer.reverse(var2 ^ -603595090));
                                                                        var10000 = Integer.rotateLeft(1953190665 ^ var2, 17) + 492612946;
                                                                        var10000 = (int)(-5270903488412062897L ^ var2 ^ 511302706166022242L);
                                                                        var3 = var2 ^ -787286117;
                                                                        var10000 = (Integer.rotateRight(-1284446921 ^ var2, 9) - -1089904412) * -1284446921;
                                                                        var3 = (int)(var2 ^ -1809007837 ^ 7146084975813962069L ^ 7146084975813962069L);
                                                                        var4 += 3;
                                                                    }
                                                                } else {
                                                                    var10000 = Integer.rotateLeft(-1336201692 ^ var2, 9) - 1600664983;
                                                                    var3 = (var2 ^ 2101915336) + -549359863 - -549359863;
                                                                    var10000 = Integer.rotateLeft(-1295735927 ^ var2, 9) + -1439863598;
                                                                    var10000 = (int)(8103679646913325903L ^ var2 ^ -1866597897085563587L);
                                                                    var3 = (var2 ^ -1809007837) + 611202561 - 611202561;
                                                                }
                                                            } else {
                                                                var10000 = Integer.rotateRight(-1126376062 ^ var2, 10) + -484675079;
                                                                var3 = Integer.reverse(Integer.reverse(var2 ^ -1990796097));
                                                                var10000 = Integer.rotateRight(-283857877 ^ var2, 16) + -136415120;
                                                                var3 = Integer.reverse(Integer.reverse(var2 ^ -1809007837));
                                                                var4 -= 5;
                                                            }
                                                        } else {
                                                            var10000 = Integer.rotateLeft(271631112 ^ var2, 5) + -96125645;
                                                            var3 = var2 ^ -511330742;
                                                            var10000 = Integer.rotateRight(1381547746 ^ var2, 13) + -48448359;
                                                            var10000 = (int)(8491242701761697547L ^ var2 ^ 1517595389454272124L);
                                                            var3 = (int)(var2 ^ -1809007837 ^ -2450133937463143521L ^ -2450133937463143521L);
                                                            var4 -= 3;
                                                        }
                                                    } else {
                                                        var10000 = (Integer.rotateRight(-911842337 ^ var2, 12) - 1870903100) * -911842337;

                                                        try {
                                                            var4 += 3;
                                                            if ((1662800691053537495L ^ var2 | 1L) == 0L) {
                                                                throw new ArithmeticException();
                                                            }

                                                            var3 = Integer.reverse(Integer.reverse(var2 ^ -1809007837));
                                                        } catch (ArithmeticException var8) {
                                                            var3 = var2 ^ -1809007837;
                                                        }

                                                        var4 -= 5;
                                                    }
                                                } else {
                                                    var10000 = Integer.rotateRight(928004394 ^ var2, 9) + -1223390383;
                                                    var0.set(true);
                                                    var3 = (int)(var2 ^ -2072665716 ^ -3164062151155309017L ^ -3164062151155309017L);
                                                    var10000 = Integer.rotateRight(131659043 ^ var2, 3) + -140292488;
                                                    var3 = var2 ^ -1120102150;
                                                }
                                            } else {
                                                var10000 = (Integer.rotateLeft(-1150855780 ^ var2, 10) - -1243546337) * -1150855779;
                                                var3 = var2 ^ -1809007837 ^ 166470481 ^ 166470481;
                                                var10000 = (Integer.rotateRight(-1140731210 ^ var2, 10) - -929684667) * -1140731209;
                                                var4 -= 2;
                                            }
                                        } else {
                                            var10000 = (Integer.rotateRight(372954303 ^ var2, 5) - -1250074020) * 372954303;
                                            var3 = var2 ^ 893590962 ^ -1538007619 ^ -1538007619;
                                            var10000 = Integer.rotateRight(189661483 ^ var2, 4) + 1657783152;
                                            var3 = var2 ^ 1153588291 ^ 1736495744 ^ 1736495744;
                                            var10000 = (Integer.rotateLeft(-608379183 ^ var2, 14) + -1606641014) * -608379183;
                                            var10000 = (int)(1805504660205005647L ^ var2 ^ 2065044577608900557L);
                                            var3 = Integer.reverse(Integer.reverse(var2 ^ -1809007837));
                                            var4 -= 4;
                                        }
                                    } else {
                                        var10000 = Integer.rotateLeft(1145126085 ^ var2, 11) - 1212414742;
                                        var10000 = (int)(-8722466458768708785L ^ var2 ^ -2846130816038690762L);
                                        var3 = (var2 ^ 1613437225) + -606834147 - -606834147;
                                        var10000 = Integer.rotateLeft(-199951859 ^ var2, 17) - -1830295858;
                                        var10000 = (int)(3937927489985506127L ^ var2 ^ 6129543241310781597L);

                                        try {
                                            var3 = Integer.reverse(Integer.reverse(var2 ^ -1809007837));
                                        } catch (NoSuchElementException var7) {
                                            var3 = (int)(var2 ^ -1809007837 ^ -6697237538766198453L ^ -6697237538766198453L);
                                        }
                                    }
                                } else {
                                    var10000 = (Integer.rotateRight(1282033823 ^ var2, 12) - 1161587324) * 1282033823;
                                    var3 = var2 ^ -1809007837 ^ -124338947 ^ -124338947;
                                    var10000 = Integer.rotateRight(1454615951 ^ var2, 13) - -2078301300;
                                }
                            } else {
                                var10000 = Integer.rotateRight(918959183 ^ var2, 9) - -1503791924;
                                var3 = var2 ^ -608867798 ^ 698006565 ^ 698006565;
                                var10000 = Integer.rotateLeft(1727121413 ^ var2, 15) - 2074400726;
                                var10000 = (int)(-6610327436677289137L ^ var2 ^ 3530966256317949271L);
                                var3 = (var2 ^ -1274805255) + -1527751231 - -1527751231;
                                var10000 = Integer.rotateRight(-1447413109 ^ var2, 8) + -1846888944;
                                var3 = (var2 ^ -1809007837) + 356304987 - 356304987;
                                var4 -= 5;
                            }
                        } else {
                            var10000 = Integer.rotateLeft(1484315436 ^ var2, 14) - -1157617265;
                            if (var1.getString().contains("ëŁłę\u0088Łę".concat("\u0088\u0083ëŁ˛ę\u0088Łę\u0088…"))) {
                                var10000 = (int)(9138477629468849950L ^ var2 ^ 3785332676796043381L);
                                var3 = var2 ^ 642040807;
                                var4 -= 2;
                            } else {
                                var3 = var2 ^ 34324612;
                                var10000 = Integer.rotateRight(937223242 ^ var2, 9) + -937606095;
                                var3 = (int)(var2 ^ -1120102150 ^ -2242039472083022016L ^ -2242039472083022016L);
                                var4 += 4;
                            }
                        }
                    } else {
                        var10000 = (Integer.rotateRight(-2051660494 ^ var2, 3) + 896278601) * -2051660493;
                        if (!Cls_834.id_0025()) {
                            var3 = var2 ^ 1303061860;
                            var4 += 4;
                        } else {
                            var10000 = (int)(5411949478531147386L ^ var2 ^ -3769010580009829401L);
                            var3 = var2 ^ -1611590030;
                            var10000 = (int)(-6147292812765821801L ^ var2 ^ 2806750974399019185L);
                            var3 = (var2 ^ 1265089943) + -1473683864 - -1473683864;
                            var4 -= 5;
                        }
                    }
                } else {
                    var10000 = (Integer.rotateLeft(673637653 ^ var2, 8) - -518824762) * 673637653;
                    var10000 = (int)(-1543526136442197169L ^ var2 ^ 7719313909772482809L);

                    try {
                        var4 -= 2;
                        if ((5355707076984526411L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = (var2 ^ -1809007837) + 564982735 - 564982735;
                    } catch (NoSuchElementException var6) {
                        var3 = (var2 ^ -1809007837) + 1880572982 - 1880572982;
                    }
                }
            } else {
                var10000 = Integer.rotateLeft(1192857089 ^ var2, 11) + -1602891430;
                var10000 = (int)(-8814916402909222065L ^ var2 ^ -4825462852268022137L);

                try {
                    var4 -= 4;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ -1809007837));
                } catch (IllegalStateException var5) {
                    var3 = var2 ^ -1809007837;
                }
            }
        }
    }

    public static int id_2359(String var0, String var1) {
        int var11 = -392520384;
        var11 = Integer.rotateLeft(var11 * -6262703, 27) ^ 1040261837;
        var11 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var11;
        var11 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var11;
        int var12 = var11 ^ 1377323869;
        if ((var12 ^ var11) != 1377323869) {
            int var10000 = (-1165830627 ^ var11) + 631919314;
        }

        int var2 = var0.length();
        int var3 = var1.length();
        int[] var4 = new int[var3 + 1];
        int var5 = 0;

        while (var5 <= var3) {
            var4[var5] = var5++;
        }

        for (int var6 = 1; var6 <= var2; var6++) {
            int var7 = var4[0];
            var4[0] = var6;

            for (int var8 = 1; var8 <= var3; var8++) {
                int var9 = var4[var8];
                int var10 = id_10677(var0, var6 - 1) == var1.charAt(var8 - 1) ? 0 : 1;
                var4[var8] = Math.min(id_10678(var4[var8] + 1, var4[var8 - 1] + 1), var7 + var10);
                var7 = var9;
            }
        }

        int var16 = var4[var3];
        if (id_10104() == 0) {
            var16 ^= 41216;
        }

        return var16;
    }

    public static boolean id_10679(double var0, float var2, float var3, class_1297 var4, class_1297 var5, boolean var6) {
        try {
            int var15 = 528171655;
            var15 = Integer.rotateLeft(var15 * 563577973, 27) ^ -1893744877;
            var15 = (int)Double.doubleToLongBits(var0) ^ var15;
            var15 = Integer.rotateRight(Float.floatToIntBits(var2) ^ var15, 22);
            int var16 = var15 ^ 589732374;
            if ((var16 ^ var15) != 589732374) {
                int var10000 = (1012783249 ^ var15) + 199561840;
            }

            if ((210 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var17) {
            throw null;
        }

        if (var5 != null && var4 != null && mc.field_1687 != null) {
            float var7 = id_6182(mc).method_60637(false);
            class_243 var8 = Cls_328(var4, var7);
            class_243 var9 = Cls_823(var5.method_5829());
            if (var6) {
                class_3965 var10 = mc.field_1687.method_17742(new class_3959(var8, var9, class_3960.field_17558, class_242.field_1348, var4));
                if (var10 != null && var10.method_17783() == class_240.field_1332) {
                    double var11 = var10.method_17784().method_1025(var8);
                    double var13 = var9.method_1025(var8);
                    if (var11 < var13) {
                        int var23 = 0;
                        if (Cls_834.id_0661() == 0) {
                            var23 = 0 ^ '谔';
                        }

                        return var23 != 0;
                    }
                }
            }

            class_243 var18 = id_10680(var3, var2);
            class_243 var19 = var8.method_1019(var18.method_1021(var0));
            class_238 var12 = id_2057(id_10434(var4).method_18804(var18.method_1021(var0)), 1.0);
            return id_6630(var4, var8, var19, var12, Cls_728::id_10681, var0 * var0, var5);
        } else {
            return false;
        }
    }

    private static boolean id_10681(class_1297 var0) {
        try {
            int var1 = 1520233897;
            var1 = Integer.rotateLeft(var1 * -463781173, 7) ^ 316654619;
            int var2 = var1 ^ -154794375;
            if ((var2 ^ var1) != -154794375) {
                int var10000 = (-1403327536 ^ var1) - -2027838602;
            }

            if ((432 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !var0.method_7325() && var0.method_5863();
    }

    public static class_243 id_10682(float var0, float var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;
        float var7 = 0.0F;
        class_243 var8 = null;
        int var11 = 0;
        int var9 = 582754274;
        var9 = Integer.rotateLeft(var9 * -2020737223, 4) ^ -1975982170;
        var9 = Float.floatToIntBits(var1) ^ var9;
        int var10 = Integer.rotateLeft(var9 ^ 1543364740, 5);

        while (true) {
            var11 = Integer.rotateRight(var10, 5) ^ var9;
            if (var11 > -666827906) {
                if (var11 > 21181558) {
                    if (var11 > 1543364740) {
                        if (var11 == 1801217921) {
                            int var52 = (Integer.rotateLeft(-1094821892 ^ var9, 10) - 493504191) * -1094821891;
                            Cls_834.id_0022();

                            try {
                                var11 += 5;
                                if ((6025274110939858645L ^ var9 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var10 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var9 ^ -1275698239, 5)));
                            } catch (ArithmeticException var17) {
                                var10 = (int)(Integer.rotateLeft(var9 ^ -1275698239, 5) ^ 7982043280324550724L ^ 7982043280324550724L);
                            }

                            var11 -= 5;
                            continue;
                        }

                        if (var11 == 1992091429) {
                            int var49 = (Integer.rotateRight(1196446931 ^ var9, 11) + -1491606328) * 1196446931;
                            var49 = (int)(-5379404853896503577L ^ var9 ^ -368727500279724192L);
                            var10 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var9 ^ -1042229824, 5)));
                            var49 = (int)(-4826613518067129605L ^ var9 ^ 2618592180038588377L);
                            var10 = Integer.rotateLeft(var9 ^ 1543364740, 5) ^ -2145238636 ^ -2145238636;
                            var11 += 3;
                            continue;
                        }

                        int var10000 = (Integer.rotateRight(139060979 ^ var9, 4) + 89167528) * 139060979;
                    } else {
                        if (var11 == 134226463) {
                            int var56 = Integer.rotateLeft(871234088 ^ var9, 9) + 1311697427;
                            var56 = (int)(-4386677768695878908L ^ var9 ^ 4246882616733477871L);
                            var10 = Integer.rotateLeft(var9 ^ 1344275480, 5);
                            var56 = (int)(-8781568017405926919L ^ var9 ^ -3916825873804385902L);
                            var10 = (int)(Integer.rotateLeft(var9 ^ 1543364740, 5) ^ 2264136880824275667L ^ 2264136880824275667L);
                            continue;
                        }

                        if (var11 == 1543364740) {
                            int var53 = Integer.rotateRight(1776667746 ^ var9, 16) + -684630247;
                            if (!id_7337()) {
                                var10 = (int)(Integer.rotateLeft(var9 ^ 1801217921, 5) ^ -5753034133321730742L ^ -5753034133321730742L);
                                var53 = Integer.rotateRight(1853787658 ^ var9, 16) + 1706087025;
                                var11 -= 5;
                            } else {
                                var53 = (int)(-5877824824698975714L ^ var9 ^ 8619118943884996874L);
                                var10 = Integer.rotateLeft(var9 ^ -1275698239, 5) ^ 1843864472 ^ 1843864472;
                                var11 += 5;
                            }
                            continue;
                        }
                    }
                } else {
                    if (var11 == -556393660) {
                        int var66 = (Integer.rotateLeft(-520580364 ^ var9, 15) - 1115122375) * -520580363;
                        var10 = Integer.rotateLeft(var9 ^ 233614953, 5) ^ 79230073 ^ 79230073;
                        var66 = Integer.rotateLeft(1402584324 ^ var9, 13) - 603685559;

                        try {
                            var11 -= 3;
                            if ((-884607033822678133L ^ var9 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var10 = Integer.rotateLeft(var9 ^ 1543364740, 5) + 476831686 - 476831686;
                        } catch (ArithmeticException var16) {
                            var10 = Integer.rotateLeft(var9 ^ 1543364740, 5);
                        }
                        continue;
                    }

                    if (var11 == -348866340) {
                        int var62 = (Integer.rotateRight(-914636590 ^ var9, 12) + 1784281257) * -914636589;
                        var10 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var9 ^ -1360476721, 5)));
                        var62 = (Integer.rotateLeft(-29355215 ^ var9, 18) + -836767190) * -29355215;
                        var62 = (int)(4391780446545177423L ^ var9 ^ -8689551332551830476L);
                        var10 = Integer.rotateLeft(var9 ^ -511059513, 5);
                        var62 = Integer.rotateRight(-535269138 ^ var9, 15) - 659770381;
                        var10 = Integer.rotateLeft(var9 ^ 1543364740, 5) + -1501866902 - -1501866902;
                        var11 += 4;
                        continue;
                    }

                    int var59 = (Integer.rotateRight(700936062 ^ var9, 8) - 327425917) * 700936063;
                    if (var11 == 21181558) {
                        var59 = Integer.rotateLeft(-1790465559 ^ var9, 5) + 403386994;
                        var59 = (int)(6337980658376567631L ^ var9 ^ -947863573102001605L);

                        try {
                            if ((-2822046956473451793L ^ var9 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var10 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var9 ^ 1543364740, 5)));
                        } catch (ArithmeticException var14) {
                            var10 = Integer.rotateLeft(var9 ^ 1543364740, 5) + 1851783269 - 1851783269;
                        }

                        var11 += 3;
                        continue;
                    }
                }
            } else if (var11 > -1275698239) {
                if (var11 > -852028063) {
                    if (var11 == -687501411) {
                        int var72 = (Integer.rotateRight(752770291 ^ var9, 8) + 1934287016) * 752770291;
                        var10 = Integer.rotateLeft(var9 ^ -118077626, 5);
                        var72 = Integer.rotateRight(1328972647 ^ var9, 12) - -1678276428;
                        var10 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var9 ^ -1403698390, 5)));
                        var72 = Integer.rotateLeft(-395651063 ^ var9, 16) + 692963410;
                        var72 = (int)(3087347510941117263L ^ var9 ^ 1231878646545381473L);
                        var10 = Integer.rotateLeft(var9 ^ 1543364740, 5) + 2047069884 - 2047069884;
                        var11 -= 4;
                        continue;
                    }

                    if (var11 == -666827906) {
                        int var69 = Integer.rotateLeft(-1031557652 ^ var9, 11) - -1840271665;
                        var10 = Integer.rotateLeft(var9 ^ 1451458457, 5) ^ -1325887522 ^ -1325887522;
                        var69 = (Integer.rotateLeft(-2100885291 ^ var9, 3) - -629690106) * -2100885291;
                        var69 = (int)(4644802106733423439L ^ var9 ^ -5719427378301031110L);
                        var10 = Integer.rotateLeft(var9 ^ 1543364740, 5) + 2936044 - 2936044;
                        continue;
                    }

                    int var68 = Integer.rotateRight(-724578558 ^ var9, 13) + -913854343;
                } else {
                    if (var11 == -928500850) {
                        return var8;
                    }

                    if (var11 == -852028063) {
                        int var76 = (Integer.rotateLeft(615407860 ^ var9, 7) - 1971018951) * 615407861;
                        var10 = Integer.rotateLeft(var9 ^ 1054060645, 5) ^ -83981873 ^ -83981873;
                        var76 = (Integer.rotateRight(-651234797 ^ var9, 14) + 1359802248) * -651234797;

                        try {
                            var11 -= 4;
                            if ((8345624575215565229L ^ var9 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var10 = Integer.rotateLeft(var9 ^ 1543364740, 5) ^ -1581520572 ^ -1581520572;
                        } catch (ArithmeticException var15) {
                            var10 = (int)(Integer.rotateLeft(var9 ^ 1543364740, 5) ^ -920946646842031161L ^ -920946646842031161L);
                        }

                        var11 += 4;
                        continue;
                    }
                }
            } else {
                if (var11 == -1968811556) {
                    int var82 = Integer.rotateRight(558998083 ^ var9, 7) + 222315864;

                    try {
                        var11 -= 5;
                        if ((2944004274891049135L ^ var9 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var10 = (int)(Integer.rotateLeft(var9 ^ 1543364740, 5) ^ -5479903536244100766L ^ -5479903536244100766L);
                    } catch (IllegalStateException var12) {
                        var10 = (int)(Integer.rotateLeft(var9 ^ 1543364740, 5) ^ -6930969876268908912L ^ -6930969876268908912L);
                    }
                    continue;
                }

                if (var11 == -1812892350) {
                    int var81 = Integer.rotateLeft(-2128501528 ^ var9, 3) + -1485793453;

                    try {
                        var11 += 5;
                        if ((4382316797469916281L ^ var9 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var10 = Integer.rotateLeft(var9 ^ 1543364740, 5) ^ 1567972262 ^ 1567972262;
                    } catch (IllegalArgumentException var13) {
                        var10 = Integer.rotateLeft(var9 ^ 1543364740, 5);
                    }

                    var11 += 3;
                    continue;
                }

                if (var11 == -1275698239) {
                    int var80 = (Integer.rotateRight(-683092105 ^ var9, 13) - 372225700) * -683092105;
                    var2 = -var1 * Float.intBitsToFloat(2081692661 ^ 1083892160) - Float.intBitsToFloat(Integer.reverse(-741562571) ^ -324256752);
                    var3 = -var0 * Float.intBitsToFloat(-1359290206 + -1919673965);
                    var4 = class_3532.method_15362(var2);
                    var5 = class_3532.method_15374(var2);
                    var6 = -class_3532.method_15362(var3);
                    var7 = class_3532.method_15374(var3);
                    var8 = new class_243(var5 * var6, var7, var4 * var6);

                    try {
                        var11--;
                        if ((-3929698925415575599L ^ var9 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var10 = Integer.rotateLeft(var9 ^ -928500850, 5) + -922109934 - -922109934;
                    } catch (NoSuchElementException var18) {
                        var10 = Integer.rotateLeft(var9 ^ -928500850, 5) + 397473580 - 397473580;
                    }

                    var11 -= 4;
                    continue;
                }
            }

            int var78 = (Integer.rotateLeft(417702897 ^ var9, 6) + 137132394) * 417702897;
            var78 = (int)(-2713685079974679729L ^ var9 ^ -1808051101929825921L);
            var10 = Integer.rotateLeft(var9 ^ 1543364740, 5) + 629353461 - 629353461;
        }
    }

    public static class_239 id_10683(double var0, float var2, float var3, class_1297 var4) {
        class_243 var5 = mc.field_1724.method_5836(1.0F);
        class_243 var6 = id_10682(var3, var2);
        class_243 var7 = var5.method_1031(var6.field_1352 * var0, var6.field_1351 * var0, var6.field_1350 * var0);
        return mc.field_1687.method_17742(new class_3959(var5, var7, class_3960.field_17559, class_242.field_1348, var4));
    }

    public static String id_10684(String var0) {
        var0 = var0.replaceAll("\\s+", "");
        if (var0.isEmpty()) {
            return "";
        }

        try {
            double var1 = new id_3301(var0).id_10685().id_10686();
            return String.valueOf(var1);
        } catch (IllegalArgumentException var3) {
            var3.printStackTrace();
            return var0;
        }
    }

    private static class_2248 id_10665(class_2680 var0) {
        int var1 = -2072761808;
        var1 = Integer.rotateLeft(var1 * 1554707447, 10) ^ 880427449;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 11);
        int var2 = var1 ^ -1137343570;
        if ((var2 ^ var1) != -1137343570) {
            int var10000 = (943827358 ^ var1) - 1212452264;
        }

        return var0.method_26204();
    }

    private static double id_10674(double var0, double var2) {
        int var4 = -348210083;
        var4 = Integer.rotateLeft(var4 * -1734507775, 11) ^ -468476796;
        var4 = Integer.rotateLeft((int)Double.doubleToLongBits(var0) ^ var4, 16);
        int var5 = var4 ^ -165920411;
        if ((var5 ^ var4) != -165920411) {
            int var10000 = (488832312 ^ var4) - -1623579702;
        }

        return Math.pow(var0, var2);
    }

    private static class_337 id_10666(class_329 var0) {
        int var1 = 1663154475;
        var1 = Integer.rotateLeft(var1 * -13243629, 3) ^ -926774542;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1552419387;
        if ((var2 ^ var1) != 1552419387) {
            int var10000 = (1068086032 ^ var1) - 700418882;
        }

        return var0.method_1740();
    }

    private static String id_10667(String var0, int var1, int var2, int var3) {
        int var4 = -1005907131;
        var4 = Integer.rotateLeft(var4 * -763004493, 27) ^ 1730836599;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -1145260327;
        if ((var5 ^ var4) != -1145260327) {
            int var10000 = (2142741916 ^ var4) + 665640590;
        }

        return id_10687(var0, var1, var2, var3);
    }

    private static String id_10687(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -623887091;
            var6 = Integer.rotateLeft(var6 * -256067221, 4) ^ 752526974;
            var6 = Integer.rotateLeft(var1 ^ var6, 28);
            var6 = var2 ^ var6;
            int var7 = var6 ^ 1742962118;
            if ((var7 ^ var6) != 1742962118) {
                int var10000 = (-1120714549 ^ var6) + -240978403;
            }

            if ((675 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1867944542 ^ var2 - var5) + id_10618, 4) ^ id_3079 + var5 * 496611235);
        }

        return new String(var4);
    }

    private static class_238 id_10670(class_1297 var0) {
        int var1 = id_3644.id_10662(-961149951);
        int var2 = var1 ^ 1574890974;
        if ((var2 ^ var1) != 1574890974) {
            int var10000 = (Integer.rotateRight(-1687623201 ^ var1, 6) - -703467204) * -1687623201;
        }

        return var0.method_5829();
    }

    private static boolean id_10676() {
        int var0 = 68904272;
        var0 = Integer.rotateLeft(var0 * -92405217, 14) ^ 51330148;
        int var1 = var0 ^ -987308796;
        if ((var1 ^ var0) != -987308796) {
            int var10000 = (-1052919724 ^ var0) + 1639385245;
        }

        return Cls_834.id_0021();
    }

    private static class_240 Cls_024(class_3965 var0) {
        int var1 = id_3644.id_10662(297087010);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 4);
        int var2 = var1 ^ 2121559847;
        if ((var2 ^ var1) != 2121559847) {
            int var10000 = Integer.rotateLeft(1874943749 ^ var1, 16) - -1933041450;
            var10000 = (int)(-5948145459337565361L ^ var1 ^ 2233929563635250998L);
        }

        return var0.method_17783();
    }

    private static char id_10677(String var0, int var1) {
        int var2 = id_3644.id_10662(-315504321);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = var1 ^ var2;
        int var3 = var2 ^ -672378729;
        if ((var3 ^ var2) != -672378729) {
            int var10000 = Integer.rotateLeft(987601320 ^ var2, 10) + 624114323;
        }

        return var0.charAt(var1);
    }

    private static int id_10668(int var0) {
        int var1 = -508658614;
        var1 = Integer.rotateLeft(var1 * 29699433, 7) ^ -522169881;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -1992112936;
        if ((var2 ^ var1) != -1992112936) {
            int var10000 = (1760344210 ^ var1) - 13348150;
        }

        return Integer.reverse(var0);
    }

    private static int id_10678(int var0, int var1) {
        int var2 = id_3644.id_10662(445446934);
        int var3 = var2 ^ 372800435;
        if ((var3 ^ var2) != 372800435) {
            int var10000 = Integer.rotateLeft(213156005 ^ var2, 4) - -1908853962;
            var10000 = (int)(-3601139620997960881L ^ var2 ^ -6899370480672165411L);
        }

        return Math.min(var0, var1);
    }

    private static class_243 id_10664(class_243 var0) {
        int var1 = -1493378058;
        var1 = Integer.rotateLeft(var1 * 485482151, 24) ^ -1833681214;
        int var2 = var1 ^ 1553037821;
        if ((var2 ^ var1) != 1553037821) {
            int var10000 = (-93478389 ^ var1) - -1776614631;
        }

        return var0.method_1029();
    }

    private static Object id_10672(Optional var0) {
        int var1 = -863635113;
        var1 = Integer.rotateLeft(var1 * -1961295393, 25) ^ 1066469536;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1153854577;
        if ((var2 ^ var1) != 1153854577) {
            int var10000 = (-2008836826 ^ var1) - -830798720;
        }

        return var0.get();
    }

    private static class_243 id_10680(float var0, float var1) {
        int var2 = -852184824;
        var2 = Integer.rotateLeft(var2 * 839441789, 20) ^ -1389833616;
        var2 = Float.floatToIntBits(var0) ^ var2;
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ -571395343;
        if ((var3 ^ var2) != -571395343) {
            int var10000 = (281379833 ^ var2) + -824238299;
        }

        return id_10682(var0, var1);
    }

    private static double id_10675(long var0) {
        int var2 = -501469209;
        var2 = Integer.rotateLeft(var2 * -1071694627, 24) ^ 471762981;
        int var3 = var2 ^ 2052832901;
        if ((var3 ^ var2) != 2052832901) {
            int var10000 = (-1740140190 ^ var2) + 517613466;
        }

        return Double.longBitsToDouble(var0);
    }

    private static boolean id_10671(class_238 var0, class_243 var1) {
        int var2 = -1111934940;
        var2 = Integer.rotateLeft(var2 * 173705939, 14) ^ 1994987448;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -18090777;
        if ((var3 ^ var2) != -18090777) {
            int var10000 = (1129499843 ^ var2) - 716355036;
        }

        return var0.method_1006(var1);
    }

    private static double id_10571(class_243 var0, class_243 var1) {
        int var2 = 1300516809;
        var2 = Integer.rotateLeft(var2 * 1161139007, 27) ^ 884074422;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -275160244;
        if ((var3 ^ var2) != -275160244) {
            int var10000 = (-1575146363 ^ var2) - 559925925;
        }

        return var0.method_1025(var1);
    }

    private static String[] id_10669(String var0) {
        int var5 = 164113384;
        var5 = Integer.rotateLeft(var5 * 2080434881, 17) ^ 703056474;
        int var6 = var5 ^ 879417071;
        if ((var6 ^ var5) != 879417071) {
            int var10000 = (1034091783 ^ var5) + -1466261493;
        }

        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static class_3965 id_10673(class_638 var0, class_3959 var1) {
        int var2 = -475842356;
        var2 = Integer.rotateLeft(var2 * -1991055891, 4) ^ -1311326774;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 2073998452;
        if ((var3 ^ var2) != 2073998452) {
            int var10000 = (-1740796744 ^ var2) + -144065541;
        }

        return var0.method_17742(var1);
    }
}
