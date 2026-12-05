package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import net.minecraft.class_243;
import net.minecraft.class_2561;

public class Cls_696 {
    private final Map id_10324 = new HashMap();
    private static final int id_10325 = 814984507;
    private static final int id_10099 = -1582390757;
    private static final int id_7701 = -1354942786;
    private static final int id_4875 = 181555683;
    private static final int sbty97s7oxa = -2068374760;
    private static final int ue99d3q9gcd = 142779263;



    private static CallSite id_1866(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1167562438;
            var15 = Integer.rotateLeft(var15 * -972002713, 6) ^ -716317088;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ 1425457624;
            if ((var16 ^ var15) != 1425457624) {
                int var10000 = (-291591966 ^ var15) + -784788264;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_7701 ^ var1.hashCode() ^ var5 + id_4875 + var8 * 1242358771) + id_7701) ^ id_4875);
            }

            String[] var9 = id_10326(new String(var7));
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

    public void id_8446(String var1) {
        int var4 = 0;
        int var2 = 166280206;
        var2 = Integer.rotateLeft(var2 * 1088229141, 16) ^ -1761255310;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = -1732185609 + var2;

        while (true) {
            var4 = var3 - var2;
            switch (var4 & 15) {
                case 0:
                    if (var4 == -1538191024) {
                        int var93 = Integer.rotateLeft(-141965908 ^ var2, 17) - -32731377;
                        var3 = -1732185609 + var2 + 1017244705 - 1017244705;
                        var93 = (Integer.rotateLeft(-248617451 ^ var2, 17) - 956038086) * -248617451;
                        var93 = (int)(3719067467093699407L ^ var2 ^ 7863429097848425192L);
                        var4 -= 5;
                        continue;
                    }

                    if (var4 == 303680976) {
                        int var92 = (Integer.rotateRight(-1382336073 ^ var2, 8) - 170499172) * -1382336073;

                        try {
                            var4 += 4;
                            if ((2636857173651573611L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = -1732185609 + var2;
                        } catch (ArithmeticException var7) {
                            var3 = -1732185609 + var2 ^ 2037575923 ^ 2037575923;
                        }

                        var4 += 3;
                        continue;
                    }

                    int var90 = (Integer.rotateRight(-197274054 ^ var2, 17) + -1747283903) * -197274053;
                    break;
                case 1:
                    if (var4 == -1247024159) {
                        int var88 = (Integer.rotateLeft(-1904242727 ^ var2, 4) + 1171262082) * -1904242727;
                        var88 = (int)(5534116780912733007L ^ var2 ^ -4703865662328982453L);

                        try {
                            var4 += 3;
                            if ((2695024890749587593L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = -1732185609 + var2 ^ 440141083 ^ 440141083;
                        } catch (IllegalArgumentException var11) {
                            var3 = -1732185609 + var2;
                        }
                        continue;
                    }

                    if (var4 == -1259660351) {
                        int var86 = (Integer.rotateRight(-784792897 ^ var2, 13) - 1514468444) * -784792897;
                        var3 = -1732185609 + var2 + -1603941501 - -1603941501;
                        var86 = (Integer.rotateRight(513881491 ^ var2, 6) + -1176298488) * 513881491;
                        var4 -= 5;
                        continue;
                    }

                    int var84 = Integer.rotateLeft(858737869 ^ var2, 9) - 924314638;
                    var84 = (int)(-1036422818137052337L ^ var2 ^ 4075901811229740778L);
                    break;
                case 3:
                    if (var4 == 2043872163) {
                        int var81 = Integer.rotateLeft(-891315124 ^ var2, 12) - -1787720593;
                        if (!id_5569()) {
                            var81 = (int)(-1197438954786132425L ^ var2 ^ 5929581753018118930L);
                            var3 = -1373099617 + var2 + 754088214 - 754088214;
                            var81 = (int)(-7996733955840317552L ^ var2 ^ 3808656709816586202L);
                            var3 = -1342501749 + var2 + 1296986178 - 1296986178;
                        } else {
                            try {
                                if ((-5978503437528565303L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = -642176228 + var2;
                            } catch (IllegalArgumentException var12) {
                                var3 = -642176228 + var2;
                            }

                            var4 -= 5;
                        }
                        continue;
                    }
                    break;
                case 7:
                    if (var4 == 1404875175) {
                        int var79 = Integer.rotateLeft(889293421 ^ var2, 9) - 1871536750;
                        var79 = (int)(-598094398825895089L ^ var2 ^ -5345628609229339977L);
                        id_0847.id_0848(class_2561.method_30163(Cls_681.id_3153("modules.waypoin".concat("ts.not_found"), var1)));

                        try {
                            if ((1728356358206188841L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = Integer.reverse(Integer.reverse(-1459675959 + var2));
                        } catch (UnsupportedOperationException var15) {
                            var3 = (int)(-1459675959 + var2 ^ 4214458459047091398L ^ 4214458459047091398L);
                        }

                        var4--;
                        continue;
                    }

                    if (var4 == 1494803927) {
                        int var74 = Integer.rotateLeft(564939137 ^ var2, 7) + 406488538;
                        var74 = (int)(-2080971182490457265L ^ var2 ^ 3605275650169531372L);
                        var3 = -197676976 + var2;
                        var74 = Integer.rotateLeft(-988935360 ^ var2, 11) + -518980613;
                        var74 = (int)(-75361219675922021L ^ var2 ^ 8920965052636352569L);
                        var3 = (int)(-1573644998 + var2 ^ 7978183639335777738L ^ 7978183639335777738L);
                        var74 = (int)(-6004282926985253717L ^ var2 ^ -177311092808027000L);
                        var3 = -1732185609 + var2 ^ 1187454379 ^ 1187454379;
                        var4 -= 4;
                        continue;
                    }

                    if (var4 == -1732185609) {
                        int var70 = Integer.rotateRight(-1573319385 ^ var2, 7) - -1455016204;
                        if (id_5569()) {
                            var3 = -180424450 + var2 + -1121700489 - -1121700489;
                            var70 = Integer.rotateRight(1718532042 ^ var2, 15) + 1808130225;
                            var3 = -642176228 + var2 + -2036918808 - -2036918808;
                        } else {
                            var3 = -1342501749 + var2 ^ 419605614 ^ 419605614;
                            var70 = Integer.rotateLeft(983828449 ^ var2, 10) + 507155322;
                            var70 = (int)(-570081539789624497L ^ var2 ^ -5852283567308513796L);
                            var4 += 3;
                        }
                        continue;
                    }
                    break;
                case 9:
                    if (var4 == -1459675959) {
                        int var69 = Integer.rotateRight(185656079 ^ var2, 4) - 1533615628;
                        return;
                    }

                    if (var4 == 1151017945) {
                        int var68 = Integer.rotateRight(811848899 ^ var2, 9) + -529243432;

                        try {
                            var4 += 3;
                            if ((7092887724818594939L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = -1732185609 + var2 + -1663493500 - -1663493500;
                        } catch (ArithmeticException var6) {
                            var3 = Integer.reverse(Integer.reverse(-1732185609 + var2));
                        }

                        var4 += 3;
                        continue;
                    }

                    if (var4 == 1356391753) {
                        int var66 = (Integer.rotateLeft(780100628 ^ var2, 8) - -1513439833) * 780100629;
                        var3 = 1062117311 + var2 ^ -21247096 ^ -21247096;
                        var66 = Integer.rotateRight(-796248530 ^ var2, 13) - 1159343821;

                        try {
                            var4 += 3;
                            if ((4287143989613431991L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = -1732185609 + var2 + 1851399742 - 1851399742;
                        } catch (IllegalStateException var5) {
                            var3 = -1732185609 + var2 ^ 343405758 ^ 343405758;
                        }
                        continue;
                    }
                    break;
                case 11:
                    if (var4 == 1063802619) {
                        int var63 = Integer.rotateRight(-1373062485 ^ var2, 8) + 457980400;
                        var3 = (int)(-731815545 + var2 ^ 1626609536495136168L ^ 1626609536495136168L);
                        var63 = (Integer.rotateRight(-689057 ^ var2, 18) - 51883708) * -689057;
                        var63 = (int)(-6962324557109230164L ^ var2 ^ 5195141584273707792L);
                        var3 = (int)(-1732185609 + var2 ^ 604707164710017596L ^ 604707164710017596L);
                        var4++;
                        continue;
                    }

                    if (var4 == -1342501749) {
                        int var60 = (Integer.rotateRight(1122545406 ^ var2, 11) - 512413693) * 1122545407;
                        if (this.id_10324.remove(var1) != null) {
                            var3 = (int)(-2028283184 + var2 ^ 5156929415694881972L ^ 5156929415694881972L);
                            var60 = (Integer.rotateLeft(1460603801 ^ var2, 13) + -1892677950) * 1460603801;
                            var60 = (int)(-7656781666998490289L ^ var2 ^ -5316355211651414358L);
                            var3 = 857379934 + var2 ^ -1188037129 ^ -1188037129;
                        } else {
                            try {
                                var4 += 2;
                                if ((6413382389638127985L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = 1404875175 + var2 ^ 1642124030 ^ 1642124030;
                            } catch (ArithmeticException var14) {
                                var3 = (int)(1404875175 + var2 ^ -8881403178170865471L ^ -8881403178170865471L);
                            }

                            var4++;
                        }
                        continue;
                    }

                    if (var4 == -1528904533) {
                        int var58 = Integer.rotateLeft(-1682578751 ^ var2, 6) + -547089254;
                        var58 = (int)(6415180840096295759L ^ var2 ^ 7244184149084938207L);

                        try {
                            var4 -= 2;
                            if ((-8188020462364450645L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = (int)(-1732185609 + var2 ^ 8038205189930621484L ^ 8038205189930621484L);
                        } catch (UnsupportedOperationException var10) {
                            var3 = -1732185609 + var2 + 517708863 - 517708863;
                        }

                        var4 -= 5;
                        continue;
                    }
                    break;
                case 12:
                    if (var4 == -642176228) {
                        int var57 = (Integer.rotateLeft(-1720359084 ^ var2, 6) - -1718279577) * -1720359083;
                        throw null;
                    }
                    break;
                case 13:
                    if (var4 == -1743315155) {
                        int var55 = Integer.rotateRight(-928267866 ^ var2, 12) - 1361711701;
                        var55 = (int)(-8424701697179932940L ^ var2 ^ 1842620240967416827L);
                        var3 = (int)(-1732185609 + var2 ^ 389267448427761868L ^ 389267448427761868L);
                        continue;
                    }
                    break;
                case 14:
                    if (var4 == 1671697486) {
                        int var53 = Integer.rotateLeft(2064847204 ^ var2, 18) - -341001641;
                        var53 = (int)(6435195908384160711L ^ var2 ^ 3195878026930364237L);
                        var3 = -1732185609 + var2 ^ 64043006 ^ 64043006;
                        var4 -= 5;
                        continue;
                    }

                    if (var4 == 857379934) {
                        int var52 = Integer.rotateRight(1486145251 ^ var2, 14) + -1100893000;
                        id_2898(
                            id_0600(
                                id_9089(
                                    id_10327(
                                        "꺖灥\u137d㉚핒\uf429霠뙏备磧ᯬ㫛\uddd5id_10328龱뺙䆏挬ɵ╂쑚\ue721蘯ꤌ䠜",
                                        id_10329(-1700462052 ^ -1440467891, 4),
                                        1290638127 ^ -233203326,
                                        id_10330(-1438738975 ^ -2123038838, 5)
                                    ),
                                    new Object[]{var1}
                                )
                            )
                        );

                        try {
                            var4 += 2;
                            if ((-7535393546973631213L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = -1459675959 + var2 + -1121768918 - -1121768918;
                        } catch (IllegalArgumentException var13) {
                            var3 = Integer.reverse(Integer.reverse(-1459675959 + var2));
                        }

                        var4 -= 4;
                        continue;
                    }

                    int var48 = (Integer.rotateRight(-1041413541 ^ var2, 11) + -2145804224) * -1041413541;
                    if (var4 == 464991534) {
                        var48 = Integer.rotateLeft(1694138856 ^ var2, 15) + 1051941459;
                        var3 = 409185299 + var2 + 2133556870 - 2133556870;
                        var48 = Integer.rotateLeft(1441821860 ^ var2, 13) - 1820049175;

                        try {
                            if ((6955090782651971325L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = -1732185609 + var2 + 756306093 - 756306093;
                        } catch (NoSuchElementException var8) {
                            var3 = -1732185609 + var2 ^ -32200970 ^ -32200970;
                        }

                        var4 += 5;
                        continue;
                    }

                    if (var4 == 988696974) {
                        var48 = (Integer.rotateLeft(383909852 ^ var2, 5) - -910452001) * 383909853;

                        try {
                            var3 = -1732185609 + var2;
                        } catch (IllegalStateException var9) {
                            var3 = -1732185609 + var2;
                        }

                        var4 += 2;
                        continue;
                    }
                    break;
                case 15:
                    if (var4 == -2059537665) {
                        int var10000 = Integer.rotateLeft(-163979411 ^ var2, 17) - -715149970;
                        var10000 = (int)(3786244500814621519L ^ var2 ^ 2292476358791120071L);
                        var3 = -1909938650 + var2 ^ -1449018151 ^ -1449018151;
                        var10000 = Integer.rotateLeft(734444005 ^ var2, 8) - 1366172150;
                        var10000 = (int)(-1624647348425266353L ^ var2 ^ -3260461981756784839L);
                        var3 = -1732185609 + var2 + 1451185993 - 1451185993;
                        continue;
                    }
            }

            int var91 = (Integer.rotateLeft(1351267028 ^ var2, 13) - -987150617) * 1351267029;
            var3 = -1732185609 + var2 ^ -1013483646 ^ -1013483646;
        }
    }

    public void id_9073(String var1, int var2, int var3, int var4) {
        int var6 = 808136694;
        var6 = Integer.rotateLeft(var6 * -1631706761, 7) ^ 282211291;
        var6 = System.identityHashCode(this) ^ var6;
        var6 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var6;
        int var7 = var6 ^ 565349732;
        if ((var7 ^ var6) != 565349732) {
            int var10000 = (295281298 ^ var6) - -1017246007;
        }

        class_243 var5 = new class_243(var2, var3, var4);
        if (this.id_10324.containsKey(var1)) {
            id_10331(
                id_7627(
                    Cls_681.id_3153("modules.wayp".concat(id_10327("រ쥭꩹譕汃䵬⸸༗\ue017쇻ꋯ菖", -514226483 ^ 1505171044, -1532658996 - 209253014, id_3301(-1418168740) ^ 721612545)), var1)
                )
            );
        } else {
            this.id_10324.put(var1, var5);
            id_0847.id_0848(class_2561.method_30163(Cls_681.id_3153("modules.waypoints.added", var1, var2, id_1857(var3), var4)));
        }
    }

    private static CallSite gfol5owb8k(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ sbty97s7oxa ^ var1.hashCode()) + var5 + ue99d3q9gcd + var8 ^ sbty97s7oxa, 24) + ue99d3q9gcd
                );
            }

            String[] var9 = hp1n8b2qpu(new String(var7));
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

    public Set<java.util.Map.Entry<String, class_243>> id_2493() {
        int var1 = Cls_162.id_0605(92120749);
        int var2 = var1 ^ 745275654;
        if ((var2 ^ var1) != 745275654) {
            int var10000 = Integer.rotateRight(689022891 ^ var1, 8) + -41882384;
        }

        return this.id_10324.entrySet();
    }

    private static int id_10330(int var0, int var1) {
        int var2 = -1741307661;
        var2 = Integer.rotateLeft(var2 * -1144146759, 12) ^ 1834563669;
        var2 = var0 ^ var2;
        int var3 = var2 ^ -1607993729;
        if ((var3 ^ var2) != -1607993729) {
            int var10000 = (940717708 ^ var2) - -2096005337;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_10332(String var0, int var1, int var2, int var3) {
        int var4 = -1081013455;
        var4 = Integer.rotateLeft(var4 * 231680903, 12) ^ -595152381;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -323275921;
        if ((var5 ^ var4) != -323275921) {
            int var10000 = (1395275870 ^ var4) - 36525414;
        }

        return id_10327(var0, var1, var2, var3);
    }

    private static int id_3301(int var0) {
        int var1 = 1615114590;
        var1 = Integer.rotateLeft(var1 * 1893830099, 6) ^ -285223457;
        int var2 = var1 ^ -1233529980;
        if ((var2 ^ var1) != -1233529980) {
            int var10000 = (-700620070 ^ var1) - 1216109093;
        }

        return Integer.reverse(var0);
    }

    private static class_2561 id_0600(String var0) {
        int var1 = -144186286;
        var1 = Integer.rotateLeft(var1 * 168628311, 9) ^ 1989253937;
        int var2 = var1 ^ -289402688;
        if ((var2 ^ var1) != -289402688) {
            int var10000 = (430437522 ^ var1) + 1009334914;
        }

        return class_2561.method_30163(var0);
    }

    private static String[] hp1n8b2qpu(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void id_2898(class_2561 var0) {
        int var1 = 844411747;
        var1 = Integer.rotateLeft(var1 * -2050204853, 13) ^ -1863638209;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 16);
        int var2 = var1 ^ -1886387035;
        if ((var2 ^ var1) != -1886387035) {
            int var10000 = (-1111181370 ^ var1) + -586903848;
        }

        id_0847.id_0848(var0);
    }

    public void id_6664() {
        int var1 = 316870467;
        var1 = Integer.rotateLeft(var1 * 1020691241, 13) ^ 622227389;
        int var2 = var1 ^ -97024168;
        if ((var2 ^ var1) != -97024168) {
            int var10000 = (-388724709 ^ var1) - 1645669284;
        }

        this.id_10324.clear();
        id_0847.id_0848(Cls_228(Cls_681.id_1398("modules.waypoints.cleared")));
    }

    private static void id_10331(class_2561 var0) {
        int var1 = 714196175;
        var1 = Integer.rotateLeft(var1 * 3220355, 4) ^ 1558723922;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 11);
        int var2 = var1 ^ -2065800193;
        if ((var2 ^ var1) != -2065800193) {
            int var10000 = (-1370511568 ^ var1) - -914177496;
        }

        id_0847.id_0850(var0);
    }

    public boolean id_1044(String var1) {
        int var2 = -37606253;
        var2 = Integer.rotateLeft(var2 * -2044555753, 20) ^ 1894618994;
        int var3 = var2 ^ 1912689680;
        if ((var3 ^ var2) != 1912689680) {
            int var10000 = (-1883015037 ^ var2) - 2054009498;
        }

        return this.id_10324.containsKey(var1);
    }

    private static Integer id_1857(int var0) {
        int var1 = 1873403105;
        var1 = Integer.rotateLeft(var1 * -1098332449, 12) ^ -1458143645;
        int var2 = var1 ^ -384028500;
        if ((var2 ^ var1) != -384028500) {
            int var10000 = (-2034897843 ^ var1) + 611273148;
        }

        return var0;
    }

    private static boolean id_5569() {
        int var0 = Cls_162.id_0605(-488304714);
        int var1 = var0 ^ -205179967;
        if ((var1 ^ var0) != -205179967) {
            int var10000 = (Integer.rotateRight(287325303 ^ var0, 5) - 390394276) * 287325303;
        }

        return Cls_834.id_0025();
    }

    private static int id_10329(int var0, int var1) {
        int var2 = -1893767153;
        var2 = Integer.rotateLeft(var2 * 630905507, 3) ^ 170269574;
        var2 = Integer.rotateLeft(var0 ^ var2, 24);
        var2 = Integer.rotateRight(var1 ^ var2, 15);
        int var3 = var2 ^ 1728678526;
        if ((var3 ^ var2) != 1728678526) {
            int var10000 = (-401153423 ^ var2) + 1733687343;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_9089(String var0, Object[] var1) {
        int var2 = -575594071;
        var2 = Integer.rotateLeft(var2 * 870705231, 11) ^ 976938746;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 21);
        int var3 = var2 ^ -1815852301;
        if ((var3 ^ var2) != -1815852301) {
            int var10000 = (1316318042 ^ var2) - 1206250990;
        }

        return Cls_681.id_3153(var0, var1);
    }

    private static class_2561 Cls_228(String var0) {
        int var1 = -1220880994;
        var1 = Integer.rotateLeft(var1 * 679413363, 15) ^ -762693243;
        int var2 = var1 ^ -1897268771;
        if ((var2 ^ var1) != -1897268771) {
            int var10000 = (970140739 ^ var1) - -645301116;
        }

        return class_2561.method_30163(var0);
    }

    private static String[] id_10326(String var0) {
        int var1 = Cls_162.id_0605(-544438547);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 17);
        int var2 = var1 ^ 1156139154;
        if ((var2 ^ var1) != 1156139154) {
            int var10000 = (Integer.rotateRight(-1687826817 ^ var1, 6) - -709779300) * -1687826817;
        }

        return var0.split("\u0004\u000e", -1);
    }

    private static class_2561 id_7627(String var0) {
        int var1 = -1411155786;
        var1 = Integer.rotateLeft(var1 * -1288098597, 18) ^ 731001451;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 499737350;
        if ((var2 ^ var1) != 499737350) {
            int var10000 = (-1238754384 ^ var1) - 2003927444;
        }

        return class_2561.method_30163(var0);
    }

    private static String id_10333(String var0, int var1, int var2, int var3) {
        int var4 = Cls_162.id_0605(1542485051);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -300645520;
        if ((var5 ^ var4) != -300645520) {
            int var10000 = Integer.rotateRight(-1243285685 ^ var4, 9) + 186093904;
        }

        return id_10327(var0, var1, var2, var3);
    }

    private static String id_10327(String var0, int var1, int var2, int var3) {
        int var6 = 1099941582;
        var6 = Integer.rotateLeft(var6 * -1978601167, 13) ^ 226635199;
        var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 28);
        var6 = var1 ^ var6;
        int var7 = var6 ^ -86304369;
        if ((var7 ^ var6) != -86304369) {
            int var10000 = (-1152065727 ^ var6) - -1119925329;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -303222994 ^ var2 ^ var5 * 401731055 ^ id_10325, 4) ^ id_10099);
        }

        return new String(var4);
    }
}
