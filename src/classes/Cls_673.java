package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_673 extends Cls_776 {
    private static final int id_5381 = 1581468864;
    private static final int id_6331 = -1256640467;
    private static final int zdrz1mev1 = -245957572;
    private static final int hwx8m6hd = -663391012;

    public Cls_673(float var1, float var2) {
        super(var1, var2);
    }

    public Cls_673() {
    }



    private static float Cls_259(int var0) {
        int var1 = 1001010089;
        var1 = Integer.rotateLeft(var1 * 1695192371, 26) ^ -538989037;
        var1 = Integer.rotateRight(var0 ^ var1, 5);
        int var2 = var1 ^ 1883084496;
        if ((var2 ^ var1) != 1883084496) {
            int var10000 = (1268229497 ^ var1) - -890057814;
        }

        return Float.intBitsToFloat(var0);
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        float var5 = 0.0F;
        float var6 = 0.0F;
        float var7 = 0.0F;
        float var8 = 0.0F;
        int var11 = 0;
        int var9 = id_8593.id_1256(-714088552);
        var9 = System.identityHashCode(this) ^ var9;
        var9 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var9, 8);
        int var10 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var9 ^ -2097266614, 16)));

        while (true) {
            var11 = Integer.rotateRight(var10, 16) ^ var9;
            if (var11 > 106253570) {
                if (var11 > 925634891) {
                    if (var11 > 1202268764) {
                        if (var11 > 1397942267) {
                            if (var11 == 1487639644) {
                                int var63 = (Integer.rotateRight(1592902203 ^ var9, 14) + -2086394784) * 1592902203;
                                var10 = Integer.rotateLeft(var9 ^ 1471981052, 16) + -155280321 - -155280321;
                                var63 = (Integer.rotateLeft(1827024281 ^ var9, 16) + 876422338) * 1827024281;
                                var63 = (int)(-5884934072000255153L ^ var9 ^ -416438817072287368L);
                                var10 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var9 ^ 1385037932, 16)));
                                var63 = (Integer.rotateRight(-1184738189 ^ var9, 10) + 2001066280) * -1184738189;
                                var10 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var9 ^ -2097266614, 16)));
                                var11 += 4;
                                continue;
                            }

                            if (var11 == 2008827424) {
                                int var10000 = Integer.rotateLeft(-811690551 ^ var9, 12) + 680641170;
                                var10000 = (int)(949199541294656335L ^ var9 ^ -8459867751555942519L);
                                var8 = var2 + var3;
                                var10 = Integer.rotateLeft(var9 ^ 933552643, 16) + 629803556 - 629803556;
                                var10000 = Integer.rotateRight(457641390 ^ var9, 6) - 1375225677;
                                var10 = Integer.rotateLeft(var9 ^ 574179345, 16) ^ -952673243 ^ -952673243;
                                var11 -= 5;
                                continue;
                            }
                        } else {
                            if (var11 == 1380690927) {
                                int var69 = (Integer.rotateLeft(698101396 ^ var9, 8) - 239551271) * 698101397;
                                var10 = Integer.rotateLeft(var9 ^ -2098467044, 16);
                                var69 = Integer.rotateRight(-1077010333 ^ var9, 10) + 1045662520;

                                try {
                                    var11 -= 4;
                                    if ((3870313228594540527L ^ var9 | 1L) == 0L) {
                                        throw new UnsupportedOperationException();
                                    }

                                    var10 = Integer.rotateLeft(var9 ^ -2097266614, 16) + 19502893 - 19502893;
                                } catch (UnsupportedOperationException var13) {
                                    var10 = Integer.rotateLeft(var9 ^ -2097266614, 16) ^ 536160991 ^ 536160991;
                                }

                                var11--;
                                continue;
                            }

                            if (var11 == 1397942267) {
                                int var68 = Integer.rotateRight(-1258549209 ^ var9, 9) - -287075340;
                                var8 = var2;
                                var10 = Integer.rotateLeft(var9 ^ 574179345, 16);
                                var11 -= 5;
                                continue;
                            }

                            int var67 = Integer.rotateRight(-1216020346 ^ var9, 9) - 1031319413;
                        }
                    } else {
                        if (var11 == 1074917139) {
                            int var79 = Integer.rotateLeft(-879684444 ^ var9, 12) - -1427169513;
                            var10 = (int)(Integer.rotateLeft(var9 ^ 1502983090, 16) ^ -2937042437806599517L ^ -2937042437806599517L);
                            var79 = (Integer.rotateRight(1084251551 ^ var9, 11) - -674695812) * 1084251551;
                            var10 = Integer.rotateLeft(var9 ^ -2097266614, 16) + -306290034 - -306290034;
                            var79 = (Integer.rotateLeft(339215633 ^ var9, 5) + 1998994506) * 339215633;
                            var79 = (int)(-2987387196671726769L ^ var9 ^ -6113492345696026428L);
                            continue;
                        }

                        if (var11 == 1147996705) {
                            int var75 = Integer.rotateLeft(778924900 ^ var9, 8) - -1549887401;
                            var10 = Integer.rotateLeft(var9 ^ 1310732227, 16);
                            var75 = (Integer.rotateLeft(-1293916388 ^ var9, 9) - -1383457889) * -1293916387;
                            var75 = (int)(-7487906081876452958L ^ var9 ^ -4080718404617331206L);
                            var10 = Integer.rotateLeft(var9 ^ -1898356105, 16) + -696713379 - -696713379;
                            var75 = (int)(-4456777901059248319L ^ var9 ^ 5569146967933856157L);
                            var10 = Integer.rotateLeft(var9 ^ -2097266614, 16) ^ -906599580 ^ -906599580;
                            var11 -= 3;
                            continue;
                        }

                        int var71 = (Integer.rotateRight(1904109083 ^ var9, 17) + -1028916096) * 1904109083;
                        if (var11 == 1202268764) {
                            var71 = (Integer.rotateRight(-640352321 ^ var9, 14) - 1697159004) * -640352321;
                            var10 = (int)(Integer.rotateLeft(var9 ^ -899556185, 16) ^ 497578024577654057L ^ 497578024577654057L);
                            var71 = Integer.rotateRight(-1632512190 ^ var9, 6) + 1004974137;
                            var10 = Integer.rotateLeft(var9 ^ -2097266614, 16) ^ -1011598133 ^ -1011598133;
                            var71 = (Integer.rotateLeft(-1278418244 ^ var9, 9) - -903015425) * -1278418243;
                            continue;
                        }
                    }
                } else if (var11 > 590203217) {
                    if (var11 == 749861092) {
                        int var90 = (Integer.rotateLeft(-1796926119 ^ var9, 5) + 203109634) * -1796926119;
                        var90 = (int)(6221647449075018575L ^ var9 ^ -8378802958263320194L);
                        var5 = var3;
                        var7 = var6 / Float.intBitsToFloat(2057328742 ^ 975198310);
                        var90 = (int)(-6876239980044323871L ^ var9 ^ -7122510365742273292L);
                        var10 = (int)(Integer.rotateLeft(var9 ^ -696878278, 16) ^ 774127750173318361L ^ 774127750173318361L);
                        var90 = (int)(-3343369629986725209L ^ var9 ^ 1396937409696370402L);
                        var10 = Integer.rotateLeft(var9 ^ 106253570, 16);
                        var11--;
                        continue;
                    }

                    if (var11 == 817122586) {
                        int var87 = Integer.rotateLeft(1476051273 ^ var9, 13) + -1413806318;
                        var87 = (int)(-7689773819059967153L ^ var9 ^ 2564944136246953793L);
                        var87 = (int)(5198427893103368161L ^ var9 ^ -1139303628618252904L);
                        var10 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var9 ^ -2097266614, 16)));
                        var11++;
                        continue;
                    }

                    int var83 = Integer.rotateLeft(-1345979124 ^ var9, 8) - 1297564591;
                    if (var11 == 925634891) {
                        var83 = Integer.rotateLeft(1454188269 ^ var9, 13) - -2091559442;
                        var83 = (int)(-7773344004215346353L ^ var9 ^ -1382460937143286290L);
                        var10 = Integer.rotateLeft(var9 ^ 466643808, 16) + -828952053 - -828952053;
                        var83 = (Integer.rotateRight(1626767859 ^ var9, 15) + -1036559448) * 1626767859;
                        var10 = (int)(Integer.rotateLeft(var9 ^ -2097266614, 16) ^ 843873445555869097L ^ 843873445555869097L);
                        var11 += 4;
                        continue;
                    }
                } else {
                    if (var11 == 574179345) {
                        return var8;
                    }

                    if (var11 == 577868579) {
                        int var97 = (Integer.rotateRight(584173274 ^ var9, 7) + 1002746785) * 584173275;
                        var97 = (int)(3904531854368227428L ^ var9 ^ -6673931047606959730L);
                        var10 = Integer.rotateLeft(var9 ^ -2097266614, 16);
                        var11 += 4;
                        continue;
                    }

                    if (var11 == 590203217) {
                        int var94 = Integer.rotateLeft(-53976347 ^ var9, 18) - -1600022282;
                        var94 = (int)(4502136006263499599L ^ var9 ^ 7259946747780780324L);
                        if (var6 != 0.0F) {
                            var10 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var9 ^ -544703246, 16)));
                            var94 = Integer.rotateRight(1544517127 ^ var9, 14) - 708635156;
                            var10 = Integer.rotateLeft(var9 ^ -1389748091, 16);
                        } else {
                            try {
                                var11 += 2;
                                var10 = Integer.rotateLeft(var9 ^ -819208734, 16);
                            } catch (ArithmeticException var16) {
                                var10 = (int)(Integer.rotateLeft(var9 ^ -819208734, 16) ^ -8313449917146416523L ^ -8313449917146416523L);
                            }

                            var11 -= 3;
                        }
                        continue;
                    }
                }
            } else if (var11 > -1389748091) {
                if (var11 > -794471396) {
                    if (var11 == 31298909) {
                        int var101 = Integer.rotateLeft(1535717389 ^ var9, 14) - 435843278;
                        var101 = (int)(-7405151232616764593L ^ var9 ^ -4534980676302626906L);
                        var10 = Integer.rotateLeft(var9 ^ -1848055455, 16) ^ -28174298 ^ -28174298;
                        var101 = Integer.rotateLeft(643523912 ^ var9, 7) + -1452350733;
                        var10 = (int)(Integer.rotateLeft(var9 ^ -2097266614, 16) ^ 5740682188513601591L ^ 5740682188513601591L);
                        var101 = Integer.rotateRight(699952938 ^ var9, 8) + 296949073;
                        var11 += 3;
                        continue;
                    }

                    if (var11 == 77552017) {
                        int var100 = (Integer.rotateLeft(2063688116 ^ var9, 18) - -376933369) * 2063688117;
                        var7 = var6 / Cls_259(820304945 + 266613674) * (float)Math.asin(var3 / var5);
                        var10 = (int)(Integer.rotateLeft(var9 ^ 106253570, 16) ^ 279723416203770728L ^ 279723416203770728L);
                        var11--;
                        continue;
                    }

                    if (var11 == 106253570) {
                        int var99 = (Integer.rotateLeft(-1780997676 ^ var9, 5) - 696891367) * -1780997675;
                        var8 = var5
                                * (float)Math.pow(id_10055(-8323761104042008595L ^ -3712075085614620691L), Float.intBitsToFloat(-38627546 ^ 1016239910) * var1)
                                * (float)Cls_728.id_0904((var1 * var4 - var7) * Double.longBitsToDouble(7201543186642379451L ^ 2587358273358270371L) / var6)
                            + var3
                            + var2;

                        try {
                            var11 += 5;
                            if ((5011690750822991905L ^ var9 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var10 = Integer.rotateLeft(var9 ^ 574179345, 16) ^ 1632392247 ^ 1632392247;
                        } catch (ArithmeticException var15) {
                            var10 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var9 ^ 574179345, 16)));
                        }

                        var11 += 4;
                        continue;
                    }
                } else {
                    if (var11 == -1108420457) {
                        int var109 = (Integer.rotateLeft(-984441260 ^ var9, 11) - -379663513) * -984441259;
                        if ((var1 /= var4) == 1.0F) {
                            var109 = (int)(7089800949931764434L ^ var9 ^ -1315660898458441447L);
                            var10 = (int)(Integer.rotateLeft(var9 ^ 2008827424, 16) ^ -6074090330943308851L ^ -6074090330943308851L);
                            var11 += 5;
                        } else {
                            try {
                                if ((5839583569416544711L ^ var9 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var10 = Integer.rotateLeft(var9 ^ 590203217, 16) ^ -1411710773 ^ -1411710773;
                            } catch (ArithmeticException var14) {
                                var10 = (int)(Integer.rotateLeft(var9 ^ 590203217, 16) ^ -7118506735362222205L ^ -7118506735362222205L);
                            }

                            var11 += 4;
                        }
                        continue;
                    }

                    if (var11 == -819208734) {
                        int var108 = Integer.rotateRight(720097606 ^ var9, 8) - 921433781;
                        var6 = var4 * Float.intBitsToFloat(Integer.rotateLeft(442398202 ^ 695026055, 23));
                        var10 = Integer.rotateLeft(var9 ^ -1389748091, 16);
                        continue;
                    }

                    if (var11 == -794471396) {
                        int var105 = (Integer.rotateRight(-1152885826 ^ var9, 10) - -1306477763) * -1152885825;
                        var7 = var6 / Cls_259(820304945 + 266613674) * (float)Math.asin(var3 / var5);
                        var105 = (int)(-6722624739584818755L ^ var9 ^ 2136220411818207417L);
                        var10 = (int)(Integer.rotateLeft(var9 ^ 1032581533, 16) ^ 2296258716911627836L ^ 2296258716911627836L);
                        var105 = (int)(5223241085933321200L ^ var9 ^ -6818676077321831128L);
                        var10 = Integer.rotateLeft(var9 ^ 106253570, 16) + 1880341098 - 1880341098;
                        var11 += 4;
                        continue;
                    }
                }
            } else if (var11 > -1912289049) {
                if (var11 == -1597375457) {
                    int var117 = Integer.rotateRight(-1961703793 ^ var9, 4) - -610030964;
                    var117 = (int)(-4009587124301990922L ^ var9 ^ -2958069681375003289L);
                    var10 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var9 ^ -1006261501, 16)));
                    var117 = (int)(-3853474225254389469L ^ var9 ^ -7618008512553010982L);
                    var10 = Integer.rotateLeft(var9 ^ -2097266614, 16);
                    var11 -= 4;
                    continue;
                }

                if (var11 == -1483715936) {
                    int var114 = Integer.rotateLeft(-774366647 ^ var9, 13) + 1837682194;
                    var114 = (int)(1399129045229431631L ^ var9 ^ -7667234217138746620L);
                    var10 = Integer.rotateLeft(var9 ^ -1452848565, 16);
                    var114 = Integer.rotateRight(716004302 ^ var9, 8) - 794541357;

                    try {
                        var11++;
                        if ((6313442803114937503L ^ var9 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var10 = Integer.rotateLeft(var9 ^ -2097266614, 16) + 580763355 - 580763355;
                    } catch (ArithmeticException var12) {
                        var10 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var9 ^ -2097266614, 16)));
                    }

                    var11 -= 4;
                    continue;
                }

                if (var11 == -1389748091) {
                    int var111 = Integer.rotateLeft(-903976192 ^ var9, 12) + 2114753595;
                    var7 = 0.0F;
                    if (!(var5 < id_10056(var3))) {
                        var10 = Integer.rotateLeft(var9 ^ -412989610, 16) + 1399644319 - 1399644319;
                        var111 = Integer.rotateLeft(-1520798516 ^ var9, 7) - 173130735;
                        var10 = Integer.rotateLeft(var9 ^ -794471396, 16) ^ -1784579162 ^ -1784579162;
                    } else {
                        var111 = (int)(-6195493856189324061L ^ var9 ^ -6691320164528358949L);
                        var10 = (int)(Integer.rotateLeft(var9 ^ 749861092, 16) ^ 1412757894461233540L ^ 1412757894461233540L);
                        var11 += 5;
                    }
                    continue;
                }
            } else {
                if (var11 == -2098641030) {
                    int var128 = (Integer.rotateLeft(-1722334820 ^ var9, 6) - -1779527393) * -1722334819;
                    var10 = Integer.rotateLeft(var9 ^ 1153787417, 16);
                    var128 = Integer.rotateRight(1733403179 ^ var9, 15) + -2025831824;
                    var10 = (int)(Integer.rotateLeft(var9 ^ -2097266614, 16) ^ -3747076088680341513L ^ -3747076088680341513L);
                    var11 -= 2;
                    continue;
                }

                if (var11 == -2097266614) {
                    int var125 = Integer.rotateLeft(-973791028 ^ var9, 11) - -49506321;
                    var5 = this.id_0905();
                    var6 = this.id_0906();
                    if (var1 == 0.0F) {
                        var10 = Integer.rotateLeft(var9 ^ 1397942267, 16) + 129733917 - 129733917;
                    } else {
                        var10 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var9 ^ -1821360027, 16)));
                        var125 = Integer.rotateLeft(-638668315 ^ var9, 14) - 1749363190;
                        var125 = (int)(1971485750123096911L ^ var9 ^ -4413383486363559063L);
                        var10 = Integer.rotateLeft(var9 ^ -1108420457, 16) ^ 201800968 ^ 201800968;
                        var11 += 5;
                    }
                    continue;
                }

                int var120 = Integer.rotateRight(183860582 ^ var9, 4) - 1477955221;
                if (var11 == -1912289049) {
                    var120 = Integer.rotateRight(303214543 ^ var9, 5) - 882960716;
                    var10 = Integer.rotateLeft(var9 ^ 546985363, 16);
                    var120 = (Integer.rotateLeft(232199165 ^ var9, 4) - -1318516002) * 232199165;
                    var120 = (int)(-3502184502211056817L ^ var9 ^ -8723328329757215974L);
                    var10 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var9 ^ -2097266614, 16)));
                    var11 += 5;
                    continue;
                }
            }

            int var121 = Integer.rotateLeft(817971112 ^ var9, 9) + -339454829;
            var10 = Integer.rotateLeft(var9 ^ -2097266614, 16);
        }
    }

    private static CallSite id_2487(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -2034062435;
            var15 = Integer.rotateLeft(var15 * 621780121, 5) ^ 99846078;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ -773846338;
            if ((var16 ^ var15) != -773846338) {
                int var10000 = (1461887267 ^ var15) + 291870757;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_5381 ^ var1.hashCode()) + var5 + id_6331 + var8 ^ id_5381, 23) + id_6331);
            }

            String[] var9 = id_10057(new String(var7));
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

    private static float id_10056(float var0) {
        int var1 = -348773232;
        var1 = Integer.rotateLeft(var1 * -1487816411, 6) ^ 623334414;
        var1 = Float.floatToIntBits(var0) ^ var1;
        int var2 = var1 ^ 1960479822;
        if ((var2 ^ var1) != 1960479822) {
            int var10000 = (-1611880226 ^ var1) + 2090371047;
        }

        return Math.abs(var0);
    }

    private static double id_10055(long var0) {
        int var2 = id_8593.id_1256(600551070);
        int var3 = var2 ^ -1328695540;
        if ((var3 ^ var2) != -1328695540) {
            int var10000 = (Integer.rotateRight(-1828316782 ^ var2, 5) + -770000919) * -1828316781;
        }

        return Double.longBitsToDouble(var0);
    }

    private static String[] id_10057(String var0) {
        int var5 = 692147016;
        var5 = Integer.rotateLeft(var5 * -2090313265, 8) ^ -1710294954;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 25);
        int var6 = var5 ^ 1705516234;
        if ((var6 ^ var5) != 1705516234) {
            int var10000 = (1290358658 ^ var5) - 879437407;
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

    private static String[] de0ozhrwf4(String var0) {
        return var0.split("\u0001\u001d", -1);
    }

    private static CallSite mhj6cucqbfurr(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ zdrz1mev1 ^ var1.hashCode() ^ var5 + hwx8m6hd + var8 * 1025473439) + zdrz1mev1) ^ hwx8m6hd
                );
            }

            String[] var9 = de0ozhrwf4(new String(var7));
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
}
