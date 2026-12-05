package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;

public final class Cls_691 {
    private final float id_2877;
    private final float id_10315;
    private final float id_10316;
    private final float id_10317;
    public static final Cls_691 KillEffectsModule = new Cls_691(0.0F, 0.0F, 0.0F, 0.0F);
    private static final int r6fug6nuncu = 251643445;
    private static final int ob12hbk = 1627137380;

    public Cls_691(float topLeftRadius, float topRightRadius, float bottomRightRadius, float bottomLeftRadius) {
        this.id_2877 = topLeftRadius;
        this.id_10315 = topRightRadius;
        this.id_10316 = bottomRightRadius;
        this.id_10317 = bottomLeftRadius;
    }



    public static Cls_691 bottom(float var0, float var1) {
        int var2 = Cls_680.id_8304(-1453187261);
        int var3 = var2 ^ -277519934;
        if ((var3 ^ var2) != -277519934) {
            int var10000 = Integer.rotateLeft(1175944833 ^ var2, 11) + -2127171366;
            var10000 = (int)(-8888468783005111473L ^ var2 ^ 6631694599762519194L);
        }

        return new Cls_691(0.0F, 0.0F, var1, var0);
    }

    @Override
    public final boolean equals(Object var1) {
        int var2 = -642229980;
        var2 = Integer.rotateLeft(var2 * 673666065, 6) ^ 924836043;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 7);
        int var3 = var2 ^ 1208834810;
        if ((var3 ^ var2) != 1208834810) {
            int var10000 = (-1850407970 ^ var2) - 618912366;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_691 that)) return false;
        return java.util.Objects.equals(this.id_2877, that.id_2877) && java.util.Objects.equals(this.id_10315, that.id_10315) && java.util.Objects.equals(this.id_10316, that.id_10316) && java.util.Objects.equals(this.id_10317, that.id_10317);
    }

    @Override
    public String toString() {
        int var1 = -489605729;
        var1 = Integer.rotateLeft(var1 * 500839723, 13) ^ 239932204;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -669666255;
        if ((var2 ^ var1) != -669666255) {
            int var10000 = (985956782 ^ var1) + -862851876;
        }

        return "BorderRadius{topLeftRadius="
            + this.id_2877
            + ", topRightRadius="
            + this.id_10315
            + ", bottomRightRadius="
            + this.id_10316
            + ", bottomLeftRadius="
            + this.id_10317
            + "}";
    }

    @Override
    public final int hashCode() {
        int var1 = Cls_680.id_8304(-1383143354);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 23);
        int var2 = var1 ^ 1260668401;
        if ((var2 ^ var1) != 1260668401) {
            int var10000 = (Integer.rotateRight(-425022025 ^ var1, 15) - -217536412) * -425022025;
        }

        return java.util.Objects.hash(this.id_2877, this.id_10315, this.id_10316, this.id_10317);
    }

    public static Cls_691 top(float var0, float var1) {
        int var4 = 0;
        int var2 = 1419654068;
        var2 = Integer.rotateLeft(var2 * 278354871, 5) ^ 870114319;
        var2 = Float.floatToIntBits(var0) ^ var2;
        var2 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var2, 8);
        int var3 = var2 - -1117930027;

        while (true) {
            switch (var2 - var3) {
                case -2033518844:
                    int var52 = (Integer.rotateRight(-1283941794 ^ var2, 9) - -1074245475) * -1283941793;
                    var3 = Integer.reverse(Integer.reverse(var2 - -497342427));
                    var52 = (Integer.rotateLeft(-1881696420 ^ var2, 4) - 1870197599) * -1881696419;
                    var3 = var2 - -1117930027 + -1475473295 - -1475473295;
                    var4 -= 5;
                    break;
                case -1455641295:
                    int var49 = Integer.rotateRight(-1482406129 ^ var2, 7) - 1363294732;
                    var3 = var2 - 675563178;
                    var49 = (Integer.rotateRight(1352179159 ^ var2, 13) - -958874556) * 1352179159;
                    var3 = var2 - 1766670606;
                    var49 = (Integer.rotateLeft(1626859376 ^ var2, 15) + -1033722421) * 1626859377;
                    var3 = var2 - -1117930027 ^ -1624049941 ^ -1624049941;
                    break;
                case -1117930027:
                    int var44 = (Integer.rotateLeft(2126698193 ^ var2, 18) + 1576379018) * 2126698193;
                    var44 = (int)(-4868258241511625905L ^ var2 ^ 912123073002001713L);
                    if (!Cls_834.id_0021()) {
                        var3 = Integer.reverse(Integer.reverse(var2 - -266111231));
                        var44 = (Integer.rotateLeft(1103649821 ^ var2, 11) - -73349442) * 1103649821;
                        var44 = (int)(-8972593087661151409L ^ var2 ^ 1815094798289775396L);
                        var3 = (int)(var2 - 1384370161 ^ -668590336307878424L ^ -668590336307878424L);
                        var4 -= 3;
                    } else {
                        var3 = (int)(var2 - -1450117615 ^ -6933158194978742150L ^ -6933158194978742150L);
                        var44 = (Integer.rotateRight(-680920425 ^ var2, 13) - 439547780) * -680920425;
                        var3 = Integer.reverse(Integer.reverse(var2 - 1704249164));
                        var4 += 5;
                    }
                    break;
                case -1078911358:
                    int var41 = Integer.rotateRight(-1191372565 ^ var2, 10) + 1795400624;
                    var41 = (int)(-1029991288842900182L ^ var2 ^ -8812901013235020104L);
                    var3 = var2 - 1518249327;
                    var41 = (int)(-4835819530411647083L ^ var2 ^ -7857502178510056426L);
                    var3 = Integer.reverse(Integer.reverse(var2 - -1117930027));
                    var4 += 5;
                    break;
                case -393297414:
                    int var39 = (Integer.rotateLeft(1586748149 ^ var2, 14) - 2017796838) * 1586748149;
                    var39 = (int)(-7196342326550795441L ^ var2 ^ 1504346424001205651L);

                    try {
                        if ((8677703435397166023L ^ var2 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var3 = (int)(var2 - -1117930027 ^ -7103545208080779405L ^ -7103545208080779405L);
                    } catch (IllegalStateException var8) {
                        var3 = var2 - -1117930027;
                    }

                    var4 -= 3;
                    break;
                case -374507677:
                    int var37 = (Integer.rotateRight(188688658 ^ var2, 4) + 1627625577) * 188688659;
                    var3 = var2 - 285226355 + -1854870654 - -1854870654;
                    var37 = (Integer.rotateRight(1852583986 ^ var2, 16) + 1668773193) * 1852583987;

                    try {
                        var4 -= 5;
                        if ((-2442984596142169577L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = var2 - -1117930027 ^ -1109920010 ^ -1109920010;
                    } catch (NoSuchElementException var9) {
                        var3 = var2 - -1117930027 + -1943708724 - -1943708724;
                    }

                    var4 += 5;
                    break;
                case 68172935:
                    int var34 = (Integer.rotateLeft(1540905080 ^ var2, 14) + 596661699) * 1540905081;
                    var3 = Integer.reverse(Integer.reverse(var2 - -336580358));
                    var34 = (Integer.rotateRight(504817851 ^ var2, 6) + -1457271328) * 504817851;
                    var3 = (int)(var2 - -234599697 ^ 2831297270641616189L ^ 2831297270641616189L);
                    var34 = Integer.rotateLeft(-1554728660 ^ var2, 7) - -878703729;
                    var3 = var2 - -1117930027 ^ -1962266350 ^ -1962266350;
                    var4--;
                    break;
                case 468067872:
                    int var33 = Integer.rotateLeft(-517104888 ^ var2, 15) + 1222862131;

                    try {
                        var4 -= 4;
                        var3 = var2 - -1117930027;
                    } catch (IllegalStateException var5) {
                        var3 = var2 - -1117930027 + -1423462921 - -1423462921;
                    }

                    var4 -= 3;
                    break;
                case 478975458:
                    int var32 = (Integer.rotateLeft(1191481656 ^ var2, 11) + -1645529853) * 1191481657;

                    try {
                        var4 -= 2;
                        if ((-8880944946725884719L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = var2 - -1117930027;
                    } catch (ArithmeticException var7) {
                        var3 = var2 - -1117930027 + -862466413 - -862466413;
                    }
                    break;
                case 1340256127:
                    int var30 = Integer.rotateRight(-1007702837 ^ var2, 11) + -1100772400;
                    var30 = (int)(3820106383172918217L ^ var2 ^ -9189376506131527722L);
                    var3 = Integer.reverse(Integer.reverse(var2 - -1117930027));
                    var4 -= 2;
                    break;
                case 1384370161:
                    int var29 = Integer.rotateLeft(-1713392408 ^ var2, 6) + -1502312621;
                    avcswdgkcs2();
                    throw null;
                case 1704249164:
                    int var28 = (Integer.rotateRight(1749378234 ^ var2, 16) + -1530605119) * 1749378235;
                    return new Cls_691(var0, var1, 0.0F, 0.0F);
                case 1713908528:
                    int var26 = (Integer.rotateRight(2042430911 ^ var2, 18) - -1035906724) * 2042430911;
                    var3 = (int)(var2 - 430073585 ^ 8178102759377463119L ^ 8178102759377463119L);
                    var26 = (Integer.rotateLeft(-1694746276 ^ var2, 6) - -924282529) * -1694746275;

                    try {
                        var4 += 3;
                        var3 = var2 - -1117930027;
                    } catch (IllegalArgumentException var6) {
                        var3 = var2 - -1117930027;
                    }

                    var4 += 2;
                    break;
                case 2111282730:
                    int var24 = Integer.rotateRight(1132513255 ^ var2, 11) - 821417012;
                    var3 = var2 - -1117930027 ^ 146575761 ^ 146575761;
                    var24 = Integer.rotateRight(1339313583 ^ var2, 12) - -1357707412;
                    var4 += 3;
                    break;
                default:
                    int var10000 = (Integer.rotateLeft(-758599407 ^ var2, 13) + -1968500662) * -758599407;
                    var10000 = (int)(1187295726272834383L ^ var2 ^ -4384110088785654491L);
                    var3 = var2 - -1117930027 ^ 1738804313 ^ 1738804313;
            }
        }
    }

    public static Cls_691 left(float var0, float var1) {
        int var2 = 872881422;
        var2 = Integer.rotateLeft(var2 * 538440997, 19) ^ 1726941146;
        var2 = Integer.rotateRight(Float.floatToIntBits(var0) ^ var2, 6);
        var2 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var2, 27);
        int var3 = var2 ^ -45093644;
        if ((var3 ^ var2) != -45093644) {
            int var10000 = (-917966342 ^ var2) + 1027945332;
        }

        return new Cls_691(var0, 0.0F, 0.0F, var1);
    }

    public static Cls_691 right(float var0, float var1) {
        int var2 = Cls_680.id_8304(-1804430391);
        var2 = Float.floatToIntBits(var0) ^ var2;
        var2 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var2, 8);
        int var3 = var2 ^ 120697735;
        if ((var3 ^ var2) != 120697735) {
            int var10000 = Integer.rotateRight(-1824317362 ^ var2, 5) - -646018899;
        }

        return new Cls_691(0.0F, var0, var1, 0.0F);
    }

    public static Cls_691 all(float var0) {
        int var1 = 1271166606;
        var1 = Integer.rotateLeft(var1 * -2012646885, 15) ^ -271705992;
        var1 = Float.floatToIntBits(var0) ^ var1;
        int var2 = var1 ^ 1973063039;
        if ((var2 ^ var1) != 1973063039) {
            int var10000 = (1046412273 ^ var1) - -614560137;
        }

        return new Cls_691(var0, var0, var0, var0);
    }

    public float topRightRadius() {
        int var1 = -1892637058;
        var1 = Integer.rotateLeft(var1 * 1801677661, 17) ^ -1176666673;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1917631384;
        if ((var2 ^ var1) != 1917631384) {
            int var10000 = (-42197530 ^ var1) + 1275836457;
        }

        return this.id_10315;
    }

    public float bottomLeftRadius() {
        int var1 = 1190070289;
        var1 = Integer.rotateLeft(var1 * -1141603829, 7) ^ 736789026;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -810800283;
        if ((var2 ^ var1) != -810800283) {
            int var10000 = (-1992088716 ^ var1) - 1054027446;
        }

        return this.id_10317;
    }

    public float topLeftRadius() {
        int var1 = Cls_680.id_8304(-1639919407);
        int var2 = var1 ^ 116425405;
        if ((var2 ^ var1) != 116425405) {
            int var10000 = Integer.rotateLeft(-1733275028 ^ var1, 6) - -2118673841;
        }

        return this.id_2877;
    }

    public float bottomRightRadius() {
        int var1 = Cls_680.id_8304(-1158128514);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 168988135;
        if ((var2 ^ var1) != 168988135) {
            int var10000 = (Integer.rotateLeft(-1326788199 ^ var1, 9) + 1892483266) * -1326788199;
            var10000 = (int)(8239475861293951823L ^ var1 ^ 160021935231158625L);
        }

        return this.id_10316;
    }

    public static Cls_691 topRight(float var0) {
        Cls_691 var1 = null;
        int var4 = 0;
        int var2 = 430625078;
        var2 = Integer.rotateLeft(var2 * 851230727, 18) ^ 1969758353;
        var2 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var2, 27);
        int var3 = -402295079 + var2 ^ 85303760 ^ 85303760;

        while (true) {
            var4 = var3 - var2;
            if (var4 > -402295079) {
                if (var4 > 1191415376) {
                    if (var4 > 1301033514) {
                        if (var4 == 1478200443) {
                            int var43 = (Integer.rotateRight(1074909334 ^ var2, 11) - -964304539) * 1074909335;
                            var1 = new Cls_691(0.0F, var0, 0.0F, 0.0F);

                            try {
                                var3 = -805165505 + var2;
                            } catch (IllegalArgumentException var10) {
                                var3 = -805165505 + var2 + 1334680434 - 1334680434;
                            }

                            var4--;
                            continue;
                        }

                        if (var4 == 1588945373) {
                            int var40 = Integer.rotateLeft(1258133737 ^ var2, 12) + 420684658;
                            var40 = (int)(-8624614476561978545L ^ var2 ^ -8009507788818956977L);
                            var3 = -796890041 + var2 ^ 1986257776 ^ 1986257776;
                            var40 = Integer.rotateLeft(771430664 ^ var2, 8) + -1782208717;

                            try {
                                var4 += 5;
                                var3 = -402295079 + var2;
                            } catch (ArithmeticException var8) {
                                var3 = -402295079 + var2 + 869842520 - 869842520;
                            }

                            var4 -= 4;
                            continue;
                        }

                        int var10000 = Integer.rotateLeft(1677952973 ^ var2, 15) - 550179086;
                        var10000 = (int)(-6435316281098572977L ^ var2 ^ -5868046166004277069L);
                    } else {
                        if (var4 == 1257933980) {
                            int var47 = Integer.rotateLeft(-1298841375 ^ var2, 9) + -1536132486;
                            var47 = (int)(8081690685668125519L ^ var2 ^ 2362282153015332254L);
                            var3 = (int)(-1660364826 + var2 ^ 3138080380041859106L ^ 3138080380041859106L);
                            var47 = (Integer.rotateRight(-1363947661 ^ var2, 8) + 740539944) * -1363947661;
                            var3 = -402295079 + var2;
                            var47 = Integer.rotateRight(1208881899 ^ var2, 12) + -1106122320;
                            var4 += 5;
                            continue;
                        }

                        if (var4 == 1301033514) {
                            int var45 = Integer.rotateRight(-157740021 ^ var2, 17) + -521728880;
                            var3 = Integer.reverse(Integer.reverse(1431061189 + var2));
                            var45 = Integer.rotateRight(-2146343541 ^ var2, 3) + -2038895856;

                            try {
                                var4 -= 4;
                                var3 = -402295079 + var2 ^ 1600048212 ^ 1600048212;
                            } catch (IllegalStateException var5) {
                                var3 = (int)(-402295079 + var2 ^ -6425072862703565151L ^ -6425072862703565151L);
                            }
                            continue;
                        }

                        int var44 = Integer.rotateRight(563523147 ^ var2, 7) + 362592848;
                    }
                } else if (var4 > 458538459) {
                    if (var4 == 1077067270) {
                        int var54 = Integer.rotateRight(2119055235 ^ var2, 18) + 1339447320;
                        var3 = -1497494847 + var2;
                        var54 = (Integer.rotateLeft(802013489 ^ var2, 8) + -834141142) * 802013489;
                        var54 = (int)(-1333224866679821489L ^ var2 ^ 2551433337364838191L);

                        try {
                            var4 -= 5;
                            if ((-2313547164457705669L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = -402295079 + var2 ^ -786489033 ^ -786489033;
                        } catch (ArithmeticException var7) {
                            var3 = (int)(-402295079 + var2 ^ 5711764001033635994L ^ 5711764001033635994L);
                        }

                        var4--;
                        continue;
                    }

                    if (var4 == 1191415376) {
                        int var51 = Integer.rotateLeft(-2106383671 ^ var2, 3) + -800139886;
                        var51 = (int)(4666165669200718671L ^ var2 ^ -1974684288142463918L);
                        var3 = 353352658 + var2 + 1055957177 - 1055957177;
                        var51 = (Integer.rotateRight(-1379753549 ^ var2, 8) + 250557416) * -1379753549;
                        var3 = -402295079 + var2 + 593883622 - 593883622;
                        var4++;
                        continue;
                    }
                } else {
                    if (var4 == -75231872) {
                        int var62 = (Integer.rotateLeft(-178871812 ^ var2, 17) - -1176814401) * -178871811;
                        throw null;
                    }

                    if (var4 == 458538459) {
                        int var58 = (Integer.rotateRight(1261380530 ^ var2, 12) + 521335241) * 1261380531;
                        var3 = Integer.reverse(Integer.reverse(178054099 + var2));
                        var58 = Integer.rotateRight(1278341511 ^ var2, 12) - 1047125652;
                        var3 = -402295079 + var2 + -1716704990 - -1716704990;
                        var58 = (Integer.rotateLeft(1798464061 ^ var2, 16) - -8944482) * 1798464061;
                        var58 = (int)(-6232757583240434865L ^ var2 ^ 7309486343681801936L);
                        var4--;
                        continue;
                    }

                    int var57 = Integer.rotateRight(-1533705909 ^ var2, 7) + -226998448;
                }
            } else if (var4 > -1317317700) {
                if (var4 > -805165505) {
                    if (var4 == -570938581) {
                        int var65 = (Integer.rotateRight(1380437114 ^ var2, 13) + -82877951) * 1380437115;
                        var3 = Integer.reverse(Integer.reverse(-589012494 + var2));
                        var65 = (Integer.rotateRight(-1960074282 ^ var2, 4) - -559516123) * -1960074281;
                        var3 = (int)(-1101695949 + var2 ^ -4761016307644440755L ^ -4761016307644440755L);
                        var65 = (Integer.rotateRight(583590367 ^ var2, 7) - 984676668) * 583590367;
                        var3 = Integer.reverse(Integer.reverse(-402295079 + var2));
                        var4 += 5;
                        continue;
                    }

                    if (var4 == -402295079) {
                        int var63 = (Integer.rotateLeft(-647399112 ^ var2, 14) + 1478708483) * -647399111;
                        if (!Cls_834.id_0025()) {
                            var3 = Integer.reverse(Integer.reverse(1478200443 + var2));
                            var63 = Integer.rotateRight(755653159 ^ var2, 8) - 2023655924;
                            var4 += 5;
                        } else {
                            try {
                                var4 += 4;
                                if ((8909731189822590673L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = Integer.reverse(Integer.reverse(-75231872 + var2));
                            } catch (ArithmeticException var9) {
                                var3 = (int)(-75231872 + var2 ^ -7867133959368827354L ^ -7867133959368827354L);
                            }
                        }
                        continue;
                    }
                } else {
                    if (var4 == -1249339777) {
                        int var68 = Integer.rotateLeft(-1506451831 ^ var2, 7) + 617877970;
                        var68 = (int)(7244023182201776975L ^ var2 ^ 2024512180962551006L);
                        var3 = 1926317462 + var2 ^ 1259048266 ^ 1259048266;
                        var68 = Integer.rotateLeft(1375599237 ^ var2, 13) - -232852138;
                        var68 = (int)(-7831948077055022257L ^ var2 ^ 6052982047645403983L);
                        var3 = -402295079 + var2 ^ 1003818281 ^ 1003818281;
                        continue;
                    }

                    if (var4 == -805165505) {
                        return var1;
                    }
                }
            } else {
                if (var4 == -1728335111) {
                    int var80 = Integer.rotateLeft(-860402612 ^ var2, 12) - -829432721;

                    try {
                        var4 -= 3;
                        var3 = (int)(-402295079 + var2 ^ 1682202430050014967L ^ 1682202430050014967L);
                    } catch (NoSuchElementException var6) {
                        var3 = (int)(-402295079 + var2 ^ 8316273421135144883L ^ 8316273421135144883L);
                    }

                    var4++;
                    continue;
                }

                if (var4 == -1703709370) {
                    int var78 = Integer.rotateLeft(-204578076 ^ var2, 17) - -1973708585;
                    var3 = (int)(-1802714149 + var2 ^ -8831527852140371474L ^ -8831527852140371474L);
                    var78 = (Integer.rotateRight(-1134532454 ^ var2, 10) + -737523231) * -1134532453;
                    var3 = -402295079 + var2 ^ -1670606235 ^ -1670606235;
                    var4 += 4;
                    continue;
                }

                int var72 = Integer.rotateLeft(-1717864632 ^ var2, 6) + -1640951565;
                if (var4 == -1317317700) {
                    var72 = Integer.rotateRight(1758454375 ^ var2, 16) - -1249244748;
                    var3 = -1854411214 + var2 ^ -701243448 ^ -701243448;
                    var72 = Integer.rotateLeft(-890650707 ^ var2, 12) - -1767123666;
                    var72 = (int)(602094286025321295L ^ var2 ^ -2427296050693161625L);
                    var3 = 770541340 + var2;
                    var72 = (Integer.rotateLeft(-1344209136 ^ var2, 8) + 1352434219) * -1344209135;
                    var3 = Integer.reverse(Integer.reverse(-402295079 + var2));
                    var4 += 4;
                    continue;
                }
            }

            int var73 = (Integer.rotateLeft(-2089690184 ^ var2, 3) + -282641789) * -2089690183;
            var3 = -402295079 + var2 + 1187014665 - 1187014665;
        }
    }

    private static CallSite s7aaq7too(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ r6fug6nuncu ^ var1.hashCode()) + var5 + ob12hbk + var8 ^ r6fug6nuncu, 18) + ob12hbk
                );
            }

            String[] var9 = rjnc8bkmzw0g(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public static Cls_691 topLeft(float var0) {
        int var1 = 1087741033;
        var1 = Integer.rotateLeft(var1 * -1393905963, 24) ^ -1618081045;
        var1 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var1, 11);
        int var2 = var1 ^ 1351902094;
        if ((var2 ^ var1) != 1351902094) {
            int var10000 = (272760807 ^ var1) - 944239707;
        }

        return new Cls_691(var0, 0.0F, 0.0F, 0.0F);
    }

    public static Cls_691 bottomLeft(float var0) {
        int var1 = Cls_680.id_8304(1638278044);
        var1 = Float.floatToIntBits(var0) ^ var1;
        int var2 = var1 ^ -1083022551;
        if ((var2 ^ var1) != -1083022551) {
            int var10000 = (Integer.rotateLeft(-556515147 ^ var1, 14) - 1144102) * -556515147;
            var10000 = (int)(2046585349237697359L ^ var1 ^ 2333008755437442332L);
        }

        return new Cls_691(0.0F, 0.0F, 0.0F, var0);
    }

    public static Cls_691 bottomRight(float var0) {
        int var1 = -576836618;
        var1 = Integer.rotateLeft(var1 * -681077799, 27) ^ -1306611333;
        var1 = Float.floatToIntBits(var0) ^ var1;
        int var2 = var1 ^ 1164508090;
        if ((var2 ^ var1) != 1164508090) {
            int var10000 = (-1728655284 ^ var1) + 2113738683;
        }

        return new Cls_691(0.0F, 0.0F, var0, 0.0F);
    }

    private static void avcswdgkcs2() {
        int var0 = 586646691;
        var0 = Integer.rotateLeft(var0 * 1956041889, 25) ^ 1136172755;
        int var1 = var0 ^ -410723674;
        if ((var1 ^ var0) != -410723674) {
            int var10000 = (-982295035 ^ var0) + 1730173744;
        }

        Cls_834.id_0022();
    }

    private static String[] rjnc8bkmzw0g(String var0) {
        return var0.split("\u0001\u0014", -1);
    }
}
