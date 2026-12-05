package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;

@ModuleInfo(name = "Timer", category = ModuleCategory.id_2773, desc = "Changes the game tick speed")
public class TimerModule extends ModuleBase {
    private final Cls_366 id_6809 = new Cls_366(this, "Multiplier")
        .id_0154(Float.intBitsToFloat(-524149224 ^ -586231083))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-722830617 ^ -722797657, 15)))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-660509675 ^ -1094155661, 13)))
        .id_0157(2.0F);
    private final Cls_255<Cls_024> id_9411 = this::id_9412;
    private static final int TotemAnimationModule = 1812005206;
    private static final int id_9413 = -1207742340;
    private static final int id_9414 = -104780769;
    private static final int id_5055 = 285806468;
    private static final int avmiinptf = -1842509814;
    private static final int if1rye56 = 279664054;



    @Override
    public void nc() {
        int var1 = 1887221671;
        var1 = Integer.rotateLeft(var1 * 114044447, 20) ^ 1453757226;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 27);
        int var2 = var1 ^ 298603336;
        if ((var2 ^ var1) != 298603336) {
            int var10000 = (1638982895 ^ var1) - 1066534669;
        }

        Cls_557.id_8787();
    }

    private void id_9412(Cls_024 var1) {
        int var4 = 0;
        int var2 = 79387099;
        var2 = Integer.rotateLeft(var2 * -2097550323, 10) ^ 984598001;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 22);
        int var3 = var2 - -1618791683 ^ 1672042374 ^ 1672042374;

        while (true) {
            var4 = var2 - var3;
            switch (var4 & 7) {
                case 0:
                    if (var4 == 1209923472) {
                        int var72 = Integer.rotateRight(-84953533 ^ var2, 18) + 1734652248;
                        var3 = var2 - 31682559 + -1667087861 - -1667087861;
                        var72 = (Integer.rotateRight(-139670350 ^ var2, 17) + 38430921) * -139670349;

                        try {
                            if ((3747586813991864081L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = var2 - -1618791683;
                        } catch (IllegalStateException var8) {
                            var3 = var2 - -1618791683 + 1542104004 - 1542104004;
                        }

                        var4 += 2;
                        continue;
                    }

                    if (var4 == 1524318096) {
                        int var69 = (Integer.rotateLeft(67641108 ^ var2, 3) - -2124848473) * 67641109;
                        if (mc.field_1687 == null) {
                            try {
                                if ((7749366795649227235L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = var2 - -1443456623 ^ 1432459363 ^ 1432459363;
                            } catch (IllegalArgumentException var14) {
                                var3 = var2 - -1443456623;
                            }

                            var4 -= 3;
                        } else {
                            var69 = (int)(8348013796904989743L ^ var2 ^ -3903515205992625563L);
                            var3 = var2 - 165045765;
                            var69 = (int)(4835112130073275517L ^ var2 ^ 8415548567365430242L);
                            var3 = Integer.reverse(Integer.reverse(var2 - -1672967508));
                        }
                        continue;
                    }

                    int var64 = Integer.rotateLeft(-947061852 ^ var2, 11) - 779098135;
                    if (var4 == -1156997816) {
                        var64 = (Integer.rotateRight(-1846046885 ^ var2, 5) + -1319634112) * -1846046885;
                        var3 = Integer.reverse(Integer.reverse(var2 - -1248757968));
                        var64 = (Integer.rotateLeft(-145161927 ^ var2, 17) + -131807966) * -145161927;
                        var64 = (int)(3885391535920180047L ^ var2 ^ -6667435099862481402L);

                        try {
                            var4++;
                            var3 = (int)(var2 - -1618791683 ^ 6696714302705518075L ^ 6696714302705518075L);
                        } catch (IllegalStateException var11) {
                            var3 = (int)(var2 - -1618791683 ^ -5716674381726126081L ^ -5716674381726126081L);
                        }
                        continue;
                    }
                    break;
                case 1:
                    if (var4 == -1443456623) {
                        int var63 = Integer.rotateLeft(1548613960 ^ var2, 14) + 835636979;
                        return;
                    }
                case 2:
                default:
                    break;
                case 3:
                    if (var4 == -478743669) {
                        int var60 = (Integer.rotateRight(653828891 ^ var2, 7) + -1132896384) * 653828891;
                        var3 = var2 - 575581826 ^ -1910179420 ^ -1910179420;
                        var60 = (Integer.rotateLeft(-1062909295 ^ var2, 11) + 1482794698) * -1062909295;
                        var60 = (int)(150840540593974095L ^ var2 ^ 3758398037500209662L);
                        var3 = Integer.reverse(Integer.reverse(var2 - -1618791683));
                        var4 += 5;
                        continue;
                    }
                    break;
                case 4:
                    if (var4 == -1672967508) {
                        int var59 = (Integer.rotateRight(-268752390 ^ var2, 16) + 331854977) * -268752389;
                        Cls_557.id_5332(this.id_6809.id_0175());
                        return;
                    }

                    if (var4 == -1726976460) {
                        int var56 = Integer.rotateLeft(-1389683679 ^ var2, 8) + -57276614;
                        var56 = (int)(8041654443643824975L ^ var2 ^ -7401521839123893534L);
                        var3 = var2 - 1744981114 ^ 1453165926 ^ 1453165926;
                        var56 = Integer.rotateRight(225170991 ^ var2, 4) - -1536389396;

                        try {
                            var4 += 5;
                            if ((-5412621884237209057L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = var2 - -1618791683;
                        } catch (UnsupportedOperationException var6) {
                            var3 = var2 - -1618791683 ^ 1541663747 ^ 1541663747;
                        }

                        var4++;
                        continue;
                    }

                    int var55 = Integer.rotateRight(-849832670 ^ var2, 12) + -501764519;
                    break;
                case 5:
                    if (var4 > -1152641355) {
                        if (var4 == -72446515) {
                            int var46 = Integer.rotateLeft(-561990227 ^ var2, 14) - -168583378;
                            var46 = (int)(2031716687855020879L ^ var2 ^ -3868447931451730507L);

                            try {
                                var4 += 3;
                                if ((5116372050654926413L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = var2 - -1618791683;
                            } catch (IllegalStateException var7) {
                                var3 = var2 - -1618791683;
                            }

                            var4--;
                            continue;
                        }

                        if (var4 == 482562621) {
                            int var42 = (Integer.rotateLeft(267254421 ^ var2, 4) - -231803066) * 267254421;
                            var42 = (int)(-3648104091947308209L ^ var2 ^ 6061989246900123503L);
                            var3 = var2 - 1349587515 + -998031147 - -998031147;
                            var42 = (Integer.rotateLeft(-1044157871 ^ var2, 11) + 2064088842) * -1044157871;
                            var42 = (int)(248195423285865295L ^ var2 ^ 8478170446984489778L);

                            try {
                                var4 += 4;
                                if ((606699822000989239L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = var2 - -1618791683;
                            } catch (IllegalArgumentException var10) {
                                var3 = var2 - -1618791683 + -795430210 - -795430210;
                            }

                            var4 -= 5;
                            continue;
                        }
                    } else {
                        if (var4 == -1618791683) {
                            int var52 = (Integer.rotateRight(-1437363914 ^ var2, 8) - -1535363899) * -1437363913;
                            if (mc.field_1724 == null) {
                                var52 = (int)(-4419865908343219781L ^ var2 ^ 851083694022076547L);
                                var3 = var2 - 1404264525 + 143946153 - 143946153;
                                var52 = (int)(-5950584744828658015L ^ var2 ^ 8077120108686014215L);
                                var3 = var2 - -1443456623;
                                var4 += 5;
                            } else {
                                try {
                                    var4--;
                                    if ((-5956672418735760957L ^ var2 | 1L) == 0L) {
                                        throw new IllegalStateException();
                                    }

                                    var3 = var2 - 1524318096 + -668942705 - -668942705;
                                } catch (IllegalStateException var13) {
                                    var3 = var2 - 1524318096;
                                }

                                var4 += 2;
                            }
                            continue;
                        }

                        if (var4 == -1152641355) {
                            int var49 = Integer.rotateLeft(-1283231263 ^ var2, 9) + -1052219014;
                            var49 = (int)(8156546536798743375L ^ var2 ^ 4812240350304882610L);
                            var3 = var2 - -1585543722 ^ -1432980442 ^ -1432980442;
                            var49 = (Integer.rotateLeft(-56136140 ^ var2, 18) - -1666975865) * -56136139;

                            try {
                                var4 -= 5;
                                var3 = Integer.reverse(Integer.reverse(var2 - -1618791683));
                            } catch (NoSuchElementException var12) {
                                var3 = (int)(var2 - -1618791683 ^ -304880337477602362L ^ -304880337477602362L);
                            }

                            var4 -= 3;
                            continue;
                        }

                        int var48 = Integer.rotateRight(1220578954 ^ var2, 12) + -743513615;
                    }
                    break;
                case 6:
                    if (var4 == 701718310) {
                        int var41 = (Integer.rotateRight(-197361001 ^ var2, 17) - -1749979260) * -197361001;

                        try {
                            if ((-9176899148520864381L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 - -1618791683));
                        } catch (UnsupportedOperationException var9) {
                            var3 = var2 - -1618791683 ^ 996251719 ^ 996251719;
                        }
                        continue;
                    }

                    if (var4 == -1464545330) {
                        int var39 = Integer.rotateLeft(2058372073 ^ var2, 18) + -541730702;
                        var39 = (int)(-5187322325320275121L ^ var2 ^ 2799131316870241748L);
                        var3 = Integer.reverse(Integer.reverse(var2 - -1618791683));
                        var4 -= 3;
                        continue;
                    }

                    int var38 = Integer.rotateRight(-627351634 ^ var2, 14) - 2100180301;
                    break;
                case 7:
                    if (var4 == -1688980553) {
                        int var10000 = (Integer.rotateRight(1838291391 ^ var2, 16) - 1225702748) * 1838291391;

                        try {
                            var4--;
                            if ((3416960880716394417L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = var2 - -1618791683 + 369917150 - 369917150;
                        } catch (UnsupportedOperationException var5) {
                            var3 = var2 - -1618791683 + 1492750273 - 1492750273;
                        }

                        var4++;
                        continue;
                    }
            }

            int var65 = (Integer.rotateRight(146115646 ^ var2, 4) - 307862205) * 146115647;
            var3 = var2 - -1618791683 + -1767521627 - -1767521627;
        }
    }

    private static String id_9415(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -1314526130;
            var6 = Integer.rotateLeft(var6 * -427543949, 13) ^ 420685329;
            var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
            var6 = Integer.rotateRight(var2 ^ var6, 8);
            int var7 = var6 ^ 59924210;
            if ((var7 ^ var6) != 59924210) {
                int var10000 = (-1304972612 ^ var6) + -574596354;
            }

            if ((656 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1062997571) + var5 ^ TotemAnimationModule, 26) ^ var2 + id_9413);
        }

        return new String(var4);
    }

    private static String[] id_9416(String var0) {
        int var1 = 1546605875;
        var1 = Integer.rotateLeft(var1 * 1899943855, 18) ^ -1665689851;
        int var2 = var1 ^ 64390849;
        if ((var2 ^ var1) != 64390849) {
            int var10000 = (1610208242 ^ var1) - 1751157459;
        }

        return var0.split("\u0004\u0017", -1);
    }

    private static CallSite dcvcy6d0(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ avmiinptf ^ var1.hashCode()) + var5 + if1rye56 + var8 ^ avmiinptf, 8) + if1rye56);
            }

            String[] var9 = jvv9mqz42ib(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static CallSite id_9417(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1582827889;
            var15 = Integer.rotateLeft(var15 * -1145715451, 19) ^ 177245084;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 27);
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 26);
            int var16 = var15 ^ -2058640232;
            if ((var16 ^ var15) != -2058640232) {
                int var10000 = (-619467287 ^ var15) + -1624948505;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_9414 ^ var1.hashCode() ^ var5 + id_5055 + var8 * 1442032905) + id_9414) ^ id_5055);
            }

            String[] var9 = id_9416(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] jvv9mqz42ib(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
