package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.function.Consumer;

public abstract class Cls_110 implements Cls_100, Cls_227, Cls_413 {
    private final ConcurrentSkipListSet id_2257 = new ConcurrentSkipListSet();
    private volatile Cls_775[] id_2258 = new Cls_775[0];
    private volatile boolean id_2259 = true;
    private static final int id_2260 = -1506162995;
    private static final int id_2261 = 1015535637;
    private static final int jg2cap380qzp = -1500496919;
    private static final int umhhoi4 = 265236142;



    private static String[] zkyt0v8i1qlfp(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    @Override
    public void id_2262(Object var1) {
        int var6 = -1729301969;
        var6 = Integer.rotateLeft(var6 * -1803492107, 17) ^ -1561630927;
        var6 = System.identityHashCode(this) ^ var6;
        int var7 = var6 ^ -434800650;
        if ((var7 ^ var6) != -434800650) {
            int var10000 = (2130281945 ^ var6) + 848728746;
        }

        for (Cls_775 var5 : id_2263(this)) {
            id_2264(var5).accept(var1);
        }
    }

    @Override
    public Cls_775[] id_1309() {
        Cls_775[] var1 = null;
        int var4 = 0;
        int var2 = 827912397;
        var2 = Integer.rotateLeft(var2 * -464817355, 9) ^ 643223516;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 5);
        int var3 = Integer.reverse(Integer.reverse(-1814604804 + var2));

        while (true) {
            var4 = var3 - var2;
            if (var4 > -315202254) {
                if (var4 > 404972473) {
                    if (var4 > 1162519794) {
                        if (var4 == 1609965786) {
                            int var38 = (Integer.rotateRight(1478771894 ^ var2, 14) - -1329467067) * 1478771895;
                            var3 = Integer.reverse(Integer.reverse(-1814604804 + var2));
                            var4 -= 5;
                            continue;
                        }

                        if (var4 == 1856295686) {
                            return var1;
                        }

                        int var10000 = Integer.rotateRight(410583394 ^ var2, 6) + -83572199;
                    } else {
                        if (var4 == 903345925) {
                            int var45 = Integer.rotateRight(-1188399262 ^ var2, 10) + 1887573017;
                            var3 = 1651247345 + var2 + 1019803730 - 1019803730;
                            var45 = Integer.rotateRight(557729926 ^ var2, 7) - 183002997;

                            try {
                                var4 -= 4;
                                var3 = (int)(-1814604804 + var2 ^ 3408516665891144800L ^ 3408516665891144800L);
                            } catch (IllegalArgumentException var5) {
                                var3 = (int)(-1814604804 + var2 ^ -4631757409610143836L ^ -4631757409610143836L);
                            }
                            continue;
                        }

                        if (var4 == 1162519794) {
                            int var41 = (Integer.rotateLeft(-1868394471 ^ var2, 5) + -2012409278) * -1868394471;
                            var41 = (int)(5913294635745471311L ^ var2 ^ -9135407695661561359L);
                            var3 = Integer.reverse(Integer.reverse(-1665213408 + var2));
                            var41 = Integer.rotateRight(-1794618545 ^ var2, 5) - 274644428;
                            var41 = (int)(5442671477567679420L ^ var2 ^ 8993248200980642497L);
                            var3 = -1814604804 + var2;
                            var4 += 5;
                            continue;
                        }

                        int var39 = (Integer.rotateLeft(735889629 ^ var2, 8) - 1410986494) * 735889629;
                        var39 = (int)(-1626249302507197617L ^ var2 ^ 3508448258181070605L);
                    }
                } else if (var4 > 288991208) {
                    if (var4 == 308379740) {
                        int var52 = Integer.rotateLeft(1115939781 ^ var2, 11) - 307639318;
                        var52 = (int)(-9209494034780460209L ^ var2 ^ 7386047537347079603L);
                        var3 = Integer.reverse(Integer.reverse(121248804 + var2));
                        var52 = (Integer.rotateRight(1724724823 ^ var2, 15) - 2000106436) * 1724724823;

                        try {
                            var3 = (int)(-1814604804 + var2 ^ -7218785631706629615L ^ -7218785631706629615L);
                        } catch (UnsupportedOperationException var8) {
                            var3 = Integer.reverse(Integer.reverse(-1814604804 + var2));
                        }

                        var4 -= 5;
                        continue;
                    }

                    if (var4 == 404972473) {
                        int var49 = Integer.rotateLeft(-1957725824 ^ var2, 4) + -486713925;
                        var3 = -2061529518 + var2 + 975003267 - 975003267;
                        var49 = Integer.rotateLeft(438128837 ^ var2, 6) - 770336534;
                        var49 = (int)(-2832765298819142833L ^ var2 ^ 36172945478392974L);

                        try {
                            if ((-5641163344923728129L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = -1814604804 + var2 ^ 157801860 ^ 157801860;
                        } catch (ArithmeticException var6) {
                            var3 = (int)(-1814604804 + var2 ^ 427827749332267871L ^ 427827749332267871L);
                        }

                        var4 += 4;
                        continue;
                    }

                    int var47 = Integer.rotateLeft(1945622573 ^ var2, 17) - 258002094;
                    var47 = (int)(-5672998343843452081L ^ var2 ^ 1247641245241102171L);
                } else {
                    if (var4 == 22423948) {
                        int var56 = Integer.rotateRight(-951600977 ^ var2, 11) - 638385260;
                        var3 = Integer.reverse(Integer.reverse(1459358708 + var2));
                        var56 = (Integer.rotateRight(-1532245290 ^ var2, 7) - -181719259) * -1532245289;
                        var56 = (int)(-6031085442693335586L ^ var2 ^ 8217988242601604427L);
                        var3 = -238347780 + var2;
                        var56 = (int)(5922405210660218854L ^ var2 ^ -4241662879055803984L);
                        var3 = Integer.reverse(Integer.reverse(-1814604804 + var2));
                        var4 += 5;
                        continue;
                    }

                    if (var4 == 288991208) {
                        int var55 = (Integer.rotateRight(-1904208650 ^ var2, 4) - 1172318469) * -1904208649;
                        var1 = this.id_2258;
                        var3 = Integer.reverse(Integer.reverse(1856295686 + var2));
                        continue;
                    }
                }
            } else if (var4 > -1487989747) {
                if (var4 > -1025497110) {
                    if (var4 == -861258845) {
                        int var63 = Integer.rotateRight(-432627666 ^ var2, 15) - -453311283;
                        var3 = (int)(-1658568619 + var2 ^ -7062799768077008347L ^ -7062799768077008347L);
                        var63 = Integer.rotateRight(1819622466 ^ var2, 16) + 646966073;

                        try {
                            if ((8807321554520127443L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = Integer.reverse(Integer.reverse(-1814604804 + var2));
                        } catch (NoSuchElementException var7) {
                            var3 = -1814604804 + var2;
                        }
                        continue;
                    }

                    if (var4 == -315202254) {
                        int var60 = (Integer.rotateRight(-945259117 ^ var2, 11) + 834982920) * -945259117;
                        this.id_2258 = (Cls_775[])this.id_2257.toArray(new Cls_775[0]);
                        this.id_2259 = false;
                        var60 = (int)(5921622997965262696L ^ var2 ^ 6056465954260846986L);
                        var3 = 325030685 + var2;
                        var60 = (int)(-5294710614765634840L ^ var2 ^ 3175029478325141723L);
                        var3 = 288991208 + var2 ^ 2095034894 ^ 2095034894;
                        var4++;
                        continue;
                    }
                } else {
                    if (var4 == -1377751260) {
                        int var67 = (Integer.rotateLeft(-9779371 ^ var2, 18) - -229916026) * -9779371;
                        var67 = (int)(4456427727348886351L ^ var2 ^ 3431887064515860065L);
                        var3 = -2143998549 + var2;
                        var67 = (Integer.rotateRight(2085673146 ^ var2, 18) + 304602561) * 2085673147;
                        var3 = (int)(-1814604804 + var2 ^ -2935727101365825372L ^ -2935727101365825372L);
                        var4 += 3;
                        continue;
                    }

                    if (var4 == -1025497110) {
                        int var65 = (Integer.rotateRight(-2112739302 ^ var2, 3) + -997164447) * -2112739301;
                        var3 = (int)(449276351 + var2 ^ -2987884803574684109L ^ -2987884803574684109L);
                        var65 = (Integer.rotateRight(-953518345 ^ var2, 11) - 578946852) * -953518345;
                        var3 = -1814604804 + var2;
                        var4 -= 3;
                        continue;
                    }
                }
            } else {
                if (var4 == -1814604804) {
                    int var78 = (Integer.rotateRight(2121861855 ^ var2, 18) - 1426452540) * 2121861855;
                    if (this.id_2259) {
                        try {
                            var4 += 2;
                            if ((-1296047265456467795L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = Integer.reverse(Integer.reverse(-315202254 + var2));
                        } catch (ArithmeticException var9) {
                            var3 = -315202254 + var2;
                        }

                        var4 += 2;
                    } else {
                        var78 = (int)(-1621524979773174524L ^ var2 ^ -6751378703643672785L);
                        var3 = Integer.reverse(Integer.reverse(-2004928046 + var2));
                        var78 = (int)(7545523966942434801L ^ var2 ^ -3363319026204443457L);
                        var3 = 288991208 + var2;
                        var4++;
                    }
                    continue;
                }

                if (var4 == -1736622935) {
                    int var75 = Integer.rotateLeft(-1690115732 ^ var2, 6) - -780735665;
                    var3 = 1879360269 + var2 + -1970628307 - -1970628307;
                    var75 = Integer.rotateLeft(-1577868151 ^ var2, 7) + -1596027950;
                    var75 = (int)(7152009452119714639L ^ var2 ^ -1722482709009700013L);
                    var3 = -1814604804 + var2 + 1633403502 - 1633403502;
                    var4 += 5;
                    continue;
                }

                int var70 = Integer.rotateLeft(-246115739 ^ var2, 17) - 1033591158;
                var70 = (int)(3739742889900829519L ^ var2 ^ -8808896722677151203L);
                if (var4 == -1487989747) {
                    var70 = Integer.rotateRight(499706118 ^ var2, 6) - -1615735051;
                    var3 = (int)(-1503827788 + var2 ^ 4954534703908482819L ^ 4954534703908482819L);
                    var70 = (Integer.rotateRight(795520027 ^ var2, 8) + -1035438464) * 795520027;
                    var3 = -1814604804 + var2;
                    continue;
                }
            }

            int var72 = (Integer.rotateRight(-1522736202 ^ var2, 7) - 113062469) * -1522736201;
            var3 = -1814604804 + var2;
        }
    }

    private static CallSite xiqxjhm3v9(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ jg2cap380qzp ^ var1.hashCode()) + var5 + umhhoi4 + var8 ^ jg2cap380qzp, 13) + umhhoi4
                );
            }

            String[] var9 = zkyt0v8i1qlfp(new String(var7));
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

    private static Cls_775[] id_2265(int var0) {
        int var1 = 646619286;
        var1 = Integer.rotateLeft(var1 * 91500241, 15) ^ -900689360;
        int var2 = var1 ^ -826681293;
        if ((var2 ^ var1) != -826681293) {
            int var10000 = (-399279963 ^ var1) - 1037842919;
        }

        return new Cls_775[var0];
    }

    public Cls_377 id_2266(Cls_775 var1) {
        try {
            int var2 = -1805126829;
            var2 = Integer.rotateLeft(var2 * -1890984955, 7) ^ 1895916113;
            var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
            int var3 = var2 ^ 737362156;
            if ((var3 ^ var2) != 737362156) {
                int var10000 = (-1080773697 ^ var2) - 1809325321;
            }

            if ((508 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_2267();
        }

        this.id_2257.add(var1);
        this.id_2259 = true;
        return new Cls_377(() -> this.id_2268(var1));
    }

    public void id_2269(Cls_775 var1) {
        int var4 = 0;
        int var2 = 829503844;
        var2 = Integer.rotateLeft(var2 * 64328859, 22) ^ -1342527719;
        int var3 = (int)(Integer.reverse(var2 ^ 1741432004 ^ -1534594011) ^ -7913644280370066081L ^ -7913644280370066081L);

        while (true) {
            var4 = Integer.reverse(var3) ^ var2 ^ -1534594011;
            switch (var4 & 7) {
                case 0:
                    if (var4 == 553293984) {
                        int var61 = Integer.rotateLeft(-1346139411 ^ var2, 8) - 1292595694;
                        var61 = (int)(7886124898942511951L ^ var2 ^ -5417686203267188941L);
                        this.id_2259 = true;

                        try {
                            var4 += 5;
                            var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -283373951 ^ -1534594011)));
                        } catch (NoSuchElementException var9) {
                            var3 = Integer.reverse(var2 ^ -283373951 ^ -1534594011);
                        }
                        continue;
                    }
                    break;
                case 1:
                    if (var4 == -283373951) {
                        int var59 = Integer.rotateRight(-1423530174 ^ var2, 8) + -1106517959;
                        return;
                    }

                    if (var4 == -1598747175) {
                        int var56 = (Integer.rotateRight(-639359589 ^ var2, 14) + 1727933696) * -639359589;
                        var3 = Integer.reverse(var2 ^ 368573287 ^ -1534594011) ^ -1738153834 ^ -1738153834;
                        var56 = Integer.rotateRight(-2063160541 ^ var2, 3) + 539777144;
                        var3 = Integer.reverse(var2 ^ 1741432004 ^ -1534594011);
                        var56 = (Integer.rotateRight(260244627 ^ var2, 4) + -449106680) * 260244627;
                        var4 += 2;
                        continue;
                    }

                    int var55 = Integer.rotateLeft(1717174720 ^ var2, 15) + 1766053243;
                    break;
                case 2:
                    if (var4 == -406447718) {
                        int var51 = Integer.rotateRight(1252692811 ^ var2, 12) + 252015952;
                        var3 = Integer.reverse(var2 ^ 859035506 ^ -1534594011) ^ 1394054426 ^ 1394054426;
                        var51 = (Integer.rotateLeft(-302345003 ^ var2, 16) - -709516026) * -302345003;
                        var51 = (int)(3407037886880869199L ^ var2 ^ -8601731139818097855L);
                        var3 = Integer.reverse(var2 ^ 1741432004 ^ -1534594011) ^ -728852192 ^ -728852192;
                        var51 = Integer.rotateLeft(448955236 ^ var2, 6) - 1105954903;
                        var4 -= 5;
                        continue;
                    }
                    break;
                case 3:
                    if (var4 == -626408221) {
                        int var47 = Integer.rotateLeft(-825522847 ^ var2, 12) + 251839994;
                        var47 = (int)(898797275442375503L ^ var2 ^ -6068456349422209757L);
                        var3 = (int)(Integer.reverse(var2 ^ -1680247207 ^ -1534594011) ^ -537931725777794290L ^ -537931725777794290L);
                        var47 = (Integer.rotateRight(-1623961065 ^ var2, 6) - 1270059012) * -1623961065;
                        var3 = (int)(Integer.reverse(var2 ^ 662894171 ^ -1534594011) ^ -6538483491418529243L ^ -6538483491418529243L);
                        var47 = Integer.rotateRight(-106335314 ^ var2, 18) - 1071817037;
                        var3 = Integer.reverse(var2 ^ 1741432004 ^ -1534594011) ^ 744043187 ^ 744043187;
                        var4 -= 5;
                        continue;
                    }
                    break;
                case 4:
                    if (var4 == 1741432004) {
                        int var45 = (Integer.rotateLeft(832443765 ^ var2, 9) - 109197414) * 832443765;
                        var45 = (int)(-924157904937489585L ^ var2 ^ -8367543959194940536L);
                        if (!this.id_2257.remove(var1)) {
                            try {
                                if ((4879231360874231197L ^ var2 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var3 = (int)(Integer.reverse(var2 ^ -283373951 ^ -1534594011) ^ 4687563558583921657L ^ 4687563558583921657L);
                            } catch (NoSuchElementException var8) {
                                var3 = Integer.reverse(var2 ^ -283373951 ^ -1534594011);
                            }
                        } else {
                            try {
                                var4 -= 5;
                                if ((-2812973395392122155L ^ var2 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var3 = (int)(Integer.reverse(var2 ^ 553293984 ^ -1534594011) ^ 7088634708034839244L ^ 7088634708034839244L);
                            } catch (UnsupportedOperationException var7) {
                                var3 = (int)(Integer.reverse(var2 ^ 553293984 ^ -1534594011) ^ -184851929631841119L ^ -184851929631841119L);
                            }

                            var4 += 5;
                        }
                        continue;
                    }

                    if (var4 == -1357822052) {
                        int var43 = (Integer.rotateRight(-1663309282 ^ var2, 6) - 50264285) * -1663309281;
                        var3 = (int)(Integer.reverse(var2 ^ -1412484282 ^ -1534594011) ^ -8116361877723262251L ^ -8116361877723262251L);
                        var43 = Integer.rotateLeft(703337260 ^ var2, 8) - 401863055;
                        var3 = Integer.reverse(var2 ^ 1741432004 ^ -1534594011);
                        var4++;
                        continue;
                    }
                    break;
                case 5:
                    if (var4 == 1976647445) {
                        int var40 = Integer.rotateLeft(-279250931 ^ var2, 16) - 6400206;
                        var40 = (int)(3307988691130313551L ^ var2 ^ 5841312865159083521L);
                        var40 = (int)(-2184106494351786813L ^ var2 ^ 8714319036444337L);
                        var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 1741432004 ^ -1534594011)));
                        continue;
                    }

                    if (var4 == 1538927909) {
                        int var38 = (Integer.rotateRight(598650899 ^ var2, 7) + 1451553160) * 598650899;
                        var3 = Integer.reverse(var2 ^ -497102774 ^ -1534594011);
                        var38 = (Integer.rotateRight(-872493197 ^ var2, 12) + -1204240856) * -872493197;
                        var3 = Integer.reverse(var2 ^ 1741432004 ^ -1534594011);
                        var4 += 3;
                        continue;
                    }

                    if (var4 == 1261560141) {
                        int var37 = (Integer.rotateRight(2032911794 ^ var2, 18) + -1330999351) * 2032911795;

                        try {
                            var4 -= 5;
                            if ((7346108984827466479L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = (int)(Integer.reverse(var2 ^ 1741432004 ^ -1534594011) ^ -6123468441948261222L ^ -6123468441948261222L);
                        } catch (ArithmeticException var6) {
                            var3 = Integer.reverse(var2 ^ 1741432004 ^ -1534594011) + -1734042021 - -1734042021;
                        }

                        var4++;
                        continue;
                    }

                    if (var4 == -1926434739) {
                        int var36 = (Integer.rotateLeft(-234294188 ^ var2, 17) - 1400059239) * -234294187;

                        try {
                            if ((4640029994588379603L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = (int)(Integer.reverse(var2 ^ 1741432004 ^ -1534594011) ^ 3970958240666826572L ^ 3970958240666826572L);
                        } catch (IllegalStateException var5) {
                            var3 = Integer.reverse(var2 ^ 1741432004 ^ -1534594011);
                        }

                        var4 += 3;
                        continue;
                    }
                    break;
                case 7:
                    if (var4 == 2068498271) {
                        int var33 = (Integer.rotateLeft(-205061168 ^ var2, 17) + -1988684437) * -205061167;
                        var3 = Integer.reverse(var2 ^ 374331643 ^ -1534594011);
                        var33 = Integer.rotateLeft(-643222107 ^ var2, 14) - 1608195638;
                        var33 = (int)(1953325941200841551L ^ var2 ^ -3872951531079099418L);
                        var3 = Integer.reverse(var2 ^ 1741432004 ^ -1534594011);
                        var4 += 2;
                        continue;
                    }

                    if (var4 == 1075497215) {
                        int var10000 = Integer.rotateRight(288122439 ^ var2, 5) - 415105492;
                        var10000 = (int)(-4486179755677494886L ^ var2 ^ 4323222706201964202L);
                        var3 = Integer.reverse(var2 ^ 140130493 ^ -1534594011) ^ 263407727 ^ 263407727;
                        var10000 = (int)(7412818520923754628L ^ var2 ^ -4384319648084041618L);
                        var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 1741432004 ^ -1534594011)));
                        var4 -= 5;
                        continue;
                    }
            }

            int var60 = Integer.rotateLeft(2021357860 ^ var2, 18) - -1689171305;
            var3 = (int)(Integer.reverse(var2 ^ 1741432004 ^ -1534594011) ^ -73713871100251049L ^ -73713871100251049L);
        }
    }

    private void id_2268(Cls_775 var1) {
        int var2 = 545935057;
        var2 = Integer.rotateLeft(var2 * 1621652117, 15) ^ -1294167146;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1246275288;
        if ((var3 ^ var2) != 1246275288) {
            int var10000 = (1791158281 ^ var2) - -931425025;
        }

        this.id_2269(var1);
    }

    private static CallSite id_2270(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -833970383;
            var15 = Integer.rotateLeft(var15 * -1203566943, 12) ^ -657488118;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 17);
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 8);
            int var16 = var15 ^ 769235988;
            if ((var16 ^ var15) != 769235988) {
                int var10000 = (-476904667 ^ var15) - 1135958557;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_2260 ^ var1.hashCode() ^ var5 + id_2261 ^ var8 * 943676207 ^ id_2260, 23) ^ id_2261);
            }

            String[] var9 = id_2271(new String(var7));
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

    private static void id_2267() {
        int var0 = Cls_284.id_2272(-378768442);
        int var1 = var0 ^ 1265446477;
        if ((var1 ^ var0) != 1265446477) {
            int var10000 = Integer.rotateRight(-1576968821 ^ var0, 7) + -1568148720;
        }

        Cls_834.id_0022();
    }

    private static Cls_775[] id_2263(Cls_110 var0) {
        int var1 = 2039112290;
        var1 = Integer.rotateLeft(var1 * -290788795, 15) ^ -1627116164;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -659120669;
        if ((var2 ^ var1) != -659120669) {
            int var10000 = (-1589837951 ^ var1) + 1304824332;
        }

        return var0.id_1309();
    }

    private static Consumer id_2264(Cls_775 var0) {
        int var1 = -169695897;
        var1 = Integer.rotateLeft(var1 * 1977740645, 21) ^ -273137840;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 15);
        int var2 = var1 ^ -1154338939;
        if ((var2 ^ var1) != -1154338939) {
            int var10000 = (1322289890 ^ var1) - -841369443;
        }

        return var0.getHandler();
    }

    private static String[] id_2271(String var0) {
        int var1 = Cls_284.id_2272(356332625);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -864034380;
        if ((var2 ^ var1) != -864034380) {
            int var10000 = Integer.rotateLeft(-649931291 ^ var1, 14) - 1400210934;
            var10000 = (int)(2013245201746029391L ^ var1 ^ 774763284367252017L);
        }

        return var0.split("\u0003\u0012", -1);
    }
}
