package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

public class Cls_532 {
    public final int id_8620;
    public final String id_0179;
    public final int id_8621;
    public final boolean id_8622;
    public final class_1799 id_7464;
    private static final int id_8623 = 1813414934;
    private static final int Cls_599 = 1714902037;
    private static final int Cls_235 = -609827893;
    private static final int id_4949 = -1740323858;
    private static final int sfkf6g7 = 227396602;
    private static final int d2zcwg1oqr = -1382691333;

    public Cls_532(int var1, String var2, int var3, boolean var4, class_1799 var5) {
        this.id_8620 = var1;
        this.id_0179 = var2;
        this.id_8621 = var3;
        this.id_8622 = var4;
        this.id_7464 = var5;
    }



    private static Integer id_1982(int var0) {
        int var1 = -2095911246;
        var1 = Integer.rotateLeft(var1 * 445682391, 23) ^ -340980566;
        var1 = Integer.rotateLeft(var0 ^ var1, 28);
        int var2 = var1 ^ -1153383005;
        if ((var2 ^ var1) != -1153383005) {
            int var10000 = (944909073 ^ var1) + 35681347;
        }

        return var0;
    }

    public boolean id_8624(class_1799 var1, boolean var2) {
        int var3 = id_5936.id_8625(-1647281210);
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = var3 ^ -948267325;
        if ((var4 ^ var3) != -948267325) {
            int var10000 = Integer.rotateLeft(1521151237 ^ var3, 14) - -15707434;
            var10000 = (int)(-7487160472037954737L ^ var3 ^ 8863228215124598241L);
        }

        if (!this.id_8622) {
            if (var1 == null || var1.method_7960()) {
                return false;
            } else {
                return var2 && this.id_7464 != null && !id_6720(this.id_7464)
                    ? id_8626(this.id_7464, var1)
                    : this.id_0179.equals(class_7923.field_41178.method_10221(var1.method_7909()).toString());
            }
        } else {
            return var1 == null || id_8627(var1);
        }
    }

    public boolean id_8628() {
        int var1 = id_5936.id_8625(1682506914);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 79103024;
        if ((var2 ^ var1) != 79103024) {
            int var10000 = (Integer.rotateRight(1627259026 ^ var1, 15) + -1021333271) * 1627259027;
        }

        return this.id_8622;
    }

    public JsonObject id_8629() {
        int var2 = -509399897;
        var2 = Integer.rotateLeft(var2 * 1421228765, 15) ^ -152802110;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 5);
        int var3 = var2 ^ 1037672991;
        if ((var3 ^ var2) != 1037672991) {
            int var10000 = (-595947848 ^ var2) - 597415257;
        }

        if (!Cls_834.id_0021()) {
            id_8630();
            throw null;
        }

        JsonObject var1 = new JsonObject();
        id_7647(var1, "screenSlot", this.id_8620);
        var1.addProperty("empty", this.id_8622);
        if (!this.id_8622) {
            id_8537(var1, "itemId", this.id_0179);
            var1.addProperty("count", id_1982(this.id_8621));
        }

        return var1;
    }

    private static void id_7647(JsonObject var0, String var1, Number var2) {
        int var3 = 912504085;
        var3 = Integer.rotateLeft(var3 * -938503593, 3) ^ 193089773;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var3;
        int var4 = var3 ^ -495055723;
        if ((var4 ^ var3) != -495055723) {
            int var10000 = (-736249472 ^ var3) + -239825135;
        }

        var0.addProperty(var1, var2);
    }

    private static String id_7691(String var0, int var1, int var2, int var3) {
        int var6 = 1800330897;
        var6 = Integer.rotateLeft(var6 * -1622695859, 13) ^ -1608363644;
        var6 = Integer.rotateRight(var3 ^ var6, 21);
        int var7 = var6 ^ -1303125027;
        if ((var7 ^ var6) != -1303125027) {
            int var10000 = (-652395188 ^ var6) - 1009616665;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1014783517 ^ var2 - var5) + Cls_599, 22) ^ id_8623 + var5 * 529880535);
        }

        return new String(var4);
    }

    private static String id_6526(String var0, int var1, int var2, int var3) {
        int var4 = id_5936.id_8625(63766175);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight(var1 ^ var4, 28);
        int var5 = var4 ^ 1394673618;
        if ((var5 ^ var4) != 1394673618) {
            int var10000 = Integer.rotateLeft(1357773133 ^ var4, 13) - -785461362;
            var10000 = (int)(-7899499082168341681L ^ var4 ^ 6021456850253810031L);
        }

        return id_7691(var0, var1, var2, var3);
    }

    private static boolean id_8627(class_1799 var0) {
        int var1 = -961516309;
        var1 = Integer.rotateLeft(var1 * 995159061, 8) ^ 1931367778;
        int var2 = var1 ^ -137327532;
        if ((var2 ^ var1) != -137327532) {
            int var10000 = (828432575 ^ var1) - 1654155935;
        }

        return var0.method_7960();
    }

    private static void id_8630() {
        int var0 = id_5936.id_8625(1820157312);
        int var1 = var0 ^ 775855980;
        if ((var1 ^ var0) != 775855980) {
            int var10000 = Integer.rotateLeft(1111751404 ^ var0, 11) - 177799631;
        }

        Cls_834.id_0022();
    }

    private static CallSite txve15wm3f(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ sfkf6g7 ^ var1.hashCode()) + var5 + d2zcwg1oqr + var8 ^ sfkf6g7, 21) + d2zcwg1oqr);
            }

            String[] var9 = vy8odg2r(new String(var7));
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

    private static CallSite id_3869(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 369582507;
            var15 = Integer.rotateLeft(var15 * -600467481, 16) ^ -2122990872;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 17);
            var15 = Integer.rotateLeft((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 23);
            int var16 = var15 ^ 1405271558;
            if ((var16 ^ var15) != 1405271558) {
                int var10000 = (1170595757 ^ var15) - 1236610674;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ Cls_235 ^ var1.hashCode() ^ var5 + id_4949 ^ var8 * 1697325467 ^ Cls_235, 13) ^ id_4949);
            }

            String[] var9 = id_8631(new String(var7));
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

    public static Cls_532 id_8632(int var0, class_1799 var1) {
        Cls_532 var3 = null;
        int var6 = 0;
        int var4 = -982156765;
        var4 = Integer.rotateLeft(var4 * -746998461, 14) ^ -1485403211;
        var4 = var0 ^ var4;
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = Integer.reverse(Integer.reverse(var4 ^ 559910569));

        while (true) {
            var6 = var5 ^ var4;
            if (var6 > 175181086) {
                if (var6 > 987934439) {
                    if (var6 > 1518392058) {
                        if (var6 == 1935585046) {
                            int var44 = Integer.rotateLeft(-269155099 ^ var4, 16) - 319370998;
                            var44 = (int)(3262764300411136847L ^ var4 ^ -6286880931349661858L);

                            try {
                                var6 += 2;
                                if ((5962073450623932507L ^ var4 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var5 = var4 ^ 559910569 ^ 609828608 ^ 609828608;
                            } catch (IllegalStateException var8) {
                                var5 = Integer.reverse(Integer.reverse(var4 ^ 559910569));
                            }
                            continue;
                        }

                        if (var6 == 2018481688) {
                            int var10000 = Integer.rotateRight(-506569690 ^ var4, 15) - 1549453269;

                            try {
                                var6 += 3;
                                if ((6085139228425382521L ^ var4 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var5 = (int)(var4 ^ 559910569 ^ -3748418868887446691L ^ -3748418868887446691L);
                            } catch (IllegalStateException var7) {
                                var5 = var4 ^ 559910569 ^ 1748219588 ^ 1748219588;
                            }

                            var6 += 4;
                            continue;
                        }
                    } else {
                        if (var6 == 1264213561) {
                            int var50 = Integer.rotateLeft(-603967156 ^ var4, 14) - -1469868177;
                            var5 = var4 ^ -851563707;
                            var50 = (Integer.rotateLeft(301853597 ^ var4, 5) - 840771390) * 301853597;
                            var50 = (int)(-3220278654381266097L ^ var4 ^ 8516451043817032527L);
                            var5 = Integer.reverse(Integer.reverse(var4 ^ 1021931774));
                            var50 = (Integer.rotateRight(249890271 ^ var4, 4) - -770091716) * 249890271;
                            var5 = (int)(var4 ^ 559910569 ^ -3919516146564715034L ^ -3919516146564715034L);
                            continue;
                        }

                        if (var6 == 1518392058) {
                            int var47 = Integer.rotateRight(911109679 ^ var4, 9) - -1747126548;
                            var5 = Integer.reverse(Integer.reverse(var4 ^ 559910569));
                            var47 = Integer.rotateLeft(-1427285435 ^ var4, 8) - -1222931050;
                            var47 = (int)(7520998699633535823L ^ var4 ^ 1549382420274969966L);
                            var6--;
                            continue;
                        }

                        int var46 = (Integer.rotateRight(-211876865 ^ var4, 17) - 2094996252) * -211876865;
                    }
                } else if (var6 > 559910569) {
                    if (var6 == 861115072) {
                        int var57 = (Integer.rotateLeft(1223154425 ^ var4, 12) + -663674014) * 1223154425;
                        var57 = (int)(-8478742337624413361L ^ var4 ^ 1511101823442270587L);

                        try {
                            var6 += 5;
                            var5 = (int)(var4 ^ 559910569 ^ -223652144636890842L ^ -223652144636890842L);
                        } catch (UnsupportedOperationException var9) {
                            var5 = var4 ^ 559910569 ^ -1792913742 ^ -1792913742;
                        }
                        continue;
                    }

                    if (var6 == 987934439) {
                        int var55 = (Integer.rotateRight(-516646605 ^ var4, 15) + 1237068904) * -516646605;
                        var5 = var4 ^ -1028450231;
                        var55 = Integer.rotateRight(-2123997137 ^ var4, 3) - -1346157332;

                        try {
                            if ((3241350641573543549L ^ var4 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var5 = var4 ^ 559910569 ^ 1506581835 ^ 1506581835;
                        } catch (ArithmeticException var11) {
                            var5 = (int)(var4 ^ 559910569 ^ -8556985941892641199L ^ -8556985941892641199L);
                        }

                        var6 -= 3;
                        continue;
                    }

                    int var54 = (Integer.rotateRight(1066312118 ^ var4, 10) - -1230818235) * 1066312119;
                } else {
                    if (var6 == 454501936) {
                        int var62 = Integer.rotateLeft(-1688198875 ^ var4, 6) - -721313098;
                        var62 = (int)(6472392948395076431L ^ var4 ^ -2071511680130933132L);
                        var5 = (var4 ^ 1751919620) + -2007774307 - -2007774307;
                        var62 = (Integer.rotateRight(1649688570 ^ var4, 15) + -326017407) * 1649688571;
                        var5 = Integer.reverse(Integer.reverse(var4 ^ 559910569));
                        var6 -= 4;
                        continue;
                    }

                    if (var6 == 559910569) {
                        int var59 = Integer.rotateLeft(-1881130203 ^ var4, 4) - 1887750326;
                        var59 = (int)(5571679619990743887L ^ var4 ^ -2936202808586061964L);
                        if (var1 != null) {
                            var5 = (int)(var4 ^ 2013458497 ^ 7573272391892387280L ^ 7573272391892387280L);
                            var59 = Integer.rotateRight(1403347503 ^ var4, 13) - 627344108;
                            var5 = var4 ^ -633197653;
                            var6++;
                        } else {
                            try {
                                var5 = (var4 ^ -1197776810) + 1870159784 - 1870159784;
                            } catch (IllegalArgumentException var15) {
                                var5 = var4 ^ -1197776810;
                            }

                            var6--;
                        }
                        continue;
                    }
                }
            } else if (var6 > -1042482445) {
                if (var6 > -633197653) {
                    if (var6 == -143786985) {
                        int var67 = (Integer.rotateLeft(26807068 ^ var4, 3) - 904263583) * 26807069;
                        var5 = (var4 ^ -164552794) + -96981772 - -96981772;
                        var67 = Integer.rotateLeft(416652009 ^ var4, 6) + 104554866;
                        var67 = (int)(-2709138565034087601L ^ var4 ^ -7721277412667287265L);
                        var5 = (var4 ^ 559910569) + 1352017449 - 1352017449;
                        continue;
                    }

                    if (var6 == 175181086) {
                        int var66 = (Integer.rotateLeft(899320532 ^ var4, 9) - -2112590105) * 899320533;

                        try {
                            var6 -= 5;
                            var5 = var4 ^ 559910569 ^ 730726954 ^ 730726954;
                        } catch (IllegalStateException var10) {
                            var5 = (var4 ^ 559910569) + -2033094408 - -2033094408;
                        }
                        continue;
                    }

                    int var65 = Integer.rotateRight(367131462 ^ var4, 5) - -1430582091;
                } else {
                    if (var6 == -726490533) {
                        return var3;
                    }

                    if (var6 == -633197653) {
                        int var72 = (Integer.rotateLeft(-104970060 ^ var4, 18) - 1114139911) * -104970059;
                        if (!var1.method_7960()) {
                            var5 = var4 ^ -917575626;
                            var72 = Integer.rotateRight(-1899664629 ^ var4, 4) + 1313183120;
                            var5 = Integer.reverse(Integer.reverse(var4 ^ -1980563499));
                            var6 -= 4;
                        } else {
                            try {
                                var6 += 3;
                                var5 = (var4 ^ -1197776810) + -513088230 - -513088230;
                            } catch (IllegalArgumentException var13) {
                                var5 = var4 ^ -1197776810 ^ 310000588 ^ 310000588;
                            }

                            var6 += 3;
                        }
                        continue;
                    }

                    int var70 = (Integer.rotateLeft(524040473 ^ var4, 6) + -861370046) * 524040473;
                    var70 = (int)(-2481880163091682481L ^ var4 ^ -3226684984551532852L);
                }
            } else if (var6 > -1675100743) {
                if (var6 == -1197776810) {
                    int var79 = Integer.rotateRight(36996426 ^ var4, 3) + 1220133681;
                    var3 = new Cls_532(var0, "", 0, true, class_1799.field_8037);

                    try {
                        if ((4336831065446268425L ^ var4 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var5 = var4 ^ -726490533;
                    } catch (NoSuchElementException var14) {
                        var5 = (var4 ^ -726490533) + -244843675 - -244843675;
                    }

                    var6 += 3;
                    continue;
                }

                if (var6 == -1042482445) {
                    int var74 = (Integer.rotateLeft(-770921127 ^ var4, 13) + 1944493314) * -770921127;
                    var74 = (int)(1206405478881749839L ^ var4 ^ -308352426015355731L);
                    var5 = var4 ^ -582710854;
                    var74 = Integer.rotateRight(1768904070 ^ var4, 16) - -925304203;
                    var74 = (int)(-7559721005183499629L ^ var4 ^ 1074606894804403197L);
                    var5 = var4 ^ 1385725438;
                    var74 = (int)(5365216358680449697L ^ var4 ^ -2682869715207636677L);
                    var5 = (int)(var4 ^ 559910569 ^ 6892894923188004079L ^ 6892894923188004079L);
                    var6++;
                    continue;
                }
            } else {
                if (var6 == -1980563499) {
                    int var84 = (Integer.rotateLeft(293416565 ^ var4, 5) - 579223398) * 293416565;
                    var84 = (int)(-3184185364133385393L ^ var4 ^ -152978238871172530L);
                    String var2 = class_7923.field_41178.method_10221(var1.method_7909()).toString();
                    var3 = new Cls_532(var0, var2, var1.method_7947(), false, id_8633(var1));
                    var84 = (int)(-5338769592083675022L ^ var4 ^ 4602626969987892736L);
                    var5 = Integer.reverse(Integer.reverse(var4 ^ -726490533));
                    var6 -= 2;
                    continue;
                }

                if (var6 == -1675100743) {
                    int var83 = Integer.rotateLeft(-1964385560 ^ var4, 4) + -693165741;

                    try {
                        var6 -= 3;
                        if ((4794407688944526927L ^ var4 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var5 = (int)(var4 ^ 559910569 ^ -5492565442780336414L ^ -5492565442780336414L);
                    } catch (IllegalStateException var12) {
                        var5 = (var4 ^ 559910569) + 1700043252 - 1700043252;
                    }

                    var6 += 3;
                    continue;
                }

                int var80 = (Integer.rotateLeft(-519228451 ^ var4, 15) - 1157031678) * -519228451;
                var80 = (int)(2575951097945713487L ^ var4 ^ -4129656709839197522L);
            }

            int var82 = (Integer.rotateRight(-2143672037 ^ var4, 3) + -1956079232) * -2143672037;
            var5 = (var4 ^ 559910569) + -123314489 - -123314489;
        }
    }

    private static String id_8634(String var0, int var1, int var2, int var3) {
        int var4 = 1474896447;
        var4 = Integer.rotateLeft(var4 * -1477519205, 19) ^ -1400939823;
        var4 = var1 ^ var4;
        var4 = Integer.rotateLeft(var2 ^ var4, 24);
        int var5 = var4 ^ -729618583;
        if ((var5 ^ var4) != -729618583) {
            int var10000 = (-2090089130 ^ var4) - 1434605857;
        }

        return id_7691(var0, var1, var2, var3);
    }

    private static boolean id_6720(class_1799 var0) {
        int var1 = -1633201561;
        var1 = Integer.rotateLeft(var1 * 1831559901, 10) ^ 311944577;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 18);
        int var2 = var1 ^ -1365011588;
        if ((var2 ^ var1) != -1365011588) {
            int var10000 = (805617947 ^ var1) - 385626665;
        }

        return var0.method_7960();
    }

    private static JsonElement id_5551(JsonObject var0, String var1) {
        int var2 = id_5936.id_8625(-687774868);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -789939233;
        if ((var3 ^ var2) != -789939233) {
            int var10000 = (Integer.rotateRight(132847795 ^ var2, 3) + -103441176) * 132847795;
        }

        return var0.get(var1);
    }

    private static String id_8635(String var0, int var1, int var2, int var3) {
        int var4 = -1069397938;
        var4 = Integer.rotateLeft(var4 * -1571329283, 4) ^ 144433418;
        var4 = Integer.rotateRight(var2 ^ var4, 9);
        int var5 = var4 ^ -1870699223;
        if ((var5 ^ var4) != -1870699223) {
            int var10000 = (1346186599 ^ var4) + 533775197;
        }

        return id_7691(var0, var1, var2, var3);
    }

    private static void id_8537(JsonObject var0, String var1, String var2) {
        int var3 = id_5936.id_8625(-514733076);
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 3);
        int var4 = var3 ^ -1598765659;
        if ((var4 ^ var3) != -1598765659) {
            int var10000 = Integer.rotateLeft(1105530441 ^ var3, 11) + -15050222;
            var10000 = (int)(-8982534511022249137L ^ var3 ^ -4784930455621686402L);
        }

        var0.addProperty(var1, var2);
    }

    public static Cls_532 id_8636(JsonObject var0) {
        try {
            int var7 = 250326021;
            var7 = Integer.rotateLeft(var7 * -660995557, 22) ^ -289363804;
            int var8 = var7 ^ 2074372228;
            if ((var8 ^ var7) != 2074372228) {
                int var10000 = (1968161921 ^ var7) + 102636777;
            }

            if ((328 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        int var1 = id_8637(var0.get("screenSlot"));
        boolean var2 = id_8638(var0, "empty").getAsBoolean();
        if (var2) {
            return new Cls_532(var1, "", 0, true, class_1799.field_8037);
        }

        String var3 = id_5551(var0, "itemId").getAsString();
        int var4 = var0.has("count") ? id_8639(var0, "count").getAsInt() : 1;
        class_1792 var5 = (class_1792)class_7923.field_41178.method_63535(class_2960.method_60654(var3));
        class_1799 var6 = new class_1799(var5, var4);
        return new Cls_532(var1, var3, var4, false, var6);
    }

    private static String id_3863(String var0, int var1, int var2, int var3) {
        int var4 = 812841434;
        var4 = Integer.rotateLeft(var4 * 194200139, 13) ^ 199475303;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var1 ^ var4;
        int var5 = var4 ^ 1769482053;
        if ((var5 ^ var4) != 1769482053) {
            int var10000 = (1493884575 ^ var4) - -884570130;
        }

        return id_7691(var0, var1, var2, var3);
    }

    private static JsonElement id_8639(JsonObject var0, String var1) {
        int var2 = id_5936.id_8625(65241402);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 23);
        int var3 = var2 ^ -1796101963;
        if ((var3 ^ var2) != -1796101963) {
            int var10000 = Integer.rotateRight(-1760417393 ^ var2, 5) - 1334880140;
        }

        return var0.get(var1);
    }

    private static String[] vy8odg2r(String var0) {
        return var0.split("\u0001\u001a", -1);
    }

    private static String id_8640(String var0, int var1, int var2, int var3) {
        int var4 = 586147703;
        var4 = Integer.rotateLeft(var4 * -1333832439, 9) ^ -1936000025;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var3 ^ var4;
        int var5 = var4 ^ -477929310;
        if ((var5 ^ var4) != -477929310) {
            int var10000 = (-1049851947 ^ var4) - 810662933;
        }

        return id_7691(var0, var1, var2, var3);
    }

    private static String[] id_8631(String var0) {
        int var5 = id_5936.id_8625(484262514);
        int var6 = var5 ^ -59228237;
        if ((var6 ^ var5) != -59228237) {
            int var10000 = Integer.rotateLeft(-526025279 ^ var5, 15) + 946330010;
            var10000 = (int)(2456665201707379535L ^ var5 ^ 6523608208705710590L);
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

    private static class_1799 id_8633(class_1799 var0) {
        int var1 = 1077886634;
        var1 = Integer.rotateLeft(var1 * 506682301, 10) ^ -1747854310;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 18);
        int var2 = var1 ^ 2146495793;
        if ((var2 ^ var1) != 2146495793) {
            int var10000 = (1070584731 ^ var1) + -2096531880;
        }

        return var0.method_7972();
    }

    private static int id_8637(JsonElement var0) {
        int var1 = 2037106018;
        var1 = Integer.rotateLeft(var1 * 1138039805, 24) ^ -1593591211;
        int var2 = var1 ^ 783721591;
        if ((var2 ^ var1) != 783721591) {
            int var10000 = (1474126101 ^ var1) + 1365365780;
        }

        return var0.getAsInt();
    }

    private static JsonElement id_8638(JsonObject var0, String var1) {
        int var2 = -1372404313;
        var2 = Integer.rotateLeft(var2 * -1426157633, 24) ^ -685366659;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1102615425;
        if ((var3 ^ var2) != -1102615425) {
            int var10000 = (276146648 ^ var2) - -1120075284;
        }

        return var0.get(var1);
    }

    private static boolean id_8626(class_1799 var0, class_1799 var1) {
        int var2 = 1991958767;
        var2 = Integer.rotateLeft(var2 * -1092679351, 20) ^ -210869388;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 14);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 946837180;
        if ((var3 ^ var2) != 946837180) {
            int var10000 = (1322612307 ^ var2) + 1145137791;
        }

        return class_1799.method_31577(var0, var1);
    }
}
