package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

@ModuleInfo(name = "Vehicle Boost", category = ModuleCategory.id_2772, desc = "Boosts player velocity when leaving a vehicle")
public class VehicleBoostModule extends ModuleBase {
    public final Cls_366 id_1552 = new Cls_366(this, "Horizo".concat("ntal Speed"))
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(-1590944648 ^ -1843451761, 22)))
        .id_0155(Float.intBitsToFloat(-425222231 - -1517838423))
        .id_0156(Float.intBitsToFloat(1491765234 + -454933285))
        .id_0157(2.0F);
    public final Cls_366 id_1553 = new Cls_366(this, "Vertical Speed")
        .id_0154(Float.intBitsToFloat(380609296 ^ 727936989))
        .id_0155(Float.intBitsToFloat(902132248 - -182095336))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(2042128247 ^ 274071825, 5)))
        .id_0157(1.0F);
    private boolean id_1554 = false;
    private final Cls_255<Cls_024> id_1555 = this::id_1556;
    private static final int id_1557 = 1293303626;
    private static final int Cls_498 = -681790393;
    private static final int id_1558 = 1513898201;
    private static final int id_1559 = 1776226691;
    private static final int glx1wt7n = 1151805660;
    private static final int f2k8kjzkm2bnk = -680169730;



    @Override
    public void nt() {
        try {
            int var1 = -900383882;
            var1 = Integer.rotateLeft(var1 * -2103339389, 4) ^ 1970358502;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -1995183203;
            if ((var2 ^ var1) != -1995183203) {
                int var10000 = (1128714475 ^ var1) - -1729324758;
            }

            if ((452 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (id_1560()) {
            throw null;
        }

        this.id_1554 = mc.field_1724 != null && mc.field_1724.method_5765();
        super.nt();
    }

    private void id_1556(Cls_024 var1) {
        boolean var2 = false;
        double var3 = 0.0;
        double var5 = 0.0;
        double var7 = 0.0;
        double var9 = 0.0;
        int var13 = 0;
        int var11 = id_0521.id_1561(638407444);
        var11 = System.identityHashCode(this) ^ var11;
        int var12 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var11 ^ 735978287, 12)));

        while (true) {
            switch (Integer.rotateRight(var12, 12) ^ var11) {
                case -2142187163:
                    int var89 = (Integer.rotateLeft(1515446748 ^ var11, 14) - -192546593) * 1515446749;

                    try {
                        var13 -= 4;
                        if ((8891577333261606465L ^ var11 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var12 = Integer.rotateLeft(var11 ^ 735978287, 12) + 495267116 - 495267116;
                    } catch (UnsupportedOperationException var15) {
                        var12 = Integer.rotateLeft(var11 ^ 735978287, 12);
                    }
                    break;
                case -1928916187:
                    int var88 = Integer.rotateRight(-1873924350 ^ var11, 5) + 2111131769;
                    this.id_1554 = var2;
                    return;
                case -1690413563:
                    int var83 = Integer.rotateLeft(-46353883 ^ var11, 18) - -1363725898;
                    var83 = (int)(4579628761155431247L ^ var11 ^ -4233239501268725043L);
                    var12 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var11 ^ -1528397583, 12)));
                    var83 = (Integer.rotateLeft(-434029711 ^ var11, 15) + -496774678) * -434029711;
                    var83 = (int)(2635614361260190543L ^ var11 ^ -2888915012498627338L);
                    var83 = (int)(-2662471672176572815L ^ var11 ^ -194364570410411061L);
                    var12 = Integer.rotateLeft(var11 ^ 735978287, 12) + 471138193 - 471138193;
                    var13 += 4;
                    break;
                case -1314461370:
                    int var80 = (Integer.rotateRight(1238986647 ^ var11, 12) - -172875132) * 1238986647;
                    var12 = Integer.rotateLeft(var11 ^ -1183409933, 12);
                    var80 = (Integer.rotateRight(-739922498 ^ var11, 13) - -1389516483) * -739922497;
                    var12 = Integer.rotateLeft(var11 ^ 735978287, 12) ^ 1838777779 ^ 1838777779;
                    var80 = (Integer.rotateLeft(-1580175216 ^ var11, 7) + -1667546965) * -1580175215;
                    var13 += 4;
                    break;
                case -919356119:
                    int var79 = (Integer.rotateLeft(2012349592 ^ var11, 17) + -1968427613) * 2012349593;
                    this.id_1554 = var2;
                    return;
                case -203829779:
                    int var76 = (Integer.rotateLeft(-470839856 ^ var11, 15) + -1637889173) * -470839855;
                    var12 = Integer.rotateLeft(var11 ^ 1809024914, 12) + -871398310 - -871398310;
                    var76 = (Integer.rotateRight(-363831013 ^ var11, 16) + 1679384960) * -363831013;
                    var76 = (int)(-5581944601697596108L ^ var11 ^ 1773252205555402944L);
                    var12 = Integer.rotateLeft(var11 ^ 735978287, 12) ^ -1911678665 ^ -1911678665;
                    var13 += 2;
                    break;
                case -102914110:
                    int var74 = (Integer.rotateRight(987516063 ^ var11, 10) - 621471356) * 987516063;
                    if (var2) {
                        var12 = Integer.rotateLeft(var11 ^ -919356119, 12) ^ -202090804 ^ -202090804;
                        var74 = (Integer.rotateRight(654490911 ^ var11, 7) - -1112373764) * 654490911;
                        var13 += 5;
                    } else {
                        try {
                            var13 += 2;
                            if ((5474055788111500485L ^ var11 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var12 = Integer.rotateLeft(var11 ^ 640040210, 12) + 1211447963 - 1211447963;
                        } catch (ArithmeticException var18) {
                            var12 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var11 ^ 640040210, 12)));
                        }

                        var13 += 5;
                    }
                    break;
                case 253408424:
                    int var72 = (Integer.rotateLeft(-821245731 ^ var11, 12) - 384430590) * -821245731;
                    var72 = (int)(990342080995060559L ^ var11 ^ 3508448258181150381L);
                    var12 = Integer.rotateLeft(var11 ^ 735978287, 12);
                    break;
                case 357744641:
                    int var68 = (Integer.rotateLeft(-1899081647 ^ var11, 4) + 1331255562) * -1899081647;
                    var68 = (int)(5511559784472832847L ^ var11 ^ 119489538584818984L);
                    var12 = Integer.rotateLeft(var11 ^ 647196623, 12) + 61464758 - 61464758;
                    var68 = (Integer.rotateLeft(156508977 ^ var11, 4) + 630055466) * 156508977;
                    var68 = (int)(-3754158156019340465L ^ var11 ^ -1772022304910853604L);

                    try {
                        if ((-635727991041223785L ^ var11 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var12 = Integer.rotateLeft(var11 ^ 735978287, 12) + -682066752 - -682066752;
                    } catch (UnsupportedOperationException var17) {
                        var12 = Integer.rotateLeft(var11 ^ 735978287, 12);
                    }
                    break;
                case 616798795:
                    int var65 = Integer.rotateLeft(1160858052 ^ var11, 11) - 1700105719;
                    var12 = Integer.rotateLeft(var11 ^ -1168313511, 12);
                    var65 = Integer.rotateLeft(-921914879 ^ var11, 12) + 1558654298;
                    var65 = (int)(846144824684112719L ^ var11 ^ -4249002099964527955L);
                    var12 = Integer.rotateLeft(var11 ^ 735978287, 12) ^ 160956986 ^ 160956986;
                    var13--;
                    break;
                case 640040210:
                    int var64 = (Integer.rotateRight(322954622 ^ var11, 5) - 1494903165) * 322954623;
                    var3 = Math.toRadians(mc.field_1724.method_36454());
                    var5 = -Math.sin(var3) * this.id_1552.id_0175();
                    var7 = this.id_1553.id_0175();
                    var9 = Math.cos(var3) * this.id_1552.id_0175();
                    mc.field_1724.method_18800(var5, var7, var9);

                    try {
                        if ((-4420843470662607701L ^ var11 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var12 = Integer.rotateLeft(var11 ^ -919356119, 12);
                    } catch (IllegalArgumentException var19) {
                        var12 = (int)(Integer.rotateLeft(var11 ^ -919356119, 12) ^ -7895881210220739142L ^ -7895881210220739142L);
                    }

                    var13 += 5;
                    break;
                case 653293606:
                    int var60 = (Integer.rotateLeft(-1307369319 ^ var11, 9) + -1800498750) * -1307369319;
                    var60 = (int)(8115924839192390479L ^ var11 ^ -2289936262058390382L);
                    var2 = mc.field_1724.method_5765();
                    if (!this.id_1554) {
                        var60 = (int)(-7861158379525115192L ^ var11 ^ -2214207441896830946L);
                        var12 = Integer.rotateLeft(var11 ^ -1928916187, 12);
                    } else {
                        var60 = (int)(4813616591190062357L ^ var11 ^ 3522581461767891019L);
                        var12 = (int)(Integer.rotateLeft(var11 ^ -102914110, 12) ^ -7140993522630439277L ^ -7140993522630439277L);
                        var13++;
                    }
                    break;
                case 665118041:
                    int var57 = (Integer.rotateLeft(-1999431911 ^ var11, 4) + -1779602622) * -1999431911;
                    var57 = (int)(5359768596485827407L ^ var11 ^ -8126601379130558190L);
                    var12 = Integer.rotateLeft(var11 ^ -1959675908, 12) + -1122718931 - -1122718931;
                    var57 = Integer.rotateLeft(-168662236 ^ var11, 17) - -860317545;

                    try {
                        if ((-6116809908826439761L ^ var11 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var12 = Integer.rotateLeft(var11 ^ 735978287, 12) ^ 1240734532 ^ 1240734532;
                    } catch (IllegalStateException var16) {
                        var12 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var11 ^ 735978287, 12)));
                    }

                    var13 -= 3;
                    break;
                case 735978287:
                    int var52 = Integer.rotateLeft(1189831496 ^ var11, 11) + -1696684813;
                    if (mc.field_1724 != null) {
                        var12 = Integer.rotateLeft(var11 ^ -2099731022, 12) ^ -377139501 ^ -377139501;
                        var52 = Integer.rotateLeft(893768905 ^ var11, 9) + 2010276754;
                        var52 = (int)(-578858838034945201L ^ var11 ^ 619389097222881855L);
                        var12 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var11 ^ 653293606, 12)));
                        var13 += 5;
                    } else {
                        var52 = (int)(1404956718535810302L ^ var11 ^ 3175854621870230319L);
                        var12 = (int)(Integer.rotateLeft(var11 ^ -1384772237, 12) ^ -7148914903857851408L ^ -7148914903857851408L);
                        var52 = (int)(7094275113636335394L ^ var11 ^ 2752019140782025014L);
                        var12 = (int)(Integer.rotateLeft(var11 ^ 1456601522, 12) ^ 8509935217325460080L ^ 8509935217325460080L);
                    }
                    break;
                case 1241802687:
                    int var49 = (Integer.rotateLeft(-219666767 ^ var11, 17) + 1853509290) * -219666767;
                    var49 = (int)(3484247397269564239L ^ var11 ^ -1411734334721110684L);
                    var49 = (int)(-1246114444110307159L ^ var11 ^ 3348177933087043768L);
                    var12 = (int)(Integer.rotateLeft(var11 ^ 735978287, 12) ^ -2052583350117110985L ^ -2052583350117110985L);
                    break;
                case 1399733709:
                    int var47 = Integer.rotateRight(-1743800722 ^ var11, 6) - 1849996941;
                    var12 = Integer.rotateLeft(var11 ^ -939972245, 12) + -1514765484 - -1514765484;
                    var47 = (Integer.rotateRight(-352408489 ^ var11, 16) - 2033483204) * -352408489;
                    var12 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var11 ^ 735978287, 12)));
                    var13 += 4;
                    break;
                case 1421597269:
                    int var46 = Integer.rotateRight(1452767758 ^ var11, 13) - -2135595283;

                    try {
                        var13 -= 3;
                        var12 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var11 ^ 735978287, 12)));
                    } catch (UnsupportedOperationException var14) {
                        var12 = (int)(Integer.rotateLeft(var11 ^ 735978287, 12) ^ 5952095760419921119L ^ 5952095760419921119L);
                    }

                    var13--;
                    break;
                case 1456601522:
                    int var44 = (Integer.rotateLeft(-537519395 ^ var11, 14) - 590012414) * -537519395;
                    var44 = (int)(2109009400350174031L ^ var11 ^ -7732536411735615656L);
                    return;
                case 1524714264:
                    int var42 = Integer.rotateRight(1090436487 ^ var11, 11) - -482962796;
                    var12 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var11 ^ 735978287, 12)));
                    var42 = Integer.rotateRight(304195691 ^ var11, 5) + 913376304;
                    var13 -= 3;
                    break;
                case 1864897185:
                    int var36 = (Integer.rotateLeft(337215161 ^ var11, 5) + 1936979874) * 337215161;
                    var36 = (int)(-2978057462552925361L ^ var11 ^ 6663219797154070662L);
                    var12 = Integer.rotateLeft(var11 ^ -288694570, 12) ^ -1951571307 ^ -1951571307;
                    var36 = (Integer.rotateLeft(-740408235 ^ var11, 13) - -1404574330) * -740408235;
                    var36 = (int)(1255636129195289423L ^ var11 ^ 2999541500288274184L);
                    var36 = (int)(3457021855681449144L ^ var11 ^ 7165048872880304674L);
                    var12 = (int)(Integer.rotateLeft(var11 ^ 899396675, 12) ^ 1183748585119331331L ^ 1183748585119331331L);
                    var36 = (int)(8223829996145568253L ^ var11 ^ 3381735311139490192L);
                    var12 = (int)(Integer.rotateLeft(var11 ^ 735978287, 12) ^ -7573611327889186050L ^ -7573611327889186050L);
                    var13 -= 2;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(635372698 ^ var11, 7) + -1705038367) * 635372699;
                    var12 = Integer.rotateLeft(var11 ^ 735978287, 12);
            }
        }
    }

    private static String id_1562(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 1050206297;
            var6 = Integer.rotateLeft(var6 * 1495708695, 25) ^ -1726707307;
            var6 = Integer.rotateRight(var2 ^ var6, 8);
            int var7 = var6 ^ 1710918786;
            if ((var7 ^ var6) != 1710918786) {
                int var10000 = (1533177051 ^ var6) - 1229596455;
            }

            if ((993 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1712120977 ^ var2 - var5) + Cls_498, 10) ^ id_1557 + var5 * 1026545843);
        }

        return new String(var4);
    }

    private static String[] id_1563(String var0) {
        int var1 = 1164040254;
        var1 = Integer.rotateLeft(var1 * -1278509921, 14) ^ 1841443339;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 28);
        int var2 = var1 ^ 2139526831;
        if ((var2 ^ var1) != 2139526831) {
            int var10000 = (988237457 ^ var1) + -15500755;
        }

        return var0.split("\u0005\u001f", -1);
    }

    private static boolean id_1560() {
        int var0 = -290356069;
        var0 = Integer.rotateLeft(var0 * 808946785, 24) ^ -821914416;
        int var1 = var0 ^ 524717382;
        if ((var1 ^ var0) != 524717382) {
            int var10000 = (-235468323 ^ var0) + 1086669298;
        }

        return Cls_834.id_0025();
    }

    private static CallSite id_1564(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 2114022643;
            var15 = Integer.rotateLeft(var15 * 1855158937, 3) ^ 1421747080;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ -159026389;
            if ((var16 ^ var15) != -159026389) {
                int var10000 = (-2004607016 ^ var15) + 1459454095;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_1558 ^ var1.hashCode() ^ var5 + id_1559 + var8 * -248487403) + id_1558) ^ id_1559);
            }

            String[] var9 = id_1563(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] dwx4th9fa(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite m5d5b4scw4gnk(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ glx1wt7n ^ var1.hashCode() ^ var5 + f2k8kjzkm2bnk + var8 * -854672901) + glx1wt7n) ^ f2k8kjzkm2bnk
                );
            }

            String[] var9 = dwx4th9fa(new String(var7));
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
}
