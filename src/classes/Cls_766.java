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
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_1839;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_9323;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public class Cls_766 implements Cls_595 {
    private static Pattern id_11091 = Pattern.compile("^[a-zA-Z0-9_]{3,16}$");
    private static final int id_11092 = 825703192;
    private static final int id_11093 = -909764523;
    private static final int j91gkuv6ozo = -113356325;
    private static final int p3cx53pcr6pi4 = 291291095;



    public static boolean Cls_659(class_1297 var0) {
        int var1 = 269492215;
        var1 = Integer.rotateLeft(var1 * -1133762131, 8) ^ -1408152460;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1632884717;
        if ((var2 ^ var1) != -1632884717) {
            int var10000 = (-1900267548 ^ var1) - 2141625977;
        }

        return id_11094(var0, 0.0F);
    }

    public static boolean id_2260() {
        int var2 = 1845600385;
        var2 = Integer.rotateLeft(var2 * 2112236879, 10) ^ -103347193;
        int var3 = var2 ^ -673207377;
        if ((var3 ^ var2) != -673207377) {
            int var10000 = (-1176630482 ^ var2) - -1582392762;
        }

        if (mc.field_1724 != null && id_5636(mc.field_1724)) {
            class_1799 var0 = mc.field_1724.method_6030();
            if (var0.method_7960()) {
                return false;
            }

            if (id_0014(var0).method_57832(class_9334.field_50075)) {
                return true;
            }

            class_1839 var1 = var0.method_7976();
            return var1 == class_1839.field_8950 || var1 == class_1839.field_8946;
        } else {
            return false;
        }
    }

    private static String[] id_11095(String var0) {
        int var5 = -1109727080;
        var5 = Integer.rotateLeft(var5 * -1345444599, 25) ^ -1491108878;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -793531142;
        if ((var6 ^ var5) != -793531142) {
            int var10000 = (1835615330 ^ var5) + -1565955042;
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

    private static boolean id_3536(class_238 var0, class_2338 var1) {
        int var2 = Cls_510.id_8487(-434825827);
        int var3 = var2 ^ 2014168041;
        if ((var3 ^ var2) != 2014168041) {
            int var10000 = (Integer.rotateLeft(-1642539404 ^ var2, 6) - 694130503) * -1642539403;
        }

        return id_11096(var0, var1);
    }

    public static boolean id_11097(class_243 var0) {
        int var2 = -193833157;
        var2 = Integer.rotateLeft(var2 * -1462702833, 16) ^ -1854004537;
        int var3 = var2 ^ -788169073;
        if ((var3 ^ var2) != -788169073) {
            int var10000 = (628566452 ^ var2) + -902723867;
        }

        class_3965 var1 = mc.field_1687
            .method_17742(new class_3959(Cls_205(mc).method_33571(), var0, class_3960.field_17559, class_242.field_1348, mc.method_1560()));
        return var1 == null || var1.method_17783() == class_240.field_1333;
    }

    private static CallSite j7dqmo9vx7(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ j91gkuv6ozo ^ var1.hashCode() ^ var5 + p3cx53pcr6pi4 + var8 * 1583051207) + j91gkuv6ozo)
                        ^ p3cx53pcr6pi4
                );
            }

            String[] var9 = r5p3pqmar(new String(var7));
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

    private static class_238 id_10505(class_746 var0) {
        int var1 = Cls_510.id_8487(120457225);
        int var2 = var1 ^ -1111514953;
        if ((var2 ^ var1) != -1111514953) {
            int var10000 = (Integer.rotateRight(-1164859202 ^ var1, 10) - -1677652419) * -1164859201;
        }

        return var0.method_5829();
    }

    private static class_2338 id_11098(class_746 var0) {
        int var1 = 2030971858;
        var1 = Integer.rotateLeft(var1 * -648043873, 11) ^ -1566055420;
        int var2 = var1 ^ -183223235;
        if ((var2 ^ var1) != -183223235) {
            int var10000 = (-1944446993 ^ var1) + -2001161812;
        }

        return var0.method_24515();
    }

    public static boolean id_11099() {
        try {
            int var0 = -1466701452;
            var0 = Integer.rotateLeft(var0 * -900693935, 8) ^ -415252555;
            int var1 = var0 ^ -1748098527;
            if ((var1 ^ var0) != -1748098527) {
                int var10000 = (1063111509 ^ var0) - 1453302707;
            }

            if ((177 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var2) {
            throw null;
        }

        if (mc.field_1724 == null) {
            int var4 = 0;
            if (Cls_834.id_0661() == 0) {
                var4 = 0 ^ 'ꊑ';
            }

            return var4 != 0;
        } else {
            return mc.field_1687 == null
                ? false
                : id_10188(mc.field_1724) || mc.field_1687.method_8320(mc.field_1724.method_24515().method_10069(0, 0, 0)).method_26204() == class_2246.field_10382;
        }
    }

    public static boolean id_11094(class_1297 var0, float var1) {
        int var4 = 271340571;
        var4 = Integer.rotateLeft(var4 * -1375994707, 9) ^ -1304654968;
        var4 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var4, 19);
        int var5 = var4 ^ 883329186;
        if ((var5 ^ var4) != 883329186) {
            int var10000 = (613080249 ^ var4) - -156789691;
        }

        class_238 var2 = mc.field_1724.method_5829();
        class_238 var3 = var0.method_5829().method_1009(var1, 0.0, var1);
        int var8 = var2.field_1320 > var3.field_1323
                && var2.field_1325 > var3.field_1322
                && var2.field_1324 > var3.field_1321
                && var2.field_1323 < var3.field_1320
                && var2.field_1322 < var3.field_1325
                && var2.field_1321 < var3.field_1324
            ? 1
            : 0;
        if (Cls_834.id_0661() == 0) {
            var8 ^= 32320;
        }

        return var8 != 0;
    }

    private static int id_11100(class_2338 var0) {
        int var1 = 436299485;
        var1 = Integer.rotateLeft(var1 * -1705363689, 13) ^ 528284841;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -561492304;
        if ((var2 ^ var1) != -561492304) {
            int var10000 = (-997644179 ^ var1) - -1766889501;
        }

        return var0.method_10264();
    }

    private static String[] r5p3pqmar(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_11096(class_238 var0, class_2338 var1) {
        int var2 = -404856982;
        var2 = Integer.rotateLeft(var2 * 1911559601, 5) ^ 793024003;
        int var3 = var2 ^ 1159892095;
        if ((var3 ^ var2) != 1159892095) {
            int var10000 = (-1560489195 ^ var2) - -1485322444;
        }

        return var0.method_994(new class_238(var1)) && mc.field_1687 != null && id_11101(id_8817(mc.field_1687, var1)) == class_2246.field_10343;
    }

    private static class_2248 id_11101(class_2680 var0) {
        int var1 = 2104044922;
        var1 = Integer.rotateLeft(var1 * 993630305, 8) ^ 1919213137;
        int var2 = var1 ^ 563538448;
        if ((var2 ^ var1) != 563538448) {
            int var10000 = (1560266602 ^ var1) - 203137049;
        }

        return var0.method_26204();
    }

    private static boolean Cls_041(Matcher var0) {
        int var1 = Cls_510.id_8487(982748615);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1433327349;
        if ((var2 ^ var1) != -1433327349) {
            int var10000 = Integer.rotateLeft(-1878874932 ^ var1, 5) - 1957663727;
        }

        return var0.matches();
    }

    private static boolean id_10188(class_746 var0) {
        int var1 = -1330012875;
        var1 = Integer.rotateLeft(var1 * -1879845899, 24) ^ -1952339281;
        int var2 = var1 ^ -1600772028;
        if ((var2 ^ var1) != -1600772028) {
            int var10000 = (271562097 ^ var1) - -754903819;
        }

        return var0.method_5869();
    }

    private static CallSite id_9152(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 82385494;
            var15 = Integer.rotateLeft(var15 * -604442659, 11) ^ 1477990355;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 1297843158;
            if ((var16 ^ var15) != 1297843158) {
                int var10000 = (1236441472 ^ var15) + -1227642401;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_11092 ^ var1.hashCode() ^ var5 + id_11093 ^ var8 * 203900621 ^ id_11092, 22) ^ id_11093);
            }

            String[] var9 = id_11095(new String(var7));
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

    private static class_1297 Cls_205(class_310 var0) {
        int var1 = 48519543;
        var1 = Integer.rotateLeft(var1 * -88465661, 23) ^ 749707717;
        int var2 = var1 ^ 438075483;
        if ((var2 ^ var1) != 438075483) {
            int var10000 = (418961708 ^ var1) - 905435139;
        }

        return var0.method_1560();
    }

    private static class_2680 id_8817(class_638 var0, class_2338 var1) {
        int var2 = Cls_510.id_8487(1365037024);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 11);
        int var3 = var2 ^ -1830116040;
        if ((var3 ^ var2) != -1830116040) {
            int var10000 = (Integer.rotateLeft(-1011455272 ^ var2, 11) + -1217097885) * -1011455271;
        }

        return var0.method_8320(var1);
    }

    public static boolean id_3208(String var0) {
        int var1 = -2072663487;
        var1 = Integer.rotateLeft(var1 * -426646015, 12) ^ -1783060858;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 28);
        int var2 = var1 ^ 536768566;
        if ((var2 ^ var1) != 536768566) {
            int var10000 = (-1685333385 ^ var1) + -1490659716;
        }

        return Cls_041(id_11091.matcher(var0));
    }

    public static boolean id_2064() {
        boolean var2 = false;
        int var5 = 0;
        int var3 = 139524091;
        var3 = Integer.rotateLeft(var3 * -506910015, 10) ^ -749102401;
        int var4 = 1013996278 * 1564422315 + -40919796 ^ var3 ^ 418709368 ^ 418709368;

        while (true) {
            var5 = ((var4 ^ var3) - -40919796) * 378751491;
            if (var5 == -996985996) {
                int var10000 = (Integer.rotateLeft(297731792 ^ var3, 5) + 712995435) * 297731793;
                class_238 var0 = id_10505(mc.field_1724);
                class_2338 var1 = id_11098(mc.field_1724);
                var2 = id_11102(var1).stream().anyMatch(varP -> id_3536(var0, varP));

                try {
                    var5 += 3;
                    var4 = (int)(80886928 * 1564422315 + -40919796 ^ var3 ^ 167712251744766779L ^ 167712251744766779L);
                } catch (ArithmeticException var12) {
                    var4 = (80886928 * 1564422315 + -40919796 ^ var3) + -1060122847 - -1060122847;
                }
            } else if (var5 != 1174702884) {
                if (var5 != 1785247454) {
                    if (var5 != 1909787828) {
                        if (var5 != 1318108781) {
                            int var36 = Integer.rotateRight(-222302545 ^ var3, 17) - 1771800172;
                            if (var5 != -1379381533) {
                                if (var5 != 427508885) {
                                    if (var5 == 80886928) {
                                        return var2;
                                    }

                                    var36 = Integer.rotateLeft(885872133 ^ var3, 9) - 1765476822;
                                    var36 = (int)(-684555698266903729L ^ var3 ^ 936892870952501550L);
                                    if (var5 != 1429167480) {
                                        if (var5 != 245904205) {
                                            if (var5 != -1307083581) {
                                                if (var5 != 1013996278) {
                                                    if (var5 != 1873765794) {
                                                        if (var5 != 616263567) {
                                                            var36 = Integer.rotateLeft(-1589670940 ^ var3, 7) - -1961914409;
                                                            var4 = (int)(
                                                                1013996278 * 1564422315 + -40919796 ^ var3 ^ -6861163668106993766L ^ -6861163668106993766L
                                                            );
                                                        } else {
                                                            var36 = (Integer.rotateRight(-1763388457 ^ var3, 5) - 1242777156) * -1763388457;
                                                            var4 = 1762758551 * 1564422315 + -40919796 ^ var3 ^ -1830907662 ^ -1830907662;
                                                            var36 = (Integer.rotateRight(487292538 ^ var3, 6) + -2000556031) * 487292539;
                                                            var4 = (int)(
                                                                1013996278 * 1564422315 + -40919796 ^ var3 ^ 1006781857892002388L ^ 1006781857892002388L
                                                            );
                                                        }
                                                    } else {
                                                        var36 = Integer.rotateLeft(-1678114135 ^ var3, 6) + -408686158;
                                                        var36 = (int)(6433581820022156111L ^ var3 ^ -6604384705079337152L);

                                                        try {
                                                            var5 -= 2;
                                                            if ((6529158578230927649L ^ var3 | 1L) == 0L) {
                                                                throw new UnsupportedOperationException();
                                                            }

                                                            var4 = 1013996278 * 1564422315 + -40919796 ^ var3 ^ 1548419535 ^ 1548419535;
                                                        } catch (UnsupportedOperationException var6) {
                                                            var4 = (1013996278 * 1564422315 + -40919796 ^ var3) + -259462358 - -259462358;
                                                        }

                                                        var5 -= 5;
                                                    }
                                                } else {
                                                    var36 = Integer.rotateLeft(1763781160 ^ var3, 16) + -1084114413;
                                                    if (mc.field_1724 != null) {
                                                        var4 = (int)(-511563974 * 1564422315 + -40919796 ^ var3 ^ 1708477658757433094L ^ 1708477658757433094L);
                                                        var36 = (Integer.rotateRight(-994084622 ^ var3, 11) + -678607735) * -994084621;
                                                        var4 = Integer.reverse(Integer.reverse(-996985996 * 1564422315 + -40919796 ^ var3));
                                                        var5 += 3;
                                                    } else {
                                                        var4 = 368684398 * 1564422315 + -40919796 ^ var3;
                                                        var36 = Integer.rotateLeft(1402619648 ^ var3, 13) + 604780603;
                                                        var4 = 1785247454 * 1564422315 + -40919796 ^ var3 ^ 842152143 ^ 842152143;
                                                    }
                                                }
                                            } else {
                                                var36 = (Integer.rotateLeft(-896050475 ^ var3, 12) - -1934516474) * -896050475;
                                                var36 = (int)(587144604379573071L ^ var3 ^ 1486332025491799450L);
                                                var36 = (int)(6116159133391820590L ^ var3 ^ 1285676104039466000L);
                                                var4 = (int)(-1743628481 * 1564422315 + -40919796 ^ var3 ^ -8112937401775795608L ^ -8112937401775795608L);
                                                var36 = (int)(-7807699925915261325L ^ var3 ^ 711948380661648027L);
                                                var4 = (1013996278 * 1564422315 + -40919796 ^ var3) + -756144940 - -756144940;
                                                var5 += 5;
                                            }
                                        } else {
                                            var36 = (Integer.rotateRight(-813885217 ^ var3, 12) - 612606524) * -813885217;
                                            var4 = 1010339687 * 1564422315 + -40919796 ^ var3 ^ 1884548894 ^ 1884548894;
                                            var36 = Integer.rotateRight(-1691940145 ^ var3, 6) - -837292468;

                                            try {
                                                if ((4945364573116211813L ^ var3 | 1L) == 0L) {
                                                    throw new NoSuchElementException();
                                                }

                                                var4 = (1013996278 * 1564422315 + -40919796 ^ var3) + 88625534 - 88625534;
                                            } catch (NoSuchElementException var11) {
                                                var4 = 1013996278 * 1564422315 + -40919796 ^ var3;
                                            }
                                        }
                                    } else {
                                        var36 = (Integer.rotateLeft(-220050575 ^ var3, 17) + 1841611242) * -220050575;
                                        var36 = (int)(3481534627205933903L ^ var3 ^ 4028614015142448496L);
                                        var4 = 254835528 * 1564422315 + -40919796 ^ var3 ^ 874006902 ^ 874006902;
                                        var36 = Integer.rotateLeft(-660677695 ^ var3, 14) + 1067072410;
                                        var36 = (int)(1886012069821868879L ^ var3 ^ 1623691814126590345L);
                                        var36 = (int)(1303738172113195352L ^ var3 ^ 6961233974250670590L);
                                        var4 = (int)(-1502550755 * 1564422315 + -40919796 ^ var3 ^ -1357775642890879468L ^ -1357775642890879468L);
                                        var36 = (int)(-5882763903313778292L ^ var3 ^ -8089847806472294039L);
                                        var4 = 1013996278 * 1564422315 + -40919796 ^ var3 ^ -1429999669 ^ -1429999669;
                                        var5 -= 2;
                                    }
                                } else {
                                    var36 = Integer.rotateRight(-1947181405 ^ var3, 4) + -159836936;

                                    try {
                                        var5 -= 4;
                                        if ((-6628776438153149301L ^ var3 | 1L) == 0L) {
                                            throw new IllegalStateException();
                                        }

                                        var4 = (1013996278 * 1564422315 + -40919796 ^ var3) + 773426555 - 773426555;
                                    } catch (IllegalStateException var9) {
                                        var4 = (1013996278 * 1564422315 + -40919796 ^ var3) + -1396626416 - -1396626416;
                                    }

                                    var5 -= 2;
                                }
                            } else {
                                var36 = Integer.rotateLeft(-1805585171 ^ var3, 5) - -65320978;
                                var36 = (int)(6256162682439002959L ^ var3 ^ 5246837714346115189L);

                                try {
                                    var5 += 3;
                                    if ((-1877676300807948623L ^ var3 | 1L) == 0L) {
                                        throw new ArithmeticException();
                                    }

                                    var4 = (int)(1013996278 * 1564422315 + -40919796 ^ var3 ^ 6554736601319198347L ^ 6554736601319198347L);
                                } catch (ArithmeticException var7) {
                                    var4 = (int)(1013996278 * 1564422315 + -40919796 ^ var3 ^ -8972702490293915717L ^ -8972702490293915717L);
                                }
                            }
                        } else {
                            int var62 = (Integer.rotateLeft(969908316 ^ var3, 10) - 75631199) * 969908317;
                            var4 = 181377174 * 1564422315 + -40919796 ^ var3 ^ -1812498411 ^ -1812498411;
                            var62 = (Integer.rotateRight(-1610690350 ^ var3, 6) + 1681451177) * -1610690349;
                            var4 = (-355419083 * 1564422315 + -40919796 ^ var3) + 2109716489 - 2109716489;
                            var62 = (Integer.rotateLeft(-635378664 ^ var3, 14) + 1851342371) * -635378663;
                            var4 = (int)(1013996278 * 1564422315 + -40919796 ^ var3 ^ 1029355354183081786L ^ 1029355354183081786L);
                        }
                    } else {
                        int var65 = Integer.rotateLeft(-1532391675 ^ var3, 7) - -186257194;
                        var65 = (int)(7357510941309987663L ^ var3 ^ -4683599464005803545L);
                        var4 = Integer.reverse(Integer.reverse(457852246 * 1564422315 + -40919796 ^ var3));
                        var65 = Integer.rotateLeft(1944064745 ^ var3, 17) + 209709426;
                        var65 = (int)(-5669261361518679217L ^ var3 ^ -8874198917274087564L);

                        try {
                            var5 += 5;
                            if ((5695096896266695477L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = (1013996278 * 1564422315 + -40919796 ^ var3) + -358799932 - -358799932;
                        } catch (IllegalStateException var8) {
                            var4 = 1013996278 * 1564422315 + -40919796 ^ var3;
                        }
                    }
                } else {
                    int var69 = Integer.rotateRight(1001770786 ^ var3, 10) + 1063367769;
                    var2 = false;

                    try {
                        if ((8150477611327986557L ^ var3 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var4 = 80886928 * 1564422315 + -40919796 ^ var3 ^ 1362319923 ^ 1362319923;
                    } catch (IllegalStateException var13) {
                        var4 = 80886928 * 1564422315 + -40919796 ^ var3 ^ 5491878 ^ 5491878;
                    }

                    var5--;
                }
            } else {
                int var70 = Integer.rotateRight(1440773610 ^ var3, 13) + 1787553425;

                try {
                    var5 += 5;
                    if ((-556799968224566971L ^ var3 | 1L) == 0L) {
                        throw new ArithmeticException();
                    }

                    var4 = 1013996278 * 1564422315 + -40919796 ^ var3;
                } catch (ArithmeticException var10) {
                    var4 = (int)(1013996278 * 1564422315 + -40919796 ^ var3 ^ -1470961807459667060L ^ -1470961807459667060L);
                }

                var5 -= 4;
            }
        }
    }

    private static class_9323 id_0014(class_1799 var0) {
        int var1 = -2122479952;
        var1 = Integer.rotateLeft(var1 * -1460812951, 17) ^ 1094849618;
        int var2 = var1 ^ -1184557619;
        if ((var2 ^ var1) != -1184557619) {
            int var10000 = (941134717 ^ var1) + 1149093836;
        }

        return var0.method_57353();
    }

    public static class_2248 id_0967(float var0, float var1, float var2) {
        class_243 var3 = mc.field_1724.method_19538();
        return mc.field_1687
            .method_8320(new class_2338(new class_2382((int)(var3.field_1352 + var0), (int)(var3.field_1351 + var1), (int)(var3.field_1350 + var2))))
            .method_26204();
    }

    private static boolean id_5636(class_746 var0) {
        int var1 = 1332328314;
        var1 = Integer.rotateLeft(var1 * -1920850887, 12) ^ -522736086;
        int var2 = var1 ^ 191147515;
        if ((var2 ^ var1) != 191147515) {
            int var10000 = (1141709441 ^ var1) + -1909316696;
        }

        return var0.method_6115();
    }

    public static List<class_2338> id_11102(class_2338 var0) {
        int var5 = 414069547;
        var5 = Integer.rotateLeft(var5 * -2143276229, 13) ^ -1338056343;
        int var6 = var5 ^ -988320425;
        if ((var6 ^ var5) != -988320425) {
            int var10000 = (-575054212 ^ var5) + 341643663;
        }

        ArrayList var1 = new ArrayList();

        for (int var2 = var0.method_10263() - 2; var2 <= var0.method_10263() + 2; var2++) {
            for (int var3 = id_11100(var0) - 1; var3 <= var0.method_10264() + 4; var3++) {
                for (int var4 = var0.method_10260() - 2; var4 <= var0.method_10260() + 2; var4++) {
                    var1.add(new class_2338(var2, var3, var4));
                }
            }
        }

        return var1;
    }
}
