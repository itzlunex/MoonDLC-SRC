package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_3966;
import net.minecraft.class_4587;

@ModuleInfo(name = "CrossHair", category = ModuleCategory.Cls_213, desc = "Custom crosshair with dynamic hit animation")
public class CrossHairModule extends ModuleBase {
    private final Cls_366 id_1247 = new Cls_366(this, "Size on hit")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(-724588793) ^ -1589251285))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(1580478939 ^ 519320027));
    private final Cls_366 id_1248 = new Cls_366(this, "Affinity").id_0154(0.0F).id_0155(Float.intBitsToFloat(659542417 + 424685167)).id_0156(1.0F).id_0157(2.0F);
    private final Cls_366 id_1249 = new Cls_366(this, "Line height")
        .id_0154(2.0F)
        .id_0155(Float.intBitsToFloat(495552118 - -597064074))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(-708580287 + 1794905023));
    private final Cls_366 id_1250 = new Cls_366(this, "Line thickness").id_0154(2.0F).id_0155(Float.intBitsToFloat(-1564387076 + -1648449788)).id_0156(1.0F).id_0157(2.0F);
    private float id_1251 = 0.0F;
    private final Cls_255<Cls_021> id_1252 = this::Cls_031;
    private static final int id_1253 = 879144707;
    private static final int id_1254 = 1089356322;
    private static final int id_1255 = -1243664546;
    private static final int id_1256 = -1692771703;
    private static final int qn9bo3rk7757 = -1524727798;
    private static final int e5tmm9vlbxt4 = 586022701;



    private void id_1257(class_4587 var1, float var2) {
        if (!mc.field_1690.field_1842) {
            this.id_1251 = this.id_1258(2.0F, this.id_1251, mc.field_1765 instanceof class_3966 ? 5.0F : 1.0F);
            Color var3 = Color.WHITE;
            int var4 = this.id_1259(var3.getRGB(), this.id_1251);
            int var5 = Color.BLACK.getRGB();
            float var6 = mc.method_22683().method_4486() / 2.0F;
            float var7 = mc.method_22683().method_4502() / 2.0F;
            float var8 = mc.field_1724 != null ? this.id_1247.id_0175() - this.id_1247.id_0175() * mc.field_1724.method_7261(var2) : 0.0F;
            float var9 = this.id_1249.id_0175();
            float var10 = this.id_1250.id_0175();
            float var11 = var10 / 2.0F;
            float var12 = this.id_1248.id_0175() + var8;
            this.id_1260(var1, var6, var7, var9, var10, 1.0F, var12, var11, Cls_349.id_1261(var5));
            this.id_1260(var1, var6, var7, var9, var10, 0.0F, var12, var11, Cls_349.id_1261(var4));
        }
    }

    private static CallSite l8e2y1sn252(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ qn9bo3rk7757 ^ var1.hashCode() ^ var5 + e5tmm9vlbxt4 ^ var8 * 1442697821 ^ qn9bo3rk7757, 14)
                        ^ e5tmm9vlbxt4
                );
            }

            String[] var9 = ykbwyd8tu86tv(new String(var7));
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

    private static String[] ykbwyd8tu86tv(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite id_1262(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -205202470;
            var15 = Integer.rotateLeft(var15 * 1430387151, 22) ^ -274639772;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -641983006;
            if ((var16 ^ var15) != -641983006) {
                int var10000 = (712558136 ^ var15) - 500174781;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_1255 ^ var1.hashCode()) + var5 + id_1256 + var8 ^ id_1255, 22) + id_1256);
            }

            String[] var9 = id_1263(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private void Cls_031(Cls_021 var1) {
        try {
            int var2 = -1658819091;
            var2 = Integer.rotateLeft(var2 * 980357447, 17) ^ 1419866874;
            int var3 = var2 ^ 274858989;
            if ((var3 ^ var2) != 274858989) {
                int var10000 = (-1925026304 ^ var2) - 739229044;
            }

            if ((510 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_1257(var1.id_0821().method_51448(), var1.Cls_077());
    }

    private int id_1259(int var1, float var2) {
        int var7 = id_0519.id_1264(-647723861);
        var7 = System.identityHashCode(this) ^ var7;
        var7 = Integer.rotateLeft(var1 ^ var7, 24);
        int var8 = var7 ^ 420013085;
        if ((var8 ^ var7) != 420013085) {
            int var10000 = (Integer.rotateRight(-1066639178 ^ var7, 11) - 1367168325) * -1066639177;
        }

        Color var3 = new Color(var1);
        int var4 = Math.min(-251013279 + 251013534, id_1265(0, (int)(var3.getRed() * var2)));
        int var5 = id_1266(Integer.reverse(2137297158) ^ 1619600897, id_1267(0, (int)(var3.getGreen() / var2)));
        int var6 = Math.min(Integer.reverse(-1017055722) ^ 1752106556, Math.max(0, (int)(var3.getBlue() / var2)));
        return new Color(var4, var5, var6, var3.getAlpha()).getRGB();
    }

    private void id_1260(class_4587 var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, Cls_349 var9) {
        Cls_097.id_1268(var1, var2 - var8 - var6 / 2.0F, var3 - var4 - var7 - var6 / 2.0F, var5 + var6, var4 + var6, var9);
        Cls_097.id_1268(var1, var2 - var8 - var6 / 2.0F, var3 + var7 - var6 / 2.0F, var5 + var6, var4 + var6, var9);
        Cls_097.id_1268(var1, var2 - var4 - var7 - var6 / 2.0F, var3 - var8 - var6 / 2.0F, var4 + var6, var5 + var6, var9);
        Cls_097.id_1268(var1, var2 + var7 - var6 / 2.0F, var3 - var8 - var6 / 2.0F, var4 + var6, var5 + var6, var9);
    }

    private float id_1258(float var1, float var2, float var3) {
        float var4 = 0.0F;
        float var5 = 0.0F;
        int var8 = 0;
        int var6 = 1013423252;
        var6 = Integer.rotateLeft(var6 * 1656099371, 26) ^ 1761758905;
        var6 = System.identityHashCode(this) ^ var6;
        var6 = Float.floatToIntBits(var2) ^ var6;
        int var7 = Integer.reverse(var6 ^ 604987467 ^ 179724670);

        while (true) {
            var8 = Integer.reverse(var7) ^ var6 ^ 179724670;
            switch (var8 & 7) {
                case 0:
                    if (var8 == 537496032) {
                        int var79 = (Integer.rotateLeft(-913492840 ^ var6, 12) + 1819737507) * -913492839;
                        var7 = Integer.reverse(Integer.reverse(Integer.reverse(var6 ^ 12278733 ^ 179724670)));
                        var79 = (Integer.rotateRight(749579602 ^ var6, 8) + 1835375657) * 749579603;
                        var7 = (int)(Integer.reverse(var6 ^ 1917541703 ^ 179724670) ^ -8682288157303852627L ^ -8682288157303852627L);
                        var79 = (Integer.rotateLeft(1191023132 ^ var6, 11) - -1659744097) * 1191023133;
                        var7 = Integer.reverse(var6 ^ 604987467 ^ 179724670) ^ 1600301077 ^ 1600301077;
                        var8 += 2;
                        continue;
                    }

                    if (var8 == -63933184) {
                        int var77 = (Integer.rotateRight(1996145367 ^ var6, 17) - 1824208708) * 1996145367;
                        var7 = Integer.reverse(Integer.reverse(Integer.reverse(var6 ^ 693351545 ^ 179724670)));
                        var77 = (Integer.rotateLeft(307890996 ^ var6, 5) - 1027930759) * 307890997;

                        try {
                            var8 += 2;
                            if ((2861345960082311025L ^ var6 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var7 = Integer.reverse(var6 ^ 604987467 ^ 179724670) ^ 1929750530 ^ 1929750530;
                        } catch (ArithmeticException var14) {
                            var7 = Integer.reverse(var6 ^ 604987467 ^ 179724670) ^ 351850706 ^ 351850706;
                        }
                        continue;
                    }

                    int var73 = Integer.rotateRight(-1601730233 ^ var6, 7) - 1959214804;
                    if (var8 == 37587208) {
                        var73 = Integer.rotateLeft(736928677 ^ var6, 8) - 1443196982;
                        var73 = (int)(-1630851067907085489L ^ var6 ^ -1855338898017190035L);

                        try {
                            if ((-3907259887249631123L ^ var6 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var7 = Integer.reverse(var6 ^ 604987467 ^ 179724670) ^ 1147808310 ^ 1147808310;
                        } catch (IllegalArgumentException var13) {
                            var7 = Integer.reverse(var6 ^ 604987467 ^ 179724670) + 1325100002 - 1325100002;
                        }

                        var8 -= 5;
                        continue;
                    }
                    break;
                case 2:
                    if (var8 == -1351508038) {
                        int var71 = (Integer.rotateRight(-830658054 ^ var6, 12) + 92648577) * -830658053;
                        var7 = (int)(Integer.reverse(var6 ^ -634193290 ^ 179724670) ^ 1814562443011371413L ^ 1814562443011371413L);
                        var71 = Integer.rotateLeft(-1812332600 ^ var6, 5) + -274491277;

                        try {
                            var7 = Integer.reverse(Integer.reverse(Integer.reverse(var6 ^ 604987467 ^ 179724670)));
                        } catch (UnsupportedOperationException var9) {
                            var7 = Integer.reverse(var6 ^ 604987467 ^ 179724670);
                        }

                        var8 -= 2;
                        continue;
                    }

                    if (var8 == 1667517762) {
                        int var68 = (Integer.rotateLeft(1565785489 ^ var6, 14) + 1367954378) * 1565785489;
                        var68 = (int)(-6926162753051366577L ^ var6 ^ 6496586610941399571L);
                        var7 = Integer.reverse(var6 ^ -1834595011 ^ 179724670) ^ -361676068 ^ -361676068;
                        var68 = Integer.rotateLeft(-1964481696 ^ var6, 4) + -696145957;
                        var7 = (int)(Integer.reverse(var6 ^ 604987467 ^ 179724670) ^ -7061950081018784973L ^ -7061950081018784973L);
                        var8 += 5;
                        continue;
                    }

                    if (var8 == 712022506) {
                        int var67 = (Integer.rotateRight(1696154266 ^ var6, 15) + 1114419169) * 1696154267;
                        var5 = var2 + var4 * (var1 * Float.intBitsToFloat(-2030011849 ^ -1160988934));

                        try {
                            var8 += 3;
                            if ((-4099203103179384961L ^ var6 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var7 = Integer.reverse(var6 ^ -140528545 ^ 179724670) + -1411178115 - -1411178115;
                        } catch (UnsupportedOperationException var16) {
                            var7 = Integer.reverse(var6 ^ -140528545 ^ 179724670) + 1951875609 - 1951875609;
                        }
                        continue;
                    }
                    break;
                case 3:
                    if (var8 == -155112237) {
                        int var63 = (Integer.rotateRight(-532189602 ^ var6, 15) - 755235997) * -532189601;
                        var7 = Integer.reverse(var6 ^ -877371762 ^ 179724670) + -1914979996 - -1914979996;
                        var63 = Integer.rotateLeft(857836585 ^ var6, 9) + 896374834;
                        var63 = (int)(-1039449619029497009L ^ var6 ^ -5091175230282903817L);
                        var7 = Integer.reverse(var6 ^ 830324856 ^ 179724670);
                        var63 = (Integer.rotateLeft(-1942261988 ^ var6, 4) - -7335009) * -1942261987;
                        var7 = Integer.reverse(var6 ^ 604987467 ^ 179724670) + 582505321 - 582505321;
                        var8--;
                        continue;
                    }

                    if (var8 == 604987467) {
                        int var61 = Integer.rotateLeft(2116969156 ^ var6, 18) - 1274778871;
                        var4 = var3 - var2;
                        if (Math.abs(var4) < Float.intBitsToFloat(-321370434 ^ -778794381)) {
                            var7 = Integer.reverse(Integer.reverse(Integer.reverse(var6 ^ -850725398 ^ 179724670)));
                            var61 = (Integer.rotateRight(-685768993 ^ var6, 13) - 289242172) * -685768993;
                            var7 = Integer.reverse(var6 ^ 1519333787 ^ 179724670) ^ 1584935122 ^ 1584935122;
                            var8--;
                        } else {
                            try {
                                var8 += 2;
                                if ((-2808009900468880739L ^ var6 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var7 = Integer.reverse(var6 ^ 712022506 ^ 179724670) ^ -1112321687 ^ -1112321687;
                            } catch (UnsupportedOperationException var15) {
                                var7 = Integer.reverse(Integer.reverse(Integer.reverse(var6 ^ 712022506 ^ 179724670)));
                            }

                            var8 += 4;
                        }
                        continue;
                    }

                    if (var8 == 1519333787) {
                        int var60 = (Integer.rotateRight(1620773883 ^ var6, 15) + -1222372704) * 1620773883;
                        var5 = var3;

                        try {
                            var8 += 5;
                            if ((6315742817943495433L ^ var6 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var7 = Integer.reverse(var6 ^ -140528545 ^ 179724670) ^ 940148988 ^ 940148988;
                        } catch (IllegalStateException var17) {
                            var7 = Integer.reverse(var6 ^ -140528545 ^ 179724670) + -946521338 - -946521338;
                        }

                        var8--;
                        continue;
                    }
                    break;
                case 6:
                    if (var8 == -1062196202) {
                        int var59 = (Integer.rotateRight(1318431159 ^ var6, 12) - -2005062556) * 1318431159;

                        try {
                            if ((-7691685908897811139L ^ var6 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var7 = Integer.reverse(var6 ^ 604987467 ^ 179724670);
                        } catch (IllegalStateException var12) {
                            var7 = Integer.reverse(var6 ^ 604987467 ^ 179724670);
                        }

                        var8++;
                        continue;
                    }

                    if (var8 == 1521422582) {
                        int var54 = (Integer.rotateRight(1250396247 ^ var6, 12) - 180822468) * 1250396247;
                        var7 = Integer.reverse(Integer.reverse(Integer.reverse(var6 ^ 1301580285 ^ 179724670)));
                        var54 = (Integer.rotateLeft(862435197 ^ var6, 9) - 1038931806) * 862435197;
                        var54 = (int)(-1020881977192682673L ^ var6 ^ -3463123964988469637L);
                        var54 = (int)(8101547615481348162L ^ var6 ^ 590820273157262605L);
                        var7 = Integer.reverse(var6 ^ 1391148088 ^ 179724670) + -213327769 - -213327769;
                        var54 = (int)(-4865651731422857913L ^ var6 ^ -8466790120468982494L);
                        var7 = (int)(Integer.reverse(var6 ^ 604987467 ^ 179724670) ^ 7465288928058030289L ^ 7465288928058030289L);
                        var8 -= 2;
                        continue;
                    }

                    int var50 = Integer.rotateLeft(-105123539 ^ var6, 18) - 1109382062;
                    var50 = (int)(4254035846020524879L ^ var6 ^ 4850520947137567683L);
                    if (var8 == -241812538) {
                        var50 = (Integer.rotateLeft(1201265176 ^ var6, 11) + -1342240733) * 1201265177;
                        var7 = Integer.reverse(var6 ^ 1203961738 ^ 179724670) + -1710556536 - -1710556536;
                        var50 = Integer.rotateLeft(124504140 ^ var6, 3) - -362094481;

                        try {
                            var8 += 3;
                            if ((4447083942938421095L ^ var6 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var7 = Integer.reverse(var6 ^ 604987467 ^ 179724670) ^ -1243294869 ^ -1243294869;
                        } catch (ArithmeticException var11) {
                            var7 = Integer.reverse(var6 ^ 604987467 ^ 179724670) + -1420358338 - -1420358338;
                        }

                        var8 -= 4;
                        continue;
                    }
                    break;
                case 7:
                    if (var8 == -140528545) {
                        return var5;
                    }

                    if (var8 == -1220963161) {
                        int var49 = Integer.rotateLeft(-2059865848 ^ var6, 3) + 641912627;

                        try {
                            var8++;
                            if ((-8270124833082842387L ^ var6 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var7 = Integer.reverse(Integer.reverse(Integer.reverse(var6 ^ 604987467 ^ 179724670)));
                        } catch (NoSuchElementException var10) {
                            var7 = Integer.reverse(Integer.reverse(Integer.reverse(var6 ^ 604987467 ^ 179724670)));
                        }

                        var8++;
                        continue;
                    }

                    if (var8 == 665395527) {
                        int var10000 = (Integer.rotateLeft(-800933155 ^ var6, 13) - 1014120446) * -800933155;
                        var10000 = (int)(1364613640066755407L ^ var6 ^ -3120850393308231631L);
                        var7 = (int)(Integer.reverse(var6 ^ 604987467 ^ 179724670) ^ 5187348262207859781L ^ 5187348262207859781L);
                        var10000 = Integer.rotateRight(-1470119413 ^ var6, 8) + 1744182928;
                        continue;
                    }
            }

            int var74 = (Integer.rotateRight(-1729449990 ^ var6, 6) + -2000097663) * -1729449989;
            var7 = (int)(Integer.reverse(var6 ^ 604987467 ^ 179724670) ^ -6549519930436983275L ^ -6549519930436983275L);
        }
    }

    private static String id_1269(String var0, int var1, int var2, int var3) {
        int var6 = 1317846986;
        var6 = Integer.rotateLeft(var6 * -163516545, 17) ^ -1075119309;
        var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 18);
        var6 = var3 ^ var6;
        int var7 = var6 ^ 1898825514;
        if ((var7 ^ var6) != 1898825514) {
            int var10000 = (1067546848 ^ var6) - -1225681543;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -841399198) + var5 ^ id_1253, 25) ^ var2 + id_1254);
        }

        return new String(var4);
    }

    private static String[] id_1263(String var0) {
        int var5 = -900286380;
        var5 = Integer.rotateLeft(var5 * 541863465, 9) ^ 210676024;
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 20);
        int var6 = var5 ^ -505884963;
        if ((var6 ^ var5) != -505884963) {
            int var10000 = (730756745 ^ var5) + 1441660105;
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

    private static int id_1265(int var0, int var1) {
        int var2 = 1505730160;
        var2 = Integer.rotateLeft(var2 * -835161259, 14) ^ -913348091;
        var2 = Integer.rotateRight(var0 ^ var2, 15);
        var2 = Integer.rotateLeft(var1 ^ var2, 24);
        int var3 = var2 ^ 1078412856;
        if ((var3 ^ var2) != 1078412856) {
            int var10000 = (435738696 ^ var2) - 1613805300;
        }

        return Math.max(var0, var1);
    }

    private static int id_1267(int var0, int var1) {
        int var2 = 91809453;
        var2 = Integer.rotateLeft(var2 * 1394075993, 4) ^ -844020738;
        int var3 = var2 ^ -1387481400;
        if ((var3 ^ var2) != -1387481400) {
            int var10000 = (-1472966555 ^ var2) - -964284766;
        }

        return Math.max(var0, var1);
    }

    private static int id_1266(int var0, int var1) {
        int var2 = 1577278598;
        var2 = Integer.rotateLeft(var2 * 1893754619, 25) ^ 100395407;
        var2 = Integer.rotateLeft(var1 ^ var2, 7);
        int var3 = var2 ^ -3200665;
        if ((var3 ^ var2) != -3200665) {
            int var10000 = (-1580435999 ^ var2) - -2076385240;
        }

        return Math.min(var0, var1);
    }
}
