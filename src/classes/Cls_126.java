package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_437;

public enum Cls_126 {
    INSTANCE;

    private final Cls_364 Cls_470 = new Cls_364();
    private final Cls_082 id_2651 = new Cls_082();
    private final Cls_222 id_2652 = new Cls_222();
    private Cls_716 id_2653;
    private boolean id_2654;
    private static final Cls_126[] id_2655 = $values();
    private static final int id_2656 = -449457445;
    private static final int id_2657 = 2075240548;
    private static final int id_0673 = 1809339575;
    private static final int id_2658 = -244951874;
    private static final int dspn165g = 529010597;
    private static final int ya2pl5f9j = 556518363;

    public static Cls_126 getInstance() {
        int var0 = -971395006;
        var0 = Integer.rotateLeft(var0 * 568074913, 7) ^ -386453553;
        int var1 = var0 ^ -1069038540;
        if ((var1 ^ var0) != -1069038540) {
            int var10000 = (106853494 ^ var0) - -1339867462;
        }

        return INSTANCE;
    }

    public static class_2960 id(String var0) {
        int var1 = 419464111;
        var1 = Integer.rotateLeft(var1 * 360589613, 23) ^ -737443774;
        int var2 = var1 ^ -1474397096;
        if ((var2 ^ var1) != -1474397096) {
            int var10000 = (-1323368457 ^ var1) - -968891084;
        }

        return class_2960.method_60655("moondlc", var0);
    }

    public void init() {
        int var2 = -1723687675;
        var2 = Integer.rotateLeft(var2 * -1330489225, 3) ^ 935432036;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 12);
        int var3 = var2 ^ 1549657481;
        if ((var3 ^ var2) != 1549657481) {
            int var10000 = (-987793268 ^ var2) + 1719265388;
        }

        if (!this.id_2654) {
            this.id_2654 = true;

            try {
                vxi71ns9u(Cls_411.id_1619());
            } catch (Exception var4) {
            }

            Cls_358.id_2659();
            loadShadersIfReady();
            this.Cls_470.Cls_614();
        }
    }

    private static Cls_126[] $values() {
        int var0 = -960646888;
        var0 = Integer.rotateLeft(var0 * -664944117, 9) ^ -2040202152;
        int var1 = var0 ^ 1339618362;
        if ((var1 ^ var0) != 1339618362) {
            int var10000 = (-1989851870 ^ var0) - -1232122319;
        }

        return new Cls_126[]{INSTANCE};
    }

    public Cls_082 getThemeManager() {
        int var1 = 277439796;
        var1 = Integer.rotateLeft(var1 * 1229658277, 8) ^ 373240207;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 18);
        int var2 = var1 ^ 1126791559;
        if ((var2 ^ var1) != 1126791559) {
            int var10000 = (1403002035 ^ var1) + -251400040;
        }

        return this.id_2651;
    }

    public Cls_222 getDiscordManager() {
        int var1 = -220587373;
        var1 = Integer.rotateLeft(var1 * -1834009903, 26) ^ -1550600536;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -2133034387;
        if ((var2 ^ var1) != -2133034387) {
            int var10000 = (1913020670 ^ var1) - 1073293138;
        }

        return this.id_2652;
    }

    private static CallSite oixcadmpv3uu(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ dspn165g ^ var1.hashCode() ^ var5 + ya2pl5f9j + var8 * 1055549027) + dspn165g) ^ ya2pl5f9j
                );
            }

            String[] var9 = h9xp522oa(new String(var7));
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

    private static String[] ku0icysqnckdu4(String var0) {
        int var5 = Cls_531.id_2660(1022311610);
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 26);
        int var6 = var5 ^ 2063638667;
        if ((var6 ^ var5) != 2063638667) {
            int var10000 = (Integer.rotateLeft(1206885425 ^ var5, 11) + -1168013014) * 1206885425;
            var10000 = (int)(-8836851866041783473L ^ var5 ^ -7392514639869204629L);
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

    private static void loadShadersIfReady() {
        try {
            int var1 = -2053760403;
            var1 = Integer.rotateLeft(var1 * -396436495, 18) ^ -646952911;
            int var2 = var1 ^ 1546212540;
            if ((var2 ^ var1) != 1546212540) {
                int var10000 = (-641773871 ^ var1) + -1389860957;
            }

            if (class_310.method_1551().method_62887() != null) {
                Cls_461.id_2661();
            }
        } catch (RuntimeException var3) {
        }
    }

    public class_437 createMenuScreen() {
        Cls_716 var1 = null;
        int var4 = 0;
        int var2 = -95934039;
        var2 = Integer.rotateLeft(var2 * -1271897553, 6) ^ -685571312;
        int var3 = Integer.rotateLeft(var2 ^ -855163387, 3);

        while (true) {
            switch (Integer.rotateRight(var3, 3) ^ var2) {
                case -1832700473:
                    return var1;
                case -1680084073:
                    int var49 = (Integer.rotateLeft(1515892052 ^ var2, 14) - -178742169) * 1515892053;
                    var49 = (int)(-4147879545401403733L ^ var2 ^ 8538691615667003662L);
                    var3 = Integer.rotateLeft(var2 ^ -855163387, 3) ^ -2061695017 ^ -2061695017;
                    break;
                case -1642404264:
                    int var45 = (Integer.rotateLeft(1936037657 ^ var2, 17) + -39130302) * 1936037657;
                    var45 = (int)(-5631969981553644721L ^ var2 ^ -8126601379130585473L);
                    var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 1310792012, 3)));
                    var45 = Integer.rotateRight(-695417205 ^ var2, 13) + -9852400;
                    var3 = Integer.rotateLeft(var2 ^ -1738436042, 3);
                    var45 = (Integer.rotateLeft(1590036112 ^ var2, 14) + 2119723691) * 1590036113;
                    var3 = Integer.rotateLeft(var2 ^ -855163387, 3) ^ -1637824465 ^ -1637824465;
                    var4 += 4;
                    break;
                case -1606430832:
                    int var43 = (Integer.rotateRight(1823017466 ^ var2, 16) + 752211073) * 1823017467;
                    this.id_2653 = new Cls_716();
                    var3 = Integer.rotateLeft(var2 ^ -937646219, 3) ^ -1434648890 ^ -1434648890;
                    var43 = Integer.rotateLeft(-1727957792 ^ var2, 6) + -1953839525;
                    var4 += 2;
                    break;
                case -969679627:
                    int var41 = Integer.rotateRight(-818603225 ^ var2, 12) - 466348276;
                    var3 = Integer.rotateLeft(var2 ^ 331888157, 3);
                    var41 = Integer.rotateRight(28212554 ^ var2, 3) + 947833649;

                    try {
                        var4 += 3;
                        var3 = (int)(Integer.rotateLeft(var2 ^ -855163387, 3) ^ 4927132662045735842L ^ 4927132662045735842L);
                    } catch (ArithmeticException var7) {
                        var3 = Integer.rotateLeft(var2 ^ -855163387, 3) + -1457953894 - -1457953894;
                    }

                    var4 -= 4;
                    break;
                case -937646219:
                    int var38 = Integer.rotateRight(887664326 ^ var2, 9) - 1821034805;
                    Cls_580.id_2662(Cls_580.id_2663);
                    var1 = this.id_2653;
                    var38 = (int)(-7227256314008211976L ^ var2 ^ -4888145997498770762L);
                    var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1071768078, 3)));
                    var38 = (int)(3513878645228915263L ^ var2 ^ 7022710326161951830L);
                    var3 = Integer.rotateLeft(var2 ^ -1832700473, 3) + 405402574 - 405402574;
                    break;
                case -855163387:
                    int var37 = Integer.rotateRight(-20760017 ^ var2, 18) - -570316052;
                    hb3f4qkzh(this);
                    loadShadersIfReady();
                    febp2axs6b80(this.Cls_470);
                    if (this.id_2653 == null) {
                        try {
                            var4 -= 3;
                            if ((1612452612795182569L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ -1606430832, 3);
                        } catch (IllegalArgumentException var10) {
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1606430832, 3)));
                        }

                        var4 += 2;
                    } else {
                        var3 = Integer.rotateLeft(var2 ^ -937646219, 3) + -1499903689 - -1499903689;
                        var4 -= 2;
                    }
                    break;
                case -730235494:
                    int var36 = (Integer.rotateLeft(1648639292 ^ var2, 15) - -358545025) * 1648639293;

                    try {
                        var4--;
                        if ((-6764174237968280299L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = Integer.rotateLeft(var2 ^ -855163387, 3);
                    } catch (NoSuchElementException var9) {
                        var3 = Integer.rotateLeft(var2 ^ -855163387, 3) ^ 1760392729 ^ 1760392729;
                    }

                    var4 -= 2;
                    break;
                case -639670186:
                    int var35 = (Integer.rotateRight(249999227 ^ var2, 4) + -766714080) * 249999227;

                    try {
                        var4++;
                        if ((1977259459971201007L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = (int)(Integer.rotateLeft(var2 ^ -855163387, 3) ^ 59537452572503146L ^ 59537452572503146L);
                    } catch (NoSuchElementException var8) {
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -855163387, 3)));
                    }
                    break;
                case -188842404:
                    int var34 = Integer.rotateRight(-278286462 ^ var2, 16) + 36298745;

                    try {
                        if ((-4363075146962238601L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -855163387, 3)));
                    } catch (IllegalArgumentException var5) {
                        var3 = Integer.rotateLeft(var2 ^ -855163387, 3) ^ 1871099623 ^ 1871099623;
                    }

                    var4 += 2;
                    break;
                case 491883079:
                    int var32 = Integer.rotateLeft(1195499212 ^ var2, 11) - -1520985617;
                    var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 1955039766, 3)));
                    var32 = (Integer.rotateLeft(-65052200 ^ var2, 18) + -1943373725) * -65052199;
                    var3 = Integer.rotateLeft(var2 ^ -855163387, 3) ^ -1356142883 ^ -1356142883;
                    var4 -= 3;
                    break;
                case 656365629:
                    int var31 = (Integer.rotateRight(1585573778 ^ var2, 14) + 1981391337) * 1585573779;

                    try {
                        var4--;
                        var3 = Integer.rotateLeft(var2 ^ -855163387, 3);
                    } catch (IllegalStateException var6) {
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -855163387, 3)));
                    }

                    var4 += 5;
                    break;
                case 1126942893:
                    int var26 = Integer.rotateLeft(742674445 ^ var2, 8) - 1621315790;
                    var26 = (int)(-1227514365631730865L ^ var2 ^ 76705342124748860L);
                    var3 = Integer.rotateLeft(var2 ^ -1135652214, 3) ^ -1378042289 ^ -1378042289;
                    var26 = (Integer.rotateLeft(-1404878159 ^ var2, 8) + -528305494) * -1404878159;
                    var26 = (int)(7994430900267182927L ^ var2 ^ 2623490931402829874L);
                    var3 = Integer.rotateLeft(var2 ^ 2084390611, 3) ^ 1283747441 ^ 1283747441;
                    var26 = (Integer.rotateRight(-1308768201 ^ var2, 9) - -1843864092) * -1308768201;
                    var3 = Integer.rotateLeft(var2 ^ -855163387, 3) + -1298953346 - -1298953346;
                    var4 += 2;
                    break;
                case 1238029294:
                    int var23 = (Integer.rotateLeft(-1753862927 ^ var2, 5) + 1538068586) * -1753862927;
                    var23 = (int)(6180208402012367695L ^ var2 ^ -511014409247062440L);
                    var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 975392479, 3)));
                    var23 = Integer.rotateRight(1553913419 ^ var2, 14) + 999920208;
                    var3 = Integer.rotateLeft(var2 ^ -855163387, 3) + 1535176397 - 1535176397;
                    var4 += 4;
                    break;
                case 1493822021:
                    int var21 = Integer.rotateLeft(-1707262296 ^ var2, 6) + -1312279149;
                    var3 = Integer.rotateLeft(var2 ^ -778271361, 3) + 417598505 - 417598505;
                    var21 = (Integer.rotateRight(-447866049 ^ var2, 15) - -925701156) * -447866049;
                    var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -855163387, 3)));
                    var4--;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(-1860869837 ^ var2, 5) + -1779145624) * -1860869837;
                    var3 = (int)(Integer.rotateLeft(var2 ^ -855163387, 3) ^ 1915773513899246199L ^ 1915773513899246199L);
            }
        }
    }

    private static String ark23dkdrc7q(String var0, int var1, int var2, int var3) {
        int var6 = 2134528765;
        var6 = Integer.rotateLeft(var6 * 842446577, 19) ^ -1123402263;
        var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 23);
        var6 = var1 ^ var6;
        int var7 = var6 ^ 481402319;
        if ((var7 ^ var6) != 481402319) {
            int var10000 = (1670106930 ^ var6) - -27615038;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -2016870672) + var5 ^ id_2656, 15) ^ var2 + id_2657);
        }

        return new String(var4);
    }

    public Cls_716 getFigmaMenuScreen() {
        int var1 = 137766807;
        var1 = Integer.rotateLeft(var1 * 1291454179, 8) ^ -2040771767;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 2087445860;
        if ((var2 ^ var1) != 2087445860) {
            int var10000 = (1952301811 ^ var1) - 1820327007;
        }

        this.init();
        return this.id_2653;
    }

    private static void febp2axs6b80(Cls_364 var0) {
        int var1 = -1813878793;
        var1 = Integer.rotateLeft(var1 * 277325329, 3) ^ 913858604;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1490059716;
        if ((var2 ^ var1) != 1490059716) {
            int var10000 = (-885856717 ^ var1) - 1651868157;
        }

        var0.Cls_614();
    }

    private static CallSite w5untcy4(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1378453875;
            var15 = Integer.rotateLeft(var15 * 1166451007, 16) ^ -211894453;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 7);
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ -567099568;
            if ((var16 ^ var15) != -567099568) {
                int var10000 = (1944373725 ^ var15) + -1095514712;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_0673 ^ var1.hashCode()) + var5 + id_2658 + var8 ^ id_0673, 27) + id_2658);
            }

            String[] var9 = ku0icysqnckdu4(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static void vxi71ns9u(Cls_411 var0) {
        int var1 = 695209247;
        var1 = Integer.rotateLeft(var1 * 1350126867, 15) ^ -1085522500;
        int var2 = var1 ^ -1247983751;
        if ((var2 ^ var1) != -1247983751) {
            int var10000 = (-1662170522 ^ var1) - -1194569848;
        }

        var0.id_1621();
    }

    private static String[] h9xp522oa(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void hb3f4qkzh(Cls_126 var0) {
        int var1 = 1929421478;
        var1 = Integer.rotateLeft(var1 * 1134804447, 21) ^ 418051807;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 26);
        int var2 = var1 ^ 1644341190;
        if ((var2 ^ var1) != 1644341190) {
            int var10000 = (285345120 ^ var1) - -794312089;
        }

        var0.init();
    }

    public Cls_364 getModuleManager() {
        int var1 = 1114074770;
        var1 = Integer.rotateLeft(var1 * -687238191, 5) ^ -1045815785;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ 329248919;
        if ((var2 ^ var1) != 329248919) {
            int var10000 = (1375247877 ^ var1) + -1457572345;
        }

        return this.Cls_470;
    }
}
