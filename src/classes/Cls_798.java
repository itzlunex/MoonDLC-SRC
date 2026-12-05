package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.math.BigDecimal;
import java.math.RoundingMode;
import net.minecraft.class_1297;
import net.minecraft.class_310;
import net.minecraft.class_9779;

public class Cls_798 implements Cls_595 {
    private static Cls_507 id_0226;
    private static final int id_11332 = 178367219;
    private static final int id_1084 = -2017468306;
    private static final int iaf1g1s1pry = 1779724388;
    private static final int l9rr7tkhws = -816353798;



    private static class_9779 id_5586(class_310 var0) {
        int var1 = 1351645355;
        var1 = Integer.rotateLeft(var1 * -11443339, 7) ^ 164276623;
        int var2 = var1 ^ -1731494192;
        if ((var2 ^ var1) != -1731494192) {
            int var10000 = (-933558661 ^ var1) - 1408656249;
        }

        return var0.method_61966();
    }

    private static CallSite m0yiw1wfz897zp(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ iaf1g1s1pry ^ var1.hashCode()) + var5 + l9rr7tkhws + var8 ^ iaf1g1s1pry, 27) + l9rr7tkhws
                );
            }

            String[] var9 = arxpe0tjbuuhb(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] arxpe0tjbuuhb(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static double id_1130(double var0, double var2, double var4) {
        int var6 = -545559716;
        var6 = Integer.rotateLeft(var6 * -1301517885, 23) ^ 1020518137;
        var6 = Integer.rotateRight((int)Double.doubleToLongBits(var2) ^ var6, 24);
        int var7 = var6 ^ 902895374;
        if ((var7 ^ var6) != 902895374) {
            int var10000 = (-357925806 ^ var6) - -1956805525;
        }

        return var0 + (var2 - var0) * var4;
    }

    public static float id_11333(float var0, float var1) {
        double var2 = 0.0;
        float var5 = 0.0F;
        int var8 = 0;
        int var6 = 1166273330;
        var6 = Integer.rotateLeft(var6 * -1527488159, 13) ^ -1809937827;
        int var7 = var6 - -1780205125 ^ -2036273143 ^ -2036273143;

        while (true) {
            var8 = var6 - var7;
            switch (var8 & 7) {
                case 1:
                    if (var8 == -1240846263) {
                        int var88 = (Integer.rotateRight(-1090889550 ^ var6, 10) + 615406793) * -1090889549;
                        var2 = (double)Math.round(var0 / var1) * var1;
                        BigDecimal var4 = new BigDecimal(var2);
                        var4 = var4.setScale(2, RoundingMode.HALF_UP);
                        var5 = var4.floatValue();
                        var7 = (int)(var6 - 532628902 ^ -2755437101884039173L ^ -2755437101884039173L);
                        var88 = (Integer.rotateRight(-1689627585 ^ var6, 6) - -765603108) * -1689627585;
                        var7 = (int)(var6 - 1848254363 ^ -8071581246303565542L ^ -8071581246303565542L);
                        continue;
                    }

                    if (var8 == -347312863) {
                        int var85 = (Integer.rotateRight(-1897364390 ^ var6, 4) + 1384490529) * -1897364389;
                        var85 = (int)(-4256357719013515786L ^ var6 ^ 4546839956886791181L);
                        var7 = (int)(var6 - -1403300188 ^ 3130796372727863242L ^ 3130796372727863242L);
                        var85 = (int)(-7998594952812923841L ^ var6 ^ 7924455209677917231L);
                        var7 = var6 - -1780205125 + -122726835 - -122726835;
                        var8--;
                        continue;
                    }

                    int var82 = Integer.rotateLeft(498043469 ^ var6, 6) - -1667277170;
                    var82 = (int)(-2369697764803810481L ^ var6 ^ -5363643007738833941L);
                    break;
                case 3:
                    if (var8 == -1780205125) {
                        int var79 = (Integer.rotateRight(-1802315689 ^ var6, 5) - 36032964) * -1802315689;
                        if (!id_11334()) {
                            var79 = (int)(-2405007550747188627L ^ var6 ^ -7363627720322051858L);
                            var7 = var6 - -786447608 + -699625678 - -699625678;
                            var79 = (int)(3244155358588432613L ^ var6 ^ -2213434433746372646L);
                            var7 = var6 - -939524089 + -246982960 - -246982960;
                            var8--;
                        } else {
                            var7 = var6 - -1240846263 + 944744407 - 944744407;
                            var8--;
                        }
                        continue;
                    }

                    if (var8 == 1848254363) {
                        return var5;
                    }

                    int var70 = (Integer.rotateLeft(-1676175523 ^ var6, 6) - -348589186) * -1676175523;
                    var70 = (int)(6819920295870393167L ^ var6 ^ -8092824381925289829L);
                    if (var8 == 644444563) {
                        var70 = Integer.rotateLeft(-1509292187 ^ var6, 7) - 529826934;
                        var70 = (int)(7257736995598035791L ^ var6 ^ -5782477773084203872L);
                        var7 = var6 - -1780205125 + -1111533633 - -1111533633;
                        var70 = (Integer.rotateRight(-2116052229 ^ var6, 3) + -1099865184) * -2116052229;
                        var8 += 5;
                        continue;
                    }

                    if (var8 == -186148797) {
                        var70 = Integer.rotateLeft(404930496 ^ var6, 6) + -258812037;
                        var7 = var6 - -1678651896;
                        var70 = Integer.rotateRight(2105162946 ^ var6, 18) + 908786361;
                        var70 = (int)(4986202570711835843L ^ var6 ^ -1958196786931619916L);
                        var7 = var6 - 1476909344 ^ 1762534752 ^ 1762534752;
                        var70 = (int)(-6670027872190149986L ^ var6 ^ 7244713994510592783L);
                        var7 = var6 - -1780205125 ^ 323392599 ^ 323392599;
                        var8++;
                        continue;
                    }
                    break;
                case 4:
                    if (var8 == -758965228) {
                        int var68 = (Integer.rotateLeft(-1782043816 ^ var6, 5) + 664461027) * -1782043815;
                        var7 = (int)(var6 - -1715980831 ^ 8032937194783366551L ^ 8032937194783366551L);
                        var68 = Integer.rotateRight(2042914827 ^ var6, 18) + -1020905328;
                        var7 = var6 - -1780205125;
                        var8 -= 3;
                        continue;
                    }
                    break;
                case 5:
                    if (var8 == 2059086781) {
                        int var63 = Integer.rotateLeft(-838144315 ^ var6, 12) - -139425514;
                        var63 = (int)(916553958734228303L ^ var6 ^ 8971314606181561505L);
                        var7 = var6 - 2143007407;
                        var63 = (Integer.rotateLeft(625963357 ^ var6, 7) - -1996727938) * 625963357;
                        var63 = (int)(-1729981077762282673L ^ var6 ^ 4877542544901693994L);
                        var7 = var6 - 1427526934 + -994079055 - -994079055;
                        var63 = (Integer.rotateRight(1246216602 ^ var6, 12) + 51253473) * 1246216603;
                        var7 = var6 - -1780205125 + 1048795294 - 1048795294;
                        var8 += 2;
                        continue;
                    }

                    if (var8 == -1580619507) {
                        int var58 = Integer.rotateLeft(-1412341211 ^ var6, 8) - -759660106;
                        var58 = (int)(7594137800796334927L ^ var6 ^ 7295975544799723286L);
                        var7 = (int)(var6 - 666342603 ^ -6272800080290253889L ^ -6272800080290253889L);
                        var58 = Integer.rotateRight(1615472450 ^ var6, 15) + -1386717127;
                        var7 = Integer.reverse(Integer.reverse(var6 - 1373208699));
                        var58 = (Integer.rotateLeft(2126813245 ^ var6, 18) - 1579945630) * 2126813245;
                        var58 = (int)(-4866642973031077041L ^ var6 ^ -7966723592358931139L);
                        var7 = var6 - -1780205125 ^ -2065817310 ^ -2065817310;
                        var8++;
                        continue;
                    }

                    if (var8 == 1949425637) {
                        int var55 = (Integer.rotateLeft(-1611029547 ^ var6, 6) - 1670936070) * -1611029547;
                        var55 = (int)(6722482159532436303L ^ var6 ^ -1828317300252928185L);
                        var7 = var6 - -807435308 ^ -273458577 ^ -273458577;
                        var55 = (Integer.rotateLeft(-1892291492 ^ var6, 4) - 1541750367) * -1892291491;

                        try {
                            var8 -= 3;
                            if ((5261158495194704265L ^ var6 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var7 = var6 - -1780205125 + 1895480762 - 1895480762;
                        } catch (UnsupportedOperationException var9) {
                            var7 = (int)(var6 - -1780205125 ^ -1843052594736406925L ^ -1843052594736406925L);
                        }

                        var8 += 4;
                        continue;
                    }
                    break;
                case 6:
                    if (var8 == -556783426) {
                        int var52 = (Integer.rotateLeft(-324409608 ^ var6, 16) + -1393518781) * -324409607;
                        var52 = (int)(2652601487246263208L ^ var6 ^ 2346251483109385294L);
                        var7 = (int)(var6 - 1565771930 ^ 3033851804726051040L ^ 3033851804726051040L);
                        var52 = (int)(-875695844266130140L ^ var6 ^ 3745045204356188768L);
                        var7 = (int)(var6 - -1780205125 ^ -5356512502176258542L ^ -5356512502176258542L);
                        var8 += 3;
                        continue;
                    }

                    if (var8 == -415751754) {
                        int var49 = Integer.rotateRight(270995823 ^ var6, 5) - -115819604;
                        var49 = (int)(-8165471314419906025L ^ var6 ^ 3117770824930078861L);
                        var7 = var6 - -256203413 ^ -1692023384 ^ -1692023384;
                        var49 = (int)(8066442741450193066L ^ var6 ^ 8695948294292206130L);
                        var7 = var6 - -1780205125 ^ -313243546 ^ -313243546;
                        var8 += 2;
                        continue;
                    }

                    if (var8 == 916049382) {
                        int var47 = Integer.rotateLeft(-420206944 ^ var6, 15) + -68268901;
                        var7 = (int)(var6 - 1733854708 ^ -4198541131513088080L ^ -4198541131513088080L);
                        var47 = Integer.rotateRight(-1817290293 ^ var6, 5) + -428179760;

                        try {
                            if ((-4850044285464003433L ^ var6 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var7 = var6 - -1780205125 ^ 1103782959 ^ 1103782959;
                        } catch (IllegalStateException var10) {
                            var7 = var6 - -1780205125 ^ -54435775 ^ -54435775;
                        }

                        var8 += 4;
                        continue;
                    }
                    break;
                case 7:
                    if (var8 == -939524089) {
                        int var45 = (Integer.rotateLeft(-1663128143 ^ var6, 6) + 55879594) * -1663128143;
                        var45 = (int)(6803817037548546895L ^ var6 ^ -402928018190167799L);
                        id_11335();
                        throw null;
                    }

                    if (var8 == 1107258815) {
                        int var10000 = Integer.rotateRight(-1656734742 ^ var6, 6) + 254075025;
                        var7 = (int)(var6 - -807049689 ^ -4267352108788321772L ^ -4267352108788321772L);
                        var10000 = (Integer.rotateLeft(1526093713 ^ var6, 14) + 137509322) * 1526093713;
                        var10000 = (int)(-7474574963730224305L ^ var6 ^ 1020209464058879320L);
                        var10000 = (int)(5422003229459159225L ^ var6 ^ 6564930413810498476L);
                        var7 = var6 - -1780205125 + 84575867 - 84575867;
                        continue;
                    }
            }

            int var84 = (Integer.rotateLeft(-455121324 ^ var6, 15) - -1150614681) * -455121323;
            var7 = (int)(var6 - -1780205125 ^ -2461600779789120331L ^ -2461600779789120331L);
        }
    }

    public static int id_2406(int var0, int var1, float var2) {
        int var3 = Cls_710.id_4979(-1465126737);
        var3 = var0 ^ var3;
        var3 = var1 ^ var3;
        int var4 = var3 ^ -88743585;
        if ((var4 ^ var3) != -88743585) {
            int var10000 = (Integer.rotateLeft(1377702384 ^ var3, 13) + -167654581) * 1377702385;
        }

        return (int)(var0 + (var1 - var0) * var2);
    }

    public static float id_8574(float var0, float var1) {
        int var2 = Cls_710.id_4979(1124364693);
        var2 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var2, 14);
        var2 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var2, 16);
        int var3 = var2 ^ -1057556824;
        if ((var3 ^ var2) != -1057556824) {
            int var10000 = (Integer.rotateLeft(-2081257667 ^ var2, 3) - -21233762) * -2081257667;
            var10000 = (int)(4701803091619801935L ^ var2 ^ -5804995771221069999L);
        }

        return id_11336(id_0226, var0, var1);
    }

    private static String[] id_11337(String var0) {
        int var1 = 1015310826;
        var1 = Integer.rotateLeft(var1 * -1012287619, 10) ^ 87791524;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 104877694;
        if ((var2 ^ var1) != 104877694) {
            int var10000 = (985933716 ^ var1) - -241151172;
        }

        return var0.split("\u0006\u0017", -1);
    }

    public static double id_11338(double var0, double var2) {
        int var4 = -1437928474;
        var4 = Integer.rotateLeft(var4 * 709575459, 15) ^ -1863677290;
        int var5 = var4 ^ -1645121693;
        if ((var5 ^ var4) != -1645121693) {
            int var10000 = (935042181 ^ var4) - -266427358;
        }

        return id_0226.randomInRange(var0, var2);
    }

    private static float id_11336(Cls_507 var0, float var1, float var2) {
        int var3 = Cls_710.id_4979(968839277);
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 19);
        var3 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var3, 21);
        int var4 = var3 ^ -1064125410;
        if ((var4 ^ var3) != -1064125410) {
            int var10000 = (Integer.rotateRight(-114430861 ^ var3, 18) + 820855080) * -114430861;
        }

        return var0.randomInRange(var1, var2);
    }

    public static int id_11339(int var0, int var1) {
        int var2 = 958775721;
        var2 = Integer.rotateLeft(var2 * 2053949775, 16) ^ 994551936;
        var2 = var1 ^ var2;
        int var3 = var2 ^ -1880330599;
        if ((var3 ^ var2) != -1880330599) {
            int var10000 = (-1228296400 ^ var2) - -1096676380;
        }

        return id_0226.randomInRange(var0, var1);
    }

    private static void id_11340() {
        int var0 = Cls_710.id_4979(-1243320617);
        int var1 = var0 ^ 1359413439;
        if ((var1 ^ var0) != 1359413439) {
            int var10000 = Integer.rotateLeft(-454857112 ^ var0, 15) + -1142424109;
        }

        Cls_834.id_0022();
    }

    private static boolean id_11334() {
        int var0 = -1582180954;
        var0 = Integer.rotateLeft(var0 * -1653317859, 27) ^ 1433180415;
        int var1 = var0 ^ 1950094145;
        if ((var1 ^ var0) != 1950094145) {
            int var10000 = (-712128793 ^ var0) - 936754788;
        }

        return Cls_834.id_0021();
    }

    private static void id_11335() {
        int var0 = Cls_710.id_4979(-1813309864);
        int var1 = var0 ^ -1420864716;
        if ((var1 ^ var0) != -1420864716) {
            int var10000 = Integer.rotateLeft(950289772 ^ var0, 10) - -532543665;
        }

        Cls_834.id_0022();
    }

    public static double id_6227(class_1297 var0) {
        int var1 = 606844773;
        var1 = Integer.rotateLeft(var1 * -1515261703, 5) ^ -1842380950;
        int var2 = var1 ^ 1661924415;
        if ((var2 ^ var1) != 1661924415) {
            int var10000 = (1193624410 ^ var1) + 156820581;
        }

        return id_4408(var0.field_6014 - var0.method_23317(), var0.field_5969 - var0.method_23321()) * id_6734(3750160593686063331L ^ 8376483310902405347L);
    }

    public static float id_1904(float var0, float var1, float var2) {
        int var3 = -683114843;
        var3 = Integer.rotateLeft(var3 * 2069776167, 15) ^ -1285106635;
        var3 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var3, 23);
        var3 = Integer.rotateLeft(Float.floatToIntBits(var2) ^ var3, 13);
        int var4 = var3 ^ -1795169805;
        if ((var4 ^ var3) != -1795169805) {
            int var10000 = (1136107350 ^ var3) - -1765410336;
        }

        return var1 + (var2 - var1) * Math.min(var0 * id_5586(mc).method_60637(true), 1.0F);
    }

    public static float id_10845(float var0) {
        int var1 = 799051991;
        var1 = Integer.rotateLeft(var1 * -295589845, 26) ^ -683257545;
        var1 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var1, 20);
        int var2 = var1 ^ -1861715648;
        if ((var2 ^ var1) != -1861715648) {
            int var10000 = (-1096226409 ^ var1) + -100578860;
        }

        return 1.0F - (float)Math.pow(1.0F - var0, Double.longBitsToDouble(-6280561824654377750L ^ -1666624006413304598L));
    }

    public static double id_9772(double var0, double var2) {
        int var7 = 1146660227;
        var7 = Integer.rotateLeft(var7 * -164995945, 9) ^ -792095702;
        var7 = Integer.rotateRight((int)Double.doubleToLongBits(var2) ^ var7, 2);
        int var8 = var7 ^ -929575329;
        if ((var8 ^ var7) != -929575329) {
            int var10000 = (-1932563492 ^ var7) - 255769533;
        }

        double var4 = Math.round(var0 / var2) * var2;
        BigDecimal var6 = new BigDecimal(var4);
        var6 = var6.setScale(2, RoundingMode.HALF_UP);
        return var6.doubleValue();
    }

    private static boolean id_7902() {
        int var0 = Cls_710.id_4979(1540918092);
        int var1 = var0 ^ 1166139143;
        if ((var1 ^ var0) != 1166139143) {
            int var10000 = Integer.rotateRight(509170763 ^ var0, 6) + -1322331056;
        }

        return Cls_834.id_0021();
    }

    private static CallSite Cls_019(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1784064320;
            var15 = Integer.rotateLeft(var15 * 926355155, 27) ^ -1111916201;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 19);
            int var16 = var15 ^ 1905463369;
            if ((var16 ^ var15) != 1905463369) {
                int var10000 = (465942793 ^ var15) - -1585486374;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_11332 ^ var1.hashCode() ^ var5 + id_1084 ^ var8 * -772306731 ^ id_11332, 7) ^ id_1084);
            }

            String[] var9 = id_11337(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public static float id_1903(float var0, float var1, float var2) {
        int var3 = Cls_710.id_4979(16343467);
        var3 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var3, 8);
        var3 = Float.floatToIntBits(var2) ^ var3;
        int var4 = var3 ^ 1776138168;
        if ((var4 ^ var3) != 1776138168) {
            int var10000 = (Integer.rotateRight(1764021779 ^ var3, 16) + -1076655224) * 1764021779;
        }

        return var0 + (var1 - var0) * var2;
    }

    private static double id_6734(long var0) {
        int var2 = 1519537603;
        var2 = Integer.rotateLeft(var2 * -56161551, 8) ^ 2085652850;
        var2 = (int)var0 ^ var2;
        int var3 = var2 ^ -1902690398;
        if ((var3 ^ var2) != -1902690398) {
            int var10000 = (-737840543 ^ var2) - -974217950;
        }

        return Double.longBitsToDouble(var0);
    }

    public static float id_7414(double var0, double var2) {
        try {
            int var4 = -693938283;
            var4 = Integer.rotateLeft(var4 * 611812003, 14) ^ -1970202244;
            int var5 = var4 ^ 2080896085;
            if ((var5 ^ var4) != 2080896085) {
                int var10000 = (-1432050752 ^ var4) + -1441183815;
            }

            if ((658 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        if (!id_7902()) {
            id_11340();
        }

        return (float)(var0 + (var2 - var0) * mc.method_61966().method_60637(false));
    }

    private static double id_4408(double var0, double var2) {
        int var4 = -1654803432;
        var4 = Integer.rotateLeft(var4 * 1148199909, 18) ^ 7756932;
        var4 = Integer.rotateLeft((int)Double.doubleToLongBits(var2) ^ var4, 17);
        int var5 = var4 ^ 713085945;
        if ((var5 ^ var4) != 713085945) {
            int var10000 = (-1210226719 ^ var4) - -721154892;
        }

        return Math.hypot(var0, var2);
    }
}
