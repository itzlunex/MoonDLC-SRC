package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_3532;
import net.minecraft.class_4050;
import net.minecraft.class_746;
import us.movy.moondlc.Moondlc;

public class Cls_802 implements Cls_412 {
    private final Cls_236 id_11378;
    private Cls_772 id_11379 = Cls_772.id_4832;
    private final Cls_772 id_5047 = Cls_772.id_4832;
    private Cls_772 Cls_652 = Cls_772.id_4832;
    private Cls_772 id_3284 = Cls_772.id_4832;
    private Cls_025 Cls_445 = Cls_025.id_0863;
    private Cls_790 id_8685;
    private final Cls_447 id_11380 = new Cls_447();
    private static final int id_11381 = 1078451926;
    private static final int id_0916 = -79791816;
    private static final int km48cionn3pzr = -2008828278;
    private static final int k8a4hiqdnu = -1103671863;

    public Cls_802(Cls_236 var1) {
        this.id_11378 = var1;
        Moondlc.getInstance().getEventManager().id_3618(this);
    }



    public Cls_025 id_5735() {
        int var1 = -182682532;
        var1 = Integer.rotateLeft(var1 * 1629222169, 4) ^ 1895470233;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1625106892;
        if ((var2 ^ var1) != -1625106892) {
            int var10000 = (1782491752 ^ var1) + -410170153;
        }

        return this.Cls_445;
    }

    private static String[] mrdtaowwz4w1p8(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public Cls_772 id_0505() {
        int var1 = -1569530935;
        var1 = Integer.rotateLeft(var1 * -2018732847, 6) ^ 1030765940;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ -1265937107;
        if ((var2 ^ var1) != -1265937107) {
            int var10000 = (385453796 ^ var1) + 1716256981;
        }

        return this.id_11379;
    }

    public boolean id_0504() {
        int var1 = -120779422;
        var1 = Integer.rotateLeft(var1 * -1792351277, 5) ^ 1980832741;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -391262428;
        if ((var2 ^ var1) != -391262428) {
            int var10000 = (274776646 ^ var1) - 1641020654;
        }

        return this.Cls_445 == Cls_025.id_0863;
    }

    public Cls_790 id_0503() {
        int var1 = -1527956017;
        var1 = Integer.rotateLeft(var1 * 248048567, 15) ^ -467866343;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 8);
        int var2 = var1 ^ -1655200002;
        if ((var2 ^ var1) != -1655200002) {
            int var10000 = (968530737 ^ var1) - -1313561846;
        }

        return this.id_8685;
    }

    public void id_8973(class_1297 var1, long var2, long var4, long var6, Cls_294 var8, Cls_299 var9) {
        double var10 = 0.0;
        double var12 = 0.0;
        double var14 = 0.0;
        double var16 = 0.0;
        double var18 = 0.0;
        double var20 = 0.0;
        double var22 = 0.0;
        float var24 = 0.0F;
        float var25 = 0.0F;
        int var29 = 0;
        int var27 = -1819404763;
        var27 = Integer.rotateLeft(var27 * -993401933, 21) ^ -1992796780;
        var27 = System.identityHashCode(this) ^ var27;
        var27 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var27, 3);
        int var28 = var27 - 307096200;

        while (true) {
            var29 = var27 - var28;
            switch (var29 & 15) {
                case 0:
                    if (var29 == 473511952) {
                        int var117 = Integer.rotateRight(-1431354993 ^ var27, 8) - -1349087348;
                        if (mc.field_1724 == null) {
                            var28 = var27 - -1803650467 ^ 1553636359 ^ 1553636359;
                            var117 = (Integer.rotateRight(805402226 ^ var27, 9) + -729090295) * 805402227;
                            var29 += 3;
                        } else {
                            var117 = (int)(3377976362511428200L ^ var27 ^ 740203194402467856L);
                            var28 = var27 - 1233620103 + -946667909 - -946667909;
                        }
                        continue;
                    }
                    break;
                case 2:
                    if (var29 == 1715908162) {
                        int var114 = Integer.rotateLeft(-1556445120 ^ var27, 7) + -931913989;
                        var28 = (int)(var27 - 628709583 ^ 7232824133721325877L ^ 7232824133721325877L);
                        var114 = (Integer.rotateRight(1304790963 ^ var27, 12) + 1867058664) * 1304790963;

                        try {
                            var29 -= 2;
                            if ((-7878340353724297137L ^ var27 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var28 = (int)(var27 - 307096200 ^ -5537842967303875447L ^ -5537842967303875447L);
                        } catch (IllegalStateException var34) {
                            var28 = var27 - 307096200 + 1690919478 - 1690919478;
                        }

                        var29++;
                        continue;
                    }

                    if (var29 == -200210894) {
                        int var111 = Integer.rotateLeft(1705862893 ^ var27, 15) - 1415386606;
                        var111 = (int)(-6404179348750537905L ^ var27 ^ 7840911099711513582L);
                        if (var1 != null) {
                            var111 = (int)(-2172198451772236933L ^ var27 ^ 7455819543602032228L);
                            var28 = var27 - 473511952;
                            var29++;
                        } else {
                            try {
                                var29--;
                                var28 = (int)(var27 - -1803650467 ^ -5358479235904097707L ^ -5358479235904097707L);
                            } catch (UnsupportedOperationException var35) {
                                var28 = var27 - -1803650467 ^ -601589280 ^ -601589280;
                            }

                            var29 -= 3;
                        }
                        continue;
                    }

                    if (var29 == -1656348798) {
                        int var109 = (Integer.rotateRight(377402331 ^ var27, 5) + -1112185152) * 377402331;
                        var28 = Integer.reverse(Integer.reverse(var27 - 307096200));
                        var109 = (Integer.rotateRight(282778738 ^ var27, 5) + 249450761) * 282778739;
                        var29 -= 5;
                        continue;
                    }

                    if (var29 == -483874334) {
                        int var107 = (Integer.rotateRight(1999948799 ^ var27, 17) - 1942115100) * 1999948799;
                        var28 = (int)(var27 - 307096200 ^ -4803865709031963952L ^ -4803865709031963952L);
                        var107 = Integer.rotateLeft(1574463564 ^ var27, 14) - 1636974703;
                        var29 += 4;
                        continue;
                    }

                    if (var29 == 947524706) {
                        int var102 = (Integer.rotateLeft(1729851733 ^ var27, 15) - -2135926650) * 1729851733;
                        var102 = (int)(-6509426147949483185L ^ var27 ^ 4873038945274357378L);
                        var28 = var27 - 1115430925 + -562844683 - -562844683;
                        var102 = (Integer.rotateLeft(-1626574116 ^ var27, 6) - 1189054431) * -1626574115;
                        var102 = (int)(-1866754313945823772L ^ var27 ^ 1504158408640455166L);
                        var28 = var27 - -1086624998 ^ -1405972383 ^ -1405972383;
                        var102 = (int)(8774632438480399537L ^ var27 ^ 9087200610411175514L);
                        var28 = var27 - 307096200 + 895087835 - 895087835;
                        var29 += 2;
                        continue;
                    }
                    break;
                case 3:
                    if (var29 == -141468285) {
                        int var99 = Integer.rotateLeft(-682287612 ^ var27, 13) - 397164983;
                        var99 = (int)(3094613322701353368L ^ var27 ^ 8189616906393090101L);
                        var28 = Integer.reverse(Integer.reverse(var27 - -444149694));
                        var99 = (int)(3005285499355350064L ^ var27 ^ 3101458253595803320L);
                        var28 = var27 - 307096200;
                        var29 += 5;
                        continue;
                    }

                    if (var29 == -417241933) {
                        int var98 = Integer.rotateLeft(-2035195680 ^ var27, 3) + 1406687835;
                        if (mc.field_1724 != null) {
                            try {
                                if ((6589992999318096837L ^ var27 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var28 = var27 - 1233620103 + 1481287559 - 1481287559;
                            } catch (IllegalStateException var37) {
                                var28 = (int)(var27 - 1233620103 ^ -1858762786519484631L ^ -1858762786519484631L);
                            }

                            var29 -= 4;
                        } else {
                            try {
                                var28 = Integer.reverse(Integer.reverse(var27 - -1803650467));
                            } catch (UnsupportedOperationException var36) {
                                var28 = (int)(var27 - -1803650467 ^ -3824731805997534933L ^ -3824731805997534933L);
                            }

                            var29 += 2;
                        }
                        continue;
                    }

                    int var94 = (Integer.rotateLeft(607294972 ^ var27, 7) - 1719519423) * 607294973;
                    if (var29 == -1981897677) {
                        var94 = (Integer.rotateLeft(-1222564007 ^ var27, 9) + 828465922) * -1222564007;
                        var94 = (int)(8472266387272035151L ^ var27 ^ -1173043554470508810L);
                        var94 = (int)(3445466646483333581L ^ var27 ^ 9088605459694088816L);
                        var28 = Integer.reverse(Integer.reverse(var27 - 307096200));
                        var29 += 4;
                        continue;
                    }
                    break;
                case 4:
                    if (var29 == 1413610404) {
                        int var93 = (Integer.rotateRight(1447838358 ^ var27, 13) - 2006560613) * 1447838359;

                        try {
                            if ((147593616119392095L ^ var27 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var28 = var27 - 307096200 + -360331379 - -360331379;
                        } catch (IllegalArgumentException var31) {
                            var28 = (int)(var27 - 307096200 ^ -2879714513174841929L ^ -2879714513174841929L);
                        }

                        var29 -= 3;
                        continue;
                    }
                    break;
                case 7:
                    if (var29 == 1233620103) {
                        int var92 = Integer.rotateRight(1467082059 ^ var27, 13) + -1691851952;
                        var10 = var1.method_23317();
                        var12 = var1.method_23318() + id_11382(var1, var1.method_18376());
                        var14 = var1.method_23321();
                        var16 = var10 - mc.field_1724.method_23317();
                        var18 = var12 - (mc.field_1724.method_23318() + mc.field_1724.method_18381(id_8245(mc.field_1724)));
                        var20 = var14 - id_11383(mc.field_1724);
                        var22 = Math.sqrt(var16 * var16 + var20 * var20);
                        var24 = (float)Math.toDegrees(Math.atan2(var20, var16)) - Float.intBitsToFloat(Integer.rotateLeft(733597895 ^ -1950756142, 21));
                        var25 = (float)(-Math.toDegrees(Math.atan2(var18, var22)));
                        Cls_772 var26 = new Cls_772(var24, var25);
                        id_1076(this, var26, var9, (float)var2, (float)var4, (float)var6, var8);

                        try {
                            var29 -= 4;
                            var28 = Integer.reverse(Integer.reverse(var27 - -1803650467));
                        } catch (IllegalStateException var39) {
                            var28 = var27 - -1803650467;
                        }

                        var29++;
                        continue;
                    }
                    break;
                case 8:
                    if (var29 == 307096200) {
                        int var91 = Integer.rotateRight(-1111898717 ^ var27, 10) + -35877384;
                        if (Cls_834.id_0025()) {
                            try {
                                var29 += 4;
                                var28 = var27 - 699430222;
                            } catch (IllegalArgumentException var38) {
                                var28 = Integer.reverse(Integer.reverse(var27 - 699430222));
                            }

                            var29++;
                        } else {
                            var28 = (int)(var27 - -200210894 ^ -1864959946273687406L ^ -1864959946273687406L);
                            var29 -= 2;
                        }
                        continue;
                    }
                    break;
                case 9:
                    if (var29 == 683270361) {
                        int var90 = (Integer.rotateRight(-1989054474 ^ var27, 4) - -1457902075) * -1989054473;
                        var28 = Integer.reverse(Integer.reverse(var27 - 307096200));
                        var29--;
                        continue;
                    }

                    if (var29 == -1399571159) {
                        int var88 = (Integer.rotateLeft(1382714709 ^ var27, 13) - -12272506) * 1382714709;
                        var88 = (int)(-8009613007026590897L ^ var27 ^ -4926793843883864991L);

                        try {
                            var29 += 5;
                            if ((-1712332268606113159L ^ var27 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var28 = (int)(var27 - 307096200 ^ -7642904595788408486L ^ -7642904595788408486L);
                        } catch (UnsupportedOperationException var33) {
                            var28 = var27 - 307096200 ^ -2062481387 ^ -2062481387;
                        }

                        var29 += 4;
                        continue;
                    }

                    if (var29 == 204074585) {
                        int var86 = Integer.rotateRight(-1920880469 ^ var27, 4) + 655492080;
                        var28 = (int)(var27 - 307096200 ^ 7018220146905597941L ^ 7018220146905597941L);
                        var86 = (Integer.rotateRight(-455620194 ^ var27, 15) - -1166079651) * -455620193;
                        var29 -= 4;
                        continue;
                    }
                    break;
                case 11:
                    if (var29 == 1679119467) {
                        int var84 = (Integer.rotateRight(1464651070 ^ var27, 13) - -1767212611) * 1464651071;
                        var28 = var27 - 2088182451 ^ -648430314 ^ -648430314;
                        var84 = Integer.rotateRight(1271189898 ^ var27, 12) + 825425649;

                        try {
                            var29 -= 3;
                            var28 = Integer.reverse(Integer.reverse(var27 - 307096200));
                        } catch (IllegalStateException var32) {
                            var28 = (int)(var27 - 307096200 ^ 7904022019726669L ^ 7904022019726669L);
                        }

                        var29 += 2;
                        continue;
                    }
                    break;
                case 13:
                    if (var29 == -1803650467) {
                        int var83 = (Integer.rotateRight(770936630 ^ var27, 8) - -1797523771) * 770936631;
                        return;
                    }
                    break;
                case 14:
                    if (var29 == -1315349090) {
                        int var80 = Integer.rotateLeft(1492598413 ^ var27, 14) - -900844978;
                        var80 = (int)(-7330293732218705073L ^ var27 ^ -2589425637278574246L);
                        var80 = (int)(-2638051001915443404L ^ var27 ^ 8673574841314319126L);
                        var28 = var27 - 307096200;
                        var29 += 4;
                        continue;
                    }

                    if (var29 == 699430222) {
                        int var79 = Integer.rotateLeft(-1632997020 ^ var27, 6) - 989944407;
                        throw null;
                    }
                    break;
                case 15:
                    if (var29 == -1846633041) {
                        int var10000 = Integer.rotateRight(1515517830 ^ var27, 14) - -190343051;

                        try {
                            if ((-5015387840032014207L ^ var27 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var28 = var27 - 307096200 ^ -377227808 ^ -377227808;
                        } catch (IllegalStateException var30) {
                            var28 = var27 - 307096200;
                        }

                        var29 += 4;
                        continue;
                    }
            }

            int var116 = Integer.rotateLeft(-664152736 ^ var27, 14) + 959346139;
            var28 = (int)(var27 - 307096200 ^ 9092292316585910359L ^ 9092292316585910359L);
        }
    }

    private Cls_772 id_11384(Cls_772 var1, Cls_772 var2) {
        int var3 = 375067962;
        var3 = Integer.rotateLeft(var3 * 1926312045, 22) ^ -1549101204;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 10);
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ 980428760;
        if ((var4 ^ var3) != 980428760) {
            int var10000 = (741028578 ^ var3) + -918375252;
        }

        return id_0406.id_11200(var1, var2);
    }

    private float id_11385(float var1, float var2, float var3) {
        int var11 = -1051995912;
        var11 = Integer.rotateLeft(var11 * 1693519907, 9) ^ -1393171713;
        var11 = System.identityHashCode(this) ^ var11;
        var11 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var11, 26);
        int var12 = var11 ^ -1566684833;
        if ((var12 ^ var11) != -1566684833) {
            int var10000 = (1674942887 ^ var11) + -1076339338;
        }

        float var4 = id_0406.id_1475(var1, var2);
        float var5 = Math.abs(var4);
        if (!(var5 <= var3) && !(var3 >= Float.intBitsToFloat(219293429 + 908122379))) {
            long var6 = mc.field_1724 != null ? mc.field_1724.field_6012 : id_4541() / (-4147130506021144970L ^ -4147130506021145020L);
            float var8 = 1.0F
                + (float)id_11386(var6 * id_10574(937515633365973494L ^ 3673119474264066757L)) * Float.intBitsToFloat(Integer.reverse(1664385045) ^ -1784480820);
            float var9 = (float)Math.sin(
                    Math.min(1.0, var5 / Double.longBitsToDouble(-7120930628803962991L ^ -2500659623586900079L))
                        * Double.longBitsToDouble(5938982429955931456L ^ 7895550077380005976L)
                )
                * var8;
            float var10 = Math.max(var3 * var9, id_11387(1380269855 ^ 1862923218));
            return var5 <= var10 ? var2 : var1 + Math.signum(var4) * var10;
        } else {
            return var2;
        }
    }

    private static CallSite kupdsnxko(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ km48cionn3pzr ^ var1.hashCode() ^ var5 + k8a4hiqdnu ^ var8 * -1368585097 ^ km48cionn3pzr, 6)
                        ^ k8a4hiqdnu
                );
            }

            String[] var9 = mrdtaowwz4w1p8(new String(var7));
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

    public void id_7700() {
        int var1 = 1160060459;
        var1 = Integer.rotateLeft(var1 * -751982665, 5) ^ 2143703191;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 21);
        int var2 = var1 ^ -1170281852;
        if ((var2 ^ var1) != -1170281852) {
            int var10000 = (-14945105 ^ var1) - -1621133808;
        }

        this.id_8685 = null;
        this.Cls_445 = Cls_025.id_0863;
    }

    public void id_3495(Cls_772 var1, Cls_299 var2, float var3, float var4, float var5, Cls_294 var6) {
        int var9 = 0;
        int var7 = 1929549368;
        var7 = Integer.rotateLeft(var7 * 1164317291, 11) ^ -1780133227;
        var7 = Integer.rotateRight(System.identityHashCode(this) ^ var7, 29);
        var7 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var7, 27);
        int var8 = (var7 ^ -1779456478 ^ -613231131) + -613231131;

        while (true) {
            var9 = var8 - -613231131 ^ -613231131 ^ var7;
            if (var9 == -1779456478) {
                int var10000 = Integer.rotateRight(762544195 ^ var7, 8) + -2057689256;
                if (id_11388()) {
                    if (!Cls_131.id_2679(var7, -1531307793)) {
                        var10000 = (Integer.rotateLeft(-38435948 ^ var7, 18) - -1118269913) * -38435947;
                    }

                    var8 = (var7 ^ 1494195067 ^ -613231131) + -613231131 ^ 1034798129 ^ 1034798129;
                } else {
                    var8 = (var7 ^ -1975608892 ^ -613231131) + -613231131 + -249621430 - -249621430;
                    var10000 = Integer.rotateRight(1761922342 ^ var7, 16) - -1141737771;
                }
            } else if (var9 != -583292706) {
                switch (var9) {
                    case -1975608892:
                        int var66 = (Integer.rotateRight(-1752559525 ^ var7, 5) + 1578474048) * -1752559525;
                        this.id_10357(var1, var2, var3, var4, var5, var6);
                        return;
                    case -1180734299:
                        int var63 = (Integer.rotateLeft(2077666908 ^ var7, 18) - 56409183) * 2077666909;
                        var63 = (int)(-53740070819701328L ^ var7 ^ -2733195007161380013L);
                        var8 = Integer.reverse(Integer.reverse((var7 ^ 990860602 ^ -613231131) + -613231131));
                        var63 = (int)(-1228943229242186079L ^ var7 ^ 2898378038312202290L);
                        var8 = Integer.reverse(Integer.reverse((var7 ^ -1779456478 ^ -613231131) + -613231131));
                        break;
                    case -897714440:
                        int var60 = (Integer.rotateLeft(1767593177 ^ var7, 16) + -965941886) * 1767593177;
                        var60 = (int)(-6059035965822538929L ^ var7 ^ 628396296477669890L);
                        var8 = (int)((var7 ^ -1943440417 ^ -613231131) + -613231131 ^ 5261958643220824636L ^ 5261958643220824636L);
                        var60 = Integer.rotateRight(971764874 ^ var7, 10) + 133184497;
                        var8 = Integer.reverse(Integer.reverse((var7 ^ -1779456478 ^ -613231131) + -613231131));
                        var9 += 2;
                        break;
                    case -719877959:
                        int var58 = Integer.rotateLeft(741189165 ^ var7, 8) - 1575272110;
                        var58 = (int)(-1252273305904944305L ^ var7 ^ -1346432140124327697L);

                        try {
                            var9++;
                            var8 = (var7 ^ -1779456478 ^ -613231131) + -613231131 + -688407182 - -688407182;
                        } catch (UnsupportedOperationException var12) {
                            var8 = (var7 ^ -1779456478 ^ -613231131) + -613231131 ^ 1340356792 ^ 1340356792;
                        }

                        var9 -= 2;
                        break;
                    case -354068330:
                        int var55 = Integer.rotateRight(-1847900670 ^ var7, 5) + -1377101447;
                        var8 = (var7 ^ 1826498354 ^ -613231131) + -613231131 + -612512283 - -612512283;
                        var55 = (Integer.rotateRight(-586558401 ^ var7, 14) - -930196772) * -586558401;
                        var8 = (var7 ^ -398690889 ^ -613231131) + -613231131 + 1658180582 - 1658180582;
                        var55 = Integer.rotateRight(-349623893 ^ var7, 16) + 2119805680;
                        var8 = Integer.reverse(Integer.reverse((var7 ^ -1779456478 ^ -613231131) + -613231131));
                        var9 += 2;
                        break;
                    case -114489983:
                        int var51 = (Integer.rotateLeft(1871097532 ^ var7, 16) - -2052274177) * 1871097533;
                        var8 = Integer.reverse(Integer.reverse((var7 ^ -765348669 ^ -613231131) + -613231131));
                        var51 = Integer.rotateLeft(729394888 ^ var7, 8) + 1209649523;
                        var8 = (var7 ^ 1621562822 ^ -613231131) + -613231131 ^ 708412910 ^ 708412910;
                        var51 = (Integer.rotateLeft(824897433 ^ var7, 9) + -124738878) * 824897433;
                        var51 = (int)(-893892352734336177L ^ var7 ^ 9095163595934157537L);
                        var8 = (int)((var7 ^ -1779456478 ^ -613231131) + -613231131 ^ -8532221251187624271L ^ -8532221251187624271L);
                        var9 -= 5;
                        break;
                    case 376227171:
                        int var48 = (Integer.rotateLeft(127112089 ^ var7, 3) + -281248062) * 127112089;
                        var48 = (int)(-4242041598754100401L ^ var7 ^ -8775119725471979629L);
                        if (!Cls_131.id_2679(var7, 1543655241)) {
                            var48 = Integer.rotateRight(-907155093 ^ var7, 12) + 2016207664;
                        }

                        var8 = (var7 ^ -1779456478 ^ -613231131) + -613231131 ^ 8988673 ^ 8988673;
                        var9 += 4;
                        break;
                    case 431557268:
                        int var46 = Integer.rotateRight(1832672546 ^ var7, 16) + 1051518553;
                        var8 = (var7 ^ -2116055419 ^ -613231131) + -613231131 + -2056777108 - -2056777108;
                        var46 = (Integer.rotateRight(-1732139465 ^ var7, 6) - -2083471388) * -1732139465;

                        try {
                            var9 -= 2;
                            if ((-7233578329224015273L ^ var7 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var8 = (var7 ^ -1779456478 ^ -613231131) + -613231131 + -659428691 - -659428691;
                        } catch (IllegalStateException var10) {
                            var8 = (var7 ^ -1779456478 ^ -613231131) + -613231131;
                        }

                        var9++;
                        break;
                    case 1196971179:
                        int var44 = (Integer.rotateLeft(1552121148 ^ var7, 14) - 944359807) * 1552121149;
                        var8 = (int)((var7 ^ 610821711 ^ -613231131) + -613231131 ^ -8124049086874754539L ^ -8124049086874754539L);
                        var44 = (Integer.rotateRight(295292410 ^ var7, 5) + 637374593) * 295292411;

                        try {
                            var9 -= 4;
                            if ((-192094061812930215L ^ var7 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var8 = (var7 ^ -1779456478 ^ -613231131) + -613231131 + 1304654628 - 1304654628;
                        } catch (IllegalStateException var13) {
                            var8 = Integer.reverse(Integer.reverse((var7 ^ -1779456478 ^ -613231131) + -613231131));
                        }

                        var9--;
                        break;
                    case 1494195067:
                        int var43 = Integer.rotateRight(-1102650837 ^ var7, 10) + 250806896;
                        throw null;
                    case 1658923891:
                        int var41 = (Integer.rotateLeft(1811640144 ^ var7, 16) + 399514091) * 1811640145;
                        var8 = (var7 ^ 48722838 ^ -613231131) + -613231131;
                        var41 = Integer.rotateRight(1265732579 ^ var7, 12) + 656248760;

                        try {
                            var9 += 3;
                            var8 = (var7 ^ -1779456478 ^ -613231131) + -613231131;
                        } catch (ArithmeticException var11) {
                            var8 = (var7 ^ -1779456478 ^ -613231131) + -613231131 ^ -1007150536 ^ -1007150536;
                        }

                        var9 -= 2;
                        break;
                    default:
                        int var40 = Integer.rotateLeft(1698086852 ^ var7, 15) - 1174329335;
                        var8 = (var7 ^ -1779456478 ^ -613231131) + -613231131 + -1173172736 - -1173172736;
                }
            } else {
                int var67 = Integer.rotateLeft(570398733 ^ var7, 7) - 575736014;
                var67 = (int)(-2067937073438594225L ^ var7 ^ -7993745190123181237L);
                var8 = (var7 ^ -412971321 ^ -613231131) + -613231131 + -1072111263 - -1072111263;
                var67 = (Integer.rotateRight(493318774 ^ var7, 6) - -1813742715) * 493318775;
                var67 = (int)(4195024502833297438L ^ var7 ^ -8327566569540691522L);
                var8 = (var7 ^ -1618732290 ^ -613231131) + -613231131 ^ 7718636 ^ 7718636;
                var67 = (int)(4649043676192566582L ^ var7 ^ -8331714543356269352L);
                var8 = (var7 ^ -1779456478 ^ -613231131) + -613231131 ^ -744259275 ^ -744259275;
                var9--;
            }
        }
    }

    public void id_4858(float var1) {
        if (mc.field_1724 != null) {
            float var2 = class_3532.method_17821(var1, this.Cls_652.id_0036(), this.id_11379.id_0036());
            float var3 = class_3532.method_16439(var1, this.Cls_652.id_0029(), this.id_11379.id_0029());
            var3 = class_3532.method_15363(var3, -90.0F, 90.0F);
            this.id_3284 = new Cls_772(var2, var3);
        }
    }

    public void id_0559() {
        this.Cls_652 = this.id_11379;
        if (this.id_8685 == null) {
            this.id_11379 = this.id_4571();
            this.Cls_445 = Cls_025.id_0863;
        } else if (this.id_11380.Cls_363(70L)) {
            if (this.id_4571().id_11168(this.id_11379) < 1.0F) {
                this.Cls_445 = Cls_025.id_0863;
                this.id_8685 = null;
            } else {
                this.Cls_445 = Cls_025.id_0865;
                this.id_11379 = this.id_11384(
                    this.id_11379, new Cls_772(this.id_11385(this.id_11379.id_0036(), this.id_4571().id_0036(), this.id_8685.id_11266()), this.id_11385(this.id_11379.id_0029(), this.id_4571().id_0029(), this.id_8685.id_11266()))
                );
            }
        } else {
            this.Cls_445 = Cls_025.id_0864;
            this.id_11379 = this.id_11384(
                this.id_11379,
                new Cls_772(this.id_11385(this.id_11379.id_0036(), this.id_8685.id_5706().id_0036(), this.id_8685.Cls_247()), this.id_11385(this.id_11379.id_0029(), this.id_8685.id_5706().id_0029(), this.id_8685.id_11267()))
            );
        }
    }

    private boolean id_10357(Cls_772 var1, Cls_299 var2, float var3, float var4, float var5, Cls_294 var6) {
        try {
            int var8 = 1676976618;
            var8 = Integer.rotateLeft(var8 * 759289233, 6) ^ 1545736577;
            var8 = System.identityHashCode(this) ^ var8;
            var8 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var8, 22);
            int var9 = var8 ^ -1568672634;
            if ((var9 ^ var8) != -1568672634) {
                int var10000 = (-1047833236 ^ var8) - -1547070187;
            }

            if ((477 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var10) {
            throw null;
        }

        int var7 = var6.getPriority();
        if (this.id_8685 != null && id_11389(this.id_8685) > var7 && this.Cls_445 == Cls_025.id_0864) {
            return false;
        }

        var1.id_7742(Cls_591(this.id_8685 == null ? this.id_4571().id_0036() : this.id_8685.id_5706().id_0036(), var1.id_0036()));
        this.id_8685 = new Cls_790(var1, var2, var3, var4, var5, var7);
        this.id_11380.id_0237();
        return true;
    }

    public void id_4173(Cls_772 var1, Cls_294 var2) {
        int var3 = Cls_131.ModuleBase(1026951856);
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 19);
        int var4 = var3 ^ -1359231850;
        if ((var4 ^ var3) != -1359231850) {
            int var10000 = Integer.rotateRight(-1815228890 ^ var3, 5) - -364276267;
        }

        this.id_3495(
            var1,
            Cls_299.id_3499,
            Float.intBitsToFloat(Integer.rotateLeft(592980204 ^ 601768172, 7)),
            Float.intBitsToFloat(Integer.reverse(-1749941007) ^ -871084567),
            Float.intBitsToFloat(Integer.rotateLeft(1173690393 ^ -436921856, 21)),
            var2
        );
    }

    private static CallSite id_11390(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 734014118;
            var15 = Integer.rotateLeft(var15 * 1893250255, 8) ^ 459049446;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 17);
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ -700242383;
            if ((var16 ^ var15) != -700242383) {
                int var10000 = (-41743209 ^ var15) - -2107921062;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_11381 ^ var1.hashCode()) + var5 + id_0916 + var8 ^ id_11381, 20) + id_0916);
            }

            String[] var9 = id_9054(new String(var7));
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

    public boolean id_7744(Cls_772 var1, Cls_299 var2, float var3, float var4, float var5, Cls_294 var6) {
        try {
            int var7 = -57119882;
            var7 = Integer.rotateLeft(var7 * -1221299055, 3) ^ 1824830482;
            var7 = Float.floatToIntBits(var5) ^ var7;
            var7 = Integer.rotateLeft((var6 != null ? System.identityHashCode(var6) : 0) ^ var7, 15);
            int var8 = var7 ^ -1056206722;
            if ((var8 ^ var7) != -1056206722) {
                int var10000 = (1033108232 ^ var7) + 593661370;
            }

            if ((740 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        if (!id_3561(this, var1, var2, var3, var4, var5, var6)) {
            return false;
        } else {
            this.id_11379 = var1;
            this.Cls_445 = Cls_025.id_0864;
            this.id_11380.id_0237();
            return true;
        }
    }

    public void id_9846(Cls_772 var1) {
        int var4 = 0;
        int var2 = 1793723217;
        var2 = Integer.rotateLeft(var2 * 1985904911, 22) ^ -530980894;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 14);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = Integer.reverse(Integer.reverse((var2 ^ 362971041 ^ 332127992) + 332127992));

        while (true) {
            var4 = var3 - 332127992 ^ 332127992 ^ var2;
            switch (var4 & 7) {
                case 0:
                    if (var4 == 639513320) {
                        int var64 = Integer.rotateRight(80427306 ^ var2, 3) + -1728476335;
                        var64 = (int)(9140304283665379814L ^ var2 ^ 4166903902218440800L);
                        var3 = (int)((var2 ^ 362971041 ^ 332127992) + 332127992 ^ -7867336350219248226L ^ -7867336350219248226L);
                        continue;
                    }

                    if (var4 == 1432421896) {
                        int var59 = (Integer.rotateRight(-322375590 ^ var2, 16) + -1330464223) * -322375589;
                        var3 = Integer.reverse(Integer.reverse((var2 ^ -601138148 ^ 332127992) + 332127992));
                        var59 = (Integer.rotateLeft(-1155667631 ^ var2, 10) + -1392713718) * -1155667631;
                        var59 = (int)(8768305529363950415L ^ var2 ^ 8334055258908614287L);
                        var3 = (var2 ^ 1406804245 ^ 332127992) + 332127992 ^ -259558794 ^ -259558794;
                        var59 = (Integer.rotateLeft(-1561375435 ^ var2, 7) - -1084753754) * -1561375435;
                        var59 = (int)(6943955824642681679L ^ var2 ^ 4278563794461486442L);
                        var3 = (var2 ^ 362971041 ^ 332127992) + 332127992;
                        var4 += 2;
                        continue;
                    }
                    break;
                case 1:
                    if (var4 == 362971041) {
                        int var56 = Integer.rotateLeft(-1805196216 ^ var2, 5) + -53263373;
                        if (!Cls_834.id_0021()) {
                            var3 = (int)((var2 ^ -634905527 ^ 332127992) + 332127992 ^ -928154916958958771L ^ -928154916958958771L);
                            var56 = (Integer.rotateRight(514883762 ^ var2, 6) + -1145228087) * 514883763;
                            var4 += 4;
                        } else {
                            try {
                                var4 += 5;
                                if ((1708696223834066229L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = (var2 ^ -1005367007 ^ 332127992) + 332127992;
                            } catch (IllegalArgumentException var7) {
                                var3 = Integer.reverse(Integer.reverse((var2 ^ -1005367007 ^ 332127992) + 332127992));
                            }

                            var4 += 2;
                        }
                        continue;
                    }

                    if (var4 == 2117979449) {
                        int var53 = (Integer.rotateRight(-258948206 ^ var2, 17) + 635784681) * -258948205;
                        var3 = (var2 ^ -1307555810 ^ 332127992) + 332127992;
                        var53 = (Integer.rotateLeft(-2096378703 ^ var2, 3) + -489985878) * -2096378703;
                        var53 = (int)(4735924837259995983L ^ var2 ^ 4064642812161371811L);
                        var3 = (var2 ^ 362971041 ^ 332127992) + 332127992 + -1844893639 - -1844893639;
                        var4++;
                        continue;
                    }

                    int var49 = (Integer.rotateLeft(-1260515687 ^ var2, 9) + -348036158) * -1260515687;
                    var49 = (int)(8533372020863593295L ^ var2 ^ -4884009647423799032L);
                    if (var4 == -634905527) {
                        var49 = Integer.rotateRight(-1284862462 ^ var2, 9) + -1102786183;
                        Cls_834.id_0022();
                        var3 = (var2 ^ -1005367007 ^ 332127992) + 332127992;
                        var4--;
                        continue;
                    }

                    if (var4 == -1005367007) {
                        var49 = Integer.rotateRight(539618246 ^ var2, 7) - -378459083;
                        this.id_3495(
                            var1,
                            Cls_299.id_3499,
                            Float.intBitsToFloat(1616298589 + -488817245),
                            Float.intBitsToFloat(-1837831627 + -1329654325),
                            id_0320(-1126569301 - 2040916651),
                            Cls_294.id_5518
                        );
                        return;
                    }
                case 2:
                case 5:
                default:
                    break;
                case 3:
                    if (var4 == 559271323) {
                        int var46 = (Integer.rotateRight(1149293943 ^ var2, 11) - 1341618340) * 1149293943;
                        var3 = (var2 ^ 940772950 ^ 332127992) + 332127992 + 777415543 - 777415543;
                        var46 = (Integer.rotateRight(-1303325186 ^ var2, 9) - -1675130627) * -1303325185;
                        var46 = (int)(3374179061683135120L ^ var2 ^ 469980669318525047L);
                        var3 = (var2 ^ 362971041 ^ 332127992) + 332127992 ^ -758944234 ^ -758944234;
                        var4 -= 5;
                        continue;
                    }
                    break;
                case 4:
                    if (var4 == -1401718100) {
                        int var45 = Integer.rotateRight(894850830 ^ var2, 9) - 2043816429;

                        try {
                            var4 += 3;
                            if ((-3429254112187075205L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = (var2 ^ 362971041 ^ 332127992) + 332127992 + 697938735 - 697938735;
                        } catch (UnsupportedOperationException var5) {
                            var3 = (int)((var2 ^ 362971041 ^ 332127992) + 332127992 ^ 9004683468640916469L ^ 9004683468640916469L);
                        }

                        var4 += 3;
                        continue;
                    }
                    break;
                case 6:
                    if (var4 == -585012514) {
                        int var44 = (Integer.rotateLeft(-1815649676 ^ var2, 5) - -377320633) * -1815649675;

                        try {
                            if ((-7417445285048848589L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = (var2 ^ 362971041 ^ 332127992) + 332127992 + 64688578 - 64688578;
                        } catch (NoSuchElementException var6) {
                            var3 = (var2 ^ 362971041 ^ 332127992) + 332127992;
                        }

                        var4 += 4;
                        continue;
                    }

                    if (var4 == -1427115706) {
                        int var40 = (Integer.rotateLeft(-391413899 ^ var2, 16) - 824315494) * -391413899;
                        var40 = (int)(3033685931846855503L ^ var2 ^ 6908665976845892066L);
                        var3 = (var2 ^ 907195515 ^ 332127992) + 332127992;
                        var40 = (Integer.rotateRight(-1715457158 ^ var2, 6) + -1566319871) * -1715457157;
                        var40 = (int)(-3707889126340598378L ^ var2 ^ 2416453248413742276L);
                        var3 = (var2 ^ 362971041 ^ 332127992) + 332127992;
                        var4 += 3;
                        continue;
                    }

                    int var39 = Integer.rotateLeft(-736759644 ^ var2, 13) - -1291468009;
                    break;
                case 7:
                    if (var4 == -444450281) {
                        int var36 = Integer.rotateLeft(-187689915 ^ var2, 17) - -1450175594;
                        var36 = (int)(3918899650992859983L ^ var2 ^ -8538680745034923756L);
                        var3 = (var2 ^ -1580038156 ^ 332127992) + 332127992 + -1801970356 - -1801970356;
                        var36 = Integer.rotateRight(-1869312126 ^ var2, 5) + -2040856583;
                        var3 = (var2 ^ 362971041 ^ 332127992) + 332127992 ^ -567999102 ^ -567999102;
                        var4 += 3;
                        continue;
                    }

                    if (var4 == 691586423) {
                        int var33 = Integer.rotateRight(1112876423 ^ var2, 11) - 212675220;
                        var3 = (var2 ^ 1429475614 ^ 332127992) + 332127992;
                        var33 = Integer.rotateLeft(107390221 ^ var2, 3) - -892625970;
                        var33 = (int)(-4263770645758416049L ^ var2 ^ -1508561726709685127L);
                        var3 = (var2 ^ 362971041 ^ 332127992) + 332127992;
                        var4 += 3;
                        continue;
                    }

                    if (var4 == 1064908367) {
                        int var10000 = Integer.rotateLeft(-457599832 ^ var2, 15) + -1227448429;
                        var10000 = (int)(-7551246386590358580L ^ var2 ^ -2907606705623891016L);
                        var3 = (var2 ^ 660673352 ^ 332127992) + 332127992;
                        var10000 = (int)(8448872413034103013L ^ var2 ^ 2599960507690338129L);
                        var3 = (var2 ^ 362971041 ^ 332127992) + 332127992;
                        continue;
                    }
            }

            int var58 = (Integer.rotateRight(-778115434 ^ var2, 13) - 1721469797) * -778115433;
            var3 = (int)((var2 ^ 362971041 ^ 332127992) + 332127992 ^ -1107238885166831243L ^ -1107238885166831243L);
        }
    }

    public void id_5092(Cls_772 var1, Cls_299 var2, float var3, float var4, float var5) {
        int var6 = Cls_131.ModuleBase(1423559984);
        var6 = System.identityHashCode(this) ^ var6;
        var6 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var6;
        int var7 = var6 ^ 1025126890;
        if ((var7 ^ var6) != 1025126890) {
            int var10000 = (Integer.rotateRight(1774451930 ^ var6, 16) + -753320543) * 1774451931;
        }

        id_11391(this, var1, var2, var3, var4, var5, Cls_294.id_5518);
    }

    public Cls_772 Cls_820() {
        int var1 = -1382575347;
        var1 = Integer.rotateLeft(var1 * 1920830805, 6) ^ 1733854435;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 8);
        int var2 = var1 ^ -1745686006;
        if ((var2 ^ var1) != -1745686006) {
            int var10000 = (979722503 ^ var1) + 2121050820;
        }

        return this.id_5047;
    }

    private static boolean id_11388() {
        int var0 = -1605243075;
        var0 = Integer.rotateLeft(var0 * -1158163411, 10) ^ 947924672;
        int var1 = var0 ^ 2102784370;
        if ((var1 ^ var0) != 2102784370) {
            int var10000 = (-586932657 ^ var0) + 1957304051;
        }

        return Cls_834.id_0025();
    }

    private static boolean id_3561(Cls_802 var0, Cls_772 var1, Cls_299 var2, float var3, float var4, float var5, Cls_294 var6) {
        int var7 = Cls_131.ModuleBase(-44411549);
        var7 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var7, 9);
        var7 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var7, 25);
        int var8 = var7 ^ 1692128569;
        if ((var8 ^ var7) != 1692128569) {
            int var10000 = (Integer.rotateRight(-1719566246 ^ var7, 6) + -1693701599) * -1719566245;
        }

        return var0.id_10357(var1, var2, var3, var4, var5, var6);
    }

    public void id_5128(Cls_790 var1) {
        int var2 = Cls_131.ModuleBase(278864084);
        var2 = System.identityHashCode(this) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1799624838;
        if ((var3 ^ var2) != 1799624838) {
            int var10000 = (Integer.rotateRight(2077964370 ^ var2, 18) + 65630505) * 2077964371;
        }

        this.id_8685 = var1;
    }

    private static int id_11389(Cls_790 var0) {
        int var1 = -695045468;
        var1 = Integer.rotateLeft(var1 * -1641849741, 10) ^ -1963746022;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 990575610;
        if ((var2 ^ var1) != 990575610) {
            int var10000 = (-308770466 ^ var1) + 394323312;
        }

        return var0.id_11265();
    }

    public Cls_772 id_5263() {
        int var1 = 502841499;
        var1 = Integer.rotateLeft(var1 * 250917995, 26) ^ 2011676361;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 2069008706;
        if ((var2 ^ var1) != 2069008706) {
            int var10000 = (1722438105 ^ var1) - -2038452470;
        }

        return this.Cls_652;
    }

    public void id_11392(Cls_772 var1) {
        this.id_3284 = var1;
    }

    public Cls_236 id_3071() {
        return this.id_11378;
    }

    public void id_4992(Cls_772 var1) {
        int var2 = -1118243731;
        var2 = Integer.rotateLeft(var2 * 1133678199, 8) ^ 51649368;
        int var3 = var2 ^ 337693396;
        if ((var3 ^ var2) != 337693396) {
            int var10000 = (-1451737415 ^ var2) + -1340453933;
        }

        this.id_11379 = var1;
    }

    private static float Cls_591(float var0, float var1) {
        int var2 = 1716236996;
        var2 = Integer.rotateLeft(var2 * 422433335, 11) ^ -754136999;
        int var3 = var2 ^ 702790052;
        if ((var3 ^ var2) != 702790052) {
            int var10000 = (1336413024 ^ var2) + -39894056;
        }

        return id_0406.id_0407(var0, var1);
    }

    private static void id_11391(Cls_802 var0, Cls_772 var1, Cls_299 var2, float var3, float var4, float var5, Cls_294 var6) {
        int var7 = Cls_131.ModuleBase(-1324299398);
        var7 = Float.floatToIntBits(var3) ^ var7;
        var7 = (var6 != null ? System.identityHashCode(var6) : 0) ^ var7;
        int var8 = var7 ^ -1247431564;
        if ((var8 ^ var7) != -1247431564) {
            int var10000 = Integer.rotateRight(79003406 ^ var7, 3) - -1772617235;
        }

        var0.id_3495(var1, var2, var3, var4, var5, var6);
    }

    private static float id_0320(int var0) {
        int var1 = -1460066535;
        var1 = Integer.rotateLeft(var1 * 1876489981, 26) ^ -2094972712;
        var1 = Integer.rotateRight(var0 ^ var1, 8);
        int var2 = var1 ^ -265267815;
        if ((var2 ^ var1) != -265267815) {
            int var10000 = (1489597056 ^ var1) - 1735393073;
        }

        return Float.intBitsToFloat(var0);
    }

    public Cls_772 id_5378(class_1309 var1) {
        int var2 = -499976489;
        var2 = Integer.rotateLeft(var2 * 1470461209, 9) ^ 582098371;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 22);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 13);
        int var3 = var2 ^ 174186060;
        if ((var3 ^ var2) != 174186060) {
            int var10000 = (-397203301 ^ var2) + 362589420;
        }

        return new Cls_772(id_10738(var1), id_11393(var1));
    }

    public Cls_772 id_4571() {
        try {
            int var1 = -1563884397;
            var1 = Integer.rotateLeft(var1 * -799473685, 17) ^ -848187883;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 6);
            int var2 = var1 ^ -1140935432;
            if ((var2 ^ var1) != -1140935432) {
                int var10000 = (423080043 ^ var1) + 53498929;
            }

            if ((426 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return mc.field_1724 == null ? Cls_772.id_4832 : Cls_586(this, mc.field_1724);
    }

    public void id_2724(Cls_772 var1) {
        int var2 = -1365235377;
        var2 = Integer.rotateLeft(var2 * -1110272523, 9) ^ -1222822163;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -1572169250;
        if ((var3 ^ var2) != -1572169250) {
            int var10000 = (216707217 ^ var2) + -1838966411;
        }

        this.Cls_652 = var1;
    }

    public Cls_447 id_10093() {
        int var1 = -430411449;
        var1 = Integer.rotateLeft(var1 * 1210397877, 4) ^ 50951017;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 28);
        int var2 = var1 ^ 93149292;
        if ((var2 ^ var1) != 93149292) {
            int var10000 = (-472569557 ^ var1) - 514025548;
        }

        return this.id_11380;
    }

    public Cls_772 id_11394() {
        return this.id_3284;
    }

    public void id_11395(Cls_025 var1) {
        int var2 = 1383399045;
        var2 = Integer.rotateLeft(var2 * 50879629, 26) ^ -233327160;
        int var3 = var2 ^ 814579090;
        if ((var3 ^ var2) != 814579090) {
            int var10000 = (1660519191 ^ var2) - 2116138015;
        }

        this.Cls_445 = var1;
    }

    private static String[] id_9054(String var0) {
        int var1 = -119751583;
        var1 = Integer.rotateLeft(var1 * -1733345241, 23) ^ 336995875;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 27);
        int var2 = var1 ^ 1029734991;
        if ((var2 ^ var1) != 1029734991) {
            int var10000 = (-977519058 ^ var1) + 1158350986;
        }

        return var0.split("\u0003\u0013", -1);
    }

    private static float id_11382(class_1297 var0, class_4050 var1) {
        int var2 = Cls_131.ModuleBase(913896082);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1740451089;
        if ((var3 ^ var2) != -1740451089) {
            int var10000 = (Integer.rotateLeft(-1371922307 ^ var2, 8) - 493325918) * -1371922307;
            var10000 = (int)(7820657159126182735L ^ var2 ^ -2166087272305691456L);
        }

        return var0.method_18381(var1);
    }

    private static double id_11383(class_746 var0) {
        int var1 = -212689482;
        var1 = Integer.rotateLeft(var1 * -1530683429, 10) ^ 562895415;
        int var2 = var1 ^ -181561235;
        if ((var2 ^ var1) != -181561235) {
            int var10000 = (108987867 ^ var1) - 822048400;
        }

        return var0.method_23321();
    }

    private static Cls_772 Cls_586(Cls_802 var0, class_1309 var1) {
        int var2 = -1415158471;
        var2 = Integer.rotateLeft(var2 * 1585854487, 24) ^ -1717947905;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 7);
        int var3 = var2 ^ -1501313931;
        if ((var3 ^ var2) != -1501313931) {
            int var10000 = (220569932 ^ var2) + 883346095;
        }

        return var0.id_5378(var1);
    }

    private static double id_10574(long var0) {
        int var2 = -1296422948;
        var2 = Integer.rotateLeft(var2 * 1953022135, 14) ^ 979458674;
        var2 = (int)var0 ^ var2;
        int var3 = var2 ^ -1485534158;
        if ((var3 ^ var2) != -1485534158) {
            int var10000 = (365865966 ^ var2) - 1069045885;
        }

        return Double.longBitsToDouble(var0);
    }

    private static float id_10738(class_1309 var0) {
        int var1 = -1138872313;
        var1 = Integer.rotateLeft(var1 * -363634087, 15) ^ 1907312819;
        int var2 = var1 ^ -1773008002;
        if ((var2 ^ var1) != -1773008002) {
            int var10000 = (709639033 ^ var1) + 1080208962;
        }

        return var0.method_36454();
    }

    private static float id_11393(class_1309 var0) {
        int var1 = Cls_131.ModuleBase(-1233310246);
        int var2 = var1 ^ -981449155;
        if ((var2 ^ var1) != -981449155) {
            int var10000 = Integer.rotateRight(1945988071 ^ var1, 17) - 269332532;
        }

        return var0.method_36455();
    }

    private static class_4050 id_8245(class_746 var0) {
        int var1 = Cls_131.ModuleBase(388099197);
        int var2 = var1 ^ -1314242361;
        if ((var2 ^ var1) != -1314242361) {
            int var10000 = (Integer.rotateRight(-1500795718 ^ var1, 7) + 793217473) * -1500795717;
        }

        return var0.method_18376();
    }

    private static long id_4541() {
        int var0 = -1678103233;
        var0 = Integer.rotateLeft(var0 * -388457057, 22) ^ -647370518;
        int var1 = var0 ^ -1386157717;
        if ((var1 ^ var0) != -1386157717) {
            int var10000 = (916112468 ^ var0) + -2103457595;
        }

        return System.currentTimeMillis();
    }

    private static double id_11386(double var0) {
        int var2 = Cls_131.ModuleBase(-568184658);
        var2 = Integer.rotateLeft((int)Double.doubleToLongBits(var0) ^ var2, 21);
        int var3 = var2 ^ 1531469399;
        if ((var3 ^ var2) != 1531469399) {
            int var10000 = (Integer.rotateLeft(-2056622343 ^ var2, 3) + 742461282) * -2056622343;
            var10000 = (int)(5177099720376773455L ^ var2 ^ 9005091603386802784L);
        }

        return Math.sin(var0);
    }

    private static void id_1076(Cls_802 var0, Cls_772 var1, Cls_299 var2, float var3, float var4, float var5, Cls_294 var6) {
        int var7 = -32494704;
        var7 = Integer.rotateLeft(var7 * 1185987907, 16) ^ -165258328;
        var7 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var7, 9);
        var7 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var7;
        int var8 = var7 ^ 1128053721;
        if ((var8 ^ var7) != 1128053721) {
            int var10000 = (-1121152951 ^ var7) + -1388904270;
        }

        var0.id_3495(var1, var2, var3, var4, var5, var6);
    }

    private static float id_11387(int var0) {
        int var1 = 1492902247;
        var1 = Integer.rotateLeft(var1 * -925746239, 26) ^ -721319215;
        int var2 = var1 ^ 2061714871;
        if ((var2 ^ var1) != 2061714871) {
            int var10000 = (572040400 ^ var1) + -2137368636;
        }

        return Float.intBitsToFloat(var0);
    }
}
