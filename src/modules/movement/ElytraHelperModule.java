package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_2848;
import net.minecraft.class_304;
import net.minecraft.class_3675;
import net.minecraft.class_636;
import net.minecraft.class_746;
import net.minecraft.class_2848.class_2849;
import net.minecraft.class_3675.class_306;

@ModuleInfo(name = "ElytraHelper", category = ModuleCategory.id_2773, desc = "Provides helper utilities for safer elytra flight")
public class ElytraHelperModule extends ModuleBase {
    private final Cls_095 id_11018 = new Cls_095(this, "Firewo".concat("rk Key")).id_1937(-1);
    private final Cls_214 id_11019 = new Cls_214(this, "Auto Start").id_0305(true);
    private final Cls_214 id_1535 = new Cls_214(this, "Fast Start", this::id_7846).id_0305(true);
    private final Cls_214 id_1096 = new Cls_214(this, "Combat Re".concat("launch")).id_0305(true);
    private final Cls_366 id_8155 = new Cls_366(this, "Relau".concat("nch Delay"), this::id_11020)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(-1527688396 ^ -527740108))
        .id_0156(Float.intBitsToFloat(-614555055 - -1718181295))
        .id_0157(Float.intBitsToFloat(1187218636 ^ 99386572));
    private final Cls_214 id_10360 = new Cls_214(this, "Relaunch".concat(" Firework"), this::id_6413).id_0305(true);
    private final Cls_214 id_3672 = new Cls_214(this, "Auto Firework").id_0305(false);
    private final Cls_366 id_4740 = new Cls_366(this, "Delay", this::Cls_233)
        .id_0154(Float.intBitsToFloat(Integer.reverse(-1599255515) ^ -419777275))
        .id_0155(Float.intBitsToFloat(299096228 - -858138460))
        .id_0156(Float.intBitsToFloat(1629623690 + -525997450))
        .id_0157(Float.intBitsToFloat(79728743 + 1063382937));
    private final Cls_214 id_11021 = new Cls_214(this, "Only With ".concat("Target"), this::id_5484).id_0305(false);
    private final Cls_214 id_4956 = new Cls_214(this, "Only Whil".concat("e Gliding"), this::id_11022).id_0305(true);
    private final Cls_447 Cls_553 = new Cls_447();
    private final Cls_447 id_7161 = new Cls_447();
    private boolean id_11023 = false;
    private boolean id_0915 = false;
    private boolean Cls_719 = false;
    private Cls_228 id_2692 = Cls_228.id_4674;
    private boolean id_2795;
    private final Cls_255<Cls_024> id_0218 = this::id_9045;
    private static final int id_5755 = -869962450;
    private static final int Cls_148 = 1413921618;
    private static final int id_4878 = 73013821;
    private static final int id_8558 = -1509823267;
    private static final int ucttf3zctpj = 234717251;
    private static final int eumqgr6st = -66352543;



    @Override
    public void nt() {
        int var1 = -967283279;
        var1 = Integer.rotateLeft(var1 * -517711173, 14) ^ 1985622088;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 18);
        int var2 = var1 ^ 811107696;
        if ((var2 ^ var1) != 811107696) {
            int var10000 = (-167712575 ^ var1) - 524015627;
        }

        this.id_11023 = false;
        this.id_0915 = false;
        this.Cls_719 = false;
        this.id_2692 = Cls_228.id_4674;
        this.id_2795 = false;
        this.Cls_553.id_0237();
        id_11024(this.id_7161);
    }

    @Override
    public void nc() {
        int var1 = -434564385;
        var1 = Integer.rotateLeft(var1 * -2025528399, 28) ^ -714635549;
        int var2 = var1 ^ 1308047771;
        if ((var2 ^ var1) != 1308047771) {
            int var10000 = (-1410454716 ^ var1) - -475970800;
        }

        this.id_11023 = false;
        this.id_0915 = false;
        this.Cls_719 = false;
        this.id_11025();
        this.id_2692 = Cls_228.id_4674;
        this.id_2795 = false;
    }

    private static CallSite ka78fyyq(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ ucttf3zctpj ^ var1.hashCode() ^ var5 + eumqgr6st + var8 * -1753219465) + ucttf3zctpj) ^ eumqgr6st
                );
            }

            String[] var9 = lxzist3d(new String(var7));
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

    private static CallSite id_11026(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1625087303;
            var15 = Integer.rotateLeft(var15 * 1710540759, 5) ^ -665335207;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = Integer.rotateRight(var4 ^ var15, 19);
            int var16 = var15 ^ 1406677102;
            if ((var16 ^ var15) != 1406677102) {
                int var10000 = (855960873 ^ var15) + -3240970;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_4878 ^ var1.hashCode() ^ var5 + id_8558 ^ var8 * 1326618865 ^ id_4878, 9) ^ id_8558);
            }

            String[] var9 = id_7978(new String(var7));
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

    private boolean id_11020() {
        int var1 = id_1101.id_11027(2058211190);
        int var2 = var1 ^ 1804640264;
        if ((var2 ^ var1) != 1804640264) {
            int var10000 = (Integer.rotateRight(289238910 ^ var1, 5) - 449716093) * 289238911;
        }

        return !this.id_1096.id_0179();
    }

    private void id_9045(Cls_024 var1) {
        boolean var2 = false;
        int var5 = 0;
        int var3 = -1787038788;
        var3 = Integer.rotateLeft(var3 * -1161725243, 25) ^ 911612672;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 4);
        int var4 = (1263913984 * -731568409 + -2142128696 ^ var3) + -1312005771 - -1312005771;

        while (true) {
            switch (((var4 ^ var3) - -2142128696) * -1723167529) {
                case -2063263920:
                    int var95 = Integer.rotateRight(-685054801 ^ var3, 13) - 311382124;
                    var4 = 999140461 * -731568409 + -2142128696 ^ var3 ^ -137049067 ^ -137049067;
                    var95 = Integer.rotateRight(1000475467 ^ var3, 10) + 1023212880;

                    try {
                        if ((2657220126015616021L ^ var3 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var4 = 1263913984 * -731568409 + -2142128696 ^ var3 ^ -552032126 ^ -552032126;
                    } catch (NoSuchElementException var6) {
                        var4 = Integer.reverse(Integer.reverse(1263913984 * -731568409 + -2142128696 ^ var3));
                    }
                    break;
                case -2057009162:
                    int var93 = Integer.rotateRight(56272871 ^ var3, 3) - 1817703476;
                    Cls_834.id_0022();
                    var4 = Integer.reverse(Integer.reverse(-243229162 * -731568409 + -2142128696 ^ var3));
                    var93 = (Integer.rotateLeft(218229232 ^ var3, 4) + -1751583925) * 218229233;
                    var4 = Integer.reverse(Integer.reverse(1819470289 * -731568409 + -2142128696 ^ var3));
                    break;
                case -2019039577:
                    int var91 = Integer.rotateLeft(-1013569879 ^ var3, 11) + -1282650702;
                    var91 = (int)(82340863104314191L ^ var3 ^ -1416237934348488808L);

                    try {
                        var5 -= 3;
                        var4 = 1263913984 * -731568409 + -2142128696 ^ var3 ^ -585702852 ^ -585702852;
                    } catch (ArithmeticException var7) {
                        var4 = Integer.reverse(Integer.reverse(1263913984 * -731568409 + -2142128696 ^ var3));
                    }
                    break;
                case -1848177925:
                    int var89 = Integer.rotateRight(-435163445 ^ var3, 15) + -531920432;
                    var4 = (int)(1263913984 * -731568409 + -2142128696 ^ var3 ^ 7933792442059254022L ^ 7933792442059254022L);
                    var89 = (Integer.rotateRight(-526115013 ^ var3, 15) + 943548256) * -526115013;
                    var5 += 4;
                    break;
                case -1562805794:
                    int var86 = Integer.rotateRight(581550343 ^ var3, 7) - 921435924;
                    var4 = (int)(-86533734 * -731568409 + -2142128696 ^ var3 ^ -8929102696850088230L ^ -8929102696850088230L);
                    var86 = (Integer.rotateRight(1235340466 ^ var3, 12) + -285906743) * 1235340467;
                    var4 = (1263913984 * -731568409 + -2142128696 ^ var3) + -1918425270 - -1918425270;
                    var86 = Integer.rotateRight(-2080461501 ^ var3, 3) + 3447384;
                    var5 -= 4;
                    break;
                case -1274931463:
                    int var84 = (Integer.rotateRight(1789952543 ^ var3, 16) - -272801540) * 1789952543;
                    if (!this.id_11028()) {
                        try {
                            var5++;
                            var4 = 1075163587 * -731568409 + -2142128696 ^ var3 ^ -1554051858 ^ -1554051858;
                        } catch (IllegalArgumentException var9) {
                            var4 = 1075163587 * -731568409 + -2142128696 ^ var3;
                        }

                        var5 += 3;
                    } else {
                        var4 = (1052728746 * -731568409 + -2142128696 ^ var3) + 117748911 - 117748911;
                        var84 = Integer.rotateRight(-999666878 ^ var3, 11) + -851657671;
                        var4 = 1227185946 * -731568409 + -2142128696 ^ var3 ^ 541342262 ^ 541342262;
                        var5 -= 4;
                    }
                    break;
                case -1096195358:
                    int var78 = Integer.rotateLeft(39590757 ^ var3, 3) - 1300557942;
                    var78 = (int)(-4544495583740236977L ^ var3 ^ -7511860029994554356L);
                    var4 = (1371486310 * -731568409 + -2142128696 ^ var3) + -638361323 - -638361323;
                    var78 = Integer.rotateLeft(-2128231895 ^ var3, 3) + -1477434830;
                    var78 = (int)(4870480355847891791L ^ var3 ^ 2691044925813369599L);
                    var4 = Integer.reverse(Integer.reverse(1263913984 * -731568409 + -2142128696 ^ var3));
                    var78 = (Integer.rotateLeft(775363441 ^ var3, 8) + -1660292630) * 775363441;
                    var78 = (int)(-1403516370165634225L ^ var3 ^ -7500601030926109478L);
                    break;
                case -808416983:
                    int var77 = Integer.rotateLeft(1097674988 ^ var3, 11) - -258569265;

                    try {
                        var5 += 3;
                        if ((9043698650100783205L ^ var3 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var4 = Integer.reverse(Integer.reverse(1263913984 * -731568409 + -2142128696 ^ var3));
                    } catch (UnsupportedOperationException var8) {
                        var4 = 1263913984 * -731568409 + -2142128696 ^ var3;
                    }

                    var5--;
                    break;
                case -635307883:
                    int var75 = Integer.rotateLeft(-198140595 ^ var3, 17) - -1774146674;
                    var75 = (int)(3927758381818112847L ^ var3 ^ -7237140452724850475L);
                    return;
                case -508330818:
                    int var72 = Integer.rotateRight(-236173406 ^ var3, 17) + 1341803481;
                    var72 = (int)(-5962704089589942443L ^ var3 ^ -8286338806776531119L);
                    var4 = (int)(1898992790 * -731568409 + -2142128696 ^ var3 ^ -3991611337153599015L ^ -3991611337153599015L);
                    var72 = (int)(6241217053097876830L ^ var3 ^ 9142198079479021803L);
                    var4 = (1263913984 * -731568409 + -2142128696 ^ var3) + -1448970874 - -1448970874;
                    var5 -= 5;
                    break;
                case 125900449:
                    int var70 = (Integer.rotateLeft(2143483928 ^ var3, 18) + 2096736803) * 2143483929;
                    if (mc.field_1687 != null) {
                        var70 = (int)(-3089285844668462302L ^ var3 ^ -5712682560591362160L);
                        var4 = (-1274931463 * -731568409 + -2142128696 ^ var3) + -1810629355 - -1810629355;
                        var5 += 4;
                    } else {
                        try {
                            var5 += 5;
                            if ((-427267865942370313L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = -635307883 * -731568409 + -2142128696 ^ var3 ^ -2117382249 ^ -2117382249;
                        } catch (IllegalArgumentException var11) {
                            var4 = Integer.reverse(Integer.reverse(-635307883 * -731568409 + -2142128696 ^ var3));
                        }

                        var5 -= 3;
                    }
                    break;
                case 492245489:
                    int var66 = (Integer.rotateRight(1263822938 ^ var3, 12) + 597049889) * 1263822939;
                    var4 = (int)(-1694958911 * -731568409 + -2142128696 ^ var3 ^ 1156688709873177900L ^ 1156688709873177900L);
                    var66 = Integer.rotateLeft(431779713 ^ var3, 6) + 573513690;
                    var66 = (int)(-2661977315863106737L ^ var3 ^ 9081652797052033996L);
                    var66 = (int)(-8343256340859628358L ^ var3 ^ 7237063192706463164L);
                    var4 = (int)(1263913984 * -731568409 + -2142128696 ^ var3 ^ -2396353552879194200L ^ -2396353552879194200L);
                    var5 += 2;
                    break;
                case 517223357:
                    int var62 = Integer.rotateLeft(318005544 ^ var3, 5) + 1341481747;
                    var4 = (-1472449695 * -731568409 + -2142128696 ^ var3) + -293148482 - -293148482;
                    var62 = Integer.rotateLeft(1159373100 ^ var3, 11) - 1654072207;
                    var62 = (int)(-1869410847973707251L ^ var3 ^ -861654053476867636L);
                    var4 = 686394565 * -731568409 + -2142128696 ^ var3 ^ -998781017 ^ -998781017;
                    var62 = (int)(-4879201898925636837L ^ var3 ^ -3313951189597366974L);
                    var4 = Integer.reverse(Integer.reverse(1263913984 * -731568409 + -2142128696 ^ var3));
                    break;
                case 750769340:
                    int var59 = (Integer.rotateRight(1579662523 ^ var3, 14) + 1798142432) * 1579662523;
                    var4 = (945469645 * -731568409 + -2142128696 ^ var3) + 880444972 - 880444972;
                    var59 = Integer.rotateRight(-1295373270 ^ var3, 9) + -1428621231;
                    var4 = Integer.reverse(Integer.reverse(1799596363 * -731568409 + -2142128696 ^ var3));
                    var59 = Integer.rotateLeft(1483621032 ^ var3, 14) + -1179143789;
                    var4 = 1263913984 * -731568409 + -2142128696 ^ var3;
                    break;
                case 826331637:
                    int var58 = (Integer.rotateLeft(567347732 ^ var3, 7) - 481154983) * 567347733;
                    return;
                case 1075163587:
                    int var55 = Integer.rotateLeft(787143620 ^ var3, 8) - -1295107081;
                    var2 = this.id_11029();
                    if (var2) {
                        var4 = Integer.reverse(Integer.reverse(1169632623 * -731568409 + -2142128696 ^ var3));
                        var55 = (Integer.rotateRight(-1901266698 ^ var3, 4) - 1263518981) * -1901266697;
                        var5 -= 5;
                    } else {
                        var4 = (-1679777408 * -731568409 + -2142128696 ^ var3) + 984357559 - 984357559;
                        var55 = (Integer.rotateRight(-300515298 ^ var3, 16) - -652795171) * -300515297;
                        var4 = 1189529473 * -731568409 + -2142128696 ^ var3;
                        var5--;
                    }
                    break;
                case 1169632623:
                    int var54 = Integer.rotateRight(380623662 ^ var3, 5) - -1012323891;
                    this.id_11030();
                    this.id_11031();
                    return;
                case 1177192850:
                    int var50 = Integer.rotateLeft(-1464624763 ^ var3, 8) - 1914517078;
                    var50 = (int)(7638447707078847311L ^ var3 ^ -7926191195712554541L);
                    var50 = (int)(-5981796150137487600L ^ var3 ^ 3837238616871334953L);
                    var4 = (int)(-498012372 * -731568409 + -2142128696 ^ var3 ^ 9172194321074772887L ^ 9172194321074772887L);
                    var50 = (int)(5305956560921814487L ^ var3 ^ -1463033844964180332L);
                    var4 = 1263913984 * -731568409 + -2142128696 ^ var3;
                    var5 -= 2;
                    break;
                case 1189529473:
                    int var46 = (Integer.rotateLeft(-895722915 ^ var3, 12) - -1924362114) * -895722915;
                    var46 = (int)(589677295054416719L ^ var3 ^ 1562893219157097868L);
                    this.id_8968();
                    var46 = (int)(-4188595903583147187L ^ var3 ^ -4530821088523049361L);
                    var4 = Integer.reverse(Integer.reverse(387165709 * -731568409 + -2142128696 ^ var3));
                    var46 = (int)(3858386670599243792L ^ var3 ^ -9149279363109763386L);
                    var4 = (int)(1169632623 * -731568409 + -2142128696 ^ var3 ^ 847062635163803343L ^ 847062635163803343L);
                    var5 += 4;
                    break;
                case 1227185946:
                    int var44 = Integer.rotateLeft(67722693 ^ var3, 3) - -2122319338;
                    var44 = (int)(-4126436386409223345L ^ var3 ^ 1909670390464520358L);
                    return;
                case 1263913984:
                    int var42 = (Integer.rotateRight(-1037315657 ^ var3, 11) - -2018769820) * -1037315657;
                    if (!Cls_834.id_0021()) {
                        var4 = (int)(-2057009162 * -731568409 + -2142128696 ^ var3 ^ 7811892167606939672L ^ 7811892167606939672L);
                        var5 += 3;
                    } else {
                        var4 = (826257436 * -731568409 + -2142128696 ^ var3) + -68070939 - -68070939;
                        var42 = Integer.rotateLeft(1791172004 ^ var3, 16) - -234998249;
                        var4 = (1819470289 * -731568409 + -2142128696 ^ var3) + 43361367 - 43361367;
                        var5 += 3;
                    }
                    break;
                case 1280356479:
                    int var38 = Integer.rotateLeft(388258888 ^ var3, 5) + -775631885;
                    var4 = -1106665656 * -731568409 + -2142128696 ^ var3 ^ -2004537396 ^ -2004537396;
                    var38 = (Integer.rotateLeft(-1476346255 ^ var3, 8) + 1551150826) * -1476346255;
                    var38 = (int)(7688225433146682191L ^ var3 ^ -2456569448271087435L);
                    var38 = (int)(4308123684327470537L ^ var3 ^ -998544430347199934L);
                    var4 = (int)(1263913984 * -731568409 + -2142128696 ^ var3 ^ -1145484668202972252L ^ -1145484668202972252L);
                    var5 += 2;
                    break;
                case 1464351688:
                    int var35 = Integer.rotateLeft(688299169 ^ var3, 8) + -64317766;
                    var35 = (int)(-1462488332724016305L ^ var3 ^ -7473579433161884999L);
                    var4 = 614996273 * -731568409 + -2142128696 ^ var3;
                    var35 = (Integer.rotateLeft(322490964 ^ var3, 5) - 1480529767) * 322490965;
                    var4 = (int)(1263913984 * -731568409 + -2142128696 ^ var3 ^ 6262504053555712716L ^ 6262504053555712716L);
                    break;
                case 1819470289:
                    int var32 = Integer.rotateLeft(12447656 ^ var3, 3) + 459121811;
                    if (mc.field_1724 == null) {
                        try {
                            var5 += 2;
                            if ((4484135264536945705L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = 826331637 * -731568409 + -2142128696 ^ var3 ^ -1883620334 ^ -1883620334;
                        } catch (IllegalArgumentException var10) {
                            var4 = (826331637 * -731568409 + -2142128696 ^ var3) + -613506517 - -613506517;
                        }

                        var5 += 5;
                    } else {
                        var4 = 125900449 * -731568409 + -2142128696 ^ var3 ^ -717063353 ^ -717063353;
                        var32 = (Integer.rotateLeft(-404311915 ^ var3, 15) - 424476998) * -404311915;
                        var32 = (int)(2689808585018633039L ^ var3 ^ -4602534670713100423L);
                        var5++;
                    }
                    break;
                default:
                    int var10000 = Integer.rotateRight(-679116018 ^ var3, 13) - 495484397;
                    var4 = (1263913984 * -731568409 + -2142128696 ^ var3) + 252319618 - 252319618;
            }
        }
    }

    private boolean id_6413() {
        int var1 = -2065138856;
        var1 = Integer.rotateLeft(var1 * 427110419, 6) ^ 1084723728;
        int var2 = var1 ^ -1845883006;
        if ((var2 ^ var1) != -1845883006) {
            int var10000 = (353531098 ^ var1) + 2021602955;
        }

        return !this.id_1096.id_0179();
    }

    private boolean id_11022() {
        try {
            int var1 = -1891729283;
            var1 = Integer.rotateLeft(var1 * -857874157, 4) ^ 1077173541;
            int var2 = var1 ^ -1477122380;
            if ((var2 ^ var1) != -1477122380) {
                int var10000 = (684353225 ^ var1) + -926910127;
            }

            if ((189 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_3672.id_0179();
    }

    private boolean Cls_233() {
        int var1 = 1839945793;
        var1 = Integer.rotateLeft(var1 * 1902308751, 25) ^ 616360412;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ -1263375258;
        if ((var2 ^ var1) != -1263375258) {
            int var10000 = (-652659673 ^ var1) + 1797750481;
        }

        return !this.id_3672.id_0179();
    }

    private boolean id_11029() {
        boolean var1 = false;
        boolean var2 = false;
        int var5 = 0;
        int var3 = 950176563;
        var3 = Integer.rotateLeft(var3 * 427868853, 20) ^ 863793373;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 14);
        int var4 = Integer.reverse(Integer.reverse(1832044569 * -1006719569 + -1795435891 ^ var3));

        while (true) {
            var5 = ((var4 ^ var3) - -1795435891) * -1357461169;
            if (var5 == -1691070750) {
                int var10000 = (Integer.rotateRight(1218819410 ^ var3, 12) + -798059479) * 1218819411;
                var4 = 330892099 * -1006719569 + -1795435891 ^ var3;
                var10000 = (Integer.rotateRight(-1645096866 ^ var3, 6) - 614849181) * -1645096865;
                var4 = (int)(1832044569 * -1006719569 + -1795435891 ^ var3 ^ -1618021527962106828L ^ -1618021527962106828L);
                var5 += 4;
            } else if (var5 != 2091450617) {
                int var91 = (Integer.rotateRight(-409840873 ^ var3, 15) - 253079300) * -409840873;
                if (var5 != -416237797) {
                    if (var5 != 1242705083) {
                        if (var5 != 1100244070) {
                            var91 = (Integer.rotateRight(2025199934 ^ var3, 18) - -1570067011) * 2025199935;
                            if (var5 != -292441672) {
                                if (var5 != 961194921) {
                                    if (var5 != -1731082542) {
                                        if (var5 != -344541197) {
                                            if (var5 != 1832370805) {
                                                if (var5 != -727056973) {
                                                    if (var5 != 1835382669) {
                                                        if (var5 != 1166314660) {
                                                            if (var5 != -1517585699) {
                                                                if (var5 != 561088789) {
                                                                    if (var5 != -1621266934) {
                                                                        if (var5 != -1578541658) {
                                                                            var91 = Integer.rotateRight(-891928698 ^ var3, 12) - -1806741387;
                                                                            if (var5 != -1907660708) {
                                                                                if (var5 != -355152716) {
                                                                                    if (var5 != 1461750650) {
                                                                                        if (var5 != 586360007) {
                                                                                            if (var5 != -1882865703) {
                                                                                                if (var5 != -1545261406) {
                                                                                                    if (var5 != 30219532) {
                                                                                                        if (var5 != 1832044569) {
                                                                                                            if (var5 != -5271154) {
                                                                                                                if (var5 != -1028835049) {
                                                                                                                    if (var5 != 656969779) {
                                                                                                                        if (var5 != -740806660) {
                                                                                                                            var91 = (
                                                                                                                                    Integer.rotateRight(
                                                                                                                                            1950281722 ^ var3,
                                                                                                                                            17
                                                                                                                                        )
                                                                                                                                        + 402435713
                                                                                                                                )
                                                                                                                                * 1950281723;
                                                                                                                            if (var5 != 1535336312) {
                                                                                                                                if (var5 == -846877777) {
                                                                                                                                    return var2;
                                                                                                                                }

                                                                                                                                if (var5 != -987293840) {
                                                                                                                                    var91 = (
                                                                                                                                            Integer.rotateLeft(
                                                                                                                                                    1171887741
                                                                                                                                                        ^ var3,
                                                                                                                                                    11
                                                                                                                                                )
                                                                                                                                                - 2042026078
                                                                                                                                        )
                                                                                                                                        * 1171887741;
                                                                                                                                    var91 = (int)(
                                                                                                                                        -8688789207883912369L
                                                                                                                                            ^ var3
                                                                                                                                            ^ -8218925171491691769L
                                                                                                                                    );
                                                                                                                                    if (var5 != -755601569) {
                                                                                                                                        if (var5 != 144487154) {
                                                                                                                                            if (var5
                                                                                                                                                != 1205691014) {
                                                                                                                                                if (var5
                                                                                                                                                    != -470168026
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    if (var5
                                                                                                                                                        != -2091593685
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var91 = Integer.rotateRight(
                                                                                                                                                                560653442
                                                                                                                                                                    ^ var3,
                                                                                                                                                                7
                                                                                                                                                            )
                                                                                                                                                            + 273631993;
                                                                                                                                                        var4 = (
                                                                                                                                                                1832044569
                                                                                                                                                                            * -1006719569
                                                                                                                                                                        + -1795435891
                                                                                                                                                                    ^ var3
                                                                                                                                                            )
                                                                                                                                                            + 1167432404
                                                                                                                                                            - 1167432404;
                                                                                                                                                    } else {
                                                                                                                                                        var91 = (
                                                                                                                                                                Integer.rotateLeft(
                                                                                                                                                                        -761529543
                                                                                                                                                                            ^ var3,
                                                                                                                                                                        13
                                                                                                                                                                    )
                                                                                                                                                                    + -2059334878
                                                                                                                                                            )
                                                                                                                                                            * -761529543;
                                                                                                                                                        var91 = (int)(
                                                                                                                                                            1164555454988479311L
                                                                                                                                                                ^ var3
                                                                                                                                                                ^ 6302931826964532611L
                                                                                                                                                        );
                                                                                                                                                        var4 = 705862178
                                                                                                                                                                    * -1006719569
                                                                                                                                                                + -1795435891
                                                                                                                                                            ^ var3;
                                                                                                                                                        var91 = Integer.rotateRight(
                                                                                                                                                                510386987
                                                                                                                                                                    ^ var3,
                                                                                                                                                                6
                                                                                                                                                            )
                                                                                                                                                            + -1284628112;

                                                                                                                                                        try {
                                                                                                                                                            var5 += 4;
                                                                                                                                                            if ((
                                                                                                                                                                    -5859878326446476667L
                                                                                                                                                                            ^ var3
                                                                                                                                                                        | 1L
                                                                                                                                                                )
                                                                                                                                                                == 0L
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                throw new IllegalStateException();
                                                                                                                                                            }

                                                                                                                                                            var4 = 1832044569
                                                                                                                                                                        * -1006719569
                                                                                                                                                                    + -1795435891
                                                                                                                                                                ^ var3;
                                                                                                                                                        } catch (IllegalStateException var6) {
                                                                                                                                                            var4 = (
                                                                                                                                                                    1832044569
                                                                                                                                                                                * -1006719569
                                                                                                                                                                            + -1795435891
                                                                                                                                                                        ^ var3
                                                                                                                                                                )
                                                                                                                                                                + -2141528084
                                                                                                                                                                - -2141528084;
                                                                                                                                                        }

                                                                                                                                                        var5 += 5;
                                                                                                                                                    }
                                                                                                                                                } else {
                                                                                                                                                    var91 = Integer.rotateRight(
                                                                                                                                                            1852060135
                                                                                                                                                                ^ var3,
                                                                                                                                                            16
                                                                                                                                                        )
                                                                                                                                                        - 1652533812;
                                                                                                                                                    var2 = true;
                                                                                                                                                    var4 = (
                                                                                                                                                            -846877777
                                                                                                                                                                        * -1006719569
                                                                                                                                                                    + -1795435891
                                                                                                                                                                ^ var3
                                                                                                                                                        )
                                                                                                                                                        + 1938059139
                                                                                                                                                        - 1938059139;
                                                                                                                                                    var5 += 5;
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                var91 = Integer.rotateRight(
                                                                                                                                                        473789935
                                                                                                                                                            ^ var3,
                                                                                                                                                        6
                                                                                                                                                    )
                                                                                                                                                    - 1875830572;
                                                                                                                                                this.id_11032(
                                                                                                                                                    this.Cls_719
                                                                                                                                                );
                                                                                                                                                this.id_11023 = true;
                                                                                                                                                this.id_0915 = false;
                                                                                                                                                this.Cls_719 = false;
                                                                                                                                                this.id_7161.id_0237();
                                                                                                                                                var2 = true;
                                                                                                                                                var4 = -965008604
                                                                                                                                                            * -1006719569
                                                                                                                                                        + -1795435891
                                                                                                                                                    ^ var3
                                                                                                                                                    ^ -472686980
                                                                                                                                                    ^ -472686980;
                                                                                                                                                var91 = Integer.rotateLeft(
                                                                                                                                                        -1564643100
                                                                                                                                                            ^ var3,
                                                                                                                                                        7
                                                                                                                                                    )
                                                                                                                                                    - -1186051369;
                                                                                                                                                var4 = Integer.reverse(
                                                                                                                                                    Integer.reverse(
                                                                                                                                                        -846877777
                                                                                                                                                                    * -1006719569
                                                                                                                                                                + -1795435891
                                                                                                                                                            ^ var3
                                                                                                                                                    )
                                                                                                                                                );
                                                                                                                                                var5 -= 3;
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            var91 = (
                                                                                                                                                    Integer.rotateLeft(
                                                                                                                                                            -921336651
                                                                                                                                                                ^ var3,
                                                                                                                                                            12
                                                                                                                                                        )
                                                                                                                                                        - 1576579366
                                                                                                                                                )
                                                                                                                                                * -921336651;
                                                                                                                                            var91 = (int)(
                                                                                                                                                839686619800070991L
                                                                                                                                                    ^ var3
                                                                                                                                                    ^ -6313902529113900385L
                                                                                                                                            );

                                                                                                                                            try {
                                                                                                                                                var5 += 5;
                                                                                                                                                if ((
                                                                                                                                                        -2906289657723782719L
                                                                                                                                                                ^ var3
                                                                                                                                                            | 1L
                                                                                                                                                    )
                                                                                                                                                    == 0L) {
                                                                                                                                                    throw new ArithmeticException();
                                                                                                                                                }

                                                                                                                                                var4 = Integer.reverse(
                                                                                                                                                    Integer.reverse(
                                                                                                                                                        1832044569
                                                                                                                                                                    * -1006719569
                                                                                                                                                                + -1795435891
                                                                                                                                                            ^ var3
                                                                                                                                                    )
                                                                                                                                                );
                                                                                                                                            } catch (ArithmeticException var9) {
                                                                                                                                                var4 = 1832044569
                                                                                                                                                            * -1006719569
                                                                                                                                                        + -1795435891
                                                                                                                                                    ^ var3
                                                                                                                                                    ^ -451903453
                                                                                                                                                    ^ -451903453;
                                                                                                                                            }

                                                                                                                                            var5 += 5;
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        var91 = Integer.rotateLeft(
                                                                                                                                                622394760
                                                                                                                                                    ^ var3,
                                                                                                                                                7
                                                                                                                                            )
                                                                                                                                            + -2107354445;
                                                                                                                                        if (mc.field_1724
                                                                                                                                            .method_24828()) {
                                                                                                                                            var91 = (int)(
                                                                                                                                                -6573125850667507534L
                                                                                                                                                    ^ var3
                                                                                                                                                    ^ -2537089276575554466L
                                                                                                                                            );
                                                                                                                                            var4 = (int)(
                                                                                                                                                1183351505
                                                                                                                                                                * -1006719569
                                                                                                                                                            + -1795435891
                                                                                                                                                        ^ var3
                                                                                                                                                    ^ 5423814978719589424L
                                                                                                                                                    ^ 5423814978719589424L
                                                                                                                                            );
                                                                                                                                            var91 = (int)(
                                                                                                                                                -5760724863220717279L
                                                                                                                                                    ^ var3
                                                                                                                                                    ^ 7779002281393180106L
                                                                                                                                            );
                                                                                                                                            var4 = -355152716
                                                                                                                                                        * -1006719569
                                                                                                                                                    + -1795435891
                                                                                                                                                ^ var3
                                                                                                                                                ^ 125707773
                                                                                                                                                ^ 125707773;
                                                                                                                                            var5 += 2;
                                                                                                                                        } else {
                                                                                                                                            var4 = 1205691014
                                                                                                                                                        * -1006719569
                                                                                                                                                    + -1795435891
                                                                                                                                                ^ var3
                                                                                                                                                ^ 223702914
                                                                                                                                                ^ 223702914;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    var91 = (
                                                                                                                                            Integer.rotateRight(
                                                                                                                                                    1724369115
                                                                                                                                                        ^ var3,
                                                                                                                                                    15
                                                                                                                                                )
                                                                                                                                                + 1989079488
                                                                                                                                        )
                                                                                                                                        * 1724369115;
                                                                                                                                    var91 = (int)(
                                                                                                                                        -5941945644277351287L
                                                                                                                                            ^ var3
                                                                                                                                            ^ 1344008815153313474L
                                                                                                                                    );
                                                                                                                                    var4 = (
                                                                                                                                            1492641860
                                                                                                                                                        * -1006719569
                                                                                                                                                    + -1795435891
                                                                                                                                                ^ var3
                                                                                                                                        )
                                                                                                                                        + -516375418
                                                                                                                                        - -516375418;
                                                                                                                                    var91 = (int)(
                                                                                                                                        3522630139142641080L
                                                                                                                                            ^ var3
                                                                                                                                            ^ 4005250306313538580L
                                                                                                                                    );
                                                                                                                                    var4 = (
                                                                                                                                            1832044569
                                                                                                                                                        * -1006719569
                                                                                                                                                    + -1795435891
                                                                                                                                                ^ var3
                                                                                                                                        )
                                                                                                                                        + -279499729
                                                                                                                                        - -279499729;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                var91 = Integer.rotateRight(
                                                                                                                                        -484298458 ^ var3, 15
                                                                                                                                    )
                                                                                                                                    - -2055105835;
                                                                                                                                var1 = mc.field_1724
                                                                                                                                    .method_6118(
                                                                                                                                        class_1304.field_6174
                                                                                                                                    )
                                                                                                                                    .method_31574(
                                                                                                                                        class_1802.field_8833
                                                                                                                                    );
                                                                                                                                if (!var1) {
                                                                                                                                    try {
                                                                                                                                        var5 += 3;
                                                                                                                                        if ((
                                                                                                                                                -3004007575859903869L
                                                                                                                                                        ^ var3
                                                                                                                                                    | 1L
                                                                                                                                            )
                                                                                                                                            == 0L) {
                                                                                                                                            throw new IllegalArgumentException();
                                                                                                                                        }

                                                                                                                                        var4 = (int)(
                                                                                                                                            -1578541658
                                                                                                                                                            * -1006719569
                                                                                                                                                        + -1795435891
                                                                                                                                                    ^ var3
                                                                                                                                                ^ -8542328836526374991L
                                                                                                                                                ^ -8542328836526374991L
                                                                                                                                        );
                                                                                                                                    } catch (IllegalArgumentException var19) {
                                                                                                                                        var4 = -1578541658
                                                                                                                                                    * -1006719569
                                                                                                                                                + -1795435891
                                                                                                                                            ^ var3
                                                                                                                                            ^ -224054747
                                                                                                                                            ^ -224054747;
                                                                                                                                    }

                                                                                                                                    var5 -= 2;
                                                                                                                                } else {
                                                                                                                                    var4 = 2091450617
                                                                                                                                                * -1006719569
                                                                                                                                            + -1795435891
                                                                                                                                        ^ var3
                                                                                                                                        ^ 1435368872
                                                                                                                                        ^ 1435368872;
                                                                                                                                    var91 = (
                                                                                                                                            Integer.rotateLeft(
                                                                                                                                                    -2011496392
                                                                                                                                                        ^ var3,
                                                                                                                                                    4
                                                                                                                                                )
                                                                                                                                                + 2141365763
                                                                                                                                        )
                                                                                                                                        * -2011496391;
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            var91 = Integer.rotateRight(
                                                                                                                                    -421446682 ^ var3, 15
                                                                                                                                )
                                                                                                                                - -106700779;
                                                                                                                            var4 = 730733508 * -1006719569
                                                                                                                                    + -1795435891
                                                                                                                                ^ var3
                                                                                                                                ^ 1677095295
                                                                                                                                ^ 1677095295;
                                                                                                                            var91 = (
                                                                                                                                    Integer.rotateRight(
                                                                                                                                            -827398086 ^ var3,
                                                                                                                                            12
                                                                                                                                        )
                                                                                                                                        + 193707585
                                                                                                                                )
                                                                                                                                * -827398085;

                                                                                                                            try {
                                                                                                                                if ((
                                                                                                                                        7738796593310676839L
                                                                                                                                                ^ var3
                                                                                                                                            | 1L
                                                                                                                                    )
                                                                                                                                    == 0L) {
                                                                                                                                    throw new UnsupportedOperationException();
                                                                                                                                }

                                                                                                                                var4 = Integer.reverse(
                                                                                                                                    Integer.reverse(
                                                                                                                                        1832044569
                                                                                                                                                    * -1006719569
                                                                                                                                                + -1795435891
                                                                                                                                            ^ var3
                                                                                                                                    )
                                                                                                                                );
                                                                                                                            } catch (UnsupportedOperationException var10) {
                                                                                                                                var4 = 1832044569 * -1006719569
                                                                                                                                        + -1795435891
                                                                                                                                    ^ var3;
                                                                                                                            }

                                                                                                                            var5--;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        var91 = Integer.rotateLeft(
                                                                                                                                1764756008 ^ var3, 16
                                                                                                                            )
                                                                                                                            + -1053894125;

                                                                                                                        try {
                                                                                                                            var5 += 5;
                                                                                                                            var4 = Integer.reverse(
                                                                                                                                Integer.reverse(
                                                                                                                                    1832044569 * -1006719569
                                                                                                                                            + -1795435891
                                                                                                                                        ^ var3
                                                                                                                                )
                                                                                                                            );
                                                                                                                        } catch (UnsupportedOperationException var8) {
                                                                                                                            var4 = (
                                                                                                                                    1832044569 * -1006719569
                                                                                                                                            + -1795435891
                                                                                                                                        ^ var3
                                                                                                                                )
                                                                                                                                + -1002814164
                                                                                                                                - -1002814164;
                                                                                                                        }

                                                                                                                        var5 += 3;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    var91 = Integer.rotateLeft(
                                                                                                                            -2033686619 ^ var3, 3
                                                                                                                        )
                                                                                                                        - 1453468726;
                                                                                                                    var91 = (int)(
                                                                                                                        4934477997078276943L
                                                                                                                            ^ var3
                                                                                                                            ^ 7944493891141051684L
                                                                                                                    );
                                                                                                                    var4 = (
                                                                                                                            -1730383480 * -1006719569
                                                                                                                                    + -1795435891
                                                                                                                                ^ var3
                                                                                                                        )
                                                                                                                        + 895096833
                                                                                                                        - 895096833;
                                                                                                                    var91 = (
                                                                                                                            Integer.rotateLeft(
                                                                                                                                    1347683705 ^ var3, 13
                                                                                                                                )
                                                                                                                                + -1098233630
                                                                                                                        )
                                                                                                                        * 1347683705;
                                                                                                                    var91 = (int)(
                                                                                                                        -7861407790314230961L
                                                                                                                            ^ var3
                                                                                                                            ^ -6054945550540175332L
                                                                                                                    );
                                                                                                                    var4 = 2033929231 * -1006719569
                                                                                                                            + -1795435891
                                                                                                                        ^ var3
                                                                                                                        ^ 875445486
                                                                                                                        ^ 875445486;
                                                                                                                    var91 = Integer.rotateLeft(
                                                                                                                            -1398552224 ^ var3, 8
                                                                                                                        )
                                                                                                                        + -332201509;
                                                                                                                    var4 = 1832044569 * -1006719569
                                                                                                                            + -1795435891
                                                                                                                        ^ var3
                                                                                                                        ^ 1442303001
                                                                                                                        ^ 1442303001;
                                                                                                                    var5 += 5;
                                                                                                                }
                                                                                                            } else {
                                                                                                                var91 = Integer.rotateLeft(81582948 ^ var3, 3)
                                                                                                                    - -1692651433;
                                                                                                                var4 = (
                                                                                                                        1832044569 * -1006719569 + -1795435891
                                                                                                                            ^ var3
                                                                                                                    )
                                                                                                                    + -92845737
                                                                                                                    - -92845737;
                                                                                                                var91 = Integer.rotateLeft(
                                                                                                                        1570405061 ^ var3, 14
                                                                                                                    )
                                                                                                                    - 1511161110;
                                                                                                                var91 = (int)(
                                                                                                                    -6978093460325340337L
                                                                                                                        ^ var3
                                                                                                                        ^ 6089010844664370048L
                                                                                                                );
                                                                                                                var5--;
                                                                                                            }
                                                                                                        } else {
                                                                                                            var91 = Integer.rotateRight(-1065698773 ^ var3, 11)
                                                                                                                + 1396320880;
                                                                                                            if (id_11033(this.id_1096)) {
                                                                                                                try {
                                                                                                                    var5 += 5;
                                                                                                                    if ((2089988619505927223L ^ var3 | 1L)
                                                                                                                        == 0L) {
                                                                                                                        throw new IllegalArgumentException();
                                                                                                                    }

                                                                                                                    var4 = (
                                                                                                                            1535336312 * -1006719569
                                                                                                                                    + -1795435891
                                                                                                                                ^ var3
                                                                                                                        )
                                                                                                                        + 505873086
                                                                                                                        - 505873086;
                                                                                                                } catch (IllegalArgumentException var14) {
                                                                                                                    var4 = 1535336312 * -1006719569
                                                                                                                            + -1795435891
                                                                                                                        ^ var3
                                                                                                                        ^ -197327279
                                                                                                                        ^ -197327279;
                                                                                                                }

                                                                                                                var5++;
                                                                                                            } else {
                                                                                                                var4 = (
                                                                                                                        846796278 * -1006719569 + -1795435891
                                                                                                                            ^ var3
                                                                                                                    )
                                                                                                                    + -70086912
                                                                                                                    - -70086912;
                                                                                                                var91 = (
                                                                                                                        Integer.rotateLeft(
                                                                                                                                -183322508 ^ var3, 17
                                                                                                                            )
                                                                                                                            - -1314785977
                                                                                                                    )
                                                                                                                    * -183322507;
                                                                                                                var4 = (
                                                                                                                        1461750650 * -1006719569 + -1795435891
                                                                                                                            ^ var3
                                                                                                                    )
                                                                                                                    + -518935689
                                                                                                                    - -518935689;
                                                                                                                var5 -= 2;
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        var91 = Integer.rotateRight(-1035773726 ^ var3, 11)
                                                                                                            + -1970969959;
                                                                                                        var4 = (int)(
                                                                                                            307445155 * -1006719569 + -1795435891 ^ var3
                                                                                                                ^ 7714545668065044387L
                                                                                                                ^ 7714545668065044387L
                                                                                                        );
                                                                                                        var91 = (
                                                                                                                Integer.rotateRight(431391198 ^ var3, 6)
                                                                                                                    - 561469725
                                                                                                            )
                                                                                                            * 431391199;
                                                                                                        var4 = (int)(
                                                                                                            1832044569 * -1006719569 + -1795435891 ^ var3
                                                                                                                ^ -6921766303009264199L
                                                                                                                ^ -6921766303009264199L
                                                                                                        );
                                                                                                        var91 = (
                                                                                                                Integer.rotateLeft(1705005048 ^ var3, 15)
                                                                                                                    + 1388793411
                                                                                                            )
                                                                                                            * 1705005049;
                                                                                                    }
                                                                                                } else {
                                                                                                    var91 = (
                                                                                                            Integer.rotateRight(-1558719846 ^ var3, 7)
                                                                                                                + -1002430495
                                                                                                        )
                                                                                                        * -1558719845;
                                                                                                    if (this.id_0915) {
                                                                                                        var91 = (int)(
                                                                                                            -7127591789693076750L
                                                                                                                ^ var3
                                                                                                                ^ -7530297822604519430L
                                                                                                        );
                                                                                                        var4 = Integer.reverse(
                                                                                                            Integer.reverse(
                                                                                                                561088789 * -1006719569 + -1795435891 ^ var3
                                                                                                            )
                                                                                                        );
                                                                                                        var5 += 4;
                                                                                                    } else {
                                                                                                        var4 = (1597016955 * -1006719569 + -1795435891 ^ var3)
                                                                                                            + 342086563
                                                                                                            - 342086563;
                                                                                                        var91 = Integer.rotateRight(-1225921841 ^ var3, 9)
                                                                                                            - 724373068;
                                                                                                        var4 = -292441672 * -1006719569 + -1795435891 ^ var3;
                                                                                                        var5 -= 3;
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                var91 = (Integer.rotateRight(-1514822054 ^ var3, 7) + 358401057)
                                                                                                    * -1514822053;
                                                                                                var4 = (-252187567 * -1006719569 + -1795435891 ^ var3)
                                                                                                    + -118092220
                                                                                                    - -118092220;
                                                                                                var91 = Integer.rotateRight(-1408398909 ^ var3, 8) + -637448744;
                                                                                                var91 = (int)(
                                                                                                    4197232110636725181L ^ var3 ^ -2464867535831574098L
                                                                                                );
                                                                                                var4 = 978683307 * -1006719569 + -1795435891 ^ var3;
                                                                                                var91 = (int)(
                                                                                                    6099530864773669187L ^ var3 ^ 4283690742219605146L
                                                                                                );
                                                                                                var4 = (int)(
                                                                                                    1832044569 * -1006719569 + -1795435891 ^ var3
                                                                                                        ^ 7564286433295775945L
                                                                                                        ^ 7564286433295775945L
                                                                                                );
                                                                                                var5 -= 3;
                                                                                            }
                                                                                        } else {
                                                                                            var91 = Integer.rotateLeft(668738216 ^ var3, 7) + -670707309;
                                                                                            id_11034(mc.field_1724);
                                                                                            this.id_0915 = true;
                                                                                            this.Cls_719 = this.id_10360.id_0179();
                                                                                            this.id_11023 = true;
                                                                                            id_11035(this.id_7161);
                                                                                            var2 = true;

                                                                                            try {
                                                                                                var5 -= 2;
                                                                                                if ((4752295458878690913L ^ var3 | 1L) == 0L) {
                                                                                                    throw new NoSuchElementException();
                                                                                                }

                                                                                                var4 = (int)(
                                                                                                    -846877777 * -1006719569 + -1795435891 ^ var3
                                                                                                        ^ 4147654111815963642L
                                                                                                        ^ 4147654111815963642L
                                                                                                );
                                                                                            } catch (NoSuchElementException var15) {
                                                                                                var4 = (-846877777 * -1006719569 + -1795435891 ^ var3)
                                                                                                    + 418067890
                                                                                                    - 418067890;
                                                                                            }

                                                                                            var5 += 3;
                                                                                        }
                                                                                    } else {
                                                                                        var91 = (Integer.rotateRight(-121996770 ^ var3, 18) - 586311901)
                                                                                            * -121996769;
                                                                                        this.id_0915 = false;
                                                                                        this.Cls_719 = false;
                                                                                        var2 = false;
                                                                                        var4 = -846877777 * -1006719569 + -1795435891 ^ var3;
                                                                                        var91 = Integer.rotateLeft(809199369 ^ var3, 9) + -611378862;
                                                                                        var91 = (int)(-970023018877883569L ^ var3 ^ 8005292486110496962L);
                                                                                        var5 += 2;
                                                                                    }
                                                                                } else {
                                                                                    var91 = (Integer.rotateLeft(-40333763 ^ var3, 18) - -1177102178)
                                                                                        * -40333763;
                                                                                    var91 = (int)(4551485558451661647L ^ var3 ^ -4796189454690036859L);
                                                                                    var2 = true;
                                                                                    var4 = Integer.reverse(
                                                                                        Integer.reverse(-846877777 * -1006719569 + -1795435891 ^ var3)
                                                                                    );
                                                                                    var91 = (Integer.rotateRight(539736411 ^ var3, 7) + -374795968) * 539736411;
                                                                                }
                                                                            } else {
                                                                                var91 = Integer.rotateLeft(-75871072 ^ var3, 18) + 2016208539;
                                                                                var4 = (-217414942 * -1006719569 + -1795435891 ^ var3)
                                                                                    + -348134778
                                                                                    - -348134778;
                                                                                var91 = Integer.rotateRight(570250311 ^ var3, 7) - 571134932;
                                                                                var4 = 1832044569 * -1006719569 + -1795435891 ^ var3;
                                                                                var5 += 2;
                                                                            }
                                                                        } else {
                                                                            var91 = (Integer.rotateLeft(-717581456 ^ var3, 13) + -696944181) * -717581455;
                                                                            this.id_0915 = false;
                                                                            this.Cls_719 = false;
                                                                            var2 = false;

                                                                            try {
                                                                                if ((2769584223229655791L ^ var3 | 1L) == 0L) {
                                                                                    throw new NoSuchElementException();
                                                                                }

                                                                                var4 = (int)(
                                                                                    -846877777 * -1006719569 + -1795435891 ^ var3
                                                                                        ^ -7562671023301753702L
                                                                                        ^ -7562671023301753702L
                                                                                );
                                                                            } catch (NoSuchElementException var16) {
                                                                                var4 = -846877777 * -1006719569 + -1795435891
                                                                                    ^ var3
                                                                                    ^ -1213323012
                                                                                    ^ -1213323012;
                                                                            }

                                                                            var5++;
                                                                        }
                                                                    } else {
                                                                        var91 = Integer.rotateLeft(-278850932 ^ var3, 16) - 18800175;

                                                                        try {
                                                                            var5 += 3;
                                                                            if ((9079379477075945021L ^ var3 | 1L) == 0L) {
                                                                                throw new ArithmeticException();
                                                                            }

                                                                            var4 = 1832044569 * -1006719569 + -1795435891 ^ var3;
                                                                        } catch (ArithmeticException var11) {
                                                                            var4 = Integer.reverse(
                                                                                Integer.reverse(1832044569 * -1006719569 + -1795435891 ^ var3)
                                                                            );
                                                                        }

                                                                        var5 += 3;
                                                                    }
                                                                } else {
                                                                    var91 = (Integer.rotateLeft(160794101 ^ var3, 4) - 762894310) * 160794101;
                                                                    var91 = (int)(-3808026821256746161L ^ var3 ^ -6133758544019178593L);
                                                                    if (mc.field_1724.method_24828()) {
                                                                        try {
                                                                            var5 -= 3;
                                                                            if ((8536928015572268643L ^ var3 | 1L) == 0L) {
                                                                                throw new IllegalArgumentException();
                                                                            }

                                                                            var4 = (-355152716 * -1006719569 + -1795435891 ^ var3) + 1664791982 - 1664791982;
                                                                        } catch (IllegalArgumentException var20) {
                                                                            var4 = -355152716 * -1006719569 + -1795435891 ^ var3 ^ -1327713220 ^ -1327713220;
                                                                        }
                                                                    } else {
                                                                        var4 = -1897995978 * -1006719569 + -1795435891 ^ var3 ^ -862471041 ^ -862471041;
                                                                        var91 = (Integer.rotateLeft(-1490815811 ^ var3, 7) - 1102594590) * -1490815811;
                                                                        var91 = (int)(7318730375924345679L ^ var3 ^ 5219816116581918451L);
                                                                        var4 = Integer.reverse(Integer.reverse(1205691014 * -1006719569 + -1795435891 ^ var3));
                                                                        var5++;
                                                                    }
                                                                }
                                                            } else {
                                                                var91 = (Integer.rotateRight(-880836301 ^ var3, 12) + -1462877080) * -880836301;
                                                                var2 = false;

                                                                try {
                                                                    var5 -= 4;
                                                                    if ((4204781802028145687L ^ var3 | 1L) == 0L) {
                                                                        throw new IllegalStateException();
                                                                    }

                                                                    var4 = -846877777 * -1006719569 + -1795435891 ^ var3;
                                                                } catch (IllegalStateException var12) {
                                                                    var4 = -846877777 * -1006719569 + -1795435891 ^ var3;
                                                                }

                                                                var5 -= 3;
                                                            }
                                                        } else {
                                                            var91 = (Integer.rotateLeft(-926312807 ^ var3, 12) + 1422318530) * -926312807;
                                                            var91 = (int)(755259640208747343L ^ var3 ^ -8342774161244309209L);
                                                            if (!mc.field_1724.method_5771()) {
                                                                var4 = (-287580106 * -1006719569 + -1795435891 ^ var3) + 2143317043 - 2143317043;
                                                                var91 = Integer.rotateRight(-1241795281 ^ var3, 9) - 232296428;
                                                                var4 = 961194921 * -1006719569 + -1795435891 ^ var3 ^ 309838821 ^ 309838821;
                                                                var5--;
                                                            } else {
                                                                var91 = (int)(-1588634345236213187L ^ var3 ^ -1187418852127113671L);
                                                                var4 = -1578541658 * -1006719569 + -1795435891 ^ var3;
                                                                var5 += 2;
                                                            }
                                                        }
                                                    } else {
                                                        var91 = (Integer.rotateLeft(-135180172 ^ var3, 17) - 177626439) * -135180171;
                                                        var91 = (int)(4561597214003703233L ^ var3 ^ -1905560820559522995L);
                                                        var4 = (1832044569 * -1006719569 + -1795435891 ^ var3) + -204057697 - -204057697;
                                                    }
                                                } else {
                                                    var91 = (Integer.rotateLeft(-1220322544 ^ var3, 9) + 897951275) * -1220322543;
                                                    var4 = Integer.reverse(Integer.reverse(-1160364341 * -1006719569 + -1795435891 ^ var3));
                                                    var91 = (Integer.rotateLeft(1029020829 ^ var3, 10) - 1908119102) * 1029020829;
                                                    var91 = (int)(-6981210973344945L ^ var3 ^ -7480334832602951137L);

                                                    try {
                                                        var5 -= 2;
                                                        if ((-5054878367492597923L ^ var3 | 1L) == 0L) {
                                                            throw new NoSuchElementException();
                                                        }

                                                        var4 = 1832044569 * -1006719569 + -1795435891 ^ var3;
                                                    } catch (NoSuchElementException var7) {
                                                        var4 = Integer.reverse(Integer.reverse(1832044569 * -1006719569 + -1795435891 ^ var3));
                                                    }

                                                    var5 -= 3;
                                                }
                                            } else {
                                                var91 = (Integer.rotateLeft(-1906983632 ^ var3, 4) + 1086294027) * -1906983631;
                                                if (!mc.field_1724.method_5869()) {
                                                    var4 = 1166314660 * -1006719569 + -1795435891 ^ var3 ^ -881191239 ^ -881191239;
                                                    var5 -= 4;
                                                } else {
                                                    try {
                                                        var5 += 4;
                                                        if ((-8124116269018418651L ^ var3 | 1L) == 0L) {
                                                            throw new IllegalStateException();
                                                        }

                                                        var4 = Integer.reverse(Integer.reverse(-1578541658 * -1006719569 + -1795435891 ^ var3));
                                                    } catch (IllegalStateException var17) {
                                                        var4 = (-1578541658 * -1006719569 + -1795435891 ^ var3) + 1354824280 - 1354824280;
                                                    }

                                                    var5 -= 5;
                                                }
                                            }
                                        } else {
                                            var91 = Integer.rotateLeft(1829299177 ^ var3, 16) + 946944114;
                                            var91 = (int)(-5784225197807310001L ^ var3 ^ 7410817335297634981L);
                                            if (this.id_7161.Cls_363((long)this.id_8155.id_0175())) {
                                                try {
                                                    var5 -= 3;
                                                    if ((-7328281006390624875L ^ var3 | 1L) == 0L) {
                                                        throw new UnsupportedOperationException();
                                                    }

                                                    var4 = (586360007 * -1006719569 + -1795435891 ^ var3) + -959315709 - -959315709;
                                                } catch (UnsupportedOperationException var18) {
                                                    var4 = 586360007 * -1006719569 + -1795435891 ^ var3;
                                                }

                                                var5 += 5;
                                            } else {
                                                var4 = Integer.reverse(Integer.reverse(338705036 * -1006719569 + -1795435891 ^ var3));
                                                var91 = (Integer.rotateLeft(1530893300 ^ var3, 14) - 286296519) * 1530893301;
                                                var4 = -470168026 * -1006719569 + -1795435891 ^ var3;
                                                var5++;
                                            }
                                        }
                                    } else {
                                        var91 = Integer.rotateLeft(284290693 ^ var3, 5) - 296321366;
                                        var91 = (int)(-3295719342618645681L ^ var3 ^ 8935285809162488151L);
                                        var4 = (int)(1832044569 * -1006719569 + -1795435891 ^ var3 ^ 8350412082648207753L ^ 8350412082648207753L);
                                        var91 = (Integer.rotateRight(1572545202 ^ var3, 14) + 1577505481) * 1572545203;
                                        var5--;
                                    }
                                } else {
                                    var91 = Integer.rotateLeft(606360588 ^ var3, 7) - 1690553519;
                                    if (!mc.field_1724.method_6128()) {
                                        var4 = Integer.reverse(Integer.reverse(891686899 * -1006719569 + -1795435891 ^ var3));
                                        var91 = (Integer.rotateRight(1241625022 ^ var3, 12) - -91085507) * 1241625023;
                                        var4 = -1545261406 * -1006719569 + -1795435891 ^ var3 ^ -1907966463 ^ -1907966463;
                                        var5++;
                                    } else {
                                        try {
                                            var5 += 4;
                                            if ((4763081064328378813L ^ var3 | 1L) == 0L) {
                                                throw new NoSuchElementException();
                                            }

                                            var4 = 1242705083 * -1006719569 + -1795435891 ^ var3;
                                        } catch (NoSuchElementException var21) {
                                            var4 = 1242705083 * -1006719569 + -1795435891 ^ var3 ^ -309048086 ^ -309048086;
                                        }
                                    }
                                }
                            } else {
                                var91 = (Integer.rotateRight(1596686071 ^ var3, 14) - -1969094876) * 1596686071;
                                if (!mc.field_1724.method_24828()) {
                                    var91 = (int)(3101475891497707211L ^ var3 ^ -5568422888585692220L);
                                    var4 = Integer.reverse(Integer.reverse(-961575905 * -1006719569 + -1795435891 ^ var3));
                                    var91 = (int)(-5207776605747024238L ^ var3 ^ 8717012865221051045L);
                                    var4 = (-1517585699 * -1006719569 + -1795435891 ^ var3) + 76350513 - 76350513;
                                    var5 += 4;
                                } else {
                                    var4 = Integer.reverse(Integer.reverse(-344541197 * -1006719569 + -1795435891 ^ var3));
                                    var5 -= 3;
                                }
                            }
                        } else {
                            var91 = (Integer.rotateRight(-347328801 ^ var3, 16) - -2104013764) * -347328801;
                            var4 = (-243002804 * -1006719569 + -1795435891 ^ var3) + 1594720190 - 1594720190;
                            var91 = Integer.rotateLeft(-485798396 ^ var3, 15) - -2101603913;
                            var4 = (1832044569 * -1006719569 + -1795435891 ^ var3) + 228462231 - 228462231;
                            var91 = Integer.rotateRight(-728623477 ^ var3, 13) + -1039246832;
                            var5++;
                        }
                    } else {
                        var91 = Integer.rotateLeft(-607106419 ^ var3, 14) - -1567185330;
                        var91 = (int)(1829275843899485007L ^ var3 ^ 3751642638059151124L);
                        this.id_0915 = false;
                        this.Cls_719 = false;
                        var2 = false;

                        try {
                            var5++;
                            if ((678193199251067089L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = -846877777 * -1006719569 + -1795435891 ^ var3;
                        } catch (IllegalStateException var13) {
                            var4 = Integer.reverse(Integer.reverse(-846877777 * -1006719569 + -1795435891 ^ var3));
                        }
                    }
                } else {
                    var91 = Integer.rotateRight(1843537031 ^ var3, 16) - 1388317588;
                    var4 = 1234563642 * -1006719569 + -1795435891 ^ var3;
                    var91 = (Integer.rotateLeft(-1281735012 ^ var3, 9) - -1005835233) * -1281735011;
                    var4 = (int)(1832044569 * -1006719569 + -1795435891 ^ var3 ^ 7053432094548539376L ^ 7053432094548539376L);
                    var5 -= 3;
                }
            } else {
                int var181 = Integer.rotateLeft(-987810592 ^ var3, 11) + -484112805;
                if (!mc.field_1724.method_5799()) {
                    var4 = (int)(56459692 * -1006719569 + -1795435891 ^ var3 ^ -7473758314482535646L ^ -7473758314482535646L);
                    var181 = Integer.rotateLeft(-1985989984 ^ var3, 4) + -1362902885;
                    var4 = 1832370805 * -1006719569 + -1795435891 ^ var3;
                    var5--;
                } else {
                    var4 = Integer.reverse(Integer.reverse(-1578541658 * -1006719569 + -1795435891 ^ var3));
                    var181 = (Integer.rotateLeft(-1874344164 ^ var3, 5) - 2098117535) * -1874344163;
                    var5 += 4;
                }
            }
        }
    }

    private void id_11032(boolean var1) {
        int var4 = 0;
        int var2 = 1414160332;
        var2 = Integer.rotateLeft(var2 * 74421487, 20) ^ -1748979351;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateLeft((var1 ? 1 : 0) ^ var2, 24);
        int var3 = -1662864987 + var2;

        while (true) {
            switch (var3 - var2) {
                case -1662864987:
                    int var86 = Integer.rotateLeft(1698180289 ^ var2, 15) + 1177225882;
                    var86 = (int)(-6374138303077881009L ^ var2 ^ -538036007011294524L);
                    if (this.id_2692 != Cls_228.id_4674) {
                        try {
                            var4--;
                            if ((-1599993119605793797L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = Integer.reverse(Integer.reverse(-1662864986 + var2));
                        } catch (UnsupportedOperationException var13) {
                            var3 = -1662864986 + var2 ^ 401257521 ^ 401257521;
                        }

                        var4 -= 5;
                    } else {
                        var3 = Integer.reverse(Integer.reverse(-1662864984 + var2));
                        var86 = (Integer.rotateLeft(200615697 ^ var2, 4) + 1997363786) * 200615697;
                        var86 = (int)(-3943032125999748273L ^ var2 ^ -1213575951116910754L);
                        var4 -= 4;
                    }
                    break;
                case -1662864986:
                    int var84 = (Integer.rotateLeft(-1803826383 ^ var2, 5) + -10798550) * -1803826383;
                    var84 = (int)(6253640660462922575L ^ var2 ^ 3992585218123432003L);
                    return;
                case -1662864985:
                    int var83 = Integer.rotateRight(1407120610 ^ var2, 13) + 744310425;
                    if (!mc.field_1724.method_24828()) {
                        try {
                            var3 = Integer.reverse(Integer.reverse(-1662864983 + var2));
                        } catch (IllegalArgumentException var12) {
                            var3 = Integer.reverse(Integer.reverse(-1662864983 + var2));
                        }
                    } else {
                        try {
                            var4 += 2;
                            if ((886301392255202847L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = (int)(-1662864986 + var2 ^ -4292049798118509327L ^ -4292049798118509327L);
                        } catch (UnsupportedOperationException var11) {
                            var3 = -1662864986 + var2;
                        }
                    }
                    break;
                case -1662864984:
                    int var82 = Integer.rotateRight(86983503 ^ var2, 3) - -1525234228;
                    if (mc.field_1724 != null) {
                        try {
                            var4 += 4;
                            if ((-4440113242811660833L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = -1662864985 + var2 + 1143165702 - 1143165702;
                        } catch (ArithmeticException var15) {
                            var3 = (int)(-1662864985 + var2 ^ 825023898703426349L ^ 825023898703426349L);
                        }

                        var4++;
                    } else {
                        try {
                            if ((-2463243962565165471L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = -1662864986 + var2 ^ -1046446617 ^ -1046446617;
                        } catch (NoSuchElementException var14) {
                            var3 = -1662864986 + var2;
                        }

                        var4 += 3;
                    }
                    break;
                case -1662864983:
                    int var81 = (Integer.rotateLeft(1009978744 ^ var2, 10) + 1317814467) * 1009978745;
                    this.id_2795 = (boolean)var1;
                    mc.field_1690.field_1903.method_23481(false);
                    this.id_2692 = Cls_228.id_4675;
                    return;
                case -1662864982:
                    int var77 = Integer.rotateLeft(176438505 ^ var2, 4) + 1247870834;
                    var77 = (int)(-4019864177482601649L ^ var2 ^ -2821361018088178244L);
                    var3 = 54500082 + var2;
                    var77 = Integer.rotateLeft(-856990751 ^ var2, 12) + -723665030;
                    var77 = (int)(1034127915368115023L ^ var2 ^ 1641706212636078434L);

                    try {
                        var4 -= 5;
                        if ((-8317987635370896335L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = (int)(-1662864987 + var2 ^ 2554710540563827023L ^ 2554710540563827023L);
                    } catch (IllegalArgumentException var10) {
                        var3 = -1662864987 + var2 ^ -1713392731 ^ -1713392731;
                    }
                    break;
                case -1662864981:
                    int var75 = Integer.rotateRight(896116803 ^ var2, 9) + 2083061592;
                    var3 = -363039229 + var2;
                    var75 = (Integer.rotateLeft(-1607431692 ^ var2, 7) - 1782469575) * -1607431691;

                    try {
                        var4 += 4;
                        if ((-4135044385403381375L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = Integer.reverse(Integer.reverse(-1662864987 + var2));
                    } catch (ArithmeticException var9) {
                        var3 = (int)(-1662864987 + var2 ^ -1282760106367982113L ^ -1282760106367982113L);
                    }

                    var4 -= 4;
                    break;
                case -1662864980:
                    int var71 = (Integer.rotateLeft(390744789 ^ var2, 5) - -698568954) * 390744789;
                    var71 = (int)(-3028419063654847665L ^ var2 ^ 3792175034705380896L);
                    var3 = (int)(448555310 + var2 ^ 2637291290841968309L ^ 2637291290841968309L);
                    var71 = (Integer.rotateLeft(1376058076 ^ var2, 13) - -218628129) * 1376058077;
                    var3 = (int)(1017210084 + var2 ^ 5347559925945818204L ^ 5347559925945818204L);
                    var71 = Integer.rotateRight(566049506 ^ var2, 7) + 440909977;
                    var3 = -1662864987 + var2 ^ 1720888956 ^ 1720888956;
                    var4 -= 2;
                    break;
                case -1662864979:
                    int var67 = Integer.rotateRight(430464139 ^ var2, 6) + 532730896;
                    var3 = -332452558 + var2 + -62573589 - -62573589;
                    var67 = Integer.rotateLeft(1568477129 ^ var2, 14) + 1451395218;
                    var67 = (int)(-6931143231487546545L ^ var2 ^ -4712872861583764914L);
                    var3 = (int)(-578389041 + var2 ^ 1187804956042197189L ^ 1187804956042197189L);
                    var67 = Integer.rotateLeft(-1960078488 ^ var2, 4) + -559646509;
                    var3 = (int)(-1662864987 + var2 ^ -5824624758245580990L ^ -5824624758245580990L);
                    var4 += 2;
                    break;
                case -1662864978:
                    int var64 = Integer.rotateLeft(-1820234943 ^ var2, 5) + -519463910;
                    var64 = (int)(5851237477919288143L ^ var2 ^ 8613278435805564854L);
                    var3 = -1911858991 + var2 ^ 702962917 ^ 702962917;
                    var64 = (Integer.rotateRight(-2024070534 ^ var2, 3) + 1751567361) * -2024070533;

                    try {
                        var4 += 5;
                        if ((3533386922699510695L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = Integer.reverse(Integer.reverse(-1662864987 + var2));
                    } catch (ArithmeticException var8) {
                        var3 = -1662864987 + var2 ^ 1337285847 ^ 1337285847;
                    }

                    var4 += 3;
                    break;
                case -1662864977:
                    int var61 = Integer.rotateRight(-1463906101 ^ var2, 8) + 1936795600;
                    var61 = (int)(1834750536155223071L ^ var2 ^ 5960585890007457597L);
                    var3 = 267821800 + var2;
                    var61 = (int)(-4330617348512659965L ^ var2 ^ -2189194482889512420L);
                    var3 = (int)(-1662864987 + var2 ^ -6465548416439356028L ^ -6465548416439356028L);
                    break;
                case -1662864976:
                    int var58 = (Integer.rotateRight(-1311639822 ^ var2, 9) + -1932884343) * -1311639821;
                    var3 = Integer.reverse(Integer.reverse(1433245377 + var2));
                    var58 = Integer.rotateLeft(722902413 ^ var2, 8) - 1008382798;
                    var58 = (int)(-1611105935016268977L ^ var2 ^ -7345226843781824871L);
                    var3 = Integer.reverse(Integer.reverse(-1662864987 + var2));
                    break;
                case -1662864975:
                    int var54 = (Integer.rotateLeft(1438279696 ^ var2, 13) + 1710242091) * 1438279697;
                    var3 = -1715680605 + var2 + -398719484 - -398719484;
                    var54 = (Integer.rotateLeft(783502680 ^ var2, 8) + -1407976221) * 783502681;
                    var3 = Integer.reverse(Integer.reverse(1223924193 + var2));
                    var54 = (Integer.rotateLeft(348542813 ^ var2, 5) - -2006830210) * 348542813;
                    var54 = (int)(-2993493660914095281L ^ var2 ^ 1130547654929416504L);
                    var3 = -1662864987 + var2 ^ -446855017 ^ -446855017;
                    break;
                case -1662864974:
                    int var50 = Integer.rotateLeft(-1371366592 ^ var2, 8) + 510553083;
                    var3 = -48086356 + var2 + 489516156 - 489516156;
                    var50 = (Integer.rotateLeft(531514769 ^ var2, 6) + -629666870) * 531514769;
                    var50 = (int)(-2513875367344411825L ^ var2 ^ 3037822097120827368L);
                    var3 = (int)(1247878983 + var2 ^ 7926985570888656530L ^ 7926985570888656530L);
                    var50 = Integer.rotateRight(1427407874 ^ var2, 13) + 1373215609;
                    var3 = -1662864987 + var2 ^ 784306716 ^ 784306716;
                    break;
                case -1662864973:
                    int var47 = (Integer.rotateLeft(-1629549420 ^ var2, 6) - 1096820007) * -1629549419;
                    var3 = 491325242 + var2;
                    var47 = (Integer.rotateLeft(1834875581 ^ var2, 16) - 1119812638) * 1834875581;
                    var47 = (int)(-5769299688237503665L ^ var2 ^ 6084507245037023759L);

                    try {
                        var4 -= 4;
                        var3 = (int)(-1662864987 + var2 ^ -3150420522360993521L ^ -3150420522360993521L);
                    } catch (IllegalArgumentException var7) {
                        var3 = -1662864987 + var2;
                    }

                    var4--;
                    break;
                case -1662864972:
                    int var45 = (Integer.rotateRight(1788549466 ^ var2, 16) + -316296927) * 1788549467;
                    var3 = Integer.reverse(Integer.reverse(372329375 + var2));
                    var45 = (Integer.rotateRight(505767286 ^ var2, 6) - -1427838843) * 505767287;

                    try {
                        var4++;
                        if ((4184822159644578143L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = -1662864987 + var2 + -1456592087 - -1456592087;
                    } catch (IllegalArgumentException var6) {
                        var3 = (int)(-1662864987 + var2 ^ -9182813970352519351L ^ -9182813970352519351L);
                    }

                    var4 -= 2;
                    break;
                case -1662864971:
                    int var42 = Integer.rotateLeft(2053878240 ^ var2, 18) + -681039525;
                    var3 = 422286727 + var2;
                    var42 = (Integer.rotateLeft(-704538763 ^ var2, 13) - -292620698) * -704538763;
                    var42 = (int)(1491598883658459983L ^ var2 ^ -8079313583043148617L);

                    try {
                        var4 -= 5;
                        if ((-828533911124454321L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = -1662864987 + var2;
                    } catch (NoSuchElementException var5) {
                        var3 = Integer.reverse(Integer.reverse(-1662864987 + var2));
                    }

                    var4 -= 4;
                    break;
                case -1662864970:
                    int var40 = (Integer.rotateRight(-1414744749 ^ var2, 8) + -834169784) * -1414744749;
                    var3 = -1769052307 + var2 ^ 979352933 ^ 979352933;
                    var40 = Integer.rotateRight(1849251051 ^ var2, 16) + 1565452208;
                    var3 = -1662864987 + var2 ^ 463615315 ^ 463615315;
                    var4 += 2;
                    break;
                case -1662864969:
                    int var37 = Integer.rotateRight(-571560945 ^ var2, 14) - -465275636;
                    var3 = -1662864987 + var2 + 1399931097 - 1399931097;
                    var37 = (Integer.rotateLeft(-875408807 ^ var2, 12) + -1294624766) * -875408807;
                    var37 = (int)(675817451200768847L ^ var2 ^ 412223514363936528L);
                    var4 += 5;
                    break;
                default:
                    int var10000 = Integer.rotateLeft(962926409 ^ var2, 10) + -140807918;
                    var10000 = (int)(-299566941661238449L ^ var2 ^ -8099579781366392194L);
                    var3 = (int)(-1662864987 + var2 ^ 4922635243604016580L ^ 4922635243604016580L);
            }
        }
    }

    private void id_8968() {
        int var2 = -1677800268;
        var2 = Integer.rotateLeft(var2 * -910065319, 14) ^ 1668160461;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -1550563154;
        if ((var3 ^ var2) != -1550563154) {
            int var10000 = (946504730 ^ var2) + -1035075132;
        }

        boolean var1 = id_9495(mc.field_1724.method_6118(class_1304.field_6174), class_1802.field_8833);
        if (!var1) {
            this.id_11023 = false;
        } else if (mc.field_1724.method_24828() || mc.field_1724.method_5799() || mc.field_1724.method_5869() || mc.field_1724.method_5771()) {
            this.id_11023 = false;
        } else if (this.id_11019.id_0179() && !mc.field_1724.method_6128() && !(mc.field_1724.field_6017 <= 0.0F)) {
            id_7673(this, this.id_1535.id_0179() && !this.id_11023);
            this.id_11023 = true;
        }
    }

    private boolean id_11028() {
        boolean var1 = false;
        int var4 = 0;
        int var2 = -484460740;
        var2 = Integer.rotateLeft(var2 * -739332811, 24) ^ 106337400;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 25);
        int var3 = 2052163713 * -577898461 + -704500901 ^ var2;

        while (true) {
            var4 = ((var3 ^ var2) - -704500901) * 1950775179;
            if (var4 == 663037857) {
                int var10000 = (Integer.rotateRight(-1096519554 ^ var2, 10) - 440876669) * -1096519553;
                if (!mc.field_1724.method_24828()) {
                    var10000 = (int)(7446552258499865428L ^ var2 ^ 1357411130331325311L);
                    var3 = -1681648276 * -577898461 + -704500901 ^ var2 ^ -372217384 ^ -372217384;
                    var10000 = (int)(7770790204896686521L ^ var2 ^ 3781608978859260543L);
                    var3 = (-238886930 * -577898461 + -704500901 ^ var2) + -1229926814 - -1229926814;
                    var4 -= 3;
                } else {
                    try {
                        var4 -= 3;
                        if ((-1182901347988483231L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = -105938858 * -577898461 + -704500901 ^ var2 ^ -1307274316 ^ -1307274316;
                    } catch (NoSuchElementException var15) {
                        var3 = -105938858 * -577898461 + -704500901 ^ var2 ^ -152304633 ^ -152304633;
                    }

                    var4--;
                }
            } else if (var4 != -1492047149) {
                int var79 = Integer.rotateLeft(1944571941 ^ var2, 17) - 225432502;
                var79 = (int)(-5668485913763321009L ^ var2 ^ 90216141006884731L);
                if (var4 != 713033247) {
                    if (var4 != -2101393581) {
                        if (var4 != -5292458) {
                            if (var4 != -606024155) {
                                if (var4 != -469960331) {
                                    if (var4 != 739228618) {
                                        if (var4 == -1986223151) {
                                            return var1;
                                        }

                                        if (var4 != 292315280) {
                                            if (var4 != -105938858) {
                                                if (var4 != 1038007152) {
                                                    if (var4 != -386557538) {
                                                        if (var4 != 1922099824) {
                                                            if (var4 != -238886930) {
                                                                if (var4 != 192881395) {
                                                                    if (var4 != 38532704) {
                                                                        var79 = Integer.rotateRight(-1745476570 ^ var2, 5) - 1798045653;
                                                                        if (var4 != -1410016000) {
                                                                            if (var4 != -1231550517) {
                                                                                if (var4 != 1809846775) {
                                                                                    if (var4 != -510917734) {
                                                                                        if (var4 != 1725146442) {
                                                                                            if (var4 != 1108807795) {
                                                                                                if (var4 != 1830857966) {
                                                                                                    if (var4 != 575311240) {
                                                                                                        if (var4 != -1090561183) {
                                                                                                            if (var4 != 1478470033) {
                                                                                                                if (var4 != 797825183) {
                                                                                                                    if (var4 != 90531812) {
                                                                                                                        if (var4 != 938922108) {
                                                                                                                            if (var4 != 1952269668) {
                                                                                                                                if (var4 != 2052163713) {
                                                                                                                                    var79 = (
                                                                                                                                            Integer.rotateLeft(
                                                                                                                                                    1163760660
                                                                                                                                                        ^ var2,
                                                                                                                                                    11
                                                                                                                                                )
                                                                                                                                                - 1790086567
                                                                                                                                        )
                                                                                                                                        * 1163760661;
                                                                                                                                    var79 = (
                                                                                                                                            Integer.rotateLeft(
                                                                                                                                                    1274462513
                                                                                                                                                        ^ var2,
                                                                                                                                                    12
                                                                                                                                                )
                                                                                                                                                + 926876714
                                                                                                                                        )
                                                                                                                                        * 1274462513;
                                                                                                                                    var79 = (int)(
                                                                                                                                        -8555591294098543793L
                                                                                                                                            ^ var2
                                                                                                                                            ^ 2551433337364856665L
                                                                                                                                    );
                                                                                                                                    var3 = (
                                                                                                                                            2052163713
                                                                                                                                                        * -577898461
                                                                                                                                                    + -704500901
                                                                                                                                                ^ var2
                                                                                                                                        )
                                                                                                                                        + -1420288880
                                                                                                                                        - -1420288880;
                                                                                                                                } else {
                                                                                                                                    var79 = Integer.rotateLeft(
                                                                                                                                            -2059541815 ^ var2,
                                                                                                                                            3
                                                                                                                                        )
                                                                                                                                        + 651957650;
                                                                                                                                    var79 = (int)(
                                                                                                                                        5156424709886503759L
                                                                                                                                            ^ var2
                                                                                                                                            ^ 7248687748712309455L
                                                                                                                                    );
                                                                                                                                    if (this.id_2692 != Cls_228.id_4674) {
                                                                                                                                        var3 = (
                                                                                                                                                1038007152
                                                                                                                                                            * -577898461
                                                                                                                                                        + -704500901
                                                                                                                                                    ^ var2
                                                                                                                                            )
                                                                                                                                            + 1818264636
                                                                                                                                            - 1818264636;
                                                                                                                                    } else {
                                                                                                                                        try {
                                                                                                                                            var4 -= 2;
                                                                                                                                            if ((
                                                                                                                                                    -8612426336905529689L
                                                                                                                                                            ^ var2
                                                                                                                                                        | 1L
                                                                                                                                                )
                                                                                                                                                == 0L) {
                                                                                                                                                throw new IllegalArgumentException();
                                                                                                                                            }

                                                                                                                                            var3 = 713033247
                                                                                                                                                        * -577898461
                                                                                                                                                    + -704500901
                                                                                                                                                ^ var2
                                                                                                                                                ^ 991200348
                                                                                                                                                ^ 991200348;
                                                                                                                                        } catch (IllegalArgumentException var20) {
                                                                                                                                            var3 = (int)(
                                                                                                                                                713033247
                                                                                                                                                                * -577898461
                                                                                                                                                            + -704500901
                                                                                                                                                        ^ var2
                                                                                                                                                    ^ 8146253062053514454L
                                                                                                                                                    ^ 8146253062053514454L
                                                                                                                                            );
                                                                                                                                        }

                                                                                                                                        var4 -= 3;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                var79 = (
                                                                                                                                        Integer.rotateRight(
                                                                                                                                                -606350894
                                                                                                                                                    ^ var2,
                                                                                                                                                14
                                                                                                                                            )
                                                                                                                                            + -1543764055
                                                                                                                                    )
                                                                                                                                    * -606350893;
                                                                                                                                var3 = (int)(
                                                                                                                                    91048327 * -577898461
                                                                                                                                                + -704500901
                                                                                                                                            ^ var2
                                                                                                                                        ^ -4194349716705476181L
                                                                                                                                        ^ -4194349716705476181L
                                                                                                                                );
                                                                                                                                var79 = (
                                                                                                                                        Integer.rotateRight(
                                                                                                                                                -923106345
                                                                                                                                                    ^ var2,
                                                                                                                                                12
                                                                                                                                            )
                                                                                                                                            - 1521718852
                                                                                                                                    )
                                                                                                                                    * -923106345;

                                                                                                                                try {
                                                                                                                                    var4 += 5;
                                                                                                                                    var3 = (int)(
                                                                                                                                        2052163713 * -577898461
                                                                                                                                                    + -704500901
                                                                                                                                                ^ var2
                                                                                                                                            ^ 7519332596847008865L
                                                                                                                                            ^ 7519332596847008865L
                                                                                                                                    );
                                                                                                                                } catch (IllegalStateException var11) {
                                                                                                                                    var3 = Integer.reverse(
                                                                                                                                        Integer.reverse(
                                                                                                                                            2052163713
                                                                                                                                                        * -577898461
                                                                                                                                                    + -704500901
                                                                                                                                                ^ var2
                                                                                                                                        )
                                                                                                                                    );
                                                                                                                                }

                                                                                                                                var4 += 3;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            var79 = (
                                                                                                                                    Integer.rotateRight(
                                                                                                                                            -1282179594 ^ var2,
                                                                                                                                            9
                                                                                                                                        )
                                                                                                                                        - -1019617275
                                                                                                                                )
                                                                                                                                * -1282179593;
                                                                                                                            var3 = 1425655878 * -577898461
                                                                                                                                    + -704500901
                                                                                                                                ^ var2
                                                                                                                                ^ -1177224758
                                                                                                                                ^ -1177224758;
                                                                                                                            var79 = (
                                                                                                                                    Integer.rotateLeft(
                                                                                                                                            176293936 ^ var2, 4
                                                                                                                                        )
                                                                                                                                        + 1243389195
                                                                                                                                )
                                                                                                                                * 176293937;

                                                                                                                            try {
                                                                                                                                if ((
                                                                                                                                        2522218227695769641L
                                                                                                                                                ^ var2
                                                                                                                                            | 1L
                                                                                                                                    )
                                                                                                                                    == 0L) {
                                                                                                                                    throw new ArithmeticException();
                                                                                                                                }

                                                                                                                                var3 = 2052163713 * -577898461
                                                                                                                                        + -704500901
                                                                                                                                    ^ var2;
                                                                                                                            } catch (ArithmeticException var9) {
                                                                                                                                var3 = (int)(
                                                                                                                                    2052163713 * -577898461
                                                                                                                                                + -704500901
                                                                                                                                            ^ var2
                                                                                                                                        ^ -1082035210048987476L
                                                                                                                                        ^ -1082035210048987476L
                                                                                                                                );
                                                                                                                            }

                                                                                                                            var4 -= 5;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        var79 = Integer.rotateRight(
                                                                                                                                -1100345201 ^ var2, 10
                                                                                                                            )
                                                                                                                            - 322281612;

                                                                                                                        try {
                                                                                                                            var4 -= 2;
                                                                                                                            if ((
                                                                                                                                    5056053851307519671L ^ var2
                                                                                                                                        | 1L
                                                                                                                                )
                                                                                                                                == 0L) {
                                                                                                                                throw new ArithmeticException();
                                                                                                                            }

                                                                                                                            var3 = 2052163713 * -577898461
                                                                                                                                    + -704500901
                                                                                                                                ^ var2
                                                                                                                                ^ 476728334
                                                                                                                                ^ 476728334;
                                                                                                                        } catch (ArithmeticException var10) {
                                                                                                                            var3 = 2052163713 * -577898461
                                                                                                                                    + -704500901
                                                                                                                                ^ var2;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    var79 = Integer.rotateRight(
                                                                                                                            657462854 ^ var2, 7
                                                                                                                        )
                                                                                                                        - -1020243531;
                                                                                                                    var3 = (
                                                                                                                            -824494995 * -577898461
                                                                                                                                    + -704500901
                                                                                                                                ^ var2
                                                                                                                        )
                                                                                                                        + 1518728059
                                                                                                                        - 1518728059;
                                                                                                                    var79 = (
                                                                                                                            Integer.rotateLeft(
                                                                                                                                    -1611475308 ^ var2, 6
                                                                                                                                )
                                                                                                                                - 1657117479
                                                                                                                        )
                                                                                                                        * -1611475307;
                                                                                                                    var3 = 2052163713 * -577898461 + -704500901
                                                                                                                        ^ var2
                                                                                                                        ^ -234440858
                                                                                                                        ^ -234440858;
                                                                                                                    var79 = (
                                                                                                                            Integer.rotateRight(
                                                                                                                                    29428882 ^ var2, 3
                                                                                                                                )
                                                                                                                                + 985539817
                                                                                                                        )
                                                                                                                        * 29428883;
                                                                                                                }
                                                                                                            } else {
                                                                                                                var79 = (
                                                                                                                        Integer.rotateRight(
                                                                                                                                -377345734 ^ var2, 16
                                                                                                                            )
                                                                                                                            + 1260428609
                                                                                                                    )
                                                                                                                    * -377345733;

                                                                                                                try {
                                                                                                                    var4--;
                                                                                                                    if ((5070349703486493237L ^ var2 | 1L)
                                                                                                                        == 0L) {
                                                                                                                        throw new ArithmeticException();
                                                                                                                    }

                                                                                                                    var3 = (
                                                                                                                            2052163713 * -577898461
                                                                                                                                    + -704500901
                                                                                                                                ^ var2
                                                                                                                        )
                                                                                                                        + -2111802696
                                                                                                                        - -2111802696;
                                                                                                                } catch (ArithmeticException var6) {
                                                                                                                    var3 = (
                                                                                                                            2052163713 * -577898461
                                                                                                                                    + -704500901
                                                                                                                                ^ var2
                                                                                                                        )
                                                                                                                        + -463934409
                                                                                                                        - -463934409;
                                                                                                                }

                                                                                                                var4++;
                                                                                                            }
                                                                                                        } else {
                                                                                                            var79 = (
                                                                                                                    Integer.rotateLeft(1101520401 ^ var2, 11)
                                                                                                                        + -139361462
                                                                                                                )
                                                                                                                * 1101520401;
                                                                                                            var79 = (int)(
                                                                                                                -9001164945280930993L
                                                                                                                    ^ var2
                                                                                                                    ^ 2101073374627802107L
                                                                                                            );
                                                                                                            var3 = Integer.reverse(
                                                                                                                Integer.reverse(
                                                                                                                    -405321590 * -577898461 + -704500901 ^ var2
                                                                                                                )
                                                                                                            );
                                                                                                            var79 = Integer.rotateRight(-515532342 ^ var2, 15)
                                                                                                                + 1271611057;
                                                                                                            var3 = 2052163713 * -577898461 + -704500901 ^ var2;
                                                                                                            var4 -= 4;
                                                                                                        }
                                                                                                    } else {
                                                                                                        var79 = Integer.rotateLeft(-292164060 ^ var2, 16)
                                                                                                            - -393906793;
                                                                                                        this.id_11025();
                                                                                                        this.id_2692 = Cls_228.id_4674;
                                                                                                        var1 = true;

                                                                                                        try {
                                                                                                            var4 -= 5;
                                                                                                            var3 = -1986223151 * -577898461 + -704500901 ^ var2;
                                                                                                        } catch (IllegalStateException var24) {
                                                                                                            var3 = (int)(
                                                                                                                -1986223151 * -577898461 + -704500901 ^ var2
                                                                                                                    ^ 8210290605661040015L
                                                                                                                    ^ 8210290605661040015L
                                                                                                            );
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    var79 = Integer.rotateLeft(-1816388156 ^ var2, 5)
                                                                                                        - -400213513;
                                                                                                    if (!mc.field_1724.method_5771()) {
                                                                                                        var3 = (int)(
                                                                                                            -1492047149 * -577898461 + -704500901 ^ var2
                                                                                                                ^ 5121552197314654284L
                                                                                                                ^ 5121552197314654284L
                                                                                                        );
                                                                                                        var79 = (
                                                                                                                Integer.rotateRight(710623515 ^ var2, 8)
                                                                                                                    + 627736960
                                                                                                            )
                                                                                                            * 710623515;
                                                                                                        var4--;
                                                                                                    } else {
                                                                                                        var3 = Integer.reverse(
                                                                                                            Integer.reverse(
                                                                                                                -105938858 * -577898461 + -704500901 ^ var2
                                                                                                            )
                                                                                                        );
                                                                                                        var4 -= 4;
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                var79 = (
                                                                                                        Integer.rotateLeft(-1159864899 ^ var2, 10)
                                                                                                            - -1522829026
                                                                                                    )
                                                                                                    * -1159864899;
                                                                                                var79 = (int)(
                                                                                                    8678282001227508559L ^ var2 ^ 1905166790837230863L
                                                                                                );

                                                                                                try {
                                                                                                    var4 -= 5;
                                                                                                    if ((6720384764158989199L ^ var2 | 1L) == 0L) {
                                                                                                        throw new IllegalArgumentException();
                                                                                                    }

                                                                                                    var3 = 2052163713 * -577898461 + -704500901 ^ var2;
                                                                                                } catch (IllegalArgumentException var5) {
                                                                                                    var3 = 2052163713 * -577898461 + -704500901
                                                                                                        ^ var2
                                                                                                        ^ 1541140183
                                                                                                        ^ 1541140183;
                                                                                                }

                                                                                                var4--;
                                                                                            }
                                                                                        } else {
                                                                                            var79 = (Integer.rotateLeft(-232438663 ^ var2, 17) + 1457580514)
                                                                                                * -232438663;
                                                                                            var79 = (int)(3501524813750790991L ^ var2 ^ 3024311298238827774L);
                                                                                            if (!mc.field_1724.method_5869()) {
                                                                                                try {
                                                                                                    var4 -= 5;
                                                                                                    var3 = (int)(
                                                                                                        1830857966 * -577898461 + -704500901 ^ var2
                                                                                                            ^ 3361761511561719998L
                                                                                                            ^ 3361761511561719998L
                                                                                                    );
                                                                                                } catch (UnsupportedOperationException var17) {
                                                                                                    var3 = 1830857966 * -577898461 + -704500901
                                                                                                        ^ var2
                                                                                                        ^ 1312725604
                                                                                                        ^ 1312725604;
                                                                                                }

                                                                                                var4 -= 5;
                                                                                            } else {
                                                                                                var3 = -105938858 * -577898461 + -704500901 ^ var2;
                                                                                                var4 -= 3;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        var79 = Integer.rotateRight(-1877539670 ^ var2, 5) + 1999056849;

                                                                                        try {
                                                                                            var3 = (int)(
                                                                                                2052163713 * -577898461 + -704500901 ^ var2
                                                                                                    ^ 7678853173843399331L
                                                                                                    ^ 7678853173843399331L
                                                                                            );
                                                                                        } catch (IllegalArgumentException var12) {
                                                                                            var3 = 2052163713 * -577898461 + -704500901 ^ var2;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    var79 = Integer.rotateRight(-620172958 ^ var2, 14) + -1972248039;
                                                                                    var3 = 1840046389 * -577898461 + -704500901 ^ var2;
                                                                                    var79 = Integer.rotateLeft(-701513623 ^ var2, 13) + -198841358;
                                                                                    var79 = (int)(1485464759826705231L ^ var2 ^ 2438843346680644843L);
                                                                                    var3 = (107066641 * -577898461 + -704500901 ^ var2)
                                                                                        + 2124889341
                                                                                        - 2124889341;
                                                                                    var79 = Integer.rotateLeft(-2096364891 ^ var2, 3) - -489557706;
                                                                                    var79 = (int)(4737413627543612239L ^ var2 ^ -6611140104520388948L);
                                                                                    var3 = 2052163713 * -577898461 + -704500901 ^ var2;
                                                                                }
                                                                            } else {
                                                                                var79 = (Integer.rotateLeft(-215533604 ^ var2, 17) - 1981637343) * -215533603;

                                                                                try {
                                                                                    var4 -= 4;
                                                                                    if ((4244384255152891653L ^ var2 | 1L) == 0L) {
                                                                                        throw new NoSuchElementException();
                                                                                    }

                                                                                    var3 = Integer.reverse(
                                                                                        Integer.reverse(2052163713 * -577898461 + -704500901 ^ var2)
                                                                                    );
                                                                                } catch (NoSuchElementException var13) {
                                                                                    var3 = Integer.reverse(
                                                                                        Integer.reverse(2052163713 * -577898461 + -704500901 ^ var2)
                                                                                    );
                                                                                }

                                                                                var4 -= 5;
                                                                            }
                                                                        } else {
                                                                            var79 = Integer.rotateRight(849912902 ^ var2, 9) - 650740661;
                                                                            var3 = 598477618 * -577898461 + -704500901 ^ var2 ^ -1219960768 ^ -1219960768;
                                                                            var79 = Integer.rotateLeft(567422112 ^ var2, 7) + 483460763;
                                                                            var3 = Integer.reverse(Integer.reverse(2052163713 * -577898461 + -704500901 ^ var2));
                                                                            var4 -= 2;
                                                                        }
                                                                    } else {
                                                                        var79 = Integer.rotateRight(-1257573210 ^ var2, 9) - -256819371;
                                                                        var3 = 1476246118 * -577898461 + -704500901 ^ var2 ^ 1518542480 ^ 1518542480;
                                                                        var79 = Integer.rotateRight(-479413589 ^ var2, 15) + -1903674896;
                                                                        var3 = 2052163713 * -577898461 + -704500901 ^ var2;
                                                                        var4 += 3;
                                                                    }
                                                                } else {
                                                                    var79 = Integer.rotateLeft(-257470136 ^ var2, 17) + 681604851;
                                                                    var3 = 1522008978 * -577898461 + -704500901 ^ var2;
                                                                    var79 = Integer.rotateRight(-1676133013 ^ var2, 6) + -347271376;

                                                                    try {
                                                                        var4 -= 2;
                                                                        if ((7779221135624174699L ^ var2 | 1L) == 0L) {
                                                                            throw new UnsupportedOperationException();
                                                                        }

                                                                        var3 = (int)(
                                                                            2052163713 * -577898461 + -704500901 ^ var2
                                                                                ^ -3835846114302530429L
                                                                                ^ -3835846114302530429L
                                                                        );
                                                                    } catch (UnsupportedOperationException var7) {
                                                                        var3 = 2052163713 * -577898461 + -704500901 ^ var2 ^ -48404569 ^ -48404569;
                                                                    }

                                                                    var4--;
                                                                }
                                                            } else {
                                                                var79 = Integer.rotateRight(-973453393 ^ var2, 11) - -39039636;
                                                                if (!id_11036(mc.field_1724)) {
                                                                    var3 = 1725146442 * -577898461 + -704500901 ^ var2 ^ -861023019 ^ -861023019;
                                                                    var79 = (Integer.rotateRight(-729738149 ^ var2, 13) + -1073801664) * -729738149;
                                                                } else {
                                                                    var3 = -105938858 * -577898461 + -704500901 ^ var2 ^ 2061432064 ^ 2061432064;
                                                                    var4 += 3;
                                                                }
                                                            }
                                                        } else {
                                                            var79 = (Integer.rotateRight(-2014438762 ^ var2, 3) - 2050152293) * -2014438761;
                                                            var3 = (2052163713 * -577898461 + -704500901 ^ var2) + 314782898 - 314782898;
                                                            var79 = (Integer.rotateRight(-961069249 ^ var2, 11) - 344868828) * -961069249;
                                                            var4++;
                                                        }
                                                    } else {
                                                        var79 = (Integer.rotateLeft(-2089603911 ^ var2, 3) + -279967326) * -2089603911;
                                                        var79 = (int)(4738211787086031695L ^ var2 ^ -542539606638645678L);
                                                        mc.field_1724.method_23669();
                                                        mc.field_1724.field_3944.method_52787(new class_2848(mc.field_1724, class_2849.field_12982));
                                                        id_8328(mc.field_1690.field_1903, true);
                                                        if (!this.id_2795) {
                                                            try {
                                                                var4 -= 2;
                                                                if ((-5019928180634106547L ^ var2 | 1L) == 0L) {
                                                                    throw new UnsupportedOperationException();
                                                                }

                                                                var3 = Integer.reverse(Integer.reverse(-2101393581 * -577898461 + -704500901 ^ var2));
                                                            } catch (UnsupportedOperationException var23) {
                                                                var3 = -2101393581 * -577898461 + -704500901 ^ var2 ^ 59907556 ^ 59907556;
                                                            }

                                                            var4++;
                                                        } else {
                                                            try {
                                                                var4 -= 2;
                                                                var3 = Integer.reverse(Integer.reverse(-5292458 * -577898461 + -704500901 ^ var2));
                                                            } catch (IllegalArgumentException var22) {
                                                                var3 = (-5292458 * -577898461 + -704500901 ^ var2) + 1624417145 - 1624417145;
                                                            }

                                                            var4 += 4;
                                                        }
                                                    }
                                                } else {
                                                    var79 = Integer.rotateLeft(-1323736796 ^ var2, 9) - 1987076759;
                                                    if (!mc.field_1724.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833)) {
                                                        try {
                                                            if ((-4676048237564580651L ^ var2 | 1L) == 0L) {
                                                                throw new ArithmeticException();
                                                            }

                                                            var3 = Integer.reverse(Integer.reverse(-105938858 * -577898461 + -704500901 ^ var2));
                                                        } catch (ArithmeticException var14) {
                                                            var3 = -105938858 * -577898461 + -704500901 ^ var2 ^ 2099552901 ^ 2099552901;
                                                        }

                                                        var4 += 3;
                                                    } else {
                                                        var3 = -176800326 * -577898461 + -704500901 ^ var2;
                                                        var79 = Integer.rotateLeft(-1433531644 ^ var2, 8) - -1416563529;
                                                        var3 = 663037857 * -577898461 + -704500901 ^ var2;
                                                        var4 += 3;
                                                    }
                                                }
                                            } else {
                                                var79 = Integer.rotateRight(2025393574 ^ var2, 18) - -1564064171;
                                                id_2667(this);
                                                this.id_2692 = Cls_228.id_4674;
                                                this.id_2795 = false;
                                                var1 = true;
                                                var3 = -740873105 * -577898461 + -704500901 ^ var2 ^ -1426918222 ^ -1426918222;
                                                var79 = (Integer.rotateRight(1017516314 ^ var2, 10) + 1551479137) * 1017516315;
                                                var3 = (-1986223151 * -577898461 + -704500901 ^ var2) + 928531035 - 928531035;
                                            }
                                        } else {
                                            var79 = (Integer.rotateRight(1804967831 ^ var2, 16) - 192672388) * 1804967831;
                                            var3 = 2052163713 * -577898461 + -704500901 ^ var2;
                                            var79 = Integer.rotateRight(-577303834 ^ var2, 14) - -643305195;
                                            var4 += 3;
                                        }
                                    } else {
                                        var79 = Integer.rotateRight(-961266837 ^ var2, 11) + 338743600;
                                        var3 = Integer.reverse(Integer.reverse(2052163713 * -577898461 + -704500901 ^ var2));
                                        var79 = Integer.rotateRight(747032482 ^ var2, 8) + 1756414937;
                                        var4--;
                                    }
                                } else {
                                    var79 = (Integer.rotateRight(446663291 ^ var2, 6) + 1034904608) * 446663291;
                                    var3 = 1157745437 * -577898461 + -704500901 ^ var2;
                                    var79 = Integer.rotateRight(-1016435346 ^ var2, 11) - -1371480179;

                                    try {
                                        var4 += 2;
                                        if ((-5026236949276819659L ^ var2 | 1L) == 0L) {
                                            throw new IllegalStateException();
                                        }

                                        var3 = (int)(2052163713 * -577898461 + -704500901 ^ var2 ^ -3454254610964923154L ^ -3454254610964923154L);
                                    } catch (IllegalStateException var8) {
                                        var3 = 2052163713 * -577898461 + -704500901 ^ var2;
                                    }
                                }
                            } else {
                                var79 = Integer.rotateRight(1104309870 ^ var2, 11) - -52887923;
                                if (!mc.field_1724.method_24828()) {
                                    var3 = -1046455842 * -577898461 + -704500901 ^ var2;
                                    var79 = (Integer.rotateRight(-1824861734 ^ var2, 5) + -662894431) * -1824861733;
                                    var3 = Integer.reverse(Integer.reverse(-238886930 * -577898461 + -704500901 ^ var2));
                                    var4 -= 2;
                                } else {
                                    try {
                                        var4 += 3;
                                        var3 = -105938858 * -577898461 + -704500901 ^ var2;
                                    } catch (IllegalStateException var16) {
                                        var3 = (int)(-105938858 * -577898461 + -704500901 ^ var2 ^ 7468325887370145756L ^ 7468325887370145756L);
                                    }

                                    var4 -= 2;
                                }
                            }
                        } else {
                            var79 = (Integer.rotateLeft(-1957749991 ^ var2, 4) + -487463102) * -1957749991;
                            var79 = (int)(5331616700768250703L ^ var2 ^ -7550140626827133398L);
                            id_10626(this);
                            this.Cls_553.id_0237();
                            var3 = (int)(-927097010 * -577898461 + -704500901 ^ var2 ^ 7202990920826347783L ^ 7202990920826347783L);
                            var79 = Integer.rotateRight(-796003033 ^ var2, 13) - 1166954228;
                            var3 = (int)(-2101393581 * -577898461 + -704500901 ^ var2 ^ 8742788038074159509L ^ 8742788038074159509L);
                            var4 -= 5;
                        }
                    } else {
                        var79 = (Integer.rotateLeft(-41608783 ^ var2, 18) + -1216627798) * -41608783;
                        var79 = (int)(4555311360700115791L ^ var2 ^ -7896917798134623298L);
                        this.id_2795 = false;
                        this.id_2692 = Cls_228.id_4676;
                        var1 = true;
                        var3 = Integer.reverse(Integer.reverse(811447626 * -577898461 + -704500901 ^ var2));
                        var79 = Integer.rotateLeft(-1309809308 ^ var2, 9) - -1876138409;
                        var3 = (int)(-1986223151 * -577898461 + -704500901 ^ var2 ^ -2193805202600280209L ^ -2193805202600280209L);
                        var4 += 2;
                    }
                } else {
                    var79 = Integer.rotateLeft(362582304 ^ var2, 5) + -1571605989;
                    var1 = false;

                    try {
                        if ((-4550429023447480347L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = -1986223151 * -577898461 + -704500901 ^ var2 ^ 1038423017 ^ 1038423017;
                    } catch (IllegalArgumentException var21) {
                        var3 = -1986223151 * -577898461 + -704500901 ^ var2 ^ 1625675001 ^ 1625675001;
                    }
                }
            } else {
                int var144 = (Integer.rotateLeft(918579480 ^ var2, 9) + -1515562717) * 918579481;
                if (this.id_2692 != Cls_228.id_4675) {
                    try {
                        var4 -= 5;
                        var3 = Integer.reverse(Integer.reverse(575311240 * -577898461 + -704500901 ^ var2));
                    } catch (ArithmeticException var19) {
                        var3 = 575311240 * -577898461 + -704500901 ^ var2;
                    }
                } else {
                    try {
                        var4 += 2;
                        if ((7205673453226331621L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = Integer.reverse(Integer.reverse(-386557538 * -577898461 + -704500901 ^ var2));
                    } catch (NoSuchElementException var18) {
                        var3 = Integer.reverse(Integer.reverse(-386557538 * -577898461 + -704500901 ^ var2));
                    }

                    var4++;
                }
            }
        }
    }

    private void id_11025() {
        int var3 = 0;
        int var1 = -261244322;
        var1 = Integer.rotateLeft(var1 * -1430642789, 24) ^ 497768988;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 6);
        int var2 = Integer.reverse(var1 ^ 48669130 ^ 475431830) ^ -1166087570 ^ -1166087570;

        while (true) {
            var3 = Integer.reverse(var2) ^ var1 ^ 475431830;
            if (var3 == 762479597) {
                int var10000 = Integer.rotateLeft(-2065681084 ^ var1, 3) - 461640311;
                var2 = Integer.reverse(var1 ^ -1982438412 ^ 475431830) ^ -426238434 ^ -426238434;
                var10000 = (Integer.rotateRight(940245306 ^ var1, 10) + -843922111) * 940245307;
                var2 = (int)(Integer.reverse(var1 ^ -1813370770 ^ 475431830) ^ -306324066867864380L ^ -306324066867864380L);
                var10000 = Integer.rotateLeft(811287845 ^ var1, 9) - -546636106;
                var10000 = (int)(-942964157977400497L ^ var1 ^ 3116635090599823362L);
                var2 = Integer.reverse(var1 ^ 48669130 ^ 475431830) ^ -2145418651 ^ -2145418651;
                var3 += 3;
            } else if (var3 != 80975024) {
                int var35 = (Integer.rotateLeft(-1435057552 ^ var1, 8) + -1463866677) * -1435057551;
                switch (var3) {
                    case -2103446994:
                        var35 = (Integer.rotateRight(-1121930698 ^ var1, 10) - -346868795) * -1121930697;
                        id_5726(mc.field_1690.field_1903, id_6689(mc.method_22683().method_4490(), id_8539(mc.field_1690.field_1903.method_1429())));
                        return;
                    case -1955420603:
                        var35 = Integer.rotateLeft(-543884536 ^ var1, 14) + 392693043;
                        var35 = (int)(-2783424100142080499L ^ var1 ^ 7529643891654139759L);
                        var2 = (int)(Integer.reverse(var1 ^ 48669130 ^ 475431830) ^ 2449291844861352499L ^ 2449291844861352499L);
                        var3 -= 5;
                        break;
                    case -1145815887:
                        var35 = (Integer.rotateRight(1118032891 ^ var1, 11) + 372525728) * 1118032891;
                        var35 = (int)(-5128670147644802985L ^ var1 ^ 7361153680840121463L);
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 48669130 ^ 475431830)));
                        break;
                    case -929931781:
                        var35 = (Integer.rotateLeft(-1864081227 ^ var1, 5) - -1878698714) * -1864081227;
                        var35 = (int)(5933156643286346575L ^ var1 ^ 6944694773864794492L);
                        var2 = Integer.reverse(var1 ^ -1557749358 ^ 475431830) ^ 1915888825 ^ 1915888825;
                        var35 = Integer.rotateLeft(-1514543323 ^ var1, 7) - 367041718;
                        var35 = (int)(7425108778746702671L ^ var1 ^ 8016551485178995655L);
                        var2 = (int)(Integer.reverse(var1 ^ 2131951544 ^ 475431830) ^ 4093674058108607132L ^ 4093674058108607132L);
                        var35 = Integer.rotateRight(-1049995417 ^ var1, 11) - 1883124916;
                        var2 = Integer.reverse(var1 ^ 48669130 ^ 475431830) + 1390438974 - 1390438974;
                        var3 -= 5;
                        break;
                    case -460724738:
                        var35 = Integer.rotateRight(944224334 ^ var1, 10) - -720572243;

                        try {
                            if ((-7116965732525903913L ^ var1 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var2 = Integer.reverse(var1 ^ 48669130 ^ 475431830);
                        } catch (IllegalArgumentException var5) {
                            var2 = (int)(Integer.reverse(var1 ^ 48669130 ^ 475431830) ^ 9134931085443001240L ^ 9134931085443001240L);
                        }

                        var3 += 2;
                        break;
                    case -80126837:
                        var35 = Integer.rotateLeft(677381197 ^ var1, 8) - -402774898;
                        var35 = (int)(-1525969925043852465L ^ var1 ^ -6228334136193943436L);

                        try {
                            var3 -= 5;
                            if ((7765227708931731691L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = (int)(Integer.reverse(var1 ^ 48669130 ^ 475431830) ^ 8915420613120971648L ^ 8915420613120971648L);
                        } catch (ArithmeticException var7) {
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 48669130 ^ 475431830)));
                        }

                        var3 -= 5;
                        break;
                    case 48669130:
                        var35 = (Integer.rotateLeft(-2059843940 ^ var1, 3) - 642591775) * -2059843939;
                        if (mc.field_1690 != null) {
                            try {
                                var3 += 5;
                                if ((1063506583330592235L ^ var1 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var2 = Integer.reverse(var1 ^ 80975024 ^ 475431830) ^ 247407825 ^ 247407825;
                            } catch (IllegalStateException var9) {
                                var2 = (int)(Integer.reverse(var1 ^ 80975024 ^ 475431830) ^ 3878543851419381307L ^ 3878543851419381307L);
                            }

                            var3++;
                        } else {
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 505611095 ^ 475431830)));
                            var35 = Integer.rotateRight(-1469205785 ^ var1, 8) - 1772505396;
                            var3 -= 2;
                        }
                        break;
                    case 505611095:
                        var35 = Integer.rotateLeft(245574729 ^ var1, 4) + -903873518;
                        var35 = (int)(-3742066379972089009L ^ var1 ^ -461474813346040334L);
                        return;
                    case 1101784123:
                        var35 = Integer.rotateLeft(1053510217 ^ var1, 10) + -1627677166;
                        var35 = (int)(-253920716434117809L ^ var1 ^ 3861980828929643810L);
                        var2 = Integer.reverse(var1 ^ -461553462 ^ 475431830);
                        var35 = Integer.rotateRight(1736551746 ^ var1, 15) + -1928226247;

                        try {
                            if ((-3129005388100584291L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 48669130 ^ 475431830)));
                        } catch (IllegalStateException var6) {
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 48669130 ^ 475431830)));
                        }
                        break;
                    case 1111137677:
                        var35 = (Integer.rotateRight(-1186830026 ^ var1, 10) - 1936219333) * -1186830025;

                        try {
                            var3 -= 3;
                            if ((962697601308127695L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = (int)(Integer.reverse(var1 ^ 48669130 ^ 475431830) ^ 1166846078118998506L ^ 1166846078118998506L);
                        } catch (IllegalStateException var4) {
                            var2 = Integer.reverse(var1 ^ 48669130 ^ 475431830);
                        }

                        var3--;
                        break;
                    case 1382962827:
                        var35 = (Integer.rotateRight(300399155 ^ var1, 5) + 795683688) * 300399155;
                        var35 = (int)(4220462844011926651L ^ var1 ^ -3728920489363384075L);
                        var2 = Integer.reverse(var1 ^ -766648862 ^ 475431830) + -88618241 - -88618241;
                        var35 = (int)(-4023845968005626710L ^ var1 ^ 2855934130971098497L);
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 48669130 ^ 475431830)));
                        var3 += 3;
                        break;
                    case 1710241910:
                        var35 = (Integer.rotateLeft(-1284413572 ^ var1, 9) - -1088870593) * -1284413571;

                        try {
                            var3 -= 3;
                            if ((5746414440397149037L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.reverse(var1 ^ 48669130 ^ 475431830) ^ -1761295364 ^ -1761295364;
                        } catch (NoSuchElementException var8) {
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 48669130 ^ 475431830)));
                        }
                        break;
                    case 1907674747:
                        var35 = (Integer.rotateRight(2095237111 ^ var1, 18) - 601085476) * 2095237111;
                        var2 = Integer.reverse(var1 ^ 2083807434 ^ 475431830) + 1001261206 - 1001261206;
                        var35 = (Integer.rotateLeft(-63756519 ^ var1, 18) + -1903207614) * -63756519;
                        var35 = (int)(4504031890727299919L ^ var1 ^ -1209072351489437486L);
                        var2 = Integer.reverse(var1 ^ 48669130 ^ 475431830) ^ -47794127 ^ -47794127;
                        var35 = (Integer.rotateLeft(-2121254671 ^ var1, 3) + -1261140886) * -2121254671;
                        var35 = (int)(4837594753335094095L ^ var1 ^ -3393318170764170348L);
                        break;
                    default:
                        var35 = Integer.rotateRight(990830118 ^ var1, 10) - 724207061;
                        var2 = Integer.reverse(var1 ^ 48669130 ^ 475431830) + -1662706481 - -1662706481;
                }
            } else {
                int var67 = (Integer.rotateRight(-1427668874 ^ var1, 8) - -1234817659) * -1427668873;
                if (mc.method_22683() != null) {
                    var2 = Integer.reverse(var1 ^ -2103446994 ^ 475431830);
                    var67 = (Integer.rotateLeft(1958335281 ^ var1, 17) + 652096042) * 1958335281;
                    var67 = (int)(-5329028242901505201L ^ var1 ^ 533820704302875079L);
                } else {
                    var2 = (int)(Integer.reverse(var1 ^ 296534983 ^ 475431830) ^ 4732818127996999604L ^ 4732818127996999604L);
                    var67 = (Integer.rotateLeft(963306524 ^ var1, 10) - -129024353) * 963306525;
                    var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 505611095 ^ 475431830)));
                    var3++;
                }
            }
        }
    }

    private void id_11030() {
        int var3 = 0;
        int var1 = -2103834703;
        var1 = Integer.rotateLeft(var1 * -201252453, 7) ^ -1170064165;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = (int)((var1 ^ 1801510434 ^ -549847847) + -549847847 ^ -1837546913358585871L ^ -1837546913358585871L);

        while (true) {
            switch (var2 - -549847847 ^ -549847847 ^ var1) {
                case -1716884657:
                    int var75 = Integer.rotateRight(941766243 ^ var1, 10) + -796773064;
                    var2 = (var1 ^ -1078389315 ^ -549847847) + -549847847 + -1322692703 - -1322692703;
                    var75 = Integer.rotateLeft(-177869016 ^ var1, 17) + -1145727725;
                    var2 = (var1 ^ -1956785987 ^ -549847847) + -549847847;
                    var75 = Integer.rotateRight(900430254 ^ var1, 9) - -2078188723;
                    var2 = (var1 ^ 1801510434 ^ -549847847) + -549847847 ^ 1647477060 ^ 1647477060;
                    break;
                case -1640196034:
                    int var72 = (Integer.rotateRight(-862907114 ^ var1, 12) - -907072283) * -862907113;
                    if (Cls_119.id_0080(this.id_11018.id_1934())) {
                        try {
                            var3 += 5;
                            if ((-4423545516269275163L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = (var1 ^ -1493017699 ^ -549847847) + -549847847 + 1908126788 - 1908126788;
                        } catch (ArithmeticException var9) {
                            var2 = (var1 ^ -1493017699 ^ -549847847) + -549847847 ^ -280290098 ^ -280290098;
                        }
                    } else {
                        var2 = (var1 ^ -936245019 ^ -549847847) + -549847847;
                        var72 = Integer.rotateLeft(123562757 ^ var1, 3) - -391277354;
                        var72 = (int)(-4183908683826795697L ^ var1 ^ 8574997838972855822L);
                        var2 = (var1 ^ 602827270 ^ -549847847) + -549847847 ^ 1868945427 ^ 1868945427;
                    }
                    break;
                case -1615657859:
                    int var69 = Integer.rotateRight(-211852881 ^ var1, 17) - 2095739756;
                    if (this.id_11018.id_1934() != -1) {
                        try {
                            var2 = Integer.reverse(Integer.reverse((var1 ^ -1640196034 ^ -549847847) + -549847847));
                        } catch (IllegalArgumentException var11) {
                            var2 = (var1 ^ -1640196034 ^ -549847847) + -549847847 ^ -1791711444 ^ -1791711444;
                        }

                        var3 -= 4;
                    } else {
                        var2 = (var1 ^ 602827270 ^ -549847847) + -549847847 ^ 1776369767 ^ 1776369767;
                        var69 = Integer.rotateLeft(1258263845 ^ var1, 12) - 424718006;
                        var69 = (int)(-8625172736411112625L ^ var1 ^ -8412579955468616373L);
                    }
                    break;
                case -1493017699:
                    int var64 = Integer.rotateLeft(-22458487 ^ var1, 18) + -622968622;
                    var64 = (int)(4331303630525492047L ^ var1 ^ 4474470378252129766L);
                    if (this.Cls_553.Cls_363(3970510715761649345L ^ 3970510715761649461L)) {
                        var2 = (var1 ^ -1802362651 ^ -549847847) + -549847847 + -115871562 - -115871562;
                        var64 = (Integer.rotateLeft(-1925942543 ^ var1, 4) + 498567786) * -1925942543;
                        var64 = (int)(5730510345275239247L ^ var1 ^ 4965362737635472092L);
                        var2 = (var1 ^ -1136622788 ^ -549847847) + -549847847 + -2073020900 - -2073020900;
                        var3 += 4;
                    } else {
                        var2 = (var1 ^ 602827270 ^ -549847847) + -549847847;
                        var64 = Integer.rotateRight(1597014146 ^ var1, 14) + -1958924551;
                        var3 += 4;
                    }
                    break;
                case -1161082423:
                    int var62 = (Integer.rotateLeft(1554323389 ^ var1, 14) - 1012629278) * 1554323389;
                    var62 = (int)(-7054966331177374897L ^ var1 ^ -8182896374472732162L);
                    var2 = (var1 ^ 1801510434 ^ -549847847) + -549847847 + -651469955 - -651469955;
                    break;
                case -1136622788:
                    int var60 = Integer.rotateRight(-169136882 ^ var1, 17) - -875031571;
                    this.id_11037();
                    this.Cls_553.id_0237();
                    var2 = (var1 ^ 602827270 ^ -549847847) + -549847847 + 202506609 - 202506609;
                    var60 = (Integer.rotateRight(-1823080777 ^ var1, 5) - -607684764) * -1823080777;
                    var3 += 4;
                    break;
                case -1030851503:
                    int var58 = (Integer.rotateRight(-1587526310 ^ var1, 7) + -1895430879) * -1587526309;
                    var2 = (int)((var1 ^ 1481114535 ^ -549847847) + -549847847 ^ 7124634528889582246L ^ 7124634528889582246L);
                    var58 = Integer.rotateLeft(-2077365368 ^ var1, 3) + 99427507;
                    var2 = (var1 ^ 1801510434 ^ -549847847) + -549847847 + 1890288443 - 1890288443;
                    var3 += 2;
                    break;
                case -890762341:
                    int var56 = (Integer.rotateLeft(-1413599151 ^ var1, 8) + -798656246) * -1413599151;
                    var56 = (int)(7569599261064883023L ^ var1 ^ -4492196479842549816L);
                    return;
                case -741442134:
                    int var54 = (Integer.rotateRight(-1621808225 ^ var1, 6) - 1336797052) * -1621808225;
                    var2 = Integer.reverse(Integer.reverse((var1 ^ 1468409425 ^ -549847847) + -549847847));
                    var54 = (Integer.rotateRight(931086170 ^ var1, 9) + -1127855327) * 931086171;

                    try {
                        var3 += 5;
                        if ((3650587824392178073L ^ var1 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var2 = (int)((var1 ^ 1801510434 ^ -549847847) + -549847847 ^ 8859559559210645966L ^ 8859559559210645966L);
                    } catch (IllegalArgumentException var4) {
                        var2 = (var1 ^ 1801510434 ^ -549847847) + -549847847;
                    }

                    var3 -= 4;
                    break;
                case -354321579:
                    int var53 = (Integer.rotateRight(627025847 ^ var1, 7) - -1963790748) * 627025847;

                    try {
                        var3 -= 5;
                        var2 = (int)((var1 ^ 1801510434 ^ -549847847) + -549847847 ^ 6080263328101029529L ^ 6080263328101029529L);
                    } catch (UnsupportedOperationException var6) {
                        var2 = Integer.reverse(Integer.reverse((var1 ^ 1801510434 ^ -549847847) + -549847847));
                    }
                    break;
                case 11066160:
                    int var52 = Integer.rotateRight(88401794 ^ var1, 3) + -1481267207;
                    var2 = (var1 ^ 1801510434 ^ -549847847) + -549847847 ^ -314080761 ^ -314080761;
                    break;
                case 418848616:
                    int var50 = Integer.rotateRight(1014651719 ^ var1, 10) - 1462676692;
                    var50 = (int)(-4655906877610298905L ^ var1 ^ 4019750503669355284L);
                    var2 = (var1 ^ 1801510434 ^ -549847847) + -549847847 + -650254471 - -650254471;
                    var3 -= 5;
                    break;
                case 556106434:
                    int var47 = (Integer.rotateRight(-1854000297 ^ var1, 5) - -1566189884) * -1854000297;
                    var2 = Integer.reverse(Integer.reverse((var1 ^ 1701167182 ^ -549847847) + -549847847));
                    var47 = (Integer.rotateLeft(-2094033891 ^ var1, 3) - -417296706) * -2094033891;
                    var47 = (int)(4727999093590518607L ^ var1 ^ -8561198743171813653L);

                    try {
                        var3 -= 4;
                        if ((4029964404434337171L ^ var1 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var2 = Integer.reverse(Integer.reverse((var1 ^ 1801510434 ^ -549847847) + -549847847));
                    } catch (IllegalArgumentException var7) {
                        var2 = (var1 ^ 1801510434 ^ -549847847) + -549847847;
                    }
                    break;
                case 602827270:
                    int var46 = Integer.rotateLeft(-512626740 ^ var1, 15) - 1361684719;
                    return;
                case 957719533:
                    int var45 = (Integer.rotateLeft(1332042388 ^ var1, 12) - -1583114457) * 1332042389;

                    try {
                        var3--;
                        if ((1134087204135793083L ^ var1 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var2 = (var1 ^ 1801510434 ^ -549847847) + -549847847 + 629675709 - 629675709;
                    } catch (ArithmeticException var5) {
                        var2 = Integer.reverse(Integer.reverse((var1 ^ 1801510434 ^ -549847847) + -549847847));
                    }
                    break;
                case 1267105745:
                    int var43 = Integer.rotateLeft(1638878284 ^ var1, 15) - -661136273;
                    if (this.id_11018.id_1934() == -1) {
                        try {
                            var3 += 3;
                            if ((-4408056579658955113L ^ var1 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var2 = (var1 ^ 602827270 ^ -549847847) + -549847847;
                        } catch (IllegalArgumentException var10) {
                            var2 = Integer.reverse(Integer.reverse((var1 ^ 602827270 ^ -549847847) + -549847847));
                        }

                        var3 += 3;
                    } else {
                        var2 = Integer.reverse(Integer.reverse((var1 ^ 845694599 ^ -549847847) + -549847847));
                        var43 = (Integer.rotateLeft(153671956 ^ var1, 4) - 542107815) * 153671957;
                        var2 = (int)((var1 ^ -1640196034 ^ -549847847) + -549847847 ^ -8611973354947451441L ^ -8611973354947451441L);
                        var3 += 4;
                    }
                    break;
                case 1801510434:
                    int var42 = (Integer.rotateRight(-563373253 ^ var1, 14) + -211457184) * -563373253;
                    if (!mc.field_1724.method_6128()) {
                        try {
                            var3 -= 2;
                            if ((-7622857700466261623L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = (var1 ^ -890762341 ^ -549847847) + -549847847 ^ -1941656165 ^ -1941656165;
                        } catch (NoSuchElementException var13) {
                            var2 = (var1 ^ -890762341 ^ -549847847) + -549847847 ^ -1952227277 ^ -1952227277;
                        }

                        var3 += 5;
                    } else {
                        try {
                            if ((8343611602438200785L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = (var1 ^ 1267105745 ^ -549847847) + -549847847;
                        } catch (UnsupportedOperationException var12) {
                            var2 = (var1 ^ 1267105745 ^ -549847847) + -549847847;
                        }

                        var3 -= 2;
                    }
                    break;
                case 1858461852:
                    int var39 = (Integer.rotateLeft(-851188400 ^ var1, 12) + -543792149) * -851188399;
                    var2 = (var1 ^ -1223484454 ^ -549847847) + -549847847;
                    var39 = Integer.rotateRight(-2146866682 ^ var1, 3) - -2055113227;
                    var2 = (var1 ^ 1203073294 ^ -549847847) + -549847847 + 2010776979 - 2010776979;
                    var39 = (Integer.rotateLeft(-1855933104 ^ var1, 5) + -1626106901) * -1855933103;
                    var2 = Integer.reverse(Integer.reverse((var1 ^ 1801510434 ^ -549847847) + -549847847));
                    var3 -= 4;
                    break;
                case 1995343790:
                    int var36 = Integer.rotateLeft(-898364952 ^ var1, 12) + -2006265261;
                    var2 = (int)((var1 ^ 1816640609 ^ -549847847) + -549847847 ^ 2416636829297150006L ^ 2416636829297150006L);
                    var36 = (Integer.rotateLeft(1232277392 ^ var1, 12) + -380862037) * 1232277393;
                    var2 = (var1 ^ 889173723 ^ -549847847) + -549847847 + -285878294 - -285878294;
                    var36 = (Integer.rotateRight(-1580848138 ^ var1, 7) - -1688407547) * -1580848137;
                    var2 = (var1 ^ 1801510434 ^ -549847847) + -549847847 + -1630253943 - -1630253943;
                    var3 += 3;
                    break;
                case 2000458660:
                    int var33 = Integer.rotateRight(1751058670 ^ var1, 16) - -1478511603;
                    var2 = (int)((var1 ^ 233958364 ^ -549847847) + -549847847 ^ 3624298469225153037L ^ 3624298469225153037L);
                    var33 = (Integer.rotateLeft(428291101 ^ var1, 6) - 465366718) * 428291101;
                    var33 = (int)(-2651043342739772593L ^ var1 ^ -3949512724744496198L);
                    var2 = (var1 ^ 1801510434 ^ -549847847) + -549847847 ^ -922624226 ^ -922624226;
                    var3 -= 5;
                    break;
                case 2112592459:
                    int var30 = (Integer.rotateRight(814470079 ^ var1, 9) - -447986852) * 814470079;
                    var2 = (var1 ^ 311265537 ^ -549847847) + -549847847 ^ 1229052918 ^ 1229052918;
                    var30 = (Integer.rotateLeft(1355456889 ^ var1, 13) + -857264926) * 1355456889;
                    var30 = (int)(-7892541561566336177L ^ var1 ^ -2019720284416210655L);

                    try {
                        var3 -= 5;
                        if ((1392993415455793563L ^ var1 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var2 = (int)((var1 ^ 1801510434 ^ -549847847) + -549847847 ^ 2045817914901025078L ^ 2045817914901025078L);
                    } catch (NoSuchElementException var8) {
                        var2 = (var1 ^ 1801510434 ^ -549847847) + -549847847;
                    }
                    break;
                default:
                    int var10000 = Integer.rotateRight(-2101969878 ^ var1, 3) + -663312303;
                    var2 = (int)((var1 ^ 1801510434 ^ -549847847) + -549847847 ^ -3430420198844213191L ^ -3430420198844213191L);
            }
        }
    }

    private void id_11031() {
        int var9 = 982551017;
        var9 = Integer.rotateLeft(var9 * 301022607, 3) ^ 89838711;
        var9 = Integer.rotateLeft(System.identityHashCode(this) ^ var9, 25);
        int var10 = var9 ^ 983077394;
        if ((var10 ^ var9) != 983077394) {
            int var10000 = (531451 ^ var9) + -1150332220;
        }

        if (id_7897(this.id_3672)) {
            if (!this.id_4956.id_0179() || mc.field_1724.method_6128()) {
                class_1309 var1 = id_11038().id_4673();
                boolean var2 = var1 != null;
                if (!this.id_11021.id_0179() || var2) {
                    if (id_11039(this.Cls_553, (long)id_11040(this.id_4740))) {
                        double var3 = Math.hypot(id_11041(mc.field_1724).field_1352, mc.field_1724.method_18798().field_1350)
                            * Double.longBitsToDouble(-4176966659093652542L ^ -8774015978732086334L);
                        if (var2) {
                            double var5 = id_11042(mc.field_1724.method_19538(), var1.method_19538());
                            double var7 = Math.hypot(var1.method_18798().field_1352, id_0495(var1).field_1350)
                                * Double.longBitsToDouble(-1578679117927679976L ^ -6186987436634540008L);
                            if (var5 < Double.longBitsToDouble(-3308405532559275931L ^ -7925721050520876955L)
                                && var3 > var7 * Double.longBitsToDouble(7608472410473846093L ^ 6231422314033682816L)) {
                                return;
                            }
                        } else if (var3 > Double.longBitsToDouble(1363890405409366543L ^ 5970509874255962639L)) {
                            return;
                        }

                        this.id_11037();
                        id_4149(this.Cls_553);
                    }
                }
            }
        }
    }

    private void id_11037() {
        try {
            int var4 = -844059346;
            var4 = Integer.rotateLeft(var4 * -27505065, 16) ^ 1029900097;
            var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 21);
            int var5 = var4 ^ 128732923;
            if ((var5 ^ var4) != 128732923) {
                int var10000 = (-904076331 ^ var4) - -707695105;
            }

            if ((496 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        if (!id_11043()) {
            Cls_835();
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1761 != null) {
            int var1 = -1;

            for (int var2 = 0; var2 < (-1666056733 ^ -1666056726); var2++) {
                class_1799 var3 = mc.field_1724.method_31548().method_5438(var2);
                if (!var3.method_7960() && var3.method_7909() == class_1802.field_8639) {
                    var1 = var2;
                    break;
                }
            }

            if (var1 != -1) {
                int var7 = mc.field_1724.method_31548().field_7545;
                mc.field_1724.method_31548().field_7545 = var1;
                id_11044(mc.field_1761, mc.field_1724, class_1268.field_5808);
                mc.field_1724.method_6104(class_1268.field_5808);
                mc.field_1724.method_31548().field_7545 = var7;
            }
        }
    }

    private static void id_10626(ElytraHelperModule var0) {
        int var1 = 168966591;
        var1 = Integer.rotateLeft(var1 * 1345589189, 9) ^ 1758155003;
        int var2 = var1 ^ -1540298067;
        if ((var2 ^ var1) != -1540298067) {
            int var10000 = (-1373449454 ^ var1) - 1543600024;
        }

        var0.id_11037();
    }

    private static void Cls_835() {
        int var0 = id_1101.id_11027(1602535523);
        int var1 = var0 ^ -665120296;
        if ((var1 ^ var0) != -665120296) {
            int var10000 = (Integer.rotateRight(-2015374917 ^ var0, 3) + 2021131488) * -2015374917;
        }

        Cls_834.id_0022();
    }

    private static boolean id_7897(Cls_214 var0) {
        int var1 = 1397409969;
        var1 = Integer.rotateLeft(var1 * -853412631, 26) ^ -1735779697;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 26);
        int var2 = var1 ^ -1062482911;
        if ((var2 ^ var1) != -1062482911) {
            int var10000 = (-1813969776 ^ var1) + -287818377;
        }

        return var0.id_0179();
    }

    private static class_1269 id_11044(class_636 var0, class_1657 var1, class_1268 var2) {
        int var3 = 1950627636;
        var3 = Integer.rotateLeft(var3 * 1557665305, 21) ^ 1206792666;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        var3 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var3;
        int var4 = var3 ^ 1566900414;
        if ((var4 ^ var3) != 1566900414) {
            int var10000 = (690042762 ^ var3) + -1909668839;
        }

        return var0.method_2919(var1, var2);
    }

    private static String Cls_775(String var0, int var1, int var2, int var3) {
        int var6 = -956171442;
        var6 = Integer.rotateLeft(var6 * -1959619289, 16) ^ -1336451324;
        var6 = Integer.rotateRight(var2 ^ var6, 27);
        int var7 = var6 ^ 944048603;
        if ((var7 ^ var6) != 944048603) {
            int var10000 = (-12258667 ^ var6) + 1662293009;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 772766585) + var2 ^ var5 * -1754083523) ^ id_5755) + Cls_148);
        }

        return new String(var4);
    }

    private static String[] lxzist3d(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void id_11035(Cls_447 var0) {
        int var1 = 1277448147;
        var1 = Integer.rotateLeft(var1 * -1269434835, 25) ^ 839076602;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 2038298739;
        if ((var2 ^ var1) != 2038298739) {
            int var10000 = (895072160 ^ var1) + 56993672;
        }

        var0.id_0237();
    }

    private static boolean id_6689(long var0, int var2) {
        int var3 = -243728186;
        var3 = Integer.rotateLeft(var3 * 1662622789, 27) ^ -1215308443;
        var3 = Integer.rotateLeft(var2 ^ var3, 21);
        int var4 = var3 ^ 699834559;
        if ((var4 ^ var3) != 699834559) {
            int var10000 = (-657481607 ^ var3) + 104750102;
        }

        return class_3675.method_15987(var0, var2);
    }

    private static boolean id_11036(class_746 var0) {
        int var1 = -357743183;
        var1 = Integer.rotateLeft(var1 * -1112159499, 20) ^ -588164659;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1475594721;
        if ((var2 ^ var1) != -1475594721) {
            int var10000 = (1117877166 ^ var1) + -590113431;
        }

        return var0.method_5799();
    }

    private static int id_8539(class_306 var0) {
        int var1 = -699354006;
        var1 = Integer.rotateLeft(var1 * -1704974307, 12) ^ 184478205;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 410815777;
        if ((var2 ^ var1) != 410815777) {
            int var10000 = (-835962549 ^ var1) + 1059365041;
        }

        return var0.method_1444();
    }

    private static String[] id_7978(String var0) {
        int var1 = -1476908725;
        var1 = Integer.rotateLeft(var1 * -139808837, 9) ^ 1402289924;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 161213514;
        if ((var2 ^ var1) != 161213514) {
            int var10000 = (-1369193215 ^ var1) + -53134529;
        }

        return var0.split("\u0007\u001d", -1);
    }

    private static boolean id_11039(Cls_447 var0, long var1) {
        int var3 = 527408978;
        var3 = Integer.rotateLeft(var3 * 1736414023, 7) ^ 8588411;
        var3 = Integer.rotateRight((int)var1 ^ var3, 13);
        int var4 = var3 ^ 1498528024;
        if ((var4 ^ var3) != 1498528024) {
            int var10000 = (1178478154 ^ var3) - -225572492;
        }

        return var0.Cls_363(var1);
    }

    private static AuraModule id_11038() {
        int var0 = 711201813;
        var0 = Integer.rotateLeft(var0 * -1813915221, 26) ^ 389319180;
        int var1 = var0 ^ 1120346811;
        if ((var1 ^ var0) != 1120346811) {
            int var10000 = (1755526830 ^ var0) - -29648043;
        }

        return AuraModule.id_4217();
    }

    private static double id_11042(class_243 var0, class_243 var1) {
        int var2 = id_1101.id_11027(-126860989);
        int var3 = var2 ^ 401278756;
        if ((var3 ^ var2) != 401278756) {
            int var10000 = Integer.rotateRight(-275036569 ^ var2, 16) - 137045428;
        }

        return var0.method_1022(var1);
    }

    private static float id_11040(Cls_366 var0) {
        int var1 = id_1101.id_11027(-638543225);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 29);
        int var2 = var1 ^ 1459921782;
        if ((var2 ^ var1) != 1459921782) {
            int var10000 = (Integer.rotateLeft(-1896597007 ^ var1, 4) + 1408279402) * -1896597007;
            var10000 = (int)(5496247298349656911L ^ var1 ^ -3249202982688311972L);
        }

        return var0.id_0175();
    }

    private static void id_5726(class_304 var0, boolean var1) {
        int var2 = 1843533002;
        var2 = Integer.rotateLeft(var2 * -1571151639, 27) ^ 300116781;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -2109331114;
        if ((var3 ^ var2) != -2109331114) {
            int var10000 = (-274448996 ^ var2) + -358085049;
        }

        var0.method_23481(var1);
    }

    private static class_243 id_11041(class_746 var0) {
        int var1 = 1359444907;
        var1 = Integer.rotateLeft(var1 * 996889393, 7) ^ 1420512943;
        int var2 = var1 ^ 1334140555;
        if ((var2 ^ var1) != 1334140555) {
            int var10000 = (511845664 ^ var1) - 1270395767;
        }

        return var0.method_18798();
    }

    private static boolean id_11043() {
        int var0 = 174473708;
        var0 = Integer.rotateLeft(var0 * -957963261, 28) ^ 279602469;
        int var1 = var0 ^ 1428904715;
        if ((var1 ^ var0) != 1428904715) {
            int var10000 = (1598888679 ^ var0) - -1085196017;
        }

        return Cls_834.id_0021();
    }

    private static boolean id_11033(Cls_214 var0) {
        int var1 = -162798927;
        var1 = Integer.rotateLeft(var1 * -716726049, 16) ^ 1489328576;
        int var2 = var1 ^ 2021104229;
        if ((var2 ^ var1) != 2021104229) {
            int var10000 = (-1908639532 ^ var1) - 2038110223;
        }

        return var0.id_0179();
    }

    private static void id_11034(class_746 var0) {
        int var1 = 1118682307;
        var1 = Integer.rotateLeft(var1 * 1780445743, 17) ^ -1081142087;
        int var2 = var1 ^ 1275439282;
        if ((var2 ^ var1) != 1275439282) {
            int var10000 = (245896305 ^ var1) - -206465463;
        }

        var0.method_6043();
    }

    private static void id_11024(Cls_447 var0) {
        int var1 = 717935224;
        var1 = Integer.rotateLeft(var1 * -1122692925, 3) ^ -2102613247;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -742232359;
        if ((var2 ^ var1) != -742232359) {
            int var10000 = (-116867935 ^ var1) + -26585373;
        }

        var0.id_0237();
    }

    private static void id_8328(class_304 var0, boolean var1) {
        int var2 = 534645662;
        var2 = Integer.rotateLeft(var2 * 264892759, 3) ^ -254979887;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -1251531642;
        if ((var3 ^ var2) != -1251531642) {
            int var10000 = (-1430704360 ^ var2) - 210608549;
        }

        var0.method_23481(var1);
    }

    private static boolean id_9495(class_1799 var0, class_1792 var1) {
        int var2 = 1854348575;
        var2 = Integer.rotateLeft(var2 * 199866889, 7) ^ 2061803486;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 15);
        int var3 = var2 ^ 168272809;
        if ((var3 ^ var2) != 168272809) {
            int var10000 = (1686159030 ^ var2) + 705920636;
        }

        return var0.method_31574(var1);
    }

    private static void id_2667(ElytraHelperModule var0) {
        int var1 = id_1101.id_11027(483672981);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 532762512;
        if ((var2 ^ var1) != 532762512) {
            int var10000 = Integer.rotateLeft(51710981 ^ var1, 3) - 1676284886;
            var10000 = (int)(-4492443741208646833L ^ var1 ^ -5115945028233449826L);
        }

        var0.id_11025();
    }

    private boolean id_7846() {
        int var1 = -427850916;
        var1 = Integer.rotateLeft(var1 * 640624823, 16) ^ 1117725470;
        int var2 = var1 ^ 1290376927;
        if ((var2 ^ var1) != 1290376927) {
            int var10000 = (-1433004669 ^ var1) - -690103545;
        }

        return !this.id_11019.id_0179();
    }

    private static void id_4149(Cls_447 var0) {
        int var1 = id_1101.id_11027(463029742);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 948466277;
        if ((var2 ^ var1) != 948466277) {
            int var10000 = Integer.rotateRight(588330891 ^ var1, 7) + 1131632912;
        }

        var0.id_0237();
    }

    private boolean id_5484() {
        try {
            int var1 = -236043373;
            var1 = Integer.rotateLeft(var1 * -1039626837, 28) ^ 1261391024;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -2108907483;
            if ((var2 ^ var1) != -2108907483) {
                int var10000 = (1940054966 ^ var1) - 2059975902;
            }

            if ((452 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_3672.id_0179();
    }

    private static void id_7673(ElytraHelperModule var0, boolean var1) {
        int var2 = -174318069;
        var2 = Integer.rotateLeft(var2 * 1714914765, 5) ^ 1405002486;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 5);
        var2 = Integer.rotateRight((var1 ? 1 : 0) ^ var2, 14);
        int var3 = var2 ^ 764116685;
        if ((var3 ^ var2) != 764116685) {
            int var10000 = (-669556538 ^ var2) + 2053062509;
        }

        var0.id_11032((boolean)var1);
    }

    private static class_243 id_0495(class_1309 var0) {
        int var1 = -639436013;
        var1 = Integer.rotateLeft(var1 * -1853203527, 26) ^ -905295529;
        int var2 = var1 ^ 2073611545;
        if ((var2 ^ var1) != 2073611545) {
            int var10000 = (-1569049078 ^ var1) - 1618144604;
        }

        return var0.method_18798();
    }
}
