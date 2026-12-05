package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import net.minecraft.class_2561;
import net.minecraft.class_320;
import us.movy.moondlc.Moondlc;

public class Cls_769 implements Cls_412 {
    private final List id_6667 = new ArrayList();
    private static final int id_6799 = 1051325597;
    private static final int id_9162 = 711402959;
    private static final int Cls_834 = 671737543;
    private static final int id_11132 = -1414779368;
    private static final int ushktrr02 = 857789477;
    private static final int eb01oujn = 1050869390;

    public Cls_769() {
        this.id_11133();
    }



    public void id_11133() {
        try {
            int var1 = -1927551150;
            var1 = Integer.rotateLeft(var1 * -2030355155, 7) ^ 965927542;
            int var2 = var1 ^ -1510382967;
            if ((var2 ^ var1) != -1510382967) {
                int var10000 = (685934043 ^ var1) + 796265230;
            }

            if ((303 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!us.m0vy.moondlc.m0vyguard.Cls_834.id_0021()) {
            id_11134();
        }

        id_11135(Cls_277.id_0149());
        this.id_6667.clear();
        this.id_6667.addAll(id_4812().id_4068());
    }

    private static CallSite bpao0wues2(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ ushktrr02 ^ var1.hashCode() ^ var5 + eb01oujn + var8 * -250324731) + ushktrr02) ^ eb01oujn
                );
            }

            String[] var9 = xuasee0w4j(new String(var7));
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

    private static CallSite Cls_297(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1420767324;
            var15 = Integer.rotateLeft(var15 * -1218449431, 16) ^ 1802270422;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 6);
            int var16 = var15 ^ 36369294;
            if ((var16 ^ var15) != 36369294) {
                int var10000 = (1451606994 ^ var15) - 2056585910;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ Cls_834 ^ var1.hashCode()) + var5 + id_11132 + var8 ^ Cls_834, 12) + id_11132);
            }

            String[] var9 = id_11136(new String(var7));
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

    public void id_7603(String var1) {
        int var4 = 0;
        int var2 = 1301486739;
        var2 = Integer.rotateLeft(var2 * 1782164633, 22) ^ -1373941488;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 16);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = (int)(-844383767 + var2 ^ 1650831110119722834L ^ 1650831110119722834L);

        while (true) {
            var4 = var3 - var2;
            if (var4 == -1744330340) {
                int var10000 = (Integer.rotateLeft(-1814491844 ^ var2, 5) - -341427841) * -1814491843;
                var10000 = (int)(-3402149535735953100L ^ var2 ^ -4937247191987254205L);
                var3 = -1788758219 + var2;
                var10000 = (int)(-2024712075150741187L ^ var2 ^ 8304748590024911388L);
                var3 = -844383767 + var2;
                var4 += 5;
            } else if (var4 != -844383767) {
                if (var4 != -1540869203) {
                    if (var4 == -1739002476) {
                        int var102 = (Integer.rotateRight(-1549786062 ^ var2, 7) + -725483191) * -1549786061;
                        return;
                    }

                    switch (var4) {
                        case -2126325635:
                            int var100 = Integer.rotateRight(1552634863 ^ var2, 14) - 960284972;
                            var3 = -237066980 + var2 ^ 444509758 ^ 444509758;
                            var100 = Integer.rotateRight(-749488894 ^ var2, 13) + -1686074759;
                            var3 = -844383767 + var2 + 12669978 - 12669978;
                            var4++;
                            break;
                        case -2106952483:
                            int var98 = Integer.rotateRight(445428559 ^ var2, 6) - 996627916;
                            id_0847.id_0848(
                                class_2561.method_30163(
                                    Cls_681.id_3153(
                                        id_3353(
                                            id_11137(
                                                "雡\uf81f䬫\uda59\u2d6b벖ྪ黏\ue1bd",
                                                Integer.rotateLeft(1907564943 ^ 1711342886, 9),
                                                id_11138(-216486437) ^ -114212446,
                                                Integer.reverse(1458224783) ^ -1311614896
                                            ),
                                            id_11139("Ʇ쥗空\ueb04ᰱ跉㻨꿇킣䉌\uf36b搃锺id_11140", 319240156 + 1434788105, 2124770577 ^ -16437444, id_11141(-37161419) ^ -322954107)
                                        ),
                                        var1
                                    )
                                )
                            );
                            var3 = -1739002476 + var2 + 1246555191 - 1246555191;
                            var98 = Integer.rotateLeft(97667304 ^ var2, 3) + -1194036397;
                            break;
                        case -2080042265:
                            int var95 = (Integer.rotateRight(700699518 ^ var2, 8) - 320093053) * 700699519;
                            var95 = (int)(7931014873654899272L ^ var2 ^ -4795359815419858448L);
                            var3 = 1512437676 + var2;
                            var95 = (int)(-3938169398326144346L ^ var2 ^ 7127116123235565408L);
                            var3 = -844383767 + var2 + -920716588 - -920716588;
                            var4 -= 5;
                            break;
                        case -1874968227:
                            int var93 = Integer.rotateLeft(1093545928 ^ var2, 11) + -386570125;
                            var3 = Integer.reverse(Integer.reverse(1105703736 + var2));
                            var93 = Integer.rotateRight(1172339530 ^ var2, 11) + 2056031537;

                            try {
                                var4--;
                                if ((4691771082716771869L ^ var2 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var3 = -844383767 + var2;
                            } catch (UnsupportedOperationException var5) {
                                var3 = -844383767 + var2;
                            }

                            var4 += 3;
                            break;
                        case -1472938538:
                            int var91 = (Integer.rotateLeft(-1890737067 ^ var2, 4) - 1589937542) * -1890737067;
                            var91 = (int)(5620222302442810191L ^ var2 ^ -1612144518139136465L);

                            try {
                                var4 += 2;
                                var3 = -844383767 + var2 ^ 924222475 ^ 924222475;
                            } catch (ArithmeticException var9) {
                                var3 = Integer.reverse(Integer.reverse(-844383767 + var2));
                            }
                            break;
                        case -1281413377:
                            int var89 = (Integer.rotateRight(916555127 ^ var2, 9) - -1578317660) * 916555127;
                            var3 = (int)(-844383767 + var2 ^ 8247348179692821856L ^ 8247348179692821856L);
                            var89 = (Integer.rotateLeft(-753877424 ^ var2, 13) + -1822119189) * -753877423;
                            var4 -= 5;
                            break;
                        case -1127560737:
                            int var88 = Integer.rotateRight(1453216003 ^ var2, 13) + -2121699688;
                            if (this.id_6667.contains(var1)) {
                                try {
                                    var4 += 4;
                                    var3 = -2106952483 + var2 ^ 1041835277 ^ 1041835277;
                                } catch (NoSuchElementException var16) {
                                    var3 = -2106952483 + var2 ^ -1048669368 ^ -1048669368;
                                }

                                var4++;
                            } else {
                                try {
                                    if ((3712665657894856667L ^ var2 | 1L) == 0L) {
                                        throw new ArithmeticException();
                                    }

                                    var3 = -977515083 + var2 ^ 2014108181 ^ 2014108181;
                                } catch (ArithmeticException var15) {
                                    var3 = -977515083 + var2;
                                }

                                var4 += 3;
                            }
                            break;
                        case -1067524480:
                            int var87 = Integer.rotateRight(1854560962 ^ var2, 16) + 1730059449;

                            try {
                                var4--;
                                if ((4113670040977884489L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = -844383767 + var2 ^ 1094448207 ^ 1094448207;
                            } catch (ArithmeticException var7) {
                                var3 = -844383767 + var2;
                            }

                            var4 += 3;
                            break;
                        case -977515083:
                            int var85 = (Integer.rotateLeft(1134711733 ^ var2, 11) - 889569830) * 1134711733;
                            var85 = (int)(-9146532081963832497L ^ var2 ^ 459511310451257328L);
                            if (var1.equalsIgnoreCase(id_11142(mc.method_1548()))) {
                                var3 = Integer.reverse(Integer.reverse(-701143033 + var2));
                                var4 -= 3;
                            } else {
                                var3 = 449568789 + var2 + -1749844381 - -1749844381;
                                var4 += 4;
                            }
                            break;
                        case -746436043:
                            int var84 = Integer.rotateRight(1808995299 ^ var2, 16) + 317523896;
                            if (Moondlc.getInstance().getTargetManager().id_8472().contains(var1)) {
                                var3 = Integer.reverse(Integer.reverse(603529858 + var2));
                            } else {
                                try {
                                    if ((-1042282286975915261L ^ var2 | 1L) == 0L) {
                                        throw new IllegalArgumentException();
                                    }

                                    var3 = -1127560737 + var2 ^ -771096851 ^ -771096851;
                                } catch (IllegalArgumentException var13) {
                                    var3 = (int)(-1127560737 + var2 ^ 8614079223034021313L ^ 8614079223034021313L);
                                }

                                var4 += 2;
                            }
                            break;
                        case -701143033:
                            int var83 = (Integer.rotateRight(-1875704457 ^ var2, 5) - 2055948452) * -1875704457;
                            id_0847.id_0850(class_2561.method_30163(Cls_681.id_1398("commands.friends.self")));

                            try {
                                var4 -= 5;
                                var3 = -1739002476 + var2 ^ 639197574 ^ 639197574;
                            } catch (IllegalStateException var12) {
                                var3 = (int)(-1739002476 + var2 ^ -8934811430107530259L ^ -8934811430107530259L);
                            }

                            var4 += 3;
                            break;
                        case -94891944:
                            int var82 = (Integer.rotateRight(1913598995 ^ var2, 17) + -734728824) * 1913598995;

                            try {
                                var4 += 5;
                                var3 = -844383767 + var2 + -1038045306 - -1038045306;
                            } catch (ArithmeticException var10) {
                                var3 = Integer.reverse(Integer.reverse(-844383767 + var2));
                            }

                            var4 += 3;
                            break;
                        case 318856477:
                            int var80 = Integer.rotateLeft(-575228479 ^ var2, 14) + -578969190;
                            var80 = (int)(2234942084896582479L ^ var2 ^ -3852685332755934247L);

                            try {
                                if ((8913016715173739879L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = -844383767 + var2;
                            } catch (IllegalStateException var8) {
                                var3 = -844383767 + var2;
                            }
                            break;
                        case 449568789:
                            int var79 = Integer.rotateRight(1532505350 ^ var2, 14) - 336270069;
                            this.id_6667.add(var1);
                            id_11143(Cls_277.id_0149(), var1);
                            id_0847.id_0848(
                                id_0158(
                                    Cls_681.id_3153(
                                        id_11139("싫강ἡ蹓祡\ue89c宠쫅떷✍", id_11144(-55052681 ^ -639273362, 15), 153552905 + 1254253378, 740740199 - -344474323)
                                            .concat("riends.added"),
                                        var1
                                    )
                                )
                            );

                            try {
                                var3 = -1739002476 + var2 ^ 1328600115 ^ 1328600115;
                            } catch (ArithmeticException var11) {
                                var3 = Integer.reverse(Integer.reverse(-1739002476 + var2));
                            }

                            var4 -= 5;
                            break;
                        case 501024814:
                            int var76 = Integer.rotateRight(-1260218141 ^ var2, 9) + -338812232;
                            var3 = -23086637 + var2 + -1003475171 - -1003475171;
                            var76 = Integer.rotateRight(-1727667130 ^ var2, 6) - -1944829003;
                            var3 = -844383767 + var2;
                            var76 = Integer.rotateLeft(-374262784 ^ var2, 16) + 1356000059;
                            var4 += 5;
                            break;
                        case 603529858:
                            int var73 = Integer.rotateLeft(1188237161 ^ var2, 11) + -1746109198;
                            var73 = (int)(-8907661205144540337L ^ var2 ^ -4622800869036350190L);
                            id_0847.id_0850(class_2561.method_30163(Cls_681.id_1398("commands.friends.target")));
                            var73 = (int)(-694892159572911553L ^ var2 ^ -8937777927478034073L);
                            var3 = -1739002476 + var2 ^ 1516707233 ^ 1516707233;
                            var4--;
                            break;
                        case 947345720:
                            int var70 = Integer.rotateRight(1049250063 ^ var2, 10) - -1759741940;
                            var3 = Integer.reverse(Integer.reverse(-592678770 + var2));
                            var70 = Integer.rotateRight(248166822 ^ var2, 4) - -823518635;
                            var3 = 1030430562 + var2;
                            var70 = Integer.rotateLeft(-167882688 ^ var2, 17) + -836151557;
                            var3 = -844383767 + var2 ^ -2094893006 ^ -2094893006;
                            var4 += 3;
                            break;
                        case 1037185419:
                            int var66 = Integer.rotateLeft(399264133 ^ var2, 5) - -434469290;
                            var66 = (int)(-3062755918437094577L ^ var2 ^ 3603023850355820332L);
                            var3 = Integer.reverse(Integer.reverse(-1044647359 + var2));
                            var66 = Integer.rotateRight(1228296846 ^ var2, 12) - -504258963;
                            var3 = (int)(500710216 + var2 ^ 3357411905061046869L ^ 3357411905061046869L);
                            var66 = (Integer.rotateRight(37344375 ^ var2, 3) - 1230920100) * 37344375;
                            var3 = (int)(-844383767 + var2 ^ 1261303967118478397L ^ 1261303967118478397L);
                            var4 += 5;
                            break;
                        case 1206119186:
                            int var65 = (Integer.rotateRight(1660821463 ^ var2, 15) - 19102276) * 1660821463;
                            id_0847.id_0850(class_2561.method_30163(Cls_681.id_1398("commands.friends.target")));

                            try {
                                var4 += 3;
                                var3 = -1739002476 + var2 ^ 1242645413 ^ 1242645413;
                            } catch (IllegalArgumentException var14) {
                                var3 = Integer.reverse(Integer.reverse(-1739002476 + var2));
                            }

                            var4 += 4;
                            break;
                        case 1509504367:
                            int var63 = (Integer.rotateLeft(98094613 ^ var2, 3) - -1180789818) * 98094613;
                            var63 = (int)(-4077340787047339185L ^ var2 ^ 4404664584027775749L);
                            us.m0vy.moondlc.m0vyguard.Cls_834.id_0022();
                            throw null;
                        case 2097742069:
                            int var60 = Integer.rotateRight(206859074 ^ var2, 4) + -2104058823;
                            var3 = Integer.reverse(Integer.reverse(709028426 + var2));
                            var60 = (Integer.rotateLeft(785872376 ^ var2, 8) + -1334515645) * 785872377;
                            var3 = (int)(-455650986 + var2 ^ -6426182482977190489L ^ -6426182482977190489L);
                            var60 = Integer.rotateRight(-1144815422 ^ var2, 10) + -1056295239;
                            var3 = -844383767 + var2 ^ -10851790 ^ -10851790;
                            var4 -= 4;
                            break;
                        default:
                            int var59 = (Integer.rotateLeft(-254608840 ^ var2, 17) + 770305027) * -254608839;
                            var3 = -844383767 + var2 + 20888610 - 20888610;
                    }
                } else {
                    int var103 = Integer.rotateRight(-1251394866 ^ var2, 9) - -65290707;

                    try {
                        var4 -= 3;
                        if ((-3220330405799526635L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = -844383767 + var2;
                    } catch (ArithmeticException var6) {
                        var3 = -844383767 + var2;
                    }

                    var4 += 5;
                }
            } else {
                int var104 = (Integer.rotateLeft(1164235408 ^ var2, 11) + 1804803755) * 1164235409;
                if (us.m0vy.moondlc.m0vyguard.Cls_834.id_0021()) {
                    var3 = (int)(-789391022 + var2 ^ 4350674316148792573L ^ 4350674316148792573L);
                    var104 = (Integer.rotateLeft(1851738192 ^ var2, 16) + 1642553579) * 1851738193;
                    var3 = -746436043 + var2 ^ -737810085 ^ -737810085;
                    var4++;
                } else {
                    var104 = (int)(-3581638237463699953L ^ var2 ^ 1193278777304035655L);
                    var3 = 1509504367 + var2 + -870965492 - -870965492;
                    var4 += 5;
                }
            }
        }
    }

    public void id_7625(String var1) {
        try {
            int var2 = -2055680385;
            var2 = Integer.rotateLeft(var2 * -2110146527, 15) ^ -1347673990;
            var2 = System.identityHashCode(this) ^ var2;
            var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
            int var3 = var2 ^ 519497990;
            if ((var3 ^ var2) != 519497990) {
                int var10000 = (-1685182599 ^ var2) + -2009023844;
            }

            if ((367 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (us.m0vy.moondlc.m0vyguard.Cls_834.id_0025()) {
            throw null;
        }

        if (this.id_6667.contains(var1)) {
            this.id_6667.remove(var1);
            id_4159(Cls_277.id_0149(), var1);
            id_11145(
                class_2561.method_30163(
                    Cls_681.id_3153(
                        id_11139("⇧伙id_11146浟驭ஐ뢬⧉嚻쐁産\ue24a፸肁ㆽ廇쾨紂\uea27᭑衡㦎ꚮퟁ", -1034976326 - -1270727139, -1335288804 ^ 153359350, id_2332(-793362615 ^ 1161660616, 24)), var1
                    )
                )
            );
        } else {
            id_0847.id_0848(
                class_2561.method_30163(
                    Cls_681.id_3153(
                        id_11139("ᓹ稇줳塁꽳㺎趲᳗接\uf11f䀽흔♦떟ң毙襁䠀\udf33⹖뵏ಃ鎭\ue2d2燺윋嘾", -1021808651 ^ 1335496448, 1915269099 ^ -1174293311, id_11147(-1012943527 ^ 1444152024, 24)),
                        var1
                    )
                )
            );
        }
    }

    public void id_9435() {
        int var3 = 0;
        int var1 = 1390628;
        var1 = Integer.rotateLeft(var1 * -1850076539, 4) ^ 827482623;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = Integer.reverse(Integer.reverse(-1404770508 * -553488809 + 756826793 ^ var1));

        while (true) {
            var3 = ((var2 ^ var1) - 756826793) * 1703959911;
            if (var3 == -192290752) {
                int var10000 = (Integer.rotateLeft(1297224724 ^ var1, 12) - 1632505255) * 1297224725;
                var2 = Integer.reverse(Integer.reverse(-2128969617 * -553488809 + 756826793 ^ var1));
                var10000 = (Integer.rotateLeft(1764724029 ^ var1, 16) - -1054885474) * 1764724029;
                var10000 = (int)(-6080665438305064113L ^ var1 ^ -4940304642765948181L);

                try {
                    var3--;
                    if ((-1319158577389873867L ^ var1 | 1L) == 0L) {
                        throw new NoSuchElementException();
                    }

                    var2 = (int)(-1404770508 * -553488809 + 756826793 ^ var1 ^ -2778734280750745071L ^ -2778734280750745071L);
                } catch (NoSuchElementException var7) {
                    var2 = Integer.reverse(Integer.reverse(-1404770508 * -553488809 + 756826793 ^ var1));
                }

                var3 += 5;
            } else if (var3 != -1077303441) {
                if (var3 != 1698058031) {
                    if (var3 != -938155051) {
                        if (var3 != -1404770508) {
                            int var37 = Integer.rotateLeft(-614245976 ^ var1, 14) + -1788511597;
                            if (var3 != 1801652301) {
                                if (var3 != -1285468088) {
                                    if (var3 == -536116323) {
                                        var37 = Integer.rotateLeft(-707872864 ^ var1, 13) + -395977829;
                                        return;
                                    }

                                    var37 = (Integer.rotateRight(-375169966 ^ var1, 16) + 1327877417) * -375169965;
                                    if (var3 != -1207677377) {
                                        if (var3 != -149363683) {
                                            if (var3 != -310873286) {
                                                if (var3 != -426099971) {
                                                    if (var3 != 1383108835) {
                                                        if (var3 != 1973006829) {
                                                            var37 = Integer.rotateLeft(-2014339808 ^ var1, 3) + 2053219867;
                                                            var37 = Integer.rotateRight(202449571 ^ var1, 4) + 2054213880;
                                                            var2 = -1404770508 * -553488809 + 756826793 ^ var1 ^ -1277737220 ^ -1277737220;
                                                        } else {
                                                            var37 = (Integer.rotateLeft(-14178663 ^ var1, 18) + -366294078) * -14178663;
                                                            var37 = (int)(4437462508979415887L ^ var1 ^ -1425245133603219717L);
                                                            var2 = (int)(
                                                                -1404770508 * -553488809 + 756826793 ^ var1 ^ 4103363188086033258L ^ 4103363188086033258L
                                                            );
                                                            var3 -= 2;
                                                        }
                                                    } else {
                                                        var37 = Integer.rotateRight(159579882 ^ var1, 4) + 725253521;
                                                        var2 = (679937224 * -553488809 + 756826793 ^ var1) + 1872519299 - 1872519299;
                                                        var37 = Integer.rotateRight(1956015215 ^ var1, 17) - 580173996;
                                                        var2 = (-1404770508 * -553488809 + 756826793 ^ var1) + -353374911 - -353374911;
                                                        var37 = Integer.rotateLeft(818620965 ^ var1, 9) - -319309386;
                                                        var37 = (int)(-974602605066654897L ^ var1 ^ -774474987448284894L);
                                                        var3 += 3;
                                                    }
                                                } else {
                                                    var37 = Integer.rotateLeft(-1374071316 ^ var1, 8) - 426706639;
                                                    var2 = (-2032270814 * -553488809 + 756826793 ^ var1) + -1792274080 - -1792274080;
                                                    var37 = (Integer.rotateRight(1973323603 ^ var1, 17) + 1116734024) * 1973323603;
                                                    var37 = (int)(445146676693406837L ^ var1 ^ 605257171546775947L);
                                                    var2 = Integer.reverse(Integer.reverse(-1980104010 * -553488809 + 756826793 ^ var1));
                                                    var37 = (int)(-8359324306863859968L ^ var1 ^ -8008822229772617174L);
                                                    var2 = Integer.reverse(Integer.reverse(-1404770508 * -553488809 + 756826793 ^ var1));
                                                    var3++;
                                                }
                                            } else {
                                                var37 = (Integer.rotateLeft(-1651535312 ^ var1, 6) + 415257355) * -1651535311;
                                                var2 = (int)(-1318608723 * -553488809 + 756826793 ^ var1 ^ -5383316030520373973L ^ -5383316030520373973L);
                                                var37 = Integer.rotateRight(1373076079 ^ var1, 13) - -311070036;

                                                try {
                                                    var3 += 5;
                                                    var2 = -1404770508 * -553488809 + 756826793 ^ var1 ^ 1450432912 ^ 1450432912;
                                                } catch (NoSuchElementException var5) {
                                                    var2 = -1404770508 * -553488809 + 756826793 ^ var1 ^ -1657878561 ^ -1657878561;
                                                }

                                                var3 -= 5;
                                            }
                                        } else {
                                            var37 = (Integer.rotateLeft(-1170507660 ^ var1, 10) - -1852754617) * -1170507659;

                                            try {
                                                if ((2219862498205356785L ^ var1 | 1L) == 0L) {
                                                    throw new NoSuchElementException();
                                                }

                                                var2 = (-1404770508 * -553488809 + 756826793 ^ var1) + 153700962 - 153700962;
                                            } catch (NoSuchElementException var6) {
                                                var2 = (int)(-1404770508 * -553488809 + 756826793 ^ var1 ^ 8173116946354872689L ^ 8173116946354872689L);
                                            }

                                            var3 -= 4;
                                        }
                                    } else {
                                        var37 = Integer.rotateRight(-1909390898 ^ var1, 4) - 1011668781;
                                        var2 = (1103877821 * -553488809 + 756826793 ^ var1) + 623663194 - 623663194;
                                        var37 = (Integer.rotateRight(-1856203105 ^ var1, 5) - -1634476932) * -1856203105;
                                        var2 = -1404770508 * -553488809 + 756826793 ^ var1;
                                        var3 -= 3;
                                    }
                                } else {
                                    var37 = Integer.rotateLeft(987977568 ^ var1, 10) + 635778011;

                                    try {
                                        var3 += 2;
                                        if ((-8248404496618707113L ^ var1 | 1L) == 0L) {
                                            throw new IllegalArgumentException();
                                        }

                                        var2 = Integer.reverse(Integer.reverse(-1404770508 * -553488809 + 756826793 ^ var1));
                                    } catch (IllegalArgumentException var4) {
                                        var2 = -1404770508 * -553488809 + 756826793 ^ var1 ^ -939550923 ^ -939550923;
                                    }

                                    var3 -= 4;
                                }
                            } else {
                                var37 = Integer.rotateRight(317809486 ^ var1, 5) - 1335403949;
                                id_7584(class_2561.method_30163(Cls_681.id_1398("commands.friends.empty")));

                                try {
                                    var3 -= 5;
                                    if ((4124848482198814481L ^ var1 | 1L) == 0L) {
                                        throw new UnsupportedOperationException();
                                    }

                                    var2 = -536116323 * -553488809 + 756826793 ^ var1;
                                } catch (UnsupportedOperationException var8) {
                                    var2 = -536116323 * -553488809 + 756826793 ^ var1 ^ 1355859458 ^ 1355859458;
                                }

                                var3 += 4;
                            }
                        } else {
                            int var59 = Integer.rotateLeft(1607280040 ^ var1, 14) + -1640681837;
                            if (!this.id_6667.isEmpty()) {
                                var2 = 1698058031 * -553488809 + 756826793 ^ var1 ^ 1534059532 ^ 1534059532;
                                var3 -= 3;
                            } else {
                                var2 = 1801652301 * -553488809 + 756826793 ^ var1 ^ -1412923435 ^ -1412923435;
                                var59 = Integer.rotateRight(-541767322 ^ var1, 14) - 458326677;
                                var3 -= 4;
                            }
                        }
                    } else {
                        int var61 = Integer.rotateLeft(-147211743 ^ var1, 17) + -195352262;
                        var61 = (int)(3858199616932866895L ^ var1 ^ -3078066196848195897L);
                        var2 = (int)(-979866383 * -553488809 + 756826793 ^ var1 ^ 2736710749342191849L ^ 2736710749342191849L);
                        var61 = Integer.rotateLeft(846578477 ^ var1, 9) - 547373486;
                        var61 = (int)(-1096788068086256817L ^ var1 ^ 2832908314075483231L);
                        var2 = (int)(-1404770508 * -553488809 + 756826793 ^ var1 ^ 7631971475215686753L ^ 7631971475215686753L);
                    }
                } else {
                    int var65 = (Integer.rotateRight(-1850816554 ^ var1, 5) - -1467493851) * -1850816553;
                    this.id_6667.clear();
                    id_11148().Cls_534();
                    id_11149(id_11150(Cls_681.id_1398("commands.friends.cleared")));
                    var65 = (int)(5380910786887903316L ^ var1 ^ 6251882184950364296L);
                    var2 = 486106543 * -553488809 + 756826793 ^ var1;
                    var65 = (int)(-7708773094754379255L ^ var1 ^ 2458383294513055704L);
                    var2 = (-536116323 * -553488809 + 756826793 ^ var1) + -1010971822 - -1010971822;
                    var3 -= 4;
                }
            } else {
                int var68 = (Integer.rotateLeft(-1617307856 ^ var1, 6) + 1476308491) * -1617307855;
                var2 = -1688505599 * -553488809 + 756826793 ^ var1;
                var68 = Integer.rotateLeft(-907373204 ^ var1, 12) - 2009446223;
                var68 = (int)(2773490864325670872L ^ var1 ^ 3102693632777904427L);
                var2 = 94424427 * -553488809 + 756826793 ^ var1 ^ 291472124 ^ 291472124;
                var68 = (int)(3314931386595450865L ^ var1 ^ -261176811939565101L);
                var2 = Integer.reverse(Integer.reverse(-1404770508 * -553488809 + 756826793 ^ var1));
                var3 -= 5;
            }
        }
    }

    public List<String> id_1107() {
        int var1 = -2107236463;
        var1 = Integer.rotateLeft(var1 * -2076308631, 4) ^ 890493534;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 23);
        int var2 = var1 ^ -312385478;
        if ((var2 ^ var1) != -312385478) {
            int var10000 = (1862762411 ^ var1) - 1353993220;
        }

        return Collections.unmodifiableList(this.id_6667);
    }

    public boolean id_0177(String var1) {
        int var2 = Cls_711.id_5330(917344546);
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 17);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 69745000;
        if ((var3 ^ var2) != 69745000) {
            int var10000 = Integer.rotateRight(847620170 ^ var2, 9) + 579665969;
        }

        return this.id_6667.contains(var1);
    }

    private static String id_11139(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -1866882658;
            var6 = Integer.rotateLeft(var6 * -14604307, 23) ^ 867859181;
            var6 = var3 ^ var6;
            int var7 = var6 ^ 1731239776;
            if ((var7 ^ var6) != 1731239776) {
                int var10000 = (-142000386 ^ var6) - -631457732;
            }

            if ((149 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1422312831 ^ var2 ^ var5 * -1860338825 ^ id_6799, 5) ^ id_9162);
        }

        return new String(var4);
    }

    private static String id_11142(class_320 var0) {
        int var1 = 781731095;
        var1 = Integer.rotateLeft(var1 * -1124375681, 26) ^ -1079382135;
        int var2 = var1 ^ 1329721721;
        if ((var2 ^ var1) != 1329721721) {
            int var10000 = (1641657454 ^ var1) + 461032070;
        }

        return var0.method_1676();
    }

    private static void id_11149(class_2561 var0) {
        int var1 = -2093506365;
        var1 = Integer.rotateLeft(var1 * 616070573, 5) ^ -1824862803;
        int var2 = var1 ^ 567284027;
        if ((var2 ^ var1) != 567284027) {
            int var10000 = (-1561873928 ^ var1) - 1461466840;
        }

        id_0847.id_0848(var0);
    }

    private static void id_11143(Cls_277 var0, String var1) {
        int var2 = 92878599;
        var2 = Integer.rotateLeft(var2 * 837202747, 8) ^ -81079328;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 14);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 2069251151;
        if ((var3 ^ var2) != 2069251151) {
            int var10000 = (2128573256 ^ var2) - 414015767;
        }

        var0.id_3367(var1);
    }

    private static void id_7584(class_2561 var0) {
        int var1 = -814236731;
        var1 = Integer.rotateLeft(var1 * 988405555, 18) ^ 1646967486;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 18);
        int var2 = var1 ^ -2074207113;
        if ((var2 ^ var1) != -2074207113) {
            int var10000 = (1261021106 ^ var1) + -1227207158;
        }

        id_0847.id_0850(var0);
    }

    private static int id_11144(int var0, int var1) {
        int var2 = 1716389063;
        var2 = Integer.rotateLeft(var2 * 1176741499, 6) ^ -467124101;
        var2 = Integer.rotateLeft(var0 ^ var2, 17);
        int var3 = var2 ^ 800323629;
        if ((var3 ^ var2) != 800323629) {
            int var10000 = (1241382122 ^ var2) + -1904009686;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static int id_11138(int var0) {
        int var1 = 1998157100;
        var1 = Integer.rotateLeft(var1 * 412062051, 23) ^ -1355347412;
        int var2 = var1 ^ 1913541355;
        if ((var2 ^ var1) != 1913541355) {
            int var10000 = (85403591 ^ var1) + 318394138;
        }

        return Integer.reverse(var0);
    }

    private static int id_11147(int var0, int var1) {
        int var2 = 1417767800;
        var2 = Integer.rotateLeft(var2 * -981292943, 8) ^ 1887495173;
        var2 = var0 ^ var2;
        var2 = Integer.rotateRight(var1 ^ var2, 15);
        int var3 = var2 ^ 1648391464;
        if ((var3 ^ var2) != 1648391464) {
            int var10000 = (918625872 ^ var2) + 474462340;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static int id_11141(int var0) {
        int var1 = Cls_711.id_5330(-273995761);
        var1 = var0 ^ var1;
        int var2 = var1 ^ -1225386543;
        if ((var2 ^ var1) != -1225386543) {
            int var10000 = (Integer.rotateRight(1499282910 ^ var1, 14) - -693625571) * 1499282911;
        }

        return Integer.reverse(var0);
    }

    private static void id_11135(Cls_277 var0) {
        int var1 = 874707834;
        var1 = Integer.rotateLeft(var1 * -537626727, 23) ^ -188368037;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1506953515;
        if ((var2 ^ var1) != -1506953515) {
            int var10000 = (-1844490833 ^ var1) - 2048588724;
        }

        var0.id_5901();
    }

    private static String id_11137(String var0, int var1, int var2, int var3) {
        int var4 = -1710478678;
        var4 = Integer.rotateLeft(var4 * -2071011081, 28) ^ -383622739;
        var4 = Integer.rotateRight(var2 ^ var4, 11);
        int var5 = var4 ^ -1392391599;
        if ((var5 ^ var4) != -1392391599) {
            int var10000 = (923656443 ^ var4) + -1665318938;
        }

        return id_11139(var0, var1, var2, var3);
    }

    private static void id_11145(class_2561 var0) {
        int var1 = Cls_711.id_5330(1658625772);
        int var2 = var1 ^ 573808621;
        if ((var2 ^ var1) != 573808621) {
            int var10000 = Integer.rotateLeft(1089405185 ^ var1, 11) + -514933158;
            var10000 = (int)(-9052887003043665073L ^ var1 ^ -6698960297254147734L);
        }

        id_0847.id_0848(var0);
    }

    private static boolean id_4159(Cls_277 var0, String var1) {
        int var2 = 375662117;
        var2 = Integer.rotateLeft(var2 * 769856223, 10) ^ -1327623969;
        int var3 = var2 ^ -702249789;
        if ((var3 ^ var2) != -702249789) {
            int var10000 = (-1069505818 ^ var2) - 2030506725;
        }

        return var0.id_5898(var1);
    }

    private static class_2561 id_11150(String var0) {
        int var1 = 132010046;
        var1 = Integer.rotateLeft(var1 * 684815717, 9) ^ -59254413;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1028795518;
        if ((var2 ^ var1) != -1028795518) {
            int var10000 = (-982285380 ^ var1) + 1760409343;
        }

        return class_2561.method_30163(var0);
    }

    private static class_2561 id_0158(String var0) {
        int var1 = 464242678;
        var1 = Integer.rotateLeft(var1 * 841452537, 7) ^ 786303293;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 8);
        int var2 = var1 ^ 1329897249;
        if ((var2 ^ var1) != 1329897249) {
            int var10000 = (1424971991 ^ var1) + 784419648;
        }

        return class_2561.method_30163(var0);
    }

    private static String id_3353(String var0, String var1) {
        int var2 = -1288927352;
        var2 = Integer.rotateLeft(var2 * -412064005, 27) ^ -1703792565;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 842740123;
        if ((var3 ^ var2) != 842740123) {
            int var10000 = (-2129152493 ^ var2) + -1428010111;
        }

        return var0.concat(var1);
    }

    private static String[] id_11136(String var0) {
        int var1 = 1333846461;
        var1 = Integer.rotateLeft(var1 * -299385099, 21) ^ 578066689;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -464739126;
        if ((var2 ^ var1) != -464739126) {
            int var10000 = (-1412676233 ^ var1) + -2000868830;
        }

        return var0.split("\u0001\u0013", -1);
    }

    private static String[] xuasee0w4j(String var0) {
        return var0.split("\u0001\u001e", -1);
    }

    private static Cls_277 id_4812() {
        int var0 = -754874595;
        var0 = Integer.rotateLeft(var0 * -785345397, 27) ^ 693611377;
        int var1 = var0 ^ -1032306628;
        if ((var1 ^ var0) != -1032306628) {
            int var10000 = (293193505 ^ var0) + -1469747749;
        }

        return Cls_277.id_0149();
    }

    private static String id_11151(String var0, int var1, int var2, int var3) {
        int var4 = -647947304;
        var4 = Integer.rotateLeft(var4 * -1594195343, 5) ^ 547508854;
        var4 = var1 ^ var4;
        var4 = Integer.rotateRight(var3 ^ var4, 18);
        int var5 = var4 ^ 1470590606;
        if ((var5 ^ var4) != 1470590606) {
            int var10000 = (-1899596458 ^ var4) + -742635830;
        }

        return id_11139(var0, var1, var2, var3);
    }

    private static int id_2332(int var0, int var1) {
        int var2 = 33154253;
        var2 = Integer.rotateLeft(var2 * 175512883, 12) ^ 578818465;
        var2 = var0 ^ var2;
        var2 = var1 ^ var2;
        int var3 = var2 ^ 1776495795;
        if ((var3 ^ var2) != 1776495795) {
            int var10000 = (1746585726 ^ var2) + 417379710;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static Cls_277 id_11148() {
        int var0 = Cls_711.id_5330(1872774735);
        int var1 = var0 ^ -1437254508;
        if ((var1 ^ var0) != -1437254508) {
            int var10000 = (Integer.rotateRight(-973767973 ^ var0, 11) + -48791616) * -973767973;
        }

        return Cls_277.id_0149();
    }

    private static void id_11134() {
        int var0 = -1051206438;
        var0 = Integer.rotateLeft(var0 * 798931767, 11) ^ 1835565913;
        int var1 = var0 ^ 1317654194;
        if ((var1 ^ var0) != 1317654194) {
            int var10000 = (-1881271704 ^ var0) + -2082677978;
        }

        us.m0vy.moondlc.m0vyguard.Cls_834.id_0022();
    }
}
