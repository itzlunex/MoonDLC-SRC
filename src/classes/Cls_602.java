package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_742;
import net.minecraft.class_7833;
import org.joml.Quaternionfc;
import org.joml.Vector2f;
import org.joml.Vector3f;
import us.movy.moondlc.mixin.accessors.GameRendererAccessor;

public class Cls_602 implements Cls_595 {
    private static float id_9364;
    private static float id_9365;
    private static Cls_468 id_9366 = new Cls_468();
    private static Cls_468 id_9367 = new Cls_468();
    private static int id_5349;
    private static final int xguvvqjk = 2088159816;
    private static final int dfy75yaszs3 = 1979093089;



    private static void id_9368(Cls_468 var0, Vector3f var1) {
        int var4 = 0;
        int var2 = -1241863857;
        var2 = Integer.rotateLeft(var2 * 1024765297, 28) ^ 8076467;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 11);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 8);
        int var3 = Integer.rotateLeft(var2 ^ 17177358, 8) + -163362236 - -163362236;

        while (true) {
            switch (Integer.rotateRight(var3, 8) ^ var2) {
                case 17177355:
                    int var70 = Integer.rotateLeft(-773725463 ^ var2, 13) + 1857558898;
                    var70 = (int)(1392541183872658255L ^ var2 ^ 7266702147221818231L);
                    if (!var0.id_7409) {
                        try {
                            if ((-8763610552760241017L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ 17177359, 8) ^ 619819507 ^ 619819507;
                        } catch (UnsupportedOperationException var10) {
                            var3 = Integer.rotateLeft(var2 ^ 17177359, 8) ^ 679648281 ^ 679648281;
                        }

                        var4++;
                    } else {
                        try {
                            var3 = (int)(Integer.rotateLeft(var2 ^ 17177357, 8) ^ 3516399154552180469L ^ 3516399154552180469L);
                        } catch (NoSuchElementException var9) {
                            var3 = Integer.rotateLeft(var2 ^ 17177357, 8) ^ -1388167342 ^ -1388167342;
                        }

                        var4 += 4;
                    }
                    break;
                case 17177356:
                    int var69 = (Integer.rotateRight(-446862313 ^ var2, 15) - -894585340) * -446862313;
                    id_6219(var1, var0.id_3007);
                    var3 = Integer.rotateLeft(var2 ^ 17177355, 8) ^ 482305333 ^ 482305333;
                    var4 -= 2;
                    break;
                case 17177357:
                    int var68 = (Integer.rotateLeft(-1834875404 ^ var2, 5) - -973318201) * -1834875403;
                    id_9369(var1, var0.id_0131);
                    var3 = Integer.rotateLeft(var2 ^ 17177359, 8) + 134431915 - 134431915;
                    var4++;
                    break;
                case 17177358:
                    int var65 = (Integer.rotateLeft(11613497 ^ var2, 3) + 433262882) * 11613497;
                    var65 = (int)(-4466555963270960305L ^ var2 ^ -3785131338345469482L);
                    if (var0.id_6909) {
                        try {
                            var4 += 4;
                            if ((-6674935296268834637L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ 17177356, 8);
                        } catch (IllegalArgumentException var11) {
                            var3 = Integer.rotateLeft(var2 ^ 17177356, 8);
                        }
                    } else {
                        var3 = Integer.rotateLeft(var2 ^ -1300054537, 8) ^ -420017650 ^ -420017650;
                        var65 = (Integer.rotateRight(-1212708490 ^ var2, 9) - 1133986949) * -1212708489;
                        var3 = (int)(Integer.rotateLeft(var2 ^ 17177355, 8) ^ 1744708118427668776L ^ 1744708118427668776L);
                        var4 -= 3;
                    }
                    break;
                case 17177359:
                    int var64 = (Integer.rotateRight(-1616618189 ^ var2, 6) + 1497688168) * -1616618189;
                    var1.add(var0.id_7977, var0.Cls_021, 0.0F);
                    return;
                case 17177360:
                    int var61 = Integer.rotateRight(818920130 ^ var2, 9) + -310035271;
                    var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 318782244, 8)));
                    var61 = (Integer.rotateLeft(1966422420 ^ var2, 17) - 902797351) * 1966422421;
                    var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 17177358, 8)));
                    var61 = Integer.rotateRight(-588875093 ^ var2, 14) + -1002014224;
                    var4 -= 3;
                    break;
                case 17177361:
                    int var59 = Integer.rotateRight(-1018629814 ^ var2, 11) + -1439508687;
                    var3 = Integer.rotateLeft(var2 ^ 1538656633, 8);
                    var59 = Integer.rotateRight(318766851 ^ var2, 5) + 1365082264;

                    try {
                        if ((7903462122346233045L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = Integer.rotateLeft(var2 ^ 17177358, 8) + 735553355 - 735553355;
                    } catch (NoSuchElementException var8) {
                        var3 = Integer.rotateLeft(var2 ^ 17177358, 8);
                    }

                    var4--;
                    break;
                case 17177362:
                    int var55 = Integer.rotateRight(707698823 ^ var2, 8) - 537071508;
                    var3 = Integer.rotateLeft(var2 ^ 1999841131, 8);
                    var55 = (Integer.rotateLeft(-865380771 ^ var2, 12) - -983755650) * -865380771;
                    var55 = (int)(1070159478346017615L ^ var2 ^ 986432466853671010L);
                    var3 = (int)(Integer.rotateLeft(var2 ^ -335821956, 8) ^ -106509818111808878L ^ -106509818111808878L);
                    var55 = (Integer.rotateRight(-993262050 ^ var2, 11) - -653108003) * -993262049;
                    var3 = Integer.rotateLeft(var2 ^ 17177358, 8);
                    var4++;
                    break;
                case 17177363:
                    int var52 = (Integer.rotateLeft(-1204253059 ^ var2, 10) - 1396105310) * -1204253059;
                    var52 = (int)(8829905479331539791L ^ var2 ^ -4760160657671104315L);
                    var3 = Integer.rotateLeft(var2 ^ 17177358, 8) + 1533785528 - 1533785528;
                    var52 = (Integer.rotateRight(-360401934 ^ var2, 16) + 1785686409) * -360401933;
                    var4 += 2;
                    break;
                case 17177364:
                    int var49 = (Integer.rotateLeft(414225340 ^ var2, 6) - 29328127) * 414225341;
                    var49 = (int)(2339131860246263215L ^ var2 ^ 8458311222091705661L);
                    var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -360929386, 8)));
                    var49 = (int)(3271110065299039938L ^ var2 ^ 6916159064986875675L);
                    var3 = Integer.rotateLeft(var2 ^ 17177358, 8) + -1678227200 - -1678227200;
                    break;
                case 17177365:
                    int var47 = Integer.rotateLeft(563554400 ^ var2, 7) + 363561691;
                    var47 = (int)(-4052882436907347231L ^ var2 ^ 8411549672482808403L);
                    var3 = (int)(Integer.rotateLeft(var2 ^ 17177358, 8) ^ -1760677418788072972L ^ -1760677418788072972L);
                    break;
                case 17177366:
                    int var43 = (Integer.rotateRight(-1168914381 ^ var2, 10) + -1803362968) * -1168914381;
                    var3 = Integer.rotateLeft(var2 ^ 1660454509, 8);
                    var43 = (Integer.rotateLeft(-1975291055 ^ var2, 4) + -1031236086) * -1975291055;
                    var43 = (int)(5256225696712551247L ^ var2 ^ 5163521121239776306L);
                    var3 = Integer.rotateLeft(var2 ^ 17177358, 8) + 1371343325 - 1371343325;
                    var43 = Integer.rotateLeft(-310266328 ^ var2, 16) + -955077101;
                    break;
                case 17177367:
                    int var37 = (Integer.rotateLeft(-1299902371 ^ var2, 9) - -1569023362) * -1299902371;
                    var37 = (int)(8086140976161418063L ^ var2 ^ -9101630698456265282L);
                    var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1112441017, 8)));
                    var37 = Integer.rotateLeft(-1397839935 ^ var2, 8) + -310120550;
                    var37 = (int)(7934227622124645199L ^ var2 ^ -1258611947390537239L);
                    var37 = (int)(2846108211466197040L ^ var2 ^ 3304900180742497071L);
                    var3 = Integer.rotateLeft(var2 ^ -409886066, 8) ^ -1713986192 ^ -1713986192;
                    var37 = (int)(2297716946388301233L ^ var2 ^ -4632001632223784425L);
                    var3 = Integer.rotateLeft(var2 ^ 17177358, 8);
                    var4 += 3;
                    break;
                case 17177368:
                    int var35 = (Integer.rotateRight(1986277714 ^ var2, 17) + 1518311465) * 1986277715;
                    var3 = Integer.rotateLeft(var2 ^ -621311057, 8) ^ -1575399622 ^ -1575399622;
                    var35 = Integer.rotateRight(-33693554 ^ var2, 18) - -971255699;

                    try {
                        var4--;
                        if ((-5351056878193304725L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = Integer.rotateLeft(var2 ^ 17177358, 8) + 818856284 - 818856284;
                    } catch (NoSuchElementException var7) {
                        var3 = Integer.rotateLeft(var2 ^ 17177358, 8);
                    }

                    var4 -= 2;
                    break;
                case 17177369:
                    int var32 = (Integer.rotateLeft(-2084253552 ^ var2, 3) + -114106197) * -2084253551;
                    var3 = Integer.rotateLeft(var2 ^ -1999751839, 8);
                    var32 = Integer.rotateLeft(-887774835 ^ var2, 12) - -1677971634;
                    var32 = (int)(695541916708957007L ^ var2 ^ -2157080073050931553L);
                    var3 = Integer.rotateLeft(var2 ^ 17177358, 8) ^ -1861816864 ^ -1861816864;
                    var4 -= 3;
                    break;
                case 17177370:
                    int var31 = (Integer.rotateRight(-836308742 ^ var2, 12) + -82522751) * -836308741;

                    try {
                        var4 -= 5;
                        if ((2276638415265516075L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = Integer.rotateLeft(var2 ^ 17177358, 8) ^ 1990620493 ^ 1990620493;
                    } catch (ArithmeticException var6) {
                        var3 = Integer.rotateLeft(var2 ^ 17177358, 8) ^ -1746082608 ^ -1746082608;
                    }

                    var4 -= 4;
                    break;
                case 17177371:
                    int var28 = Integer.rotateRight(-183774938 ^ var2, 17) - -1328811307;
                    var3 = (int)(Integer.rotateLeft(var2 ^ 1368211701, 8) ^ 7249730841746170458L ^ 7249730841746170458L);
                    var28 = (Integer.rotateRight(1387123799 ^ var2, 13) - 124409284) * 1387123799;
                    var28 = (int)(6749382046261145783L ^ var2 ^ -4387353601169090940L);
                    var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 17177358, 8)));
                    var4 += 5;
                    break;
                case 17177372:
                    int var27 = (Integer.rotateRight(-932729962 ^ var2, 12) - 1223386725) * -932729961;

                    try {
                        var4++;
                        if ((9161734286680256153L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = Integer.rotateLeft(var2 ^ 17177358, 8) ^ 227638942 ^ 227638942;
                    } catch (IllegalArgumentException var5) {
                        var3 = Integer.rotateLeft(var2 ^ 17177358, 8);
                    }

                    var4 += 2;
                    break;
                default:
                    int var10000 = (Integer.rotateLeft(1327430172 ^ var2, 12) - -1726093153) * 1327430173;
                    var3 = (int)(Integer.rotateLeft(var2 ^ 17177358, 8) ^ 7898899790142426685L ^ 7898899790142426685L);
            }
        }
    }

    private static double id_9370(class_243 var0) {
        int var1 = Cls_260.id_5181(-2096869997);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 27);
        int var2 = var1 ^ 498811813;
        if ((var2 ^ var1) != 498811813) {
            int var10000 = (Integer.rotateRight(-1631646154 ^ var1, 6) - 1031821253) * -1631646153;
        }

        return var0.method_10215();
    }

    private static boolean id_9371() {
        int var0 = -937295935;
        var0 = Integer.rotateLeft(var0 * 550473481, 5) ^ -1920179292;
        int var1 = var0 ^ -1445079407;
        if ((var1 ^ var0) != -1445079407) {
            int var10000 = (1643915600 ^ var0) + 1664120366;
        }

        return Cls_834.id_0025();
    }

    private static Vector2f id_9372(double var0, double var2, double var4) {
        int var6 = 1685097656;
        var6 = Integer.rotateLeft(var6 * 1614729327, 13) ^ -1384189852;
        var6 = (int)Double.doubleToLongBits(var0) ^ var6;
        var6 = Integer.rotateLeft((int)Double.doubleToLongBits(var2) ^ var6, 14);
        int var7 = var6 ^ 387993678;
        if ((var7 ^ var6) != 387993678) {
            int var10000 = (1934679286 ^ var6) - 1487031677;
        }

        return id_1059(var0, var2, var4);
    }

    private static Cls_468 id_9373() {
        int var0 = Cls_260.id_5181(-749228097);
        int var1 = var0 ^ -1523345009;
        if ((var1 ^ var0) != -1523345009) {
            int var10000 = (Integer.rotateLeft(1986278960 ^ var0, 17) + 1518350091) * 1986278961;
        }

        return id_9374();
    }

    private static Vector3f id_9369(Vector3f var0, Quaternionfc var1) {
        int var2 = Cls_260.id_5181(1286419270);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 13);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 15);
        int var3 = var2 ^ 233488690;
        if ((var3 ^ var2) != 233488690) {
            int var10000 = (Integer.rotateLeft(1095234164 ^ var2, 11) - -334234809) * 1095234165;
        }

        return var0.rotate(var1);
    }

    private static void Cls_341(Cls_468 var0) {
        int var1 = 1071847423;
        var1 = Integer.rotateLeft(var1 * -1529579137, 3) ^ -1533921865;
        int var2 = var1 ^ 507481696;
        if ((var2 ^ var1) != 507481696) {
            int var10000 = (568105375 ^ var1) - -1021566767;
        }

        id_9375(var0);
    }

    private static Vector2f id_9376(Vector3f var0, double var1) {
        int var3 = -1182414944;
        var3 = Integer.rotateLeft(var3 * 476639789, 27) ^ -1953562476;
        int var4 = var3 ^ 1847598888;
        if ((var4 ^ var3) != 1847598888) {
            int var10000 = (-676996984 ^ var3) - -788480590;
        }

        return id_9377(var0, var1);
    }

    private static void id_9375(Cls_468 var0) {
        class_4184 var1 = mc.method_1561().field_4686;
        class_243 var2 = var1.method_19326();
        var0.id_6318 = var2.method_10216();
        var0.id_7976 = var2.method_10214();
        var0.id_2888 = var2.method_10215();
        class_7833.field_40716.rotationDegrees(-var1.method_19330()).mul(class_7833.field_40714.rotationDegrees(var1.method_19329()), var0.id_6874);
        var0.id_6874.conjugate();
        var0.id_3403 = ((GameRendererAccessor)mc.field_1773).callGetFov(var1, mc.method_61966().method_60637(false), true);
        var0.id_7978 = false;
        var0.id_6909 = false;
        var0.id_7409 = false;
        if ((Boolean)mc.field_1690.method_42448().method_41753() && mc.method_1560() instanceof class_742 var3) {
            id_9378(var0, var3);
        }
    }

    private static void id_9378(Cls_468 var0, class_742 var1) {
        float var2 = mc.method_61966().method_60637(false);
        float var3 = var1.field_53039;
        float var4 = var1.field_53038;
        float var5 = var3 - var4;
        float var6 = -(var3 + var5 * var2);
        float var7 = class_3532.method_16439(var2, var1.field_7505, var1.field_7483);
        float var8 = class_3532.method_15374(var6 * 3.1415927F) * var7 * 0.5F;
        float var9 = -Math.abs(class_3532.method_15362(var6 * 3.1415927F) * var7);
        float var10 = class_3532.method_15374(var6 * 3.1415927F) * var7 * 3.0F;
        float var11 = Math.abs(class_3532.method_15362(var6 * 3.1415927F - 0.2F) * var7) * 5.0F;
        float var12 = var10 * 0.017453292F;
        float var13 = var11 * 0.017453292F;
        var0.id_6909 = var12 != 0.0F;
        if (var0.id_6909) {
            var0.id_3007.setAngleAxis(var12, 0.0F, 0.0F, 1.0F).conjugate();
        }

        var0.id_7409 = var13 != 0.0F;
        if (var0.id_7409) {
            var0.id_0131.setAngleAxis(var13, 1.0F, 0.0F, 0.0F).conjugate();
        }

        var0.id_7977 = var8;
        var0.Cls_021 = -var9;
        var0.id_7978 = true;
    }

    public static Vector2f id_1059(double var0, double var2, double var4) {
        int var8 = 526893568;
        var8 = Integer.rotateLeft(var8 * -1956123085, 25) ^ 732528360;
        var8 = (int)Double.doubleToLongBits(var0) ^ var8;
        var8 = (int)Double.doubleToLongBits(var2) ^ var8;
        int var9 = var8 ^ 1819355352;
        if ((var9 ^ var8) != 1819355352) {
            int var10000 = (1930881752 ^ var8) - -676123534;
        }

        Cls_468 var6 = id_9373();
        Vector3f var7 = new Vector3f((float)(var6.id_6318 - var0), (float)(var6.id_7976 - var2), (float)(var6.id_2888 - var4));
        id_9379(var7, var6.id_6874);
        if (var6.id_7978) {
            id_9368(var6, var7);
        }

        return id_9376(var7, var6.id_3403);
    }

    private static Cls_468 id_9374() {
        Cls_468 var0 = null;
        int var3 = 0;
        int var1 = -1204330807;
        var1 = Integer.rotateLeft(var1 * -46127567, 24) ^ -60254328;
        int var2 = Integer.rotateLeft(var1 ^ -564094477, 8);

        while (true) {
            switch (Integer.rotateRight(var2, 8) ^ var1) {
                case -2020196454:
                    int var48 = Integer.rotateLeft(-1031894847 ^ var1, 11) + -1850724710;
                    var48 = (int)(57463759690853199L ^ var1 ^ -5726182777742054327L);
                    var2 = Integer.rotateLeft(var1 ^ -1446360139, 8) + 276155909 - 276155909;
                    var48 = (Integer.rotateLeft(-1208239 ^ var1, 18) + 35789066) * -1208239;
                    var48 = (int)(4422321993346771791L ^ var1 ^ -9103882498269915281L);

                    try {
                        var3++;
                        if ((4518886847268549845L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = (int)(Integer.rotateLeft(var1 ^ -564094477, 8) ^ 933397452952723317L ^ 933397452952723317L);
                    } catch (IllegalStateException var6) {
                        var2 = Integer.rotateLeft(var1 ^ -564094477, 8) + -379435438 - -379435438;
                    }

                    var3 += 4;
                    break;
                case -1793702902:
                    int var47 = Integer.rotateRight(-1425735602 ^ var1, 8) - -1174886227;

                    try {
                        var3 -= 3;
                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -564094477, 8)));
                    } catch (IllegalStateException var8) {
                        var2 = Integer.rotateLeft(var1 ^ -564094477, 8) ^ 953298558 ^ 953298558;
                    }

                    var3 -= 5;
                    break;
                case -773573073:
                    int var46 = (Integer.rotateRight(1688141970 ^ var1, 15) + 866037993) * 1688141971;

                    try {
                        var3 -= 5;
                        if ((-7178944464607457265L ^ var1 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var2 = Integer.rotateLeft(var1 ^ -564094477, 8) ^ 125158972 ^ 125158972;
                    } catch (NoSuchElementException var9) {
                        var2 = Integer.rotateLeft(var1 ^ -564094477, 8) ^ -1135630517 ^ -1135630517;
                    }

                    var3 += 2;
                    break;
                case -710451682:
                    int var40 = Integer.rotateLeft(1602736101 ^ var1, 14) - -1781543946;
                    var40 = (int)(-7118676054980105393L ^ var1 ^ 4521758174339438523L);
                    var2 = Integer.rotateLeft(var1 ^ -2113223975, 8) ^ -1917486195 ^ -1917486195;
                    var40 = (Integer.rotateLeft(-1169575019 ^ var1, 10) - -1823842746) * -1169575019;
                    var40 = (int)(8717594111765703503L ^ var1 ^ -4170189106485568473L);
                    var40 = (int)(-999667203041243362L ^ var1 ^ 1334075457252510097L);
                    var2 = Integer.rotateLeft(var1 ^ 775642669, 8) + 558274016 - 558274016;
                    var40 = (int)(526319050683624114L ^ var1 ^ 5023309888793846602L);
                    var2 = (int)(Integer.rotateLeft(var1 ^ -564094477, 8) ^ -1487020889913906792L ^ -1487020889913906792L);
                    var3 -= 5;
                    break;
                case -564094477:
                    int var39 = (Integer.rotateLeft(-2140451276 ^ var1, 3) - -1856235641) * -2140451275;
                    if (id_5349 <= 0) {
                        try {
                            var3 -= 2;
                            var2 = Integer.rotateLeft(var1 ^ 988821582, 8);
                        } catch (UnsupportedOperationException var10) {
                            var2 = (int)(Integer.rotateLeft(var1 ^ 988821582, 8) ^ 8222037859895787996L ^ 8222037859895787996L);
                        }
                    } else {
                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 529071778, 8)));
                    }
                    break;
                case -400812065:
                    return var0;
                case 30298437:
                    int var37 = Integer.rotateLeft(-895352692 ^ var1, 12) - -1912885201;
                    var2 = Integer.rotateLeft(var1 ^ -498120237, 8) ^ 231954540 ^ 231954540;
                    var37 = (Integer.rotateLeft(-1869830660 ^ var1, 5) - -2056931137) * -1869830659;
                    var2 = (int)(Integer.rotateLeft(var1 ^ -564094477, 8) ^ -6843329726105160996L ^ -6843329726105160996L);
                    var3++;
                    break;
                case 69596217:
                    int var34 = (Integer.rotateLeft(1983996753 ^ var1, 17) + 1447601674) * 1983996753;
                    var34 = (int)(-5407752863133406385L ^ var1 ^ 7469364130453439542L);
                    var2 = Integer.rotateLeft(var1 ^ 1400146093, 8) ^ 1875205728 ^ 1875205728;
                    var34 = (Integer.rotateRight(1339061914 ^ var1, 12) + -1365509151) * 1339061915;
                    var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -564094477, 8)));
                    break;
                case 335743113:
                    int var32 = Integer.rotateLeft(-402550687 ^ var1, 16) + 479075066;
                    var32 = (int)(3076871535950359375L ^ var1 ^ -9094875299015165769L);

                    try {
                        var3 -= 2;
                        var2 = Integer.rotateLeft(var1 ^ -564094477, 8) + -1057492329 - -1057492329;
                    } catch (IllegalStateException var4) {
                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -564094477, 8)));
                    }
                    break;
                case 516878995:
                    int var29 = Integer.rotateLeft(-680496984 ^ var1, 13) + 452674451;
                    var2 = (int)(Integer.rotateLeft(var1 ^ -1863194653, 8) ^ -3662695152175973165L ^ -3662695152175973165L);
                    var29 = (Integer.rotateLeft(-1383645867 ^ var1, 8) - 129895558) * -1383645867;
                    var29 = (int)(8013473187529812815L ^ var1 ^ -2620950834670111814L);

                    try {
                        var3 -= 3;
                        if ((5834282504755053811L ^ var1 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var2 = Integer.rotateLeft(var1 ^ -564094477, 8);
                    } catch (IllegalArgumentException var5) {
                        var2 = Integer.rotateLeft(var1 ^ -564094477, 8);
                    }
                    break;
                case 529071778:
                    int var27 = (Integer.rotateLeft(217715121 ^ var1, 4) + -1767521366) * 217715121;
                    var27 = (int)(-3582402894888637617L ^ var1 ^ -9049839302741577408L);
                    var0 = id_9366;

                    try {
                        var2 = Integer.rotateLeft(var1 ^ -400812065, 8);
                    } catch (UnsupportedOperationException var11) {
                        var2 = Integer.rotateLeft(var1 ^ -400812065, 8) ^ 552723899 ^ 552723899;
                    }
                    break;
                case 588019761:
                    int var24 = (Integer.rotateLeft(1329801396 ^ var1, 12) - -1652585209) * 1329801397;
                    var2 = Integer.rotateLeft(var1 ^ -285204074, 8) ^ -97791814 ^ -97791814;
                    var24 = Integer.rotateRight(-838645273 ^ var1, 12) - -154955212;
                    var2 = (int)(Integer.rotateLeft(var1 ^ -564094477, 8) ^ 6178522083688513393L ^ 6178522083688513393L);
                    var24 = (Integer.rotateRight(57808531 ^ var1, 3) + 1865308936) * 57808531;
                    break;
                case 988821582:
                    int var21 = (Integer.rotateRight(1852991578 ^ var1, 16) + 1681408545) * 1852991579;
                    id_4581(id_9367);
                    var0 = id_9367;
                    var2 = Integer.rotateLeft(var1 ^ -400812065, 8);
                    var21 = Integer.rotateLeft(1272077413 ^ var1, 12) - 852938614;
                    var21 = (int)(-8547565632309892273L ^ var1 ^ 1855627194936114960L);
                    var3++;
                    break;
                case 1564220071:
                    int var20 = (Integer.rotateRight(-331150726 ^ var1, 16) + -1602493439) * -331150725;

                    try {
                        var3 -= 3;
                        if ((-7083986366270477787L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = Integer.rotateLeft(var1 ^ -564094477, 8) + 1406362703 - 1406362703;
                    } catch (IllegalStateException var7) {
                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -564094477, 8)));
                    }

                    var3 += 2;
                    break;
                default:
                    int var10000 = Integer.rotateRight(-600630137 ^ var1, 14) - -1366420588;
                    var2 = Integer.rotateLeft(var1 ^ -564094477, 8);
            }
        }
    }

    private static Vector3f id_9379(Vector3f var0, Quaternionfc var1) {
        int var2 = 920804100;
        var2 = Integer.rotateLeft(var2 * -1696657133, 17) ^ 1225400587;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 5);
        int var3 = var2 ^ 784571776;
        if ((var3 ^ var2) != 784571776) {
            int var10000 = (404866692 ^ var2) - -46360878;
        }

        return var0.rotate(var1);
    }

    private static String[] ukp0aiw5rc4fi(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite lmt34lxp(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ xguvvqjk ^ var1.hashCode()) + var5 + dfy75yaszs3 + var8 ^ xguvvqjk, 12) + dfy75yaszs3
                );
            }

            String[] var9 = ukp0aiw5rc4fi(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static void id_4581(Cls_468 var0) {
        int var1 = 623733286;
        var1 = Integer.rotateLeft(var1 * 782435049, 10) ^ -1189313572;
        int var2 = var1 ^ -567527914;
        if ((var2 ^ var1) != -567527914) {
            int var10000 = (-83796944 ^ var1) + -1468041850;
        }

        id_9375(var0);
    }

    public static Vector2f FlameHandsModule(class_243 var0) {
        int var1 = -2037925262;
        var1 = Integer.rotateLeft(var1 * 439966505, 22) ^ -2033115917;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 9);
        int var2 = var1 ^ -442665151;
        if ((var2 ^ var1) != -442665151) {
            int var10000 = (1662700851 ^ var1) + -1037241560;
        }

        return id_9372(var0.method_10216(), var0.method_10214(), id_9370(var0));
    }

    private static Vector2f id_9377(Vector3f var0, double var1) {
        float var3 = mc.method_22683().method_4486() / 2.0F;
        float var4 = mc.method_22683().method_4502() / 2.0F;
        float var5 = var0.x;
        float var6 = var0.y;
        float var7 = var0.z;
        double var8 = var4 / (var7 * Math.tan(Math.toRadians(var1 / 2.0)));
        return var7 < 0.0F ? new Vector2f((float)(-var5 * var8 + var3), (float)(var4 - var6 * var8)) : new Vector2f(3.4028235E38F, 3.4028235E38F);
    }

    public static void id_1060() {
        int var2 = 0;
        int var0 = Cls_260.id_5181(448187544);
        int var1 = (int)((var0 ^ -677600117 ^ -455657894) + -455657894 ^ -654590086429305137L ^ -654590086429305137L);

        while (true) {
            var2 = var1 - -455657894 ^ -455657894 ^ var0;
            if (var2 == -993995405) {
                int var10000 = (Integer.rotateLeft(-1302457232 ^ var0, 9) + -1648224053) * -1302457231;
                var1 = Integer.reverse(Integer.reverse((var0 ^ 380200195 ^ -455657894) + -455657894));
                var10000 = (Integer.rotateLeft(-963325968 ^ var0, 11) + 274910539) * -963325967;

                try {
                    var2 += 5;
                    if ((3063918263130231621L ^ var0 | 1L) == 0L) {
                        throw new ArithmeticException();
                    }

                    var1 = (var0 ^ -677600117 ^ -455657894) + -455657894 ^ -1932055839 ^ -1932055839;
                } catch (ArithmeticException var7) {
                    var1 = Integer.reverse(Integer.reverse((var0 ^ -677600117 ^ -455657894) + -455657894));
                }

                var2 -= 5;
            } else if (var2 != -164772849) {
                if (var2 != -2047895540) {
                    switch (var2) {
                        case -1106754531:
                            int var56 = Integer.rotateRight(482983174 ^ var0, 6) - -2134146315;
                            var1 = (int)((var0 ^ -1477139479 ^ -455657894) + -455657894 ^ -2419801990115782350L ^ -2419801990115782350L);
                            var56 = (Integer.rotateRight(1696534102 ^ var0, 15) - 1126194085) * 1696534103;

                            try {
                                if ((4926092324707327659L ^ var0 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var1 = (int)((var0 ^ -677600117 ^ -455657894) + -455657894 ^ -5688537100995200287L ^ -5688537100995200287L);
                            } catch (NoSuchElementException var6) {
                                var1 = (var0 ^ -677600117 ^ -455657894) + -455657894;
                            }

                            var2 += 4;
                            break;
                        case -947609447:
                            int var53 = (Integer.rotateLeft(-66151087 ^ var0, 18) + -1977439222) * -66151087;
                            var53 = (int)(4520544665590885199L ^ var0 ^ -7230385053283790679L);
                            var1 = (var0 ^ 737603327 ^ -455657894) + -455657894 ^ 804727859 ^ 804727859;
                            var53 = (Integer.rotateRight(-1587409130 ^ var0, 7) - -1891798299) * -1587409129;

                            try {
                                var2 += 4;
                                if ((8172777903559230265L ^ var0 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var1 = (int)((var0 ^ -677600117 ^ -455657894) + -455657894 ^ -5502656413747874901L ^ -5502656413747874901L);
                            } catch (UnsupportedOperationException var5) {
                                var1 = (int)((var0 ^ -677600117 ^ -455657894) + -455657894 ^ -8640967801782563449L ^ -8640967801782563449L);
                            }
                            break;
                        case -896797406:
                            int var50 = (Integer.rotateRight(1698629982 ^ var0, 15) - 1191166365) * 1698629983;
                            Cls_341(id_9366);
                            var50 = (int)(3772254961720072103L ^ var0 ^ -8737744427639257758L);
                            var1 = Integer.reverse(Integer.reverse((var0 ^ -794220087 ^ -455657894) + -455657894));
                            var50 = (int)(-8221961224277364898L ^ var0 ^ -8153530313111587302L);
                            var1 = Integer.reverse(Integer.reverse((var0 ^ -778410742 ^ -455657894) + -455657894));
                            break;
                        case -778410742:
                            int var49 = (Integer.rotateRight(-1126980142 ^ var0, 10) + -503401559) * -1126980141;
                            return;
                        case -677600117:
                            int var46 = (Integer.rotateRight(1486006814 ^ var0, 14) - -1105184547) * 1486006815;
                            if (id_5349++ == 0) {
                                try {
                                    var2 += 3;
                                    if ((-6970789787080925895L ^ var0 | 1L) == 0L) {
                                        throw new IllegalStateException();
                                    }

                                    var1 = (int)((var0 ^ -896797406 ^ -455657894) + -455657894 ^ -5821792598729377730L ^ -5821792598729377730L);
                                } catch (IllegalStateException var10) {
                                    var1 = (var0 ^ -896797406 ^ -455657894) + -455657894;
                                }

                                var2 -= 2;
                            } else {
                                var46 = (int)(2683154011191022731L ^ var0 ^ 704296411536156585L);
                                var1 = (var0 ^ -778410742 ^ -455657894) + -455657894 ^ 536173622 ^ 536173622;
                            }
                            break;
                        case -348276281:
                            int var45 = (Integer.rotateRight(-303653121 ^ var0, 16) - -750067684) * -303653121;

                            try {
                                var2++;
                                if ((-2823012890314956347L ^ var0 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var1 = Integer.reverse(Integer.reverse((var0 ^ -677600117 ^ -455657894) + -455657894));
                            } catch (IllegalStateException var4) {
                                var1 = (var0 ^ -677600117 ^ -455657894) + -455657894 + 628045060 - 628045060;
                            }

                            var2 += 3;
                            break;
                        case -333054692:
                            int var43 = Integer.rotateLeft(100077004 ^ var0, 3) - -1119335697;
                            var1 = (int)((var0 ^ -289590747 ^ -455657894) + -455657894 ^ -3493812556621742210L ^ -3493812556621742210L);
                            var43 = Integer.rotateRight(1363667202 ^ var0, 13) + -602745223;

                            try {
                                if ((4968445110598957403L ^ var0 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var1 = (var0 ^ -677600117 ^ -455657894) + -455657894;
                            } catch (UnsupportedOperationException var8) {
                                var1 = (var0 ^ -677600117 ^ -455657894) + -455657894 ^ -366125877 ^ -366125877;
                            }

                            var2 -= 4;
                            break;
                        case -20617217:
                            int var41 = (Integer.rotateRight(1616352922 ^ var0, 15) + -1359422495) * 1616352923;
                            var1 = (var0 ^ -1865573755 ^ -455657894) + -455657894 ^ -1516034313 ^ -1516034313;
                            var41 = (Integer.rotateRight(-157491905 ^ var0, 17) - -514037284) * -157491905;

                            try {
                                var2 -= 5;
                                var1 = Integer.reverse(Integer.reverse((var0 ^ -677600117 ^ -455657894) + -455657894));
                            } catch (IllegalStateException var3) {
                                var1 = (var0 ^ -677600117 ^ -455657894) + -455657894 ^ 150369563 ^ 150369563;
                            }
                            break;
                        case 158495715:
                            int var40 = (Integer.rotateRight(1896748018 ^ var0, 17) + -1257109111) * 1896748019;

                            try {
                                var2 -= 4;
                                if ((4380795171582665043L ^ var0 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var1 = Integer.reverse(Integer.reverse((var0 ^ -677600117 ^ -455657894) + -455657894));
                            } catch (NoSuchElementException var9) {
                                var1 = (var0 ^ -677600117 ^ -455657894) + -455657894;
                            }

                            var2 += 2;
                            break;
                        case 1358804126:
                            int var35 = (Integer.rotateLeft(-1390505324 ^ var0, 8) - -82747609) * -1390505323;
                            var1 = (var0 ^ 610741067 ^ -455657894) + -455657894;
                            var35 = Integer.rotateLeft(-1054731647 ^ var0, 11) + 1736301786;
                            var35 = (int)(256912695068257103L ^ var0 ^ -8932745712429847824L);
                            var1 = Integer.reverse(Integer.reverse((var0 ^ -677600117 ^ -455657894) + -455657894));
                            var35 = (Integer.rotateLeft(-1521984227 ^ var0, 7) - 136373694) * -1521984227;
                            var35 = (int)(7492568249517009743L ^ var0 ^ 1959209986365678116L);
                            break;
                        case 1467201840:
                            int var33 = Integer.rotateRight(994466690 ^ var0, 10) + 836940793;
                            var33 = (int)(3888757982173129875L ^ var0 ^ -5413100827659090370L);
                            var1 = (int)((var0 ^ -677600117 ^ -455657894) + -455657894 ^ -4004103726765211488L ^ -4004103726765211488L);
                            var2 += 3;
                            break;
                        default:
                            int var32 = Integer.rotateRight(-1212105298 ^ var0, 9) - 1152685901;
                            var1 = Integer.reverse(Integer.reverse((var0 ^ -677600117 ^ -455657894) + -455657894));
                    }
                } else {
                    int var58 = (Integer.rotateRight(1691725174 ^ var0, 15) - 977117317) * 1691725175;
                    var58 = (int)(1063120625622796434L ^ var0 ^ 1177651674672771152L);
                    var1 = (int)((var0 ^ 1858897111 ^ -455657894) + -455657894 ^ -6880787033810873758L ^ -6880787033810873758L);
                    var58 = (int)(2158658674081224329L ^ var0 ^ -3732978962835073477L);
                    var1 = (int)((var0 ^ -677600117 ^ -455657894) + -455657894 ^ -4776361785633769417L ^ -4776361785633769417L);
                }
            } else {
                int var61 = (Integer.rotateRight(-567175853 ^ var0, 14) + -329337784) * -567175853;
                var1 = (var0 ^ -876440693 ^ -455657894) + -455657894 ^ 311655794 ^ 311655794;
                var61 = (Integer.rotateRight(96850134 ^ var0, 3) - -1219368667) * 96850135;
                var1 = (var0 ^ -677600117 ^ -455657894) + -455657894 + -1466171912 - -1466171912;
                var2 -= 4;
            }
        }
    }

    public static void id_1061() {
        int var2 = 0;
        int var0 = 797159988;
        var0 = Integer.rotateLeft(var0 * 859214809, 23) ^ 18874960;
        int var1 = Integer.reverse(Integer.reverse((var0 ^ -1519676375 ^ 545714348) + 545714348));

        while (true) {
            var2 = var1 - 545714348 ^ 545714348 ^ var0;
            if (var2 > -1519676375) {
                if (var2 > -696152822) {
                    if (var2 > 417777779) {
                        if (var2 == 497044260) {
                            int var42 = (Integer.rotateRight(510688818 ^ var0, 6) + -1275271351) * 510688819;
                            throw null;
                        }

                        if (var2 == 951590651) {
                            int var39 = Integer.rotateLeft(-1070070456 ^ var0, 11) + 1260798707;
                            var1 = (var0 ^ -604320716 ^ 545714348) + 545714348;
                            var39 = (Integer.rotateLeft(-376956555 ^ var0, 16) - 1272493158) * -376956555;
                            var39 = (int)(3115003612813912911L ^ var0 ^ -7791083206891406428L);
                            var1 = (var0 ^ -1519676375 ^ 545714348) + 545714348;
                            continue;
                        }

                        if (var2 == 1927875429) {
                            int var10000 = (Integer.rotateLeft(597117969 ^ var0, 7) + 1404032330) * 597117969;
                            var10000 = (int)(-2223122161762768049L ^ var0 ^ 4118686007689768858L);
                            var1 = (int)((var0 ^ -389409438 ^ 545714348) + 545714348 ^ -3228763016959308213L ^ -3228763016959308213L);
                            var10000 = (Integer.rotateLeft(-1161703556 ^ var0, 10) - -1579827393) * -1161703555;

                            try {
                                if ((-3211484741130153055L ^ var0 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var1 = (var0 ^ -1519676375 ^ 545714348) + 545714348;
                            } catch (UnsupportedOperationException var3) {
                                var1 = (var0 ^ -1519676375 ^ 545714348) + 545714348 + 1462973479 - 1462973479;
                            }
                            continue;
                        }
                    } else {
                        if (var2 == -501764125) {
                            int var46 = (Integer.rotateRight(-1918654177 ^ var0, 4) - 724507132) * -1918654177;
                            if (id_5349 > 0) {
                                var46 = (int)(-627788135101502046L ^ var0 ^ -5658748123516615870L);
                                var1 = Integer.reverse(Integer.reverse((var0 ^ -1861500625 ^ 545714348) + 545714348));
                            } else {
                                var1 = (var0 ^ -1567523359 ^ 545714348) + 545714348 ^ 243106025 ^ 243106025;
                                var46 = Integer.rotateRight(1301947875 ^ var0, 12) + 1778922936;
                                var1 = (var0 ^ -881768416 ^ 545714348) + 545714348 + 1600017415 - 1600017415;
                                var2--;
                            }
                            continue;
                        }

                        if (var2 == 417777779) {
                            int var43 = Integer.rotateRight(-701471294 ^ var0, 13) + -197529159;
                            var1 = (int)((var0 ^ 63414356 ^ 545714348) + 545714348 ^ 6011964978425483836L ^ 6011964978425483836L);
                            var43 = Integer.rotateRight(1794387435 ^ var0, 16) + -135319888;
                            var43 = (int)(858438639604687359L ^ var0 ^ 8050521356667304450L);
                            var1 = (var0 ^ -1519676375 ^ 545714348) + 545714348;
                            var2--;
                            continue;
                        }
                    }
                } else if (var2 > -941126524) {
                    if (var2 == -881768416) {
                        int var52 = (Integer.rotateRight(-1701374950 ^ var0, 6) + -1129771423) * -1701374949;
                        return;
                    }

                    if (var2 == -696152822) {
                        int var50 = (Integer.rotateRight(2047480695 ^ var0, 18) - -879363420) * 2047480695;
                        var1 = (var0 ^ -1995459459 ^ 545714348) + 545714348;
                        var50 = (Integer.rotateRight(629694238 ^ var0, 7) - -1881070627) * 629694239;

                        try {
                            var1 = (var0 ^ -1519676375 ^ 545714348) + 545714348;
                        } catch (UnsupportedOperationException var4) {
                            var1 = (var0 ^ -1519676375 ^ 545714348) + 545714348;
                        }
                        continue;
                    }

                    int var49 = Integer.rotateLeft(-1158035636 ^ var0, 10) - -1466121873;
                } else {
                    if (var2 == -966501323) {
                        int var56 = (Integer.rotateRight(1933597886 ^ var0, 17) - -114763203) * 1933597887;
                        var1 = Integer.reverse(Integer.reverse((var0 ^ -2022409869 ^ 545714348) + 545714348));
                        var56 = Integer.rotateRight(-154531286 ^ var0, 17) + -422258095;

                        try {
                            var2 += 3;
                            if ((-5170908990411991641L ^ var0 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var1 = (var0 ^ -1519676375 ^ 545714348) + 545714348 ^ 161440893 ^ 161440893;
                        } catch (IllegalArgumentException var5) {
                            var1 = Integer.reverse(Integer.reverse((var0 ^ -1519676375 ^ 545714348) + 545714348));
                        }

                        var2 -= 2;
                        continue;
                    }

                    if (var2 == -941126524) {
                        int var53 = Integer.rotateRight(1632371819 ^ var0, 15) + -862836688;
                        var1 = (var0 ^ -1372877787 ^ 545714348) + 545714348 + -1033368091 - -1033368091;
                        var53 = (Integer.rotateLeft(-1002984687 ^ var0, 11) + -954509750) * -1002984687;
                        var53 = (int)(469787423335050063L ^ var0 ^ -637115198813396773L);

                        try {
                            var2--;
                            var1 = (var0 ^ -1519676375 ^ 545714348) + 545714348;
                        } catch (ArithmeticException var6) {
                            var1 = (int)((var0 ^ -1519676375 ^ 545714348) + 545714348 ^ -1745062640167532302L ^ -1745062640167532302L);
                        }

                        var2 += 2;
                        continue;
                    }
                }
            } else if (var2 > -1878494873) {
                if (var2 > -1857533600) {
                    if (var2 == -1821405595) {
                        int var60 = Integer.rotateRight(1905908807 ^ var0, 17) - -973124652;
                        var1 = Integer.reverse(Integer.reverse((var0 ^ -1037284109 ^ 545714348) + 545714348));
                        var60 = (Integer.rotateRight(669952178 ^ var0, 7) + -633074487) * 669952179;
                        var60 = (int)(-6334654344912549131L ^ var0 ^ 8047885836790595068L);
                        var1 = (var0 ^ -1519676375 ^ 545714348) + 545714348;
                        var2++;
                        continue;
                    }

                    if (var2 == -1519676375) {
                        int var58 = (Integer.rotateLeft(775155761 ^ var0, 8) + -1666730710) * 775155761;
                        var58 = (int)(-1404738202462000305L ^ var0 ^ 4713161158502675667L);
                        if (id_9371()) {
                            try {
                                var2 -= 5;
                                var1 = (var0 ^ 497044260 ^ 545714348) + 545714348 + 479330841 - 479330841;
                            } catch (NoSuchElementException var8) {
                                var1 = (var0 ^ 497044260 ^ 545714348) + 545714348 + -423919529 - -423919529;
                            }

                            var2 -= 4;
                        } else {
                            try {
                                if ((-2047868565136928179L ^ var0 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var1 = (int)((var0 ^ -501764125 ^ 545714348) + 545714348 ^ 946135766894957258L ^ 946135766894957258L);
                            } catch (IllegalStateException var7) {
                                var1 = (int)((var0 ^ -501764125 ^ 545714348) + 545714348 ^ -3507510324297883522L ^ -3507510324297883522L);
                            }
                        }
                        continue;
                    }
                } else {
                    if (var2 == -1861500625) {
                        int var67 = (Integer.rotateLeft(1822850652 ^ var0, 16) - 747039839) * 1822850653;
                        id_5349--;

                        try {
                            if ((-2387339672280821191L ^ var0 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var1 = (var0 ^ -881768416 ^ 545714348) + 545714348 + 734547213 - 734547213;
                        } catch (IllegalArgumentException var9) {
                            var1 = (var0 ^ -881768416 ^ 545714348) + 545714348 ^ -1335724726 ^ -1335724726;
                        }

                        var2--;
                        continue;
                    }

                    if (var2 == -1857533600) {
                        int var64 = (Integer.rotateRight(1993730007 ^ var0, 17) - 1749332548) * 1993730007;
                        var1 = (int)((var0 ^ -1683448265 ^ 545714348) + 545714348 ^ 2574010700954294572L ^ 2574010700954294572L);
                        var64 = Integer.rotateLeft(1792191145 ^ var0, 16) + -203404878;
                        var64 = (int)(-6314041643203499185L ^ var0 ^ -839777182045111023L);
                        var1 = (var0 ^ -1519676375 ^ 545714348) + 545714348 + -1849608965 - -1849608965;
                        var2 += 5;
                        continue;
                    }

                    int var63 = Integer.rotateRight(738000330 ^ var0, 8) + 1476418225;
                }
            } else if (var2 > -2052651097) {
                if (var2 == -1929290261) {
                    int var70 = Integer.rotateRight(-880652345 ^ var0, 12) - -1457174444;
                    var1 = (int)((var0 ^ 1075789224 ^ 545714348) + 545714348 ^ -114602951986871386L ^ -114602951986871386L);
                    var70 = Integer.rotateLeft(-721193300 ^ var0, 13) - -808911345;
                    var1 = (var0 ^ -1519676375 ^ 545714348) + 545714348 ^ -301037105 ^ -301037105;
                    var70 = Integer.rotateLeft(1695886824 ^ var0, 15) + 1106128467;
                    var2 += 4;
                    continue;
                }

                if (var2 == -1878494873) {
                    int var68 = Integer.rotateRight(1173140967 ^ var0, 11) - 2080876084;
                    var1 = (var0 ^ -1266507426 ^ 545714348) + 545714348;
                    var68 = Integer.rotateRight(-551237750 ^ var0, 14) + 164743409;
                    var1 = (int)((var0 ^ -1519676375 ^ 545714348) + 545714348 ^ 8827535399178877047L ^ 8827535399178877047L);
                    var2--;
                    continue;
                }
            } else {
                if (var2 == -2130017635) {
                    int var81 = (Integer.rotateLeft(2052399640 ^ var0, 18) + -726876125) * 2052399641;
                    var1 = (var0 ^ -208311406 ^ 545714348) + 545714348;
                    var81 = (Integer.rotateLeft(1910925841 ^ var0, 17) + -817596598) * 1910925841;
                    var81 = (int)(-5524575148950885553L ^ var0 ^ 8442141649965468536L);
                    var1 = (var0 ^ -1519676375 ^ 545714348) + 545714348 + -1695855200 - -1695855200;
                    continue;
                }

                if (var2 == -2052651097) {
                    int var77 = Integer.rotateLeft(-1944653432 ^ var0, 4) + -81469773;
                    var1 = Integer.reverse(Integer.reverse((var0 ^ -1751396104 ^ 545714348) + 545714348));
                    var77 = (Integer.rotateRight(-647895234 ^ var0, 14) - 1463328701) * -647895233;
                    var77 = (int)(5055643541403996420L ^ var0 ^ 9184920430953046403L);
                    var1 = (var0 ^ 162837836 ^ 545714348) + 545714348 + -1704642371 - -1704642371;
                    var77 = (int)(1095220360315357204L ^ var0 ^ -51208596921273417L);
                    var1 = (var0 ^ -1519676375 ^ 545714348) + 545714348 ^ 136519665 ^ 136519665;
                    var2 -= 4;
                    continue;
                }

                int var73 = (Integer.rotateLeft(993768725 ^ var0, 10) - 815303878) * 993768725;
                var73 = (int)(-465811227175228593L ^ var0 ^ -3809901136295993661L);
            }

            int var75 = (Integer.rotateLeft(1686548925 ^ var0, 15) - 816653598) * 1686548925;
            var75 = (int)(-6470512129340019889L ^ var0 ^ -4435901484500459079L);
            var1 = Integer.reverse(Integer.reverse((var0 ^ -1519676375 ^ 545714348) + 545714348));
        }
    }

    private static Vector3f id_6219(Vector3f var0, Quaternionfc var1) {
        int var2 = 13353571;
        var2 = Integer.rotateLeft(var2 * 1518459275, 27) ^ 882306715;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 6);
        int var3 = var2 ^ 682566358;
        if ((var3 ^ var2) != 682566358) {
            int var10000 = (677699765 ^ var2) - 51564242;
        }

        return var0.rotate(var1);
    }
}
