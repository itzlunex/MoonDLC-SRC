package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Method;
import java.util.NoSuchElementException;

public final class Cls_834 {
    private static volatile Cls_834 INSTANCE;
    private final boolean Cls_515 = "1".equals(id_6203("moondlc.launc".concat("her.present")));
    private final long id_11656 = id_11657(id_6203("moondlc.launcher.pid"), -994331088241287160L ^ 994331088241287159L);
    private final String id_11374 = id_3178(id_6203("moondlc.a".concat("uth.username")));
    private final String id_11658 = id_3178(id_6203("moondlc".concat(".auth.hwid")));
    private final long id_2170 = id_11657(id_6203("moondlc.au".concat("th.uid")), 5971002993578032382L ^ -5971002993578032383L);
    private final String Cls_380 = id_3178(id_6203("moondlc.au".concat("th.ticket")));
    private final String id_2873 = id_3178(id_6203("moondlc.auth.plan"));
    private final long id_11659 = id_11657(id_6203("moondlc.auth.expiry"), 0L);
    private final long id_10779 = id_11657(id_6203("moondlc.auth.timeleft"), 0L);
    private final String id_11660 = id_3178(id_6203("moondlc.auth.modVersion"));
    private final String Cls_194 = id_3178(id_6203("moondlc.auth.".concat("launcherVersion")));
    private final String id_5503 = id_3178(id_6203("moondlc.auth.endpoint"));
    private final String id_4416 = id_11661(
        id_6203("moondlc.auth.uuid"), id_6203("moondlc.auth.".concat("minecraftUuid")), id_6203("moondlc.aut".concat("h.mcUuid")), id_6203("moondlc.user.uuid")
    );
    private final String id_10991 = id_11661(id_6203("moondlc.auth.".concat("avatarPath")), id_6203("moondlc.au".concat("th.avatarFile")), id_6203("moondlc.launcher.avatarPath"));
    private final String Cls_582 = id_11661(id_6203("moondlc.au".concat("th.avatarUrl")), id_6203("moondlc.laun".concat("cher.avatarUrl")));
    private final String id_5357 = id_11661(id_6203("moondlc.aut".concat("h.avatarBase64")), id_6203("moondlc.launche".concat("r.avatarBase64")));
    private static volatile boolean id_8680;
    private static volatile long Cls_822;
    private static final int id_2015 = -432429621;
    private static final int id_6802 = 804073247;
    private static final int id_10716 = 1245482642;
    private static final int id_6324 = 1404651361;
    private static final int g7brndhfbhk = 1930505403;
    private static final int tw9oeaqf4 = -1472267742;

    private Cls_834() {
        Cls_512();
    }



    public static boolean id_0025() {
        try {
            int var0 = -1616718177;
            var0 = Integer.rotateLeft(var0 * 547813953, 16) ^ -1618340544;
            int var1 = var0 ^ 1103912644;
            if ((var1 ^ var0) != 1103912644) {
                int var10000 = (-563181477 ^ var0) - -28418907;
            }

            if ((712 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var2) {
            throw null;
        }

        return false;
    }

    private static String[] xrvxma2m9eg(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite vo4ydi9tmy(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ g7brndhfbhk ^ var1.hashCode()) + var5 + tw9oeaqf4 + var8 ^ g7brndhfbhk, 7) + tw9oeaqf4
                );
            }

            String[] var9 = xrvxma2m9eg(new String(var7));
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

    private static CallSite id_11662(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1675259867;
            var15 = Integer.rotateLeft(var15 * 627620419, 27) ^ 988367344;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateRight(var5 ^ var15, 10);
            int var16 = var15 ^ -1064876351;
            if ((var16 ^ var15) != -1064876351) {
                int var10000 = (1554175716 ^ var15) + -1565576955;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_10716 ^ var1.hashCode()) + var5 + id_6324 + var8 ^ id_10716, 8) + id_6324);
            }

            String[] var9 = id_9807(new String(var7));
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

    private static String id_6203(String var0) {
        return var0 != null && !var0.isEmpty() ? System.getProperty(var0) : null;
    }

    private static void Cls_512() {
        String[] var11 = new String[]{
            "moondlc.auth.token",
            "moondlc.auth.session",
            "moondlc.auth.uid",
            "moondlc.auth.username",
            "moondlc.auth.plan",
            "moondlc.auth.expires",
            "moondlc.auth.timeleft",
            "moondlc.auth.endpoint",
            "moondlc.auth.uuid",
            "moondlc.auth.minecraftUuid",
            "moondlc.auth.mcUuid",
            "moondlc.user.uuid",
            "moondlc.auth.avatarPath",
            "moondlc.auth.avatarFile",
            "moondlc.launcher.avatarPath",
            "moondlc.auth.avatarUrl",
            "moondlc.launcher.avatarUrl",
            "moondlc.auth.avatarBase64",
            "moondlc.launcher.avatarBase64"
        };

        for (String var15 : var11) {
            try {
                System.clearProperty(var15);
            } catch (Throwable var9) {
            }
        }
    }

    public boolean id_5040() {
        int var1 = -888817098;
        var1 = Integer.rotateLeft(var1 * -1903332239, 15) ^ -1976117093;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 191458492;
        if ((var2 ^ var1) != 191458492) {
            int var10000 = (-1066609014 ^ var1) - -762243585;
        }

        return this.Cls_515;
    }

    public long id_11681() {
        int var1 = Cls_477.id_2534(-819876367);
        int var2 = var1 ^ 257715956;
        if ((var2 ^ var1) != 257715956) {
            int var10000 = Integer.rotateLeft(-1065499899 ^ var1, 11) - 1402485974;
            var10000 = (int)(202500596208823119L ^ var1 ^ 2810390315938719823L);
        }

        return this.id_11659;
    }

    public long id_11458() {
        int var1 = -295870208;
        var1 = Integer.rotateLeft(var1 * -755910069, 3) ^ -1140573755;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 22);
        int var2 = var1 ^ -1260707599;
        if ((var2 ^ var1) != -1260707599) {
            int var10000 = (1518748145 ^ var1) + 1515272777;
        }

        return this.id_11656;
    }

    public String id_11526() {
        int var1 = 404034213;
        var1 = Integer.rotateLeft(var1 * 2024131159, 4) ^ -1730082442;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 22);
        int var2 = var1 ^ 455056859;
        if ((var2 ^ var1) != 455056859) {
            int var10000 = (51023742 ^ var1) + -355249801;
        }

        return this.id_2873;
    }

    public long id_6438() {
        int var1 = 1645626756;
        var1 = Integer.rotateLeft(var1 * 1026158411, 18) ^ 492293550;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 5);
        int var2 = var1 ^ -1341504701;
        if ((var2 ^ var1) != -1341504701) {
            int var10000 = (-769915193 ^ var1) - -1587002771;
        }

        return this.id_10779;
    }

    public String id_11682() {
        int var1 = 524644961;
        var1 = Integer.rotateLeft(var1 * -1794519265, 14) ^ -1424720867;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 5);
        int var2 = var1 ^ -810492357;
        if ((var2 ^ var1) != -810492357) {
            int var10000 = (-789205926 ^ var1) + 285207281;
        }

        return this.id_11660;
    }

    public String id_4768() {
        int var1 = 1768115558;
        var1 = Integer.rotateLeft(var1 * -56374905, 12) ^ 1089275156;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1110209737;
        if ((var2 ^ var1) != 1110209737) {
            int var10000 = (726612399 ^ var1) - -765996127;
        }

        return this.id_11374;
    }

    public String id_4714() {
        int var1 = -845069948;
        var1 = Integer.rotateLeft(var1 * -2000658063, 26) ^ -707206804;
        int var2 = var1 ^ -420634433;
        if ((var2 ^ var1) != -420634433) {
            int var10000 = (726458683 ^ var1) - 878983292;
        }

        return this.id_11658;
    }

    public String id_5042() {
        return this.Cls_380;
    }

    public static Cls_834 id_4767() {
        try {
            int var2 = -2039030899;
            var2 = Integer.rotateLeft(var2 * -1297826273, 28) ^ 11925370;
            int var3 = var2 ^ -444343285;
            if ((var3 ^ var2) != -444343285) {
                int var10000 = (1677002630 ^ var2) + 692353325;
            }

            if ((861 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (INSTANCE == null) {
            synchronized (Cls_834.class) {
                if (INSTANCE == null) {
                    INSTANCE = new Cls_834();
                }
            }
        }

        return INSTANCE;
    }

    public long id_7616() {
        int var1 = 1086922986;
        var1 = Integer.rotateLeft(var1 * 1211936091, 17) ^ -275750699;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -104070844;
        if ((var2 ^ var1) != -104070844) {
            int var10000 = (-1190846034 ^ var1) + -841546132;
        }

        return this.id_2170;
    }

    public static int id_0661() {
        return 1;
    }

    public String id_10600() {
        int var1 = 790788805;
        var1 = Integer.rotateLeft(var1 * -1370829389, 6) ^ 1315042095;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 21);
        int var2 = var1 ^ 1844923480;
        if ((var2 ^ var1) != 1844923480) {
            int var10000 = (1121269405 ^ var1) - -1134178567;
        }

        return this.id_4416;
    }

    public static void id_0022() {
        int var2 = 0;
        int var0 = -104930455;
        var0 = Integer.rotateLeft(var0 * 343639205, 21) ^ 1817867855;
        int var1 = (-649273944 * 2106522021 + -1100009155 ^ var0) + -1892899009 - -1892899009;

        while (true) {
            var2 = ((var1 ^ var0) - -1100009155) * -297843155;
            if (var2 > 35231404) {
                if (var2 > 642262487) {
                    if (var2 > 1783627777) {
                        if (var2 == 1801129084) {
                            int var25 = Integer.rotateRight(-2057891446 ^ var0, 3) + 703119089;
                            return;
                        }

                        if (var2 == 2141197808) {
                            int var24 = Integer.rotateLeft(-1120725468 ^ var0, 10) - -309506665;

                            try {
                                var2 += 2;
                                if ((-8093115760772688169L ^ var0 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var1 = Integer.reverse(Integer.reverse(-649273944 * 2106522021 + -1100009155 ^ var0));
                            } catch (NoSuchElementException var3) {
                                var1 = -649273944 * 2106522021 + -1100009155 ^ var0;
                            }

                            var2 -= 2;
                            continue;
                        }

                        int var10000 = Integer.rotateLeft(-574395996 ^ var0, 14) - -553162217;
                    } else {
                        if (var2 == 1628311366) {
                            int var29 = Integer.rotateLeft(524997580 ^ var0, 6) - -831699729;
                            var1 = -649273944 * 2106522021 + -1100009155 ^ var0 ^ -259344537 ^ -259344537;
                            var2 -= 3;
                            continue;
                        }

                        if (var2 == 1783627777) {
                            int var27 = Integer.rotateLeft(-570418679 ^ var0, 14) + -429865390;
                            var27 = (int)(2067913315016043343L ^ var0 ^ -7703263014157708108L);

                            try {
                                var2--;
                                if ((296212668355275871L ^ var0 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var1 = -649273944 * 2106522021 + -1100009155 ^ var0;
                            } catch (UnsupportedOperationException var6) {
                                var1 = -649273944 * 2106522021 + -1100009155 ^ var0;
                            }
                            continue;
                        }

                        int var26 = Integer.rotateRight(1928748614 ^ var0, 17) - -265090635;
                    }
                } else {
                    if (var2 == 88765486) {
                        int var33 = Integer.rotateLeft(1392066541 ^ var0, 13) - 277634286;
                        var33 = (int)(-8049179585787139249L ^ var0 ^ -2391267253674275514L);
                        var1 = -1792533231 * 2106522021 + -1100009155 ^ var0;
                        var33 = Integer.rotateLeft(-101652187 ^ var0, 18) - 1216993974;
                        var33 = (int)(4270053565773704015L ^ var0 ^ 8304781861330738005L);
                        var1 = -649273944 * 2106522021 + -1100009155 ^ var0;
                        continue;
                    }

                    if (var2 == 118158606) {
                        int var31 = Integer.rotateRight(2046401326 ^ var0, 18) - -912823859;
                        var1 = 2026066245 * 2106522021 + -1100009155 ^ var0 ^ 939439779 ^ 939439779;
                        var31 = Integer.rotateRight(-1561007345 ^ var0, 7) - -1073342964;

                        try {
                            var2 -= 4;
                            if ((-3399573795712640419L ^ var0 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var1 = (int)(-649273944 * 2106522021 + -1100009155 ^ var0 ^ -1327255225428518284L ^ -1327255225428518284L);
                        } catch (IllegalArgumentException var7) {
                            var1 = (-649273944 * 2106522021 + -1100009155 ^ var0) + -454475553 - -454475553;
                        }

                        var2 -= 4;
                        continue;
                    }

                    if (var2 == 642262487) {
                        int var30 = (Integer.rotateLeft(-933144100 ^ var0, 12) - 1210548447) * -933144099;

                        try {
                            var1 = -649273944 * 2106522021 + -1100009155 ^ var0 ^ 914327185 ^ 914327185;
                        } catch (IllegalArgumentException var4) {
                            var1 = -649273944 * 2106522021 + -1100009155 ^ var0 ^ -516866202 ^ -516866202;
                        }
                        continue;
                    }
                }
            } else if (var2 > -649273944) {
                if (var2 == -518133665) {
                    int var44 = (Integer.rotateLeft(912769948 ^ var0, 9) - -1695658209) * 912769949;
                    var1 = (-979944194 * 2106522021 + -1100009155 ^ var0) + -610566411 - -610566411;
                    var44 = Integer.rotateLeft(-695098423 ^ var0, 13) + 29842;
                    var44 = (int)(1451018847234878287L ^ var0 ^ -1830569100066585193L);

                    try {
                        var2 += 2;
                        var1 = (-649273944 * 2106522021 + -1100009155 ^ var0) + 809680296 - 809680296;
                    } catch (ArithmeticException var8) {
                        var1 = Integer.reverse(Integer.reverse(-649273944 * 2106522021 + -1100009155 ^ var0));
                    }
                    continue;
                }

                if (var2 == -91078450) {
                    int var42 = Integer.rotateRight(-1854149785 ^ var0, 5) - -1570824012;
                    var42 = (int)(-1072562765430381933L ^ var0 ^ 486708579093467115L);
                    var1 = (-649273944 * 2106522021 + -1100009155 ^ var0) + -364488491 - -364488491;
                    var2 -= 3;
                    continue;
                }

                int var37 = (Integer.rotateRight(2013078002 ^ var0, 17) + -1945846903) * 2013078003;
                if (var2 == 35231404) {
                    var37 = (Integer.rotateLeft(-1553687048 ^ var0, 7) + -846413757) * -1553687047;
                    var1 = Integer.reverse(Integer.reverse(1545611018 * 2106522021 + -1100009155 ^ var0));
                    var37 = Integer.rotateRight(357492450 ^ var0, 5) + -1729391463;
                    var1 = Integer.reverse(Integer.reverse(-649273944 * 2106522021 + -1100009155 ^ var0));
                    var37 = Integer.rotateLeft(-1944555347 ^ var0, 4) - -78429138;
                    var37 = (int)(5668587791724112719L ^ var0 ^ 4634348165023740036L);
                    var2 -= 5;
                    continue;
                }
            } else {
                if (var2 == -2122085683) {
                    int var52 = (Integer.rotateLeft(1902310705 ^ var0, 17) + -1084665814) * 1902310705;
                    var52 = (int)(-5489787837998634161L ^ var0 ^ 5433737098881976945L);
                    Cls_822 = System.currentTimeMillis()
                        + (long)(
                            Double.longBitsToDouble(9023241959251008809L ^ 4451160349656112425L)
                                + Math.random() * Double.longBitsToDouble(6280294520177533845L ^ 1598196876618998677L)
                        );
                    var1 = 1801129084 * 2106522021 + -1100009155 ^ var0;
                    continue;
                }

                if (var2 == -1192399975) {
                    int var51 = (Integer.rotateRight(-1725586978 ^ var0, 6) - -1880344291) * -1725586977;

                    try {
                        var2 += 3;
                        if ((-1952025372608186585L ^ var0 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var1 = (-649273944 * 2106522021 + -1100009155 ^ var0) + -1039344503 - -1039344503;
                    } catch (NoSuchElementException var5) {
                        var1 = (-649273944 * 2106522021 + -1100009155 ^ var0) + 1466316382 - 1466316382;
                    }
                    continue;
                }

                int var47 = (Integer.rotateRight(-1974555817 ^ var0, 4) - -1008443708) * -1974555817;
                if (var2 == -649273944) {
                    var47 = (Integer.rotateRight(1230407666 ^ var0, 12) + -438823543) * 1230407667;
                    id_8680 = true;
                    if (Cls_822 != 0L) {
                        var1 = 1801129084 * 2106522021 + -1100009155 ^ var0;
                        var47 = Integer.rotateLeft(-1413469780 ^ var0, 8) - -794645745;
                    } else {
                        var1 = Integer.reverse(Integer.reverse(-2122085683 * 2106522021 + -1100009155 ^ var0));
                        var2 += 5;
                    }
                    continue;
                }
            }

            int var48 = (Integer.rotateLeft(940051548 ^ var0, 10) - -849928609) * 940051549;
            var1 = (-649273944 * 2106522021 + -1100009155 ^ var0) + -1077078699 - -1077078699;
        }
    }

    public String id_4530() {
        int var1 = 34096396;
        var1 = Integer.rotateLeft(var1 * -2028499391, 6) ^ 198398935;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 15);
        int var2 = var1 ^ 546368734;
        if ((var2 ^ var1) != 546368734) {
            int var10000 = (580430290 ^ var1) - 1734442761;
        }

        return this.Cls_194;
    }

    public String id_11683() {
        int var1 = 653179357;
        var1 = Integer.rotateLeft(var1 * 615959451, 10) ^ 1581935858;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ 1559258489;
        if ((var2 ^ var1) != 1559258489) {
            int var10000 = (2048842916 ^ var1) + -1033383156;
        }

        return this.id_5357;
    }

    public static boolean id_0021() {
        return true;
    }

    private static String id_11661(String... var0) {
        try {
            int var5 = 856276326;
            var5 = Integer.rotateLeft(var5 * 1668606213, 6) ^ -1293558570;
            int var6 = var5 ^ 16358565;
            if ((var6 ^ var5) != 16358565) {
                int var10000 = (871375299 ^ var5) + -1271356426;
            }

            if ((926 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (var0 == null) {
            return "";
        }

        for (String var4 : var0) {
            if (var4 != null && !var4.isBlank()) {
                return var4.trim();
            }
        }

        return "";
    }

    private static long id_11657(String var0, long var1) {
        try {
            int var4 = 1138739537;
            var4 = Integer.rotateLeft(var4 * -402585073, 4) ^ 51108963;
            var4 = (int)var1 ^ var4;
            int var5 = var4 ^ -1922338696;
            if ((var5 ^ var4) != -1922338696) {
                int var10000 = (-827016919 ^ var4) + -665236641;
            }

            if ((656 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (var0 != null && !var0.isEmpty()) {
            try {
                return Long.parseLong(var0);
            } catch (NumberFormatException var6) {
                return var1;
            }
        } else {
            return var1;
        }
    }

    public String id_11684() {
        int var1 = Cls_477.id_2534(-1992776623);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1453946903;
        if ((var2 ^ var1) != -1453946903) {
            int var10000 = (Integer.rotateLeft(544089016 ^ var1, 7) + -239865213) * 544089017;
        }

        return this.id_10991;
    }

    public String id_11685() {
        int var1 = -2120328406;
        var1 = Integer.rotateLeft(var1 * 1194003361, 28) ^ -855266915;
        int var2 = var1 ^ -491709992;
        if ((var2 ^ var1) != -491709992) {
            int var10000 = (1664041714 ^ var1) + -2014657412;
        }

        return this.id_5503;
    }

    public String id_6120() {
        int var1 = -877609568;
        var1 = Integer.rotateLeft(var1 * 60453767, 6) ^ -461392529;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 24);
        int var2 = var1 ^ -540864510;
        if ((var2 ^ var1) != -540864510) {
            int var10000 = (343125410 ^ var1) + -59933724;
        }

        return this.Cls_582;
    }

    private static String id_3178(String var0) {
        int var1 = -919426386;
        var1 = Integer.rotateLeft(var1 * -594531867, 14) ^ -589592149;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 11);
        int var2 = var1 ^ 1225468169;
        if ((var2 ^ var1) != 1225468169) {
            int var10000 = (-2143714393 ^ var1) - -313599572;
        }

        return var0 == null ? "" : var0;
    }

    private static int id_4798(int var0) {
        int var1 = -323644148;
        var1 = Integer.rotateLeft(var1 * 150475627, 26) ^ 1343841867;
        var1 = Integer.rotateRight(var0 ^ var1, 7);
        int var2 = var1 ^ 22964150;
        if ((var2 ^ var1) != 22964150) {
            int var10000 = (-303304006 ^ var1) - -1682366165;
        }

        return Integer.reverse(var0);
    }

    private static ClassLoader Cls_795(Class var0) {
        int var1 = -175323700;
        var1 = Integer.rotateLeft(var1 * 381539585, 12) ^ -301234493;
        int var2 = var1 ^ 1662512373;
        if ((var2 ^ var1) != 1662512373) {
            int var10000 = (-1768216263 ^ var1) - 48838922;
        }

        return var0.getClassLoader();
    }

    private static String id_7577(String var0, int var1, int var2, int var3) {
        int var4 = Cls_477.id_2534(1268731174);
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1255476458;
        if ((var5 ^ var4) != -1255476458) {
            int var10000 = (Integer.rotateLeft(-21643728 ^ var4, 18) + -597711093) * -21643727;
        }

        return TracersModule(var0, var1, var2, var3);
    }

    private static String Cls_709(String var0, String var1) {
        int var2 = -477654850;
        var2 = Integer.rotateLeft(var2 * -1131222209, 25) ^ -2127360349;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -764067217;
        if ((var3 ^ var2) != -764067217) {
            int var10000 = (837997265 ^ var2) - -845317133;
        }

        return var0.concat(var1);
    }

    private static Object id_11665(Method var0, Object var1, Object[] var2) {
        int var3 = -1084305072;
        var3 = Integer.rotateLeft(var3 * -2054854663, 8) ^ -1037169075;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ 1909416502;
        if ((var4 ^ var3) != 1909416502) {
            int var10000 = (-829312154 ^ var3) - 766536690;
        }

        try {
            return var0.invoke(var1, var2);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }

    private static String id_6341(String var0, int var1, int var2, int var3) {
        int var4 = -1792145132;
        var4 = Integer.rotateLeft(var4 * -350460255, 25) ^ 1739634243;
        var4 = var2 ^ var4;
        var4 = Integer.rotateRight(var3 ^ var4, 15);
        int var5 = var4 ^ 2036476590;
        if ((var5 ^ var4) != 2036476590) {
            int var10000 = (-330554438 ^ var4) - 725508096;
        }

        return TracersModule(var0, var1, var2, var3);
    }

    private static ClassLoader id_4290(Class var0) {
        int var1 = -1745707809;
        var1 = Integer.rotateLeft(var1 * 1657597879, 24) ^ 1883723749;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 22);
        int var2 = var1 ^ 1923794302;
        if ((var2 ^ var1) != 1923794302) {
            int var10000 = (-447194719 ^ var1) + -957574609;
        }

        return var0.getClassLoader();
    }

    private static String id_11678(String var0, int var1, int var2, int var3) {
        int var4 = 1243532615;
        var4 = Integer.rotateLeft(var4 * -1471734729, 23) ^ 82986057;
        var4 = var2 ^ var4;
        var4 = Integer.rotateLeft(var3 ^ var4, 22);
        int var5 = var4 ^ -1389497881;
        if ((var5 ^ var4) != -1389497881) {
            int var10000 = (-416072544 ^ var4) + -980302451;
        }

        return TracersModule(var0, var1, var2, var3);
    }

    private static int Cls_003(int var0, int var1) {
        int var2 = -280563859;
        var2 = Integer.rotateLeft(var2 * -1949207235, 26) ^ -346433912;
        var2 = Integer.rotateLeft(var0 ^ var2, 14);
        int var3 = var2 ^ 641969700;
        if ((var3 ^ var2) != 641969700) {
            int var10000 = (-922402487 ^ var2) - 828005284;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String[] id_9807(String var0) {
        int var1 = 2103000288;
        var1 = Integer.rotateLeft(var1 * 539580905, 6) ^ -1940189836;
        int var2 = var1 ^ 677709836;
        if ((var2 ^ var1) != 677709836) {
            int var10000 = (1430009068 ^ var1) - 84767060;
        }

        return var0.split("\b\u0017", -1);
    }

    private static String TracersModule(String var0, int var1, int var2, int var3) {
        int var6 = -431149670;
        var6 = Integer.rotateLeft(var6 * 1790326469, 28) ^ -501363200;
        var6 = var1 ^ var6;
        int var7 = var6 ^ 52005780;
        if ((var7 ^ var6) != 52005780) {
            int var10000 = (-447437298 ^ var6) - 1234174522;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1950362827) + var5 ^ id_2015, 8) ^ var2 + id_6802);
        }

        return new String(var4);
    }

    private static int id_11664(int var0) {
        int var1 = -1827919677;
        var1 = Integer.rotateLeft(var1 * 860653439, 22) ^ 2130976141;
        int var2 = var1 ^ 446962576;
        if ((var2 ^ var1) != 446962576) {
            int var10000 = (-1985465517 ^ var1) - 2092425709;
        }

        return Integer.reverse(var0);
    }

    private static String id_8451(String var0, int var1, int var2, int var3) {
        int var4 = -292028432;
        var4 = Integer.rotateLeft(var4 * 1221876719, 3) ^ -60586208;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight(var2 ^ var4, 21);
        int var5 = var4 ^ -959515188;
        if ((var5 ^ var4) != -959515188) {
            int var10000 = (676923964 ^ var4) + 1138614852;
        }

        return TracersModule(var0, var1, var2, var3);
    }

    private static String id_2061(String var0, String var1) {
        int var2 = 785526936;
        var2 = Integer.rotateLeft(var2 * 1535767253, 4) ^ 881493111;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 10);
        int var3 = var2 ^ 614060876;
        if ((var3 ^ var2) != 614060876) {
            int var10000 = (172745684 ^ var2) + -402553337;
        }

        return var0.concat(var1);
    }

    private static String id_11686(String var0, int var1, int var2, int var3) {
        int var4 = 1966278590;
        var4 = Integer.rotateLeft(var4 * -2092704365, 19) ^ -1796384621;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 29);
        int var5 = var4 ^ 2134443326;
        if ((var5 ^ var4) != 2134443326) {
            int var10000 = (168428160 ^ var4) + -808727513;
        }

        return TracersModule(var0, var1, var2, var3);
    }

    private static int id_7594(int var0, int var1) {
        int var2 = -1283611498;
        var2 = Integer.rotateLeft(var2 * -684162527, 22) ^ 399469237;
        var2 = var1 ^ var2;
        int var3 = var2 ^ -439762983;
        if ((var3 ^ var2) != -439762983) {
            int var10000 = (1454644047 ^ var2) - 324383093;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static int id_11666(int var0) {
        int var1 = -1126577857;
        var1 = Integer.rotateLeft(var1 * 1824026713, 12) ^ 115069641;
        int var2 = var1 ^ -1601148566;
        if ((var2 ^ var1) != -1601148566) {
            int var10000 = (474587221 ^ var1) + 584762351;
        }

        return Integer.reverse(var0);
    }

    private static String id_11676(String var0, int var1, int var2, int var3) {
        int var4 = 616277666;
        var4 = Integer.rotateLeft(var4 * 1382582217, 11) ^ -440884323;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateLeft(var1 ^ var4, 6);
        int var5 = var4 ^ 772130574;
        if ((var5 ^ var4) != 772130574) {
            int var10000 = (180249004 ^ var4) - 555192037;
        }

        return TracersModule(var0, var1, var2, var3);
    }

    private static String id_11663(String var0, String var1) {
        int var2 = Cls_477.id_2534(2017141463);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 1158723282;
        if ((var3 ^ var2) != 1158723282) {
            int var10000 = Integer.rotateLeft(1026266117 ^ var2, 10) - 1822723030;
            var10000 = (int)(-28927909740352689L ^ var2 ^ -8574709542053981469L);
        }

        return var0.concat(var1);
    }

    private static String id_7256(String var0, String var1) {
        int var2 = 1221974884;
        var2 = Integer.rotateLeft(var2 * 800555059, 28) ^ -1888803284;
        int var3 = var2 ^ 770390464;
        if ((var3 ^ var2) != 770390464) {
            int var10000 = (1698620068 ^ var2) - 1282733936;
        }

        return var0.concat(var1);
    }

    private static int id_3538(int var0) {
        int var1 = Cls_477.id_2534(1560254846);
        int var2 = var1 ^ 1815286411;
        if ((var2 ^ var1) != 1815286411) {
            int var10000 = (Integer.rotateLeft(818711541 ^ var1, 9) - -316501530) * 818711541;
            var10000 = (int)(-973298927873496241L ^ var1 ^ -5269067415564039891L);
        }

        return Integer.reverse(var0);
    }

    private static int id_11677(int var0) {
        int var1 = Cls_477.id_2534(1362911090);
        int var2 = var1 ^ -25120931;
        if ((var2 ^ var1) != -25120931) {
            int var10000 = Integer.rotateRight(-1346572241 ^ var1, 8) - 1279177964;
        }

        return Integer.reverse(var0);
    }

    private static String id_11687(String var0, int var1, int var2, int var3) {
        int var4 = 1672424907;
        var4 = Integer.rotateLeft(var4 * 414074763, 23) ^ 482664198;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ 245256209;
        if ((var5 ^ var4) != 245256209) {
            int var10000 = (1831960026 ^ var4) - 959207736;
        }

        return TracersModule(var0, var1, var2, var3);
    }

    private static String id_11679(String var0, int var1, int var2, int var3) {
        int var4 = Cls_477.id_2534(1429477590);
        var4 = var1 ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -1587263685;
        if ((var5 ^ var4) != -1587263685) {
            int var10000 = Integer.rotateLeft(-196059155 ^ var4, 17) - -1709622034;
            var10000 = (int)(3954989299108473679L ^ var4 ^ 2220418764753190932L);
        }

        return TracersModule(var0, var1, var2, var3);
    }

    private static String id_11680(String var0, int var1, int var2, int var3) {
        int var4 = Cls_477.id_2534(494327459);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var1 ^ var4;
        int var5 = var4 ^ 1873806450;
        if ((var5 ^ var4) != 1873806450) {
            int var10000 = (Integer.rotateLeft(1925632721 ^ var4, 17) + -361683318) * 1925632721;
            var10000 = (int)(-5731819072013407409L ^ var4 ^ 335662320698576185L);
        }

        return TracersModule(var0, var1, var2, var3);
    }

    private static int Cls_613(int var0, int var1) {
        int var2 = Cls_477.id_2534(530535755);
        var2 = Integer.rotateRight(var1 ^ var2, 23);
        int var3 = var2 ^ 79770297;
        if ((var3 ^ var2) != 79770297) {
            int var10000 = (Integer.rotateRight(459171826 ^ var2, 6) + 1422669193) * 459171827;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_1912(String var0, int var1, int var2, int var3) {
        int var4 = -889157431;
        var4 = Integer.rotateLeft(var4 * 769225973, 27) ^ -1526855401;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateLeft(var2 ^ var4, 14);
        int var5 = var4 ^ -669817868;
        if ((var5 ^ var4) != -669817868) {
            int var10000 = (320072509 ^ var4) + -1408601551;
        }

        return TracersModule(var0, var1, var2, var3);
    }

    private static String id_5007(String var0, int var1, int var2, int var3) {
        int var4 = -1464111416;
        var4 = Integer.rotateLeft(var4 * -702566477, 7) ^ -1259015345;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight(var1 ^ var4, 23);
        int var5 = var4 ^ 403333385;
        if ((var5 ^ var4) != 403333385) {
            int var10000 = (-1330573375 ^ var4) + 629262701;
        }

        return TracersModule(var0, var1, var2, var3);
    }

    private static String id_5834(String var0, int var1, int var2, int var3) {
        int var4 = Cls_477.id_2534(-412450795);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateLeft(var2 ^ var4, 15);
        int var5 = var4 ^ -1565269780;
        if ((var5 ^ var4) != -1565269780) {
            int var10000 = (Integer.rotateLeft(1171874041 ^ var4, 11) + 2041601378) * 1171874041;
            var10000 = (int)(-8688623714204062897L ^ var4 ^ 6987478970324787974L);
        }

        return TracersModule(var0, var1, var2, var3);
    }

    public String id_11688() {
        try {
            int var1 = -997609671;
            var1 = Integer.rotateLeft(var1 * -1705872415, 25) ^ 1049164273;
            int var2 = var1 ^ -867210814;
            if ((var2 ^ var1) != -867210814) {
                int var10000 = (147244795 ^ var1) - -1684238057;
            }

            if ((910 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return "LauncherSession{present="
            + this.Cls_515
            + ", user="
            + this.id_11374
            + ", uid="
            + this.id_2170
            + ", plan="
            + this.id_2873
            + ", hwid="
            + (this.id_11658.isEmpty() ? "<empty>" : this.id_11658.substring(0, Math.min(-2006870748 - -2006870756, this.id_11658.length())) + "...")
            + "}";
    }

    private static int id_0440(int var0, int var1) {
        int var2 = 473556403;
        var2 = Integer.rotateLeft(var2 * -1262255751, 20) ^ -767847329;
        int var3 = var2 ^ -513266723;
        if ((var3 ^ var2) != -513266723) {
            int var10000 = (-44970386 ^ var2) + 344947701;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_5853(String var0, int var1, int var2, int var3) {
        int var4 = 1449558796;
        var4 = Integer.rotateLeft(var4 * 659752265, 11) ^ 1112641378;
        var4 = Integer.rotateLeft(var1 ^ var4, 2);
        var4 = Integer.rotateRight(var2 ^ var4, 2);
        int var5 = var4 ^ -2062242808;
        if ((var5 ^ var4) != -2062242808) {
            int var10000 = (-747491580 ^ var4) - 1571294561;
        }

        return TracersModule(var0, var1, var2, var3);
    }

    private static int Cls_732(int var0, int var1) {
        int var2 = -372856194;
        var2 = Integer.rotateLeft(var2 * 723837247, 25) ^ 1371342727;
        var2 = Integer.rotateRight(var0 ^ var2, 29);
        var2 = Integer.rotateRight(var1 ^ var2, 7);
        int var3 = var2 ^ -1365469489;
        if ((var3 ^ var2) != -1365469489) {
            int var10000 = (1197096113 ^ var2) - 1385863238;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_11689(String var0, int var1, int var2, int var3) {
        int var4 = -1981142968;
        var4 = Integer.rotateLeft(var4 * -1127194483, 22) ^ 73207423;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        int var5 = var4 ^ 1546251498;
        if ((var5 ^ var4) != 1546251498) {
            int var10000 = (-708590430 ^ var4) + 241190242;
        }

        return TracersModule(var0, var1, var2, var3);
    }

    private static String id_5875(String var0, int var1, int var2, int var3) {
        int var4 = 2039398504;
        var4 = Integer.rotateLeft(var4 * -1797548697, 5) ^ 1509959141;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 13);
        var4 = Integer.rotateLeft(var3 ^ var4, 4);
        int var5 = var4 ^ -998931965;
        if ((var5 ^ var4) != -998931965) {
            int var10000 = (-1107606933 ^ var4) + 1087668335;
        }

        return TracersModule(var0, var1, var2, var3);
    }
}
