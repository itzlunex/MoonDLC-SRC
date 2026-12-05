package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;

public class Cls_125 implements Cls_195 {
    public final double id_0941;
    public final double id_2635;
    public final double id_2636;
    public final double id_2637;
    private static final int id_1608 = 244786547;
    private static final int id_0348 = 266668803;
    private static final int wg7dwjn = -1149497883;
    private static final int c5kg6bi0pysk = -1217833304;

    public Cls_125(double var1, double var3, double var5, double var7) {
        this.id_0941 = var1;
        this.id_2635 = var3;
        this.id_2636 = var5;
        this.id_2637 = var7;
    }



    private static int id_2638(int var0, int var1) {
        int var2 = -850111277;
        var2 = Integer.rotateLeft(var2 * -267585097, 20) ^ 77754410;
        var2 = Integer.rotateLeft(var1 ^ var2, 16);
        int var3 = var2 ^ 874793506;
        if ((var3 ^ var2) != 874793506) {
            int var10000 = (-110092559 ^ var2) - -2113965865;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static float id_2639(Cls_125 var0, float var1, float var2, float var3) {
        int var4 = -1373302749;
        var4 = Integer.rotateLeft(var4 * -1037486823, 4) ^ 1131352824;
        var4 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var4, 12);
        var4 = Integer.rotateRight(Float.floatToIntBits(var2) ^ var4, 26);
        int var5 = var4 ^ -1677491665;
        if ((var5 ^ var4) != -1677491665) {
            int var10000 = (841388556 ^ var4) + -1933518378;
        }

        return var0.id_2640(var1, var2, var3);
    }

    private static float id_2641(int var0) {
        int var1 = -904793785;
        var1 = Integer.rotateLeft(var1 * 908640527, 16) ^ -1097646311;
        int var2 = var1 ^ -22963708;
        if ((var2 ^ var1) != -22963708) {
            int var10000 = (883977027 ^ var1) + -235651168;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_2642(Cls_125 var0, float var1, float var2, float var3) {
        int var4 = -2095709424;
        var4 = Integer.rotateLeft(var4 * -1101668323, 7) ^ 309672630;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var4, 17);
        int var5 = var4 ^ -1463979844;
        if ((var5 ^ var4) != -1463979844) {
            int var10000 = (732656556 ^ var4) + -750367411;
        }

        return var0.id_2643(var1, var2, var3);
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        float var5 = 0.0F;
        float var6 = 0.0F;
        float var7 = 0.0F;
        float var8 = 0.0F;
        int var11 = 0;
        int var9 = 644152219;
        var9 = Integer.rotateLeft(var9 * -1692103551, 11) ^ 238900139;
        var9 = Integer.rotateRight(System.identityHashCode(this) ^ var9, 15);
        var9 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var9, 4);
        int var10 = var9 - -596766086;

        while (true) {
            switch (var9 - var10) {
                case -2144134582:
                    int var83 = (Integer.rotateRight(-686696941 ^ var9, 13) + 260475784) * -686696941;
                    var10 = Integer.reverse(Integer.reverse(var9 - 833724332));
                    var83 = (Integer.rotateLeft(-41287208 ^ var9, 18) + -1206658973) * -41287207;
                    var10 = var9 - 704210625 ^ -1871358615 ^ -1871358615;
                    var83 = Integer.rotateLeft(-1089991904 ^ var9, 10) + 643233819;
                    var10 = (int)(var9 - -596766086 ^ 2923015292895456066L ^ 2923015292895456066L);
                    break;
                case -1864011347:
                    int var81 = (Integer.rotateRight(951457331 ^ var9, 10) + -496349336) * 951457331;
                    var81 = (int)(-1086550839165086854L ^ var9 ^ 7708278964922502150L);
                    var10 = Integer.reverse(Integer.reverse(var9 - -596766086));
                    break;
                case -1565171695:
                    int var77 = Integer.rotateLeft(-1398728403 ^ var9, 8) - -337663058;
                    var77 = (int)(7931884648745200463L ^ var9 ^ -7831615603537776138L);
                    if (var1 >= var4) {
                        try {
                            var10 = var9 - -688645002;
                        } catch (UnsupportedOperationException var15) {
                            var10 = (int)(var9 - -688645002 ^ 1477029032823292421L ^ 1477029032823292421L);
                        }

                        var11 -= 3;
                    } else {
                        var77 = (int)(-5316136081256247385L ^ var9 ^ 7619011505759502755L);
                        var10 = var9 - -992329917 + -761069875 - -761069875;
                        var77 = (int)(7515977392481237499L ^ var9 ^ -4158166230922855091L);
                        var10 = var9 - -913686571 ^ 69544086 ^ 69544086;
                        var11 += 3;
                    }
                    break;
                case -1417569765:
                    int var76 = Integer.rotateRight(-1827509169 ^ var9, 5) - -744964916;

                    try {
                        var11 -= 2;
                        if ((-3042319227233555103L ^ var9 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var10 = var9 - -596766086 ^ 1125480708 ^ 1125480708;
                    } catch (IllegalArgumentException var12) {
                        var10 = (int)(var9 - -596766086 ^ 364731851737597814L ^ 364731851737597814L);
                    }
                    break;
                case -1227167165:
                    return var8;
                case -913686571:
                    int var74 = (Integer.rotateRight(-1345294213 ^ var9, 8) + 1318796832) * -1345294213;
                    var5 = var1 / var4;
                    var6 = id_2642(this, (float)this.id_0941, (float)this.id_2635, var5);
                    var7 = this.Cls_101(var6, (float)this.id_2636, (float)this.id_2637);
                    var8 = var2 + var3 * var7;
                    var74 = (int)(4730672433786737216L ^ var9 ^ -8180905694948020580L);
                    var10 = var9 - -1227167165;
                    var11--;
                    break;
                case -688645002:
                    int var71 = Integer.rotateRight(460656034 ^ var9, 6) + 1468679641;
                    var8 = var2 + var3;
                    var10 = var9 - 1430939901 ^ -1912217304 ^ -1912217304;
                    var71 = (Integer.rotateLeft(1396318329 ^ var9, 13) + 409439714) * 1396318329;
                    var71 = (int)(-7959955918000166065L ^ var9 ^ -2163835472492065088L);
                    var10 = var9 - -1227167165;
                    var11 += 3;
                    break;
                case -676552687:
                    int var70 = (Integer.rotateRight(-912281025 ^ var9, 12) - 1857303772) * -912281025;
                    var10 = Integer.reverse(Integer.reverse(var9 - -596766086));
                    var11 -= 5;
                    break;
                case -669939207:
                    int var67 = (Integer.rotateLeft(-269390412 ^ var9, 16) - 312076295) * -269390411;
                    var10 = var9 - 483940257;
                    var67 = Integer.rotateLeft(-2002008063 ^ var9, 4) + -1859463334;
                    var67 = (int)(5339411241776769871L ^ var9 ^ 3533218056131656163L);

                    try {
                        var11 -= 3;
                        if ((-9173334456345524761L ^ var9 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var10 = var9 - -596766086;
                    } catch (ArithmeticException var14) {
                        var10 = Integer.reverse(Integer.reverse(var9 - -596766086));
                    }
                    break;
                case -596766086:
                    int var65 = Integer.rotateLeft(562142761 ^ var9, 7) + 319800882;
                    var65 = (int)(-2075262140161922225L ^ var9 ^ -7108787863344878665L);
                    if (!(var4 <= 0.0F)) {
                        try {
                            var11 += 3;
                            if ((4127681654999628331L ^ var9 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var10 = var9 - 801777257 + 2093658097 - 2093658097;
                        } catch (NoSuchElementException var19) {
                            var10 = var9 - 801777257;
                        }

                        var11 -= 4;
                    } else {
                        try {
                            var11 -= 3;
                            if ((-4240297218535880379L ^ var9 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var10 = var9 - 1130820484 + 179622023 - 179622023;
                        } catch (UnsupportedOperationException var18) {
                            var10 = var9 - 1130820484;
                        }

                        var11--;
                    }
                    break;
                case -516006873:
                    int var62 = Integer.rotateLeft(803578532 ^ var9, 8) - -785624809;
                    var62 = (int)(90256181091410385L ^ var9 ^ -5586233980492599472L);
                    var10 = var9 - -757044963 ^ 726570894 ^ 726570894;
                    var62 = (int)(6412325368352274794L ^ var9 ^ -5578441469637485525L);
                    var10 = var9 - -596766086 ^ -1759347542 ^ -1759347542;
                    var11 += 2;
                    break;
                case -473275460:
                    int var60 = Integer.rotateLeft(-584934716 ^ var9, 14) - -879862537;
                    var10 = var9 - 1629108115 ^ 1269333536 ^ 1269333536;
                    var60 = (Integer.rotateRight(-637618318 ^ var9, 14) + 1781913097) * -637618317;
                    var10 = (int)(var9 - -596766086 ^ -8977078832725745293L ^ -8977078832725745293L);
                    var11 += 5;
                    break;
                case -402791120:
                    int var59 = Integer.rotateRight(-2051081114 ^ var9, 3) - 914239381;

                    try {
                        var11 += 2;
                        if ((1999271076173432473L ^ var9 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var10 = var9 - -596766086;
                    } catch (IllegalStateException var13) {
                        var10 = (int)(var9 - -596766086 ^ 4140577051281704638L ^ 4140577051281704638L);
                    }

                    var11 -= 5;
                    break;
                case -367566527:
                    int var57 = (Integer.rotateLeft(-1768722412 ^ var9, 5) - 1077424551) * -1768722411;
                    var10 = Integer.reverse(Integer.reverse(var9 - -596766086));
                    var57 = Integer.rotateRight(315379843 ^ var9, 5) + 1260085016;
                    var11 -= 5;
                    break;
                case -254640149:
                    int var54 = (Integer.rotateRight(1537907935 ^ var9, 14) - 503750204) * 1537907935;
                    var10 = var9 - 407539777 ^ 110104905 ^ 110104905;
                    var54 = (Integer.rotateRight(1395961179 ^ var9, 13) + 398368064) * 1395961179;
                    var10 = (int)(var9 - -603416413 ^ -1159788907816260341L ^ -1159788907816260341L);
                    var54 = (Integer.rotateRight(-1067842949 ^ var9, 11) + 1329851424) * -1067842949;
                    var10 = (int)(var9 - -596766086 ^ 8294715334968245588L ^ 8294715334968245588L);
                    var11 -= 2;
                    break;
                case 311475162:
                    int var51 = (Integer.rotateLeft(359373240 ^ var9, 5) + -1671086973) * 359373241;
                    var8 = var2;
                    var10 = (int)(var9 - -1061823008 ^ -4858763855296396881L ^ -4858763855296396881L);
                    var51 = (Integer.rotateLeft(1162664245 ^ var9, 11) - 1756097702) * 1162664245;
                    var51 = (int)(-8647343357593064625L ^ var9 ^ 1396260032944316973L);
                    var10 = var9 - -1227167165 + -867082711 - -867082711;
                    var11++;
                    break;
                case 584082961:
                    int var46 = (Integer.rotateLeft(-956674287 ^ var9, 11) + 481112650) * -956674287;
                    var46 = (int)(308744154237954895L ^ var9 ^ 4551031571917415744L);
                    var10 = var9 - -1810453465 ^ -514949512 ^ -514949512;
                    var46 = (Integer.rotateLeft(-1272389648 ^ var9, 9) + -716128949) * -1272389647;
                    var46 = (int)(-6625856160019121871L ^ var9 ^ -8598551739349277239L);
                    var10 = var9 - -1138728297;
                    var46 = (int)(-5905858302903079256L ^ var9 ^ -6402764189261696571L);
                    var10 = var9 - -596766086 + 1355109354 - 1355109354;
                    var11++;
                    break;
                case 801777257:
                    int var43 = (Integer.rotateLeft(-1663081451 ^ var9, 6) - 57327046) * -1663081451;
                    var43 = (int)(6804316885842455375L ^ var9 ^ 7575198721696665866L);
                    if (!(var1 <= 0.0F)) {
                        var10 = var9 - -1288143950;
                        var43 = (Integer.rotateRight(432048626 ^ var9, 6) + 581849993) * 432048627;
                        var10 = Integer.reverse(Integer.reverse(var9 - -1565171695));
                        var11 -= 3;
                    } else {
                        try {
                            var11++;
                            if ((6145787189869148323L ^ var9 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var10 = Integer.reverse(Integer.reverse(var9 - 311475162));
                        } catch (IllegalArgumentException var16) {
                            var10 = var9 - 311475162;
                        }

                        var11 -= 2;
                    }
                    break;
                case 1130820484:
                    int var42 = (Integer.rotateRight(1948058298 ^ var9, 17) + 333509569) * 1948058299;
                    var8 = var2;

                    try {
                        var11 += 3;
                        var10 = Integer.reverse(Integer.reverse(var9 - -1227167165));
                    } catch (UnsupportedOperationException var17) {
                        var10 = var9 - -1227167165;
                    }

                    var11 += 5;
                    break;
                case 1189164229:
                    int var40 = (Integer.rotateRight(2077040503 ^ var9, 18) - 36990628) * 2077040503;
                    var10 = (int)(var9 - 92189992 ^ 6380457471126238452L ^ 6380457471126238452L);
                    var40 = Integer.rotateLeft(2100555876 ^ var9, 18) - 765967191;
                    var10 = var9 - -596766086 ^ -1064839208 ^ -1064839208;
                    break;
                default:
                    int var10000 = (Integer.rotateLeft(-2080767076 ^ var9, 3) - -6025441) * -2080767075;
                    var10 = var9 - -596766086;
            }
        }
    }

    private float id_2644(float var1, float var2, float var3) {
        try {
            int var4 = 1169360167;
            var4 = Integer.rotateLeft(var4 * -1431373969, 6) ^ -1951476006;
            var4 = Integer.rotateLeft(Float.floatToIntBits(var2) ^ var4, 10);
            var4 = Integer.rotateRight(Float.floatToIntBits(var3) ^ var4, 2);
            int var5 = var4 ^ -302624200;
            if ((var5 ^ var4) != -302624200) {
                int var10000 = (-1471850721 ^ var4) - 2089260485;
            }

            if ((678 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        return Float.intBitsToFloat(1151993244 + -74057116)
                * (
                    (1.0F - var1) * (1.0F - Float.intBitsToFloat(Integer.reverse(1982519364) ^ 1650152558) * var1) * var2
                        + (2.0F * var1 - Float.intBitsToFloat(Integer.rotateLeft(1361723370 ^ 1093287930, 26)) * var1 * var1) * var3
                )
            + Float.intBitsToFloat(35407203 + 1042528925) * var1 * var1;
    }

    private static float id_2645(int var0) {
        int var1 = -656540968;
        var1 = Integer.rotateLeft(var1 * -1263860715, 15) ^ -1100001723;
        var1 = Integer.rotateLeft(var0 ^ var1, 15);
        int var2 = var1 ^ 536510359;
        if ((var2 ^ var1) != 536510359) {
            int var10000 = (-953711281 ^ var1) - 1398758421;
        }

        return Float.intBitsToFloat(var0);
    }

    private static boolean Cls_618() {
        int var0 = Cls_556.id_2646(-479083272);
        int var1 = var0 ^ 186126988;
        if ((var1 ^ var0) != 186126988) {
            int var10000 = (Integer.rotateLeft(-395717004 ^ var0, 16) - 690919239) * -395717003;
        }

        return Cls_834.id_0025();
    }

    private float id_2643(float var1, float var2, float var3) {
        try {
            int var10 = 439158983;
            var10 = Integer.rotateLeft(var10 * -397106429, 27) ^ -1825799595;
            var10 = Float.floatToIntBits(var1) ^ var10;
            var10 = Float.floatToIntBits(var3) ^ var10;
            int var11 = var10 ^ -970201677;
            if ((var11 ^ var10) != -970201677) {
                int var10000 = (-603525772 ^ var10) - -1622648917;
            }

            if ((134 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var12) {
            throw null;
        }

        if (Cls_618()) {
            throw null;
        }

        float var4 = var3;
        int var5 = -29655204 - -29655212;
        float var6 = Float.intBitsToFloat(-587948339 ^ -338470047);

        for (int var7 = 0; var7 < 2048765566 + -2048765558; var7++) {
            float var8 = id_2639(this, var4, var1, var2);
            float var9 = this.id_2644(var4, var1, var2);
            if (Math.abs(var8 - var3) < id_2645(Integer.reverse(1830169537) ^ -1259098854) || Math.abs(var9) < Float.intBitsToFloat(id_2638(-834752052 ^ 279212759, 9))
                )
             {
                break;
            }

            var4 -= (var8 - var3) / var9;
            var4 = Math.max(0.0F, Math.min(1.0F, var4));
        }

        return var4;
    }

    private float id_2640(float var1, float var2, float var3) {
        float var4 = 0.0F;
        int var7 = 0;
        int var5 = -785888832;
        var5 = Integer.rotateLeft(var5 * 1281946059, 9) ^ -1318161565;
        var5 = Integer.rotateLeft(System.identityHashCode(this) ^ var5, 14);
        var5 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var5, 14);
        int var6 = Integer.reverse(Integer.reverse(-1430886442 + var5));

        while (true) {
            var7 = var6 - var5;
            if (var7 > -484616386) {
                if (var7 > 358961986) {
                    if (var7 > 1365346661) {
                        if (var7 == 2090492938) {
                            int var38 = Integer.rotateLeft(173578273 ^ var5, 4) + 1159203642;
                            var38 = (int)(-3969300627018421425L ^ var5 ^ -7977982591427396603L);
                            var38 = (int)(-338585243907031759L ^ var5 ^ -4001525488114443445L);
                            var6 = (int)(-1430886442 + var5 ^ 8146736827036825917L ^ 8146736827036825917L);
                            var7 -= 4;
                            continue;
                        }

                        if (var7 == 2122494231) {
                            int var10000 = (Integer.rotateRight(239668467 ^ var5, 4) + -1086967640) * 239668467;
                            var4 = Float.intBitsToFloat(-1598248524 + -1618782644) * (1.0F - var1) * (1.0F - var1) * var1 * var2
                                + Float.intBitsToFloat(-558402844 ^ -1627950364) * (1.0F - var1) * var1 * var1 * var3
                                + var1 * var1 * var1;
                            var6 = -1826266811 + var5 + 1021477568 - 1021477568;
                            var10000 = Integer.rotateRight(-6958098 ^ var5, 18) - -142456563;
                            var7 -= 3;
                            continue;
                        }
                    } else {
                        if (var7 == 719020335) {
                            int var44 = Integer.rotateLeft(1518875488 ^ var5, 14) + -86255653;
                            var6 = -2049359504 + var5;
                            var44 = (Integer.rotateRight(-819744622 ^ var5, 12) + 430964969) * -819744621;
                            var6 = Integer.reverse(Integer.reverse(-1430886442 + var5));
                            var44 = (Integer.rotateRight(-2090604610 ^ var5, 3) - -310988995) * -2090604609;
                            continue;
                        }

                        if (var7 == 1365346661) {
                            int var43 = (Integer.rotateLeft(-948021488 ^ var5, 11) + 749349419) * -948021487;
                            id_2647();
                            throw null;
                        }

                        int var41 = (Integer.rotateLeft(600927029 ^ var5, 7) - 1522113190) * 600927029;
                        var41 = (int)(-2205702753662735537L ^ var5 ^ 8602019436737097494L);
                    }
                } else if (var7 > 167451276) {
                    if (var7 == 183683380) {
                        int var50 = Integer.rotateLeft(196558860 ^ var5, 4) - 1871601839;

                        try {
                            var7++;
                            if ((-2043780119250789155L ^ var5 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var6 = (int)(-1430886442 + var5 ^ -1316293889246662486L ^ -1316293889246662486L);
                        } catch (ArithmeticException var9) {
                            var6 = -1430886442 + var5 ^ -688342732 ^ -688342732;
                        }
                        continue;
                    }

                    if (var7 == 358961986) {
                        int var47 = Integer.rotateRight(-1697179857 ^ var5, 6) - -999723540;
                        var6 = 1149955862 + var5 + 1706022273 - 1706022273;
                        var47 = Integer.rotateLeft(2092239461 ^ var5, 18) - 508158326;
                        var47 = (int)(-4753650183133926577L ^ var5 ^ -5350132208856673826L);

                        try {
                            var7--;
                            if ((8628824549592408715L ^ var5 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var6 = (int)(-1430886442 + var5 ^ 3304957978135142143L ^ 3304957978135142143L);
                        } catch (NoSuchElementException var10) {
                            var6 = -1430886442 + var5 + -751602201 - -751602201;
                        }
                        continue;
                    }
                } else {
                    if (var7 == 72173454) {
                        int var53 = (Integer.rotateRight(-886824713 ^ var5, 12) - -1648517852) * -886824713;

                        try {
                            var7 -= 5;
                            var6 = (int)(-1430886442 + var5 ^ -4309951333229279264L ^ -4309951333229279264L);
                        } catch (NoSuchElementException var8) {
                            var6 = (int)(-1430886442 + var5 ^ 4457440477294068860L ^ 4457440477294068860L);
                        }

                        var7--;
                        continue;
                    }

                    if (var7 == 167451276) {
                        int var51 = Integer.rotateRight(-987553917 ^ var5, 11) + -476155880;
                        var6 = -1828258232 + var5;
                        var51 = (Integer.rotateRight(663273695 ^ var5, 7) - -840107460) * 663273695;
                        var6 = -1430886442 + var5 ^ -71455087 ^ -71455087;
                        var7 += 5;
                        continue;
                    }
                }
            } else if (var7 > -1532471535) {
                if (var7 > -946031113) {
                    if (var7 == -671976724) {
                        int var58 = (Integer.rotateRight(1047082298 ^ var5, 10) + -1826942655) * 1047082299;
                        var6 = (int)(1682963584 + var5 ^ -7905721626723037018L ^ -7905721626723037018L);
                        var58 = Integer.rotateRight(-1458230941 ^ var5, 8) + 2112725560;
                        var6 = -854886290 + var5 + -1348071774 - -1348071774;
                        var58 = Integer.rotateRight(-1876448182 ^ var5, 5) + 2032892977;
                        var6 = -1430886442 + var5 + -1217194287 - -1217194287;
                        var7 -= 3;
                        continue;
                    }

                    if (var7 == -484616386) {
                        int var54 = (Integer.rotateLeft(-1396533008 ^ var5, 8) + -269605813) * -1396533007;
                        var6 = 301862286 + var5 ^ 1708876041 ^ 1708876041;
                        var54 = Integer.rotateRight(-604401305 ^ var5, 14) - -1483326796;
                        var6 = -1569379001 + var5 + 505411107 - 505411107;
                        var54 = (Integer.rotateLeft(1979755449 ^ var5, 17) + 1316121250) * 1979755449;
                        var54 = (int)(-5426268535865939121L ^ var5 ^ -686654794714528587L);
                        var6 = -1430886442 + var5 ^ 1938147118 ^ 1938147118;
                        continue;
                    }
                } else {
                    if (var7 == -1430886442) {
                        int var63 = (Integer.rotateLeft(1543786905 ^ var5, 14) + 685998274) * 1543786905;
                        var63 = (int)(-7010134689447613617L ^ var5 ^ 160021935231111356L);
                        if (id_2648()) {
                            var63 = (int)(-8436129112165107085L ^ var5 ^ 5762760968681601032L);
                            var6 = (int)(2122494231 + var5 ^ 2405540256391110153L ^ 2405540256391110153L);
                            var7 += 2;
                        } else {
                            var6 = -1581098606 + var5;
                            var63 = (Integer.rotateLeft(392683152 ^ var5, 5) + -638479701) * 392683153;
                            var6 = 1365346661 + var5;
                            var7 += 3;
                        }
                        continue;
                    }

                    if (var7 == -946031113) {
                        int var61 = (Integer.rotateRight(-597056462 ^ var5, 14) + -1255636663) * -597056461;
                        var6 = 574412463 + var5;
                        var61 = Integer.rotateRight(-1943753269 ^ var5, 4) + -53564720;
                        var6 = (int)(-1430886442 + var5 ^ -3522769066580951300L ^ -3522769066580951300L);
                        var7 -= 2;
                        continue;
                    }
                }
            } else {
                if (var7 == -2096116607) {
                    int var71 = Integer.rotateRight(-1233199193 ^ var5, 9) - 498775156;
                    var6 = Integer.reverse(Integer.reverse(-1870429212 + var5));
                    var71 = (Integer.rotateLeft(129707440 ^ var5, 3) + -200792181) * 129707441;
                    var71 = (int)(8993004948506678394L ^ var5 ^ -2754555251438431158L);
                    var6 = Integer.reverse(Integer.reverse(-1430886442 + var5));
                    var7++;
                    continue;
                }

                if (var7 == -1826266811) {
                    return var4;
                }

                int var67 = (Integer.rotateLeft(1468116604 ^ var5, 13) - -1659781057) * 1468116605;
                if (var7 == -1532471535) {
                    var67 = Integer.rotateLeft(-1879699072 ^ var5, 4) + 1932115387;
                    var67 = (int)(2823387236840906062L ^ var5 ^ -6771291508290362484L);
                    var6 = -1430886442 + var5;
                    var7 += 5;
                    continue;
                }
            }

            int var68 = Integer.rotateRight(-1886342845 ^ var5, 4) + 1726158424;
            var6 = -1430886442 + var5;
        }
    }

    private static boolean id_2648() {
        int var0 = 460488361;
        var0 = Integer.rotateLeft(var0 * 683573315, 3) ^ 945273624;
        int var1 = var0 ^ -1051946056;
        if ((var1 ^ var0) != -1051946056) {
            int var10000 = (-633410287 ^ var0) + 784173510;
        }

        return Cls_834.id_0021();
    }

    private float Cls_101(float var1, float var2, float var3) {
        int var4 = Cls_556.id_2646(-1047940848);
        var4 = System.identityHashCode(this) ^ var4;
        var4 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var4, 20);
        int var5 = var4 ^ 642227757;
        if ((var5 ^ var4) != 642227757) {
            int var10000 = (Integer.rotateLeft(-405917891 ^ var4, 15) - 374691742) * -405917891;
            var10000 = (int)(2701175714183703375L ^ var4 ^ -40388248186788056L);
        }

        return id_2641(1877120876 + -799184748) * (1.0F - var1) * (1.0F - var1) * var1 * var2
            + Float.intBitsToFloat(-1996938058 - 1220093110) * (1.0F - var1) * var1 * var1 * var3
            + var1 * var1 * var1;
    }

    private static void id_2647() {
        int var0 = 261124947;
        var0 = Integer.rotateLeft(var0 * -1840307091, 6) ^ -1186262718;
        int var1 = var0 ^ 36360547;
        if ((var1 ^ var0) != 36360547) {
            int var10000 = (230335024 ^ var0) - -2067726391;
        }

        Cls_834.id_0022();
    }

    private static String[] id_2649(String var0) {
        int var1 = Cls_556.id_2646(1654627737);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 28);
        int var2 = var1 ^ -850359481;
        if ((var2 ^ var1) != -850359481) {
            int var10000 = (Integer.rotateRight(-1345382690 ^ var1, 8) - 1316054045) * -1345382689;
        }

        return var0.split("\u0006\u001f", -1);
    }

    private static CallSite id_2650(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1723426129;
            var15 = Integer.rotateLeft(var15 * 1568581805, 3) ^ 650984119;
            int var16 = var15 ^ 99955955;
            if ((var16 ^ var15) != 99955955) {
                int var10000 = (-1665946020 ^ var15) + -797001966;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_1608 ^ var1.hashCode()) + var5 + id_0348 + var8 ^ id_1608, 28) + id_0348);
            }

            String[] var9 = id_2649(new String(var7));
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

    private static CallSite dwy8izbovkl(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ wg7dwjn ^ var1.hashCode()) + var5 + c5kg6bi0pysk + var8 ^ wg7dwjn, 3) + c5kg6bi0pysk
                );
            }

            String[] var9 = yhkdn44yqh0a9(new String(var7));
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

    private static String[] yhkdn44yqh0a9(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
