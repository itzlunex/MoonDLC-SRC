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
import java.util.Objects;

public final class Cls_730 {
    private static final int id_10690 = 864405281;
    private static final int id_3055 = 760732518;
    private static final int pcb6aizdj5gth = 1373021854;
    private static final int jk3ew64cfbg3z = -501505718;

    private Cls_730() {
    }



    private static boolean id_3397(Cls_443 var0) {
        int var1 = Cls_355.id_6258(1616993797);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 27);
        int var2 = var1 ^ -1189644385;
        if ((var2 ^ var1) != -1189644385) {
            int var10000 = (Integer.rotateRight(-646567526 ^ var1, 14) + 1504487649) * -646567525;
        }

        return var0.id_6175();
    }

    private static boolean id_0318(Cls_575 var0) {
        int var1 = 306408706;
        var1 = Integer.rotateLeft(var1 * 1921366823, 21) ^ -1639826847;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1550034991;
        if ((var2 ^ var1) != -1550034991) {
            int var10000 = (-1310770477 ^ var1) - -1331897715;
        }

        return var0.id_3453();
    }

    private static CallSite j48hjvb8s7qea(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ pcb6aizdj5gth ^ var1.hashCode() ^ var5 + jk3ew64cfbg3z + var8 * 1426825529) + pcb6aizdj5gth)
                        ^ jk3ew64cfbg3z
                );
            }

            String[] var9 = rub0hhkaim5f(new String(var7));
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

    private static String[] rub0hhkaim5f(String var0) {
        return var0.split("\u0006\u000f", -1);
    }

    public static List id_8497(List<Cls_113> var0) {
        int var4 = 1053219262;
        var4 = Integer.rotateLeft(var4 * 1150594183, 21) ^ 1605012488;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 13);
        int var5 = var4 ^ 1183373094;
        if ((var5 ^ var4) != 1183373094) {
            int var10000 = (2018381464 ^ var4) - -1374599850;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        ArrayList var1 = new ArrayList();

        for (Cls_113 var3 : var0) {
            id_10691(var1, var3, Cls_730::id_10692);
        }

        return var1;
    }

    private static CallSite id_2994(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1482221375;
            var15 = Integer.rotateLeft(var15 * -2035641355, 17) ^ -1173363016;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ -473041994;
            if ((var16 ^ var15) != -473041994) {
                int var10000 = (1147857783 ^ var15) - 887218875;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_10690 ^ var1.hashCode() ^ var5 + id_3055 ^ var8 * -118470887 ^ id_10690, 23) ^ id_3055);
            }

            String[] var9 = id_10693(new String(var7));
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

    private static boolean id_10692() {
        int var0 = 637233430;
        var0 = Integer.rotateLeft(var0 * 1164825739, 15) ^ -1669404798;
        int var1 = var0 ^ 1835340978;
        if ((var1 ^ var0) != 1835340978) {
            int var10000 = (1218346404 ^ var0) + -1707861019;
        }

        return true;
    }

    private static void id_10694(List var0, Cls_113 var1, Cls_015 var2) {
        int var16 = -1015991460;
        var16 = Integer.rotateLeft(var16 * -320786833, 21) ^ 527804449;
        var16 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var16;
        var16 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var16;
        int var17 = var16 ^ 1910810399;
        if ((var17 ^ var16) != 1910810399) {
            int var10000 = (-1298820029 ^ var16) - 1239454077;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        Cls_015 var3 = () -> id_2886(var2, var1);
        if (var1 instanceof Cls_214 var4) {
            var0.add(new Cls_443(var4, var3));
        } else if (var1 instanceof Cls_575 var5) {
            Cls_059 var15 = new Cls_059(var5, var3);
            Cls_499(var15, id_0318(var5));
            var0.add(var15);
        } else if (var1 instanceof Cls_019 var6) {
            Cls_709 var18 = new Cls_709(var6, var3);
            id_10695(var18, var6.id_0527());
            var0.add(var18);
        } else if (var1 instanceof Cls_528 var7) {
            var0.add(new Cls_151(var7, var3));
        } else if (var1 instanceof Cls_366 var8) {
            var0.add(new Cls_124(var8, var3));
        } else if (var1 instanceof Cls_747 var9) {
            var0.add(new id_4750(var9, var3));
        } else if (var1 instanceof Cls_682 var10) {
            var0.add(new Cls_651(var10, var3::visible));
        } else if (var1 instanceof Cls_742 var11) {
            Cls_482 var19 = new Cls_482(var11.getName(), () -> Cls_730.id_10696(var11));
            id_10697(var3);
            var19.id_2242(var3::visible);
            var0.add(var19);
        } else if (var1 instanceof Cls_208 var12) {
            var0.add(new Cls_251(var12, var3));
        } else if (var1 instanceof Cls_095 var13) {
            var0.add(new Cls_825(var13, var3));
        } else if (var1 instanceof Cls_350 var14) {
            var0.add(new Cls_589(var14, var3));
        }
    }

    private static void id_10696(Cls_742 var0) {
        try {
            int var2 = -1174700647;
            var2 = Integer.rotateLeft(var2 * -817589087, 17) ^ -859487186;
            int var3 = var2 ^ -515939145;
            if ((var3 ^ var2) != -515939145) {
                int var10000 = (1489246510 ^ var2) - -656889252;
            }

            if ((769 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        Runnable var1 = var0.id_7624();
        if (var1 != null) {
            var1.run();
        }
    }

    public static int id_10698(Integer var0) {
        int var1 = 0;
        int var4 = 0;
        int var2 = -1795368586;
        var2 = Integer.rotateLeft(var2 * -1633531839, 19) ^ 1585448871;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = Integer.reverse(Integer.reverse(var2 ^ 790656027));

        while (true) {
            var4 = var3 ^ var2;
            switch (var4 & 15) {
                case 0:
                    if (var4 == -1196916064) {
                        int var112 = (Integer.rotateRight(-230082637 ^ var2, 17) + 1530617320) * -230082637;
                        var3 = var2 ^ -683840661 ^ 463050433 ^ 463050433;
                        var112 = Integer.rotateLeft(-1804916256 ^ var2, 5) + -44584613;

                        try {
                            var4--;
                            if ((-2007682690239410895L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = var2 ^ 790656027;
                        } catch (ArithmeticException var5) {
                            var3 = Integer.reverse(Integer.reverse(var2 ^ 790656027));
                        }

                        var4--;
                        continue;
                    }
                    break;
                case 2:
                    if (var4 == -1563759806) {
                        int var105 = (Integer.rotateRight(-802083178 ^ var2, 13) - 978469733) * -802083177;
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1584301349));
                        var105 = Integer.rotateLeft(-57946687 ^ var2, 18) + -1723102822;
                        var105 = (int)(4483724838675213135L ^ var2 ^ 4217765199492010403L);
                        var3 = (int)(var2 ^ 829157962 ^ 2329103323314594800L ^ 2329103323314594800L);
                        var105 = Integer.rotateLeft(-1110564467 ^ var2, 10) - 5484366;
                        var105 = (int)(9186375326674250575L ^ var2 ^ -2157080073050959064L);
                        var3 = var2 ^ 790656027 ^ 615543141 ^ 615543141;
                        continue;
                    }

                    if (var4 == -1169093710) {
                        return var1;
                    }
                    break;
                case 3:
                    if (var4 == -1031217933) {
                        int var104 = (Integer.rotateLeft(50659568 ^ var2, 3) + 1643691083) * 50659569;
                        if (id_10699(var0) <= (id_10700(1122448156) ^ -952952606)) {
                            var3 = var2 ^ 1203208873;
                            var4 += 2;
                        } else {
                            try {
                                var4 -= 2;
                                if ((2959166831494495869L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = Integer.reverse(Integer.reverse(var2 ^ -858991036));
                            } catch (IllegalStateException var14) {
                                var3 = (var2 ^ -858991036) + 1062385521 - 1062385521;
                            }

                            var4 += 3;
                        }
                        continue;
                    }

                    if (var4 == 1153443235) {
                        int var101 = Integer.rotateLeft(-195917055 ^ var2, 17) + -1705216934;
                        var101 = (int)(3954201413127826255L ^ var2 ^ -5257808416495517679L);
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 141367887));
                        var101 = Integer.rotateLeft(-1718483124 ^ var2, 6) - -1660124817;

                        try {
                            var4 += 3;
                            var3 = var2 ^ 790656027;
                        } catch (IllegalStateException var10) {
                            var3 = var2 ^ 790656027;
                        }

                        var4 += 5;
                        continue;
                    }

                    if (var4 == 403509731) {
                        int var99 = Integer.rotateRight(-1640423741 ^ var2, 6) + 759716056;
                        var1 = -1;
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 376123595));
                        var99 = Integer.rotateRight(-510026357 ^ var2, 15) + 1442296592;
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1169093710));
                        continue;
                    }
                    break;
                case 4:
                    if (var4 == -858991036) {
                        int var96 = (Integer.rotateRight(1284943095 ^ var2, 12) - 1251774756) * 1284943095;
                        var1 = var0;
                        var3 = (int)(var2 ^ -692479178 ^ 3244849091705090862L ^ 3244849091705090862L);
                        var96 = (Integer.rotateLeft(644924565 ^ var2, 7) - -1408930490) * 644924565;
                        var96 = (int)(-1962889217124799665L ^ var2 ^ 2891455109231305813L);
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1169093710));
                        continue;
                    }
                    break;
                case 5:
                    if (var4 == -1281118251) {
                        int var95 = (Integer.rotateRight(-479895558 ^ var2, 15) + -1918615935) * -479895557;

                        try {
                            var4 += 2;
                            if ((-3003959160986573557L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 ^ 790656027));
                        } catch (NoSuchElementException var9) {
                            var3 = var2 ^ 790656027;
                        }
                        continue;
                    }
                    break;
                case 6:
                    if (var4 == -1534699322) {
                        int var91 = (Integer.rotateRight(1777463838 ^ var2, 16) - -659951395) * 1777463839;
                        var3 = (var2 ^ -43830357) + -1638789175 - -1638789175;
                        var91 = Integer.rotateLeft(-260189463 ^ var2, 17) + 597305714;
                        var91 = (int)(3661282272718678863L ^ var2 ^ 349173119580751951L);
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -344067089));
                        var91 = (Integer.rotateLeft(104413848 ^ var2, 3) + -984893533) * 104413849;
                        var3 = (var2 ^ 790656027) + 1382993688 - 1382993688;
                        continue;
                    }
                    break;
                case 7:
                    if (var4 == -356540777) {
                        int var87 = (Integer.rotateRight(1583453206 ^ var2, 14) - 1915653605) * 1583453207;
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1587771408));
                        var87 = Integer.rotateLeft(1072177092 ^ var2, 10) - -1049004041;
                        var3 = (var2 ^ 435419741) + 994238850 - 994238850;
                        var87 = Integer.rotateLeft(1558513029 ^ var2, 14) - 1142508118;
                        var87 = (int)(-7036967085312513201L ^ var2 ^ -6196808938802343554L);
                        var3 = (int)(var2 ^ 790656027 ^ 5019963786412742062L ^ 5019963786412742062L);
                        var4++;
                        continue;
                    }

                    if (var4 == -505533737) {
                        int var86 = (Integer.rotateRight(471176182 ^ var2, 6) - 1794804229) * 471176183;

                        try {
                            var4 += 2;
                            if ((-3838374606226115287L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = var2 ^ 790656027;
                        } catch (IllegalStateException var7) {
                            var3 = (var2 ^ 790656027) + -998376254 - -998376254;
                        }

                        var4 += 3;
                        continue;
                    }
                    break;
                case 8:
                    if (var4 == -1937065880) {
                        int var83 = (Integer.rotateLeft(1326413305 ^ var2, 12) + -1757616030) * 1326413305;
                        var83 = (int)(-8233182908235060401L ^ var2 ^ 5402211901490378410L);
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 790656027));
                        var83 = Integer.rotateRight(171377155 ^ var2, 4) + 1090968984;
                        var4 += 4;
                        continue;
                    }
                    break;
                case 9:
                    if (var4 == -1138143431) {
                        int var79 = Integer.rotateLeft(1033645996 ^ var2, 10) - 2051499279;
                        var3 = (var2 ^ -1355234371) + -1140663745 - -1140663745;
                        var79 = Integer.rotateLeft(-2006769719 ^ var2, 4) + -2007074670;
                        var79 = (int)(5391285891137596239L ^ var2 ^ -7018715870797416334L);
                        var3 = (int)(var2 ^ -969405518 ^ 2217673771231040879L ^ 2217673771231040879L);
                        var79 = Integer.rotateLeft(644659328 ^ var2, 7) + -1417152837;
                        var3 = var2 ^ 790656027 ^ 1302682666 ^ 1302682666;
                        continue;
                    }

                    if (var4 == 1203208873) {
                        int var77 = (Integer.rotateLeft(-534558667 ^ var2, 15) - 681794982) * -534558667;
                        var77 = (int)(2491024991614987087L ^ var2 ^ 3557987854082238706L);
                        var1 = var0 + (Integer.reverse(1112010352) ^ 242737702);

                        try {
                            var4 += 2;
                            if ((-1326924646186028147L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = var2 ^ -1169093710;
                        } catch (NoSuchElementException var13) {
                            var3 = var2 ^ -1169093710;
                        }

                        var4 += 5;
                        continue;
                    }

                    int var76 = Integer.rotateLeft(-1530896984 ^ var2, 7) + -139921773;
                    break;
                case 10:
                    if (var4 == -815448502) {
                        int var74 = Integer.rotateRight(-128403230 ^ var2, 18) + 387711641;
                        var3 = (var2 ^ -169912283) + 1605114774 - 1605114774;
                        var74 = Integer.rotateRight(1288657866 ^ var2, 12) + 1366932657;

                        try {
                            var4 += 3;
                            if ((-4254685060134995501L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 ^ 790656027));
                        } catch (NoSuchElementException var8) {
                            var3 = var2 ^ 790656027;
                        }
                        continue;
                    }
                    break;
                case 11:
                    if (var4 == 724776923) {
                        int var71 = Integer.rotateLeft(-1297465247 ^ var2, 9) + -1493472518;
                        var71 = (int)(8077468011261651791L ^ var2 ^ 2434339747053260256L);
                        if (var0 < Integer.rotateLeft(-868480976 ^ 721680335, 10)) {
                            try {
                                var4 -= 4;
                                if ((8025185758794168745L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = (var2 ^ -858991036) + 1846852489 - 1846852489;
                            } catch (IllegalStateException var12) {
                                var3 = Integer.reverse(Integer.reverse(var2 ^ -858991036));
                            }

                            var4 += 3;
                        } else {
                            var71 = (int)(2678814090038327800L ^ var2 ^ -2089269298196912245L);
                            var3 = var2 ^ -1031217933 ^ -129106079 ^ -129106079;
                            var4--;
                        }
                        continue;
                    }

                    if (var4 == 790656027) {
                        int var68 = Integer.rotateRight(-451372121 ^ var2, 15) - -1034389388;
                        if (var0 == null) {
                            var3 = Integer.reverse(Integer.reverse(var2 ^ 403509731));
                            var68 = (Integer.rotateLeft(47405489 ^ var2, 3) + 1542814634) * 47405489;
                            var68 = (int)(-4584110764350706865L ^ var2 ^ 1326454238720044306L);
                            var4--;
                        } else {
                            try {
                                var4 += 2;
                                if ((3833184413174561297L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = (int)(var2 ^ 1742269019 ^ 5152072012014197577L ^ 5152072012014197577L);
                            } catch (IllegalArgumentException var11) {
                                var3 = var2 ^ 1742269019;
                            }

                            var4 += 3;
                        }
                        continue;
                    }

                    if (var4 == 1742269019) {
                        int var64 = Integer.rotateLeft(-345493275 ^ var2, 16) - -2047112458;
                        var64 = (int)(3015897551696358223L ^ var2 ^ -4557498674439389596L);
                        if (var0 != 1313384327 - 1313385326) {
                            var64 = (int)(-3635844094782816189L ^ var2 ^ 4282522175067403972L);
                            var3 = var2 ^ -455372736 ^ 739405869 ^ 739405869;
                            var64 = (int)(-436301023056759043L ^ var2 ^ 1765199587302989362L);
                            var3 = Integer.reverse(Integer.reverse(var2 ^ 724776923));
                            var4 -= 3;
                        } else {
                            var3 = var2 ^ 403509731 ^ 534026127 ^ 534026127;
                            var4++;
                        }
                        continue;
                    }
                    break;
                case 12:
                    if (var4 == -1999254180) {
                        int var61 = (Integer.rotateRight(801280730 ^ var2, 8) + -856856671) * 801280731;
                        if (id_10699(var0) <= (id_10700(1122448156) ^ -952952606)) {
                            var61 = (int)(2038472250081649186L ^ var2 ^ -3882998410623347387L);
                            var3 = var2 ^ 1203208873 ^ -1123142954 ^ -1123142954;
                            var4 -= 4;
                        } else {
                            var61 = (int)(7382169633304982881L ^ var2 ^ -8852285691801542348L);
                            var3 = (int)(var2 ^ -858991036 ^ 8155889964757041449L ^ 8155889964757041449L);
                            var4--;
                        }
                        continue;
                    }
                    break;
                case 13:
                    if (var4 == -2072332739) {
                        int var60 = Integer.rotateLeft(1060853640 ^ var2, 10) + -1400031053;

                        try {
                            var4 += 5;
                            if ((-1449352819742448983L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = (int)(var2 ^ 790656027 ^ -3201029433345945187L ^ -3201029433345945187L);
                        } catch (UnsupportedOperationException var6) {
                            var3 = var2 ^ 790656027;
                        }

                        var4 -= 4;
                        continue;
                    }

                    if (var4 == 776350813) {
                        int var58 = (Integer.rotateRight(1863195062 ^ var2, 16) - 1997716549) * 1863195063;
                        var58 = (int)(-6725942083817985775L ^ var2 ^ -5481398716730120064L);
                        var3 = var2 ^ 790656027;
                        continue;
                    }

                    int var56 = (Integer.rotateLeft(1285981145 ^ var2, 12) + 1283954306) * 1285981145;
                    var56 = (int)(-8208885762845512881L ^ var2 ^ -6433247919239286279L);
                    break;
                case 14:
                    if (var4 == 1189708958) {
                        int var10000 = Integer.rotateRight(-1901713781 ^ var2, 4) + 1249659408;
                        var3 = (int)(var2 ^ -212014282 ^ 9215946976814837115L ^ 9215946976814837115L);
                        var10000 = Integer.rotateRight(1972476419 ^ var2, 17) + 1090471320;
                        var3 = (int)(var2 ^ -496717384 ^ -734300910741425295L ^ -734300910741425295L);
                        var10000 = (Integer.rotateRight(1238576058 ^ var2, 12) + -185603391) * 1238576059;
                        var3 = (var2 ^ 790656027) + 445865759 - 445865759;
                        var4 -= 5;
                        continue;
                    }
            }

            int var110 = (Integer.rotateLeft(-658217315 ^ var2, 14) - 1143344190) * -658217315;
            var110 = (int)(1906932082426571599L ^ var2 ^ 7795875103437855036L);
            var3 = (int)(var2 ^ 790656027 ^ -2941453426408281641L ^ -2941453426408281641L);
        }
    }

    public static int id_2341(int var0) {
        try {
            int var1 = 616763279;
            var1 = Integer.rotateLeft(var1 * 2125563535, 4) ^ -869144542;
            var1 = var0 ^ var1;
            int var2 = var1 ^ -1716634062;
            if ((var2 ^ var1) != -1716634062) {
                int var10000 = (-1116917315 ^ var1) + 347578619;
            }

            if ((387 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (var0 == -1) {
            return Integer.rotateLeft(-808277672 ^ 808609447, 21);
        } else {
            return var0 >= 0 && var0 <= 4 ? var0 - (-362616029 - -362616129) : var0;
        }
    }

    private static Object id_10697(Object var0) {
        int var1 = 1770494185;
        var1 = Integer.rotateLeft(var1 * 729360529, 18) ^ 1644478718;
        int var2 = var1 ^ -142281291;
        if ((var2 ^ var1) != -142281291) {
            int var10000 = (-1643942564 ^ var1) - 1058525962;
        }

        return Objects.requireNonNull(var0);
    }

    private static void id_10691(List var0, Cls_113 var1, Cls_015 var2) {
        int var3 = 560878097;
        var3 = Integer.rotateLeft(var3 * -817057995, 14) ^ -555880982;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        var3 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var3, 8);
        int var4 = var3 ^ -1501942148;
        if ((var4 ^ var3) != -1501942148) {
            int var10000 = (-2028700563 ^ var3) - 1072901097;
        }

        id_10694(var0, var1, var2);
    }

    private static int id_10700(int var0) {
        int var1 = -1126354317;
        var1 = Integer.rotateLeft(var1 * -823278067, 4) ^ -611667970;
        int var2 = var1 ^ 141257341;
        if ((var2 ^ var1) != 141257341) {
            int var10000 = (-1263118322 ^ var1) - -834672066;
        }

        return Integer.reverse(var0);
    }

    private static void id_10701(Cls_251 var0) {
        int var1 = -1922472697;
        var1 = Integer.rotateLeft(var1 * -1796714409, 3) ^ -1115496626;
        int var2 = var1 ^ 1541968145;
        if ((var2 ^ var1) != 1541968145) {
            int var10000 = (-696126442 ^ var1) + 830831130;
        }

        var0.id_5115();
    }

    private static void id_10695(Cls_709 var0, boolean var1) {
        int var2 = -873950991;
        var2 = Integer.rotateLeft(var2 * -1284134209, 15) ^ 924820543;
        var2 = (var1 ? 1 : 0) ^ var2;
        int var3 = var2 ^ -1566769266;
        if ((var3 ^ var2) != -1566769266) {
            int var10000 = (1769238399 ^ var2) - -967702336;
        }

        var0.id_5884(var1);
    }

    private static void id_10702(Cls_323 var0, boolean var1) {
        int var2 = -167173137;
        var2 = Integer.rotateLeft(var2 * 786640033, 21) ^ -2080684236;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 203710692;
        if ((var3 ^ var2) != 203710692) {
            int var10000 = (-97697013 ^ var2) + 609763980;
        }

        var0.id_1625(var1);
    }

    private static boolean id_10703(Cls_375 var0) {
        int var1 = Cls_355.id_6258(607704686);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1166973915;
        if ((var2 ^ var1) != 1166973915) {
            int var10000 = (Integer.rotateLeft(1639337397 ^ var1, 15) - -646903770) * 1639337397;
            var10000 = (int)(-6699980171697132721L ^ var1 ^ 4206506200423525336L);
        }

        return var0.Cls_128();
    }

    private static void Cls_499(Cls_059 var0, boolean var1) {
        int var2 = -143866925;
        var2 = Integer.rotateLeft(var2 * 804643235, 10) ^ -359739120;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 20);
        var2 = Integer.rotateRight((var1 ? 1 : 0) ^ var2, 11);
        int var3 = var2 ^ 415449401;
        if ((var3 ^ var2) != 415449401) {
            int var10000 = (-273710358 ^ var2) - -1081530937;
        }

        var0.id_5627(var1);
    }

    private static int id_10699(Integer var0) {
        int var1 = -1414028803;
        var1 = Integer.rotateLeft(var1 * -802548165, 23) ^ 178779614;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 3);
        int var2 = var1 ^ -607715038;
        if ((var2 ^ var1) != -607715038) {
            int var10000 = (1886429407 ^ var1) + 1127824685;
        }

        return var0;
    }

    private static String[] id_10693(String var0) {
        int var5 = Cls_355.id_6258(-1505471901);
        int var6 = var5 ^ 2091555985;
        if ((var6 ^ var5) != 2091555985) {
            int var10000 = (Integer.rotateRight(-621883662 ^ var5, 14) + -2025279863) * -621883661;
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

    private static boolean id_4678(Cls_059 var0) {
        int var1 = -1262616870;
        var1 = Integer.rotateLeft(var1 * 1648272779, 15) ^ 1452525211;
        int var2 = var1 ^ -192767807;
        if ((var2 ^ var1) != -192767807) {
            int var10000 = (1077896731 ^ var1) + 1153698898;
        }

        return var0.id_9547();
    }

    private static boolean id_2886(Cls_015 var0, Cls_113 var1) {
        int var2 = -780041145;
        var2 = Integer.rotateLeft(var2 * -732463325, 14) ^ 1977803155;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 19);
        int var3 = var2 ^ -2109572244;
        if ((var3 ^ var2) != -2109572244) {
            int var10000 = (1405353771 ^ var2) + 1370240471;
        }

        return var0.visible() && var1.id_1936();
    }

    private static void id_10291(Cls_059 var0) {
        int var1 = -731824833;
        var1 = Integer.rotateLeft(var1 * -86293839, 7) ^ 1594975345;
        int var2 = var1 ^ -1342299250;
        if ((var2 ^ var1) != -1342299250) {
            int var10000 = (2074025649 ^ var1) - 251346131;
        }

        var0.id_1204();
    }

    private static boolean id_9557(Cls_709 var0) {
        int var1 = -886326573;
        var1 = Integer.rotateLeft(var1 * -1640495703, 23) ^ -605176874;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 20);
        int var2 = var1 ^ 265202029;
        if ((var2 ^ var1) != 265202029) {
            int var10000 = (-991620162 ^ var1) - 1260626686;
        }

        return var0.id_5885();
    }

    public static void id_6666(List<Cls_211> var0) {
        int var11 = 1028177444;
        var11 = Integer.rotateLeft(var11 * 1336975891, 24) ^ 1065850366;
        var11 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var11;
        int var12 = var11 ^ 2122721075;
        if ((var12 ^ var11) != 2122721075) {
            int var10000 = (1137613079 ^ var11) + -1724214370;
        }

        for (Cls_211 var2 : var0) {
            if (var2 instanceof Cls_443 var3) {
                var3.id_7477();
                var3.id_7057().id_1625(id_3397(var3));
            } else if (var2 instanceof Cls_059 var4) {
                id_10291(var4);
                var4.Cls_060().id_1625(id_4678(var4));

                for (Cls_641 var14 : (List<Cls_641>)var4.Cls_276()) {
                    var14.id_9745().id_1625(var14.id_9548());
                }
            } else if (var2 instanceof Cls_709 var5) {
                var5.id_10507();
                id_9126(var5.id_5891(), id_9557(var5));

                for (Cls_375 var10 : var5.id_3175()) {
                    id_10702(var10.id_6430(), id_10703(var10));
                }
            } else if (var2 instanceof Cls_124 var6) {
                var6.id_2631();
            } else if (var2 instanceof Cls_825 var7) {
                var7.id_10704();
            } else if (var2 instanceof Cls_251 var8) {
                id_10701(var8);
            }
        }
    }

    private static void id_9126(Cls_323 var0, boolean var1) {
        int var2 = Cls_355.id_6258(1020255124);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateRight((var1 ? 1 : 0) ^ var2, 4);
        int var3 = var2 ^ 1762982913;
        if ((var3 ^ var2) != 1762982913) {
            int var10000 = (Integer.rotateLeft(1440425877 ^ var2, 13) - 1776773702) * 1440425877;
            var10000 = (int)(-7536341146112038065L ^ var2 ^ -1287885344968506622L);
        }

        var0.id_1625(var1);
    }
}
