package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import java.util.NoSuchElementException;
import net.minecraft.class_124;
import net.minecraft.class_2561;

public class Cls_676 {
    private static final int id_3807 = -697407292;
    private static final int id_7769 = -2004151531;
    private static final int id_10140 = -1783680074;
    private static final int Cls_641 = 1397375103;
    private static final int xwwjn68t1f2x = 343727488;
    private static final int qveieq8m = 2079510838;



    private static boolean id_10141(String var0, Object var1) {
        int var2 = Cls_616.id_5397(-695680488);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 25);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 5);
        int var3 = var2 ^ -429365073;
        if ((var3 ^ var2) != -429365073) {
            int var10000 = (Integer.rotateRight(820030135 ^ var2, 9) - -275625116) * 820030135;
        }

        return var0.equals(var1);
    }

    private static CallSite Cls_579(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1234062300;
            var15 = Integer.rotateLeft(var15 * 313695167, 28) ^ 1191926871;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 27);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -1404978758;
            if ((var16 ^ var15) != -1404978758) {
                int var10000 = (-439356826 ^ var15) - 1801271805;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_10140 ^ var1.hashCode()) + var5 + Cls_641 + var8 ^ id_10140, 18) + Cls_641);
            }

            String[] var9 = id_9963(new String(var7));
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

    private static String id_10142(String var0, int var1, int var2, int var3) {
        int var4 = Cls_616.id_5397(472519137);
        var4 = Integer.rotateLeft(var2 ^ var4, 23);
        var4 = Integer.rotateRight(var3 ^ var4, 12);
        int var5 = var4 ^ 904334717;
        if ((var5 ^ var4) != 904334717) {
            int var10000 = (Integer.rotateLeft(701308060 ^ var4, 8) - 338957855) * 701308061;
        }

        return id_7884(var0, var1, var2, var3);
    }

    private static List id_10143(Cls_041 var0) {
        int var1 = -1959135236;
        var1 = Integer.rotateLeft(var1 * -2119732863, 27) ^ 551558415;
        int var2 = var1 ^ -2135269504;
        if ((var2 ^ var1) != -2135269504) {
            int var10000 = (193177724 ^ var1) - -1190048840;
        }

        return var0.arguments();
    }

    private static void id_5299(Cls_142 var0) {
        int var1 = Cls_616.id_5397(18093759);
        int var2 = var1 ^ 1005185238;
        if ((var2 ^ var1) != 1005185238) {
            int var10000 = Integer.rotateLeft(989724265 ^ var1, 10) + 689925618;
            var10000 = (int)(-554135906767541425L ^ var1 ^ 6762298988956245327L);
        }

        var0.id_0827().id_0828(Cls_714::Cls_521);
    }

    private static int id_0556(int var0) {
        int var1 = Cls_616.id_5397(1557415504);
        var1 = var0 ^ var1;
        int var2 = var1 ^ 621933274;
        if ((var2 ^ var1) != 621933274) {
            int var10000 = Integer.rotateRight(2042999946 ^ var1, 18) + -1018266639;
        }

        return Integer.reverse(var0);
    }

    private static String id_7254(String var0, int var1, int var2, int var3) {
        int var4 = 2054472663;
        var4 = Integer.rotateLeft(var4 * -369283677, 4) ^ 295137853;
        var4 = Integer.rotateLeft(var2 ^ var4, 5);
        int var5 = var4 ^ 1161874360;
        if ((var5 ^ var4) != 1161874360) {
            int var10000 = (1060374639 ^ var4) - -675493320;
        }

        return id_7884(var0, var1, var2, var3);
    }

    private static String[] id_9963(String var0) {
        int var5 = 1918349774;
        var5 = Integer.rotateLeft(var5 * 372689629, 22) ^ 678559775;
        int var6 = var5 ^ -756087940;
        if ((var6 ^ var5) != -756087940) {
            int var10000 = (-1598508366 ^ var5) + 1162751009;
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

    public Cls_046 id_10144() {
        int var1 = 1779685505;
        var1 = Integer.rotateLeft(var1 * 1223409319, 23) ^ 1565828293;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ -145145508;
        if ((var2 ^ var1) != -145145508) {
            int var10000 = (-1656055331 ^ var1) - 2001465953;
        }

        return id_10145(Cls_104.id_0856("macro", this::id_10146));
    }

    private static CallSite iuzqorjbn(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ xwwjn68t1f2x ^ var1.hashCode()) + var5 + qveieq8m + var8 ^ xwwjn68t1f2x, 19) + qveieq8m
                );
            }

            String[] var9 = n0a75clleb7igx(new String(var7));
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

    private void id_10146(Cls_104 var1) {
        int var4 = 0;
        int var2 = -1262331756;
        var2 = Integer.rotateLeft(var2 * -885181415, 12) ^ -319924212;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 - -470267486 ^ -851766395 ^ -851766395;

        while (true) {
            var4 = var2 - var3;
            if (var4 == 864728039) {
                int var10000 = (Integer.rotateLeft(1720928784 ^ var2, 15) + 1882429227) * 1720928785;
                var3 = (int)(var2 - -383035656 ^ -5928738930146935625L ^ -5928738930146935625L);
                var10000 = (Integer.rotateRight(1310746903 ^ var2, 12) - 2051692804) * 1310746903;
                var3 = var2 - -470267486;
            } else if (var4 != -2108605095) {
                switch (var4) {
                    case -1606714581:
                        int var64 = Integer.rotateRight(-998897905 ^ var2, 11) - -827819508;
                        var3 = (int)(var2 - 1380104157 ^ 8291853555369488328L ^ 8291853555369488328L);
                        var64 = (Integer.rotateLeft(846924604 ^ var2, 9) - 558103423) * 846924605;

                        try {
                            var4 += 5;
                            if ((-4424105545998932673L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = var2 - -470267486 + -1881414131 - -1881414131;
                        } catch (UnsupportedOperationException var6) {
                            var3 = var2 - -470267486;
                        }

                        var4 += 3;
                        break;
                    case -1456601254:
                        int var62 = (Integer.rotateRight(267518039 ^ var2, 4) - -223630908) * 267518039;
                        var3 = var2 - -1209957812;
                        var62 = (Integer.rotateRight(-1404276681 ^ var2, 8) - -509659676) * -1404276681;

                        try {
                            var4++;
                            if ((3129366684269802369L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 - -470267486));
                        } catch (IllegalStateException var7) {
                            var3 = var2 - -470267486 ^ -1011084663 ^ -1011084663;
                        }

                        var4 -= 3;
                        break;
                    case -1180359399:
                        int var60 = (Integer.rotateLeft(335464080 ^ var2, 5) + 1882696363) * 335464081;
                        var60 = (int)(-5506227470834387049L ^ var2 ^ 2009577838361496314L);
                        var3 = var2 - -470267486 + -1927229989 - -1927229989;
                        var4 -= 3;
                        break;
                    case -1138248274:
                        int var57 = Integer.rotateRight(-2022940305 ^ var2, 3) - 1786604460;
                        var3 = Integer.reverse(Integer.reverse(var2 - 1276776377));
                        var57 = (Integer.rotateLeft(92714909 ^ var2, 3) - -1347560642) * 92714909;
                        var57 = (int)(-4092617985719211185L ^ var2 ^ -3589224754554854471L);

                        try {
                            var4 -= 5;
                            var3 = (int)(var2 - -470267486 ^ 6289643052986713725L ^ 6289643052986713725L);
                        } catch (NoSuchElementException var8) {
                            var3 = var2 - -470267486 + 1736083317 - 1736083317;
                        }
                        break;
                    case -791872105:
                        int var55 = (Integer.rotateLeft(1333617181 ^ var2, 12) - -1534295874) * 1333617181;
                        var55 = (int)(-8228133555703321777L ^ var2 ^ 7291471945172301390L);
                        Cls_834.id_0022();
                        throw null;
                    case -781266029:
                        int var52 = (Integer.rotateLeft(1022217620 ^ var2, 10) - 1697219623) * 1022217621;
                        var52 = (int)(3723544983241617720L ^ var2 ^ -7084458909769414008L);
                        var3 = var2 - -162366919 + -901304494 - -901304494;
                        var52 = (int)(-9123428841873399590L ^ var2 ^ -2383501954734969065L);
                        var3 = var2 - -470267486;
                        var4--;
                        break;
                    case -470267486:
                        int var49 = Integer.rotateLeft(1750013929 ^ var2, 16) + -1510898574;
                        var49 = (int)(-6125535597301535921L ^ var2 ^ -8153622976894797782L);
                        if (Cls_834.id_0021()) {
                            try {
                                if ((-4456157949402347725L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = var2 - 1218252395 + -233496418 - -233496418;
                            } catch (IllegalArgumentException var9) {
                                var3 = var2 - 1218252395 ^ -1164879029 ^ -1164879029;
                            }

                            var4 += 3;
                        } else {
                            var3 = (int)(var2 - 570802099 ^ -7662992502023551158L ^ -7662992502023551158L);
                            var49 = Integer.rotateLeft(-1039866552 ^ var2, 11) + -2097847565;
                            var3 = var2 - -791872105 ^ -24155109 ^ -24155109;
                        }
                        break;
                    case -458021176:
                        int var47 = (Integer.rotateRight(1004247327 ^ var2, 10) - 1140140540) * 1004247327;
                        var3 = var2 - 411848163;
                        var47 = Integer.rotateRight(-450053877 ^ var2, 15) + -993523824;
                        var3 = var2 - -470267486 + 1738695540 - 1738695540;
                        var4 += 2;
                        break;
                    case 208478361:
                        int var45 = (Integer.rotateRight(-1951501581 ^ var2, 4) + -293762392) * -1951501581;
                        var3 = var2 - -1475781636 ^ -2028728732 ^ -2028728732;
                        var45 = (Integer.rotateLeft(830850204 ^ var2, 9) - 59797023) * 830850205;

                        try {
                            var4 -= 5;
                            if ((1601175282778528209L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 - -470267486));
                        } catch (ArithmeticException var5) {
                            var3 = Integer.reverse(Integer.reverse(var2 - -470267486));
                        }
                        break;
                    case 995682396:
                        int var42 = (Integer.rotateLeft(1191261972 ^ var2, 11) - -1652340057) * 1191261973;
                        var3 = var2 - -669705315 + -362004199 - -362004199;
                        var42 = (Integer.rotateRight(1120949562 ^ var2, 11) + 462942529) * 1120949563;
                        var3 = Integer.reverse(Integer.reverse(var2 - 269186429));
                        var42 = Integer.rotateLeft(-1362543296 ^ var2, 8) + 784075259;
                        var3 = var2 - -470267486;
                        var4 -= 5;
                        break;
                    case 1218252395:
                        int var41 = Integer.rotateRight(481516586 ^ var2, 6) + 2115356753;
                        var1.WaypointsModule("commands.macro.description")
                            .id_0854("action", Cls_676::id_10147)
                            .id_0854("name", Cls_676::id_5299)
                            .id_0854("key", Cls_676::id_10148)
                            .id_0854("message", Cls_676::id_10149)
                            .id_0855(this::id_10150);
                        return;
                    case 1862436075:
                        int var38 = Integer.rotateRight(-495956306 ^ var2, 15) - 1878468173;
                        var3 = var2 - 1531077542 + 1288566150 - 1288566150;
                        var38 = Integer.rotateRight(1684365614 ^ var2, 15) - 748970957;
                        var3 = (int)(var2 - 1328737038 ^ -1924848280618361847L ^ -1924848280618361847L);
                        var38 = (Integer.rotateLeft(-1058414668 ^ var2, 11) - 1622128135) * -1058414667;
                        var3 = Integer.reverse(Integer.reverse(var2 - -470267486));
                        break;
                    default:
                        int var37 = (Integer.rotateLeft(500557688 ^ var2, 6) + -1589336381) * 500557689;
                        var3 = Integer.reverse(Integer.reverse(var2 - -470267486));
                }
            } else {
                int var66 = (Integer.rotateRight(1027383031 ^ var2, 10) - 1857347364) * 1027383031;
                var66 = (int)(5551922396224534735L ^ var2 ^ 3851354265355892681L);
                var3 = (int)(var2 - 291721418 ^ -8537672851090969428L ^ -8537672851090969428L);
                var66 = (int)(786267748311910922L ^ var2 ^ 4162192777661364227L);
                var3 = var2 - -470267486 + -929250077 - -929250077;
                var4 += 3;
            }
        }
    }

    private void id_10150(Cls_041 var1) {
        int var11 = 1859789629;
        var11 = Integer.rotateLeft(var11 * -1024801395, 10) ^ -1458718549;
        var11 = System.identityHashCode(this) ^ var11;
        int var12 = var11 ^ 804382173;
        if ((var12 ^ var11) != 804382173) {
            int var10000 = (1093388000 ^ var11) + -99233974;
        }

        String var2 = (String)id_10151(var1).get(0);
        String var3 = (String)Cls_700(var1).get(1);
        String var4 = (String)var1.arguments().get(2);
        List var5 = (List)id_10143(var1).get(3);
        Cls_343 var6 = Cls_343.Cls_342();
        String var7 = var2.toLowerCase();
        byte var8 = -1;
        switch (id_6313(var7)) {
            case -934610812:
                if (var7.equals("remove")) {
                    var8 = 1;
                }
                break;
            case 96417:
                if (var7.equals("add")) {
                    var8 = 0;
                }
                break;
            case 3322014:
                if (var7.equals("list")) {
                    var8 = 3;
                }
                break;
            case 94746189:
                if (id_10141(var7, "clear")) {
                    var8 = 2;
                }
        }

        switch (var8) {
            case 0:
                if (var3 == null || var4 == null || var5 == null || var5.isEmpty()) {
                    id_0847.id_0850(class_2561.method_30163(id_10152("Usage: .macro", " add <name> <k").concat("ey> <message>")));
                    return;
                }

                int var9 = Cls_119.id_0940(var4);
                if (var9 == -1) {
                    id_0847.id_0850(class_2561.method_30163("Key " + var4 + " not found!"));
                    return;
                }

                if (id_10153(var6, var3)) {
                    id_10154(
                        class_2561.method_30163(
                            id_10155(
                                "防鰮駏ꂉ钯麇靂ꅁ镈鳢驢鿒鐲鷔预ꊬᚊᬑᤱ•ᓫṿម≱ᗈᲗ᪬\u1f16ፋᴚ\u181e\ue2ef홠\udbd5\uda67\ue0e9풚\udee6",
                                id_0273(695706458) ^ 1262993029,
                                Integer.rotateLeft(-1831120623 ^ 1972564095, 5),
                                Integer.reverse(1899586377) ^ -1729443934
                            )
                        )
                    );
                    return;
                }

                String var10 = String.join(" ", var5);
                var6.Cls_457(var3, var10, var9);
                id_0847.id_0848(class_2561.method_30163("Added macro named " + var3 + " with button " + var4 + " with command " + var10));
                break;
            case 1:
                if (var3 == null) {
                    id_0847.id_0850(
                        class_2561.method_30163(
                            id_7254(
                                "妑恮困子圾愜哞廼媝忽噦尛塎抯卉崳\ud947\ue16d횦\udb91ힵ\ue235퐉\ude7e\udafe\udf53핤",
                                id_3359(-890526371) ^ -1661735954,
                                -132687226 + -1763305768,
                                1351091635 - 1180412551
                            )
                        )
                    );
                    return;
                }

                if (!id_10156(var6, var3)) {
                    id_0847.id_0850(class_2561.method_30163("Macro with name '" + var3 + "' not found!"));
                    return;
                }

                var6.id_6115(var3);
                id_9851(class_2561.method_30163("Macro " + var3 + " was successfully deleted!"));
                break;
            case 2:
                id_10157(var6);
                id_0847.id_0848(
                    class_2561.method_30163(
                        id_7884("絗瓗芋瞁箐疵耿穚绥獍腓祸糒", Integer.rotateLeft(-22853813 ^ -2076825993, 4), id_0556(-902182504) ^ -1017449767, id_10158(864518647) ^ -441599264)
                            .concat("re deleted.")
                    )
                );
                break;
            case 3:
                if (var6.id_6104().isEmpty()) {
                    id_0847.id_0848(
                        id_10159(
                            id_10160(
                                "List",
                                id_7884(
                                    "\ue051\uda79\udbd7훆\ue2af\ud89a\udd5f팗\udf44",
                                    id_10161(2088614226) ^ 150185729,
                                    -1952200841 - -1790056709,
                                    Integer.rotateLeft(-298482260 ^ -349984710, 1)
                                )
                            )
                        )
                    );
                    return;
                }

                id_10162(var6).forEach(Cls_676::id_10163);
        }
    }

    private static void id_10163(Cls_800 var0) {
        try {
            int var1 = 908988160;
            var1 = Integer.rotateLeft(var1 * 880887763, 26) ^ 1613949988;
            var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 6);
            int var2 = var1 ^ 59176389;
            if ((var2 ^ var1) != 59176389) {
                int var10000 = (900266693 ^ var1) - -1189750841;
            }

            if ((966 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        id_0847.id_0848(
            class_2561.method_30163(
                "Name: "
                    + class_124.field_1080
                    + var0.getName()
                    + class_124.field_1070
                    + ", Command: "
                    + class_124.field_1080
                    + var0.id_4801()
                    + class_124.field_1070
                    + ", Button: "
                    + class_124.field_1080
                    + Cls_119.id_0944(var0.id_6111())
            )
        );
    }

    private static void id_10154(class_2561 var0) {
        int var1 = 424249658;
        var1 = Integer.rotateLeft(var1 * -1236945619, 22) ^ 553104077;
        int var2 = var1 ^ 1057938431;
        if ((var2 ^ var1) != 1057938431) {
            int var10000 = (642208453 ^ var1) - -1122949471;
        }

        id_0847.id_0850(var0);
    }

    private static int id_0273(int var0) {
        int var1 = -1399471125;
        var1 = Integer.rotateLeft(var1 * 1262220775, 22) ^ 1166333676;
        int var2 = var1 ^ 904403651;
        if ((var2 ^ var1) != 904403651) {
            int var10000 = (-1719805656 ^ var1) - -1172701995;
        }

        return Integer.reverse(var0);
    }

    private static void id_10157(Cls_343 var0) {
        int var1 = -1406176016;
        var1 = Integer.rotateLeft(var1 * -814179185, 14) ^ -1106556254;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -159284786;
        if ((var2 ^ var1) != -159284786) {
            int var10000 = (1521415486 ^ var1) + -355346831;
        }

        var0.id_6114();
    }

    private static void id_10147(Cls_142 var0) {
        try {
            int var1 = 2009174958;
            var1 = Integer.rotateLeft(var1 * 451438503, 9) ^ 662389809;
            int var2 = var1 ^ 2014180466;
            if ((var2 ^ var1) != 2014180466) {
                int var10000 = (265054172 ^ var1) + 1411884934;
            }

            if ((817 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        var0.id_0831("add", "remove", "clear", "list");
    }

    private static void id_10148(Cls_142 var0) {
        int var1 = -1185189666;
        var1 = Integer.rotateLeft(var1 * -1632125033, 23) ^ 475495233;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 243812154;
        if ((var2 ^ var1) != 243812154) {
            int var10000 = (-1210894364 ^ var1) + -1939868138;
        }

        var0.id_0827().id_0828(Cls_714::Cls_521);
    }

    private static String id_7884(String var0, int var1, int var2, int var3) {
        int var6 = -863930614;
        var6 = Integer.rotateLeft(var6 * -168375193, 19) ^ 24313002;
        var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 18);
        int var7 = var6 ^ 1212008258;
        if ((var7 ^ var6) != 1212008258) {
            int var10000 = (-2068008888 ^ var6) + -1467078669;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1796038968) + var2 ^ var5 * -439349031) ^ id_3807) + id_7769);
        }

        return new String(var4);
    }

    private static boolean id_10156(Cls_343 var0, String var1) {
        int var2 = Cls_616.id_5397(-1370501591);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 29);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1136614521;
        if ((var3 ^ var2) != 1136614521) {
            int var10000 = (Integer.rotateLeft(-303001008 ^ var2, 16) + -729852181) * -303001007;
        }

        return var0.id_3850(var1);
    }

    private static String id_10164(String var0, int var1, int var2, int var3) {
        int var4 = -352835490;
        var4 = Integer.rotateLeft(var4 * -597514609, 4) ^ 1252722460;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 26);
        var4 = var3 ^ var4;
        int var5 = var4 ^ -1609626956;
        if ((var5 ^ var4) != -1609626956) {
            int var10000 = (1257710314 ^ var4) + -2118416897;
        }

        return id_7884(var0, var1, var2, var3);
    }

    private static String id_10155(String var0, int var1, int var2, int var3) {
        int var4 = -1800696069;
        var4 = Integer.rotateLeft(var4 * 866270273, 14) ^ -466988330;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 22);
        var4 = var1 ^ var4;
        int var5 = var4 ^ 684657093;
        if ((var5 ^ var4) != 684657093) {
            int var10000 = (-1134262466 ^ var4) + 1967717603;
        }

        return id_7884(var0, var1, var2, var3);
    }

    private static String id_10165(String var0, int var1, int var2, int var3) {
        int var4 = -458721178;
        var4 = Integer.rotateLeft(var4 * -1005393369, 19) ^ 1625282709;
        var4 = var1 ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ 1882068263;
        if ((var5 ^ var4) != 1882068263) {
            int var10000 = (-1803129535 ^ var4) - 408136353;
        }

        return id_7884(var0, var1, var2, var3);
    }

    private static boolean id_10153(Cls_343 var0, String var1) {
        int var2 = -522858494;
        var2 = Integer.rotateLeft(var2 * -765236557, 27) ^ 465456635;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 13);
        int var3 = var2 ^ -262494785;
        if ((var3 ^ var2) != -262494785) {
            int var10000 = (277837245 ^ var2) - -1552179002;
        }

        return var0.id_3850(var1);
    }

    private static String id_10152(String var0, String var1) {
        int var2 = 707908372;
        var2 = Integer.rotateLeft(var2 * -404463925, 27) ^ -486365019;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1540364613;
        if ((var3 ^ var2) != -1540364613) {
            int var10000 = (-1910622801 ^ var2) + 823953261;
        }

        return var0.concat(var1);
    }

    private static int id_10158(int var0) {
        int var1 = -1498368038;
        var1 = Integer.rotateLeft(var1 * 610954815, 25) ^ -255765882;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -1662551586;
        if ((var2 ^ var1) != -1662551586) {
            int var10000 = (978832900 ^ var1) - -1439737736;
        }

        return Integer.reverse(var0);
    }

    private static String id_10160(String var0, String var1) {
        int var2 = -411624953;
        var2 = Integer.rotateLeft(var2 * 743948243, 4) ^ 916671652;
        int var3 = var2 ^ 1309906885;
        if ((var3 ^ var2) != 1309906885) {
            int var10000 = (-1453027902 ^ var2) + -458954341;
        }

        return var0.concat(var1);
    }

    private static List id_10151(Cls_041 var0) {
        int var1 = -1440952206;
        var1 = Integer.rotateLeft(var1 * 1871972291, 9) ^ 804259723;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1286468944;
        if ((var2 ^ var1) != -1286468944) {
            int var10000 = (424598210 ^ var1) + -543505675;
        }

        return var0.arguments();
    }

    private static class_2561 id_10159(String var0) {
        int var1 = -167202527;
        var1 = Integer.rotateLeft(var1 * -306967971, 3) ^ 1448242478;
        int var2 = var1 ^ 123590962;
        if ((var2 ^ var1) != 123590962) {
            int var10000 = (-246061037 ^ var1) - 1810938005;
        }

        return class_2561.method_30163(var0);
    }

    private static List<Cls_800> id_10162(Cls_343 var0) {
        int var1 = 2113652764;
        var1 = Integer.rotateLeft(var1 * -2059121329, 13) ^ -1941305724;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 29);
        int var2 = var1 ^ -1850234338;
        if ((var2 ^ var1) != -1850234338) {
            int var10000 = (-330538494 ^ var1) + 1351710761;
        }

        return var0.id_6104();
    }

    private static void id_10149(Cls_142 var0) {
        try {
            int var1 = -1677896478;
            var1 = Integer.rotateLeft(var1 * 753105935, 13) ^ -384277903;
            int var2 = var1 ^ -1895803925;
            if ((var2 ^ var1) != -1895803925) {
                int var10000 = (352126729 ^ var1) + 649218893;
            }

            if ((370 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        var0.id_0827().id_2812().id_0828(Cls_714::Cls_521);
    }

    private static int id_10161(int var0) {
        int var1 = Cls_616.id_5397(2076118503);
        var1 = Integer.rotateRight(var0 ^ var1, 16);
        int var2 = var1 ^ -1624430869;
        if ((var2 ^ var1) != -1624430869) {
            int var10000 = Integer.rotateLeft(-460182772 ^ var1, 15) - -1307519569;
        }

        return Integer.reverse(var0);
    }

    private static List Cls_700(Cls_041 var0) {
        int var1 = -1998442397;
        var1 = Integer.rotateLeft(var1 * 6377879, 19) ^ 286280498;
        int var2 = var1 ^ -785101664;
        if ((var2 ^ var1) != -785101664) {
            int var10000 = (1507228867 ^ var1) + -1212202532;
        }

        return var0.arguments();
    }

    private static Cls_046 id_10145(Cls_104 var0) {
        int var1 = 127553799;
        var1 = Integer.rotateLeft(var1 * -75201427, 17) ^ -1109857917;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 24);
        int var2 = var1 ^ 28207737;
        if ((var2 ^ var1) != 28207737) {
            int var10000 = (104086398 ^ var1) - -876818985;
        }

        return var0.id_0839();
    }

    private static int id_3359(int var0) {
        int var1 = -1322354572;
        var1 = Integer.rotateLeft(var1 * 1784666921, 6) ^ 674755864;
        int var2 = var1 ^ -1962439744;
        if ((var2 ^ var1) != -1962439744) {
            int var10000 = (975827892 ^ var1) - 1012165605;
        }

        return Integer.reverse(var0);
    }

    private static int id_6313(String var0) {
        int var1 = -1484641198;
        var1 = Integer.rotateLeft(var1 * 62586063, 18) ^ 1908926798;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -465646400;
        if ((var2 ^ var1) != -465646400) {
            int var10000 = (1136451730 ^ var1) - -1306944816;
        }

        return var0.hashCode();
    }

    private static void id_9851(class_2561 var0) {
        int var1 = -1344319302;
        var1 = Integer.rotateLeft(var1 * 1317368119, 28) ^ 944611791;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -141930240;
        if ((var2 ^ var1) != -141930240) {
            int var10000 = (1481966010 ^ var1) + 814386345;
        }

        id_0847.id_0848(var0);
    }

    private static String[] n0a75clleb7igx(String var0) {
        return var0.split("\b\u001b", -1);
    }
}
