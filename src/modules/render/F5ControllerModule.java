package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_3532;
import net.minecraft.class_746;

@ModuleInfo(name = "F5 Controller", category = ModuleCategory.Cls_213, desc = "Smooth third-person camera")
public class F5ControllerModule extends ModuleBase {
    private static F5ControllerModule id_1413;
    private final Cls_575 id_1414 = new Cls_575(this, "Animatio".concat("n Type"));
    private final Cls_743 id_1415 = new Cls_743(this.id_1414, "Smooth").id_1416();
    private final Cls_743 id_1417 = new Cls_743(this.id_1414, "Bounce");
    private final Cls_743 id_1418 = new Cls_743(this.id_1414, "Elastic");
    private final Cls_743 id_1419 = new Cls_743(this.id_1414, "EaseOut");
    private final Cls_743 Cls_289 = new Cls_743(this.id_1414, "EaseInOut");
    private final Cls_366 id_1420 = new Cls_366(this, "Distanc".concat("e Speed"))
        .id_0154(Float.intBitsToFloat(-1735540002 - 1550445524))
        .id_0155(Float.intBitsToFloat(-784775945 + 1841740553))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-1140319041 ^ 855697789, 2)))
        .id_0157(Float.intBitsToFloat(-1539800534 - 1718334813));
    private final Cls_366 id_0289 = new Cls_366(this, "Rotatio".concat("n Smoothness"))
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(-926340943 ^ 1200947265, 22)))
        .id_0155(Float.intBitsToFloat(Integer.reverse(917860050) ^ 1953934700))
        .id_0156(Float.intBitsToFloat(-1651689677 - 1634295849))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-2086725026 ^ -1330881123, 19)));
    private final Cls_366 id_1421 = new Cls_366(this, "Camera Di".concat("stance"))
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(268906324 ^ 1361522516))
        .id_0156(Float.intBitsToFloat(1382282444 + -345450495))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(79787477 ^ 13465045, 4)));
    private final Cls_214 id_1422 = new Cls_214(this, "Smooth R".concat("otation")).id_0305(true);
    private final Cls_214 id_1423 = new Cls_214(this, "Smooth Distance").id_0305(true);
    private final Cls_214 id_1424 = new Cls_214(this, "Crouch".concat(" Animation")).id_0305(true);
    private final Cls_366 id_1425 = new Cls_366(this, "Crouch Height", this::id_1426)
        .id_0154(Float.intBitsToFloat(722462218 ^ 381889223))
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(Integer.reverse(-2101051372) ^ 365817740))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(18444294 ^ 18264070, 10)));
    private final Cls_214 id_1427 = new Cls_214(this, "Jump Animation").id_0305(true);
    private final Cls_366 id_1428 = new Cls_366(this, "Jump Strength", this::Cls_308)
        .id_0154(Float.intBitsToFloat(-680110326 - -1737074934))
        .id_0155(Float.intBitsToFloat(-346771671 - -1430999255))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-1426430149) ^ -517303400))
        .id_0157(2.0F);
    private final Cls_366 id_1429 = new Cls_366(this, "Animation".concat(" Speed"))
        .id_0154(Float.intBitsToFloat(Integer.reverse(-1761402874) ^ 1546065891))
        .id_0155(Float.intBitsToFloat(-1272264345 + -1972449229))
        .id_0156(Float.intBitsToFloat(-958343545 + 1967325315))
        .id_0157(Float.intBitsToFloat(-542988094 - -1579820043));
    private float id_1430;
    private float id_1431;
    private float Cls_626;
    private float id_1432;
    private float id_1433;
    private float id_1434;
    private float id_1435;
    private float id_1436;
    private boolean Cls_549;
    private boolean FireFlyModule = true;
    private final Cls_255<Cls_024> id_1437 = this::id_1438;
    private static final int id_1439 = -332590225;
    private static final int id_1440 = 659829590;
    private static final int id_1441 = -268763553;
    private static final int id_1442 = -726743643;
    private static final int r12zk79pl = 1696877080;
    private static final int riasspji8t = -1846216196;

    public F5ControllerModule() {
        id_1413 = this;
    }



    @Override
    public void nt() {
        int var3 = 0;
        int var1 = 1720257965;
        var1 = Integer.rotateLeft(var1 * 296639797, 10) ^ -1156082084;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = (int)(var1 ^ 37002755 ^ 2714332536803900754L ^ 2714332536803900754L);

        while (true) {
            var3 = var2 ^ var1;
            if (var3 == -1432523752) {
                int var10000 = (Integer.rotateLeft(-1659824136 ^ var1, 6) + 158303811) * -1659824135;
                var2 = (var1 ^ 38952391) + 942532010 - 942532010;
                var10000 = (Integer.rotateLeft(99603224 ^ var1, 3) + -1134022877) * 99603225;
                var2 = (var1 ^ -1392748340) + 760847964 - 760847964;
                var10000 = (Integer.rotateRight(600793695 ^ var1, 7) - 1517979836) * 600793695;
                var2 = var1 ^ 37002755 ^ 1286834347 ^ 1286834347;
                var3 -= 2;
            } else if (var3 != 472158440) {
                int var49 = (Integer.rotateRight(2043960478 ^ var1, 18) - -988490147) * 2043960479;
                if (var3 == -1983921670) {
                    var49 = (Integer.rotateRight(-818430785 ^ var1, 12) - 471693916) * -818430785;
                    return;
                }

                switch (var3) {
                    case -1571501640:
                        var49 = (Integer.rotateRight(252915550 ^ var1, 4) - -676308067) * 252915551;
                        var2 = var1 ^ -1186235246 ^ -776092313 ^ -776092313;
                        var49 = Integer.rotateRight(1367713418 ^ var1, 13) + -477312527;
                        var49 = (int)(8230373639324833227L ^ var1 ^ -5827897783944656479L);
                        var2 = (int)(var1 ^ 1798174634 ^ 6406831699666561021L ^ 6406831699666561021L);
                        var49 = (int)(-8430543763883619413L ^ var1 ^ -6968484683177739312L);
                        var2 = var1 ^ 37002755 ^ -1106908330 ^ -1106908330;
                        var3 -= 5;
                        break;
                    case -1424208459:
                        var49 = (Integer.rotateRight(812693810 ^ var1, 9) + -503051191) * 812693811;

                        try {
                            var3 += 5;
                            if ((-5612635747789573349L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = var1 ^ 37002755 ^ -853300199 ^ -853300199;
                        } catch (ArithmeticException var6) {
                            var2 = var1 ^ 37002755 ^ -867998031 ^ -867998031;
                        }

                        var3 += 5;
                        break;
                    case -1355731629:
                        var49 = (Integer.rotateRight(1199587615 ^ var1, 11) - -1394245124) * 1199587615;
                        if (mc.field_1690 == null) {
                            var2 = (var1 ^ -1983921670) + 258556462 - 258556462;
                            var3 -= 3;
                        } else {
                            var2 = (var1 ^ 1440765989) + 1100931993 - 1100931993;
                            var49 = Integer.rotateRight(268143651 ^ var1, 4) + -204236936;
                            var3 -= 3;
                        }
                        break;
                    case -1352629576:
                        var49 = Integer.rotateRight(1411174382 ^ var1, 13) - 869977357;

                        try {
                            if ((1887519760843064287L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = var1 ^ 37002755;
                        } catch (IllegalStateException var4) {
                            var2 = var1 ^ 37002755;
                        }
                        break;
                    case -1328959038:
                        var49 = Integer.rotateLeft(724887968 ^ var1, 8) + 1069935003;
                        var2 = var1 ^ 1103507284;
                        var49 = (Integer.rotateRight(175079378 ^ var1, 4) + 1205737897) * 175079379;

                        try {
                            var2 = var1 ^ 37002755;
                        } catch (UnsupportedOperationException var11) {
                            var2 = (int)(var1 ^ 37002755 ^ -5189084292651319669L ^ -5189084292651319669L);
                        }
                        break;
                    case -1081669849:
                        var49 = (Integer.rotateRight(-1820477773 ^ var1, 5) + -526991640) * -1820477773;

                        try {
                            var3 += 4;
                            var2 = var1 ^ 37002755;
                        } catch (NoSuchElementException var12) {
                            var2 = (int)(var1 ^ 37002755 ^ -618417877252815630L ^ -618417877252815630L);
                        }

                        var3 -= 2;
                        break;
                    case -582882822:
                        var49 = Integer.rotateRight(1079079906 ^ var1, 11) + -835016807;
                        var2 = (int)(var1 ^ -1374627115 ^ -3824821693452350139L ^ -3824821693452350139L);
                        var49 = (Integer.rotateRight(-1891066790 ^ var1, 4) + 1579716129) * -1891066789;

                        try {
                            var3--;
                            if ((-1229043189977411587L ^ var1 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var2 = (var1 ^ 37002755) + 1241578741 - 1241578741;
                        } catch (IllegalArgumentException var8) {
                            var2 = (int)(var1 ^ 37002755 ^ -4950634697752993001L ^ -4950634697752993001L);
                        }

                        var3 += 2;
                        break;
                    case -316256535:
                        var49 = Integer.rotateRight(2031938090 ^ var1, 18) + -1361184175;

                        try {
                            if ((-4479249295034814775L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = var1 ^ 37002755;
                        } catch (IllegalStateException var13) {
                            var2 = (int)(var1 ^ 37002755 ^ 2900630402015092110L ^ 2900630402015092110L);
                        }

                        var3++;
                        break;
                    case -197249615:
                        var49 = Integer.rotateLeft(2067244553 ^ var1, 18) + -266683822;
                        var49 = (int)(-5078643984690779313L ^ var1 ^ -1362194738820096293L);
                        this.id_1443();
                        this.Cls_549 = true;

                        try {
                            var3 += 4;
                            if ((-8151841826334308101L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = Integer.reverse(Integer.reverse(var1 ^ -1983921670));
                        } catch (IllegalStateException var16) {
                            var2 = var1 ^ -1983921670 ^ 1049153597 ^ 1049153597;
                        }

                        var3 -= 5;
                        break;
                    case 37002755:
                        var49 = Integer.rotateRight(-671422197 ^ var1, 13) + 733992848;
                        this.FireFlyModule = true;
                        this.Cls_549 = false;
                        if (mc.field_1724 == null) {
                            try {
                                var3++;
                                if ((-6592253285648512969L ^ var1 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var2 = var1 ^ -1983921670 ^ -1782226940 ^ -1782226940;
                            } catch (IllegalStateException var14) {
                                var2 = var1 ^ -1983921670 ^ 402659256 ^ 402659256;
                            }
                        } else {
                            var49 = (int)(4386355399449271219L ^ var1 ^ 1192654725082895471L);
                            var2 = (var1 ^ -1355731629) + -2035037254 - -2035037254;
                        }
                        break;
                    case 214974845:
                        var49 = Integer.rotateRight(192441891 ^ var1, 4) + 1743975800;
                        var2 = (var1 ^ 1995516163) + -1441806268 - -1441806268;
                        var49 = (Integer.rotateLeft(-1904224455 ^ var1, 4) + 1171828514) * -1904224455;
                        var49 = (int)(5534212575863302991L ^ var1 ^ 1114785056233698379L);

                        try {
                            var3 += 4;
                            if ((1547750248420071275L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = (int)(var1 ^ 37002755 ^ -1211774671434645680L ^ -1211774671434645680L);
                        } catch (UnsupportedOperationException var10) {
                            var2 = (int)(var1 ^ 37002755 ^ -5855419260722777993L ^ -5855419260722777993L);
                        }

                        var3 += 3;
                        break;
                    case 493975638:
                        var49 = Integer.rotateRight(-356182486 ^ var1, 16) + 1916489297;
                        var2 = (int)(var1 ^ 880146695 ^ -8439439621893348167L ^ -8439439621893348167L);
                        var49 = (Integer.rotateRight(-707698766 ^ var1, 13) + -390580791) * -707698765;
                        var2 = (var1 ^ 37002755) + -643993935 - -643993935;
                        var3 += 5;
                        break;
                    case 623079589:
                        var49 = (Integer.rotateRight(36638810 ^ var1, 3) + 1209047585) * 36638811;
                        var49 = (int)(3176341481459599763L ^ var1 ^ -4751328623384726024L);
                        var2 = var1 ^ 37002755;
                        var3 -= 4;
                        break;
                    case 1009686811:
                        var49 = Integer.rotateLeft(831511565 ^ var1, 9) - 80299214;
                        var49 = (int)(-919453197761451185L ^ var1 ^ 1806087599035009963L);

                        try {
                            var3 -= 5;
                            var2 = (int)(var1 ^ 37002755 ^ -7848867448451239753L ^ -7848867448451239753L);
                        } catch (ArithmeticException var9) {
                            var2 = var1 ^ 37002755;
                        }
                        break;
                    case 1286814506:
                        var49 = Integer.rotateRight(557881198 ^ var1, 7) - 187692429;

                        try {
                            var2 = var1 ^ 37002755;
                        } catch (IllegalArgumentException var7) {
                            var2 = (var1 ^ 37002755) + -1683570191 - -1683570191;
                        }

                        var3 -= 3;
                        break;
                    case 1440765989:
                        var49 = Integer.rotateLeft(-713668667 ^ var1, 13) - -575647722;
                        var49 = (int)(1712751010337057615L ^ var1 ^ 3350822271223169624L);
                        if (!mc.field_1690.method_31044().method_31034()) {
                            var49 = (int)(3658944557710525844L ^ var1 ^ -6912987024831035297L);
                            var2 = Integer.reverse(Integer.reverse(var1 ^ -197249615));
                            var3++;
                        } else {
                            try {
                                var3 += 3;
                                if ((5434870234091095039L ^ var1 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var2 = var1 ^ -1983921670 ^ 1140756879 ^ 1140756879;
                            } catch (NoSuchElementException var15) {
                                var2 = Integer.reverse(Integer.reverse(var1 ^ -1983921670));
                            }
                        }
                        break;
                    default:
                        var49 = (Integer.rotateRight(956604914 ^ var1, 10) + -336774263) * 956604915;
                        var2 = var1 ^ 37002755 ^ 837601152 ^ 837601152;
                }
            } else {
                int var83 = Integer.rotateRight(-995300598 ^ var1, 11) + -716302991;
                var2 = (int)(var1 ^ -432361359 ^ -6656929416995323833L ^ -6656929416995323833L);
                var83 = Integer.rotateLeft(-731086716 ^ var1, 13) - -1115607241;

                try {
                    var3 += 4;
                    var2 = var1 ^ 37002755 ^ 2620233 ^ 2620233;
                } catch (NoSuchElementException var5) {
                    var2 = (var1 ^ 37002755) + -447302937 - -447302937;
                }

                var3 -= 5;
            }
        }
    }

    @Override
    public void nc() {
        int var3 = 0;
        int var1 = 828901086;
        var1 = Integer.rotateLeft(var1 * -1070411583, 15) ^ 1438685344;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 520715493 ^ -324900065)));

        while (true) {
            var3 = Integer.reverse(var2) ^ var1 ^ -324900065;
            if (var3 > -912429046) {
                if (var3 > 520715493) {
                    if (var3 > 840165547) {
                        if (var3 == 1263015122) {
                            int var33 = (Integer.rotateLeft(458316144 ^ var1, 6) + 1396143051) * 458316145;

                            try {
                                if ((5568560982912565865L ^ var1 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var2 = Integer.reverse(var1 ^ 520715493 ^ -324900065);
                            } catch (NoSuchElementException var5) {
                                var2 = Integer.reverse(var1 ^ 520715493 ^ -324900065);
                            }

                            var3 += 2;
                            continue;
                        }

                        if (var3 == 1761683230) {
                            int var10000 = Integer.rotateRight(-1300123062 ^ var1, 9) + -1575864783;
                            var2 = Integer.reverse(var1 ^ -389584049 ^ -324900065);
                            var10000 = (Integer.rotateRight(-1049503717 ^ var1, 11) + 1898367616) * -1049503717;
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 520715493 ^ -324900065)));
                            var3 -= 4;
                            continue;
                        }
                    } else {
                        if (var3 == 667758580) {
                            int var36 = (Integer.rotateLeft(723053273 ^ var1, 8) + 1013059458) * 723053273;
                            var36 = (int)(-1609398170120033457L ^ var1 ^ 8410616452573855365L);
                            var2 = (int)(Integer.reverse(var1 ^ 806848266 ^ -324900065) ^ 1054532962523545009L ^ 1054532962523545009L);
                            var36 = Integer.rotateLeft(-2013724896 ^ var1, 3) + 2072282139;

                            try {
                                var3 += 5;
                                if ((-5204576356584706955L ^ var1 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 520715493 ^ -324900065)));
                            } catch (IllegalStateException var4) {
                                var2 = (int)(Integer.reverse(var1 ^ 520715493 ^ -324900065) ^ 5149362949817858170L ^ 5149362949817858170L);
                            }

                            var3 -= 2;
                            continue;
                        }

                        if (var3 == 840165547) {
                            int var34 = (Integer.rotateRight(-86293741 ^ var1, 18) + 1693105800) * -86293741;
                            var2 = Integer.reverse(var1 ^ 520715493 ^ -324900065);
                            var34 = (Integer.rotateRight(639753054 ^ var1, 7) - -1569247331) * 639753055;
                            var3 -= 4;
                            continue;
                        }
                    }
                } else {
                    if (var3 == -789547128) {
                        int var44 = (Integer.rotateLeft(873197532 ^ var1, 9) - 1372564191) * 873197533;
                        var44 = (int)(100478324150171517L ^ var1 ^ 896508255140687640L);
                        var2 = Integer.reverse(var1 ^ 520715493 ^ -324900065) ^ -1288822177 ^ -1288822177;
                        var3 += 3;
                        continue;
                    }

                    if (var3 == 490584064) {
                        int var41 = Integer.rotateLeft(-1178625400 ^ var1, 10) + -2104404557;
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 473794179 ^ -324900065)));
                        var41 = (Integer.rotateRight(-1171673066 ^ var1, 10) - -1888882203) * -1171673065;
                        var2 = Integer.reverse(var1 ^ 2279674 ^ -324900065) ^ -256781863 ^ -256781863;
                        var41 = (Integer.rotateLeft(-65295048 ^ var1, 18) + -1950902013) * -65295047;
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 520715493 ^ -324900065)));
                        var3 += 2;
                        continue;
                    }

                    if (var3 == 520715493) {
                        int var39 = Integer.rotateRight(-2053163382 ^ var1, 3) + 849689073;
                        if (ItemPhysicModule()) {
                            var2 = Integer.reverse(var1 ^ -1610069749 ^ -324900065) + -333431459 - -333431459;
                            var39 = Integer.rotateLeft(-1133075104 ^ var1, 10) + -692345381;
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -912429046 ^ -324900065)));
                            var3 -= 4;
                        } else {
                            try {
                                var2 = (int)(Integer.reverse(var1 ^ -1513193748 ^ -324900065) ^ -2998710942304238360L ^ -2998710942304238360L);
                            } catch (NoSuchElementException var7) {
                                var2 = (int)(Integer.reverse(var1 ^ -1513193748 ^ -324900065) ^ -7471891332586692957L ^ -7471891332586692957L);
                            }

                            var3--;
                        }
                        continue;
                    }
                }
            } else if (var3 > -1168945031) {
                if (var3 == -1027690158) {
                    int var50 = (Integer.rotateLeft(-643515523 ^ var1, 14) - 1599099742) * -643515523;
                    var50 = (int)(1951770853802044239L ^ var1 ^ -2886663212684960771L);
                    var2 = Integer.reverse(var1 ^ -1042031256 ^ -324900065);
                    var50 = (Integer.rotateLeft(1131240432 ^ var1, 11) + 781959499) * 1131240433;
                    var2 = Integer.reverse(var1 ^ 520715493 ^ -324900065) + -2053052383 - -2053052383;
                    continue;
                }

                if (var3 == -995046132) {
                    int var48 = Integer.rotateRight(6212294 ^ var1, 3) - 265825589;
                    var2 = Integer.reverse(var1 ^ -1745674139 ^ -324900065);
                    var48 = Integer.rotateRight(1354990255 ^ var1, 13) - -871730580;

                    try {
                        var3--;
                        if ((1549057661486016721L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = (int)(Integer.reverse(var1 ^ 520715493 ^ -324900065) ^ 5213079415124757889L ^ 5213079415124757889L);
                    } catch (IllegalStateException var6) {
                        var2 = Integer.reverse(var1 ^ 520715493 ^ -324900065);
                    }

                    var3 -= 5;
                    continue;
                }

                int var46 = Integer.rotateRight(-755139673 ^ var1, 13) - -1861248908;
                if (var3 == -912429046) {
                    var46 = Integer.rotateRight(-657343569 ^ var1, 14) - 1170430316;
                    this.FireFlyModule = true;
                    this.id_1435 = 0.0F;
                    this.id_1436 = 0.0F;
                    return;
                }
            } else {
                if (var3 == -1750493242) {
                    int var60 = (Integer.rotateLeft(-1519463559 ^ var1, 7) + 214514402) * -1519463559;
                    var60 = (int)(7483994412462435151L ^ var1 ^ 574353100949250665L);
                    var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -2007872311 ^ -324900065)));
                    var60 = Integer.rotateLeft(2111535848 ^ var1, 18) + 1106346323;
                    var2 = Integer.reverse(var1 ^ 520715493 ^ -324900065);
                    var3 -= 5;
                    continue;
                }

                if (var3 == -1513193748) {
                    int var57 = (Integer.rotateRight(1993457983 ^ var1, 17) - 1740899804) * 1993457983;
                    id_1444();
                    var2 = Integer.reverse(var1 ^ -912429046 ^ -324900065) ^ 50328632 ^ 50328632;
                    var57 = (Integer.rotateLeft(-948657903 ^ var1, 11) + 729620554) * -948657903;
                    var57 = (int)(416036697899592527L ^ var1 ^ -2078267079571954083L);
                    var3 += 2;
                    continue;
                }

                if (var3 == -1168945031) {
                    int var54 = (Integer.rotateLeft(116373397 ^ var1, 3) - -614147514) * 116373397;
                    var54 = (int)(-4297250259428119729L ^ var1 ^ -3593728354182224533L);
                    var2 = Integer.reverse(var1 ^ -341388886 ^ -324900065);
                    var54 = (Integer.rotateLeft(1717674004 ^ var1, 15) - 1781531047) * 1717674005;
                    var2 = (int)(Integer.reverse(var1 ^ 520715493 ^ -324900065) ^ -8339519755098905452L ^ -8339519755098905452L);
                    var3 += 5;
                    continue;
                }
            }

            int var53 = (Integer.rotateRight(658590034 ^ var1, 7) + -985300951) * 658590035;
            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 520715493 ^ -324900065)));
        }
    }

    private static Cls_743 id_1445(Cls_575 var0) {
        int var1 = Cls_678.id_1446(1496569462);
        int var2 = var1 ^ -1686460310;
        if ((var2 ^ var1) != -1686460310) {
            int var10000 = (Integer.rotateLeft(-1035370980 ^ var1, 11) - -1958484833) * -1035370979;
        }

        return var0.id_0343();
    }

    public float id_1419(float var1) {
        int var2 = 719230458;
        var2 = Integer.rotateLeft(var2 * -1069381521, 15) ^ 2121201181;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 6);
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ -219656554;
        if ((var3 ^ var2) != -219656554) {
            int var10000 = (-667493524 ^ var2) - 89462300;
        }

        if (mc.field_1724 == null) {
            return 0.0F;
        } else {
            return id_1447(this.id_1422)
                ? class_3532.method_15363(this.id_1434 + (this.id_1433 - this.id_1434) * var1, Cls_536(-229276764 + -799114148), Float.intBitsToFloat(1394602048 - 275509312))
                : mc.field_1724.method_5695(var1);
        }
    }

    public static F5ControllerModule id_1448() {
        int var0 = Cls_678.id_1446(1668414297);
        int var1 = var0 ^ -1133445389;
        if ((var1 ^ var0) != -1133445389) {
            int var10000 = Integer.rotateRight(-553581142 ^ var0, 14) + 92098257;
        }

        return id_1413;
    }

    private static CallSite ff2z2ubn3(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ r12zk79pl ^ var1.hashCode() ^ var5 + riasspji8t + var8 * -1318422985) + r12zk79pl) ^ riasspji8t
                );
            }

            String[] var9 = f9a8p93ijxupa(new String(var7));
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

    private static CallSite id_1449(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 530066827;
            var15 = Integer.rotateLeft(var15 * 1453174975, 27) ^ 827082053;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 9);
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 18);
            int var16 = var15 ^ 220484981;
            if ((var16 ^ var15) != 220484981) {
                int var10000 = (314341630 ^ var15) - -689461614;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_1441 ^ var1.hashCode() ^ var5 + id_1442 + var8 * 1549699541) + id_1441) ^ id_1442);
            }

            String[] var9 = id_1450(new String(var7));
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

    private boolean Cls_308() {
        try {
            int var1 = -856210080;
            var1 = Integer.rotateLeft(var1 * 1188991671, 12) ^ -1746659014;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 15);
            int var2 = var1 ^ -470263499;
            if ((var2 ^ var1) != -470263499) {
                int var10000 = (789519445 ^ var1) + -582515883;
            }

            if ((755 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_1427.id_0179();
        }
    }

    public float id_1451(float var1) {
        int var2 = -1169814423;
        var2 = Integer.rotateLeft(var2 * 1680295523, 18) ^ -1624378374;
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ 2002037392;
        if ((var3 ^ var2) != 2002037392) {
            int var10000 = (-854415623 ^ var2) + 1012985444;
        }

        return this.id_1423.id_0179() ? this.id_1431 + (this.id_1430 - this.id_1431) * var1 : this.id_1421.id_0175();
    }

    public boolean id_0406(boolean var1) {
        int var2 = Cls_678.id_1446(1660830911);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 10);
        var2 = Integer.rotateRight((var1 ? 1 : 0) ^ var2, 4);
        int var3 = var2 ^ 957046993;
        if ((var3 ^ var2) != 957046993) {
            int var10000 = Integer.rotateRight(1542792302 ^ var2, 14) - 655165581;
        }

        if (!Cls_834.id_0021()) {
            id_1452();
        }

        return this.id_0007() && var1 && mc.field_1724 != null && mc.field_1687 != null;
    }

    public float id_1024(float var1) {
        int var2 = 1084898935;
        var2 = Integer.rotateLeft(var2 * -1485233385, 7) ^ 734206782;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 10);
        int var3 = var2 ^ 1310571048;
        if ((var3 ^ var2) != 1310571048) {
            int var10000 = (246907999 ^ var2) + -291752967;
        }

        if (mc.field_1724 == null) {
            return 0.0F;
        } else {
            return Cls_298(this.id_1422) ? this.id_1432 + (this.Cls_626 - this.id_1432) * var1 : mc.field_1724.method_5705(var1);
        }
    }

    public float id_1453(float var1) {
        int var4 = 0;
        int var2 = -1022369218;
        var2 = Integer.rotateLeft(var2 * 804980245, 13) ^ -1122022941;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = (1260503509 * -595069141 + 231489839 ^ var2) + 1012574510 - 1012574510;

        while (true) {
            switch (((var3 ^ var2) - 231489839) * 609423235) {
                case 1260503508:
                    int var50 = Integer.rotateRight(-600679825 ^ var2, 14) - -1367960916;
                    throw null;
                case 1260503509:
                    int var46 = (Integer.rotateRight(-1344185926 ^ var2, 8) + 1353153729) * -1344185925;
                    if (!Cls_834.id_0025()) {
                        var3 = (722470600 * -595069141 + 231489839 ^ var2) + -1618878901 - -1618878901;
                        var46 = Integer.rotateRight(-1233316534 ^ var2, 9) + 495137585;
                        var3 = 1260503510 * -595069141 + 231489839 ^ var2;
                        var4 += 3;
                    } else {
                        var46 = (int)(2956101733137251442L ^ var2 ^ -6860464734873583651L);
                        var3 = 1075302882 * -595069141 + 231489839 ^ var2;
                        var46 = (int)(3315873950591198012L ^ var2 ^ 5684859226294317529L);
                        var3 = 1260503508 * -595069141 + 231489839 ^ var2 ^ -705743254 ^ -705743254;
                        var4 -= 3;
                    }
                    break;
                case 1260503510:
                    int var44 = Integer.rotateLeft(-1115616599 ^ var2, 10) + -151131726;
                    var44 = (int)(9165850622859471695L ^ var2 ^ -5451463200472476746L);
                    return this.id_1436 + (this.id_1435 - this.id_1436) * var1;
                case 1260503511:
                    int var43 = Integer.rotateRight(-1060736573 ^ var2, 11) + 1550149080;

                    try {
                        var4 += 4;
                        var3 = (int)(1260503509 * -595069141 + 231489839 ^ var2 ^ -5185671416058437120L ^ -5185671416058437120L);
                    } catch (IllegalArgumentException var8) {
                        var3 = Integer.reverse(Integer.reverse(1260503509 * -595069141 + 231489839 ^ var2));
                    }

                    var4 += 4;
                    break;
                case 1260503512:
                    int var42 = (Integer.rotateRight(1919883219 ^ var2, 17) + -539917880) * 1919883219;

                    try {
                        if ((-8630762101629428343L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = (int)(1260503509 * -595069141 + 231489839 ^ var2 ^ -5811687695383846532L ^ -5811687695383846532L);
                    } catch (IllegalArgumentException var7) {
                        var3 = 1260503509 * -595069141 + 231489839 ^ var2 ^ -976077437 ^ -976077437;
                    }

                    var4 -= 3;
                    break;
                case 1260503513:
                    int var38 = Integer.rotateRight(1311373931 ^ var2, 12) + 2071130672;
                    var3 = (-154055303 * -595069141 + 231489839 ^ var2) + -2063857030 - -2063857030;
                    var38 = Integer.rotateRight(-2055329365 ^ var2, 3) + 782543600;
                    var38 = (int)(-7459384493822187929L ^ var2 ^ 2294260634405608740L);
                    var3 = (-1441246785 * -595069141 + 231489839 ^ var2) + -1914082606 - -1914082606;
                    var38 = (int)(2357712791865787043L ^ var2 ^ 8351098332589976737L);
                    var3 = Integer.reverse(Integer.reverse(1260503509 * -595069141 + 231489839 ^ var2));
                    var4 += 4;
                    break;
                case 1260503514:
                    int var36 = (Integer.rotateLeft(-1955077668 ^ var2, 4) - -404621089) * -1955077667;
                    var3 = -827262609 * -595069141 + 231489839 ^ var2;
                    var36 = Integer.rotateRight(675123147 ^ var2, 8) + -472774448;
                    var3 = 1260503509 * -595069141 + 231489839 ^ var2 ^ -1424887508 ^ -1424887508;
                    var4 += 2;
                    break;
                case 1260503515:
                    int var34 = (Integer.rotateRight(-840213997 ^ var2, 12) + -203585656) * -840213997;
                    var3 = -384132633 * -595069141 + 231489839 ^ var2;
                    var34 = Integer.rotateRight(393367087 ^ var2, 5) - -617277716;
                    var3 = (1260503509 * -595069141 + 231489839 ^ var2) + -1586060624 - -1586060624;
                    var4--;
                    break;
                case 1260503516:
                    int var32 = Integer.rotateRight(-597101017 ^ var2, 14) - -1257017868;
                    var3 = Integer.reverse(Integer.reverse(-1177059660 * -595069141 + 231489839 ^ var2));
                    Cls_678.Cls_664(1738652192, var2);
                    var32 = (int)(-461966847725896683L ^ var2 ^ 8809658964226367228L);

                    try {
                        var4 -= 5;
                        if ((7102881768639741807L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = Integer.reverse(Integer.reverse(1260503509 * -595069141 + 231489839 ^ var2));
                    } catch (IllegalArgumentException var6) {
                        var3 = (int)(1260503509 * -595069141 + 231489839 ^ var2 ^ 7205148728081012043L ^ 7205148728081012043L);
                    }

                    var4 += 5;
                    break;
                case 1260503517:
                    int var28 = Integer.rotateRight(762837159 ^ var2, 8) - -2048607372;
                    var3 = (int)(-859696735 * -595069141 + 231489839 ^ var2 ^ -3309566370299893848L ^ -3309566370299893848L);
                    var28 = (Integer.rotateLeft(408248085 ^ var2, 6) - -155966778) * 408248085;
                    var28 = (int)(-2672902699051848881L ^ var2 ^ 2242936762889934878L);
                    var3 = -637685130 * -595069141 + 231489839 ^ var2;
                    var28 = Integer.rotateRight(1003571147 ^ var2, 10) + 1119178960;
                    var3 = Integer.reverse(Integer.reverse(1260503509 * -595069141 + 231489839 ^ var2));
                    break;
                case 1260503518:
                    int var27 = Integer.rotateRight(335923626 ^ var2, 5) + 1896942289;

                    try {
                        var4--;
                        if ((461233867919018339L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = Integer.reverse(Integer.reverse(1260503509 * -595069141 + 231489839 ^ var2));
                    } catch (IllegalArgumentException var5) {
                        var3 = Integer.reverse(Integer.reverse(1260503509 * -595069141 + 231489839 ^ var2));
                    }

                    var4--;
                    break;
                case 1260503519:
                    int var25 = (Integer.rotateLeft(301404368 ^ var2, 5) + 826845291) * 301404369;
                    var25 = (int)(-7070136691782728021L ^ var2 ^ 6140206297706960402L);
                    var3 = 1260503509 * -595069141 + 231489839 ^ var2;
                    var4 += 2;
                    break;
                case 1260503520:
                    int var22 = Integer.rotateLeft(351579980 ^ var2, 5) - -1912678033;
                    var3 = 576423171 * -595069141 + 231489839 ^ var2;
                    var22 = (Integer.rotateLeft(-1648411207 ^ var2, 6) + 512104610) * -1648411207;
                    var22 = (int)(6849292804113623887L ^ var2 ^ -2704267427776490550L);
                    var3 = 1260503509 * -595069141 + 231489839 ^ var2;
                    break;
                default:
                    int var10000 = (Integer.rotateLeft(-1133347311 ^ var2, 10) + -700783798) * -1133347311;
                    var10000 = (int)(9133528932372769615L ^ var2 ^ 6712759393055232080L);
                    var3 = (int)(1260503509 * -595069141 + 231489839 ^ var2 ^ -1197718697699467527L ^ -1197718697699467527L);
            }
        }
    }

    private void id_1454() {
        if (mc.field_1724 != null) {
            if (this.FireFlyModule) {
                this.id_1443();
            } else {
                this.id_1432 = this.Cls_626;
                this.id_1434 = this.id_1433;
                this.id_1431 = this.id_1430;
                this.id_1436 = this.id_1435;
                float var1 = this.id_1455(this.id_0289.id_0175());
                if (this.id_1422.id_0179()) {
                    this.Cls_626 = this.Cls_626 + class_3532.method_15393(mc.field_1724.method_36454() - this.Cls_626) * var1;
                    this.id_1433 = class_3532.method_15363(this.id_1433 + (mc.field_1724.method_36455() - this.id_1433) * var1, -90.0F, 90.0F);
                } else {
                    this.Cls_626 = mc.field_1724.method_36454();
                    this.id_1433 = mc.field_1724.method_36455();
                }

                this.id_1430 = this.id_1423.id_0179() ? this.id_1430 + (this.id_1421.id_0175() - this.id_1430) * this.id_1455(this.id_1420.id_0175()) : this.id_1421.id_0175();
                float var2 = 0.0F;
                if (this.id_1424.id_0179() && mc.field_1724.method_5715()) {
                    var2 = -this.id_1425.id_0175();
                }

                if (this.id_1427.id_0179() && !mc.field_1724.method_24828()) {
                    var2 += (float)(-mc.field_1724.method_18798().field_1351 * this.id_1428.id_0175());
                }

                this.id_1435 = this.id_1435 + (var2 - this.id_1435) * this.id_1429.id_0175();
            }
        }
    }

    private void id_1443() {
        int var3 = 0;
        int var1 = -4345005;
        var1 = Integer.rotateLeft(var1 * 446897109, 10) ^ -2085008758;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 - 564514124 ^ 2069367617 ^ 2069367617;

        while (true) {
            switch (var1 - var2) {
                case -2139910788:
                    int var63 = (Integer.rotateLeft(1544879129 ^ var1, 14) + 719857218) * 1544879129;
                    var63 = (int)(-7014829054342403249L ^ var1 ^ 6429032616530841757L);
                    var2 = var1 - -784723629 + 1296966675 - 1296966675;
                    var63 = (Integer.rotateLeft(1024598685 ^ var1, 10) - 1771032638) * 1024598685;
                    var63 = (int)(-26866978273301681L ^ var1 ^ -2003957685720427888L);
                    var2 = (int)(var1 - 970636480 ^ -3193776765269793387L ^ -3193776765269793387L);
                    var63 = Integer.rotateRight(-864087317 ^ var1, 12) + -943658576;
                    var2 = var1 - 564514124;
                    var3 += 4;
                    break;
                case -1938701657:
                    int var59 = (Integer.rotateRight(150703163 ^ var1, 4) + 450075232) * 150703163;
                    var2 = var1 - -1593924753;
                    var59 = Integer.rotateLeft(-672968700 ^ var1, 13) - 686051255;
                    var59 = (int)(5942305438880221272L ^ var1 ^ 7192514774429010239L);
                    var2 = var1 - 1593770793;
                    var59 = (int)(-272129861558206494L ^ var1 ^ -7216289821707053661L);
                    var2 = var1 - 564514124 ^ 1762423138 ^ 1762423138;
                    var3 -= 4;
                    break;
                case -1799200955:
                    int var58 = (Integer.rotateLeft(-797840456 ^ var1, 13) + 1109994115) * -797840455;
                    this.Cls_626 = this.id_1432 = mc.field_1724.method_36454();
                    this.id_1433 = this.id_1434 = id_1456(mc.field_1724);
                    this.id_1430 = this.id_1431 = Cls_208(this.id_1421);
                    this.id_1435 = 0.0F;
                    this.id_1436 = 0.0F;
                    this.FireFlyModule = false;
                    return;
                case -1469146957:
                    int var55 = (Integer.rotateRight(-369653902 ^ var1, 16) + 1498875401) * -369653901;
                    var2 = Integer.reverse(Integer.reverse(var1 - 906183735));
                    var55 = Integer.rotateLeft(-2006785911 ^ var1, 4) + -2007576622;
                    var55 = (int)(5390895289631828815L ^ var1 ^ 6924428575541639281L);

                    try {
                        var3++;
                        if ((6684838130646567809L ^ var1 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var2 = Integer.reverse(Integer.reverse(var1 - 564514124));
                    } catch (NoSuchElementException var6) {
                        var2 = var1 - 564514124;
                    }
                    break;
                case -1379153821:
                    int var54 = (Integer.rotateRight(1115489375 ^ var1, 11) - 293676732) * 1115489375;

                    try {
                        var3 -= 2;
                        var2 = var1 - 564514124 ^ -1392377746 ^ -1392377746;
                    } catch (ArithmeticException var5) {
                        var2 = (int)(var1 - 564514124 ^ -4035260842001438039L ^ -4035260842001438039L);
                    }
                    break;
                case -1286003177:
                    int var50 = (Integer.rotateLeft(-651622703 ^ var1, 14) + 1347777162) * -651622703;
                    var50 = (int)(1989369392648219471L ^ var1 ^ -6005405954639029530L);
                    var2 = var1 - 743123992 ^ 967146082 ^ 967146082;
                    var50 = Integer.rotateRight(-1456164606 ^ var1, 8) + -2118185351;
                    var2 = var1 - -453359202;
                    var50 = (Integer.rotateRight(493968607 ^ var1, 6) - -1793597892) * 493968607;
                    var2 = (int)(var1 - 564514124 ^ -1384233323650435991L ^ -1384233323650435991L);
                    var3++;
                    break;
                case -1192428989:
                    int var49 = Integer.rotateRight(99431142 ^ var1, 3) - -1139357419;
                    return;
                case -263204534:
                    int var48 = Integer.rotateRight(-1115886037 ^ var1, 10) + -159484304;
                    throw null;
                case -54119398:
                    int var45 = (Integer.rotateRight(1988878139 ^ var1, 17) + 1598924640) * 1988878139;
                    var2 = Integer.reverse(Integer.reverse(var1 - -1118713455));
                    var45 = (Integer.rotateLeft(-894915915 ^ var1, 12) - -1899345114) * -894915915;
                    var45 = (int)(583784084528229199L ^ var1 ^ -837525382231376411L);

                    try {
                        var3 += 5;
                        var2 = var1 - 564514124 ^ 1184236230 ^ 1184236230;
                    } catch (IllegalStateException var8) {
                        var2 = var1 - 564514124 ^ -1958537110 ^ -1958537110;
                    }

                    var3 -= 4;
                    break;
                case 119486175:
                    int var44 = Integer.rotateRight(-1361959634 ^ var1, 8) - 802168781;

                    try {
                        var2 = var1 - 564514124;
                    } catch (IllegalStateException var9) {
                        var2 = Integer.reverse(Integer.reverse(var1 - 564514124));
                    }

                    var3 -= 2;
                    break;
                case 138954367:
                    int var41 = (Integer.rotateLeft(-1313254664 ^ var1, 9) + -1982944445) * -1313254663;
                    var2 = (int)(var1 - 542534171 ^ -5778569965727767059L ^ -5778569965727767059L);
                    var41 = Integer.rotateRight(-1200198514 ^ var1, 10) - 1521796205;
                    var2 = Integer.reverse(Integer.reverse(var1 - -332202024));
                    var41 = (Integer.rotateRight(2125281498 ^ var1, 18) + 1532461473) * 2125281499;
                    var2 = var1 - 564514124;
                    break;
                case 564514124:
                    int var38 = Integer.rotateLeft(1095687585 ^ var1, 11) + -320178758;
                    var38 = (int)(-8936140446089548977L ^ var1 ^ 1893907791768758825L);
                    if (id_1457()) {
                        try {
                            if ((-5380917653645138509L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = var1 - -263204534;
                        } catch (ArithmeticException var10) {
                            var2 = var1 - -263204534 + -280259399 - -280259399;
                        }

                        var3 -= 5;
                    } else {
                        var2 = var1 - 1977473721 + 1485361645 - 1485361645;
                        var38 = (Integer.rotateRight(218911862 ^ var1, 4) - -1730422395) * 218911863;
                    }
                    break;
                case 922964972:
                    int var37 = (Integer.rotateLeft(-1782821636 ^ var1, 5) - 640348607) * -1782821635;

                    try {
                        var3 += 3;
                        if ((6474255282832521739L ^ var1 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var2 = (int)(var1 - 564514124 ^ 519538525834298951L ^ 519538525834298951L);
                    } catch (IllegalArgumentException var4) {
                        var2 = (int)(var1 - 564514124 ^ 2562610217574876533L ^ 2562610217574876533L);
                    }

                    var3 += 5;
                    break;
                case 1208789390:
                    int var34 = (Integer.rotateRight(1198182455 ^ var1, 11) - -1437805084) * 1198182455;
                    var2 = var1 - 564514124 ^ 1738424750 ^ 1738424750;
                    var34 = Integer.rotateLeft(1740801997 ^ var1, 15) - -1796468466;
                    var34 = (int)(-6525669748622693553L ^ var1 ^ -5868046166004275407L);
                    var3 -= 3;
                    break;
                case 1379063460:
                    int var32 = Integer.rotateRight(1648002190 ^ var1, 15) - -378295187;
                    var2 = var1 - 1922288218 + -1037118805 - -1037118805;
                    var32 = Integer.rotateRight(1498131755 ^ var1, 14) + -729311376;
                    var2 = Integer.reverse(Integer.reverse(var1 - 564514124));
                    var3 -= 2;
                    break;
                case 1736912360:
                    int var29 = Integer.rotateLeft(1957952301 ^ var1, 17) - 640223662;
                    var29 = (int)(-5331886955953853617L ^ var1 ^ 6291672827896054227L);
                    var2 = (int)(var1 - 1133024955 ^ 4380952992193808377L ^ 4380952992193808377L);
                    var29 = Integer.rotateLeft(-737321688 ^ var1, 13) + -1308891373;

                    try {
                        if ((-8470049208746367195L ^ var1 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var2 = (int)(var1 - 564514124 ^ -4008902162541102298L ^ -4008902162541102298L);
                    } catch (IllegalArgumentException var7) {
                        var2 = var1 - 564514124 + 650634187 - 650634187;
                    }

                    var3 += 4;
                    break;
                case 1977473721:
                    int var26 = (Integer.rotateRight(587872763 ^ var1, 7) + 1117430944) * 587872763;
                    if (mc.field_1724 != null) {
                        var26 = (int)(-4677522404250498741L ^ var1 ^ -3945399717026802691L);
                        var2 = (int)(var1 - -1799200955 ^ -5087169224844222897L ^ -5087169224844222897L);
                        var3 += 2;
                    } else {
                        var26 = (int)(-761668483491235522L ^ var1 ^ -546706344001255667L);
                        var2 = var1 - -1192428989 ^ -1174466334 ^ -1174466334;
                        var3 -= 4;
                    }
                    break;
                default:
                    int var10000 = (Integer.rotateLeft(-1389345259 ^ var1, 8) - -46785594) * -1389345259;
                    var10000 = (int)(8035239944346987343L ^ var1 ^ 3251743079421014740L);
                    var2 = var1 - 564514124;
            }
        }
    }

    private static float Cls_208(Cls_366 var0) {
        int var1 = Cls_678.id_1446(-1199257836);
        int var2 = var1 ^ 1105984518;
        if ((var2 ^ var1) != 1105984518) {
            int var10000 = (Integer.rotateRight(-110150894 ^ var1, 18) + 953534057) * -110150893;
        }

        return var0.id_0175();
    }

    private static Cls_743 Cls_474(Cls_575 var0) {
        int var1 = -589524339;
        var1 = Integer.rotateLeft(var1 * 413338365, 22) ^ -2051527893;
        int var2 = var1 ^ 1539193788;
        if ((var2 ^ var1) != 1539193788) {
            int var10000 = (-2023577295 ^ var1) - 1147256630;
        }

        return var0.id_0343();
    }

    private static float id_1458(int var0) {
        int var1 = 1385926009;
        var1 = Integer.rotateLeft(var1 * 1617540153, 6) ^ 713046693;
        int var2 = var1 ^ -1333572335;
        if ((var2 ^ var1) != -1333572335) {
            int var10000 = (-501694360 ^ var1) - 1372031011;
        }

        return Float.intBitsToFloat(var0);
    }

    private static void id_1444() {
        int var0 = -1845957605;
        var0 = Integer.rotateLeft(var0 * -1698019855, 13) ^ -2136170042;
        int var1 = var0 ^ -1528345662;
        if ((var1 ^ var0) != -1528345662) {
            int var10000 = (891267033 ^ var0) + 1363045256;
        }

        Cls_834.id_0022();
    }

    private static double id_1459(double var0, double var2) {
        int var4 = -1260096317;
        var4 = Integer.rotateLeft(var4 * -1513956265, 25) ^ 1312420299;
        var4 = Integer.rotateRight((int)Double.doubleToLongBits(var0) ^ var4, 10);
        int var5 = var4 ^ -2137776251;
        if ((var5 ^ var4) != -2137776251) {
            int var10000 = (879782726 ^ var4) - -930019893;
        }

        return Math.pow(var0, var2);
    }

    private static double id_1460(long var0) {
        int var2 = Cls_678.id_1446(1703888461);
        int var3 = var2 ^ -115461218;
        if ((var3 ^ var2) != -115461218) {
            int var10000 = (Integer.rotateRight(-1668188717 ^ var2, 6) + -100998200) * -1668188717;
        }

        return Double.longBitsToDouble(var0);
    }

    private static void id_1452() {
        int var0 = Cls_678.id_1446(-64001647);
        int var1 = var0 ^ -163884975;
        if ((var1 ^ var0) != -163884975) {
            int var10000 = Integer.rotateLeft(169097664 ^ var0, 4) + 1020304763;
        }

        Cls_834.id_0022();
    }

    private static String[] id_1450(String var0) {
        int var5 = -549357420;
        var5 = Integer.rotateLeft(var5 * 884180189, 12) ^ 1395196727;
        int var6 = var5 ^ 115397146;
        if ((var6 ^ var5) != 115397146) {
            int var10000 = (-643716466 ^ var5) - -2038132986;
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

    private static String id_1461(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 1206091258;
            var6 = Integer.rotateLeft(var6 * 1476763359, 24) ^ -738330271;
            var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
            var6 = var1 ^ var6;
            int var7 = var6 ^ -1251459600;
            if ((var7 ^ var6) != -1251459600) {
                int var10000 = (-225755126 ^ var6) - 371656034;
            }

            if ((823 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1392777579) + var5 ^ id_1439, 25) ^ var2 + id_1440);
        }

        return new String(var4);
    }

    private static boolean id_1447(Cls_214 var0) {
        int var1 = 620930457;
        var1 = Integer.rotateLeft(var1 * -1824731735, 28) ^ 742957911;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1232496141;
        if ((var2 ^ var1) != -1232496141) {
            int var10000 = (-1819591574 ^ var1) - 540823313;
        }

        return var0.id_0179();
    }

    private static boolean id_1457() {
        int var0 = Cls_678.id_1446(-746753254);
        int var1 = var0 ^ -1430408814;
        if ((var1 ^ var0) != -1430408814) {
            int var10000 = Integer.rotateLeft(2042675848 ^ var0, 18) + -1028313677;
        }

        return Cls_834.id_0025();
    }

    private static boolean ItemPhysicModule() {
        int var0 = 1165649625;
        var0 = Integer.rotateLeft(var0 * -502108195, 4) ^ 771246306;
        int var1 = var0 ^ 187454925;
        if ((var1 ^ var0) != 187454925) {
            int var10000 = (1314272020 ^ var0) + 1108289911;
        }

        return Cls_834.id_0021();
    }

    private static boolean Cls_298(Cls_214 var0) {
        int var1 = 1800768390;
        var1 = Integer.rotateLeft(var1 * -479387097, 20) ^ -122390360;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1360986235;
        if ((var2 ^ var1) != -1360986235) {
            int var10000 = (-977964029 ^ var1) + 1188964024;
        }

        return var0.id_0179();
    }

    private static float Cls_536(int var0) {
        int var1 = -2099104897;
        var1 = Integer.rotateLeft(var1 * 891082923, 27) ^ -1494371881;
        int var2 = var1 ^ -2003298662;
        if ((var2 ^ var1) != -2003298662) {
            int var10000 = (175777253 ^ var1) - 1597236323;
        }

        return Float.intBitsToFloat(var0);
    }

    private static boolean id_1462() {
        int var0 = -2045512436;
        var0 = Integer.rotateLeft(var0 * 1947445327, 5) ^ 1846671512;
        int var1 = var0 ^ -1295652488;
        if ((var1 ^ var0) != -1295652488) {
            int var10000 = (886447220 ^ var0) + -571154112;
        }

        return Cls_834.id_0021();
    }

    private static float id_1463(int var0) {
        int var1 = 531628912;
        var1 = Integer.rotateLeft(var1 * -590686995, 16) ^ 699857702;
        int var2 = var1 ^ -776734333;
        if ((var2 ^ var1) != -776734333) {
            int var10000 = (-838599949 ^ var1) - -625207192;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_1456(class_746 var0) {
        int var1 = Cls_678.id_1446(-2019971987);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1495912952;
        if ((var2 ^ var1) != -1495912952) {
            int var10000 = Integer.rotateLeft(558858853 ^ var1, 7) - 217999734;
            var10000 = (int)(-2018408300855104689L ^ var1 ^ -6503053713463547349L);
        }

        return var0.method_36455();
    }

    private float id_1455(float var1) {
        float var2 = 0.0F;
        int var5 = 0;
        int var3 = -1734897129;
        var3 = Integer.rotateLeft(var3 * -961102151, 16) ^ -427017018;
        int var4 = (int)(Integer.reverse(var3 ^ -1508495520 ^ 589896024) ^ 4625461413927010534L ^ 4625461413927010534L);

        while (true) {
            var5 = Integer.reverse(var4) ^ var3 ^ 589896024;
            if (var5 > 127587356) {
                if (var5 > 862122482) {
                    if (var5 > 1636104862) {
                        if (var5 > 1853083949) {
                            if (var5 == 2041144169) {
                                int var67 = (Integer.rotateRight(-724483269 ^ var3, 13) + -910900384) * -724483269;
                                if (var1 < Float.intBitsToFloat(Integer.rotateLeft(-1088665688 ^ -1088667576, 19))) {
                                    var67 = (int)(6505233239667124253L ^ var3 ^ -8420514780890195617L);
                                    var4 = Integer.reverse(var3 ^ 730522448 ^ 589896024) ^ -1817449775 ^ -1817449775;
                                    var5 -= 5;
                                } else {
                                    var67 = (int)(4503265561533604780L ^ var3 ^ 6712250585707434284L);
                                    var4 = Integer.reverse(var3 ^ -1010000390 ^ 589896024);
                                    var67 = (int)(4027777262178129984L ^ var3 ^ -1632508993401798118L);
                                    var4 = Integer.reverse(var3 ^ -937385740 ^ 589896024) + 788370684 - 788370684;
                                    var5 -= 5;
                                }
                                continue;
                            }

                            if (var5 == 2101522064) {
                                int var10000 = (Integer.rotateRight(-1982512545 ^ var3, 4) - -1255102276) * -1982512545;
                                if (Cls_474(this.id_1414) != this.Cls_289) {
                                    var4 = Integer.reverse(var3 ^ -174737867 ^ 589896024) + 600768706 - 600768706;
                                    var5++;
                                } else {
                                    var4 = Integer.reverse(var3 ^ 2041144169 ^ 589896024) + -96736080 - -96736080;
                                    var10000 = Integer.rotateRight(-608425694 ^ var3, 14) + -1608082855;
                                    var5 -= 2;
                                }
                                continue;
                            }
                        } else {
                            if (var5 == 1752165039) {
                                int var72 = (Integer.rotateRight(-1262083886 ^ var3, 9) + -396650327) * -1262083885;
                                var4 = (int)(Integer.reverse(var3 ^ 825632826 ^ 589896024) ^ 4594745145563990692L ^ 4594745145563990692L);
                                var72 = (Integer.rotateLeft(-1222376387 ^ var3, 9) - 834282142) * -1222376387;
                                var72 = (int)(8473146666589154127L ^ var3 ^ -6237341335448631556L);
                                var4 = Integer.reverse(var3 ^ -1508495520 ^ 589896024);
                                var5 += 3;
                                continue;
                            }

                            if (var5 == 1853083949) {
                                int var71 = (Integer.rotateRight(1571346802 ^ var3, 14) + 1540355081) * 1571346803;
                                Cls_834.id_0022();
                                throw null;
                            }
                        }
                    } else if (var5 > 1078003516) {
                        if (var5 == 1631516260) {
                            int var78 = Integer.rotateRight(-354688222 ^ var3, 16) + 1962811481;
                            var4 = (int)(Integer.reverse(var3 ^ 332005630 ^ 589896024) ^ -402183011075799584L ^ -402183011075799584L);
                            var78 = Integer.rotateRight(-556433906 ^ var3, 14) - 3662573;
                            var4 = Integer.reverse(var3 ^ -1508495520 ^ 589896024) ^ 1466974634 ^ 1466974634;
                            var5 += 4;
                            continue;
                        }

                        if (var5 == 1636104862) {
                            int var76 = Integer.rotateLeft(677172992 ^ var3, 8) + -409229253;
                            var76 = (int)(4202101385916364970L ^ var3 ^ 4941592019353196912L);
                            var4 = (int)(Integer.reverse(var3 ^ -1508495520 ^ 589896024) ^ -5364620152342902572L ^ -5364620152342902572L);
                            var5 -= 5;
                            continue;
                        }

                        int var75 = Integer.rotateRight(188129262 ^ var3, 4) - 1610284301;
                    } else {
                        if (var5 == 1060083187) {
                            int var81 = (Integer.rotateRight(-1062002818 ^ var3, 11) - 1510895485) * -1062002817;
                            var4 = Integer.reverse(var3 ^ -1122694560 ^ 589896024) + -1520261039 - -1520261039;
                            var81 = Integer.rotateRight(-51272085 ^ var3, 18) + -1516190160;
                            var4 = Integer.reverse(var3 ^ -1508495520 ^ 589896024) + 612201818 - 612201818;
                            var5 -= 4;
                            continue;
                        }

                        if (var5 == 1078003516) {
                            int var80 = Integer.rotateRight(1156163043 ^ var3, 11) + 1554560440;

                            try {
                                var5 -= 2;
                                if ((8721253261390665119L ^ var3 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var4 = Integer.reverse(var3 ^ -1508495520 ^ 589896024) + 1548675820 - 1548675820;
                            } catch (IllegalArgumentException var9) {
                                var4 = Integer.reverse(var3 ^ -1508495520 ^ 589896024) + 55168548 - 55168548;
                            }
                            continue;
                        }
                    }
                } else if (var5 > 485268440) {
                    if (var5 > 730522448) {
                        if (var5 == 793328138) {
                            int var83 = (Integer.rotateLeft(-782295724 ^ var3, 13) - 1591880807) * -782295723;
                            var4 = (int)(Integer.reverse(var3 ^ -1596710494 ^ 589896024) ^ 4217854417903163251L ^ 4217854417903163251L);
                            var83 = (Integer.rotateLeft(-877750308 ^ var3, 12) - -1367211297) * -877750307;

                            try {
                                var5 -= 4;
                                var4 = Integer.reverse(var3 ^ -1508495520 ^ 589896024) + -1349703197 - -1349703197;
                            } catch (UnsupportedOperationException var8) {
                                var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -1508495520 ^ 589896024)));
                            }

                            var5 -= 4;
                            continue;
                        }

                        if (var5 == 862122482) {
                            return var2;
                        }
                    } else {
                        if (var5 == 578629968) {
                            int var88 = (Integer.rotateLeft(-125588803 ^ var3, 18) - 474958878) * -125588803;
                            var88 = (int)(4193137676529232719L ^ var3 ^ -833021782603998797L);
                            if (id_1445(this.id_1414) == this.id_1417) {
                                try {
                                    var5++;
                                    var4 = Integer.reverse(var3 ^ -690326108 ^ 589896024) + -1576358450 - -1576358450;
                                } catch (UnsupportedOperationException var18) {
                                    var4 = (int)(Integer.reverse(var3 ^ -690326108 ^ 589896024) ^ 838386464958475079L ^ 838386464958475079L);
                                }
                            } else {
                                try {
                                    var5 += 3;
                                    if ((-4483398523838753045L ^ var3 | 1L) == 0L) {
                                        throw new NoSuchElementException();
                                    }

                                    var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 306515281 ^ 589896024)));
                                } catch (NoSuchElementException var17) {
                                    var4 = Integer.reverse(var3 ^ 306515281 ^ 589896024) ^ -486951036 ^ -486951036;
                                }
                            }
                            continue;
                        }

                        if (var5 == 730522448) {
                            int var86 = Integer.rotateRight(1497273231 ^ var3, 14) - -755925620;
                            var2 = 2.0F * var1 * var1;
                            var4 = Integer.reverse(var3 ^ -1239615977 ^ 589896024) + -920399382 - -920399382;
                            var86 = Integer.rotateLeft(-511248724 ^ var3, 15) - 1404403215;
                            var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 862122482 ^ 589896024)));
                            continue;
                        }

                        int var85 = Integer.rotateRight(-993360093 ^ var3, 11) + -656147336;
                    }
                } else {
                    if (var5 == 306515281) {
                        int var94 = (Integer.rotateRight(1500743710 ^ var3, 14) - -648340771) * 1500743711;
                        if (this.id_1414.id_0343() != this.id_1418) {
                            var4 = Integer.reverse(var3 ^ -129234890 ^ 589896024) + -1712190280 - -1712190280;
                            var94 = (Integer.rotateLeft(532055188 ^ var3, 6) - -612913881) * 532055189;
                            var4 = Integer.reverse(var3 ^ -902210357 ^ 589896024);
                        } else {
                            var94 = (int)(143184317562319613L ^ var3 ^ -6939642572484792792L);
                            var4 = Integer.reverse(var3 ^ 485268440 ^ 589896024) + 462824896 - 462824896;
                            var5 += 3;
                        }
                        continue;
                    }

                    if (var5 == 471997484) {
                        int var92 = Integer.rotateLeft(-607680672 ^ var3, 14) + -1584987173;
                        var4 = Integer.reverse(var3 ^ -1508495520 ^ 589896024) ^ -1584901895 ^ -1584901895;
                        var92 = Integer.rotateLeft(-863420536 ^ var3, 12) + -922988365;
                        var5 -= 3;
                        continue;
                    }

                    if (var5 == 485268440) {
                        int var90 = Integer.rotateRight(912057666 ^ var3, 9) + -1717738951;
                        var2 = var1
                            * (
                                1.0F
                                    + (float)Math.sin(var1 * Double.longBitsToDouble(-7298236551298276276L ^ -2684614330672215724L))
                                        * id_1458(Integer.reverse(1834550829) ^ -1985194373)
                            );
                        var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -884469883 ^ 589896024)));
                        var90 = (Integer.rotateLeft(1199744568 ^ var3, 11) + -1389379581) * 1199744569;
                        var4 = Integer.reverse(var3 ^ 862122482 ^ 589896024) + -2033225488 - -2033225488;
                        var5 += 2;
                        continue;
                    }
                }
            } else if (var5 > -902210357) {
                if (var5 > -514754975) {
                    if (var5 > -174737867) {
                        if (var5 == -141113551) {
                            int var101 = Integer.rotateLeft(1795014916 ^ var3, 16) - -115867977;
                            var4 = Integer.reverse(var3 ^ -1875743007 ^ 589896024) ^ 904846782 ^ 904846782;
                            var101 = Integer.rotateLeft(-546145371 ^ var3, 14) - 322607158;
                            var101 = (int)(2143948272108366671L ^ var3 ^ 6215111634230810192L);

                            try {
                                var4 = Integer.reverse(var3 ^ -1508495520 ^ 589896024) ^ -2007588351 ^ -2007588351;
                            } catch (IllegalArgumentException var11) {
                                var4 = Integer.reverse(var3 ^ -1508495520 ^ 589896024) ^ -1422684700 ^ -1422684700;
                            }

                            var5 -= 3;
                            continue;
                        }

                        if (var5 == 127587356) {
                            int var98 = Integer.rotateRight(2056555362 ^ var3, 18) + -598048743;
                            var4 = Integer.reverse(var3 ^ 1501660128 ^ 589896024) + -220471678 - -220471678;
                            var98 = Integer.rotateRight(1713793802 ^ var3, 15) + 1661244785;
                            var4 = Integer.reverse(var3 ^ -1508495520 ^ 589896024);
                            var98 = Integer.rotateRight(-180156154 ^ var3, 17) - -1216629003;
                            continue;
                        }

                        int var97 = Integer.rotateRight(1181122891 ^ var3, 11) + -1966651568;
                    } else {
                        if (var5 == -222863601) {
                            int var105 = Integer.rotateLeft(-1995975000 ^ var3, 4) + -1672438381;
                            var4 = Integer.reverse(var3 ^ -1508495520 ^ 589896024);
                            var5 -= 2;
                            continue;
                        }

                        if (var5 == -174737867) {
                            int var104 = Integer.rotateLeft(-1949210240 ^ var3, 4) + -222730821;
                            var2 = var1;

                            try {
                                var5 += 4;
                                if ((-6517913127152666265L ^ var3 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 862122482 ^ 589896024)));
                            } catch (IllegalArgumentException var12) {
                                var4 = (int)(Integer.reverse(var3 ^ 862122482 ^ 589896024) ^ -1403228486704023972L ^ -1403228486704023972L);
                            }

                            var5 += 2;
                            continue;
                        }
                    }
                } else {
                    if (var5 == -736902654) {
                        int var112 = (Integer.rotateLeft(-1127271536 ^ var3, 10) + -512434773) * -1127271535;

                        try {
                            var5 += 5;
                            if ((803263080383366699L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = Integer.reverse(var3 ^ -1508495520 ^ 589896024) + -2024687654 - -2024687654;
                        } catch (NoSuchElementException var7) {
                            var4 = (int)(Integer.reverse(var3 ^ -1508495520 ^ 589896024) ^ -6025654975879146150L ^ -6025654975879146150L);
                        }
                        continue;
                    }

                    if (var5 == -690326108) {
                        int var110 = Integer.rotateLeft(-379026683 ^ var3, 16) - 1208319190;
                        var110 = (int)(3159887807763508047L ^ var3 ^ -6412981720916034971L);
                        var2 = Math.min(var1 * Float.intBitsToFloat(-651091859 - -1720639379), 1.0F);

                        try {
                            var5 += 2;
                            if ((-4363557440033977577L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = (int)(Integer.reverse(var3 ^ 862122482 ^ 589896024) ^ 7162334245702086414L ^ 7162334245702086414L);
                        } catch (ArithmeticException var16) {
                            var4 = Integer.reverse(var3 ^ 862122482 ^ 589896024);
                        }

                        var5 += 3;
                        continue;
                    }

                    if (var5 == -514754975) {
                        int var106 = Integer.rotateLeft(931602405 ^ var3, 9) - -1111852042;
                        var106 = (int)(-777519818712224945L ^ var3 ^ -7007456871729051718L);
                        var4 = Integer.reverse(var3 ^ -496407872 ^ 589896024) + -808159965 - -808159965;
                        var106 = Integer.rotateLeft(-1375422492 ^ var3, 8) - 384820183;
                        var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 1121335044 ^ 589896024)));
                        var106 = Integer.rotateRight(-529169533 ^ var3, 15) + 848858136;
                        var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -1508495520 ^ 589896024)));
                        var5--;
                        continue;
                    }
                }
            } else if (var5 > -1738032756) {
                if (var5 > -1460236798) {
                    if (var5 == -937385740) {
                        int var119 = (Integer.rotateRight(-1908210982 ^ var3, 4) + 1048246177) * -1908210981;
                        var2 = 1.0F
                            - (float)Math.pow(id_1463(418826396 ^ -654915428) * var1 + 2.0F, Double.longBitsToDouble(6943283934855657424L ^ 2331597916428269520L))
                                / 2.0F;
                        var4 = Integer.reverse(var3 ^ -1629657137 ^ 589896024) + 707947477 - 707947477;
                        var119 = (Integer.rotateLeft(1512608888 ^ var3, 14) + -280520253) * 1512608889;
                        var4 = Integer.reverse(var3 ^ 862122482 ^ 589896024);
                        var5 += 5;
                        continue;
                    }

                    if (var5 == -902210357) {
                        int var114 = Integer.rotateRight(-1678449841 ^ var3, 6) - -419093044;
                        if (this.id_1414.id_0343() != this.id_1419) {
                            var114 = (int)(-4743496152392274804L ^ var3 ^ -7803723579303997050L);
                            var4 = Integer.reverse(var3 ^ -1393270098 ^ 589896024) + -1559364117 - -1559364117;
                            var114 = (int)(-31202860203933894L ^ var3 ^ -5250282848491777293L);
                            var4 = Integer.reverse(var3 ^ 2101522064 ^ 589896024) + 939029314 - 939029314;
                            var5++;
                        } else {
                            var4 = Integer.reverse(var3 ^ 394719099 ^ 589896024) + -487452130 - -487452130;
                            var114 = (Integer.rotateLeft(-485013195 ^ var3, 15) - -2077262682) * -485013195;
                            var114 = (int)(2424597996622900047L ^ var3 ^ 3702103042158096026L);
                            var4 = (int)(Integer.reverse(var3 ^ -1738032756 ^ 589896024) ^ -1233895062876658390L ^ -1233895062876658390L);
                        }
                        continue;
                    }

                    int var113 = (Integer.rotateRight(2016742163 ^ var3, 18) + -1832257912) * 2016742163;
                } else {
                    if (var5 == -1508495520) {
                        int var124 = Integer.rotateRight(-203787070 ^ var3, 17) + -1949187399;
                        if (!id_1462()) {
                            var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 1853083949 ^ 589896024)));
                        } else {
                            try {
                                var5 += 5;
                                if ((7226278647182100901L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = Integer.reverse(var3 ^ 578629968 ^ 589896024);
                            } catch (NoSuchElementException var15) {
                                var4 = Integer.reverse(var3 ^ 578629968 ^ 589896024) ^ -1752844059 ^ -1752844059;
                            }

                            var5--;
                        }
                        continue;
                    }

                    if (var5 == -1460236798) {
                        int var121 = Integer.rotateRight(-1090028310 ^ var3, 10) + 642105233;
                        var4 = Integer.reverse(var3 ^ -794636795 ^ 589896024);
                        var121 = (Integer.rotateLeft(1181903513 ^ var3, 11) + -1942452286) * 1181903513;
                        var121 = (int)(-8880882255852672177L ^ var3 ^ 8374587655554901072L);

                        try {
                            if ((-3775300472234593389L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = Integer.reverse(var3 ^ -1508495520 ^ 589896024) ^ -1778179188 ^ -1778179188;
                        } catch (IllegalArgumentException var6) {
                            var4 = (int)(Integer.reverse(var3 ^ -1508495520 ^ 589896024) ^ 1108830937985127253L ^ 1108830937985127253L);
                        }

                        var5 += 3;
                        continue;
                    }
                }
            } else {
                if (var5 == -1936449280) {
                    int var132 = Integer.rotateLeft(-2052911003 ^ var3, 3) - 857512822;
                    var132 = (int)(5121083537131629391L ^ var3 ^ -9097127098828905486L);

                    try {
                        var5++;
                        if ((-8248480500480925497L ^ var3 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -1508495520 ^ 589896024)));
                    } catch (UnsupportedOperationException var10) {
                        var4 = Integer.reverse(var3 ^ -1508495520 ^ 589896024) + -1121204282 - -1121204282;
                    }

                    var5 += 5;
                    continue;
                }

                if (var5 == -1793926013) {
                    int var130 = Integer.rotateLeft(1132245645 ^ var3, 11) - 813121102;
                    var130 = (int)(-9093299054706365617L ^ var3 ^ -4318807894188839347L);
                    if (!id_1462()) {
                        try {
                            var5 += 5;
                            if ((-7265996774188155375L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 1853083949 ^ 589896024)));
                        } catch (ArithmeticException var14) {
                            var4 = Integer.reverse(var3 ^ 1853083949 ^ 589896024);
                        }

                        var5 += 2;
                    } else {
                        try {
                            var5--;
                            if ((3837526248525991541L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = Integer.reverse(var3 ^ 578629968 ^ 589896024) + -1841897724 - -1841897724;
                        } catch (ArithmeticException var13) {
                            var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 578629968 ^ 589896024)));
                        }

                        var5 -= 4;
                    }
                    continue;
                }

                int var125 = (Integer.rotateRight(-987805289 ^ var3, 11) - -483948412) * -987805289;
                if (var5 == -1738032756) {
                    var125 = Integer.rotateLeft(2062942893 ^ var3, 18) - -400035282;
                    var125 = (int)(-5168816737170953393L ^ var3 ^ -6606636504893039272L);
                    var2 = (float)(1.0 - id_1459(1.0F - var1, id_1460(5809627462991859098L ^ 1197941444564471194L)));
                    var125 = (int)(6168172141672838798L ^ var3 ^ -9028838680437258526L);
                    var4 = Integer.reverse(var3 ^ 862122482 ^ 589896024);
                    var5 -= 2;
                    continue;
                }
            }

            int var126 = (Integer.rotateRight(-1472247302 ^ var3, 8) + 1678218369) * -1472247301;
            var4 = Integer.reverse(var3 ^ -1508495520 ^ 589896024);
        }
    }

    private boolean id_1426() {
        try {
            int var1 = -462481435;
            var1 = Integer.rotateLeft(var1 * 2057223067, 5) ^ 358950090;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 15);
            int var2 = var1 ^ -995975772;
            if ((var2 ^ var1) != -995975772) {
                int var10000 = (550341185 ^ var1) + 1702527439;
            }

            if ((614 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_1424.id_0179();
        }
    }

    private static String[] f9a8p93ijxupa(String var0) {
        return var0.split("\u0007\u0016", -1);
    }

    private void id_1438(Cls_024 var1) {
        int var3 = Cls_678.id_1446(1431407893);
        int var4 = var3 ^ -48476948;
        if ((var4 ^ var3) != -48476948) {
            int var10000 = (Integer.rotateLeft(-1471299079 ^ var3, 8) + 1707613282) * -1471299079;
            var10000 = (int)(7710003975354116943L ^ var3 ^ 2519908139973310511L);
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1690 != null) {
            boolean var2 = !mc.field_1690.method_31044().method_31034();
            if (var2 && !this.Cls_549) {
                this.id_1443();
            }

            if (!var2 && this.Cls_549) {
                this.FireFlyModule = true;
            }

            this.Cls_549 = var2;
            if (var2) {
                this.id_1454();
            }
        }
    }
}
