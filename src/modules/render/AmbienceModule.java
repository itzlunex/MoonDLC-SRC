package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_2960;

@ModuleInfo(name = "Ambience", category = ModuleCategory.Cls_213, desc = "Custom world time, weather and fog")
public class AmbienceModule extends ModuleBase {
    private static AmbienceModule id_10302;
    public final Cls_575 id_3494 = new Cls_575(this, "Time");
    public final Cls_575 id_10303 = new Cls_575(this, "Weather");
    private static final int id_10304 = -739243463;
    private static final int id_10305 = 814690548;
    private static final int id_10306 = 342248236;
    private static final int id_10307 = 914162008;
    private static final int z4jepu1wex5 = 437974537;
    private static final int r46f1tlo = -3036477;

    public AmbienceModule() {
        id_10302 = this;

        for (Cls_823 var4 : Cls_823.values()) {
            new Cls_743(this.id_3494, var4.getName());
        }

        for (Cls_425 var8 : Cls_425.values()) {
            new Cls_743(this.id_10303, var8.getName());
        }

        this.id_3494.id_1215((Cls_743)this.id_3494.id_1202().get(1));
        this.id_10303.id_1215((Cls_743)this.id_10303.id_1202().get(1));
    }



    public float Cls_452() {
        int var1 = -951745150;
        var1 = Integer.rotateLeft(var1 * -744080755, 26) ^ -565122200;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 716107891;
        if ((var2 ^ var1) != 716107891) {
            int var10000 = (-303335951 ^ var1) - 1529228635;
        }

        return 0.0F;
    }

    public long id_7649(long var1) {
        long var3 = 0L;
        int var7 = 0;
        int var5 = 478559575;
        var5 = Integer.rotateLeft(var5 * 694372211, 17) ^ 1816873057;
        var5 = Integer.rotateRight(System.identityHashCode(this) ^ var5, 16);
        var5 = Integer.rotateLeft((int)var1 ^ var5, 4);
        int var6 = Integer.reverse(Integer.reverse(-1529632710 * 243338361 + -686885935 ^ var5));

        while (true) {
            var7 = ((var6 ^ var5) - -686885935) * -2004902455;
            switch (var7 & 31) {
                case 0:
                    if (var7 == 1785700896) {
                        int var178 = Integer.rotateLeft(1047567913 ^ var5, 10) + -1811888590;
                        var178 = (int)(-233571367544100017L ^ var5 ^ -7108787863344884651L);
                        if (this.id_0007()) {
                            var6 = -920874719 * 243338361 + -686885935 ^ var5;
                            var178 = (Integer.rotateLeft(889246393 ^ var5, 9) + 1870078882) * 889246393;
                            var178 = (int)(-598278893441062065L ^ var5 ^ 322151521816429237L);
                            var6 = (-1857334138 * 243338361 + -686885935 ^ var5) + 1554900763 - 1554900763;
                        } else {
                            var6 = (int)(-2051278660 * 243338361 + -686885935 ^ var5 ^ -4785425301128334745L ^ -4785425301128334745L);
                            var7 += 2;
                        }
                        continue;
                    }
                    break;
                case 2:
                    if (var7 == -1773269758) {
                        int var173 = (Integer.rotateLeft(-893256707 ^ var5, 12) - -1847909666) * -893256707;
                        var173 = (int)(608924658415496015L ^ var5 ^ 6264651230131895607L);
                        var3 = var1;
                        var173 = (int)(-2733110617003386211L ^ var5 ^ -1598927505214137867L);
                        var6 = (int)(1793562382 * 243338361 + -686885935 ^ var5 ^ -8417024062639595452L ^ -8417024062639595452L);
                        var173 = (int)(5867669797661094120L ^ var5 ^ -5737667896415940851L);
                        var6 = -1245476446 * 243338361 + -686885935 ^ var5;
                        var7 -= 3;
                        continue;
                    }

                    if (var7 == -1245476446) {
                        return var3;
                    }
                    break;
                case 3:
                    if (var7 == -2024994653) {
                        int var169 = Integer.rotateLeft(1120666305 ^ var5, 11) + 454161562;
                        var169 = (int)(-9187715990789231793L ^ var5 ^ -6590873906197254868L);
                        var6 = (int)(1092143903 * 243338361 + -686885935 ^ var5 ^ 307691223547490860L ^ 307691223547490860L);
                        var169 = Integer.rotateLeft(1264014953 ^ var5, 12) + 603002354;
                        var169 = (int)(-8510122880517477553L ^ var5 ^ 997691465922035226L);
                        var6 = (int)(-1529632710 * 243338361 + -686885935 ^ var5 ^ 7290685081641043652L ^ 7290685081641043652L);
                        var7 += 2;
                        continue;
                    }
                    break;
                case 6:
                    if (var7 == -1857334138) {
                        int var163 = (Integer.rotateLeft(1220019997 ^ var5, 12) - -760841282) * 1220019997;
                        var163 = (int)(-8499795391136076977L ^ var5 ^ -5823010169730582076L);
                        if (this.id_3494.id_1907("Dawn")) {
                            var163 = (int)(-6369533955278393403L ^ var5 ^ 4632542777516548836L);
                            var6 = (int)(244740079 * 243338361 + -686885935 ^ var5 ^ -3911995468136289378L ^ -3911995468136289378L);
                            var163 = (int)(5948965930796534126L ^ var5 ^ 904573427744704716L);
                            var6 = Integer.reverse(Integer.reverse(842162697 * 243338361 + -686885935 ^ var5));
                            var7 += 3;
                        } else {
                            var163 = (int)(-6322641315921635061L ^ var5 ^ 1369490262458432851L);
                            var6 = (int)(-1639937088 * 243338361 + -686885935 ^ var5 ^ -1900033592042646467L ^ -1900033592042646467L);
                            var163 = (int)(-7556380158122058421L ^ var5 ^ 5611733718775399317L);
                            var6 = -2081320485 * 243338361 + -686885935 ^ var5;
                            var7 += 3;
                        }
                        continue;
                    }
                    break;
                case 9:
                    if (var7 == 842162697) {
                        int var161 = (Integer.rotateLeft(-1870927271 ^ var5, 5) + -2090926078) * -1870927271;
                        var161 = (int)(5965374378384616271L ^ var5 ^ 8482674046611818563L);
                        var3 = -3575337113394248317L ^ -3575337113394225278L;

                        try {
                            var7 += 4;
                            if ((7470171292898944667L ^ var5 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var6 = -1245476446 * 243338361 + -686885935 ^ var5 ^ 755249559 ^ 755249559;
                        } catch (ArithmeticException var22) {
                            var6 = -1245476446 * 243338361 + -686885935 ^ var5 ^ -2084082441 ^ -2084082441;
                        }
                        continue;
                    }
                    break;
                case 12:
                    if (var7 == -1870415764) {
                        int var159 = (Integer.rotateRight(-828302314 ^ var5, 12) - 165676517) * -828302313;
                        var6 = (int)(-2041689374 * 243338361 + -686885935 ^ var5 ^ 8584141574335269144L ^ 8584141574335269144L);
                        var159 = Integer.rotateLeft(-1591809052 ^ var5, 7) - -2028195881;
                        var6 = -1529632710 * 243338361 + -686885935 ^ var5 ^ -670782384 ^ -670782384;
                        continue;
                    }

                    if (var7 == -2102916756) {
                        int var157 = Integer.rotateLeft(-1998790488 ^ var5, 4) + -1759718509;
                        var6 = -1107935831 * 243338361 + -686885935 ^ var5;
                        var157 = Integer.rotateRight(1811499106 ^ var5, 16) + 395141913;
                        var6 = -1529632710 * 243338361 + -686885935 ^ var5;
                        var7--;
                        continue;
                    }

                    if (var7 == 237064236) {
                        int var154 = (Integer.rotateLeft(-1196167856 ^ var5, 10) + 1646746603) * -1196167855;
                        var6 = (int)(310518861 * 243338361 + -686885935 ^ var5 ^ -9194054645833600666L ^ -9194054645833600666L);
                        var154 = (Integer.rotateLeft(1939168756 ^ var5, 17) - 57933767) * 1939168757;
                        var154 = (int)(-8791629853721274141L ^ var5 ^ 5405450680982873642L);
                        var6 = (int)(-1529632710 * 243338361 + -686885935 ^ var5 ^ -6000453789083605063L ^ -6000453789083605063L);
                        var7 -= 4;
                        continue;
                    }
                    break;
                case 13:
                    if (var7 == 1431453645) {
                        int var150 = Integer.rotateLeft(-385686747 ^ var5, 16) - 1001857206;
                        var150 = (int)(3148100905674795855L ^ var5 ^ 7440090732875610801L);
                        if (this.id_0007()) {
                            var150 = (int)(42673240752033117L ^ var5 ^ -3792888149343097602L);
                            var6 = (int)(-1646762642 * 243338361 + -686885935 ^ var5 ^ 7796772160668273242L ^ 7796772160668273242L);
                            var150 = (int)(-1806743057421076368L ^ var5 ^ -5983383171095961589L);
                            var6 = Integer.reverse(Integer.reverse(-1857334138 * 243338361 + -686885935 ^ var5));
                            var7++;
                        } else {
                            try {
                                var7 += 5;
                                if ((2530387185511782137L ^ var5 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var6 = Integer.reverse(Integer.reverse(-2051278660 * 243338361 + -686885935 ^ var5));
                            } catch (IllegalStateException var17) {
                                var6 = -2051278660 * 243338361 + -686885935 ^ var5 ^ 8354940 ^ 8354940;
                            }

                            var7 += 5;
                        }
                        continue;
                    }
                    break;
                case 16:
                    if (var7 == -664743152) {
                        int var148 = (Integer.rotateLeft(1527424281 ^ var5, 14) + 178756930) * 1527424281;
                        var148 = (int)(-7370128540276823217L ^ var5 ^ -1497302727641227615L);

                        try {
                            var7 += 4;
                            if ((-8765816721409629503L ^ var5 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var6 = Integer.reverse(Integer.reverse(-1529632710 * 243338361 + -686885935 ^ var5));
                        } catch (UnsupportedOperationException var11) {
                            var6 = Integer.reverse(Integer.reverse(-1529632710 * 243338361 + -686885935 ^ var5));
                        }

                        var7 += 4;
                        continue;
                    }

                    if (var7 == 643193296) {
                        int var146 = (Integer.rotateRight(1425527007 ^ var5, 13) - 1314908732) * 1425527007;
                        var6 = -236779065 * 243338361 + -686885935 ^ var5;
                        var146 = Integer.rotateLeft(2061311692 ^ var5, 18) - -450602513;

                        try {
                            if ((7611764742390251991L ^ var5 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var6 = -1529632710 * 243338361 + -686885935 ^ var5;
                        } catch (ArithmeticException var8) {
                            var6 = (int)(-1529632710 * 243338361 + -686885935 ^ var5 ^ 7127967779118781810L ^ 7127967779118781810L);
                        }

                        var7++;
                        continue;
                    }

                    int var143 = (Integer.rotateLeft(-1255423564 ^ var5, 9) - -190180345) * -1255423563;
                    if (var7 == -1894905712) {
                        var143 = Integer.rotateLeft(-428708252 ^ var5, 15) - -331809449;
                        var6 = -2001147095 * 243338361 + -686885935 ^ var5 ^ -1034406845 ^ -1034406845;
                        var143 = Integer.rotateLeft(-588952568 ^ var5, 14) + -1004415949;

                        try {
                            var7++;
                            if ((2826340946504261691L ^ var5 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var6 = Integer.reverse(Integer.reverse(-1529632710 * 243338361 + -686885935 ^ var5));
                        } catch (IllegalArgumentException var13) {
                            var6 = (int)(-1529632710 * 243338361 + -686885935 ^ var5 ^ -2944833611096891325L ^ -2944833611096891325L);
                        }

                        var7--;
                        continue;
                    }
                    break;
                case 18:
                    if (var7 == 1635824466) {
                        int var140 = (Integer.rotateLeft(1668426104 ^ var5, 15) + 254846147) * 1668426105;
                        var6 = -646316929 * 243338361 + -686885935 ^ var5 ^ 1228452258 ^ 1228452258;
                        var140 = (Integer.rotateLeft(-2078503972 ^ var5, 3) - 64130783) * -2078503971;
                        var6 = (-1529632710 * 243338361 + -686885935 ^ var5) + 512836709 - 512836709;
                        var140 = (Integer.rotateLeft(-1024651080 ^ var5, 11) + -1626167933) * -1024651079;
                        var7 -= 4;
                        continue;
                    }
                    break;
                case 21:
                    if (var7 == -822287691) {
                        int var139 = Integer.rotateLeft(779777920 ^ var5, 8) + -1523443781;

                        try {
                            var7 += 3;
                            var6 = -1529632710 * 243338361 + -686885935 ^ var5;
                        } catch (NoSuchElementException var10) {
                            var6 = -1529632710 * 243338361 + -686885935 ^ var5;
                        }
                        continue;
                    }
                    break;
                case 22:
                    if (var7 == 243950998) {
                        int var138 = Integer.rotateLeft(-1944845024 ^ var5, 4) + -87409125;
                        if (id_10308(this.id_3494, "Noon")) {
                            try {
                                if ((3326576502740774611L ^ var5 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var6 = -869313921 * 243338361 + -686885935 ^ var5;
                            } catch (NoSuchElementException var20) {
                                var6 = (int)(-869313921 * 243338361 + -686885935 ^ var5 ^ 9043249006762056489L ^ 9043249006762056489L);
                            }

                            var7 += 4;
                        } else {
                            var6 = Integer.reverse(Integer.reverse(95013279 * 243338361 + -686885935 ^ var5));
                        }
                        continue;
                    }

                    if (var7 == -292980842) {
                        int var135 = Integer.rotateRight(1036010243 ^ var5, 10) + 2124790936;
                        if (!this.id_3494.id_1907("Night")) {
                            var6 = (-1833743970 * 243338361 + -686885935 ^ var5) + -1794699106 - -1794699106;
                            var7++;
                        } else {
                            var135 = (int)(-6440627300100217620L ^ var5 ^ 7656278916830519533L);
                            var6 = (int)(256419213 * 243338361 + -686885935 ^ var5 ^ 8885210612362676029L ^ 8885210612362676029L);
                            var135 = (int)(5981635804821282137L ^ var5 ^ -1633160759152931881L);
                            var6 = 1213203806 * 243338361 + -686885935 ^ var5;
                            var7 -= 5;
                        }
                        continue;
                    }

                    int var133 = Integer.rotateLeft(1632678693 ^ var5, 15) - -853323594;
                    var133 = (int)(-6637710911206003889L ^ var5 ^ -4089124313192928747L);
                    break;
                case 24:
                    if (var7 == -2129290536) {
                        int var132 = (Integer.rotateLeft(-712075816 ^ var5, 13) + -526269341) * -712075815;
                        var3 = var1;

                        try {
                            if ((2626733432295183509L ^ var5 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var6 = -1245476446 * 243338361 + -686885935 ^ var5;
                        } catch (IllegalStateException var19) {
                            var6 = (int)(-1245476446 * 243338361 + -686885935 ^ var5 ^ 7002340899355977323L ^ 7002340899355977323L);
                        }

                        var7 += 3;
                        continue;
                    }
                    break;
                case 25:
                    if (var7 == 2015021209) {
                        int var128 = Integer.rotateLeft(1604278561 ^ var5, 14) + -1733727686;
                        var128 = (int)(-7120763735503475889L ^ var5 ^ 1389504633503258506L);
                        var6 = -1771213869 * 243338361 + -686885935 ^ var5;
                        var128 = Integer.rotateLeft(129601033 ^ var5, 3) + -204090798;
                        var128 = (int)(-4248266415115277489L ^ var5 ^ -4820959252640684089L);

                        try {
                            var7 += 2;
                            if ((787138997991300321L ^ var5 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var6 = (int)(-1529632710 * 243338361 + -686885935 ^ var5 ^ 6058265129277487335L ^ 6058265129277487335L);
                        } catch (UnsupportedOperationException var12) {
                            var6 = (int)(-1529632710 * 243338361 + -686885935 ^ var5 ^ -5104697063169637728L ^ -5104697063169637728L);
                        }

                        var7 += 4;
                        continue;
                    }
                    break;
                case 26:
                    if (var7 == -1529632710) {
                        int var125 = (Integer.rotateLeft(1195297144 ^ var5, 11) + -1527249725) * 1195297145;
                        if (mc.field_1687 == null) {
                            try {
                                var7 += 5;
                                if ((6020994733924718791L ^ var5 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var6 = Integer.reverse(Integer.reverse(-2051278660 * 243338361 + -686885935 ^ var5));
                            } catch (UnsupportedOperationException var15) {
                                var6 = -2051278660 * 243338361 + -686885935 ^ var5 ^ -1273044745 ^ -1273044745;
                            }

                            var7 -= 2;
                        } else {
                            var125 = (int)(-217665670751003761L ^ var5 ^ -7421014513325419484L);
                            var6 = 461348170 * 243338361 + -686885935 ^ var5 ^ -183819687 ^ -183819687;
                            var125 = (int)(5167352171888761859L ^ var5 ^ -4348056973302750531L);
                            var6 = 1431453645 * 243338361 + -686885935 ^ var5 ^ -1318865847 ^ -1318865847;
                            var7++;
                        }
                        continue;
                    }

                    if (var7 == 876337242) {
                        int var124 = (Integer.rotateRight(-1121007041 ^ var5, 10) - -318235428) * -1121007041;
                        var3 = 5276029689669881831L ^ 5276029689669880847L;

                        try {
                            var7 -= 2;
                            if ((4869181148986167001L ^ var5 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var6 = Integer.reverse(Integer.reverse(-1245476446 * 243338361 + -686885935 ^ var5));
                        } catch (UnsupportedOperationException var18) {
                            var6 = Integer.reverse(Integer.reverse(-1245476446 * 243338361 + -686885935 ^ var5));
                        }
                        continue;
                    }

                    int var117 = Integer.rotateLeft(1874593313 ^ var5, 16) + -1943904966;
                    var117 = (int)(-5976654816593253553L ^ var5 ^ -5960369958365366324L);
                    if (var7 == -172390758) {
                        var117 = (Integer.rotateRight(786367766 ^ var5, 8) - -1319158555) * 786367767;
                        var3 = -3958493521794594208L ^ -3958493521794581726L;

                        try {
                            var7 += 2;
                            var6 = -1245476446 * 243338361 + -686885935 ^ var5;
                        } catch (IllegalArgumentException var14) {
                            var6 = (-1245476446 * 243338361 + -686885935 ^ var5) + -552288604 - -552288604;
                        }
                        continue;
                    }

                    if (var7 == -1872890566) {
                        var117 = Integer.rotateLeft(-152637407 ^ var5, 17) + -363547846;
                        var117 = (int)(3770742263036308303L ^ var5 ^ 4704153959248020857L);
                        var117 = (int)(-6677528864212868450L ^ var5 ^ -5714572138688877704L);
                        var6 = -493741154 * 243338361 + -686885935 ^ var5 ^ -690038285 ^ -690038285;
                        var117 = (int)(-805748814369846000L ^ var5 ^ 3603185528817992819L);
                        var6 = -1529632710 * 243338361 + -686885935 ^ var5;
                        continue;
                    }
                    break;
                case 27:
                    if (var7 == -2081320485) {
                        int var114 = Integer.rotateLeft(271531077 ^ var5, 5) - -99226730;
                        var114 = (int)(-3270296709639115953L ^ var5 ^ -2774073222000801558L);
                        if (!this.id_3494.id_1907("Day")) {
                            var114 = (int)(-5912356297207512252L ^ var5 ^ -3171850811471890889L);
                            var6 = (243950998 * 243338361 + -686885935 ^ var5) + 1130836233 - 1130836233;
                            var7 -= 3;
                        } else {
                            try {
                                var7--;
                                var6 = (876337242 * 243338361 + -686885935 ^ var5) + 1791352008 - 1791352008;
                            } catch (ArithmeticException var16) {
                                var6 = 876337242 * 243338361 + -686885935 ^ var5 ^ 552895862 ^ 552895862;
                            }

                            var7 += 3;
                        }
                        continue;
                    }

                    if (var7 == -430487333) {
                        int var112 = (Integer.rotateLeft(-1901433551 ^ var5, 4) + 1258346538) * -1901433551;
                        var112 = (int)(5483347003298868047L ^ var5 ^ 8892501612702545376L);
                        var6 = Integer.reverse(Integer.reverse(-1529632710 * 243338361 + -686885935 ^ var5));
                        var7++;
                        continue;
                    }
                    break;
                case 28:
                    if (var7 == -2051278660) {
                        int var109 = Integer.rotateRight(-2001628658 ^ var5, 4) - -1847701779;
                        var3 = var1;
                        var6 = Integer.reverse(Integer.reverse(1042412516 * 243338361 + -686885935 ^ var5));
                        var109 = Integer.rotateLeft(-446467347 ^ var5, 15) - -882341394;
                        var109 = (int)(2869317224191290191L ^ var5 ^ 4958607338194461298L);
                        var6 = -1245476446 * 243338361 + -686885935 ^ var5 ^ -1552452821 ^ -1552452821;
                        var7 += 5;
                        continue;
                    }

                    if (var7 == -1332649220) {
                        int var106 = Integer.rotateLeft(507150568 ^ var5, 6) + -1384957101;
                        var106 = (int)(-6044333924729695185L ^ var5 ^ -7938863204028320275L);
                        var6 = -13474306 * 243338361 + -686885935 ^ var5 ^ -184451077 ^ -184451077;
                        var106 = (int)(-2681993115218030764L ^ var5 ^ -5223711065332901794L);
                        var6 = Integer.reverse(Integer.reverse(-1529632710 * 243338361 + -686885935 ^ var5));
                        var7 += 3;
                        continue;
                    }

                    int var101 = Integer.rotateLeft(1724616868 ^ var5, 15) - 1996759831;
                    if (var7 == -2113046148) {
                        var101 = (Integer.rotateLeft(1110626549 ^ var5, 11) - 142929126) * 1110626549;
                        var101 = (int)(-9187203841708987569L ^ var5 ^ 63194543242652881L);
                        var3 = 2969574479648309494L ^ 2969574479648294566L;
                        var6 = -878577454 * 243338361 + -686885935 ^ var5;
                        var101 = Integer.rotateLeft(-1776209119 ^ var5, 5) + 845336634;
                        var101 = (int)(6094387465015323471L ^ var5 ^ -4086872513379236618L);
                        var6 = Integer.reverse(Integer.reverse(-1245476446 * 243338361 + -686885935 ^ var5));
                        var7 += 4;
                        continue;
                    }
                    break;
                case 29:
                    if (var7 == 639151229) {
                        int var98 = Integer.rotateLeft(-1756132064 ^ var5, 5) + 1467725339;
                        var6 = Integer.reverse(Integer.reverse(-331879164 * 243338361 + -686885935 ^ var5));
                        var98 = Integer.rotateLeft(-83196479 ^ var5, 18) + 1789120922;
                        var98 = (int)(4159122617876671311L ^ var5 ^ -6158528341969609055L);

                        try {
                            var7++;
                            if ((8799590726218285407L ^ var5 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var6 = (-1529632710 * 243338361 + -686885935 ^ var5) + 303543590 - 303543590;
                        } catch (ArithmeticException var9) {
                            var6 = (-1529632710 * 243338361 + -686885935 ^ var5) + 540159584 - 540159584;
                        }

                        var7 += 3;
                        continue;
                    }
                    break;
                case 30:
                    if (var7 == -1833743970) {
                        int var95 = (Integer.rotateLeft(-742269127 ^ var5, 13) + -1462261982) * -742269127;
                        var95 = (int)(1257472983628573519L ^ var5 ^ 2267706560840568631L);
                        if (this.id_3494.id_1907("Mid Night")) {
                            try {
                                if ((1738964239816901249L ^ var5 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var6 = Integer.reverse(Integer.reverse(-2113046148 * 243338361 + -686885935 ^ var5));
                            } catch (ArithmeticException var21) {
                                var6 = Integer.reverse(Integer.reverse(-2113046148 * 243338361 + -686885935 ^ var5));
                            }
                        } else {
                            var6 = (int)(-1773269758 * 243338361 + -686885935 ^ var5 ^ -6470652713070216676L ^ -6470652713070216676L);
                            var95 = (Integer.rotateRight(588772154 ^ var5, 7) + 1145312065) * 588772155;
                            var7 -= 2;
                        }
                        continue;
                    }

                    if (var7 == 1213203806) {
                        int var93 = Integer.rotateRight(-928795101 ^ var5, 12) + 1345367416;
                        var3 = 636512212653616626L ^ 636512212653612858L;
                        var6 = Integer.reverse(Integer.reverse(-1245476446 * 243338361 + -686885935 ^ var5));
                        var93 = (Integer.rotateRight(2139767007 ^ var5, 18) - 1981512252) * 2139767007;
                        var7 -= 5;
                        continue;
                    }

                    if (var7 == 40568670) {
                        int var91 = (Integer.rotateRight(1581165011 ^ var5, 14) + 1844719560) * 1581165011;
                        var6 = (-1862206868 * 243338361 + -686885935 ^ var5) + 294353227 - 294353227;
                        var91 = (Integer.rotateRight(-18026825 ^ var5, 18) - -485587100) * -18026825;
                        var6 = -1529632710 * 243338361 + -686885935 ^ var5;
                        var7 -= 3;
                        continue;
                    }
                    break;
                case 31:
                    if (var7 == -869313921) {
                        int var90 = (Integer.rotateLeft(-950730568 ^ var5, 11) + 665367939) * -950730567;
                        var3 = 3853968595689684654L ^ 3853968595689679326L;

                        try {
                            if ((4080776772539862837L ^ var5 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var6 = (-1245476446 * 243338361 + -686885935 ^ var5) + 684522959 - 684522959;
                        } catch (IllegalStateException var23) {
                            var6 = (int)(-1245476446 * 243338361 + -686885935 ^ var5 ^ 3980787430766322723L ^ 3980787430766322723L);
                        }

                        var7 -= 5;
                        continue;
                    }

                    if (var7 == 95013279) {
                        int var10000 = (Integer.rotateLeft(108636721 ^ var5, 3) + -853984470) * 108636721;
                        var10000 = (int)(-4266311771749029041L ^ var5 ^ -763215988379868089L);
                        if (this.id_3494.id_1907("Dusk")) {
                            var6 = -1489604028 * 243338361 + -686885935 ^ var5;
                            var10000 = Integer.rotateRight(1186892615 ^ var5, 11) - -1787790124;
                            var6 = -172390758 * 243338361 + -686885935 ^ var5;
                        } else {
                            var6 = (1412426677 * 243338361 + -686885935 ^ var5) + 887196787 - 887196787;
                            var10000 = (Integer.rotateRight(-887838726 ^ var5, 12) + -1679952255) * -887838725;
                            var6 = Integer.reverse(Integer.reverse(-292980842 * 243338361 + -686885935 ^ var5));
                            var7 -= 4;
                        }
                        continue;
                    }
            }

            int var177 = Integer.rotateLeft(130308716 ^ var5, 3) - -182152625;
            var6 = Integer.reverse(Integer.reverse(-1529632710 * 243338361 + -686885935 ^ var5));
        }
    }

    public boolean id_10309() {
        int var1 = -557999706;
        var1 = Integer.rotateLeft(var1 * -1206260237, 9) ^ -1156815005;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -235912125;
        if ((var2 ^ var1) != -235912125) {
            int var10000 = (793632229 ^ var1) + -1369739958;
        }

        return false;
    }

    public boolean id_8572() {
        int var1 = 429048450;
        var1 = Integer.rotateLeft(var1 * -2044711489, 16) ^ -461135323;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -2078078855;
        if ((var2 ^ var1) != -2078078855) {
            int var10000 = (-1649292549 ^ var1) - 1895168674;
        }

        return false;
    }

    public Cls_349 id_3897() {
        int var1 = 640687216;
        var1 = Integer.rotateLeft(var1 * 856998839, 23) ^ -18838975;
        int var2 = var1 ^ -1292580734;
        if ((var2 ^ var1) != -1292580734) {
            int var10000 = (-1799039758 ^ var1) + -1147411832;
        }

        return Cls_349.Cls_121;
    }

    public class_2960 id_0194() {
        int var1 = Cls_393.id_1341(1383642137);
        int var2 = var1 ^ -1355881467;
        if ((var2 ^ var1) != -1355881467) {
            int var10000 = (Integer.rotateLeft(-44675044 ^ var1, 18) - -1311681889) * -44675043;
        }

        return null;
    }

    public boolean id_2529() {
        int var1 = Cls_393.id_1341(890921303);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ 1691021600;
        if ((var2 ^ var1) != 1691021600) {
            int var10000 = (Integer.rotateRight(1372622967 ^ var1, 13) - -325116508) * 1372622967;
        }

        return false;
    }

    public float id_10310() {
        int var1 = 241596890;
        var1 = Integer.rotateLeft(var1 * -931156517, 3) ^ -1078447313;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 19);
        int var2 = var1 ^ -952835197;
        if ((var2 ^ var1) != -952835197) {
            int var10000 = (-917333415 ^ var1) + -618558908;
        }

        return 1.0F;
    }

    public boolean id_3033() {
        int var1 = 1969641705;
        var1 = Integer.rotateLeft(var1 * 523501029, 13) ^ 1154595814;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 22);
        int var2 = var1 ^ 2082012157;
        if ((var2 ^ var1) != 2082012157) {
            int var10000 = (159294228 ^ var1) + -1667340415;
        }

        return false;
    }

    public boolean id_10311() {
        return false;
    }

    public Cls_683 id_1138() {
        int var1 = Cls_393.id_1341(227811235);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ 1184042511;
        if ((var2 ^ var1) != 1184042511) {
            int var10000 = Integer.rotateLeft(1258754476 ^ var1, 12) - 439927567;
        }

        return null;
    }

    public Cls_349 id_10312() {
        int var1 = 1914361111;
        var1 = Integer.rotateLeft(var1 * 37758055, 27) ^ -1724874531;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 21);
        int var2 = var1 ^ -1004097111;
        if ((var2 ^ var1) != -1004097111) {
            int var10000 = (-1237556034 ^ var1) - 1650072726;
        }

        return Cls_349.Cls_121;
    }

    private static CallSite Cls_170(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 2086375024;
            var15 = Integer.rotateLeft(var15 * -337587377, 13) ^ -368445378;
            int var16 = var15 ^ -635434889;
            if ((var16 ^ var15) != -635434889) {
                int var10000 = (-1501854201 ^ var15) + 1993896120;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_10306 ^ var1.hashCode() ^ var5 + id_10307 + var8 * 2058590023) + id_10306) ^ id_10307);
            }

            String[] var9 = id_5134(new String(var7));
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

    public static AmbienceModule id_10313() {
        int var0 = -570182272;
        var0 = Integer.rotateLeft(var0 * -1500228885, 22) ^ -534583445;
        int var1 = var0 ^ -532483139;
        if ((var1 ^ var0) != -532483139) {
            int var10000 = (1044465213 ^ var0) + -1320613572;
        }

        return id_10302;
    }

    private static CallSite ckhiq9ipg(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ z4jepu1wex5 ^ var1.hashCode() ^ var5 + r46f1tlo ^ var8 * 741304545 ^ z4jepu1wex5, 6) ^ r46f1tlo
                );
            }

            String[] var9 = bngtl1wsa00(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String id_0213(String var0, int var1, int var2, int var3) {
        int var4 = 1622277531;
        var4 = Integer.rotateLeft(var4 * -921256323, 14) ^ -1022802912;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var3 ^ var4;
        int var5 = var4 ^ -165904785;
        if ((var5 ^ var4) != -165904785) {
            int var10000 = (-1767013388 ^ var4) - -95752152;
        }

        return id_10314(var0, var1, var2, var3);
    }

    private static String id_10314(String var0, int var1, int var2, int var3) {
        int var6 = Cls_393.id_1341(1619351005);
        var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 5);
        int var7 = var6 ^ -551124427;
        if ((var7 ^ var6) != -551124427) {
            int var10000 = Integer.rotateLeft(-1079781400 ^ var6, 10) + 959759443;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1643332254) + var5 ^ id_10304, 16) ^ var2 + id_10305);
        }

        return new String(var4);
    }

    private static String id_7813(String var0, int var1, int var2, int var3) {
        int var4 = -819789770;
        var4 = Integer.rotateLeft(var4 * 349551269, 5) ^ 1028389861;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 25);
        var4 = Integer.rotateRight(var3 ^ var4, 17);
        int var5 = var4 ^ 1391183159;
        if ((var5 ^ var4) != 1391183159) {
            int var10000 = (-1647786751 ^ var4) + 435914571;
        }

        return id_10314(var0, var1, var2, var3);
    }

    private static String Cls_358(String var0, int var1, int var2, int var3) {
        int var4 = Cls_393.id_1341(-1443028453);
        var4 = var1 ^ var4;
        var4 = Integer.rotateLeft(var3 ^ var4, 14);
        int var5 = var4 ^ 1617414401;
        if ((var5 ^ var4) != 1617414401) {
            int var10000 = (Integer.rotateRight(-912594150 ^ var4, 12) + 1847596897) * -912594149;
        }

        return id_10314(var0, var1, var2, var3);
    }

    public boolean id_7114() {
        int var1 = -2091225422;
        var1 = Integer.rotateLeft(var1 * -117564975, 9) ^ 1727715752;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ 1164221181;
        if ((var2 ^ var1) != 1164221181) {
            int var10000 = (-968952753 ^ var1) + 5815683;
        }

        return false;
    }

    private static String[] id_5134(String var0) {
        int var1 = -1870233171;
        var1 = Integer.rotateLeft(var1 * -616487979, 21) ^ 783921257;
        int var2 = var1 ^ 1295428010;
        if ((var2 ^ var1) != 1295428010) {
            int var10000 = (-575657977 ^ var1) - 1699811317;
        }

        return var0.split("\u0007\u0015", -1);
    }

    private static String id_7567(String var0, int var1, int var2, int var3) {
        int var4 = Cls_393.id_1341(-1622021185);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        int var5 = var4 ^ 1656244451;
        if ((var5 ^ var4) != 1656244451) {
            int var10000 = (Integer.rotateLeft(-35019940 ^ var4, 18) - -1012373665) * -35019939;
        }

        return id_10314(var0, var1, var2, var3);
    }

    private static boolean id_10308(Cls_575 var0, String var1) {
        int var2 = -221918990;
        var2 = Integer.rotateLeft(var2 * 813157067, 14) ^ -1055975632;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 2021713550;
        if ((var3 ^ var2) != 2021713550) {
            int var10000 = (-1975177604 ^ var2) - 1200350498;
        }

        return var0.id_1907(var1);
    }

    public Cls_349 id_9049() {
        int var1 = 1654081497;
        var1 = Integer.rotateLeft(var1 * 765919681, 25) ^ 1376126641;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ -1705388065;
        if ((var2 ^ var1) != -1705388065) {
            int var10000 = (-120680442 ^ var1) - -1098702114;
        }

        return Cls_349.Cls_121;
    }

    private static String[] bngtl1wsa00(String var0) {
        return var0.split("\u0006\u0014", -1);
    }
}
