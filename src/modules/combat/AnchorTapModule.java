package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2680;
import net.minecraft.class_2885;
import net.minecraft.class_3965;
import net.minecraft.class_4969;
import net.minecraft.class_638;
import net.minecraft.class_7204;

@ModuleInfo(name = "Anchor Tap", category = ModuleCategory.id_2772, desc = "Automatically charges and detonates respawn anchors")
public class AnchorTapModule extends ModuleBase {
    private static final int id_11215 = 8;
    private static class_2350[] id_9498 = new class_2350[0];
    private static AnchorTapModule id_9188;
    public final Cls_366 id_11216 = new Cls_366(this, "Delay").id_0154(0.0F).id_0155(Float.intBitsToFloat(-1156722705 ^ -72495121)).id_0156(1.0F).id_0157(0.0F);
    public final Cls_214 id_11217 = new Cls_214(this, "Safe Anchor").id_0305(false);
    public final Cls_214 id_10111 = new Cls_214(this, "Air Replace").id_0305(false);
    private Cls_423 id_11218 = Cls_423.id_7171;
    private Cls_700 id_10192;
    private class_2338 Cls_205;
    private class_3965 id_6941;
    private class_2338 id_8735;
    private class_3965 id_11219;
    private boolean id_6722;
    private boolean id_9700;
    private boolean id_11220;
    private boolean id_7231;
    private boolean Cls_118;
    private int id_11221 = -1;
    private int id_5768 = -1;
    private int id_10143;
    private int id_11222;
    private final Cls_255<Cls_024> id_11223 = this::id_11224;
    private final Cls_255<Cls_055> id_9340 = this::id_11225;
    private static final int id_9950 = -679819220;
    private static final int id_9764 = 1543863350;
    private static final int id_3139 = -671396186;
    private static final int id_8221 = -1419077579;
    private static final int rvut7tx = -1660940110;
    private static final int dxato8ift = 311336932;

    public AnchorTapModule() {
        id_9188 = this;
    }



    @Override
    public void nt() {
        int var3 = 0;
        int var1 = -1487617266;
        var1 = Integer.rotateLeft(var1 * 1555201529, 9) ^ 1562191565;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 1202525723 ^ -985824144)));

        while (true) {
            switch (Integer.reverse(var2) ^ var1 ^ -985824144) {
                case -1732108017:
                    int var38 = Integer.rotateLeft(211677160 ^ var1, 4) + -1954698157;

                    try {
                        if ((9133243843548331607L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = Integer.reverse(var1 ^ 1202525723 ^ -985824144) + -1401892110 - -1401892110;
                    } catch (UnsupportedOperationException var4) {
                        var2 = Integer.reverse(var1 ^ 1202525723 ^ -985824144) ^ -1022755878 ^ -1022755878;
                    }

                    var3 += 3;
                    break;
                case -949532757:
                    int var36 = (Integer.rotateLeft(-1141122600 ^ var1, 10) + -941817757) * -1141122599;
                    var36 = (int)(-5333789884576338971L ^ var1 ^ -2753720063488113116L);
                    var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 1202525723 ^ -985824144)));
                    var3 -= 3;
                    break;
                case -692529983:
                    int var35 = Integer.rotateRight(-788404605 ^ var1, 13) + 1402505496;
                    var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 1202525723 ^ -985824144)));
                    var3 += 5;
                    break;
                case -537754199:
                    int var31 = (Integer.rotateLeft(1583668156 ^ var1, 14) - 1922317055) * 1583668157;
                    var2 = Integer.reverse(var1 ^ 465511608 ^ -985824144) ^ -1710881770 ^ -1710881770;
                    var31 = Integer.rotateRight(1425887271 ^ var1, 13) - 1326076916;
                    var31 = (int)(7215335854561938021L ^ var1 ^ -718702198889028203L);
                    var2 = Integer.reverse(var1 ^ 1860300603 ^ -985824144) + 463456421 - 463456421;
                    var31 = (int)(5597698539655213087L ^ var1 ^ -638628180812810609L);
                    var2 = (int)(Integer.reverse(var1 ^ 1202525723 ^ -985824144) ^ -6748622972026473675L ^ -6748622972026473675L);
                    var3 += 3;
                    break;
                case -473607205:
                    int var30 = (Integer.rotateLeft(597559224 ^ var1, 7) + 1417711235) * 597559225;
                    var2 = Integer.reverse(var1 ^ 1202525723 ^ -985824144) + 639380423 - 639380423;
                    break;
                case -300878994:
                    int var28 = (Integer.rotateLeft(-585863268 ^ var1, 14) - -908647649) * -585863267;
                    var28 = (int)(-4525344774552175107L ^ var1 ^ -9169880828361297996L);
                    var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 1202525723 ^ -985824144)));
                    break;
                case -138220663:
                    int var27 = (Integer.rotateRight(-1120580329 ^ var1, 10) - -305007356) * -1120580329;

                    try {
                        var3 -= 2;
                        if ((-2688059598379446605L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = Integer.reverse(var1 ^ 1202525723 ^ -985824144) + -405917211 - -405917211;
                    } catch (UnsupportedOperationException var6) {
                        var2 = (int)(Integer.reverse(var1 ^ 1202525723 ^ -985824144) ^ -2522294974305479384L ^ -2522294974305479384L);
                    }

                    var3 += 5;
                    break;
                case 614763000:
                    int var26 = Integer.rotateRight(-850700506 ^ var1, 12) - -528667435;
                    id_11226();
                    throw null;
                case 715064265:
                    int var24 = (Integer.rotateLeft(327474581 ^ var1, 5) - 1635021894) * 327474581;
                    var24 = (int)(-3371380104980272305L ^ var1 ^ 1882648792700293053L);
                    this.id_6722 = false;
                    this.id_9700 = false;
                    this.id_11227();
                    return;
                case 980283463:
                    int var22 = (Integer.rotateRight(-109483781 ^ var1, 18) + 974214560) * -109483781;
                    var2 = (int)(Integer.reverse(var1 ^ 1202525723 ^ -985824144) ^ -3500279368967861972L ^ -3500279368967861972L);
                    var22 = (Integer.rotateLeft(-462906856 ^ var1, 15) + -1391966173) * -462906855;
                    var3 += 4;
                    break;
                case 986842187:
                    int var19 = (Integer.rotateLeft(321170325 ^ var1, 5) - 1439589958) * 321170325;
                    var19 = (int)(-3344479453495104689L ^ var1 ^ -711424592665112835L);
                    var2 = Integer.reverse(var1 ^ 1202525723 ^ -985824144) + 931059355 - 931059355;
                    var19 = (Integer.rotateLeft(1582572700 ^ var1, 14) - 1888357919) * 1582572701;
                    var3 -= 4;
                    break;
                case 1096619771:
                    int var15 = (Integer.rotateLeft(-531989295 ^ var1, 15) + 761445514) * -531989295;
                    var15 = (int)(2519995903236172623L ^ var1 ^ 6388500219884595232L);
                    var2 = Integer.reverse(var1 ^ -1935548 ^ -985824144);
                    var15 = (Integer.rotateLeft(-595890123 ^ var1, 14) - -1219480154) * -595890123;
                    var15 = (int)(2218548418066049871L ^ var1 ^ 4710909358689062978L);
                    var2 = Integer.reverse(var1 ^ 1202525723 ^ -985824144) + -874646139 - -874646139;
                    var3 -= 2;
                    break;
                case 1202525723:
                    int var14 = (Integer.rotateRight(-576845966 ^ var1, 14) + -629111287) * -576845965;
                    if (Cls_834.id_0021()) {
                        var2 = (int)(Integer.reverse(var1 ^ 715064265 ^ -985824144) ^ -1740982965196482732L ^ -1740982965196482732L);
                    } else {
                        var2 = Integer.reverse(var1 ^ 614763000 ^ -985824144);
                    }
                    break;
                case 1559773314:
                    int var13 = Integer.rotateRight(-610323166 ^ var1, 14) + -1666904487;

                    try {
                        if ((-3064558800813093091L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = Integer.reverse(var1 ^ 1202525723 ^ -985824144);
                    } catch (UnsupportedOperationException var5) {
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 1202525723 ^ -985824144)));
                    }

                    var3++;
                    break;
                default:
                    int var10000 = Integer.rotateLeft(-1444892123 ^ var1, 8) - -1768738378;
                    var10000 = (int)(7733274400221621071L ^ var1 ^ -4233239501268747403L);
                    var2 = Integer.reverse(var1 ^ 1202525723 ^ -985824144) + -1673260956 - -1673260956;
            }
        }
    }

    @Override
    public void nc() {
        int var3 = 0;
        int var1 = 1683903200;
        var1 = Integer.rotateLeft(var1 * 700293105, 7) ^ 1140990977;
        int var2 = Integer.rotateLeft(var1 ^ -1285878623, 9) ^ 551435616 ^ 551435616;

        while (true) {
            var3 = Integer.rotateRight(var2, 9) ^ var1;
            if (var3 > -569934190) {
                if (var3 > -382379414) {
                    if (var3 > 275607930) {
                        if (var3 == 312983311) {
                            int var38 = Integer.rotateLeft(428958625 ^ var1, 6) + 486059962;
                            var38 = (int)(-2656053284651603121L ^ var1 ^ 7370284938651245462L);
                            Cls_834.id_0022();
                            var2 = Integer.rotateLeft(var1 ^ -1465068638, 9);
                            var3 += 3;
                            continue;
                        }

                        if (var3 == 538701966) {
                            int var10000 = Integer.rotateRight(478453871 ^ var1, 6) - 2020412588;
                            var2 = Integer.rotateLeft(var1 ^ -1606288899, 9);
                            var10000 = (Integer.rotateRight(-35609766 ^ var1, 18) + -1030658271) * -35609765;
                            var2 = Integer.rotateLeft(var1 ^ -904002611, 9) + -514638558 - -514638558;
                            var10000 = (Integer.rotateLeft(2034896853 ^ var1, 18) - -1269462522) * 2034896853;
                            var10000 = (int)(-4901990175920034993L ^ var1 ^ -4710621061770061280L);
                            var2 = Integer.rotateLeft(var1 ^ -1285878623, 9);
                            continue;
                        }
                    } else {
                        if (var3 == -200937566) {
                            int var44 = (Integer.rotateRight(519592731 ^ var1, 6) + -999250048) * 519592731;
                            var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 1224185461, 9)));
                            var44 = (Integer.rotateRight(-619402917 ^ var1, 14) + -1948376768) * -619402917;
                            var2 = (int)(Integer.rotateLeft(var1 ^ -1285878623, 9) ^ -841105840983276567L ^ -841105840983276567L);
                            var3 += 5;
                            continue;
                        }

                        if (var3 == 275607930) {
                            int var42 = (Integer.rotateRight(1154675447 ^ var1, 11) - 1508444964) * 1154675447;
                            var2 = Integer.rotateLeft(var1 ^ 625582069, 9) ^ 401577573 ^ 401577573;
                            var42 = Integer.rotateRight(-989109466 ^ var1, 11) - -524377899;

                            try {
                                var3 -= 2;
                                if ((5778743528042493511L ^ var1 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var2 = Integer.rotateLeft(var1 ^ -1285878623, 9);
                            } catch (UnsupportedOperationException var4) {
                                var2 = Integer.rotateLeft(var1 ^ -1285878623, 9) ^ -842694535 ^ -842694535;
                            }

                            var3 -= 5;
                            continue;
                        }

                        int var40 = Integer.rotateLeft(1060111501 ^ var1, 10) - -1423037362;
                        var40 = (int)(-179393361582167217L ^ var1 ^ -6336420527250843948L);
                    }
                } else {
                    if (var3 == -500357611) {
                        int var53 = (Integer.rotateRight(133024955 ^ var1, 3) + -97949216) * 133024955;
                        var2 = (int)(Integer.rotateLeft(var1 ^ 327785716, 9) ^ 6116187432169475474L ^ 6116187432169475474L);
                        var53 = (Integer.rotateLeft(1144311677 ^ var1, 11) - 1187168094) * 1144311677;
                        var53 = (int)(-8753201897573913777L ^ var1 ^ 4607326567259480285L);
                        var53 = (int)(6627204813055421675L ^ var1 ^ -2151397457837090272L);
                        var2 = (int)(Integer.rotateLeft(var1 ^ 2138866148, 9) ^ -3399431138096984189L ^ -3399431138096984189L);
                        var53 = (int)(-6599374245314808227L ^ var1 ^ 6727618079005402373L);
                        var2 = Integer.rotateLeft(var1 ^ -1285878623, 9) ^ 917972630 ^ 917972630;
                        var3 += 3;
                        continue;
                    }

                    if (var3 == -466316086) {
                        int var49 = (Integer.rotateLeft(-195293315 ^ var1, 17) - -1685880994) * -195293315;
                        var49 = (int)(3958278419423488847L ^ var1 ^ -4616045469595222004L);
                        var2 = Integer.rotateLeft(var1 ^ -980270724, 9) ^ 1796058691 ^ 1796058691;
                        var49 = Integer.rotateRight(1037865135 ^ var1, 10) - -2112674708;
                        var2 = Integer.rotateLeft(var1 ^ -1285878623, 9) ^ 1675288779 ^ 1675288779;
                        var49 = Integer.rotateLeft(309786984 ^ var1, 5) + 1086706387;
                        var3 += 2;
                        continue;
                    }

                    int var46 = Integer.rotateLeft(-1971578776 ^ var1, 4) + -916155437;
                    if (var3 == -382379414) {
                        var46 = Integer.rotateRight(1204875343 ^ var1, 11) - -1230325556;
                        var2 = Integer.rotateLeft(var1 ^ 1237670213, 9) + 1136153689 - 1136153689;
                        var46 = Integer.rotateLeft(2138224224 ^ var1, 18) + 1933685979;

                        try {
                            var3 += 2;
                            if ((-7302206608664137855L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = Integer.rotateLeft(var1 ^ -1285878623, 9) + 909678915 - 909678915;
                        } catch (ArithmeticException var5) {
                            var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -1285878623, 9)));
                        }

                        var3 -= 3;
                        continue;
                    }
                }
            } else if (var3 > -1465068638) {
                if (var3 > -1048280237) {
                    if (var3 == -882110701) {
                        int var61 = (Integer.rotateRight(1885842779 ^ var1, 17) + -1595171520) * 1885842779;
                        var2 = (int)(Integer.rotateLeft(var1 ^ -1812334801, 9) ^ -6598398028822950484L ^ -6598398028822950484L);
                        var61 = Integer.rotateLeft(480275908 ^ var1, 6) - 2076895735;
                        var61 = (int)(-705729969212041060L ^ var1 ^ -9089733844728397384L);
                        var2 = Integer.rotateLeft(var1 ^ -525668269, 9) ^ 1695066558 ^ 1695066558;
                        var61 = (int)(4388055872982529153L ^ var1 ^ -120933280032369638L);
                        var2 = (int)(Integer.rotateLeft(var1 ^ -1285878623, 9) ^ -5527661139700431136L ^ -5527661139700431136L);
                        var3 += 2;
                        continue;
                    }

                    if (var3 == -569934190) {
                        int var59 = Integer.rotateRight(-265434770 ^ var1, 17) - 434701197;
                        var2 = Integer.rotateLeft(var1 ^ -1285878623, 9) ^ -1411569899 ^ -1411569899;
                        var59 = Integer.rotateRight(1825147939 ^ var1, 16) + 818255736;
                        var3 -= 5;
                        continue;
                    }

                    int var58 = (Integer.rotateRight(507970578 ^ var1, 6) + -1359536791) * 507970579;
                } else {
                    if (var3 == -1285878623) {
                        int var70 = Integer.rotateLeft(1251194597 ^ var1, 12) - 205571318;
                        var70 = (int)(-8637595293659632817L ^ var1 ^ -3692807545984336493L);
                        if (!id_9440()) {
                            try {
                                var3++;
                                if ((-2032386613853921127L ^ var1 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 312983311, 9)));
                            } catch (IllegalArgumentException var6) {
                                var2 = Integer.rotateLeft(var1 ^ 312983311, 9) + 718335588 - 718335588;
                            }
                        } else {
                            var70 = (int)(-8358269857532342519L ^ var1 ^ 1640072706507716051L);
                            var2 = Integer.rotateLeft(var1 ^ -1641059067, 9);
                            var70 = (int)(-5110671760553244942L ^ var1 ^ -8986874202635968521L);
                            var2 = Integer.rotateLeft(var1 ^ -1465068638, 9) + 1274557379 - 1274557379;
                        }
                        continue;
                    }

                    if (var3 == -1048280237) {
                        int var67 = Integer.rotateRight(-1328765662 ^ var1, 9) + 1831181913;
                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 1250430779, 9)));
                        var67 = (Integer.rotateLeft(1592104376 ^ var1, 14) + -2111127421) * 1592104377;
                        var67 = (int)(5935998711323237436L ^ var1 ^ 3724920552349960464L);
                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -1285878623, 9)));
                        var3 -= 5;
                        continue;
                    }

                    int var65 = (Integer.rotateLeft(1029317497 ^ var1, 10) + 1917315810) * 1029317497;
                    var65 = (int)(-6600075575497905L ^ var1 ^ -1731489908264513024L);
                }
            } else {
                if (var3 == -1990845924) {
                    int var79 = Integer.rotateLeft(1641238596 ^ var1, 15) - -587966601;
                    var2 = Integer.rotateLeft(var1 ^ -1343662315, 9) + 1697120407 - 1697120407;
                    var79 = (Integer.rotateRight(1930378239 ^ var1, 17) - -214572260) * 1930378239;
                    var79 = (int)(8205891961186856089L ^ var1 ^ -6631854747016671725L);
                    var2 = Integer.rotateLeft(var1 ^ -1285878623, 9) + 1742435694 - 1742435694;
                    var3 -= 3;
                    continue;
                }

                if (var3 == -1589534177) {
                    int var77 = Integer.rotateRight(-851348693 ^ var1, 12) + -548761232;
                    var2 = (int)(Integer.rotateLeft(var1 ^ -242116935, 9) ^ -6123468524688233576L ^ -6123468524688233576L);
                    var77 = (Integer.rotateRight(1695545911 ^ var1, 15) - 1095560164) * 1695545911;
                    var2 = Integer.rotateLeft(var1 ^ -1285878623, 9) + 1669375439 - 1669375439;
                    var3 -= 5;
                    continue;
                }

                if (var3 == -1465068638) {
                    int var76 = Integer.rotateRight(492633422 ^ var1, 6) - -1834988627;
                    id_11228(this);
                    this.id_6722 = false;
                    this.id_9700 = false;
                    return;
                }
            }

            int var74 = (Integer.rotateLeft(637964669 ^ var1, 7) - -1624687266) * 637964669;
            var74 = (int)(-1966877592475342001L ^ var1 ^ -8939501111870987079L);
            var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -1285878623, 9)));
        }
    }

    private static class_3965 id_11229(class_2338 var0, Cls_670 var1, boolean var2) {
        int var3 = 1568562701;
        var3 = Integer.rotateLeft(var3 * -1510549631, 5) ^ -1438820899;
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 16);
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ -1858836065;
        if ((var4 ^ var3) != -1858836065) {
            int var10000 = (-867551342 ^ var3) - -852096888;
        }

        return Cls_187.id_3587(var0, var1, var2);
    }

    private static class_3965 id_3476(AnchorTapModule var0) {
        int var1 = -36103572;
        var1 = Integer.rotateLeft(var1 * -1193994229, 20) ^ 752885035;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 11);
        int var2 = var1 ^ 1974181665;
        if ((var2 ^ var1) != 1974181665) {
            int var10000 = (-2005760691 ^ var1) + -1745954514;
        }

        return var0.Cls_625();
    }

    private static CallSite t3r4v2p3go0(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ rvut7tx ^ var1.hashCode()) + var5 + dxato8ift + var8 ^ rvut7tx, 28) + dxato8ift);
            }

            String[] var9 = tvsairn4ou0gpv(new String(var7));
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

    private static String[] tvsairn4ou0gpv(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_10324(Cls_214 var0) {
        int var1 = -42298316;
        var1 = Integer.rotateLeft(var1 * -385505665, 11) ^ -26416735;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 10);
        int var2 = var1 ^ -1759804754;
        if ((var2 ^ var1) != -1759804754) {
            int var10000 = (1784747674 ^ var1) - 269329733;
        }

        return var0.id_0179();
    }

    public boolean id_11230() {
        int var3 = 1173953847;
        var3 = Integer.rotateLeft(var3 * 814988753, 17) ^ -516156711;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 12);
        int var4 = var3 ^ -2075405569;
        if ((var4 ^ var3) != -2075405569) {
            int var10000 = (-1045246008 ^ var3) - 2124021498;
        }

        if (id_6140()) {
            throw null;
        } else if (!this.id_0007() || mc.field_1724 == null || mc.field_1687 == null || mc.field_1755 != null) {
            return false;
        } else if (this.id_11218 == Cls_423.id_7171 && !this.id_9700) {
            return mc.field_1690.field_1904.method_1434() && mc.field_1765 instanceof class_3965 var1
                ? id_11231(mc.field_1687.method_8320(id_11232(var1)), class_2246.field_23152)
                : false;
        } else {
            return true;
        }
    }

    public static AnchorTapModule id_7981() {
        int var0 = Cls_360.id_6324(1836643617);
        int var1 = var0 ^ 996397855;
        if ((var1 ^ var0) != 996397855) {
            int var10000 = (Integer.rotateRight(1444619838 ^ var0, 13) - 1906786493) * 1444619839;
        }

        return id_9188;
    }

    private static String Cls_825(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 1443814925;
            var6 = Integer.rotateLeft(var6 * 1105332821, 25) ^ 1894784223;
            var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
            var6 = Integer.rotateLeft(var1 ^ var6, 29);
            int var7 = var6 ^ -2146551233;
            if ((var7 ^ var6) != -2146551233) {
                int var10000 = (-704584654 ^ var6) - -33421435;
            }

            if ((731 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -856415367) + id_9950 ^ Integer.reverse(var2 + var5 * -1375161171), 11) - id_9764);
        }

        return new String(var4);
    }

    private class_3965 Cls_625() {
        if (this.Cls_205 == null) {
            return null;
        } else if (this.id_6941 != null && this.Cls_205.equals(this.id_6941.method_17777())) {
            class_243 var1 = this.id_6941.method_17784();
            double var2 = this.id_11233(var1.field_1352, this.Cls_205.method_10263() + 0.15, this.Cls_205.method_10263() + 0.85);
            double var4 = this.id_11233(var1.field_1351, this.Cls_205.method_10264() + 0.15, this.Cls_205.method_10264() + 0.95);
            double var6 = this.id_11233(var1.field_1350, this.Cls_205.method_10260() + 0.15, this.Cls_205.method_10260() + 0.85);
            return new class_3965(new class_243(var2, var4, var6), this.id_6941.method_17780(), this.Cls_205, false);
        } else {
            return new class_3965(class_243.method_24953(this.Cls_205), class_2350.field_11036, this.Cls_205, false);
        }
    }

    private static boolean id_3064(Cls_214 var0) {
        int var1 = -740803472;
        var1 = Integer.rotateLeft(var1 * -91307527, 25) ^ -508985862;
        int var2 = var1 ^ -1665937991;
        if ((var2 ^ var1) != -1665937991) {
            int var10000 = (1332474313 ^ var1) - -1442194804;
        }

        return var0.id_0179();
    }

    private void id_11234() {
        int var4 = Cls_360.id_6324(-1088634559);
        var4 = System.identityHashCode(this) ^ var4;
        int var5 = var4 ^ -104749179;
        if ((var5 ^ var4) != -104749179) {
            int var10000 = Integer.rotateLeft(1188914884 ^ var4, 11) - -1725099785;
        }

        id_7980(this);
        if (this.Cls_205 == null) {
            id_11235(this);
        } else {
            class_2680 var1 = id_3358(mc.field_1687, this.Cls_205);
            if (!var1.method_27852(class_2246.field_23152)) {
                if (this.Cls_118 && this.id_10111.id_0179()) {
                    this.id_10307();
                } else {
                    id_5505(this);
                }
            } else if (this.Cls_118) {
                if (++this.id_11222 > (Integer.reverse(1009576345) ^ -1718143948)) {
                    this.id_11227();
                } else {
                    this.id_11236();
                }
            } else {
                int var2 = (Integer)var1.method_11654(class_4969.field_23153);
                if (this.id_7231 && var2 == 0) {
                    if (++this.id_11222 <= -1381767741 - -1381767749) {
                        this.id_11236();
                        return;
                    }

                    this.id_7231 = false;
                    this.id_11222 = 0;
                } else if (var2 > 0) {
                    this.id_7231 = false;
                    this.id_11222 = 0;
                }

                if (!id_3064(this.id_11217) || !id_10087(this)) {
                    if (var2 == 0) {
                        int var6 = id_6800(this, class_1802.field_8801);
                        if (var6 == -1) {
                            this.id_11227();
                        } else {
                            id_11237(this, Cls_700.id_9090, var6, id_3476(this), null, false);
                        }
                    } else {
                        int var3 = Cls_509(this);
                        if (var3 == -1) {
                            this.id_11227();
                        } else {
                            this.id_11238(Cls_700.Cls_115, var3, id_11239(this), null, !id_10324(this.id_10111));
                        }
                    }
                }
            }
        }
    }

    private boolean id_3646() {
        try {
            int var8 = 1930669744;
            var8 = Integer.rotateLeft(var8 * 2048876507, 8) ^ -2077708876;
            var8 = System.identityHashCode(this) ^ var8;
            int var9 = var8 ^ 1425778297;
            if ((var9 ^ var8) != 1425778297) {
                int var10000 = (669518025 ^ var8) + 56139838;
            }

            if ((227 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var10) {
            throw null;
        }

        class_2338[] var1 = this.id_11240();
        if (var1.length == 0) {
            int var17 = 0;
            if (Cls_834.id_0661() == 0) {
                var17 = 0 ^ '\u89CE';
            }

            return var17 != 0;
        } else {
            for (class_2338 var5 : var1) {
                if (id_2329(var5)) {
                    return false;
                }
            }

            int var11 = this.id_11241(class_1802.field_8281);
            if (var11 == -1) {
                id_11242(this);
                return true;
            }

            for (class_2338 var6 : var1) {
                if (Cls_799(mc.field_1687.method_8320(var6))) {
                    class_3965 var7 = id_11229(var6, Cls_670.id_1792, false);
                    if (var7 == null) {
                        var7 = id_11243(var6, Cls_670.id_3611, false);
                    }

                    if (var7 != null) {
                        id_11244(this, Cls_700.id_0076, var11, var7, var6, false);
                        return true;
                    }
                }
            }

            id_11245(this);
            return true;
        }
    }

    private void id_8555() {
        try {
            int var3 = -1132018746;
            var3 = Integer.rotateLeft(var3 * 211598467, 10) ^ -574958021;
            var3 = System.identityHashCode(this) ^ var3;
            int var4 = var3 ^ 1925288425;
            if ((var4 ^ var3) != 1925288425) {
                int var10000 = (-834186705 ^ var3) + 427424351;
            }

            if ((759 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (mc.field_1765 instanceof class_3965 var1 && mc.field_1687.method_8320(var1.method_17777()).method_27852(class_2246.field_23152)) {
            if (!(Cls_187.id_3562(id_11246(var1)) > id_11247(Integer.reverse(1419882546) ^ 236815658))) {
                this.Cls_205 = id_11248(var1).method_10062();
                this.id_6941 = this.id_1030(var1);
                this.id_11221 = mc.field_1724.method_31548().field_7545;
                this.id_9700 = true;
                this.id_11218 = Cls_423.id_7172;
                this.id_11234();
            }
        }
    }

    private void id_11249() {
        int var3 = 560508251;
        var3 = Integer.rotateLeft(var3 * -1098114089, 8) ^ 1521088890;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = var3 ^ -1637133458;
        if ((var4 ^ var3) != -1637133458) {
            int var10000 = (-1090257355 ^ var3) - -630028430;
        }

        if (id_9050()) {
            throw null;
        }

        if (mc.field_1724 != null
            && mc.field_1687 != null
            && mc.field_1761 != null
            && this.id_10192 != null
            && this.id_11219 != null
            && this.id_5768 >= 0
            && this.id_5768 <= -1255167722 + 1255167730) {
            id_0432.id_3490(this.id_5768);
            boolean var1 = Cls_768.id_4385;
            Cls_768.id_4385 = true;

            try {
                id_6627(this::id_11250);
                mc.field_1724.method_6104(class_1268.field_5808);
            } finally {
                Cls_768.id_4385 = var1;
            }

            if (this.id_8735 != null) {
                Cls_187.id_3574.put(this.id_8735, System.currentTimeMillis());
            }

            if (this.id_10192 == Cls_700.id_9090) {
                this.id_7231 = true;
                this.id_11222 = 0;
            } else if (this.id_10192 == Cls_700.Cls_115) {
                this.Cls_118 = true;
                this.id_11222 = 0;
            }

            this.id_11218 = Cls_423.id_0806;
        } else {
            this.id_11227();
        }
    }

    private void id_11238(Cls_700 var1, int var2, class_3965 var3, class_2338 var4, boolean var5) {
        int var8 = 0;
        int var6 = 930535931;
        var6 = Integer.rotateLeft(var6 * 199124063, 21) ^ 667222357;
        var6 = System.identityHashCode(this) ^ var6;
        var6 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var6;
        int var7 = (int)((var6 ^ 681436863 ^ -839777210) + -839777210 ^ 7314466699636963205L ^ 7314466699636963205L);

        while (true) {
            var8 = var7 - -839777210 ^ -839777210 ^ var6;
            if (var8 > -83356609) {
                if (var8 > 681436863) {
                    if (var8 > 1453448703) {
                        if (var8 == 1650097306) {
                            int var54 = Integer.rotateLeft(-1261386524 ^ var6, 9) - -375032105;
                            var7 = (var6 ^ -1097194324 ^ -839777210) + -839777210 ^ 1964249436 ^ 1964249436;
                            var54 = Integer.rotateRight(-118184249 ^ var6, 18) - 704500052;
                            var7 = (var6 ^ 681436863 ^ -839777210) + -839777210;
                            var8 -= 5;
                            continue;
                        }

                        if (var8 == 1810316414) {
                            int var50 = Integer.rotateLeft(-562390943 ^ var6, 14) + -181005574;
                            var50 = (int)(2073967397837269839L ^ var6 ^ -7941953794408344511L);
                            id_0957();
                            var50 = (int)(1577320351739694338L ^ var6 ^ 8390681452926436886L);
                            var7 = (var6 ^ -1425555576 ^ -839777210) + -839777210 + -590749096 - -590749096;
                            var50 = (int)(-5701253977305324882L ^ var6 ^ -2729915374459237357L);
                            var7 = (var6 ^ 2173862 ^ -839777210) + -839777210 + 356197845 - 356197845;
                            var8 += 3;
                            continue;
                        }

                        int var10000 = (Integer.rotateRight(2123792023 ^ var6, 18) - 1486287748) * 2123792023;
                        if (var8 == 1927786455) {
                            var10000 = (Integer.rotateRight(1149223570 ^ var6, 11) + 1339436777) * 1149223571;
                            var7 = (var6 ^ -99535751 ^ -839777210) + -839777210 + -121511877 - -121511877;
                            var10000 = Integer.rotateRight(-414592377 ^ var6, 15) - 105782676;
                            var10000 = (int)(-1430185163008930165L ^ var6 ^ 1236003974317897116L);
                            var7 = Integer.reverse(Integer.reverse((var6 ^ 681436863 ^ -839777210) + -839777210));
                            continue;
                        }
                    } else {
                        if (var8 == 1012736587) {
                            int var61 = (Integer.rotateLeft(1223921085 ^ var6, 12) - -639907554) * 1223921085;
                            var61 = (int)(-8484461189658252465L ^ var6 ^ -5012362236803892909L);

                            try {
                                var8 -= 2;
                                if ((215910605444128987L ^ var6 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var7 = (var6 ^ 681436863 ^ -839777210) + -839777210 + -565237346 - -565237346;
                            } catch (NoSuchElementException var10) {
                                var7 = (var6 ^ 681436863 ^ -839777210) + -839777210 ^ 358568793 ^ 358568793;
                            }

                            var8--;
                            continue;
                        }

                        if (var8 == 1196673308) {
                            int var58 = (Integer.rotateRight(-1681120842 ^ var6, 6) - -501894075) * -1681120841;
                            var7 = (int)((var6 ^ 98713886 ^ -839777210) + -839777210 ^ 1177682704214269885L ^ 1177682704214269885L);
                            var58 = (Integer.rotateLeft(-1285024459 ^ var6, 9) - -1107808090) * -1285024459;
                            var58 = (int)(8204075314911177551L ^ var6 ^ -8403572756213838236L);
                            var7 = (var6 ^ 681436863 ^ -839777210) + -839777210;
                            var8 += 2;
                            continue;
                        }

                        if (var8 == 1453448703) {
                            int var56 = (Integer.rotateLeft(1610541885 ^ var6, 14) - -1539564642) * 1610541885;
                            var56 = (int)(-7112233844554273969L ^ var6 ^ 8606523036364478281L);

                            try {
                                var7 = (var6 ^ 681436863 ^ -839777210) + -839777210 ^ -153414164 ^ -153414164;
                            } catch (NoSuchElementException var9) {
                                var7 = (int)((var6 ^ 681436863 ^ -839777210) + -839777210 ^ 8147752048553509918L ^ 8147752048553509918L);
                            }

                            var8 += 5;
                            continue;
                        }
                    }
                } else if (var8 > 246831722) {
                    if (var8 == 301858040) {
                        int var72 = (Integer.rotateLeft(2015770493 ^ var6, 18) - -1862379682) * 2015770493;
                        var72 = (int)(-5002204785276556465L ^ var6 ^ -3463123964988434184L);
                        var72 = (int)(-2972948300712259553L ^ var6 ^ 1440021927930888362L);
                        var7 = (var6 ^ 681436863 ^ -839777210) + -839777210 + -610198661 - -610198661;
                        continue;
                    }

                    if (var8 == 385005789) {
                        int var68 = Integer.rotateLeft(753548704 ^ var6, 8) + 1958417819;
                        var7 = (var6 ^ 983180684 ^ -839777210) + -839777210 + 1296032126 - 1296032126;
                        var68 = (Integer.rotateRight(284149687 ^ var6, 5) - 291950180) * 284149687;
                        var7 = (int)((var6 ^ 878336555 ^ -839777210) + -839777210 ^ 3154556177646295286L ^ 3154556177646295286L);
                        var68 = (Integer.rotateLeft(2130873213 ^ var6, 18) - 1705804638) * 2130873213;
                        var68 = (int)(-4778278247163696305L ^ var6 ^ -5192506221898705231L);
                        var7 = (var6 ^ 681436863 ^ -839777210) + -839777210 ^ -1487141043 ^ -1487141043;
                        var8 -= 5;
                        continue;
                    }

                    if (var8 == 681436863) {
                        int var63 = Integer.rotateLeft(-546591511 ^ var6, 14) + 308776818;
                        var63 = (int)(2150753407270710095L ^ var6 ^ -515518008874396061L);
                        if (Cls_834.id_0021()) {
                            var7 = (var6 ^ -1414033957 ^ -839777210) + -839777210;
                            var63 = Integer.rotateLeft(-1658065267 ^ var6, 6) - 212828750;
                            var63 = (int)(6888608230366571343L ^ var6 ^ 8939789408789926627L);
                            var7 = (var6 ^ 2173862 ^ -839777210) + -839777210;
                        } else {
                            var63 = (int)(8001810313432047398L ^ var6 ^ -5378541593908513847L);
                            var7 = (var6 ^ 1810316414 ^ -839777210) + -839777210 ^ -813076673 ^ -813076673;
                        }
                        continue;
                    }
                } else {
                    if (var8 == 2173862) {
                        int var77 = (Integer.rotateRight(1126627702 ^ var6, 11) - 638964869) * 1126627703;
                        if (var2 >= 0) {
                            var77 = (int)(1095355420100693624L ^ var6 ^ 762858205080957879L);
                            var7 = Integer.reverse(Integer.reverse((var6 ^ -392331404 ^ -839777210) + -839777210));
                            var8++;
                        } else {
                            var7 = (var6 ^ 625601869 ^ -839777210) + -839777210 + 1932679573 - 1932679573;
                            var77 = Integer.rotateLeft(741646021 ^ var6, 8) - 1589434646;
                            var77 = (int)(-1259265203425186993L ^ var6 ^ -7169586458314379043L);
                            var7 = Integer.reverse(Integer.reverse((var6 ^ -1232423316 ^ -839777210) + -839777210));
                            var8 -= 5;
                        }
                        continue;
                    }

                    if (var8 == 246831722) {
                        int var75 = Integer.rotateRight(-1622944977 ^ var6, 6) - 1301557740;
                        var75 = (int)(6548196746044030361L ^ var6 ^ 4687827295289022574L);
                        var7 = (var6 ^ 681436863 ^ -839777210) + -839777210 + 1299859307 - 1299859307;
                        var8++;
                        continue;
                    }
                }
            } else if (var8 > -1232423316) {
                if (var8 > -980467074) {
                    if (var8 == -392331404) {
                        int var87 = Integer.rotateLeft(-1954809952 ^ var6, 4) + -396321893;
                        if (var2 > -1780677892 - -1780677900) {
                            try {
                                var8 -= 3;
                                if ((7740875547362230879L ^ var6 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var7 = (var6 ^ -1232423316 ^ -839777210) + -839777210 + -1343629478 - -1343629478;
                            } catch (ArithmeticException var12) {
                                var7 = (var6 ^ -1232423316 ^ -839777210) + -839777210 + -186541873 - -186541873;
                            }

                            var8 += 3;
                        } else {
                            var87 = (int)(4660803765917616168L ^ var6 ^ -155011249867379572L);
                            var7 = (var6 ^ -1196325965 ^ -839777210) + -839777210 ^ 36606470 ^ 36606470;
                        }
                        continue;
                    }

                    if (var8 == -201351752) {
                        int var84 = Integer.rotateRight(1842989159 ^ var6, 16) - 1371333556;
                        if (!Cls_834.id_0021()) {
                            var84 = (int)(-1141424006156913485L ^ var6 ^ 5522294264593141120L);
                            var7 = (int)((var6 ^ 1556560422 ^ -839777210) + -839777210 ^ 8028975601928120449L ^ 8028975601928120449L);
                            var84 = (int)(-8988437531834259247L ^ var6 ^ -5615770180911846572L);
                            var7 = Integer.reverse(Integer.reverse((var6 ^ 1810316414 ^ -839777210) + -839777210));
                            var8 -= 4;
                        } else {
                            try {
                                if ((-7445685705919229191L ^ var6 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var7 = Integer.reverse(Integer.reverse((var6 ^ 2173862 ^ -839777210) + -839777210));
                            } catch (IllegalArgumentException var13) {
                                var7 = (var6 ^ 2173862 ^ -839777210) + -839777210;
                            }

                            var8 -= 4;
                        }
                        continue;
                    }

                    if (var8 == -83356609) {
                        int var81 = (Integer.rotateLeft(-1603347076 ^ var6, 7) - 1909092671) * -1603347075;
                        var7 = (var6 ^ -1385333560 ^ -839777210) + -839777210 + -378334383 - -378334383;
                        var81 = Integer.rotateRight(587570854 ^ var6, 7) - 1108071765;
                        var81 = (int)(899239952213070423L ^ var6 ^ -8754590528285592284L);
                        var7 = (var6 ^ 681436863 ^ -839777210) + -839777210;
                        var8--;
                        continue;
                    }
                } else {
                    if (var8 == -1196325965) {
                        int var94 = Integer.rotateLeft(2066820452 ^ var6, 18) - -279830953;
                        if (var3 == null) {
                            var7 = Integer.reverse(Integer.reverse((var6 ^ -1232423316 ^ -839777210) + -839777210));
                            var8 += 4;
                        } else {
                            var7 = (var6 ^ 500756038 ^ -839777210) + -839777210;
                            var94 = Integer.rotateLeft(-2069198496 ^ var6, 3) + 352600539;
                            var7 = (var6 ^ -1534718769 ^ -839777210) + -839777210 + -685476877 - -685476877;
                        }
                        continue;
                    }

                    if (var8 == -980467074) {
                        int var90 = Integer.rotateLeft(715692645 ^ var6, 8) - 784879990;
                        var90 = (int)(-1722006354285761713L ^ var6 ^ -7655975218070389275L);
                        var90 = (int)(7483319569758591L ^ var6 ^ -3358289116032029212L);
                        var7 = (var6 ^ -1617396533 ^ -839777210) + -839777210 + -615177052 - -615177052;
                        var90 = (int)(-3412189873935070057L ^ var6 ^ 1420339669182712987L);
                        var7 = (int)((var6 ^ 681436863 ^ -839777210) + -839777210 ^ 243850337769591916L ^ 243850337769591916L);
                        continue;
                    }

                    int var89 = Integer.rotateRight(145880099 ^ var6, 4) + 300560248;
                }
            } else if (var8 > -1833698508) {
                if (var8 == -1609634110) {
                    int var99 = Integer.rotateLeft(1936838884 ^ var6, 17) - -14292265;

                    try {
                        var8 -= 4;
                        if ((6624042464994380253L ^ var6 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var7 = (int)((var6 ^ 681436863 ^ -839777210) + -839777210 ^ 9129576613192911550L ^ 9129576613192911550L);
                    } catch (UnsupportedOperationException var11) {
                        var7 = Integer.reverse(Integer.reverse((var6 ^ 681436863 ^ -839777210) + -839777210));
                    }

                    var8++;
                    continue;
                }

                if (var8 == -1534718769) {
                    int var97 = Integer.rotateLeft(760211021 ^ var6, 8) - -2130017650;
                    var97 = (int)(-1153686282995176625L ^ var6 ^ 7894954295239930411L);
                    this.id_10192 = var1;
                    this.id_5768 = var2;
                    this.id_11219 = var3;
                    this.id_8735 = var4;
                    this.id_11220 = var5;
                    this.id_11218 = Cls_423.Cls_405;
                    return;
                }

                if (var8 == -1232423316) {
                    int var96 = Integer.rotateLeft(-1904527292 ^ var6, 4) - 1162440567;
                    id_10174(this);
                    return;
                }
            } else {
                if (var8 == -2077281167) {
                    int var105 = (Integer.rotateRight(1647496566 ^ var6, 15) - -393969531) * 1647496567;
                    var7 = (var6 ^ 681436863 ^ -839777210) + -839777210;
                    var105 = Integer.rotateRight(-1526678517 ^ var6, 7) + -9149296;
                    var8--;
                    continue;
                }

                if (var8 == -1833698508) {
                    int var101 = (Integer.rotateRight(863486675 ^ var6, 9) + 1071527624) * 863486675;
                    var7 = (var6 ^ -280345765 ^ -839777210) + -839777210;
                    var101 = (Integer.rotateLeft(-724898959 ^ var6, 13) + -923786774) * -724898959;
                    var101 = (int)(1619120259427789647L ^ var6 ^ 8640300033569816865L);
                    var7 = (var6 ^ 681436863 ^ -839777210) + -839777210 + 352315756 - 352315756;
                    var101 = (Integer.rotateLeft(-132175428 ^ var6, 18) - 270773503) * -132175427;
                    continue;
                }
            }

            int var100 = Integer.rotateRight(481552547 ^ var6, 6) + 2116471544;
            var7 = (int)((var6 ^ 681436863 ^ -839777210) + -839777210 ^ -2956291199628624107L ^ -2956291199628624107L);
        }
    }

    private void id_10307() {
        int var1 = this.id_11241(class_1802.field_23141);
        if (var1 == -1) {
            this.id_11227();
        } else {
            class_3965 var2 = Cls_187.id_3587(this.Cls_205, Cls_670.id_1792, false);
            if (var2 == null) {
                var2 = Cls_187.id_3587(this.Cls_205, Cls_670.id_3611, false);
            }

            if (var2 == null) {
                if (++this.id_11222 > 8) {
                    this.id_11227();
                } else {
                    this.id_11236();
                }
            } else {
                this.id_11238(Cls_700.id_8457, var1, var2, this.Cls_205, true);
            }
        }
    }

    private int id_11251() {
        int var1 = 0;
        int var2 = 0;
        int var3 = 0;
        int var6 = 0;
        int var4 = 1988126451;
        var4 = Integer.rotateLeft(var4 * 820287021, 11) ^ 866516296;
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 24);
        int var5 = var4 - 1460671084 + 819699106 - 819699106;

        while (true) {
            var6 = var4 - var5;
            switch (var6 & 15) {
                case 0:
                    if (var6 == -1134408944) {
                        int var123 = (Integer.rotateLeft(631253969 ^ var4, 7) + -1832718966) * 631253969;
                        var123 = (int)(-1796226052040365233L ^ var4 ^ -673143995832441868L);
                        var5 = (int)(var4 - -436512681 ^ 657697064172392525L ^ 657697064172392525L);
                        var123 = (Integer.rotateLeft(-1355913072 ^ var4, 8) + 989612203) * -1355913071;
                        var123 = (int)(4900530535336001507L ^ var4 ^ -6886742824388057643L);
                        var5 = (int)(var4 - 1460671084 ^ -4428265526740002026L ^ -4428265526740002026L);
                        var6 += 2;
                        continue;
                    }
                    break;
                case 1:
                    if (var6 == 161999137) {
                        int var118 = (Integer.rotateLeft(1445397592 ^ var4, 13) + 1930896867) * 1445397593;
                        var5 = (int)(var4 - 1042059797 ^ -213119938734440784L ^ -213119938734440784L);
                        var118 = (Integer.rotateLeft(1534884861 ^ var4, 14) - 410034910) * 1534884861;
                        var118 = (int)(-7363713319425479857L ^ var4 ^ 6264651230131822156L);
                        var5 = Integer.reverse(Integer.reverse(var4 - -1143855009));
                        var118 = (Integer.rotateRight(-575773326 ^ var4, 14) + -595859447) * -575773325;
                        var5 = var4 - 1460671084;
                        var6 += 2;
                        continue;
                    }

                    if (var6 == -933439439) {
                        int var117 = (Integer.rotateLeft(1197102356 ^ var4, 11) - -1471288153) * 1197102357;

                        try {
                            if ((3630856966327195201L ^ var4 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var5 = var4 - 1460671084 ^ -642421690 ^ -642421690;
                        } catch (NoSuchElementException var8) {
                            var5 = var4 - 1460671084 ^ 1749682928 ^ 1749682928;
                        }
                        continue;
                    }

                    if (var6 == 924497425) {
                        int var115 = Integer.rotateRight(1579693550 ^ var4, 14) - 1799104269;
                        var5 = var4 - -184315171 + 939286612 - 939286612;
                        var115 = Integer.rotateRight(1229655143 ^ var4, 12) - -462151756;

                        try {
                            var5 = Integer.reverse(Integer.reverse(var4 - 1460671084));
                        } catch (ArithmeticException var9) {
                            var5 = Integer.reverse(Integer.reverse(var4 - 1460671084));
                        }
                        continue;
                    }
                    break;
                case 2:
                    if (var6 == -855232398) {
                        int var112 = Integer.rotateLeft(1063756996 ^ var4, 10) - -1310027017;
                        var2++;
                        var112 = (int)(3330649052941249216L ^ var4 ^ 5919239162655404448L);
                        var5 = var4 - 1044635637 + -301290591 - -301290591;
                        var112 = (int)(-1958912807208935166L ^ var4 ^ -1500626656327211920L);
                        var5 = (int)(var4 - 2074160485 ^ 2076697973964063172L ^ 2076697973964063172L);
                        continue;
                    }

                    if (var6 == 263840882) {
                        int var110 = (Integer.rotateLeft(1178216724 ^ var4, 11) - -2056742745) * 1178216725;
                        var5 = var4 - 307972038 + 705930669 - 705930669;
                        var110 = (Integer.rotateRight(1872158199 ^ var4, 16) - -2019393500) * 1872158199;

                        try {
                            var6--;
                            if ((-812864135446864729L ^ var4 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var5 = var4 - 1460671084 ^ -330473189 ^ -330473189;
                        } catch (UnsupportedOperationException var10) {
                            var5 = var4 - 1460671084 + -2127491835 - -2127491835;
                        }

                        var6 -= 2;
                        continue;
                    }

                    int var109 = (Integer.rotateLeft(-1836090404 ^ var4, 5) - -1010983201) * -1836090403;
                    break;
                case 5:
                    if (var6 == -2006012763) {
                        int var104 = (Integer.rotateLeft(1538750421 ^ var4, 14) - 529867270) * 1538750421;
                        var104 = (int)(-7420285219899118769L ^ var4 ^ 5665672479691546586L);
                        var5 = (int)(var4 - -1676044070 ^ -4514209771245211789L ^ -4514209771245211789L);
                        var104 = Integer.rotateLeft(-746979679 ^ var4, 13) + -1608289094;
                        var104 = (int)(1282207150530423631L ^ var4 ^ 6649708998272060999L);
                        var5 = var4 - 1460671084 ^ 406169390 ^ 406169390;
                        var104 = Integer.rotateRight(-1736790161 ^ var4, 6) - 2067324332;
                        continue;
                    }

                    if (var6 == 2074160485) {
                        int var103 = Integer.rotateLeft(-1195018104 ^ var4, 10) + 1682388915;
                        if (var2 >= -603590164 - -603590173) {
                            try {
                                var5 = var4 - 1394403816 + -123245711 - -123245711;
                            } catch (IllegalStateException var16) {
                                var5 = var4 - 1394403816 + -1783254744 - -1783254744;
                            }
                        } else {
                            try {
                                var6 -= 3;
                                if ((1834336192382185213L ^ var4 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var5 = Integer.reverse(Integer.reverse(var4 - 883754814));
                            } catch (IllegalStateException var15) {
                                var5 = var4 - 883754814 + -545935781 - -545935781;
                            }
                        }
                        continue;
                    }
                    break;
                case 6:
                    if (var6 == 218138918) {
                        int var100 = Integer.rotateLeft(-230692883 ^ var4, 17) - 1511699694;
                        var100 = (int)(3498533643907033935L ^ var4 ^ 7985026287787429067L);
                        var1 = mc.field_1724.method_31548().field_7545;
                        if (!mc.field_1724.method_31548().method_5438(var1).method_31574(class_1802.field_8801)) {
                            var100 = (int)(4791756086491378162L ^ var4 ^ -8864350742299596498L);
                            var5 = var4 - 1745265517 + 670597337 - 670597337;
                            var6++;
                        } else {
                            try {
                                var6 -= 5;
                                var5 = (int)(var4 - -550553301 ^ 3029514255015341990L ^ 3029514255015341990L);
                            } catch (IllegalStateException var12) {
                                var5 = var4 - -550553301 + -1086926429 - -1086926429;
                            }

                            var6 += 3;
                        }
                        continue;
                    }

                    if (var6 == -217559274) {
                        int var98 = Integer.rotateLeft(-112368980 ^ var4, 18) - 884773391;
                        var5 = var4 - 1226791762;
                        var98 = Integer.rotateRight(364277327 ^ var4, 5) - -1519060276;
                        var5 = var4 - 1460671084 ^ 1318160107 ^ 1318160107;
                        var6 -= 3;
                        continue;
                    }
                    break;
                case 8:
                    if (var6 == 1394403816) {
                        int var95 = (Integer.rotateLeft(-1142090128 ^ var4, 10) + -971811125) * -1142090127;
                        var3 = -1;
                        var5 = (int)(var4 - 29534843 ^ -1136841411085278625L ^ -1136841411085278625L);
                        var95 = Integer.rotateLeft(-817854739 ^ var4, 12) - 489551342;
                        var95 = (int)(1004910541343615823L ^ var4 ^ -5994146955570596299L);
                        var5 = (int)(var4 - -1415183793 ^ 4511032189876069881L ^ 4511032189876069881L);
                        var6 += 5;
                        continue;
                    }
                    break;
                case 9:
                    if (var6 == -598154391) {
                        int var91 = Integer.rotateLeft(1359031977 ^ var4, 13) + -746437198;
                        var91 = (int)(-7803752355491157169L ^ var4 ^ -263316429741716810L);
                        var5 = var4 - 1460671084;
                        var91 = (Integer.rotateLeft(-919534027 ^ var4, 12) - 1632460710) * -919534027;
                        var91 = (int)(829691509347773263L ^ var4 ^ -5953614558924260650L);
                        continue;
                    }
                    break;
                case 10:
                    if (var6 == -2109337718) {
                        int var88 = Integer.rotateLeft(-1379284639 ^ var4, 8) + 265093626;
                        var88 = (int)(8033128005848329039L ^ var4 ^ 3731376439735972647L);
                        var88 = (int)(-3889594114765091755L ^ var4 ^ 4104368363596954075L);
                        var5 = (int)(var4 - 1460671084 ^ 986053586984940668L ^ 986053586984940668L);
                        continue;
                    }

                    if (var6 == -292283638) {
                        int var87 = (Integer.rotateRight(-1311138594 ^ var4, 9) - -1917346275) * -1311138593;
                        var3 = var2;

                        try {
                            if ((4983238292284500257L ^ var4 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var5 = var4 - -1415183793 + -1370115310 - -1370115310;
                        } catch (IllegalArgumentException var13) {
                            var5 = var4 - -1415183793;
                        }
                        continue;
                    }

                    int var81 = Integer.rotateLeft(-892653939 ^ var4, 12) - -1829223858;
                    var81 = (int)(610660718556277583L ^ var4 ^ -283582628064805598L);
                    if (var6 == -1285422118) {
                        var81 = Integer.rotateLeft(364678753 ^ var4, 5) + -1506616070;
                        var81 = (int)(-2950385125703750833L ^ var4 ^ -4771419656739617843L);
                        var5 = (int)(var4 - 1139104457 ^ -395076280978436276L ^ -395076280978436276L);
                        var81 = (Integer.rotateLeft(-1084278604 ^ var4, 10) - 820346119) * -1084278603;
                        var5 = var4 - 1460671084;
                        var81 = Integer.rotateLeft(1829922368 ^ var4, 16) + 966263035;
                        var6 -= 4;
                        continue;
                    }
                    break;
                case 11:
                    if (var6 == -550553301) {
                        int var78 = Integer.rotateLeft(1661947948 ^ var4, 15) - 54023311;
                        var2 = 0;
                        var78 = (int)(-5658821594529710389L ^ var4 ^ 6488396019606277950L);
                        var5 = (int)(var4 - -1661324282 ^ 6006405996973857818L ^ 6006405996973857818L);
                        var78 = (int)(7516820558912972314L ^ var4 ^ -4215052543701320333L);
                        var5 = (int)(var4 - 2074160485 ^ -7756635404553114115L ^ -7756635404553114115L);
                        var6 -= 4;
                        continue;
                    }
                    break;
                case 12:
                    if (var6 == 1557543804) {
                        int var76 = Integer.rotateLeft(-1512255512 ^ var4, 7) + 437963859;
                        var5 = var4 - 2078902660 + 857109460 - 857109460;
                        var76 = Integer.rotateRight(-1378068378 ^ var4, 8) - 302797717;

                        try {
                            var6 -= 4;
                            if ((3465798011891037933L ^ var4 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var5 = Integer.reverse(Integer.reverse(var4 - 1460671084));
                        } catch (IllegalStateException var11) {
                            var5 = Integer.reverse(Integer.reverse(var4 - 1460671084));
                        }
                        continue;
                    }

                    if (var6 == 1460671084) {
                        int var71 = (Integer.rotateLeft(564319772 ^ var4, 7) - 387288223) * 564319773;
                        if (!Cls_834.id_0025()) {
                            var71 = (int)(290728757365808596L ^ var4 ^ 4465219235908396480L);
                            var5 = var4 - -182515349;
                            var71 = (int)(5089269918219870535L ^ var4 ^ -8251333849898213232L);
                            var5 = var4 - 218138918 + 386900216 - 386900216;
                            var6 += 5;
                        } else {
                            var71 = (int)(6526992213525539639L ^ var4 ^ -1379041088768501512L);
                            var5 = (int)(var4 - 1657741418 ^ -3878150232410318122L ^ -3878150232410318122L);
                            var71 = (int)(1618239323464894459L ^ var4 ^ -5377784141270908613L);
                            var5 = (int)(var4 - -1429949713 ^ -4128162211134532783L ^ -4128162211134532783L);
                            var6 -= 5;
                        }
                        continue;
                    }

                    int var70 = (Integer.rotateRight(1419878559 ^ var4, 13) - 1139806844) * 1419878559;
                    break;
                case 13:
                    if (var6 == 1745265517) {
                        int var68 = (Integer.rotateRight(611284983 ^ var4, 7) - 1843209764) * 611284983;
                        var3 = var1;
                        var68 = (int)(6926057205776934611L ^ var4 ^ 7339358927999561197L);
                        var5 = (int)(var4 - -1415183793 ^ 3068075872333795788L ^ 3068075872333795788L);
                        var6 += 5;
                        continue;
                    }
                    break;
                case 14:
                    if (var6 == -1451894962) {
                        int var66 = Integer.rotateRight(166891335 ^ var4, 4) - 951908564;
                        var5 = var4 - 1118154433;
                        var66 = (Integer.rotateLeft(-528382060 ^ var4, 15) - 873269799) * -528382059;
                        var5 = Integer.reverse(Integer.reverse(var4 - 1460671084));
                        var6 -= 2;
                        continue;
                    }

                    if (var6 == -247701746) {
                        int var62 = Integer.rotateLeft(1556653384 ^ var4, 14) + 1084859123;
                        var5 = var4 - -647076624;
                        var62 = Integer.rotateLeft(-690997084 ^ var4, 13) - 127171351;
                        var62 = (int)(-8607595985255400422L ^ var4 ^ -6382676853297857338L);
                        var5 = var4 - -919552904;
                        var62 = (int)(-33824628433345227L ^ var4 ^ 6065002447838663390L);
                        var5 = Integer.reverse(Integer.reverse(var4 - 1460671084));
                        var6 += 2;
                        continue;
                    }

                    if (var6 == 883754814) {
                        int var59 = (Integer.rotateRight(96493079 ^ var4, 3) - -1230437372) * 96493079;
                        if (!mc.field_1724.method_31548().method_5438(var2).method_31574(class_1802.field_8801)) {
                            var59 = (int)(8810892453869801259L ^ var4 ^ -3066200811887306404L);
                            var5 = var4 - -292283638 + -732971254 - -732971254;
                        } else {
                            var5 = var4 - -53287017 ^ -2019270876 ^ -2019270876;
                            var59 = (Integer.rotateRight(-167234473 ^ var4, 17) - -816056892) * -167234473;
                            var5 = (int)(var4 - -855232398 ^ 3875532097180801976L ^ 3875532097180801976L);
                            var6--;
                        }
                        continue;
                    }
                    break;
                case 15:
                    if (var6 == -1415183793) {
                        return var3;
                    }

                    if (var6 == -1429949713) {
                        int var58 = Integer.rotateRight(-2133890298 ^ var4, 3) - -1652845323;
                        throw null;
                    }

                    int var10000 = (Integer.rotateLeft(1916211480 ^ var4, 17) + -653741789) * 1916211481;
                    if (var6 == -456506129) {
                        var10000 = Integer.rotateRight(1577432111 ^ var4, 14) - 1728999660;
                        if (Cls_834.id_0025()) {
                            try {
                                var5 = (int)(var4 - -1429949713 ^ 1729321017877690845L ^ 1729321017877690845L);
                            } catch (IllegalArgumentException var7) {
                                var5 = Integer.reverse(Integer.reverse(var4 - -1429949713));
                            }

                            var6 -= 4;
                        } else {
                            try {
                                var6--;
                                if ((-7873483542092451051L ^ var4 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var5 = Integer.reverse(Integer.reverse(var4 - 218138918));
                            } catch (IllegalStateException var14) {
                                var5 = (int)(var4 - 218138918 ^ 6662370947181508785L ^ 6662370947181508785L);
                            }

                            var6 += 4;
                        }
                        continue;
                    }
            }

            int var122 = (Integer.rotateRight(674767007 ^ var4, 8) - -483814788) * 674767007;
            var5 = var4 - 1460671084 ^ -483452582 ^ -483452582;
        }
    }

    private class_2596 id_11250(int var1) {
        int var2 = 1466172320;
        var2 = Integer.rotateLeft(var2 * 969993805, 8) ^ 746448148;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateRight(var1 ^ var2, 14);
        int var3 = var2 ^ -527809811;
        if ((var3 ^ var2) != -527809811) {
            int var10000 = (-1209122483 ^ var2) - -1647664084;
        }

        return new class_2885(class_1268.field_5808, this.id_11219, var1);
    }

    private void id_11236() {
        this.id_10143 = 1;
        this.id_11218 = Cls_423.id_5877;
    }

    private int id_11241(class_1792 var1) {
        int var2 = 0;
        int var3 = 0;
        int var6 = 0;
        int var4 = -988779046;
        var4 = Integer.rotateLeft(var4 * 1078109819, 28) ^ 2113829530;
        var4 = System.identityHashCode(this) ^ var4;
        var4 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 11);
        int var5 = Integer.reverse(Integer.reverse(-914952108 + var4));

        while (true) {
            var6 = var5 - var4;
            if (var6 > -663226535) {
                if (var6 > 45635568) {
                    if (var6 > 491195594) {
                        if (var6 == 634385288) {
                            int var57 = (Integer.rotateRight(-427009697 ^ var4, 15) - -279154244) * -427009697;
                            var5 = 143984395 + var4 + -1780918486 - -1780918486;
                            var57 = (Integer.rotateRight(-881078093 ^ var4, 12) + -1470372632) * -881078093;
                            var57 = (int)(715325722637984074L ^ var4 ^ 5519185125544541707L);
                            var5 = -533762952 + var4 + -678849903 - -678849903;
                            var57 = (int)(-2108204794014243485L ^ var4 ^ -5719155150319228755L);
                            var5 = (int)(-914952108 + var4 ^ -6790887022599979987L ^ -6790887022599979987L);
                            var6 -= 2;
                            continue;
                        }

                        if (var6 == 744979323) {
                            int var53 = (Integer.rotateLeft(647719249 ^ var4, 7) + -1322295286) * 647719249;
                            var53 = (int)(-2005852891678184625L ^ var4 ^ 8334055258908550530L);
                            var53 = (int)(-4690647702472245093L ^ var4 ^ 934571639978381343L);
                            var5 = -99636167 + var4;
                            var53 = (int)(6288630028420685185L ^ var4 ^ -7344628758539336870L);
                            var5 = Integer.reverse(Integer.reverse(-914952108 + var4));
                            var6 += 4;
                            continue;
                        }

                        if (var6 == 2067902617) {
                            int var10000 = (Integer.rotateRight(1893043743 ^ var4, 17) - -1371941636) * 1893043743;
                            var5 = Integer.reverse(Integer.reverse(24946631 + var4));
                            var10000 = (Integer.rotateLeft(-1610373928 ^ var4, 7) + 1691260259) * -1610373927;
                            var5 = -914952108 + var4 ^ -402548198 ^ -402548198;
                            var6 -= 3;
                            continue;
                        }
                    } else {
                        if (var6 == 234917409) {
                            int var66 = Integer.rotateLeft(136005217 ^ var4, 4) + -5561094;
                            var66 = (int)(-3843285324481107121L ^ var4 ^ 3299030875508324482L);
                            var3 = -1;
                            var5 = -41232498 + var4 ^ 1947979679 ^ 1947979679;
                            continue;
                        }

                        if (var6 == 491195594) {
                            int var62 = Integer.rotateLeft(-16380147 ^ var4, 18) - -434540082;
                            var62 = (int)(4446355960320289615L ^ var4 ^ -4679095864378403144L);
                            var5 = 1246209848 + var4 ^ 95689688 ^ 95689688;
                            var62 = (Integer.rotateRight(754755646 ^ var4, 8) - 1995833021) * 754755647;
                            var62 = (int)(3870770981529778453L ^ var4 ^ -8784573155264051522L);
                            var5 = Integer.reverse(Integer.reverse(-914952108 + var4));
                            var6 -= 3;
                            continue;
                        }

                        int var61 = (Integer.rotateRight(457576595 ^ var4, 6) + 1373217032) * 457576595;
                    }
                } else if (var6 > -204505838) {
                    if (var6 == -41232498) {
                        return var3;
                    }

                    if (var6 == -41230679) {
                        int var70 = (Integer.rotateLeft(-859932356 ^ var4, 12) - -814854785) * -859932355;
                        if (var2 < 1508124951 + -1508124942) {
                            try {
                                if ((-4442275819580266267L ^ var4 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var5 = (int)(-584127083 + var4 ^ -3952090246842216355L ^ -3952090246842216355L);
                            } catch (IllegalStateException var14) {
                                var5 = (int)(-584127083 + var4 ^ 6956831620121527696L ^ 6956831620121527696L);
                            }

                            var6++;
                        } else {
                            try {
                                var6 -= 3;
                                var5 = 234917409 + var4 ^ 636240671 ^ 636240671;
                            } catch (IllegalArgumentException var13) {
                                var5 = 234917409 + var4 + 945826810 - 945826810;
                            }
                        }
                        continue;
                    }

                    int var68 = (Integer.rotateRight(227135935 ^ var4, 4) - -1475476132) * 227135935;
                    if (var6 == 45635568) {
                        var68 = Integer.rotateLeft(1937220896 ^ var4, 17) + -2449893;

                        try {
                            var6 += 2;
                            if ((-2628603437514876583L ^ var4 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var5 = -914952108 + var4 + 2143793117 - 2143793117;
                        } catch (IllegalStateException var7) {
                            var5 = -914952108 + var4;
                        }

                        var6 -= 2;
                        continue;
                    }
                } else {
                    if (var6 == -584127083) {
                        int var74 = Integer.rotateLeft(414391489 ^ var4, 6) + 34478746;
                        var74 = (int)(-2737710302394782897L ^ var4 ^ -7455565034652427822L);
                        if (mc.field_1724.method_31548().method_5438(var2).method_31574(var1)) {
                            var74 = (int)(-4975506872925652233L ^ var4 ^ 1785755536869349431L);
                            var5 = -1104109515 + var4 + -188828496 - -188828496;
                            var6 -= 3;
                        } else {
                            var74 = (int)(-8460374404051516374L ^ var4 ^ -7932198127213037316L);
                            var5 = Integer.reverse(Integer.reverse(-743617521 + var4));
                        }
                        continue;
                    }

                    if (var6 == -204505838) {
                        int var71 = Integer.rotateLeft(1728385441 ^ var4, 15) + 2113585594;
                        var71 = (int)(-6505520459309323441L ^ var4 ^ -9058846501996271938L);
                        var5 = (int)(-405433066 + var4 ^ -4020125323370023320L ^ -4020125323370023320L);
                        var71 = Integer.rotateRight(1421211783 ^ var4, 13) - 1181136788;

                        try {
                            var6++;
                            if ((-2530989585951166975L ^ var4 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var5 = (int)(-914952108 + var4 ^ 8551214907856510441L ^ 8551214907856510441L);
                        } catch (ArithmeticException var11) {
                            var5 = -914952108 + var4 + -56262231 - -56262231;
                        }

                        var6 -= 2;
                        continue;
                    }
                }
            } else if (var6 > -1206524204) {
                if (var6 > -914952108) {
                    if (var6 == -794060267) {
                        int var82 = (Integer.rotateRight(-1191467910 ^ var4, 10) + 1792444929) * -1191467909;
                        var5 = Integer.reverse(Integer.reverse(563714736 + var4));
                        var82 = (Integer.rotateRight(-974910665 ^ var4, 11) - -84215068) * -974910665;

                        try {
                            var6--;
                            if ((3046192622044782285L ^ var4 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var5 = -914952108 + var4 + -135134732 - -135134732;
                        } catch (ArithmeticException var12) {
                            var5 = Integer.reverse(Integer.reverse(-914952108 + var4));
                        }

                        var6 -= 3;
                        continue;
                    }

                    if (var6 == -743617521) {
                        int var80 = (Integer.rotateRight(-669986698 ^ var4, 14) - 778493317) * -669986697;
                        var2++;
                        var5 = 602135982 + var4;
                        var80 = (Integer.rotateLeft(1867728668 ^ var4, 16) - 2138258335) * 1867728669;
                        var5 = Integer.reverse(Integer.reverse(-41230679 + var4));
                        var6 += 3;
                        continue;
                    }

                    if (var6 == -663226535) {
                        int var78 = Integer.rotateRight(-972573533 ^ var4, 11) + -11763976;
                        var5 = 1967895277 + var4 + 1156874405 - 1156874405;
                        var78 = Integer.rotateRight(1084835874 ^ var4, 11) + -656581799;

                        try {
                            var6++;
                            var5 = (int)(-914952108 + var4 ^ -6172121410251965226L ^ -6172121410251965226L);
                        } catch (ArithmeticException var8) {
                            var5 = (int)(-914952108 + var4 ^ -7785771055708882100L ^ -7785771055708882100L);
                        }

                        var6++;
                        continue;
                    }
                } else {
                    if (var6 == -1104109515) {
                        int var86 = Integer.rotateLeft(403591661 ^ var4, 6) - -300315922;
                        var86 = (int)(-2684990008333112497L ^ var4 ^ 202806131691100328L);
                        var3 = var2;
                        var86 = (int)(-8129098788269548503L ^ var4 ^ -5043654489837096050L);
                        var5 = Integer.reverse(Integer.reverse(12138109 + var4));
                        var86 = (int)(6282618039294105268L ^ var4 ^ 5968144304505291697L);
                        var5 = Integer.reverse(Integer.reverse(-41232498 + var4));
                        var6 -= 4;
                        continue;
                    }

                    if (var6 == -914952108) {
                        int var85 = (Integer.rotateRight(-1557357997 ^ var4, 7) + -960213176) * -1557357997;
                        var2 = 0;

                        try {
                            var5 = -41230679 + var4;
                        } catch (UnsupportedOperationException var16) {
                            var5 = -41230679 + var4 ^ -61489960 ^ -61489960;
                        }
                        continue;
                    }

                    int var84 = Integer.rotateRight(-297247390 ^ var4, 16) + -551490023;
                }
            } else if (var6 > -1652543843) {
                if (var6 == -1633877237) {
                    int var96 = Integer.rotateLeft(678464325 ^ var4, 8) - -369197930;
                    var96 = (int)(-1530619725357978801L ^ var4 ^ -5224031419290322859L);

                    try {
                        var6 += 3;
                        if ((-6865887136673585493L ^ var4 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var5 = -914952108 + var4;
                    } catch (UnsupportedOperationException var9) {
                        var5 = -914952108 + var4 ^ -762771028 ^ -762771028;
                    }

                    var6++;
                    continue;
                }

                if (var6 == -1238177208) {
                    int var94 = Integer.rotateLeft(1255465036 ^ var4, 12) - 337954927;
                    var5 = -1294560395 + var4;
                    var94 = (Integer.rotateRight(137447027 ^ var4, 4) + 39135016) * 137447027;
                    var5 = Integer.reverse(Integer.reverse(-914952108 + var4));
                    var6 += 5;
                    continue;
                }

                if (var6 == -1206524204) {
                    int var90 = Integer.rotateRight(-189507797 ^ var4, 17) + -1506529936;
                    var5 = (int)(1313215873 + var4 ^ -3940642572467030486L ^ -3940642572467030486L);
                    var90 = Integer.rotateLeft(292525228 ^ var4, 5) - 551591951;
                    var90 = (int)(-8561475240882495822L ^ var4 ^ -994486857880125554L);
                    var5 = -638166283 + var4 ^ -2031967498 ^ -2031967498;
                    var90 = (int)(-4488931381591913626L ^ var4 ^ -4318113615943422279L);
                    var5 = -914952108 + var4 + 1215815518 - 1215815518;
                    continue;
                }
            } else {
                if (var6 == -1784350214) {
                    int var100 = (Integer.rotateRight(-1220185293 ^ var4, 9) + 902206056) * -1220185293;
                    var5 = 1999714704 + var4;
                    var100 = (Integer.rotateLeft(1561649620 ^ var4, 14) - 1239742439) * 1561649621;

                    try {
                        var6--;
                        if ((2822772825898471685L ^ var4 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var5 = -914952108 + var4 ^ -804782557 ^ -804782557;
                    } catch (NoSuchElementException var10) {
                        var5 = -914952108 + var4 ^ -1561999374 ^ -1561999374;
                    }

                    var6 += 4;
                    continue;
                }

                if (var6 == -1652543843) {
                    int var99 = (Integer.rotateRight(-1602603910 ^ var4, 7) + 1932130817) * -1602603909;
                    var3 = var2;

                    try {
                        var6 += 2;
                        if ((-2153747423526784515L ^ var4 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var5 = Integer.reverse(Integer.reverse(-41232498 + var4));
                    } catch (UnsupportedOperationException var15) {
                        var5 = Integer.reverse(Integer.reverse(-41232498 + var4));
                    }
                    continue;
                }
            }

            int var98 = (Integer.rotateRight(865146046 ^ var4, 9) - 1122968125) * 865146047;
            var5 = -914952108 + var4;
        }
    }

    private class_2338[] id_11240() {
        int var9 = -1017594314;
        var9 = Integer.rotateLeft(var9 * 362802061, 10) ^ -804884399;
        var9 = System.identityHashCode(this) ^ var9;
        int var10 = var9 ^ -927470892;
        if ((var10 ^ var9) != -927470892) {
            int var10000 = (200234210 ^ var9) + 203111204;
        }

        class_2338[] var1 = new class_2338[id_9498.length];
        int var2 = 0;
        class_2350 var3 = this.id_11252();
        if (var3 != null) {
            class_2338 var4 = this.Cls_205.method_10093(var3);
            if (!mc.field_1724.method_5829().method_994(new class_238(var4))) {
                var1[var2++] = var4;
            }
        }

        for (class_2350 var7 : id_9498) {
            if (var7 != var3) {
                class_2338 var8 = this.Cls_205.method_10093(var7);
                if (!mc.field_1724.method_5829().method_994(new class_238(var8))) {
                    var1[var2++] = var8;
                }
            }
        }

        class_2338[] var12 = new class_2338[var2];
        System.arraycopy(var1, 0, var12, 0, var2);
        return var12;
    }

    private class_2350 id_11252() {
        class_243 var1 = mc.field_1724.method_19538().method_1020(class_243.method_24953(this.Cls_205));
        if (Math.abs(var1.field_1352) > Math.abs(var1.field_1350)) {
            return var1.field_1352 >= 0.0 ? class_2350.field_11034 : class_2350.field_11039;
        } else {
            return var1.field_1350 >= 0.0 ? class_2350.field_11035 : class_2350.field_11043;
        }
    }

    private class_3965 id_1030(class_3965 var1) {
        try {
            int var2 = 40237560;
            var2 = Integer.rotateLeft(var2 * -561135245, 18) ^ 1103358323;
            var2 = System.identityHashCode(this) ^ var2;
            var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 11);
            int var3 = var2 ^ 337075816;
            if ((var3 ^ var2) != 337075816) {
                int var10000 = (376612752 ^ var2) - -1985578191;
            }

            if ((963 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return new class_3965(var1.method_17784(), var1.method_17780(), var1.method_17777(), var1.method_17781());
        }
    }

    private double id_11233(double var1, double var3, double var5) {
        int var7 = -1535764594;
        var7 = Integer.rotateLeft(var7 * -1870475055, 11) ^ 2005783407;
        var7 = Integer.rotateLeft(System.identityHashCode(this) ^ var7, 11);
        int var8 = var7 ^ -891337615;
        if ((var8 ^ var7) != -891337615) {
            int var10000 = (1856590847 ^ var7) + 1490887396;
        }

        return Math.max(var3, Math.min(var5, var1));
    }

    private void id_2896() {
        int var3 = 0;
        int var1 = 1969041461;
        var1 = Integer.rotateLeft(var1 * 2000085413, 18) ^ 2058095513;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 24);
        int var2 = -298002745 + var1;

        while (true) {
            var3 = var2 - var1;
            if (var3 == -60499837) {
                int var10000 = (Integer.rotateRight(95439006 ^ var1, 3) - -1263113635) * 95439007;
                var2 = (int)(-1551976349 + var1 ^ -5412530403619647481L ^ -5412530403619647481L);
                var10000 = Integer.rotateLeft(-1406943804 ^ var1, 8) - -592340489;

                try {
                    var3 += 4;
                    var2 = -298002745 + var1;
                } catch (IllegalStateException var5) {
                    var2 = Integer.reverse(Integer.reverse(-298002745 + var1));
                }

                var3 -= 2;
            } else if (var3 != -1031594788) {
                if (var3 != -158019133) {
                    switch (var3) {
                        case -1726031035:
                            int var86 = (Integer.rotateRight(512923322 ^ var1, 6) + -1206001727) * 512923323;
                            var2 = Integer.reverse(Integer.reverse(1101856502 + var1));
                            var86 = (Integer.rotateRight(1276493403 ^ var1, 12) + 989834304) * 1276493403;
                            var2 = (int)(400337325 + var1 ^ 8880635016554516259L ^ 8880635016554516259L);
                            var86 = (Integer.rotateLeft(-1816418884 ^ var1, 5) - -401166081) * -1816418883;
                            var2 = -298002745 + var1 + 654588740 - 654588740;
                            var3++;
                            break;
                        case -1652216538:
                            int var83 = Integer.rotateLeft(-688304851 ^ var1, 13) - 210630574;
                            var83 = (int)(1462512162539105103L ^ var1 ^ 4274060194834122054L);
                            var2 = Integer.reverse(Integer.reverse(630364582 + var1));
                            var83 = (Integer.rotateLeft(1029835032 ^ var1, 10) + 1933359395) * 1029835033;
                            var2 = (int)(-298002745 + var1 ^ 1267364915194983405L ^ 1267364915194983405L);
                            var3 -= 5;
                            break;
                        case -1465538622:
                            int var81 = Integer.rotateLeft(1360304420 ^ var1, 13) - -706991465;
                            var2 = -722958297 + var1 ^ 1629840864 ^ 1629840864;
                            var81 = Integer.rotateRight(-653431026 ^ var1, 14) - 1291719149;
                            var2 = -298002745 + var1;
                            var3 -= 2;
                            break;
                        case -1111403800:
                            int var80 = Integer.rotateRight(-719092126 ^ var1, 13) + -743774951;
                            id_0432.id_3490(this.id_11221);

                            try {
                                var3 -= 5;
                                var2 = Integer.reverse(Integer.reverse(1156102839 + var1));
                            } catch (IllegalStateException var6) {
                                var2 = 1156102839 + var1 + 593071576 - 593071576;
                            }

                            var3 += 5;
                            break;
                        case -1097537692:
                            int var79 = (Integer.rotateRight(-545240902 ^ var1, 14) + 350645697) * -545240901;

                            try {
                                var3--;
                                if ((-2792287459814305563L ^ var1 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var2 = Integer.reverse(Integer.reverse(-298002745 + var1));
                            } catch (IllegalStateException var4) {
                                var2 = -298002745 + var1 + -843098896 - -843098896;
                            }

                            var3++;
                            break;
                        case -1056234023:
                            int var75 = (Integer.rotateRight(-905624101 ^ var1, 12) + 2063668416) * -905624101;
                            if (this.id_11221 >= 0) {
                                var2 = Integer.reverse(Integer.reverse(842021499 + var1));
                                var75 = Integer.rotateLeft(1224638308 ^ var1, 12) - -617673641;
                            } else {
                                var75 = (int)(-746716873325201210L ^ var1 ^ -4856199943076297065L);
                                var2 = -1201148475 + var1;
                                var75 = (int)(-4128434522534949530L ^ var1 ^ 5199800509001244856L);
                                var2 = 1156102839 + var1 + -1378976102 - -1378976102;
                                var3 -= 2;
                            }
                            break;
                        case -1012943182:
                            int var70 = (Integer.rotateLeft(-1458211951 ^ var1, 8) + 2113314250) * -1458211951;
                            var70 = (int)(7757412614641347407L ^ var1 ^ 5055434730182900382L);
                            var2 = -2005722152 + var1;
                            var70 = (Integer.rotateRight(282929823 ^ var1, 5) - 254134396) * 282929823;
                            var2 = Integer.reverse(Integer.reverse(-298002745 + var1));
                            var70 = (Integer.rotateLeft(1720287125 ^ var1, 15) - 1862537798) * 1720287125;
                            var70 = (int)(-6612461107710465201L ^ var1 ^ 6782565187279447462L);
                            var3 -= 2;
                            break;
                        case -298002745:
                            int var67 = Integer.rotateLeft(-397854367 ^ var1, 16) + 624660986;
                            var67 = (int)(3097235590808398671L ^ var1 ^ -3186152587905075162L);
                            if (this.id_11218 != Cls_423.id_7171) {
                                var67 = (int)(-6455965286939302346L ^ var1 ^ 7421201862005285150L);
                                var2 = Integer.reverse(Integer.reverse(979095265 + var1));
                                var3++;
                            } else {
                                try {
                                    var3 -= 4;
                                    if ((2826686205188084825L ^ var1 | 1L) == 0L) {
                                        throw new IllegalArgumentException();
                                    }

                                    var2 = 1156102839 + var1 ^ 706658288 ^ 706658288;
                                } catch (IllegalArgumentException var8) {
                                    var2 = 1156102839 + var1;
                                }
                            }
                            break;
                        case -266851969:
                            int var62 = (Integer.rotateRight(2118479227 ^ var1, 18) + 1321591072) * 2118479227;
                            var2 = 1831414210 + var1 ^ -794299955 ^ -794299955;
                            var62 = Integer.rotateLeft(2143199757 ^ var1, 18) - 2087927502;
                            var62 = (int)(-4824467699854415025L ^ var1 ^ -1940907290937206839L);
                            var62 = (int)(-3276017935551108432L ^ var1 ^ -8978436141451179837L);
                            var2 = -1028203898 + var1 + 1600580646 - 1600580646;
                            var62 = (int)(-7231285391440785183L ^ var1 ^ 6705710128414628507L);
                            var2 = Integer.reverse(Integer.reverse(-298002745 + var1));
                            var3 -= 4;
                            break;
                        case 93095655:
                            int var60 = (Integer.rotateRight(-2096721870 ^ var1, 3) + -500624055) * -2096721869;
                            var2 = (int)(-713876180 + var1 ^ 5808301091216086465L ^ 5808301091216086465L);
                            var60 = Integer.rotateRight(-2040872126 ^ var1, 3) + 1230718009;
                            var2 = (int)(-298002745 + var1 ^ -1414840436647017259L ^ -1414840436647017259L);
                            break;
                        case 816443661:
                            int var58 = Integer.rotateRight(-438971829 ^ var1, 15) + -649980336;
                            var2 = -1730205017 + var1;
                            var58 = Integer.rotateRight(1080548331 ^ var1, 11) + -789495632;
                            var2 = -298002745 + var1;
                            var3 += 5;
                            break;
                        case 842021499:
                            int var56 = Integer.rotateRight(-1148581078 ^ var1, 10) + -1173030575;
                            if (this.id_11221 >= -412535727 + 412535736) {
                                var2 = 1156102839 + var1 ^ 732106009 ^ 732106009;
                                var56 = (Integer.rotateRight(-266710670 ^ var1, 17) + 395148297) * -266710669;
                                var3 += 5;
                            } else {
                                try {
                                    if ((8638288140957307573L ^ var1 | 1L) == 0L) {
                                        throw new ArithmeticException();
                                    }

                                    var2 = -1031594788 + var1 + -1558235444 - -1558235444;
                                } catch (ArithmeticException var7) {
                                    var2 = Integer.reverse(Integer.reverse(-1031594788 + var1));
                                }

                                var3 += 5;
                            }
                            break;
                        case 979095265:
                            int var54 = (Integer.rotateLeft(64525784 ^ var1, 3) + 2073543779) * 64525785;
                            if (mc.field_1724 == null) {
                                var2 = 1156102839 + var1 ^ 979518372 ^ 979518372;
                                var3 += 3;
                            } else {
                                var2 = (int)(-1056234023 + var1 ^ -703838191329813282L ^ -703838191329813282L);
                                var54 = Integer.rotateRight(1149754830 ^ var1, 11) - 1355905837;
                                var3 -= 5;
                            }
                            break;
                        case 1156102839:
                            int var53 = Integer.rotateRight(-1516313969 ^ var1, 7) - 312151692;
                            this.id_11227();
                            return;
                        case 1535967915:
                            int var49 = Integer.rotateLeft(-888001491 ^ var1, 12) - -1684997970;
                            var49 = (int)(693697348514409295L ^ var1 ^ -481741011669107056L);
                            var2 = (int)(2068394991 + var1 ^ -2544406562993512497L ^ -2544406562993512497L);
                            var49 = (Integer.rotateRight(1230855798 ^ var1, 12) - -424931451) * 1230855799;
                            var49 = (int)(-1945366288040357288L ^ var1 ^ -6186034829967595568L);
                            var2 = Integer.reverse(Integer.reverse(-298002745 + var1));
                            var3 -= 5;
                            break;
                        case 2124151310:
                            int var47 = Integer.rotateRight(1280114607 ^ var1, 12) - 1102091628;
                            var2 = 1202017946 + var1 ^ -544301582 ^ -544301582;
                            var47 = Integer.rotateRight(-667252054 ^ var1, 14) + 863267281;
                            var2 = -298002745 + var1 ^ 1728912619 ^ 1728912619;
                            var3 += 4;
                            break;
                        default:
                            int var45 = (Integer.rotateLeft(-80436963 ^ var1, 18) - 1874665918) * -80436963;
                            var45 = (int)(4145017137822755663L ^ var1 ^ -2076015279758254371L);
                            var2 = Integer.reverse(Integer.reverse(-298002745 + var1));
                    }
                } else {
                    int var89 = (Integer.rotateRight(1609353938 ^ var1, 14) + -1576390999) * 1609353939;
                    var89 = (int)(4093339307933646909L ^ var1 ^ 1270940598016007245L);
                    var2 = -298002745 + var1 ^ 1859592288 ^ 1859592288;
                }
            } else {
                int var91 = (Integer.rotateRight(1966464799 ^ var1, 17) - 904111100) * 1966464799;
                id_0432.id_3490(this.id_11221);
                var91 = (int)(2536449766906332612L ^ var1 ^ 8236919435704658871L);
                var2 = Integer.reverse(Integer.reverse(1156102839 + var1));
                var3 -= 3;
            }
        }
    }

    private static String[] id_7076(String var0) {
        int var1 = 1311515189;
        var1 = Integer.rotateLeft(var1 * -671766361, 21) ^ -1282671611;
        int var2 = var1 ^ 824168805;
        if ((var2 ^ var1) != 824168805) {
            int var10000 = (2134111056 ^ var1) - 73946865;
        }

        return var0.split("\u0005\u001e", -1);
    }

    private static class_243 id_11246(class_3965 var0) {
        int var1 = -1944687193;
        var1 = Integer.rotateLeft(var1 * 2017891949, 21) ^ -1199201958;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 460083690;
        if ((var2 ^ var1) != 460083690) {
            int var10000 = (-1753596851 ^ var1) - -1979815925;
        }

        return var0.method_17784();
    }

    private static boolean id_10087(AnchorTapModule var0) {
        int var1 = Cls_360.id_6324(1295664557);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 20);
        int var2 = var1 ^ -1341404559;
        if ((var2 ^ var1) != -1341404559) {
            int var10000 = (Integer.rotateLeft(-47083556 ^ var1, 18) - -1386345761) * -47083555;
        }

        return var0.id_3646();
    }

    private static void id_11226() {
        int var0 = -647586926;
        var0 = Integer.rotateLeft(var0 * 1252184013, 9) ^ 279716955;
        int var1 = var0 ^ 1968302436;
        if ((var1 ^ var0) != 1968302436) {
            int var10000 = (-1405652234 ^ var0) - 1495826315;
        }

        Cls_834.id_0022();
    }

    private static class_2338 id_11248(class_3965 var0) {
        int var1 = Cls_360.id_6324(853399859);
        int var2 = var1 ^ -235564092;
        if ((var2 ^ var1) != -235564092) {
            int var10000 = (Integer.rotateRight(-1020769545 ^ var1, 11) - -1505840348) * -1020769545;
        }

        return var0.method_17777();
    }

    private static int Cls_509(AnchorTapModule var0) {
        int var1 = -35472933;
        var1 = Integer.rotateLeft(var1 * 719125897, 15) ^ 1696303017;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -444849522;
        if ((var2 ^ var1) != -444849522) {
            int var10000 = (413047637 ^ var1) - -587074479;
        }

        return var0.id_11251();
    }

    private static boolean Cls_799(class_2680 var0) {
        int var1 = 630974593;
        var1 = Integer.rotateLeft(var1 * -962626581, 10) ^ -2118857760;
        int var2 = var1 ^ -1134392953;
        if ((var2 ^ var1) != -1134392953) {
            int var10000 = (-1711709946 ^ var1) - 1029742836;
        }

        return var0.method_45474();
    }

    private static void id_11244(AnchorTapModule var0, Cls_700 var1, int var2, class_3965 var3, class_2338 var4, boolean var5) {
        int var6 = 664378530;
        var6 = Integer.rotateLeft(var6 * 1832408031, 24) ^ 1325972193;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = Integer.rotateLeft(var2 ^ var6, 19);
        int var7 = var6 ^ -11079008;
        if ((var7 ^ var6) != -11079008) {
            int var10000 = (-657494526 ^ var6) - -2140839930;
        }

        var0.id_11238(var1, var2, var3, var4, var5);
    }

    private static void id_7980(AnchorTapModule var0) {
        int var1 = -718450651;
        var1 = Integer.rotateLeft(var1 * -1412274459, 13) ^ 332450909;
        int var2 = var1 ^ -1990009721;
        if ((var2 ^ var1) != -1990009721) {
            int var10000 = (1548717218 ^ var1) + 186550739;
        }

        var0.id_10321();
    }

    private static boolean id_2329(class_2338 var0) {
        int var1 = Cls_360.id_6324(-2085392542);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1876194771;
        if ((var2 ^ var1) != -1876194771) {
            int var10000 = Integer.rotateRight(328787279 ^ var1, 5) - 1675715532;
        }

        return Cls_187.id_3605(var0);
    }

    private static void id_11242(AnchorTapModule var0) {
        int var1 = -591558375;
        var1 = Integer.rotateLeft(var1 * 1800099161, 27) ^ -174532775;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1169869580;
        if ((var2 ^ var1) != 1169869580) {
            int var10000 = (-1727577579 ^ var1) + 906971103;
        }

        var0.id_11227();
    }

    private static int id_6800(AnchorTapModule var0, class_1792 var1) {
        int var2 = 201287678;
        var2 = Integer.rotateLeft(var2 * 1753483009, 18) ^ -238103806;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 1112803274;
        if ((var3 ^ var2) != 1112803274) {
            int var10000 = (1235968052 ^ var2) - 1028989463;
        }

        return var0.id_11241(var1);
    }

    private static class_3965 id_11243(class_2338 var0, Cls_670 var1, boolean var2) {
        int var3 = -359415872;
        var3 = Integer.rotateLeft(var3 * 1127644149, 6) ^ -583608813;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ 1191753906;
        if ((var4 ^ var3) != 1191753906) {
            int var10000 = (-1382348942 ^ var3) - 1280799322;
        }

        return Cls_187.id_3587(var0, var1, var2);
    }

    private static void id_0957() {
        int var0 = 672750245;
        var0 = Integer.rotateLeft(var0 * -700347861, 5) ^ 455027629;
        int var1 = var0 ^ -2097715376;
        if ((var1 ^ var0) != -2097715376) {
            int var10000 = (-1427227147 ^ var0) - -896627242;
        }

        Cls_834.id_0022();
    }

    private void id_10321() {
        try {
            int var1 = 1684818193;
            var1 = Integer.rotateLeft(var1 * 1075391449, 9) ^ 265133791;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 14);
            int var2 = var1 ^ 1920227537;
            if ((var2 ^ var1) != 1920227537) {
                int var10000 = (370676160 ^ var1) - 1709112996;
            }

            if ((248 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        this.id_10192 = null;
        this.id_5768 = -1;
        this.id_11219 = null;
        this.id_8735 = null;
        this.id_11220 = false;
    }

    private static void id_11245(AnchorTapModule var0) {
        int var1 = 1355223884;
        var1 = Integer.rotateLeft(var1 * 2120914291, 10) ^ -1181103320;
        int var2 = var1 ^ 1439071693;
        if ((var2 ^ var1) != 1439071693) {
            int var10000 = (83979905 ^ var1) + -1219140354;
        }

        var0.id_11227();
    }

    private static class_2338 id_11232(class_3965 var0) {
        int var1 = -1870682978;
        var1 = Integer.rotateLeft(var1 * 524100563, 20) ^ 1799034507;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 952869035;
        if ((var2 ^ var1) != 952869035) {
            int var10000 = (-1464597451 ^ var1) - 1663154301;
        }

        return var0.method_17777();
    }

    private static boolean id_9050() {
        int var0 = 920216457;
        var0 = Integer.rotateLeft(var0 * 1682177933, 26) ^ 612741971;
        int var1 = var0 ^ 1727727771;
        if ((var1 ^ var0) != 1727727771) {
            int var10000 = (1344432914 ^ var0) + 790365781;
        }

        return Cls_834.id_0025();
    }

    private static void id_11228(AnchorTapModule var0) {
        int var1 = -906258596;
        var1 = Integer.rotateLeft(var1 * 1730109533, 26) ^ -273069351;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1681161965;
        if ((var2 ^ var1) != -1681161965) {
            int var10000 = (1378883151 ^ var1) - 1565092818;
        }

        var0.id_2896();
    }

    private static float id_11247(int var0) {
        int var1 = -968355535;
        var1 = Integer.rotateLeft(var1 * 1772754223, 8) ^ -1370455436;
        int var2 = var1 ^ 1423614908;
        if ((var2 ^ var1) != 1423614908) {
            int var10000 = (-1835879795 ^ var1) - -1096886382;
        }

        return Float.intBitsToFloat(var0);
    }

    private static void id_11237(AnchorTapModule var0, Cls_700 var1, int var2, class_3965 var3, class_2338 var4, boolean var5) {
        int var6 = -1504333272;
        var6 = Integer.rotateLeft(var6 * 1405002095, 4) ^ 1463538436;
        var6 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var6;
        var6 = Integer.rotateRight((var4 != null ? System.identityHashCode(var4) : 0) ^ var6, 5);
        int var7 = var6 ^ 94887338;
        if ((var7 ^ var6) != 94887338) {
            int var10000 = (-1544392830 ^ var6) + -767796241;
        }

        var0.id_11238(var1, var2, var3, var4, var5);
    }

    private static void id_10174(AnchorTapModule var0) {
        int var1 = -1836511795;
        var1 = Integer.rotateLeft(var1 * -140786177, 19) ^ -1367883362;
        int var2 = var1 ^ 522785780;
        if ((var2 ^ var1) != 522785780) {
            int var10000 = (-1918886343 ^ var1) + 1887984987;
        }

        var0.id_11227();
    }

    private void id_11227() {
        try {
            int var1 = -771542924;
            var1 = Integer.rotateLeft(var1 * 1334773371, 20) ^ 1942906278;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 1084435384;
            if ((var2 ^ var1) != 1084435384) {
                int var10000 = (-1835000884 ^ var1) + 376185809;
            }

            if ((938 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        this.id_11218 = Cls_423.id_7171;
        this.id_10321();
        this.Cls_205 = null;
        this.id_6941 = null;
        this.id_7231 = false;
        this.Cls_118 = false;
        this.id_11221 = -1;
        this.id_10143 = 0;
        this.id_11222 = 0;
    }

    private static void id_11235(AnchorTapModule var0) {
        int var1 = -1642714106;
        var1 = Integer.rotateLeft(var1 * 998417027, 23) ^ -1715338482;
        int var2 = var1 ^ 1298100837;
        if ((var2 ^ var1) != 1298100837) {
            int var10000 = (-750166429 ^ var1) + 1205976500;
        }

        var0.id_11227();
    }

    private static boolean id_6140() {
        int var0 = 345441325;
        var0 = Integer.rotateLeft(var0 * -583936029, 22) ^ -1088004837;
        int var1 = var0 ^ -2047264231;
        if ((var1 ^ var0) != -2047264231) {
            int var10000 = (-1855046092 ^ var0) - 1485334717;
        }

        return Cls_834.id_0025();
    }

    private static boolean id_11231(class_2680 var0, class_2248 var1) {
        int var2 = Cls_360.id_6324(1310705986);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 17);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 712038218;
        if ((var3 ^ var2) != 712038218) {
            int var10000 = Integer.rotateLeft(1685003784 ^ var2, 15) + 768754227;
        }

        return var0.method_27852(var1);
    }

    private static boolean id_9440() {
        int var0 = -1755029722;
        var0 = Integer.rotateLeft(var0 * -434536159, 16) ^ 1284026553;
        int var1 = var0 ^ -1438736174;
        if ((var1 ^ var0) != -1438736174) {
            int var10000 = (1029373940 ^ var0) - -234576691;
        }

        return Cls_834.id_0021();
    }

    private static void id_5505(AnchorTapModule var0) {
        int var1 = 1348003437;
        var1 = Integer.rotateLeft(var1 * -2003388861, 21) ^ 2072270149;
        int var2 = var1 ^ -1747599319;
        if ((var2 ^ var1) != -1747599319) {
            int var10000 = (-947050940 ^ var1) - -1118353849;
        }

        var0.id_11227();
    }

    private static class_3965 id_11239(AnchorTapModule var0) {
        int var1 = -232588140;
        var1 = Integer.rotateLeft(var1 * -414639701, 14) ^ -269297220;
        int var2 = var1 ^ -1801029331;
        if ((var2 ^ var1) != -1801029331) {
            int var10000 = (1719961017 ^ var1) + -1382068967;
        }

        return var0.Cls_625();
    }

    private static void id_6627(class_7204 var0) {
        int var1 = 1963741655;
        var1 = Integer.rotateLeft(var1 * -2059502933, 25) ^ -726818337;
        int var2 = var1 ^ -1746304275;
        if ((var2 ^ var1) != -1746304275) {
            int var10000 = (-488254662 ^ var1) + -303923496;
        }

        Cls_187.id_3583(var0);
    }

    private static class_2680 id_3358(class_638 var0, class_2338 var1) {
        int var2 = 93103189;
        var2 = Integer.rotateLeft(var2 * -1860681645, 19) ^ -1719059788;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 28);
        int var3 = var2 ^ -2073154210;
        if ((var3 ^ var2) != -2073154210) {
            int var10000 = (-2115860213 ^ var2) + -2128079427;
        }

        return var0.method_8320(var1);
    }

    private void id_11224(Cls_024 var1) {
        int var4 = 330807067;
        var4 = Integer.rotateLeft(var4 * 527043091, 7) ^ -762721358;
        var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 4);
        var4 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 20);
        int var5 = var4 ^ 304175460;
        if ((var5 ^ var4) != 304175460) {
            int var10000 = (26668671 ^ var4) + 2133897968;
        }

        if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1761 != null) {
            boolean var2 = mc.field_1690.field_1904.method_1434() && mc.field_1755 == null;
            if (!var2) {
                this.id_9700 = false;
            }

            if (var2 && !this.id_6722 && this.id_11218 == Cls_423.id_7171) {
                this.id_8555();
            }

            this.id_6722 = var2;
            if (this.id_11218 == Cls_423.id_5877 && this.id_10143-- <= 0) {
                this.id_11218 = Cls_423.id_7172;
            }

            if (this.id_11218 == Cls_423.id_7172) {
                this.id_11234();
            }

            if (this.id_11218 == Cls_423.Cls_405 && this.id_11219 != null) {
                float[] var3 = Cls_187.Cls_784(this.id_11219.method_17784());
                Cls_187.id_0613(var3[0], var3[1]);
            }
        } else {
            this.id_2896();
        }
    }

    private void id_11225(Cls_055 var1) {
        int var4 = 0;
        int var2 = 52367054;
        var2 = Integer.rotateLeft(var2 * 101535253, 25) ^ -1638262337;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 20);
        int var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -839013844 ^ -416685008)));

        while (true) {
            var4 = Integer.reverse(var3) ^ var2 ^ -416685008;
            switch (var4 & 15) {
                case 0:
                    if (var4 == -266981088) {
                        int var131 = Integer.rotateLeft(1595101292 ^ var2, 14) - -2018223025;
                        var3 = Integer.reverse(var2 ^ 1080815398 ^ -416685008) ^ -1421976062 ^ -1421976062;
                        var131 = Integer.rotateLeft(111683076 ^ var2, 3) - -759547465;
                        var3 = (int)(Integer.reverse(var2 ^ -839013844 ^ -416685008) ^ -8554172922421947575L ^ -8554172922421947575L);
                        continue;
                    }

                    if (var4 == 987371808) {
                        int var129 = (Integer.rotateRight(594594102 ^ var2, 7) - 1325792453) * 594594103;
                        var3 = Integer.reverse(var2 ^ -1250856393 ^ -416685008) + 1386168667 - 1386168667;
                        var129 = Integer.rotateLeft(-1317433020 ^ var2, 9) - -2112473481;
                        var3 = Integer.reverse(var2 ^ -839013844 ^ -416685008) ^ -1744752194 ^ -1744752194;
                        var4++;
                        continue;
                    }

                    if (var4 == -78102592) {
                        int var125 = (Integer.rotateRight(819190130 ^ var2, 9) + -301665271) * 819190131;
                        var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 556377439 ^ -416685008)));
                        var125 = (Integer.rotateRight(-467550885 ^ var2, 15) + -1535931072) * -467550885;
                        var125 = (int)(-933585284801173655L ^ var2 ^ -8704688996188140601L);
                        var3 = Integer.reverse(var2 ^ -1200348626 ^ -416685008);
                        var125 = (int)(-389538949430292479L ^ var2 ^ -3046800882870757151L);
                        var3 = Integer.reverse(var2 ^ -839013844 ^ -416685008) ^ 480979325 ^ 480979325;
                        var4 += 3;
                        continue;
                    }
                    break;
                case 3:
                    if (var4 == -764875693) {
                        int var122 = Integer.rotateRight(696938830 ^ var2, 8) - 203511725;
                        if (mc.field_1724 != null) {
                            var122 = (int)(367046057605989580L ^ var2 ^ -462917399360854047L);
                            var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 1609320933 ^ -416685008)));
                            var4 += 5;
                        } else {
                            try {
                                var4 += 4;
                                if ((6485126426780741573L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = Integer.reverse(var2 ^ 820264822 ^ -416685008) ^ 425845133 ^ 425845133;
                            } catch (ArithmeticException var11) {
                                var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 820264822 ^ -416685008)));
                            }

                            var4 += 4;
                        }
                        continue;
                    }
                    break;
                case 4:
                    if (var4 == -672151468) {
                        int var120 = Integer.rotateRight(-2144575545 ^ var2, 3) - -1984087980;
                        this.id_10143 = Math.max(1, Math.round(this.id_11216.id_0175()));
                        this.id_11218 = Cls_423.id_5877;
                        var3 = (int)(Integer.reverse(var2 ^ 1282719132 ^ -416685008) ^ 8462182576953008405L ^ 8462182576953008405L);
                        var120 = Integer.rotateRight(-820888145 ^ var2, 12) - 395515756;
                        var3 = (int)(Integer.reverse(var2 ^ -1013548055 ^ -416685008) ^ -5814467901024040102L ^ -5814467901024040102L);
                        var4 += 3;
                        continue;
                    }
                    break;
                case 5:
                    if (var4 == -1170949627) {
                        int var118 = Integer.rotateRight(-1623413046 ^ var2, 6) + 1287047601;
                        var3 = Integer.reverse(var2 ^ 653669297 ^ -416685008);
                        var118 = (Integer.rotateRight(1547217018 ^ var2, 14) + 792331777) * 1547217019;

                        try {
                            var4 += 3;
                            var3 = Integer.reverse(var2 ^ -839013844 ^ -416685008) + 751756994 - 751756994;
                        } catch (UnsupportedOperationException var5) {
                            var3 = Integer.reverse(var2 ^ -839013844 ^ -416685008) ^ 1424205910 ^ 1424205910;
                        }

                        var4 -= 2;
                        continue;
                    }

                    if (var4 == 1609320933) {
                        int var116 = (Integer.rotateRight(-857652326 ^ var2, 12) + -744173855) * -857652325;
                        if (mc.field_1687 == null) {
                            var116 = (int)(-4665883744949593252L ^ var2 ^ 1988386200106226607L);
                            var3 = Integer.reverse(var2 ^ 820264822 ^ -416685008) + 1093044687 - 1093044687;
                            var4--;
                        } else {
                            try {
                                var4++;
                                var3 = Integer.reverse(var2 ^ 1117271466 ^ -416685008) + 746148156 - 746148156;
                            } catch (IllegalArgumentException var13) {
                                var3 = Integer.reverse(var2 ^ 1117271466 ^ -416685008) + 1363695138 - 1363695138;
                            }

                            var4 += 5;
                        }
                        continue;
                    }

                    int var112 = (Integer.rotateLeft(2119439857 ^ var2, 18) + 1351370602) * 2119439857;
                    var112 = (int)(-4834970664419660977L ^ var2 ^ -8437349753419148260L);
                    if (var4 == -1510311435) {
                        var112 = (Integer.rotateRight(1277686910 ^ var2, 12) - 1026833021) * 1277686911;
                        var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 1409972482 ^ -416685008)));
                        var112 = Integer.rotateRight(-1331460242 ^ var2, 9) - 1747649933;
                        var3 = (int)(Integer.reverse(var2 ^ -839013844 ^ -416685008) ^ -5379465613821104409L ^ -5379465613821104409L);
                        var4--;
                        continue;
                    }
                    break;
                case 6:
                    if (var4 == 1435275382) {
                        int var110 = Integer.rotateLeft(1305948873 ^ var2, 12) + 1902953874;
                        var110 = (int)(-8113906581183861937L ^ var2 ^ -4280527297356188902L);

                        try {
                            if ((7571585209472964425L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = (int)(Integer.reverse(var2 ^ -839013844 ^ -416685008) ^ -5037694536749775086L ^ -5037694536749775086L);
                        } catch (IllegalStateException var8) {
                            var3 = (int)(Integer.reverse(var2 ^ -839013844 ^ -416685008) ^ 3254650004769439290L ^ 3254650004769439290L);
                        }

                        var4 -= 4;
                        continue;
                    }

                    if (var4 == 820264822) {
                        int var109 = (Integer.rotateRight(-1017522881 ^ var2, 11) - -1405193764) * -1017522881;
                        this.id_2896();
                        return;
                    }

                    int var105 = Integer.rotateRight(-1069592025 ^ var2, 11) - 1275630068;
                    if (var4 == -1187873834) {
                        var105 = Integer.rotateRight(1144796262 ^ var2, 11) - 1202190229;
                        Cls_834.id_0022();
                        var3 = Integer.reverse(var2 ^ 1609305219 ^ -416685008) ^ -605186520 ^ -605186520;
                        var105 = Integer.rotateLeft(1930872769 ^ var2, 17) + -199241830;
                        var105 = (int)(-5646271501094818993L ^ var2 ^ 3353074071036808857L);
                        var3 = Integer.reverse(var2 ^ -764875693 ^ -416685008) + 1888661420 - 1888661420;
                        continue;
                    }
                    break;
                case 7:
                    if (var4 == 18285239) {
                        int var103 = (Integer.rotateLeft(1425730356 ^ var2, 13) - 1321212551) * 1425730357;
                        id_0432.id_3490(this.id_11221);
                        if (!this.id_11220) {
                            var3 = Integer.reverse(var2 ^ 1233914598 ^ -416685008);
                            var103 = Integer.rotateRight(-1407678706 ^ var2, 8) - -615122451;
                            var3 = Integer.reverse(var2 ^ -672151468 ^ -416685008) + 1291973248 - 1291973248;
                            var4 += 3;
                        } else {
                            try {
                                if ((-3780619193956747501L ^ var2 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var3 = Integer.reverse(var2 ^ -811803153 ^ -416685008) + 1875620262 - 1875620262;
                            } catch (UnsupportedOperationException var17) {
                                var3 = Integer.reverse(var2 ^ -811803153 ^ -416685008);
                            }

                            var4 -= 3;
                        }
                        continue;
                    }
                    break;
                case 8:
                    if (var4 == -394099272) {
                        int var102 = (Integer.rotateRight(2074778491 ^ var2, 18) + -33131744) * 2074778491;
                        var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -839013844 ^ -416685008)));
                        continue;
                    }

                    if (var4 == -313957944) {
                        int var101 = (Integer.rotateRight(-2033917606 ^ var2, 3) + 1446308129) * -2033917605;

                        try {
                            var4 += 3;
                            var3 = Integer.reverse(var2 ^ -839013844 ^ -416685008);
                        } catch (IllegalStateException var7) {
                            var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -839013844 ^ -416685008)));
                        }

                        var4--;
                        continue;
                    }

                    int var97 = Integer.rotateRight(-1168159034 ^ var2, 10) - -1779947211;
                    if (var4 == 256323064) {
                        var97 = Integer.rotateLeft(-1220270296 ^ var2, 9) + 899570963;
                        var97 = (int)(1067521227682478095L ^ var2 ^ -3693566510233964432L);
                        var3 = Integer.reverse(var2 ^ -511585829 ^ -416685008);
                        var97 = (int)(7697963776498068877L ^ var2 ^ -5766574239557781384L);
                        var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -839013844 ^ -416685008)));
                        continue;
                    }
                    break;
                case 9:
                    if (var4 == -1435781655) {
                        int var96 = (Integer.rotateRight(429442678 ^ var2, 6) - 501065605) * 429442679;

                        try {
                            var4 -= 2;
                            if ((-2130658322656740609L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = Integer.reverse(var2 ^ -839013844 ^ -416685008) ^ 165669569 ^ 165669569;
                        } catch (ArithmeticException var6) {
                            var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -839013844 ^ -416685008)));
                        }

                        var4 += 5;
                        continue;
                    }

                    if (var4 == 361217193) {
                        int var95 = Integer.rotateRight(1822411554 ^ var2, 16) + 733427801;

                        try {
                            var4 += 4;
                            var3 = Integer.reverse(var2 ^ -839013844 ^ -416685008) + -1574697785 - -1574697785;
                        } catch (IllegalArgumentException var9) {
                            var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -839013844 ^ -416685008)));
                        }
                        continue;
                    }

                    if (var4 == -252268503) {
                        int var93 = (Integer.rotateLeft(-1490179560 ^ var2, 7) + 1122318371) * -1490179559;
                        if (this.id_11218 != Cls_423.Cls_405) {
                            try {
                                var4 += 3;
                                if ((1077544138348754073L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = Integer.reverse(var2 ^ 107062143 ^ -416685008) + -34879736 - -34879736;
                            } catch (ArithmeticException var16) {
                                var3 = (int)(Integer.reverse(var2 ^ 107062143 ^ -416685008) ^ -7824142031329528414L ^ -7824142031329528414L);
                            }

                            var4 -= 3;
                        } else {
                            var3 = Integer.reverse(var2 ^ 1141247659 ^ -416685008) + -1072154614 - -1072154614;
                            var93 = (Integer.rotateLeft(-1397579600 ^ var2, 8) + -302050165) * -1397579599;
                            var4--;
                        }
                        continue;
                    }

                    if (var4 == -1013548055) {
                        int var92 = Integer.rotateLeft(785365704 ^ var2, 8) + -1350222477;
                        return;
                    }
                    break;
                case 10:
                    if (var4 == 1117271466) {
                        int var89 = Integer.rotateLeft(-1562748244 ^ var2, 7) - -1127310833;
                        if (mc.field_1761 == null) {
                            var89 = (int)(-4515788483376045166L ^ var2 ^ -7356256605173567624L);
                            var3 = Integer.reverse(var2 ^ -1961981862 ^ -416685008);
                            var89 = (int)(3599781327154958004L ^ var2 ^ 100795513989746232L);
                            var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 820264822 ^ -416685008)));
                        } else {
                            try {
                                var4--;
                                if ((-8628303055978718581L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = Integer.reverse(var2 ^ -252268503 ^ -416685008);
                            } catch (IllegalStateException var10) {
                                var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -252268503 ^ -416685008)));
                            }
                        }
                        continue;
                    }
                    break;
                case 11:
                    if (var4 == 1141247659) {
                        int var88 = (Integer.rotateRight(-486303854 ^ var2, 15) + -2117273111) * -486303853;
                        this.id_11249();

                        try {
                            var4 += 2;
                            var3 = (int)(Integer.reverse(var2 ^ -1013548055 ^ -416685008) ^ 173113883371193870L ^ 173113883371193870L);
                        } catch (IllegalStateException var14) {
                            var3 = Integer.reverse(var2 ^ -1013548055 ^ -416685008) + -467221424 - -467221424;
                        }

                        var4--;
                        continue;
                    }
                    break;
                case 12:
                    if (var4 == -839013844) {
                        int var83 = Integer.rotateLeft(1579825065 ^ var2, 14) + 1803181234;
                        var83 = (int)(-7162806345730299057L ^ var2 ^ -3577965755486399264L);
                        if (!Cls_834.id_0021()) {
                            var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -116919718 ^ -416685008)));
                            var83 = Integer.rotateLeft(-2064822044 ^ var2, 3) - 488270551;
                            var3 = Integer.reverse(var2 ^ -1187873834 ^ -416685008) ^ 1377248760 ^ 1377248760;
                        } else {
                            var83 = (int)(5996058091919326081L ^ var2 ^ 8309447361334414269L);
                            var3 = Integer.reverse(var2 ^ -196879395 ^ -416685008) ^ 23590314 ^ 23590314;
                            var83 = (int)(258340769258667155L ^ var2 ^ 7093136290354408186L);
                            var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -764875693 ^ -416685008)));
                            var4 += 2;
                        }
                        continue;
                    }
                    break;
                case 13:
                    if (var4 == 1616596765) {
                        int var79 = Integer.rotateLeft(1451943976 ^ var2, 13) + 2133834771;
                        var3 = Integer.reverse(var2 ^ -1207974468 ^ -416685008) ^ -1608355724 ^ -1608355724;
                        var79 = (Integer.rotateRight(1196719451 ^ var2, 11) + -1483158208) * 1196719451;
                        var79 = (int)(-8660682987252388637L ^ var2 ^ -2874425034269482417L);
                        var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 243020342 ^ -416685008)));
                        var79 = (int)(-1166875061461297169L ^ var2 ^ 2868806291344093773L);
                        var3 = Integer.reverse(var2 ^ -839013844 ^ -416685008);
                        var4++;
                        continue;
                    }

                    if (var4 == 68620365) {
                        int var77 = (Integer.rotateLeft(406816984 ^ var2, 6) + -200330909) * 406816985;
                        var3 = Integer.reverse(var2 ^ 1994078217 ^ -416685008) + 631259488 - 631259488;
                        var77 = Integer.rotateRight(-1823658841 ^ var2, 5) - -625604748;
                        var3 = (int)(Integer.reverse(var2 ^ -839013844 ^ -416685008) ^ 2161879657101617967L ^ 2161879657101617967L);
                        var4 -= 5;
                        continue;
                    }
                    break;
                case 14:
                    if (var4 == 1591455662) {
                        int var74 = (Integer.rotateRight(1498323894 ^ var2, 14) - -723355067) * 1498323895;
                        var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 283042115 ^ -416685008)));
                        var74 = Integer.rotateRight(1227176202 ^ var2, 12) + -538998927;
                        var74 = (int)(4474842968164641441L ^ var2 ^ 6233477234374857186L);
                        var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -839013844 ^ -416685008)));
                        continue;
                    }
                    break;
                case 15:
                    if (var4 == -1107903585) {
                        int var71 = Integer.rotateLeft(250489345 ^ var2, 4) + -751520422;
                        var71 = (int)(-3720953798213702833L ^ var2 ^ -790237586144086680L);
                        var71 = (int)(1612559452505370939L ^ var2 ^ 1296560862270685456L);
                        var3 = Integer.reverse(var2 ^ -839013844 ^ -416685008);
                        var4 -= 4;
                        continue;
                    }

                    if (var4 == 288184719) {
                        int var70 = (Integer.rotateLeft(1641472880 ^ var2, 15) + -580703797) * 1641472881;
                        if (mc.field_1687 == null) {
                            try {
                                var4 -= 3;
                                var3 = (int)(Integer.reverse(var2 ^ 820264822 ^ -416685008) ^ -642527843575917744L ^ -642527843575917744L);
                            } catch (IllegalStateException var12) {
                                var3 = Integer.reverse(var2 ^ 820264822 ^ -416685008) ^ -1961066613 ^ -1961066613;
                            }

                            var4 += 4;
                        } else {
                            var3 = Integer.reverse(var2 ^ 1117271466 ^ -416685008);
                            var4 -= 3;
                        }
                        continue;
                    }

                    if (var4 == -811803153) {
                        int var69 = (Integer.rotateLeft(-118738180 ^ var2, 18) - 687328191) * -118738179;
                        this.id_11227();

                        try {
                            var4 += 3;
                            if ((4002355055494066941L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = Integer.reverse(var2 ^ -1013548055 ^ -416685008) + -548205710 - -548205710;
                        } catch (IllegalArgumentException var15) {
                            var3 = Integer.reverse(var2 ^ -1013548055 ^ -416685008);
                        }

                        var4 -= 2;
                        continue;
                    }

                    if (var4 == 107062143) {
                        int var10000 = (Integer.rotateRight(1210887315 ^ var2, 12) + -1043954424) * 1210887315;
                        if (this.id_11218 == Cls_423.id_0806) {
                            var3 = Integer.reverse(var2 ^ 2052326564 ^ -416685008) ^ 153612145 ^ 153612145;
                            var10000 = (Integer.rotateRight(-1354843689 ^ var2, 8) - 1022763076) * -1354843689;
                            var3 = Integer.reverse(var2 ^ 18285239 ^ -416685008);
                            var4 += 3;
                        } else {
                            var3 = (int)(Integer.reverse(var2 ^ -1013548055 ^ -416685008) ^ 7085261193883089353L ^ 7085261193883089353L);
                            var4++;
                        }
                        continue;
                    }
            }

            int var124 = (Integer.rotateRight(-1852226145 ^ var2, 5) - -1511191172) * -1852226145;
            var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -839013844 ^ -416685008)));
        }
    }

    private static CallSite id_11253(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1439768561;
            var15 = Integer.rotateLeft(var15 * 913789039, 19) ^ 1869762969;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 2);
            int var16 = var15 ^ 2088902299;
            if ((var16 ^ var15) != 2088902299) {
                int var10000 = (693305706 ^ var15) - 2069951424;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_3139 ^ var1.hashCode()) + var5 + id_8221 + var8 ^ id_3139, 14) + id_8221);
            }

            String[] var9 = id_7076(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }
}
