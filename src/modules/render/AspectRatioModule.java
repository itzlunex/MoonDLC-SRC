package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;

@ModuleInfo(name = "Aspect Ratio", category = ModuleCategory.Cls_213, desc = "Allows changing screen aspect ratio")
public class AspectRatioModule extends ModuleBase {
    private static AspectRatioModule id_2404;
    public final Cls_575 id_2965 = new Cls_575(this, "Mode");
    public final Cls_575 id_2966 = this.id_2965;
    private final Cls_743 id_2173 = new Cls_743(this.id_2965, "16:9");
    private final Cls_743 Cls_271 = new Cls_743(this.id_2965, "4:3");
    private final Cls_743 id_2967 = new Cls_743(this.id_2965, "1:1");
    private final Cls_743 id_2968 = new Cls_743(this.id_2965, "16:10");
    private final Cls_743 id_2969 = new Cls_743(this.id_2965, "Custom");
    public final Cls_366 id_2970 = new Cls_366(this, "AspectRatio", this::id_2971)
        .id_0154(Float.intBitsToFloat(-2050682038 + -1207453309))
        .id_0155(Float.intBitsToFloat(-1131424956 ^ -63974588))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(1100697863 ^ -1924624949, 12)))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-1007043128 ^ 260468996, 7)));
    private static final int id_2972 = 2074016275;
    private static final int id_2973 = -803750217;
    private static final int id_2974 = -1989834500;
    private static final int id_1170 = -1827099998;
    private static final int zu2ithu = 40019465;
    private static final int o18a22v = -887165618;

    public AspectRatioModule() {
        id_2404 = this;
    }



    private static String id_2975(String var0, int var1, int var2, int var3) {
        int var6 = Cls_279.id_2976(2003356526);
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = Integer.rotateLeft(var2 ^ var6, 27);
        int var7 = var6 ^ 33285691;
        if ((var7 ^ var6) != 33285691) {
            int var10000 = (Integer.rotateLeft(1989356885 ^ var6, 17) - 1613765766) * 1989356885;
            var10000 = (int)(-5466943989282968753L ^ var6 ^ -315107825456462446L);
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1760055987 ^ var2 - var5) + id_2973, 14) ^ id_2972 + var5 * -835353551);
        }

        return new String(var4);
    }

    private static CallSite qaezun328re(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ zu2ithu ^ var1.hashCode()) + var5 + o18a22v + var8 ^ zu2ithu, 17) + o18a22v);
            }

            String[] var9 = m8168ccodfzlo(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] m8168ccodfzlo(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite id_2977(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -536654227;
            var15 = Integer.rotateLeft(var15 * -556500889, 19) ^ -2137693323;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 6);
            int var16 = var15 ^ 1508660555;
            if ((var16 ^ var15) != 1508660555) {
                int var10000 = (-1175512282 ^ var15) - 1760584072;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_2974 ^ var1.hashCode() ^ var5 + id_1170 ^ var8 * 8888173 ^ id_2974, 26) ^ id_1170);
            }

            String[] var9 = id_2978(new String(var7));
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

    public static AspectRatioModule id_2979() {
        int var0 = -1891314298;
        var0 = Integer.rotateLeft(var0 * 435854747, 12) ^ -1361280528;
        int var1 = var0 ^ -1502014312;
        if ((var1 ^ var0) != -1502014312) {
            int var10000 = (691912990 ^ var0) - -1357765554;
        }

        return id_2404;
    }

    private boolean id_2971() {
        int var1 = Cls_279.id_2976(-1145235074);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1520608483;
        if ((var2 ^ var1) != 1520608483) {
            int var10000 = (Integer.rotateLeft(-518013539 ^ var1, 15) - 1194693950) * -518013539;
            var10000 = (int)(2570732540882381647L ^ var1 ^ -2724533626099602805L);
        }

        return !this.id_2969.id_0328();
    }

    public float id_2980() {
        float var1 = 0.0F;
        int var4 = 0;
        int var2 = -2135044073;
        var2 = Integer.rotateLeft(var2 * -978411473, 6) ^ -42711109;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 26);
        int var3 = Integer.rotateLeft(var2 ^ -674216785, 7) + -1501268811 - -1501268811;

        while (true) {
            switch (Integer.rotateRight(var3, 7) ^ var2) {
                case -1919816516:
                    int var86 = Integer.rotateRight(-891394513 ^ var2, 12) - -1790181652;

                    try {
                        var4 -= 5;
                        if ((-9186184991789127707L ^ var2 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -674216785, 7)));
                    } catch (IllegalStateException var7) {
                        var3 = Integer.rotateLeft(var2 ^ -674216785, 7);
                    }
                    break;
                case -1843440039:
                    int var83 = Integer.rotateRight(1035785131 ^ var2, 10) + 2117812464;
                    var3 = (int)(Integer.rotateLeft(var2 ^ -753673093, 7) ^ -4896662922771348875L ^ -4896662922771348875L);
                    var83 = (Integer.rotateRight(-2064639586 ^ var2, 3) - 493926749) * -2064639585;
                    var3 = Integer.rotateLeft(var2 ^ 1469237850, 7);
                    var83 = (Integer.rotateRight(-654477602 ^ var2, 14) - 1259275293) * -654477601;
                    var3 = Integer.rotateLeft(var2 ^ -674216785, 7);
                    var4 += 2;
                    break;
                case -1598942287:
                    return var1;
                case -1199124214:
                    int var82 = (Integer.rotateRight(-2012935174 ^ var2, 4) + 2096763521) * -2012935173;
                    var1 = (float)mc.method_22683().method_4489() / mc.method_22683().method_4506();

                    try {
                        var4--;
                        if ((997278185721522563L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = Integer.rotateLeft(var2 ^ -1598942287, 7) ^ -1556913870 ^ -1556913870;
                    } catch (ArithmeticException var13) {
                        var3 = Integer.rotateLeft(var2 ^ -1598942287, 7) + -1714379206 - -1714379206;
                    }

                    var4 -= 2;
                    break;
                case -742778167:
                    int var81 = Integer.rotateRight(724253226 ^ var2, 8) + 1050258001;
                    var1 = (float)mc.method_22683().method_4489() / mc.method_22683().method_4506();

                    try {
                        var4 += 5;
                        if ((8835644151298654849L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1598942287, 7)));
                    } catch (UnsupportedOperationException var12) {
                        var3 = Integer.rotateLeft(var2 ^ -1598942287, 7);
                    }

                    var4 += 2;
                    break;
                case -682818696:
                    int var80 = Integer.rotateLeft(1868410280 ^ var2, 16) + -2135578989;
                    var1 = Float.intBitsToFloat(1381737560 + -309859871);

                    try {
                        var4 += 2;
                        if ((-8903848613917420153L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = Integer.rotateLeft(var2 ^ -1598942287, 7) ^ 1108937229 ^ 1108937229;
                    } catch (ArithmeticException var11) {
                        var3 = Integer.rotateLeft(var2 ^ -1598942287, 7);
                    }

                    var4 += 3;
                    break;
                case -674216785:
                    int var77 = Integer.rotateRight(894993194 ^ var2, 9) + 2048229713;
                    if (!this.id_0007()) {
                        var3 = (int)(Integer.rotateLeft(var2 ^ 1725820694, 7) ^ -7397691329657251259L ^ -7397691329657251259L);
                        var77 = Integer.rotateLeft(-1072920691 ^ var2, 11) - 1172441422;
                        var77 = (int)(197641270210128719L ^ var2 ^ -5904074963023189843L);
                        var3 = Integer.rotateLeft(var2 ^ -742778167, 7) ^ 1792382223 ^ 1792382223;
                        var4++;
                    } else {
                        try {
                            var4 += 3;
                            if ((-4250149654561520337L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ 686964223, 7) ^ -1148713969 ^ -1148713969;
                        } catch (IllegalArgumentException var17) {
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 686964223, 7)));
                        }

                        var4--;
                    }
                    break;
                case -424006584:
                    int var75 = Integer.rotateRight(-1228566322 ^ var2, 9) - 642394157;
                    var1 = this.id_2970.id_0175();
                    var75 = (int)(7185255029821878180L ^ var2 ^ -5498298601367967041L);
                    var3 = Integer.rotateLeft(var2 ^ -1598942287, 7) + -952266723 - -952266723;
                    break;
                case -88619409:
                    int var73 = Integer.rotateRight(1843319662 ^ var2, 16) - 1381579149;
                    var3 = Integer.rotateLeft(var2 ^ -189042024, 7) ^ -765418808 ^ -765418808;
                    var73 = Integer.rotateRight(146119563 ^ var2, 4) + 307983632;
                    var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -674216785, 7)));
                    var4 += 4;
                    break;
                case -29856789:
                    int var71 = (Integer.rotateLeft(-939726315 ^ var2, 11) - 1006499782) * -939726315;
                    var71 = (int)(382317957630716751L ^ var2 ^ 8439889850151839565L);
                    var1 = Float.intBitsToFloat(Integer.rotateLeft(1911339617 ^ 611544884, 9));

                    try {
                        var4 += 2;
                        if ((2437422082261837621L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = (int)(Integer.rotateLeft(var2 ^ -1598942287, 7) ^ 57858051542569037L ^ 57858051542569037L);
                    } catch (NoSuchElementException var18) {
                        var3 = Integer.rotateLeft(var2 ^ -1598942287, 7);
                    }
                    break;
                case 113373129:
                    int var65 = Integer.rotateLeft(473620641 ^ var2, 6) + 1870582458;
                    var65 = (int)(-2411591167866770609L ^ var2 ^ 6937939374423675073L);
                    if (this.id_2967.id_0328()) {
                        var3 = Integer.rotateLeft(var2 ^ -1310720965, 7) + -697019289 - -697019289;
                        var65 = (Integer.rotateLeft(1534541905 ^ var2, 14) + 399403274) * 1534541905;
                        var65 = (int)(-7366219467202434225L ^ var2 ^ 2425332547798474330L);
                        var3 = Integer.rotateLeft(var2 ^ 766618747, 7);
                        var4 -= 5;
                    } else {
                        var65 = (int)(3169551209722353905L ^ var2 ^ -477296478092133848L);
                        var3 = (int)(Integer.rotateLeft(var2 ^ 502698784, 7) ^ -6207869404697403134L ^ -6207869404697403134L);
                        var65 = (int)(5175555234802193741L ^ var2 ^ 8453792148792091255L);
                        var3 = Integer.rotateLeft(var2 ^ 620073458, 7);
                    }
                    break;
                case 261392205:
                    int var64 = (Integer.rotateLeft(-1743327564 ^ var2, 6) - 1864664839) * -1743327563;

                    try {
                        var4 += 3;
                        if ((-6638356727094582875L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = Integer.rotateLeft(var2 ^ -674216785, 7) ^ 1496113518 ^ 1496113518;
                    } catch (IllegalArgumentException var9) {
                        var3 = Integer.rotateLeft(var2 ^ -674216785, 7);
                    }

                    var4 -= 5;
                    break;
                case 314593120:
                    int var59 = (Integer.rotateLeft(-2102008495 ^ var2, 3) + -664509430) * -2102008495;
                    var59 = (int)(4613739271161178959L ^ var2 ^ 7757594506605178335L);
                    var3 = Integer.rotateLeft(var2 ^ 1622380783, 7) ^ 1356515955 ^ 1356515955;
                    var59 = (Integer.rotateLeft(-1941325419 ^ var2, 4) - 21698630) * -1941325419;
                    var59 = (int)(5691168565102963535L ^ var2 ^ -3305497978030444505L);
                    var3 = Integer.rotateLeft(var2 ^ -674216785, 7);
                    var59 = (Integer.rotateRight(141831382 ^ var2, 4) - 175050021) * 141831383;
                    break;
                case 614438443:
                    int var57 = (Integer.rotateLeft(1636906512 ^ var2, 15) + -722261205) * 1636906513;
                    var3 = (int)(Integer.rotateLeft(var2 ^ 2030876922, 7) ^ -8502395444831838081L ^ -8502395444831838081L);
                    var57 = Integer.rotateRight(-654838813 ^ var2, 14) + 1248077752;

                    try {
                        var4 -= 5;
                        if ((3242546842867915731L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -674216785, 7)));
                    } catch (ArithmeticException var8) {
                        var3 = (int)(Integer.rotateLeft(var2 ^ -674216785, 7) ^ 3962644284787561044L ^ 3962644284787561044L);
                    }

                    var4 += 5;
                    break;
                case 620073458:
                    int var54 = (Integer.rotateRight(-711217965 ^ var2, 13) + -499675960) * -711217965;
                    if (Cls_256(this.id_2968)) {
                        try {
                            var4 -= 3;
                            if ((-1043536846641320665L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ 949823360, 7) ^ -2030178156 ^ -2030178156;
                        } catch (UnsupportedOperationException var10) {
                            var3 = Integer.rotateLeft(var2 ^ 949823360, 7);
                        }

                        var4 += 3;
                    } else {
                        var3 = Integer.rotateLeft(var2 ^ 52731386, 7) + 26447272 - 26447272;
                        var54 = (Integer.rotateLeft(1320269493 ^ var2, 12) - -1948074202) * 1320269493;
                        var54 = (int)(-8357809510406624433L ^ var2 ^ -3719829143748561449L);
                        var3 = Integer.rotateLeft(var2 ^ -682818696, 7) + -1386767084 - -1386767084;
                        var4 -= 5;
                    }
                    break;
                case 670635539:
                    int var51 = Integer.rotateLeft(-1895287540 ^ var2, 4) - 1448872879;
                    var3 = Integer.rotateLeft(var2 ^ 241282011, 7) + -1727009922 - -1727009922;
                    var51 = Integer.rotateRight(-45512026 ^ var2, 18) - -1337628331;
                    var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -2053523379, 7)));
                    var51 = (Integer.rotateRight(607374994 ^ var2, 7) + 1722000105) * 607374995;
                    var3 = (int)(Integer.rotateLeft(var2 ^ -674216785, 7) ^ 1534084419631840763L ^ 1534084419631840763L);
                    break;
                case 686964223:
                    int var48 = (Integer.rotateLeft(-1628287019 ^ var2, 6) - 1135954438) * -1628287019;
                    var48 = (int)(6647561437215779663L ^ var2 ^ 4512750975084729680L);
                    if (!this.id_2969.id_0328()) {
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 1595161284, 7)));
                    } else {
                        var3 = Integer.rotateLeft(var2 ^ 1768870313, 7) ^ -2086444433 ^ -2086444433;
                        var48 = (Integer.rotateLeft(-514373200 ^ var2, 15) + 1307544459) * -514373199;
                        var3 = (int)(Integer.rotateLeft(var2 ^ -424006584, 7) ^ -7004728521197443390L ^ -7004728521197443390L);
                        var4++;
                    }
                    break;
                case 766618747:
                    int var47 = Integer.rotateRight(369032459 ^ var2, 5) + -1371651184;
                    var1 = 1.0F;
                    var3 = Integer.rotateLeft(var2 ^ -1598942287, 7);
                    var4--;
                    break;
                case 941198693:
                    int var46 = (Integer.rotateRight(981923899 ^ var2, 10) + 448114272) * 981923899;

                    try {
                        var4 += 2;
                        if ((-572200026140005617L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = Integer.rotateLeft(var2 ^ -674216785, 7) + -1520368927 - -1520368927;
                    } catch (UnsupportedOperationException var6) {
                        var3 = Integer.rotateLeft(var2 ^ -674216785, 7);
                    }
                    break;
                case 949823360:
                    int var45 = Integer.rotateRight(1509584678 ^ var2, 14) - -374270763;
                    var1 = id_2921(-1273631017 + -1950949898);

                    try {
                        var4 -= 3;
                        if ((6814758958557820803L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1598942287, 7)));
                    } catch (ArithmeticException var14) {
                        var3 = Integer.rotateLeft(var2 ^ -1598942287, 7) ^ -1612412299 ^ -1612412299;
                    }

                    var4 += 2;
                    break;
                case 1481595449:
                    Cls_279.id_2981(-1522731744, var2);
                    int var42 = (int)(4254648863875038229L ^ var2 ^ -1998980141462725690L);
                    var3 = Integer.rotateLeft(var2 ^ -43732456, 7) ^ 1180819347 ^ 1180819347;
                    var42 = (Integer.rotateLeft(-1217074448 ^ var2, 9) + 998642251) * -1217074447;
                    var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -674216785, 7)));
                    var42 = (Integer.rotateRight(-1400253573 ^ var2, 8) + -384943328) * -1400253573;
                    var4 += 2;
                    break;
                case 1586513869:
                    int var40 = Integer.rotateLeft(-1505618132 ^ var2, 7) - 643722639;
                    var3 = Integer.rotateLeft(var2 ^ -209198092, 7) + 349770913 - 349770913;
                    var40 = Integer.rotateRight(-1111068729 ^ var2, 10) - -10147756;
                    var3 = Integer.rotateLeft(var2 ^ -674216785, 7) ^ 1476194350 ^ 1476194350;
                    var4 += 3;
                    break;
                case 1595161284:
                    int var38 = Integer.rotateLeft(-1098896507 ^ var2, 10) - 367191126;
                    var38 = (int)(8949362435527338831L ^ var2 ^ -720431791919770188L);
                    if (this.Cls_271.id_0328()) {
                        try {
                            var4 -= 2;
                            if ((-7870216305758964719L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = (int)(Integer.rotateLeft(var2 ^ -29856789, 7) ^ -760140658203870971L ^ -760140658203870971L);
                        } catch (IllegalArgumentException var16) {
                            var3 = (int)(Integer.rotateLeft(var2 ^ -29856789, 7) ^ 5315743539235166911L ^ 5315743539235166911L);
                        }

                        var4 += 5;
                    } else {
                        try {
                            var4 -= 4;
                            if ((-6761554020976561873L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = (int)(Integer.rotateLeft(var2 ^ 113373129, 7) ^ 1234731961713926225L ^ 1234731961713926225L);
                        } catch (NoSuchElementException var15) {
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 113373129, 7)));
                        }

                        var4 += 5;
                    }
                    break;
                case 1974254122:
                    int var37 = (Integer.rotateRight(616756087 ^ var2, 7) - 2012813988) * 616756087;

                    try {
                        var4--;
                        if ((6250204296970840813L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = Integer.rotateLeft(var2 ^ -674216785, 7) + 224729192 - 224729192;
                    } catch (NoSuchElementException var5) {
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -674216785, 7)));
                    }
                    break;
                case 2033395698:
                    int var35 = Integer.rotateRight(1010950063 ^ var2, 10) - 1347925356;
                    var35 = (int)(-5951237171701809899L ^ var2 ^ 1717350893890631424L);
                    var3 = Integer.rotateLeft(var2 ^ -674216785, 7) + 1136552660 - 1136552660;
                    var4 -= 4;
                    break;
                default:
                    int var10000 = Integer.rotateRight(614184590 ^ var2, 7) - 1933097581;
                    var3 = Integer.rotateLeft(var2 ^ -674216785, 7) ^ -662867732 ^ -662867732;
            }
        }
    }

    private static float id_2921(int var0) {
        int var1 = Cls_279.id_2976(-810514159);
        int var2 = var1 ^ 1853414085;
        if ((var2 ^ var1) != 1853414085) {
            int var10000 = (Integer.rotateLeft(-1580706860 ^ var1, 7) - -1684027929) * -1580706859;
        }

        return Float.intBitsToFloat(var0);
    }

    private static boolean Cls_256(Cls_743 var0) {
        int var1 = 1212283601;
        var1 = Integer.rotateLeft(var1 * 2038180635, 14) ^ 268616921;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1203176341;
        if ((var2 ^ var1) != 1203176341) {
            int var10000 = (267843908 ^ var1) - -1109105520;
        }

        return var0.id_0328();
    }

    private static String[] id_2978(String var0) {
        int var5 = -1014690852;
        var5 = Integer.rotateLeft(var5 * -825430319, 23) ^ -1644658428;
        int var6 = var5 ^ 1767707185;
        if ((var6 ^ var5) != 1767707185) {
            int var10000 = (-1428678163 ^ var5) + 1349046768;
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
}
