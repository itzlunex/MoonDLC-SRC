package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2693;
import net.minecraft.class_2877;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_7923;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Auto Web", category = ModuleCategory.id_2772, desc = "Automatically places webs on targets")
public class AutoWebModule extends Cls_178 {
    private static AutoWebModule id_9804;
    public final Cls_214 id_9479 = new Cls_214(this, "Legs").id_0305(true);
    public final Cls_214 Cls_678 = new Cls_214(this, "Head").id_0305(true);
    public final Cls_214 id_2736 = new Cls_214(this, "Surround").id_0305(false);
    public final Cls_214 id_7361 = new Cls_214(this, "Upper S".concat("urround")).id_0305(false);
    public final Cls_214 id_9805 = new Cls_214(this, "Web Predict").id_0305(false);
    public final Cls_366 id_9806 = new Cls_366(this, "Predict Ticks", this::Cls_646)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(-2047169905 + -1155181199))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(365768248 ^ 1727929719, 26)))
        .id_0157(2.0F);
    public final Cls_214 id_9476 = new Cls_214(this, "Integrate With Trap").id_0305(false);
    public final Cls_214 id_0189 = new Cls_214(this, "Auto Sign").id_0305(false);
    public boolean id_4317 = false;
    public final List<class_2338> id_7939 = new CopyOnWriteArrayList<>();
    private final Cls_255<Cls_024> id_9807 = new Cls_727(this);
    private final Cls_255<Cls_261> id_4958 = this::id_2799;
    private static final int id_2540 = -756450964;
    private static final int id_9808 = -6762184;
    private static final int id_2998 = 1491190472;
    private static final int F5ControllerModule = 831340052;
    private static final int mmmk1dsgg37vg = -606804541;
    private static final int elxljcrtqpr = -1371517565;

    private AutoWebModule() {
        List var1 = this.id_1382();
        var1.remove(this.id_3434);
        var1.remove(this.id_3435);
    }



    @Override
    public void nc() {
        int var3 = 0;
        int var1 = 642009719;
        var1 = Integer.rotateLeft(var1 * -456953185, 3) ^ 2048193932;
        int var2 = var1 ^ 181156815 ^ -1607152266 ^ -1607152266;

        while (true) {
            var3 = var2 ^ var1;
            switch (var3 & 7) {
                case 0:
                    if (var3 == 1530288552) {
                        int var69 = (Integer.rotateLeft(-1650584431 ^ var1, 6) + 444734666) * -1650584431;
                        var69 = (int)(6858061581143829327L ^ var1 ^ -8635508137023433848L);
                        Cls_834.id_0022();
                        var2 = var1 ^ -1678718247 ^ -871088097 ^ -871088097;
                        var69 = (Integer.rotateLeft(-756313584 ^ var1, 13) + -1897640149) * -756313583;
                        var3 -= 2;
                        continue;
                    }
                    break;
                case 1:
                    if (var3 == -447591487) {
                        int var67 = Integer.rotateLeft(-414913012 ^ var1, 15) - 95842991;
                        var2 = Integer.reverse(Integer.reverse(var1 ^ 181156815));
                        var3 += 5;
                        continue;
                    }

                    if (var3 == -1678718247) {
                        int var65 = (Integer.rotateLeft(609897617 ^ var1, 7) + 1800201418) * 609897617;
                        var65 = (int)(-1807946021358736561L ^ var1 ^ 4046628413651836928L);
                        this.id_4317 = false;
                        this.id_7939.clear();
                        super.nc();
                        return;
                    }

                    int var57 = Integer.rotateLeft(-2146878196 ^ var1, 3) - -2055470161;
                    if (var3 == 108875017) {
                        var57 = (Integer.rotateRight(1378833722 ^ var1, 13) + -132583103) * 1378833723;
                        var57 = (int)(3591869457106452424L ^ var1 ^ 4110643502498958944L);
                        var2 = (var1 ^ 1977889529) + -1820100438 - -1820100438;
                        var57 = (int)(-8637446596250190104L ^ var1 ^ -4802459529919414894L);
                        var2 = var1 ^ 181156815;
                        continue;
                    }

                    if (var3 == 826194153) {
                        var57 = Integer.rotateRight(13136642 ^ var1, 3) + 480480377;
                        var2 = Integer.reverse(Integer.reverse(var1 ^ -1051711366));
                        var57 = (Integer.rotateRight(-136913353 ^ var1, 17) - 123897828) * -136913353;
                        var57 = (int)(2649396743024798096L ^ var1 ^ -1879902580582652840L);
                        var2 = (var1 ^ 153081021) + 831705911 - 831705911;
                        var57 = (int)(8826482807894213872L ^ var1 ^ 1423830118518184234L);
                        var2 = Integer.reverse(Integer.reverse(var1 ^ 181156815));
                        continue;
                    }
                case 2:
                case 6:
                default:
                    break;
                case 3:
                    if (var3 == -142262221) {
                        int var55 = Integer.rotateRight(-2133130321 ^ var1, 3) - -1629286036;
                        var2 = Integer.reverse(Integer.reverse(var1 ^ -775173218));
                        var55 = Integer.rotateLeft(732010116 ^ var1, 8) - 1290721591;
                        var2 = var1 ^ 181156815 ^ 652033842 ^ 652033842;
                        var3--;
                        continue;
                    }

                    if (var3 == 1426380371) {
                        int var51 = Integer.rotateRight(-376024146 ^ var1, 16) - 1301397837;
                        var2 = Integer.reverse(Integer.reverse(var1 ^ 1401176971));
                        var51 = (Integer.rotateRight(572136658 ^ var1, 7) + 629611689) * 572136659;
                        var2 = var1 ^ 181156815;
                        var51 = Integer.rotateLeft(998628453 ^ var1, 10) - 965955446;
                        var51 = (int)(-488796311595455665L ^ var1 ^ 1855627194936090559L);
                        var3 -= 4;
                        continue;
                    }

                    if (var3 == 2065701531) {
                        int var48 = (Integer.rotateLeft(-562097487 ^ var1, 14) + -171908438) * -562097487;
                        var48 = (int)(2075522313437375311L ^ var1 ^ -8905724114665630646L);
                        var2 = (int)(var1 ^ 221512799 ^ -6932216033499846776L ^ -6932216033499846776L);
                        var48 = (Integer.rotateRight(-835039850 ^ var1, 12) - -43187099) * -835039849;
                        var2 = Integer.reverse(Integer.reverse(var1 ^ 181156815));
                        var3 -= 3;
                        continue;
                    }
                    break;
                case 4:
                    if (var3 == -636204660) {
                        int var43 = Integer.rotateRight(539860267 ^ var1, 7) + -370956432;
                        var2 = var1 ^ -1186327010 ^ -1215032093 ^ -1215032093;
                        var43 = (Integer.rotateLeft(-1787016171 ^ var1, 5) - 510318022) * -1787016171;
                        var43 = (int)(6327243188596960079L ^ var1 ^ 4116434207876121164L);
                        var43 = (int)(1177734680270192539L ^ var1 ^ -5505757332311536287L);
                        var2 = Integer.reverse(Integer.reverse(var1 ^ -130063138));
                        var43 = (int)(-4790809668551599254L ^ var1 ^ -4428531292162566442L);
                        var2 = (var1 ^ 181156815) + -896936858 - -896936858;
                        var3 -= 4;
                        continue;
                    }
                    break;
                case 5:
                    if (var3 == 1927390749) {
                        int var38 = (Integer.rotateLeft(-1651682723 ^ var1, 6) - 410687614) * -1651682723;
                        var38 = (int)(6863481847051250511L ^ var1 ^ 409971714550207406L);
                        var2 = (var1 ^ -1306526315) + 2102639860 - 2102639860;
                        var38 = Integer.rotateLeft(-917274587 ^ var1, 12) - 1702503350;
                        var38 = (int)(856016085459462991L ^ var1 ^ -6827312886634137069L);
                        var2 = var1 ^ 181156815 ^ -56274770 ^ -56274770;
                        var38 = (Integer.rotateRight(662133847 ^ var1, 7) - -875442748) * 662133847;
                        var3 -= 2;
                        continue;
                    }

                    if (var3 == -599590811) {
                        int var36 = Integer.rotateRight(221048782 ^ var1, 4) - -1664177875;
                        var2 = (int)(var1 ^ -929625310 ^ 1563169768021741765L ^ 1563169768021741765L);
                        var36 = (Integer.rotateRight(-2058085061 ^ var1, 3) + 697117024) * -2058085061;

                        try {
                            var3 += 4;
                            if ((5843622005655187035L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = (int)(var1 ^ 181156815 ^ -6156062333296837283L ^ -6156062333296837283L);
                        } catch (IllegalStateException var5) {
                            var2 = var1 ^ 181156815;
                        }

                        var3 -= 4;
                        continue;
                    }

                    int var33 = Integer.rotateRight(1368611338 ^ var1, 13) + -449477007;
                    if (var3 == 173670765) {
                        var33 = Integer.rotateRight(2086021899 ^ var1, 18) + 315413904;
                        var2 = (int)(var1 ^ 1570108098 ^ 3015312708473209620L ^ 3015312708473209620L);
                        var33 = (Integer.rotateRight(-1581082565 ^ var1, 7) + -1695674784) * -1581082565;

                        try {
                            if ((6650697256611940161L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = (int)(var1 ^ 181156815 ^ 928514161215774299L ^ 928514161215774299L);
                        } catch (UnsupportedOperationException var6) {
                            var2 = (var1 ^ 181156815) + 501664637 - 501664637;
                        }

                        var3 += 4;
                        continue;
                    }
                    break;
                case 7:
                    if (var3 == 181156815) {
                        int var10000 = Integer.rotateLeft(259649152 ^ var1, 4) + -467566405;
                        if (Cls_834.id_0021()) {
                            try {
                                var3 -= 5;
                                if ((4577373543940450981L ^ var1 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var2 = Integer.reverse(Integer.reverse(var1 ^ -1678718247));
                            } catch (NoSuchElementException var4) {
                                var2 = (var1 ^ -1678718247) + -1927477697 - -1927477697;
                            }

                            var3 += 3;
                        } else {
                            var2 = var1 ^ -947140750;
                            var10000 = (Integer.rotateLeft(1034365148 ^ var1, 10) - 2073792991) * 1034365149;
                            var2 = (var1 ^ 1530288552) + -348117815 - -348117815;
                            var3 += 5;
                        }
                        continue;
                    }
            }

            int var68 = Integer.rotateRight(-667428853 ^ var1, 14) + 857786512;
            var2 = Integer.reverse(Integer.reverse(var1 ^ 181156815));
        }
    }

    private int id_5467(double var1, boolean var3) {
        int var4 = Cls_013.id_0054(-2133858110);
        var4 = System.identityHashCode(this) ^ var4;
        int var5 = var4 ^ -1154173198;
        if ((var5 ^ var4) != -1154173198) {
            int var10000 = (Integer.rotateLeft(1006329392 ^ var4, 10) + 1204684555) * 1006329393;
        }

        if (var3) {
            return var1 <= Double.longBitsToDouble(8492086625216055203L ^ 5335288887925961872L) ? 1 : 0;
        } else {
            return var1 >= Double.longBitsToDouble(-1324801322106552099L ^ -3279963783711594821L) ? 1 : 0;
        }
    }

    private class_2338 id_9809(class_243 var1) {
        int var4 = Cls_013.id_0054(-1232785791);
        var4 = System.identityHashCode(this) ^ var4;
        int var5 = var4 ^ -848479497;
        if ((var5 ^ var4) != -848479497) {
            int var10000 = (Integer.rotateRight(2078807158 ^ var4, 18) - 91756933) * 2078807159;
        }

        double var2 = id_9810(var1) - Math.floor(id_9811(var1)) > Double.longBitsToDouble(-1358564072699970532L ^ -3256963769854220922L)
            ? Math.floor(id_9254(var1)) + 1.0
            : Math.floor(id_9812(var1));
        return new class_2338(class_3532.method_15357(id_9813(var1)), (int)var2, id_2026(var1.method_10215()));
    }

    private class_2338 id_9814(class_2338 var1, double var2, double var4, double var6) {
        try {
            int var8 = 1028061449;
            var8 = Integer.rotateLeft(var8 * 553382855, 15) ^ -2005066555;
            var8 = System.identityHashCode(this) ^ var8;
            var8 = (int)Double.doubleToLongBits(var4) ^ var8;
            int var9 = var8 ^ -90987054;
            if ((var9 ^ var8) != -90987054) {
                int var10000 = (-942318373 ^ var8) + -1259984265;
            }

            if ((189 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var10) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (id_9815(var1) < 0) {
            var2 = -var2;
        }

        if (var1.method_10264() < 0) {
            var4 = -var4;
        }

        if (var1.method_10260() < 0) {
            var6 = -var6;
        }

        return var1.method_10069((int)var2, (int)var4, (int)var6);
    }

    public class_1657 id_9816() {
        try {
            int var14 = 1382620290;
            var14 = Integer.rotateLeft(var14 * -1445180515, 17) ^ -365474134;
            var14 = System.identityHashCode(this) ^ var14;
            int var15 = var14 ^ 1669033330;
            if ((var15 ^ var14) != 1669033330) {
                int var10000 = (823292400 ^ var14) + -387635490;
            }

            if ((273 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var16) {
            throw null;
        }

        class_310 var1 = class_310.method_1551();
        if (var1.field_1724 != null && var1.field_1687 != null) {
            AuraModule var2 = AuraModule.id_4217();
            if (id_2514(var2) && var2.id_4673() instanceof class_1657 var3 && id_9817(var3)) {
                double var18 = var1.field_1724.method_5858(var3);
                double var6 = id_9818(this.id_3431) + 1.0;
                if (var18 <= var6 * var6) {
                    return var3;
                }
            }

            class_1657 var17 = null;
            double var19 = Double.longBitsToDouble(8098919760281660963L ^ 3459789931624984099L);
            double var20 = id_0301(this.id_3431) * id_7812(this.id_3431);

            for (class_1657 var9 : var1.field_1687.method_18456()) {
                if (var9 != var1.field_1724 && id_9817(var9)) {
                    double var10 = id_9819(var1.field_1724, var9);
                    if (var10 <= var20) {
                        double var12 = id_9820(var9);
                        if (var12 < var19) {
                            var19 = var12;
                            var17 = var9;
                        }
                    }
                }
            }

            return var17;
        } else {
            return null;
        }
    }

    private int id_6535(double var1) {
        int var3 = 223613162;
        var3 = Integer.rotateLeft(var3 * -955103307, 3) ^ 1651388116;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 21);
        var3 = (int)Double.doubleToLongBits(var1) ^ var3;
        int var4 = var3 ^ -115392190;
        if ((var4 ^ var3) != -115392190) {
            int var10000 = (-196390488 ^ var3) - -1243190278;
        }

        int var8 = var1 >= Double.longBitsToDouble(6177226701189587598L ^ 7664999652505208040L)
            ? 1
            : (var1 <= Double.longBitsToDouble(-1405510196425983864L ^ -3193706484829140037L) ? -1 : 0);
        if (Cls_834.id_0661() == 0) {
            var8 ^= 60627;
        }

        return var8;
    }

    private static class_2338 id_9821(class_243 var0) {
        try {
            int var4 = -20223326;
            var4 = Integer.rotateLeft(var4 * -1508463431, 13) ^ 976204248;
            var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
            int var5 = var4 ^ 1053699897;
            if ((var5 ^ var4) != 1053699897) {
                int var10000 = (-1073396325 ^ var4) + -1299550494;
            }

            if ((182 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        double var1 = id_9822(var0) - Math.floor(var0.method_10214());
        int var3 = var1 > Double.longBitsToDouble(4145279060127155118L ^ 463700123242142260L)
            ? (int)Math.floor(Cls_718(var0)) + 1
            : (int)Math.floor(var0.method_10214());
        return new class_2338((int)Math.floor(id_4100(var0)), var3, (int)Math.floor(id_9823(var0)));
    }

    private static CallSite id_6968(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -511486680;
            var15 = Integer.rotateLeft(var15 * 1059012011, 4) ^ -1170713908;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 17);
            int var16 = var15 ^ -7403965;
            if ((var16 ^ var15) != -7403965) {
                int var10000 = (504124267 ^ var15) + -1975707707;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_2998 ^ var1.hashCode()) + var5 + F5ControllerModule + var8 ^ id_2998, 9) + F5ControllerModule);
            }

            String[] var9 = id_1027(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public static AutoWebModule id_5046() {
        int var0 = Cls_013.id_0054(-568460436);
        int var1 = var0 ^ 305423596;
        if ((var1 ^ var0) != 305423596) {
            int var10000 = Integer.rotateLeft(-869687424 ^ var0, 12) + -1117261893;
        }

        return id_9804;
    }

    private static CallSite wqscb9o9e6(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ mmmk1dsgg37vg ^ var1.hashCode() ^ var5 + elxljcrtqpr ^ var8 * -1566410757 ^ mmmk1dsgg37vg, 28)
                        ^ elxljcrtqpr
                );
            }

            String[] var9 = kosg76zbsi(new String(var7));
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

    private void id_2799(Cls_261 var1) {
        try {
            int var5 = 419981419;
            var5 = Integer.rotateLeft(var5 * 283253723, 8) ^ 547245867;
            int var6 = var5 ^ 503917244;
            if ((var6 ^ var5) != 503917244) {
                int var10000 = (117523159 ^ var5) - -1643928749;
            }

            if ((763 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (this.id_0007() && this.id_0189.id_0179()) {
            class_310 var2 = class_310.method_1551();
            if (var2.field_1724 != null && var2.field_1687 != null) {
                if (var1.id_1704() instanceof class_2693 var3) {
                    class_2338 var8 = var3.method_11677();
                    if (this.id_7939.contains(var8)) {
                        this.id_7939.remove(var8);
                        var2.field_1724.field_3944.method_52787(new class_2877(var8, true, "Â§bMoondlc", "Â§cDestroy", "", ""));
                        var1.id_4322();
                    }
                }
            }
        }
    }

    private static boolean id_7926(class_310 var0, class_2338 var1) {
        return var0.field_1687.method_8320(var1).method_45474();
    }

    private static boolean id_9824(class_310 var0, class_2338 var1) {
        return var0.field_1687.method_8320(var1).method_45474();
    }

    public static boolean id_9825() {
        if (!id_9804.id_0007()) {
            return false;
        }

        class_1657 var0 = id_9804.id_9816();
        if (var0 == null) {
            return false;
        }

        ArrayList<class_2338> var1 = new ArrayList<>();
        ArrayList<class_2338> var2 = new ArrayList<>();
        id_9804.id_9826(var0, var1, var2);
        class_310 var3 = class_310.method_1551();
        if (var3.field_1687 == null) {
            return false;
        }

        List<class_2338> var4 = var1.stream().distinct().filter(varP -> id_9824(var3, varP)).collect(Collectors.toList());
        List<class_2338> var5 = var2.stream().distinct().filter(varP -> id_7926(var3, varP)).collect(Collectors.toList());
        List<class_2338> var6 = id_9804.id_9827(var0, var4);
        List<class_2338> var7 = id_9804.id_9827(var0, var5);
        return !var6.isEmpty() || !var7.isEmpty();
    }

    private List<class_2338> id_9828(class_243 var1) {
        ArrayList<class_2338> var2 = new ArrayList<>();
        double var3 = var1.method_10216() - Math.floor(var1.method_10216());
        double var5 = var1.method_10215() - Math.floor(var1.method_10215());
        int var7 = this.id_6535(var3);
        int var8 = this.id_6535(var5);
        class_2338 var9 = this.id_9809(var1);
        var2.add(var9);

        for (int var10 = 0; var10 <= Math.abs(var7); var10++) {
            for (int var11 = 0; var11 <= Math.abs(var8); var11++) {
                int var12 = var10 * var7;
                int var13 = var11 * var8;
                var2.add(var9.method_10069(var12, 0, var13));
            }
        }

        return var2.stream().distinct().toList();
    }

    public void id_9826(class_1657 var1, List<class_2338> var2, List<class_2338> var3) {
        class_310 var4 = class_310.method_1551();
        if (var4.field_1724 != null && var4.field_1687 != null) {
            class_243 var5 = var1.method_19538();
            boolean var6 = this.id_4434(var1);
            if (var1 != var4.field_1724 && this.id_9805.id_0179() && !var6) {
                var5 = id_1508.id_6502(var1, this.id_9806.id_0175());
            }

            ArrayList<class_2338> var7 = new ArrayList<>();
            ArrayList<class_2338> var8 = new ArrayList<>();
            if (this.id_9476.id_0179()) {
                var7.addAll(this.id_9828(var5));
                var8.addAll(this.id_7617(var5));
            } else {
                class_2338 var9 = id_9821(var5);
                var7.add(var9);
                var8.add(var9.method_10095());
                var8.add(var9.method_10072());
                var8.add(var9.method_10078());
                var8.add(var9.method_10067());
            }

            boolean var12 = this.id_0189.id_0179() && this.id_9829() != -1;
            if (var12) {
                for (class_2338 var11 : var7) {
                    var3.add(var11.method_10084());
                }
            } else if (this.Cls_678.id_0179()) {
                for (class_2338 var15 : var7) {
                    var2.add(var15.method_10084());
                }
            }

            if (this.id_9479.id_0179()) {
                var2.addAll(var7);
            }

            if (this.id_2736.id_0179()) {
                var2.addAll(var8);
            }

            if (this.id_7361.id_0179()) {
                for (class_2338 var16 : var8) {
                    var2.add(var16.method_10084());
                }
            }
        }
    }

    private boolean id_4434(class_1657 var1) {
        int var9 = -579670989;
        var9 = Integer.rotateLeft(var9 * -275777819, 22) ^ 1280326153;
        var9 = System.identityHashCode(this) ^ var9;
        int var10 = var9 ^ 795520267;
        if ((var10 ^ var9) != 795520267) {
            int var10000 = (-233291464 ^ var9) - -654236347;
        }

        class_310 var2 = id_9830();
        if (var2.field_1687 == null) {
            return false;
        }

        class_238 var3 = id_5625(var1);
        class_2338 var4 = var1.method_24515();

        for (int var5 = id_9831(var4) - 1; var5 <= id_9832(var4) + 1; var5++) {
            for (int var6 = id_9833(var4) - 1; var6 <= id_9834(var4) + 2; var6++) {
                for (int var7 = id_3988(var4) - 1; var7 <= id_9835(var4) + 1; var7++) {
                    class_2338 var8 = new class_2338(var5, var6, var7);
                    if (var3.method_994(new class_238(var8)) && var2.field_1687.method_8320(var8).method_26204() == class_2246.field_10343) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private List id_7617(class_243 var1) {
        class_2338 var2 = class_2338.method_49637(var1.method_10216(), var1.method_10214(), var1.method_10215());
        ArrayList var3 = new ArrayList();
        double var4 = Math.abs(var1.method_10216()) - Math.floor(Math.abs(var1.method_10216()));
        double var6 = Math.abs(var1.method_10215()) - Math.floor(Math.abs(var1.method_10215()));
        int var8 = this.id_5467(var4, false);
        int var9 = this.id_5467(var4, true);
        int var10 = this.id_5467(var6, false);
        int var11 = this.id_5467(var6, true);

        for (int var12 = 1; var12 < var8 + 1; var12++) {
            var3.add(this.id_9814(var2, var12, 0.0, 1 + var10));
            var3.add(this.id_9814(var2, var12, 0.0, -(1 + var11)));
        }

        for (int var13 = 0; var13 <= var9; var13++) {
            var3.add(this.id_9814(var2, -var13, 0.0, 1 + var10));
            var3.add(this.id_9814(var2, -var13, 0.0, -(1 + var11)));
        }

        for (int var14 = 1; var14 < var10 + 1; var14++) {
            var3.add(this.id_9814(var2, 1 + var8, 0.0, var14));
            var3.add(this.id_9814(var2, -(1 + var9), 0.0, var14));
        }

        for (int var15 = 0; var15 <= var11; var15++) {
            var3.add(this.id_9814(var2, 1 + var8, 0.0, -var15));
            var3.add(this.id_9814(var2, -(1 + var9), 0.0, -var15));
        }

        return var3.stream().distinct().toList();
    }

    private static double id_9254(class_243 var0) {
        int var1 = Cls_013.id_0054(-687146185);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1129321935;
        if ((var2 ^ var1) != 1129321935) {
            int var10000 = (Integer.rotateLeft(-1805979912 ^ var1, 5) + -77557949) * -1805979911;
        }

        return var0.method_10214();
    }

    private static int id_9815(class_2338 var0) {
        int var1 = 1784297745;
        var1 = Integer.rotateLeft(var1 * -1803067607, 11) ^ -94849048;
        int var2 = var1 ^ 521647188;
        if ((var2 ^ var1) != 521647188) {
            int var10000 = (1968016709 ^ var1) - -1927651906;
        }

        return var0.method_10263();
    }

    public static boolean id_4451() {
        int var0 = Cls_013.id_0054(565124360);
        int var1 = var0 ^ 683185674;
        if ((var1 ^ var0) != 683185674) {
            int var10000 = Integer.rotateRight(152537858 ^ var0, 4) + 506950777;
        }

        return id_9804 != null && id_9804.id_0007() && id_9804.id_4317;
    }

    private boolean Cls_646() {
        int var1 = -45387104;
        var1 = Integer.rotateLeft(var1 * -57826981, 6) ^ -1028129744;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 22);
        int var2 = var1 ^ -1575818229;
        if ((var2 ^ var1) != -1575818229) {
            int var10000 = (1599708843 ^ var1) - -577769783;
        }

        return !this.id_9805.id_0179();
    }

    private static boolean id_9817(class_1657 var0) {
        int var1 = 978639100;
        var1 = Integer.rotateLeft(var1 * 211759139, 18) ^ -177071200;
        int var2 = var1 ^ -508773502;
        if ((var2 ^ var1) != -508773502) {
            int var10000 = (-604478594 ^ var1) + -1531956504;
        }

        if (!var0.method_5805() || var0.method_7325()) {
            int var4 = 0;
            if (Cls_834.id_0661() == 0) {
                var4 = 0 ^ '\uC5FE';
            }

            return var4 != 0;
        } else {
            return AntiBotModule.id_3137(var0) ? false : !Cls_617(Moondlc.getInstance()).id_0177(var0.method_5477().getString());
        }
    }

    private static double id_9820(class_1657 var0) {
        class_310 var1 = class_310.method_1551();
        if (var1.field_1724 == null) {
            return 360.0;
        }

        class_243 var2 = var1.field_1724.method_33571();
        double var3 = var0.method_23317() - var2.field_1352;
        double var5 = var0.method_23318() + var0.method_5829().method_17940() / 2.0 - var2.field_1351;
        double var7 = var0.method_23321() - var2.field_1350;
        double var9 = Math.sqrt(var3 * var3 + var7 * var7);
        float var11 = (float)Math.toDegrees(Math.atan2(var7, var3)) - 90.0F;
        float var12 = (float)(-Math.toDegrees(Math.atan2(var5, var9)));
        float var13 = Math.abs(id_9836(var1.field_1724.method_36454() - var11));
        float var14 = Math.abs(var1.field_1724.method_36455() - var12);
        return Math.sqrt(var13 * var13 + var14 * var14);
    }

    private static float id_9836(float var0) {
        float var1 = 0.0F;
        int var4 = 0;
        int var2 = -1581679338;
        var2 = Integer.rotateLeft(var2 * -404375547, 11) ^ 1744953353;
        int var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -1196537418 ^ -1877721975)));

        while (true) {
            switch (Integer.reverse(var3) ^ var2 ^ -1877721975) {
                case -1907544259:
                    int var57 = Integer.rotateLeft(1523437901 ^ var2, 14) - 55179150;
                    var57 = (int)(-7458102338220922033L ^ var2 ^ 256849327219580207L);
                    var57 = (int)(-5733725666260743205L ^ var2 ^ -8019255853845525238L);
                    var3 = Integer.reverse(var2 ^ 723059445 ^ -1877721975) + -973328658 - -973328658;
                    var57 = (int)(3972756589843474013L ^ var2 ^ -2354531723915705451L);
                    var3 = Integer.reverse(var2 ^ -1196537418 ^ -1877721975);
                    var4--;
                    break;
                case -1703671496:
                    int var56 = Integer.rotateLeft(1723973160 ^ var2, 15) + 1976804883;

                    try {
                        var4 -= 4;
                        if ((3834135900683268725L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -1196537418 ^ -1877721975)));
                    } catch (NoSuchElementException var6) {
                        var3 = Integer.reverse(var2 ^ -1196537418 ^ -1877721975) + -560413313 - -560413313;
                    }

                    var4 += 4;
                    break;
                case -1573297217:
                    int var54 = Integer.rotateRight(1856065895 ^ var2, 16) - 1776712372;
                    var3 = Integer.reverse(var2 ^ -196749850 ^ -1877721975) + 1008402671 - 1008402671;
                    var54 = (Integer.rotateRight(1604879639 ^ var2, 14) - -1715094268) * 1604879639;

                    try {
                        var4 -= 5;
                        if ((-8925387193797949589L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = (int)(Integer.reverse(var2 ^ -1196537418 ^ -1877721975) ^ -1015504702699743415L ^ -1015504702699743415L);
                    } catch (IllegalArgumentException var5) {
                        var3 = (int)(Integer.reverse(var2 ^ -1196537418 ^ -1877721975) ^ 2014537750875928282L ^ 2014537750875928282L);
                    }

                    var4++;
                    break;
                case -1494430232:
                    int var52 = Integer.rotateLeft(-1882940023 ^ var2, 4) + 1831645906;
                    var52 = (int)(5581705637027703631L ^ var2 ^ -7342975043968092355L);

                    try {
                        if ((-2911177145766168929L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -1196537418 ^ -1877721975)));
                    } catch (ArithmeticException var9) {
                        var3 = Integer.reverse(var2 ^ -1196537418 ^ -1877721975) ^ 1668076814 ^ 1668076814;
                    }

                    var4 += 2;
                    break;
                case -1301840315:
                    int var51 = Integer.rotateRight(1819721451 ^ var2, 16) + 650034608;
                    var1 += Float.intBitsToFloat(Integer.reverse(-1107083214) ^ 263635069);

                    try {
                        var4++;
                        if ((5127295267342913787L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = Integer.reverse(var2 ^ 1600857579 ^ -1877721975) + -1048736592 - -1048736592;
                    } catch (ArithmeticException var12) {
                        var3 = (int)(Integer.reverse(var2 ^ 1600857579 ^ -1877721975) ^ 7344337884094636285L ^ 7344337884094636285L);
                    }
                    break;
                case -1196537418:
                    int var49 = (Integer.rotateRight(1638307099 ^ var2, 15) + -678843008) * 1638307099;
                    var1 = var0 % Float.intBitsToFloat(Integer.rotateLeft(-936758949 ^ -1067667109, 3));
                    if (var1 >= Float.intBitsToFloat(67173354 - -1060307990)) {
                        var3 = Integer.reverse(var2 ^ -235145486 ^ -1877721975) ^ -1429054617 ^ -1429054617;
                        var49 = (Integer.rotateLeft(1902976308 ^ var2, 17) - -1064032121) * 1902976309;
                        var3 = Integer.reverse(var2 ^ 807114138 ^ -1877721975);
                        var4 += 5;
                    } else {
                        try {
                            var4 -= 3;
                            var3 = Integer.reverse(var2 ^ 113821241 ^ -1877721975);
                        } catch (NoSuchElementException var11) {
                            var3 = Integer.reverse(var2 ^ 113821241 ^ -1877721975) + 670490971 - 670490971;
                        }

                        var4 += 5;
                    }
                    break;
                case -368133541:
                    int var48 = (Integer.rotateRight(-2100563886 ^ var2, 3) + -619726551) * -2100563885;
                    var3 = (int)(Integer.reverse(var2 ^ -1196537418 ^ -1877721975) ^ 9100056267044623938L ^ 9100056267044623938L);
                    var4++;
                    break;
                case 113821241:
                    int var45 = Integer.rotateLeft(-1254490784 ^ var2, 9) + -161264165;
                    if (!(var1 < Cls_196(-1278987276 - -258984972))) {
                        var45 = (int)(-4760845067309196515L ^ var2 ^ -3155470788419856883L);
                        var3 = Integer.reverse(var2 ^ 1600857579 ^ -1877721975) + -870425360 - -870425360;
                        var4 -= 2;
                    } else {
                        var45 = (int)(5209613954875718599L ^ var2 ^ 8495009501368892745L);
                        var3 = Integer.reverse(var2 ^ -1301840315 ^ -1877721975);
                        var4++;
                    }
                    break;
                case 331261119:
                    int var43 = Integer.rotateRight(-726131446 ^ var2, 13) + -961993871;
                    var3 = Integer.reverse(var2 ^ -1196537418 ^ -1877721975) + -851568163 - -851568163;
                    var43 = (Integer.rotateLeft(-435106700 ^ var2, 15) - -530161337) * -435106699;
                    var4 += 5;
                    break;
                case 635516906:
                    int var41 = (Integer.rotateLeft(-1139267652 ^ var2, 10) - -884314369) * -1139267651;
                    var41 = (int)(2105756389056547142L ^ var2 ^ -5621003878822864989L);
                    var3 = (int)(Integer.reverse(var2 ^ -1196537418 ^ -1877721975) ^ 6501347040963451722L ^ 6501347040963451722L);
                    break;
                case 744364636:
                    int var38 = Integer.rotateLeft(-257919388 ^ var2, 17) - 667678039;
                    var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -22386264 ^ -1877721975)));
                    var38 = Integer.rotateRight(1608328910 ^ var2, 14) - -1608166867;
                    var38 = (int)(-2539590448057400101L ^ var2 ^ -2120503198395394990L);
                    var3 = Integer.reverse(var2 ^ -1196537418 ^ -1877721975) ^ 1732714043 ^ 1732714043;
                    var4 -= 5;
                    break;
                case 747639831:
                    int var36 = (Integer.rotateRight(-222429037 ^ var2, 17) + 1767878920) * -222429037;
                    var3 = (int)(Integer.reverse(var2 ^ -195315127 ^ -1877721975) ^ 3246681952686021139L ^ 3246681952686021139L);
                    var36 = (Integer.rotateLeft(-1499931888 ^ var2, 7) + 819996203) * -1499931887;

                    try {
                        var4 += 2;
                        if ((-8364642926024950823L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = Integer.reverse(var2 ^ -1196537418 ^ -1877721975);
                    } catch (UnsupportedOperationException var10) {
                        var3 = Integer.reverse(var2 ^ -1196537418 ^ -1877721975) + 696335855 - 696335855;
                    }

                    var4 -= 3;
                    break;
                case 807114138:
                    int var34 = (Integer.rotateLeft(-419901191 ^ var2, 15) + -58790558) * -419901191;
                    var34 = (int)(2615041914588949327L ^ var2 ^ 69949942683788613L);
                    var1 -= Float.intBitsToFloat(Integer.reverse(-901176049) ^ -1290759597);
                    var3 = Integer.reverse(var2 ^ 113821241 ^ -1877721975) + -1354692497 - -1354692497;
                    var4 -= 3;
                    break;
                case 1178948656:
                    int var32 = (Integer.rotateLeft(-612411043 ^ var2, 14) - -1731628674) * -612411043;
                    var32 = (int)(1859414213531069263L ^ var2 ^ 1418778031081233994L);

                    try {
                        if ((-5415752936793978475L ^ var2 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -1196537418 ^ -1877721975)));
                    } catch (IllegalStateException var8) {
                        var3 = Integer.reverse(var2 ^ -1196537418 ^ -1877721975);
                    }

                    var4 -= 5;
                    break;
                case 1523380697:
                    int var29 = (Integer.rotateLeft(-315515851 ^ var2, 16) - -1117812314) * -315515851;
                    var29 = (int)(3423635152341101391L ^ var2 ^ -7394766439682805033L);
                    var3 = (int)(Integer.reverse(var2 ^ -1877176533 ^ -1877721975) ^ 8854889342001953043L ^ 8854889342001953043L);
                    var29 = (Integer.rotateRight(559116439 ^ var2, 7) - 225984900) * 559116439;
                    var3 = (int)(Integer.reverse(var2 ^ -1196537418 ^ -1877721975) ^ 4475897991180883929L ^ 4475897991180883929L);
                    var4 += 2;
                    break;
                case 1592803164:
                    int var26 = Integer.rotateLeft(1785283852 ^ var2, 16) - -417530961;
                    var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 968201239 ^ -1877721975)));
                    var26 = Integer.rotateRight(-656535762 ^ var2, 14) - 1195472333;
                    var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -1208651813 ^ -1877721975)));
                    var26 = (Integer.rotateLeft(622710360 ^ var2, 7) + -2097570845) * 622710361;
                    var3 = Integer.reverse(var2 ^ -1196537418 ^ -1877721975) + -1549851836 - -1549851836;
                    var4 -= 2;
                    break;
                case 1600857579:
                    int var25 = (Integer.rotateRight(-426232174 ^ var2, 15) + -255051031) * -426232173;
                    return var1;
                case 1760268421:
                    int var23 = (Integer.rotateLeft(-761551587 ^ var2, 13) - -2060018242) * -761551587;
                    var23 = (int)(1164474211387108175L ^ var2 ^ -1499554527454851709L);

                    try {
                        if ((-4269563153293410915L ^ var2 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var3 = Integer.reverse(var2 ^ -1196537418 ^ -1877721975) ^ 1667803419 ^ 1667803419;
                    } catch (IllegalStateException var7) {
                        var3 = Integer.reverse(var2 ^ -1196537418 ^ -1877721975) ^ 467813711 ^ 467813711;
                    }

                    var4 += 3;
                    break;
                default:
                    int var10000 = Integer.rotateLeft(-913818783 ^ var2, 12) + 1809633274;
                    var10000 = (int)(809123306104220495L ^ var2 ^ -2897922211753378908L);
                    var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -1196537418 ^ -1877721975)));
            }
        }
    }

    public List<class_2338> id_9827(class_1657 var1, List<class_2338> var2) {
        try {
            int var13 = -1534967239;
            var13 = Integer.rotateLeft(var13 * -1494688379, 9) ^ -864609516;
            var13 = System.identityHashCode(this) ^ var13;
            int var14 = var13 ^ 666538011;
            if ((var14 ^ var13) != 666538011) {
                int var10000 = (-2093428190 ^ var13) - -1310640638;
            }

            if ((909 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var15) {
            throw null;
        }

        class_310 var3 = id_9837();
        if (var3.field_1724 != null && var3.field_1687 != null) {
            AutoTrapModule var4 = AutoTrapModule.id_4671();
            if (var4.id_0007() && !var4.id_3433.id_0179()) {
                List<class_2338> var5 = (List<class_2338>)id_1756(var4, var1);
                if (var5.isEmpty()) {
                    return var2;
                }

                ArrayList<class_2338> var6 = new ArrayList<>();
                class_243 var7 = id_9838(var3.field_1724);

                for (class_2338 var9 : var2) {
                    boolean var10 = false;

                    for (class_2338 var12 : var5) {
                        if (id_9839(id_9840(var3.field_1687, var12)) && this.id_9841(var7, var12.method_46558(), var9)) {
                            var10 = true;
                            break;
                        }
                    }

                    if (!var10) {
                        var6.add(var9);
                    }
                }

                return var6;
            } else {
                return var2;
            }
        } else {
            return var2;
        }
    }

    public int id_9829() {
        int var6 = Cls_013.id_0054(1421146386);
        int var7 = var6 ^ -628372500;
        if ((var7 ^ var6) != -628372500) {
            int var10000 = (Integer.rotateRight(-1908460802 ^ var6, 4) - 1040501757) * -1908460801;
        }

        class_310 var1 = class_310.method_1551();
        if (var1.field_1724 == null) {
            return -1;
        }

        for (int var2 = 0; var2 < Integer.rotateLeft(251092019 ^ 251091123, 25); var2++) {
            class_1799 var3 = var1.field_1724.method_31548().method_5438(var2);
            if (!var3.method_7960()) {
                class_1792 var4 = var3.method_7909();
                String var5 = class_7923.field_41178.method_10221(var4).method_12832();
                if (var5.contains("sign") && !var5.contains("hanging")) {
                    return var2;
                }
            }
        }

        return -1;
    }

    private static int id_9831(class_2338 var0) {
        int var1 = Cls_013.id_0054(-1525047150);
        int var2 = var1 ^ 682918820;
        if ((var2 ^ var1) != 682918820) {
            int var10000 = (Integer.rotateRight(-1918033098 ^ var1, 4) - 743760581) * -1918033097;
        }

        return var0.method_10263();
    }

    private static double id_9811(class_243 var0) {
        int var1 = -878132392;
        var1 = Integer.rotateLeft(var1 * -611343881, 24) ^ -749203500;
        int var2 = var1 ^ -565138821;
        if ((var2 ^ var1) != -565138821) {
            int var10000 = (368601379 ^ var1) - -1217177872;
        }

        return var0.method_10214();
    }

    private static Cls_769 Cls_617(Moondlc var0) {
        int var1 = 1483264613;
        var1 = Integer.rotateLeft(var1 * -143124581, 6) ^ -1798748372;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 14);
        int var2 = var1 ^ -1270159605;
        if ((var2 ^ var1) != -1270159605) {
            int var10000 = (-333302418 ^ var1) - -1378214567;
        }

        return var0.getFriendManager();
    }

    private static List id_1756(AutoTrapModule var0, class_1657 var1) {
        int var2 = -1522214470;
        var2 = Integer.rotateLeft(var2 * 575431555, 19) ^ 179130261;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 9);
        int var3 = var2 ^ 1658748911;
        if ((var3 ^ var2) != 1658748911) {
            int var10000 = (-946166187 ^ var2) + 1703372406;
        }

        return var0.id_9842(var1);
    }

    private static String id_9843(String var0, int var1, int var2, int var3) {
        int var6 = 631536246;
        var6 = Integer.rotateLeft(var6 * 665275057, 10) ^ -1901181893;
        var6 = Integer.rotateRight(var1 ^ var6, 17);
        var6 = Integer.rotateLeft(var2 ^ var6, 6);
        int var7 = var6 ^ -460940967;
        if ((var7 ^ var6) != -460940967) {
            int var10000 = (-1054678225 ^ var6) - -495597166;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -2086731972) + var5 ^ id_2540, 17) ^ var2 + id_9808);
        }

        return new String(var4);
    }

    private static int id_9833(class_2338 var0) {
        int var1 = -1187254830;
        var1 = Integer.rotateLeft(var1 * -140183281, 24) ^ -53782307;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 28);
        int var2 = var1 ^ -621710376;
        if ((var2 ^ var1) != -621710376) {
            int var10000 = (1674223114 ^ var1) - 409479195;
        }

        return var0.method_10264();
    }

    private static int id_2026(double var0) {
        int var2 = Cls_013.id_0054(-1772733494);
        var2 = Integer.rotateRight((int)Double.doubleToLongBits(var0) ^ var2, 15);
        int var3 = var2 ^ 1242290012;
        if ((var3 ^ var2) != 1242290012) {
            int var10000 = (Integer.rotateRight(-597824362 ^ var2, 14) - -1279441563) * -597824361;
        }

        return class_3532.method_15357(var0);
    }

    private static boolean id_2514(AuraModule var0) {
        int var1 = 9822201;
        var1 = Integer.rotateLeft(var1 * -1674502229, 17) ^ 733264340;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1250606268;
        if ((var2 ^ var1) != -1250606268) {
            int var10000 = (-1243571011 ^ var1) + 860834549;
        }

        return var0.id_0007();
    }

    private static int id_9834(class_2338 var0) {
        int var1 = 133818591;
        var1 = Integer.rotateLeft(var1 * -1236098631, 17) ^ -908252670;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 944634165;
        if ((var2 ^ var1) != 944634165) {
            int var10000 = (1068765674 ^ var1) - -1862022310;
        }

        return var0.method_10264();
    }

    private static double Cls_718(class_243 var0) {
        int var1 = Cls_013.id_0054(358862292);
        int var2 = var1 ^ -252281986;
        if ((var2 ^ var1) != -252281986) {
            int var10000 = Integer.rotateRight(-443173206 ^ var1, 15) + -780223023;
        }

        return var0.method_10214();
    }

    private static double id_9823(class_243 var0) {
        int var1 = 1111254565;
        var1 = Integer.rotateLeft(var1 * -695518895, 11) ^ -338461591;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 5);
        int var2 = var1 ^ -202765804;
        if ((var2 ^ var1) != -202765804) {
            int var10000 = (-1311347663 ^ var1) - 940031948;
        }

        return var0.method_10215();
    }

    private static float id_0301(Cls_366 var0) {
        int var1 = -874761804;
        var1 = Integer.rotateLeft(var1 * -32753533, 15) ^ 1487398122;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 21);
        int var2 = var1 ^ -704117042;
        if ((var2 ^ var1) != -704117042) {
            int var10000 = (500447098 ^ var1) - -135336845;
        }

        return var0.id_0175();
    }

    private static double id_9812(class_243 var0) {
        int var1 = -1282669456;
        var1 = Integer.rotateLeft(var1 * -784135213, 4) ^ -884001901;
        int var2 = var1 ^ -1522582121;
        if ((var2 ^ var1) != -1522582121) {
            int var10000 = (380844519 ^ var1) + -1211133728;
        }

        return var0.method_10214();
    }

    private static String id_0537(String var0, int var1, int var2, int var3) {
        int var4 = 4282818;
        var4 = Integer.rotateLeft(var4 * 297866267, 11) ^ 1674289346;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 28);
        var4 = var3 ^ var4;
        int var5 = var4 ^ -1634976680;
        if ((var5 ^ var4) != -1634976680) {
            int var10000 = (-1630706278 ^ var4) + 464150903;
        }

        return id_9843(var0, var1, var2, var3);
    }

    private static class_2680 id_9840(class_638 var0, class_2338 var1) {
        int var2 = Cls_013.id_0054(-805233094);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 998915521;
        if ((var3 ^ var2) != 998915521) {
            int var10000 = (Integer.rotateRight(-343202821 ^ var2, 16) + -1976108384) * -343202821;
        }

        return var0.method_8320(var1);
    }

    private static class_310 id_9837() {
        int var0 = Cls_013.id_0054(-2065292493);
        int var1 = var0 ^ -138385412;
        if ((var1 ^ var0) != -138385412) {
            int var10000 = Integer.rotateRight(1931887823 ^ var0, 17) - -167775156;
        }

        return class_310.method_1551();
    }

    private static float Cls_196(int var0) {
        int var1 = Cls_013.id_0054(-1048321752);
        int var2 = var1 ^ -1254527284;
        if ((var2 ^ var1) != -1254527284) {
            int var10000 = Integer.rotateLeft(1958383588 ^ var1, 17) - 653593559;
        }

        return Float.intBitsToFloat(var0);
    }

    private static double id_4100(class_243 var0) {
        int var1 = -1756634544;
        var1 = Integer.rotateLeft(var1 * -1255148289, 21) ^ -1320147013;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -968297111;
        if ((var2 ^ var1) != -968297111) {
            int var10000 = (1359157049 ^ var1) + -1784634935;
        }

        return var0.method_10216();
    }

    private static class_243 id_9838(class_746 var0) {
        int var1 = Cls_013.id_0054(-335498675);
        int var2 = var1 ^ 734385022;
        if ((var2 ^ var1) != 734385022) {
            int var10000 = (Integer.rotateRight(-943365837 ^ var1, 11) + 893674600) * -943365837;
        }

        return var0.method_33571();
    }

    private static String[] kosg76zbsi(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static float id_7812(Cls_366 var0) {
        int var1 = Cls_013.id_0054(-906759847);
        int var2 = var1 ^ -1771717467;
        if ((var2 ^ var1) != -1771717467) {
            int var10000 = (Integer.rotateLeft(1603685884 ^ var1, 14) - -1752100673) * 1603685885;
        }

        return var0.id_0175();
    }

    private static class_238 id_5625(class_1657 var0) {
        int var1 = Cls_013.id_0054(-61211770);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 15);
        int var2 = var1 ^ -1599139211;
        if ((var2 ^ var1) != -1599139211) {
            int var10000 = (Integer.rotateRight(1559685619 ^ var1, 14) + 1178858408) * 1559685619;
        }

        return var0.method_5829();
    }

    private static boolean id_9839(class_2680 var0) {
        int var1 = 18964831;
        var1 = Integer.rotateLeft(var1 * -1947522049, 4) ^ 577442384;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1839251570;
        if ((var2 ^ var1) != 1839251570) {
            int var10000 = (1820434733 ^ var1) + -2080828332;
        }

        return var0.method_45474();
    }

    private static int id_9832(class_2338 var0) {
        int var1 = Cls_013.id_0054(909702546);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1824560115;
        if ((var2 ^ var1) != 1824560115) {
            int var10000 = Integer.rotateLeft(1526228577 ^ var1, 14) + 141690106;
            var10000 = (int)(-7472940333537105073L ^ var1 ^ 7910716893935738180L);
        }

        return var0.method_10263();
    }

    private static double id_9813(class_243 var0) {
        int var1 = Cls_013.id_0054(712851567);
        int var2 = var1 ^ -834806940;
        if ((var2 ^ var1) != -834806940) {
            int var10000 = Integer.rotateRight(-465528053 ^ var1, 15) + -1473223280;
        }

        return var0.method_10216();
    }

    private static double id_9819(class_746 var0, class_1297 var1) {
        int var2 = -1666820093;
        var2 = Integer.rotateLeft(var2 * -513424075, 28) ^ 978448375;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 13);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1926702948;
        if ((var3 ^ var2) != -1926702948) {
            int var10000 = (294551711 ^ var2) + -1667626312;
        }

        return var0.method_5858(var1);
    }

    private static int id_3988(class_2338 var0) {
        int var1 = -1542523205;
        var1 = Integer.rotateLeft(var1 * -511084783, 8) ^ 2059356144;
        int var2 = var1 ^ 786181275;
        if ((var2 ^ var1) != 786181275) {
            int var10000 = (-1965893088 ^ var1) - -889707414;
        }

        return var0.method_10260();
    }

    private static class_310 id_9830() {
        int var0 = 1842368495;
        var0 = Integer.rotateLeft(var0 * 818790107, 24) ^ -1683649036;
        int var1 = var0 ^ -342218898;
        if ((var1 ^ var0) != -342218898) {
            int var10000 = (-2041943935 ^ var0) + 876886238;
        }

        return class_310.method_1551();
    }

    private static String[] id_1027(String var0) {
        int var5 = 479298315;
        var5 = Integer.rotateLeft(var5 * -20424327, 27) ^ -465578761;
        int var6 = var5 ^ -1075518526;
        if ((var6 ^ var5) != -1075518526) {
            int var10000 = (-1552588599 ^ var5) - 734782290;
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

    private boolean id_9841(class_243 var1, class_243 var2, class_2338 var3) {
        double var4 = var2.field_1352 - var1.field_1352;
        double var6 = var2.field_1351 - var1.field_1351;
        double var8 = var2.field_1350 - var1.field_1350;
        double var10 = var1.method_1022(var2);
        int var12 = (int)Math.ceil(var10 * 10.0);

        for (int var13 = 0; var13 <= var12; var13++) {
            double var14 = (double)var13 / var12;
            double var16 = var1.field_1352 + var4 * var14;
            double var18 = var1.field_1351 + var6 * var14;
            double var20 = var1.field_1350 + var8 * var14;
            if (Math.floor(var16) == var3.method_10263() && Math.floor(var18) == var3.method_10264() && Math.floor(var20) == var3.method_10260()) {
                return true;
            }
        }

        return false;
    }

    private static float id_9818(Cls_366 var0) {
        int var1 = Cls_013.id_0054(573687871);
        int var2 = var1 ^ 34489580;
        if ((var2 ^ var1) != 34489580) {
            int var10000 = (Integer.rotateRight(541035731 ^ var1, 7) + -334517048) * 541035731;
        }

        return var0.id_0175();
    }

    private static double id_9810(class_243 var0) {
        int var1 = 2117223034;
        var1 = Integer.rotateLeft(var1 * 572253349, 13) ^ 1998334629;
        int var2 = var1 ^ -618935194;
        if ((var2 ^ var1) != -618935194) {
            int var10000 = (-1524003300 ^ var1) + -1511144906;
        }

        return var0.method_10214();
    }

    private static double id_9822(class_243 var0) {
        int var1 = -441403331;
        var1 = Integer.rotateLeft(var1 * 1219531631, 3) ^ -1116488452;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 26);
        int var2 = var1 ^ -246993317;
        if ((var2 ^ var1) != -246993317) {
            int var10000 = (351770214 ^ var1) - -886420596;
        }

        return var0.method_10214();
    }

    private static int id_9835(class_2338 var0) {
        int var1 = 238645010;
        var1 = Integer.rotateLeft(var1 * -2002675755, 5) ^ -850152128;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 5);
        int var2 = var1 ^ -792507905;
        if ((var2 ^ var1) != -792507905) {
            int var10000 = (-554031379 ^ var1) + 993823096;
        }

        return var0.method_10260();
    }
}
