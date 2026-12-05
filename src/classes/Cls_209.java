package us.m0vy.moondlc.m0vyguard;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import net.minecraft.class_746;
import us.movy.moondlc.Moondlc;

public final class Cls_209 implements Cls_412 {
    public static final int id_4154 = 96;
    private static final Cls_209 INSTANCE = new Cls_209();
    private static final int id_4155 = 1313100593;
    private static final int id_4029 = 1313686577;
    private static final int id_1539 = 1;
    private static final int id_4156 = 100000;
    private static final int id_2187 = 32;
    private static final int id_4157 = 26;
    private static final double id_2894 = 64.0;
    private static final float Cls_552 = 72.0F;
    private static final float id_4158 = 55.0F;
    private final Object id_4159 = new Object();
    private final Object id_4160 = new Object();
    private final ArrayList id_4161 = new ArrayList(Integer.reverse(1005582774) ^ 1839192028);
    private final ArrayDeque id_1352 = new ArrayDeque(-580162090 ^ -580162058);
    private final float[] id_3381 = new float[Integer.reverse(194093226) ^ 1426426310];
    private final float[] Cls_222 = new float[1611973282 + -1611973260];
    private final ExecutorService id_4162 = Executors.newSingleThreadExecutor(Cls_209::id_4163);
    private final Cls_255<Cls_024> Cls_369 = this::id_4164;
    private final Cls_255<Cls_764> id_4165 = this::id_4166;
    private volatile Cls_191 id_0923;
    private volatile boolean id_4167;
    private volatile boolean id_4168;
    private volatile boolean id_4169;
    private volatile int id_4170;
    private volatile float id_4171 = Float.intBitsToFloat(-1295985953 - 855691999);
    private boolean id_4172;
    private boolean id_4173;
    private boolean id_1163;
    private long id_4174;
    private long id_4175;
    private int id_4176;
    private int id_0670 = -781274168 + 781274208;
    private int id_4177;
    private class_1309 id_4178;
    private int id_4179 = Integer.rotateLeft(-48274500 ^ -48290884, 17);
    private float Cls_718;
    private float id_4180;
    private boolean id_2253;
    private Future id_4181;
    private Path id_4182;
    private Path Cls_762;
    private Path Cls_577;
    private static final int id_4183 = -1928587001;
    private static final int id_4184 = 32282064;
    private static final int id_0481 = 378680511;
    private static final int id_4185 = 1553718864;
    private static final int n2v3g98ja = -973808248;
    private static final int hkqtz2xmwq6f = 2128181141;

    private Cls_209() {
    }



    private static String id_2910(String var0, int var1, int var2, int var3) {
        int var4 = 1797284474;
        var4 = Integer.rotateLeft(var4 * -506970581, 18) ^ 481560289;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 20);
        var4 = Integer.rotateLeft(var1 ^ var4, 3);
        int var5 = var4 ^ 348276361;
        if ((var5 ^ var4) != 348276361) {
            int var10000 = (2145527027 ^ var4) + -981495535;
        }

        return id_2412(var0, var1, var2, var3);
    }

    private static int id_4186(int var0, int var1) {
        int var2 = Cls_660.id_4187(409416711);
        int var3 = var2 ^ 1482452417;
        if ((var3 ^ var2) != 1482452417) {
            int var10000 = Integer.rotateRight(1077631430 ^ var2, 11) - -879919563;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private void id_3050() throws IOException {
        int var4 = -2118163465;
        var4 = Integer.rotateLeft(var4 * 1262819105, 15) ^ -1385900096;
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 17);
        int var5 = var4 ^ 1666975590;
        if ((var5 ^ var4) != 1666975590) {
            int var10000 = (-488414063 ^ var4) - 416995012;
        }

        if (Files.isRegularFile(this.Cls_577)) {
            try (DataInputStream var1 = new DataInputStream(new BufferedInputStream(Files.newInputStream(this.Cls_577)))) {
                if (var1.readInt() != -122417584 - -1436104161 || var1.readInt() != 1) {
                    throw new IOException("Unsupported Neuro model format");
                }

                Cls_191 var2 = Cls_191.id_3673(var1);
                if (var1.read() != -1) {
                    throw new IOException("Unexpected tra".concat("iling data ").concat("in Neuro model"));
                }

                this.id_0923 = var2;
            } catch (EOFException var8) {
                throw new IOException("Truncate".concat("d Neuro model"), var8);
            }
        }
    }

    private static void id_2825(String var0) {
        int var1 = -1964937571;
        var1 = Integer.rotateLeft(var1 * -1841308045, 5) ^ -567327199;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 485521469;
        if ((var2 ^ var1) != 485521469) {
            int var10000 = (-1777264992 ^ var1) - -2002377023;
        }

        id_0847.id_0848(class_2561.method_30163(var0));
    }

    private static void id_4188(String var0) {
        int var1 = -1432061952;
        var1 = Integer.rotateLeft(var1 * 517111317, 16) ^ -1171168842;
        int var2 = var1 ^ 1682519528;
        if ((var2 ^ var1) != 1682519528) {
            int var10000 = (-823308824 ^ var1) - -1987959969;
        }

        id_0847.id_0850(class_2561.method_30163(var0));
    }

    public float id_2612() {
        try {
            int var2 = 1006760626;
            var2 = Integer.rotateLeft(var2 * -174962931, 15) ^ -1402339875;
            var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 21);
            int var3 = var2 ^ 1187991278;
            if ((var3 ^ var2) != 1187991278) {
                int var10000 = (2060368988 ^ var2) + 1133454332;
            }

            if ((850 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        Cls_191 var1 = this.id_0923;
        return var1 == null ? 0.0F : var1.id_3687();
    }

    private static Path id_4189(Path var0) {
        int var1 = 1313175672;
        var1 = Integer.rotateLeft(var1 * -1116152597, 28) ^ 1387755869;
        int var2 = var1 ^ 1591584367;
        if ((var2 ^ var1) != 1591584367) {
            int var10000 = (278453783 ^ var1) - 1877396878;
        }

        return id_4190(var0);
    }

    private static int id_4191(int var0) {
        int var1 = -12391423;
        var1 = Integer.rotateLeft(var1 * -55422887, 21) ^ 1912674657;
        int var2 = var1 ^ -115609199;
        if ((var2 ^ var1) != -115609199) {
            int var10000 = (106503568 ^ var1) - 177946471;
        }

        return Integer.reverse(var0);
    }

    private void id_1436() {
        int var3 = 0;
        int var1 = 1494627652;
        var1 = Integer.rotateLeft(var1 * -365235017, 22) ^ 1654338283;
        int var2 = Integer.reverse(var1 ^ 970731082 ^ 1216991683) ^ 1658133748 ^ 1658133748;

        while (true) {
            var3 = Integer.reverse(var2) ^ var1 ^ 1216991683;
            if (var3 > -491978221) {
                if (var3 > 975426660) {
                    if (var3 > 1338900236) {
                        if (var3 == 1432726784) {
                            int var34 = Integer.rotateRight(-1225946362 ^ var1, 9) - 723612917;
                            var2 = Integer.reverse(var1 ^ -1814130291 ^ 1216991683) + -2079346272 - -2079346272;
                            var34 = Integer.rotateLeft(-1826219551 ^ var1, 5) + -704986758;
                            var34 = (int)(5878525569814293327L ^ var1 ^ -7869896200370450696L);
                            var34 = (int)(-4157793183333557884L ^ var1 ^ -1787595855882215096L);
                            var2 = Integer.reverse(var1 ^ 815509163 ^ 1216991683) + -147897653 - -147897653;
                            var34 = (int)(-8281990217572325500L ^ var1 ^ 1656511149697316849L);
                            var2 = Integer.reverse(var1 ^ 970731082 ^ 1216991683);
                            continue;
                        }

                        if (var3 == 1546537045) {
                            int var10000 = Integer.rotateLeft(-1431533884 ^ var1, 8) - -1354632969;
                            var2 = Integer.reverse(var1 ^ -1978405454 ^ 1216991683);
                            var10000 = Integer.rotateLeft(600209505 ^ var1, 7) + 1499869946;
                            var10000 = (int)(-2200898626583729329L ^ var1 ^ 5893104260873744184L);

                            try {
                                var3 -= 5;
                                if ((-880142704368824343L ^ var1 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var2 = Integer.reverse(var1 ^ 970731082 ^ 1216991683);
                            } catch (NoSuchElementException var4) {
                                var2 = Integer.reverse(var1 ^ 970731082 ^ 1216991683);
                            }

                            var3 -= 2;
                            continue;
                        }
                    } else {
                        if (var3 == 1119644926) {
                            int var42 = (Integer.rotateLeft(833629176 ^ var1, 9) + 145945155) * 833629177;
                            var2 = Integer.reverse(var1 ^ -2141531476 ^ 1216991683) ^ -602126337 ^ -602126337;
                            var42 = (Integer.rotateRight(9047283 ^ var1, 3) + 353710248) * 9047283;
                            var42 = (int)(1212389599931255277L ^ var1 ^ 8549272712441072759L);
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 970731082 ^ 1216991683)));
                            continue;
                        }

                        if (var3 == 1338900236) {
                            int var41 = Integer.rotateLeft(-1585907864 ^ var1, 7) + -1845259053;

                            try {
                                var3 -= 2;
                                if ((8422337900075838805L ^ var1 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 970731082 ^ 1216991683)));
                            } catch (UnsupportedOperationException var6) {
                                var2 = Integer.reverse(var1 ^ 970731082 ^ 1216991683) + -169124468 - -169124468;
                            }

                            var3 -= 2;
                            continue;
                        }

                        int var39 = (Integer.rotateLeft(271759573 ^ var1, 5) - -92143354) * 271759573;
                        var39 = (int)(-3278595342369232049L ^ var1 ^ -3413584369087412015L);
                    }
                } else {
                    if (var3 == -215190249) {
                        int var48 = Integer.rotateLeft(-1754828096 ^ var1, 5) + 1508148347;
                        this.id_4192();

                        try {
                            var3 += 5;
                            var2 = (int)(Integer.reverse(var1 ^ -2081849869 ^ 1216991683) ^ 7011671174536702169L ^ 7011671174536702169L);
                        } catch (NoSuchElementException var10) {
                            var2 = (int)(Integer.reverse(var1 ^ -2081849869 ^ 1216991683) ^ 4624466969423311597L ^ 4624466969423311597L);
                        }

                        var3++;
                        continue;
                    }

                    if (var3 == 970731082) {
                        int var47 = Integer.rotateLeft(-897558720 ^ var1, 12) + -1981272069;
                        if (!this.id_4172) {
                            try {
                                var3 -= 3;
                                if ((-7654749175929332371L ^ var1 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var2 = Integer.reverse(var1 ^ -215190249 ^ 1216991683);
                            } catch (IllegalArgumentException var12) {
                                var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -215190249 ^ 1216991683)));
                            }
                        } else {
                            try {
                                var3++;
                                if ((7985085264213181661L ^ var1 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var2 = Integer.reverse(var1 ^ -2081849869 ^ 1216991683);
                            } catch (IllegalStateException var11) {
                                var2 = Integer.reverse(var1 ^ -2081849869 ^ 1216991683) + -665726481 - -665726481;
                            }

                            var3++;
                        }
                        continue;
                    }

                    if (var3 == 975426660) {
                        int var45 = (Integer.rotateRight(305907739 ^ var1, 5) + 966449792) * 305907739;
                        var2 = Integer.reverse(var1 ^ -808890529 ^ 1216991683);
                        var45 = Integer.rotateRight(1457654346 ^ var1, 13) + -1984111055;

                        try {
                            var3 -= 5;
                            if ((-4695119829580770405L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = Integer.reverse(var1 ^ 970731082 ^ 1216991683) + -845912277 - -845912277;
                        } catch (UnsupportedOperationException var7) {
                            var2 = Integer.reverse(var1 ^ 970731082 ^ 1216991683) ^ 1549273824 ^ 1549273824;
                        }

                        var3 += 4;
                        continue;
                    }
                }
            } else if (var3 > -1311181500) {
                if (var3 == -1295412526) {
                    int var54 = Integer.rotateRight(589900135 ^ var1, 7) - 1180279476;

                    try {
                        var3 += 2;
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 970731082 ^ 1216991683)));
                    } catch (ArithmeticException var5) {
                        var2 = (int)(Integer.reverse(var1 ^ 970731082 ^ 1216991683) ^ 23835941305203495L ^ 23835941305203495L);
                    }

                    var3 += 4;
                    continue;
                }

                if (var3 == -1106285793) {
                    int var52 = (Integer.rotateLeft(-379526116 ^ var1, 16) - 1192836767) * -379526115;
                    var2 = Integer.reverse(var1 ^ 1722810528 ^ 1216991683);
                    var52 = Integer.rotateRight(635816650 ^ var1, 7) + -1691275855;

                    try {
                        var3 += 4;
                        if ((-496657911956234515L ^ var1 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var2 = Integer.reverse(var1 ^ 970731082 ^ 1216991683);
                    } catch (NoSuchElementException var9) {
                        var2 = (int)(Integer.reverse(var1 ^ 970731082 ^ 1216991683) ^ -908053310149231255L ^ -908053310149231255L);
                    }

                    var3 -= 4;
                    continue;
                }

                int var49 = (Integer.rotateRight(-231053890 ^ var1, 17) - 1500508477) * -231053889;
                if (var3 == -491978221) {
                    var49 = (Integer.rotateLeft(-1095330503 ^ var1, 10) + 477737250) * -1095330503;
                    var49 = (int)(8936332449644079951L ^ var1 ^ -8396817356772780583L);
                    var2 = Integer.reverse(var1 ^ 970731082 ^ 1216991683);
                    var3 -= 2;
                    continue;
                }
            } else {
                if (var3 == -2081849869) {
                    int var60 = (Integer.rotateLeft(1868435156 ^ var1, 16) - -2134807833) * 1868435157;
                    return;
                }

                if (var3 == -1902157687) {
                    int var59 = Integer.rotateRight(231450211 ^ var1, 4) + -1341733576;
                    var2 = Integer.reverse(var1 ^ 970731082 ^ 1216991683);
                    continue;
                }

                if (var3 == -1311181500) {
                    int var56 = Integer.rotateRight(1361672107 ^ var1, 13) + -664593168;
                    var2 = Integer.reverse(var1 ^ -1115294049 ^ 1216991683) ^ -1984843739 ^ -1984843739;
                    var56 = (Integer.rotateLeft(-422752579 ^ var1, 15) - -147183586) * -422752579;
                    var56 = (int)(2630067548436360015L ^ var1 ^ 4355124988126815534L);

                    try {
                        var3 += 3;
                        if ((-5744861995727022009L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = (int)(Integer.reverse(var1 ^ 970731082 ^ 1216991683) ^ 480158508724840101L ^ 480158508724840101L);
                    } catch (UnsupportedOperationException var8) {
                        var2 = (int)(Integer.reverse(var1 ^ 970731082 ^ 1216991683) ^ -6134343722766585669L ^ -6134343722766585669L);
                    }
                    continue;
                }
            }

            int var55 = Integer.rotateLeft(-98473528 ^ var1, 18) + 1315532403;
            var2 = (int)(Integer.reverse(var1 ^ 970731082 ^ 1216991683) ^ 8333516221524965323L ^ 8333516221524965323L);
        }
    }

    public void id_4193() {
        try {
            int var6 = 318681404;
            var6 = Integer.rotateLeft(var6 * 1992329047, 19) ^ 160936574;
            var6 = Integer.rotateLeft(System.identityHashCode(this) ^ var6, 6);
            int var7 = var6 ^ 171939179;
            if ((var7 ^ var6) != 171939179) {
                int var10000 = (415310935 ^ var6) + 280022713;
            }

            if ((675 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var12) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (this.id_4172) {
            this.id_4167 = false;
            this.id_4194();
            this.id_2690();
            List var1;
            Cls_191 var2;
            synchronized (this.id_4159) {
                var1 = List.copyOf(this.id_4161);
                var2 = this.id_0923;
            }

            synchronized (this.id_4160) {
                try {
                    this.id_4195(var1);
                    if (var2 != null) {
                        this.id_4196(var2);
                    }
                } catch (IOException var9) {
                    Moondlc.id_0872.error("Failed to persist Neuro state during shutdown", var9);
                }
            }

            Moondlc.getInstance().getEventManager().id_2585(this);
            this.id_4162.shutdownNow();

            try {
                if (!this.id_4162.awaitTermination(3085791078989212778L ^ 3085791078989212776L, TimeUnit.SECONDS)) {
                    Moondlc.id_0872.warn("Neuro trainer d".concat("id not terminate wi").concat("thin two seconds"));
                }
            } catch (InterruptedException var8) {
                Thread.currentThread().interrupt();
            }

            this.id_4172 = false;
        }
    }

    public float id_4197() {
        try {
            int var2 = -160541241;
            var2 = Integer.rotateLeft(var2 * -2131709279, 25) ^ 2111144034;
            int var3 = var2 ^ -2124469683;
            if ((var3 ^ var2) != -2124469683) {
                int var10000 = (1999732618 ^ var2) - 1193691968;
            }

            if ((833 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        Cls_191 var1 = this.id_0923;
        return var1 == null ? Float.intBitsToFloat(192321707 + 907634517) : var1.id_1081();
    }

    private static int id_4072(int var0) {
        int var1 = 2132371666;
        var1 = Integer.rotateLeft(var1 * 1783789309, 21) ^ 758284754;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -241588828;
        if ((var2 ^ var1) != -241588828) {
            int var10000 = (-1904161418 ^ var1) + -1785726477;
        }

        return Integer.reverse(var0);
    }

    private boolean id_4198(long var1) {
        int var5 = 1024026380;
        var5 = Integer.rotateLeft(var5 * -362383399, 13) ^ 1569189336;
        var5 = Integer.rotateLeft(System.identityHashCode(this) ^ var5, 11);
        var5 = (int)var1 ^ var5;
        int var6 = var5 ^ 854104132;
        if ((var6 ^ var5) != 854104132) {
            int var10000 = (266469192 ^ var5) + 847627547;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        synchronized (this.id_4159) {
            return this.id_4174 == var1 && !Thread.currentThread().isInterrupted();
        }
    }

    private void id_4166(Cls_764 var1) {
        int var2 = 1132620425;
        var2 = Integer.rotateLeft(var2 * 1365465493, 6) ^ 1425502511;
        int var3 = var2 ^ -2020553146;
        if ((var3 ^ var2) != -2020553146) {
            int var10000 = (-1005411121 ^ var2) + 1267142002;
        }

        this.id_4199(var1.id_4200());
    }

    private static void id_4201(Path var0) {
        int var1 = 1035090787;
        var1 = Integer.rotateLeft(var1 * 385773675, 18) ^ 721314651;
        int var2 = var1 ^ 1638500921;
        if ((var2 ^ var1) != 1638500921) {
            int var10000 = (1545318746 ^ var1) + -845523958;
        }

        id_4202(var0);
    }

    private void id_4203(List var1, long var2) {
        try {
            try {
                try {
                    int var18 = -1095213235;
                    var18 = Integer.rotateLeft(var18 * -1843957099, 5) ^ -1385680384;
                    var18 = Integer.rotateRight(System.identityHashCode(this) ^ var18, 3);
                    var18 = Integer.rotateLeft((int)var2 ^ var18, 17);
                    int var19 = var18 ^ -1638253941;
                    if ((var19 ^ var18) != -1638253941) {
                        int var10000 = (551708102 ^ var18) - 1062231628;
                    }

                    if ((920 & 0) != 0) {
                        throw new RuntimeException();
                    }
                } catch (RuntimeException var36) {
                    throw null;
                }

                if (!Cls_834.id_0021()) {
                    Cls_834.id_0022();
                }

                synchronized (this.id_4160) {
                    if (!this.id_4198(var2)) {
                        return;
                    }

                    this.id_4195(var1);
                }

                if (var1.size() < (2110945024 ^ 2110945120) || !this.id_4198(var2)) {
                    return;
                }

                Cls_191 var42 = Cls_191.id_3710(var1, this::id_1278);
                synchronized (this.id_4159) {
                    if (!this.id_4198(var2)) {
                        return;
                    }

                    this.id_0923 = var42;
                }

                synchronized (this.id_4160) {
                    if (this.id_4198(var2)) {
                        this.id_4196(var42);
                    }
                }

                this.id_1665(
                    String.format(
                        Locale.ROOT,
                        "Neuro: trening zakończony — %d pró".concat("bek, loss %.5f, pewność %.0f%%."),
                        var42.id_3670(),
                        var42.id_3721(),
                        var42.id_3687() * Float.intBitsToFloat(-2107471805 - 1067092035)
                    )
                );
            } catch (CancellationException var39) {
                Moondlc.id_0872.info("Neuro train".concat("ing cancelled"));
            } catch (Exception var40) {
                Moondlc.id_0872.error("Neuro training or persistence failed", var40);
                this.id_4204("Neuro: trening ni".concat("e powiódł się. Szc").concat("zegóły zapisano w").concat(" logu klienta."));
            }
        } finally {
            synchronized (this.id_4159) {
                if (this.id_4174 == var2) {
                    this.id_4169 = false;
                    this.id_4181 = null;
                }
            }
        }
    }

    public int id_0926() {
        return this.id_0670;
    }

    private void id_1665(String var1) {
        try {
            int var2 = 1418801030;
            var2 = Integer.rotateLeft(var2 * 1317722717, 12) ^ -253052951;
            var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 23);
            int var3 = var2 ^ 1764715531;
            if ((var3 ^ var2) != 1764715531) {
                int var10000 = (1035879309 ^ var2) - -1067299586;
            }

            if ((264 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (mc != null) {
            mc.execute(() -> id_2825(var1));
        }
    }

    private void id_1278(int var1, float var2) {
        int var3 = 655653724;
        var3 = Integer.rotateLeft(var3 * 1862156605, 21) ^ 290039423;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var2) ^ var3, 10);
        int var4 = var3 ^ 2088235353;
        if ((var4 ^ var3) != 2088235353) {
            int var10000 = (1533250053 ^ var3) - -152437370;
        }

        this.id_4170 = var1;
        this.id_4171 = var2;
    }

    private static int id_4205(int var0) {
        int var1 = -369189026;
        var1 = Integer.rotateLeft(var1 * 263863429, 23) ^ -967651427;
        int var2 = var1 ^ -315552128;
        if ((var2 ^ var1) != -315552128) {
            int var10000 = (80712158 ^ var1) - -1810825929;
        }

        return Integer.reverse(var0);
    }

    private static void id_4206(Cls_209 var0) {
        int var1 = -502214692;
        var1 = Integer.rotateLeft(var1 * 1264469335, 9) ^ -971763108;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1112538987;
        if ((var2 ^ var1) != 1112538987) {
            int var10000 = (-1604374345 ^ var1) + -922683982;
        }

        var0.id_1436();
    }

    private void id_4204(String var1) {
        try {
            int var2 = -828859022;
            var2 = Integer.rotateLeft(var2 * -1724077985, 19) ^ 1156598094;
            var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 15);
            int var3 = var2 ^ 1398722195;
            if ((var3 ^ var2) != 1398722195) {
                int var10000 = (-1647946783 ^ var2) + 1020685117;
            }

            if ((328 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (mc != null) {
            mc.execute(() -> id_4188(var1));
        }
    }

    public String id_4207() {
        int var4 = -480983253;
        var4 = Integer.rotateLeft(var4 * -2022242679, 25) ^ -970356583;
        var4 = System.identityHashCode(this) ^ var4;
        int var5 = var4 ^ -609762419;
        if ((var5 ^ var4) != -609762419) {
            int var10000 = (955450534 ^ var4) - -98909472;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        Cls_130(this);
        this.id_4167 = false;
        this.id_4194();
        id_3532(this);
        this.id_1371();
        synchronized (this.id_4159) {
            id_4208(this.id_4161);
            this.id_4175 = 0L;
            this.id_4176 = 0;
            this.id_0923 = null;
            this.id_4174++;
        }

        synchronized (this.id_4160) {
            id_4202(this.Cls_762);
            id_4209(this.Cls_577);
            id_4201(id_4189(this.Cls_762));
            id_4202(id_4190(this.Cls_577));
        }

        return "Neuro: datas".concat("et i model zos").concat("tały wyczyszczone.");
    }

    private static String[] c3g69zaktw4(String var0) {
        return var0.split("\b\u000f", -1);
    }

    private static void id_4210(Cls_209 var0) {
        int var1 = Cls_660.id_4187(-581957770);
        int var2 = var1 ^ 1604233524;
        if ((var2 ^ var1) != 1604233524) {
            int var10000 = Integer.rotateRight(-2100384190 ^ var1, 3) + -614155975;
        }

        var0.id_1436();
    }

    private static String id_2412(String var0, int var1, int var2, int var3) {
        int var6 = Cls_660.id_4187(1641295723);
        var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 2);
        var6 = var2 ^ var6;
        int var7 = var6 ^ -195222749;
        if ((var7 ^ var6) != -195222749) {
            int var10000 = Integer.rotateLeft(-1786180536 ^ var6, 5) + 536222707;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 2015282928 ^ var2 - var5) + id_4184, 15) ^ id_4183 + var5 * 1513433581);
        }

        return new String(var4);
    }

    private static void Cls_658(Cls_209 var0) {
        int var1 = -954535663;
        var1 = Integer.rotateLeft(var1 * 1058257261, 14) ^ 1216659239;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 8);
        int var2 = var1 ^ -2042997122;
        if ((var2 ^ var1) != -2042997122) {
            int var10000 = (1092659055 ^ var1) + 1354889954;
        }

        var0.id_4211();
    }

    public String id_4177() {
        try {
            int var6 = 1286495066;
            var6 = Integer.rotateLeft(var6 * -882862607, 24) ^ -645531058;
            int var7 = var6 ^ -1222739042;
            if ((var7 ^ var6) != -1222739042) {
                int var10000 = (-72343356 ^ var6) + 1591785663;
            }

            if ((886 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        if (!id_4212()) {
            Cls_834.id_0022();
            throw null;
        }

        this.id_1436();
        if (!this.id_4167) {
            return "Neuro: nagrywanie nie jest aktywne.";
        }

        this.id_4167 = false;
        this.id_1371();
        List var1;
        synchronized (this.id_4159) {
            var1 = List.copyOf(this.id_4161);
            long var2 = ++this.id_4174;
            this.id_4169 = var1.size() >= -2122491262 - -2122491358;
            this.id_4170 = 0;
            this.id_4171 = id_4213(Integer.rotateLeft(-1118508575 ^ 1297410558, 26));
            this.id_4181 = this.id_4162.submit(() -> this.id_4214(var1, var2));
        }

        return var1.size() < (Integer.reverse(-1370688737) ^ -120638955)
            ? "Neuro: zapisano " + var1.size() + " próbek, ale potrzeba co najmniej 96. Nagraj dłuższą walkę."
            : "Neuro: zapisano " + var1.size() + " próbek z " + this.id_4176 + " ataków. Trening działa w tle.";
    }

    public String id_4215() {
        int var2 = Cls_660.id_4187(1552118801);
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 1875685088;
        if ((var3 ^ var2) != 1875685088) {
            int var10000 = (Integer.rotateLeft(860871409 ^ var2, 9) + 990454378) * 860871409;
            var10000 = (int)(-1009522321270707377L ^ var2 ^ 1506598223814872619L);
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        id_4216(this);
        this.id_2690();
        this.id_4194();
        AuraModule var1 = AuraModule.id_4217();
        if (var1.id_0007()) {
            var1.id_1384(false, false);
        }

        id_4218(this);
        this.id_4176 = 0;
        this.id_1163 = false;
        this.id_4167 = true;
        return "Neuro: recording ręcznej walki rozpoczęty. Walcz normalnie; dane zapiszą się po .neuro stop.";
    }

    private static CallSite tj6g7vjnit(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ n2v3g98ja ^ var1.hashCode()) + var5 + hkqtz2xmwq6f + var8 ^ n2v3g98ja, 5) + hkqtz2xmwq6f
                );
            }

            String[] var9 = c3g69zaktw4(new String(var7));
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

    private void id_4214(List var1, long var2) {
        int var4 = 1847627441;
        var4 = Integer.rotateLeft(var4 * -874947371, 11) ^ 463485823;
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 28);
        var4 = Integer.rotateLeft((int)var2 ^ var4, 13);
        int var5 = var4 ^ -1539859873;
        if ((var5 ^ var4) != -1539859873) {
            int var10000 = (-904456978 ^ var4) - -398962372;
        }

        this.id_4203(var1, var2);
    }

    private static CallSite id_4219(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1288406013;
            var15 = Integer.rotateLeft(var15 * 145065011, 13) ^ 153564176;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 9);
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 9);
            int var16 = var15 ^ -942238370;
            if ((var16 ^ var15) != -942238370) {
                int var10000 = (-1961027933 ^ var15) - -377846528;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_0481 ^ var1.hashCode() ^ var5 + id_4185 ^ var8 * -1461155603 ^ id_0481, 18) ^ id_4185);
            }

            String[] var9 = id_1604(new String(var7));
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

    public void id_4192() {
        try {
            int var3 = 381155599;
            var3 = Integer.rotateLeft(var3 * -1413605741, 19) ^ -332873090;
            var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 19);
            int var4 = var3 ^ -1950952667;
            if ((var4 ^ var3) != -1950952667) {
                int var10000 = (-1660868054 ^ var3) + 597169169;
            }

            if ((741 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        synchronized (this.id_4159) {
            if (!this.id_4172) {
                this.id_4182 = Cls_586.id_2782.toPath().resolve(id_2412("㥧抟䲚뚲\ue0da", id_4220(1787807047) ^ -566478391, -744795980 ^ -577700357, 1992163625 - 841821458));
                this.Cls_762 = this.id_4182
                    .resolve("combat-sa".concat(id_2412("鞣챍\ue244ᡢ丁摏騲뀯\ue6d5", 405453962 - -846230345, id_4191(789772602) ^ 1878891492, -758027759 + 1908369926)));
                this.Cls_577 = this.id_4182
                    .resolve(
                        id_4221(
                            id_2412(
                                "幯ց⮏통蟕귛叠秶⽘픫לּ",
                                id_4072(-1949492182) ^ 1522574884,
                                Integer.rotateLeft(1549563089 ^ -1367615048, 7),
                                Integer.rotateLeft(1298613009 ^ 1825533336, 23)
                            ),
                            id_2412("䪉ᅻ㽧씊錿뤬䜒", -2043104769 ^ -523984442, id_4205(1099819825) ^ -22206317, Integer.reverse(847435332) ^ 1727763803)
                        )
                    );
                Cls_658(this);
                id_4222(Moondlc.getInstance().getEventManager(), this);
                this.id_4172 = true;
            }
        }
    }

    public static Cls_209 id_4223() {
        int var0 = -938693523;
        var0 = Integer.rotateLeft(var0 * -1593625451, 19) ^ 277875771;
        int var1 = var0 ^ 1415066436;
        if ((var1 ^ var0) != 1415066436) {
            int var10000 = (-1672175831 ^ var0) - 1774618687;
        }

        return INSTANCE;
    }

    private static Thread id_4163(Runnable var0) {
        Thread var2 = null;
        int var5 = 0;
        int var3 = -1825914767;
        var3 = Integer.rotateLeft(var3 * 1246167223, 15) ^ 2140175734;
        int var4 = -1805140508 + var3 ^ 1492181602 ^ 1492181602;

        while (true) {
            var5 = var4 - var3;
            switch (var5 & 7) {
                case 0:
                    if (var5 == -2099264656) {
                        int var61 = (Integer.rotateRight(1213308947 ^ var3, 12) + -968883832) * 1213308947;
                        var4 = -118387091 + var3;
                        var61 = Integer.rotateLeft(1728985000 ^ var3, 15) + 2132171923;
                        var4 = -1805140508 + var3 + -1200793722 - -1200793722;
                        var61 = Integer.rotateLeft(2083841420 ^ var3, 18) - 247819055;
                        var5 -= 5;
                        continue;
                    }

                    if (var5 == -1902231720) {
                        int var60 = (Integer.rotateLeft(-70567496 ^ var3, 18) + -2114347901) * -70567495;

                        try {
                            var5 -= 5;
                            var4 = -1805140508 + var3 ^ 1005103159 ^ 1005103159;
                        } catch (IllegalArgumentException var11) {
                            var4 = (int)(-1805140508 + var3 ^ -621869020061504470L ^ -621869020061504470L);
                        }

                        var5++;
                        continue;
                    }

                    if (var5 == -664023584) {
                        int var58 = Integer.rotateLeft(-1160233024 ^ var3, 10) + -1534240901;
                        var4 = -1465029317 + var3 ^ -458364618 ^ -458364618;
                        var58 = Integer.rotateLeft(981125024 ^ var3, 10) + 423349147;

                        try {
                            if ((-374783387443154233L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = -1805140508 + var3 ^ 1036170775 ^ 1036170775;
                        } catch (UnsupportedOperationException var6) {
                            var4 = Integer.reverse(Integer.reverse(-1805140508 + var3));
                        }

                        var5 -= 4;
                        continue;
                    }
                    break;
                case 1:
                    if (var5 == 1818863721) {
                        int var54 = Integer.rotateRight(4146375 ^ var3, 3) - 201782100;
                        Thread var1 = new Thread(var0, "moondlc-".concat("neuro-trainer"));
                        var1.setDaemon(true);
                        var1.setUncaughtExceptionHandler(Cls_209::id_4224);
                        var2 = var1;
                        var4 = Integer.reverse(Integer.reverse(-1340036290 + var3));
                        var54 = (Integer.rotateLeft(1584488181 ^ var3, 14) - 1947737830) * 1584488181;
                        var54 = (int)(-7150607040881824945L ^ var3 ^ 2080807176304628822L);
                        var4 = 918204711 + var3 ^ -1545428555 ^ -1545428555;
                        var5 += 2;
                        continue;
                    }
                    break;
                case 2:
                    if (var5 == 1161881082) {
                        int var53 = (Integer.rotateRight(1476972186 ^ var3, 14) + -1385258015) * 1476972187;

                        try {
                            var5--;
                            if ((4476380514636024969L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = -1805140508 + var3;
                        } catch (NoSuchElementException var10) {
                            var4 = -1805140508 + var3;
                        }

                        var5 -= 5;
                        continue;
                    }
                    break;
                case 3:
                    if (var5 == -227274837) {
                        int var51 = (Integer.rotateLeft(702640569 ^ var3, 8) + 380265634) * 702640569;
                        var51 = (int)(-1489601293032559793L ^ var3 ^ 4789722352167975798L);

                        try {
                            if ((7585013675498070783L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = Integer.reverse(Integer.reverse(-1805140508 + var3));
                        } catch (UnsupportedOperationException var7) {
                            var4 = -1805140508 + var3 ^ 1605226672 ^ 1605226672;
                        }

                        var5 += 4;
                        continue;
                    }
                    break;
                case 4:
                    if (var5 == 877003548) {
                        int var48 = (Integer.rotateRight(-303752929 ^ var3, 16) - -753161732) * -303752929;
                        var48 = (int)(4571217658913604647L ^ var3 ^ -8571667716196674767L);
                        var4 = (int)(-2108488264 + var3 ^ -5064708839129742495L ^ -5064708839129742495L);
                        var48 = (int)(-8750626939411302482L ^ var3 ^ -927063768465497906L);
                        var4 = -1805140508 + var3 + -22410815 - -22410815;
                        var5 -= 4;
                        continue;
                    }

                    if (var5 == -1805140508) {
                        int var45 = (Integer.rotateLeft(1180780825 ^ var3, 11) + -1977255614) * 1180780825;
                        var45 = (int)(-8875496298144011441L ^ var3 ^ 3690844043089585270L);
                        if (!Cls_834.id_0025()) {
                            var4 = Integer.reverse(Integer.reverse(1818863721 + var3));
                            var5--;
                        } else {
                            var4 = 1793150639 + var3 + 635481660 - 635481660;
                            var45 = Integer.rotateLeft(-599423904 ^ var3, 14) + -1329027365;
                            var5 += 2;
                        }
                        continue;
                    }
                    break;
                case 5:
                    if (var5 == 1734324253) {
                        int var42 = Integer.rotateRight(-879442193 ^ var3, 12) - -1419659732;
                        var4 = -935299497 + var3;
                        var42 = (Integer.rotateLeft(494677520 ^ var3, 6) + -1771621589) * 494677521;
                        var42 = (int)(-1138335838828185526L ^ var3 ^ 6799076073934048694L);
                        var4 = -1805140508 + var3 + -1633483149 - -1633483149;
                        var5 += 5;
                        continue;
                    }

                    if (var5 == -1435375243) {
                        int var41 = (Integer.rotateRight(385540342 ^ var3, 5) - -859906811) * 385540343;

                        try {
                            var5 += 4;
                            var4 = (int)(-1805140508 + var3 ^ 711312674582366075L ^ 711312674582366075L);
                        } catch (IllegalStateException var9) {
                            var4 = Integer.reverse(Integer.reverse(-1805140508 + var3));
                        }
                        continue;
                    }

                    if (var5 == 1855444357) {
                        int var37 = (Integer.rotateLeft(-648712015 ^ var3, 14) + 1438008490) * -648712015;
                        var37 = (int)(2010820452189268815L ^ var3 ^ 4641103564464822814L);
                        var4 = Integer.reverse(Integer.reverse(-1479050263 + var3));
                        var37 = (Integer.rotateRight(1471971902 ^ var3, 13) - -1540266819) * 1471971903;
                        var37 = (int)(-3669956491054314064L ^ var3 ^ -7387926967556360206L);
                        var4 = Integer.reverse(Integer.reverse(-1805140508 + var3));
                        continue;
                    }
                    break;
                case 6:
                    if (var5 == -2052951850) {
                        int var34 = (Integer.rotateRight(402428506 ^ var3, 5) + -336373727) * 402428507;
                        var4 = -1583821719 + var3 + -1387671562 - -1387671562;
                        var34 = Integer.rotateLeft(3524801 ^ var3, 3) + 182513306;
                        var34 = (int)(-4429458475309536433L ^ var3 ^ 3497189259112622303L);

                        try {
                            var5 -= 2;
                            if ((-856864541786798945L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = -1805140508 + var3 ^ -830147646 ^ -830147646;
                        } catch (IllegalArgumentException var8) {
                            var4 = -1805140508 + var3 ^ 1397729558 ^ 1397729558;
                        }

                        var5 += 5;
                        continue;
                    }
                    break;
                case 7:
                    if (var5 == 374228023) {
                        int var33 = (Integer.rotateLeft(451449456 ^ var3, 6) + 1183275723) * 451449457;
                        var4 = (int)(-1805140508 + var3 ^ -5458641230334641087L ^ -5458641230334641087L);
                        continue;
                    }

                    if (var5 == 918204711) {
                        return var2;
                    }

                    if (var5 == 1793150639) {
                        int var10000 = (Integer.rotateRight(-1739824034 ^ var3, 6) - 1973274269) * -1739824033;
                        throw null;
                    }
            }

            int var57 = Integer.rotateRight(-1888942717 ^ var3, 4) + 1645562392;
            var4 = -1805140508 + var3 ^ -918938841 ^ -918938841;
        }
    }

    private void id_4164(Cls_024 var1) {
        int var2 = 1359251543;
        var2 = Integer.rotateLeft(var2 * -229597975, 19) ^ 902283253;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -557228373;
        if ((var3 ^ var2) != -557228373) {
            int var10000 = (-1882335492 ^ var2) + -70382716;
        }

        this.id_4225();
    }

    public String id_0005() {
        int var5 = 835287084;
        var5 = Integer.rotateLeft(var5 * 500797055, 18) ^ 1168309935;
        int var6 = var5 ^ 241686425;
        if ((var6 ^ var5) != 241686425) {
            int var10000 = (1068412853 ^ var5) - -788050498;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        id_4226(this);
        Cls_191 var1 = this.id_0923;
        int var2;
        synchronized (this.id_4159) {
            var2 = this.id_4161.size();
        }

        String var8 = this.id_4167 ? "record" : (this.id_4168 ? "play" : (this.id_4169 ? "training" : "idle"));
        if (var1 == null) {
            String var4 = this.id_4169 ? ", epoka=" + this.id_4170 + (Float.isFinite(this.id_4171) ? String.format(Locale.ROOT, ", loss=%.5f", this.id_4171) : "") : "";
            return "Neuro: tryb=" + var8 + ", próbki=" + var2 + ", model=brak" + var4 + ".";
        } else {
            Locale var10 = Locale.ROOT;
            String var10001 = "Neuro: tryb=%s, próbki=%d".concat(", model=%d próbek/%d epo").concat("k, loss=%.5f, pewność=%.0f%%.");
            Object[] var10002 = new Object[Integer.rotateLeft(-1452898385 ^ -1452898401, 29)];
            var10002[0] = var8;
            var10002[1] = var2;
            var10002[2] = var1.id_3670();
            var10002[3] = var1.id_3722();
            var10002[4] = var1.id_3721();
            var10002[5] = var1.id_3687() * Float.intBitsToFloat(Integer.reverse(684858210) ^ 68176660);
            return String.format(var10, var10001, var10002);
        }
    }

    public String id_4227() {
        try {
            int var1 = 12213555;
            var1 = Integer.rotateLeft(var1 * -114784725, 11) ^ -2016184945;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 10);
            int var2 = var1 ^ -150436547;
            if ((var2 ^ var1) != -150436547) {
                int var10000 = (-139274226 ^ var1) + 643341636;
            }

            if ((933 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        id_4210(this);
        if (this.id_4167) {
            return this.id_4177();
        } else if (this.id_4168) {
            Cls_431(this);
            return "Neuro: odtwarza".concat("nie zatrzymane.");
        } else if (this.id_4169) {
            this.id_2690();
            return id_2412("쓶鼮넫䬃ᵫ㜭줊\ue349떢來憘㯠췲\ue7c8빢倯", -1758562332 + 1404768021, id_4228(-1896574926) ^ -1557864451, 1844316447 ^ 2093450477)
                .concat(id_2412("헐踶ꀥ娂\u0c74♳\ud842\uf25a꒠廑烟⫤\udcfa\uf6d2꼲", id_4186(-15029589 ^ -963950902, 22), 1356701330 - 1002835579, 1236842964 ^ 1485911078))
                .concat("chczasowy model")
                .concat(" pozostał bez zmian.");
        } else {
            return "Neuro: żaden tr".concat("yb nie jest aktywny.");
        }
    }

    public String id_4229() {
        int var2 = 96640150;
        var2 = Integer.rotateLeft(var2 * 300127023, 10) ^ 649036241;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 23);
        int var3 = var2 ^ -1467294318;
        if ((var3 ^ var2) != -1467294318) {
            int var10000 = (-1387773692 ^ var2) - 1873166238;
        }

        id_4206(this);
        if (this.id_4167) {
            return "Neuro: najpierw zakończ nagrywanie komendą .neuro stop.";
        }

        if (this.id_4169) {
            return "Neuro: trening nadal trwa (epoka " + this.id_4170 + ").";
        }

        if (this.id_0923 == null) {
            return "Neuro: brak wytrenowanego modelu. Użyj .neuro record, walcz i wpisz .neuro stop.";
        }

        AuraModule var1 = AuraModule.id_4217();
        id_4230(var1.id_4231);
        this.id_4173 = !var1.id_0007();
        if (this.id_4173) {
            id_2743(var1, true, false);
        }

        this.id_4168 = true;
        return id_4232(
            Locale.ROOT,
            "Neuro: odtwarzanie aktywne (%".concat("d próbek, pewność %.0f%%)."),
            new Object[]{Cls_551(this.id_0923), this.id_0923.id_3687() * Float.intBitsToFloat(Integer.reverse(-1651868032) ^ 1136021945)}
        );
    }

    public boolean id_4233(float[] var1, float[] var2, float[] var3) {
        int var5 = Cls_660.id_4187(2081431794);
        var5 = Integer.rotateRight(System.identityHashCode(this) ^ var5, 5);
        var5 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var5, 9);
        int var6 = var5 ^ -963886543;
        if ((var6 ^ var5) != -963886543) {
            int var10000 = Integer.rotateRight(-1164156221 ^ var5, 10) + -1655860008;
        }

        Cls_191 var4 = this.id_0923;
        if (this.id_4168 && var4 != null) {
            var4.id_3709(var1, var2, var3);
            return Float.isFinite(var3[0]) && Float.isFinite(var3[1]);
        }

        int var9 = 0;
        if (Cls_834.id_0661() == 0) {
            var9 = 0 ^ 3197;
        }

        return var9 != 0;
    }

    public float id_4234() {
        int var2 = Cls_660.id_4187(-1828286390);
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 12);
        int var3 = var2 ^ -167124200;
        if ((var3 ^ var2) != -167124200) {
            int var10000 = (Integer.rotateRight(1695511378 ^ var2, 15) + 1094489641) * 1695511379;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        Cls_191 var1 = this.id_0923;
        return var1 == null ? Float.intBitsToFloat(Integer.rotateLeft(-2146990488 ^ 1611106027, 23)) : var1.id_3720();
    }

    public boolean id_4235() {
        int var1 = 1095726908;
        var1 = Integer.rotateLeft(var1 * -1281346827, 20) ^ 508295784;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1246086921;
        if ((var2 ^ var1) != 1246086921) {
            int var10000 = (185249845 ^ var1) - -1754580429;
        }

        return this.id_4168;
    }

    private class_1309 id_4236() {
        try {
            int var16 = 1888160462;
            var16 = Integer.rotateLeft(var16 * 1529295365, 28) ^ -1229878872;
            var16 = Integer.rotateLeft(System.identityHashCode(this) ^ var16, 16);
            int var17 = var16 ^ 1563252220;
            if ((var17 ^ var16) != 1563252220) {
                int var10000 = (765878066 ^ var16) - 847087995;
            }

            if ((187 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var18) {
            throw null;
        }

        if (mc.field_1765 instanceof class_3966 var1 && var1.method_17782() instanceof class_1309 var2 && this.id_4237(var2)) {
            return var2;
        } else {
            class_746 var19 = mc.field_1724;
            class_1309 var20 = null;
            double var22 = Double.longBitsToDouble(5608817186748703323L ^ 3613722551823573595L);

            for (class_1297 var6 : mc.field_1687.method_18112()) {
                if (var6 instanceof class_1309 var7 && this.id_4237(var7)) {
                    class_243 var8 = var7.method_5829().method_1005();
                    double var9 = var19.method_33571().method_1025(var8);
                    if (!(var9 > Double.longBitsToDouble(-1674990309014950722L ^ -6300187126324450114L))) {
                        Cls_772 var11 = id_0406.id_3326(var8);
                        float var12 = Math.abs(id_0406.id_1475(var19.method_36454(), var11.id_0036()));
                        float var13 = Math.abs(var11.id_0029() - var19.method_36455());
                        if (!(var12 > Float.intBitsToFloat(Integer.rotateLeft(1661469414 ^ 1124598371, 23)))
                            && !(var13 > Float.intBitsToFloat(1057353846 ^ 2103046262))) {
                            double var14 = var12
                                + var13 * Double.longBitsToDouble(-1204381201914481348L ^ -3411278581964002138L)
                                + Math.sqrt(var9) * Double.longBitsToDouble(3239013364884033728L ^ 1379560644923209382L);
                            if (var14 < var22) {
                                var22 = var14;
                                var20 = var7;
                            }
                        }
                    }
                }
            }

            return var20;
        }
    }

    private void id_4238() {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (AuraModule.id_4217().id_0007()) {
                this.id_4239();
                if (!this.id_1163) {
                    this.id_1163 = true;
                    id_0847.id_4240(class_2561.method_30163("Neuro: nagrywanie wstrzymane, ponieważ Aura jest włączona."));
                }
            } else {
                class_1309 var1 = this.id_4177 > 0 && this.id_4237(this.id_4178) ? this.id_4178 : this.id_4236();
                if (var1 == null) {
                    this.id_4239();
                } else {
                    class_746 var2 = mc.field_1724;
                    float var3 = var2.method_36454();
                    float var4 = var2.method_36455();
                    float var5 = this.id_2253 ? class_3532.method_15393(var3 - this.Cls_718) : 0.0F;
                    float var6 = this.id_2253 ? var4 - this.id_4180 : 0.0F;
                    if (this.id_2253
                        && this.id_4179 == var1.method_5628()
                        && Float.isFinite(var5)
                        && Float.isFinite(var6)
                        && Math.abs(var5) <= 120.0F
                        && Math.abs(var6) <= 90.0F) {
                        Cls_505 var7 = new Cls_505((float[])this.id_3381.clone(), id_4241.id_4242(var5), id_4241.id_4243(var6));
                        if (this.id_4177 > 0 && this.id_4178 == var1) {
                            this.id_4244(var7);
                        } else {
                            this.id_4245(var1.method_5628(), var7);
                        }
                    }

                    Cls_772 var9 = new Cls_772(var3, var4);
                    Cls_772 var8 = id_0406.id_3326(var1.method_5829().method_1005());
                    id_4241.id_1822(this.Cls_222, var2, var1, var9, var8, var5, var6, this.id_0670, var2.method_7261(0.0F) >= 0.9F);
                    System.arraycopy(this.Cls_222, 0, this.id_3381, 0, 22);
                    this.id_4179 = var1.method_5628();
                    this.Cls_718 = var3;
                    this.id_4180 = var4;
                    this.id_2253 = true;
                    if (this.id_4177 > 0) {
                        this.id_4177--;
                        if (this.id_4177 == 0) {
                            this.id_4178 = null;
                        }
                    }
                }
            }
        }
    }

    private void id_4199(class_1297 var1) {
        try {
            int var5 = 586054953;
            var5 = Integer.rotateLeft(var5 * -1203148557, 22) ^ 1047449416;
            var5 = System.identityHashCode(this) ^ var5;
            var5 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var5;
            int var6 = var5 ^ -1373449650;
            if ((var6 ^ var5) != -1373449650) {
                int var10000 = (-1932742809 ^ var5) - -1560888329;
            }

            if ((443 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (var1 instanceof class_1309 var2 && mc.field_1724 != null) {
            if (this.id_4168) {
                this.id_0670 = 0;
            }

            if (this.id_4167 && !AuraModule.id_4217().id_0007()) {
                this.id_0670 = 0;
                this.id_4178 = var2;
                this.id_4177 = -1716921448 - -1716921474;
                this.id_4176++;

                for (id_4246 var4 : (Iterable<id_4246>)this.id_1352) {
                    if (var4.id_4247 == var2.method_5628()) {
                        this.id_4244(var4.Cls_210);
                    }
                }

                this.id_1352.clear();
            }
        }
    }

    private boolean id_4237(class_1309 var1) {
        int var2 = 742784851;
        var2 = Integer.rotateLeft(var2 * -1323322367, 7) ^ 1193854479;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 13);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1302716008;
        if ((var3 ^ var2) != 1302716008) {
            int var10000 = (1642078523 ^ var2) - 848221910;
        }

        int var7 = var1 != null
                && var1 != mc.field_1724
                && var1.method_5805()
                && !var1.method_7325()
                && var1.method_37908() == mc.field_1687
                && mc.field_1724.method_5858(var1) <= Double.longBitsToDouble(-7002266441692758378L ^ -2413098421402222954L)
            ? 1
            : 0;
        if (Cls_834.id_0661() == 0) {
            var7 ^= 49204;
        }

        return var7 != 0;
    }

    private void id_4244(Cls_505 var1) {
        int var6 = 1870587288;
        var6 = Integer.rotateLeft(var6 * -2110245705, 11) ^ 1731556062;
        var6 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var6;
        int var7 = var6 ^ 348657354;
        if ((var7 ^ var6) != 348657354) {
            int var10000 = (2075587410 ^ var6) - 107687323;
        }

        if (!(Math.abs(var1.id_3715()) < Float.intBitsToFloat(Integer.rotateLeft(-1028265925 ^ -997116337, 23)))
            || !(Math.abs(var1.id_3716()) < Float.intBitsToFloat(-2093302477 - 1228384964))
            || ThreadLocalRandom.current().nextInt(3) == 0) {
            synchronized (this.id_4159) {
                this.id_4175++;
                if (this.id_4161.size() < 1957393123 - 1957293123) {
                    this.id_4161.add(var1);
                } else {
                    long var3 = ThreadLocalRandom.current().nextLong(this.id_4175);
                    if (var3 < (-3519750416872102704L ^ -3519750416872005008L)) {
                        this.id_4161.set((int)var3, var1);
                    }
                }
            }
        }
    }

    private void id_4245(int var1, Cls_505 var2) {
        int var5 = 0;
        int var3 = -1222748320;
        var3 = Integer.rotateLeft(var3 * -1227019881, 18) ^ -1527668143;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = var1 ^ var3;
        int var4 = Integer.reverse(Integer.reverse(-271205282 * -1156299559 + 1104961417 ^ var3));

        while (true) {
            var5 = ((var4 ^ var3) - 1104961417) * -1790444695;
            switch (var5 & 7) {
                case 0:
                    if (var5 == 387915368) {
                        int var75 = (Integer.rotateLeft(-957348739 ^ var3, 11) - 460204638) * -957348739;
                        var75 = (int)(306994917137509199L ^ var3 ^ -6201312538429643436L);
                        var4 = -115121434 * -1156299559 + 1104961417 ^ var3;
                        var75 = Integer.rotateLeft(1240998988 ^ var3, 12) - -110492561;
                        var4 = (int)(-271205282 * -1156299559 + 1104961417 ^ var3 ^ 7174213020759883330L ^ 7174213020759883330L);
                        continue;
                    }

                    if (var5 == 1164751696) {
                        int var73 = Integer.rotateRight(-1270972222 ^ var3, 9) + -672188743;
                        var4 = 1867238934 * -1156299559 + 1104961417 ^ var3 ^ 347721311 ^ 347721311;
                        var73 = Integer.rotateLeft(11663276 ^ var3, 3) - 434806031;

                        try {
                            if ((-7144448387698196745L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = -271205282 * -1156299559 + 1104961417 ^ var3 ^ -2111785999 ^ -2111785999;
                        } catch (IllegalArgumentException var7) {
                            var4 = -271205282 * -1156299559 + 1104961417 ^ var3;
                        }

                        var5 -= 2;
                        continue;
                    }

                    int var69 = (Integer.rotateRight(339653810 ^ var3, 5) + 2012577993) * 339653811;
                    if (var5 == 184313872) {
                        var69 = Integer.rotateLeft(-1675507327 ^ var3, 6) + -327875110;
                        var69 = (int)(6814904718961470287L ^ var3 ^ 3605275650169573623L);
                        this.id_1352.addLast(new id_4246(var1, var2));
                        return;
                    }
                    break;
                case 1:
                    if (var5 == -1333879327) {
                        int var66 = Integer.rotateRight(898614819 ^ var3, 9) + -2134467208;
                        var4 = Integer.reverse(Integer.reverse(-165562056 * -1156299559 + 1104961417 ^ var3));
                        var66 = (Integer.rotateLeft(-1740372620 ^ var3, 6) - 1956268103) * -1740372619;
                        var4 = (int)(119024658 * -1156299559 + 1104961417 ^ var3 ^ 2153021464541549641L ^ 2153021464541549641L);
                        var66 = (Integer.rotateRight(-988764457 ^ var3, 11) - -513682620) * -988764457;
                        var4 = (int)(-271205282 * -1156299559 + 1104961417 ^ var3 ^ -4797250970877017097L ^ -4797250970877017097L);
                        var5 += 3;
                        continue;
                    }
                    break;
                case 2:
                    if (var5 == 909724330) {
                        int var62 = Integer.rotateLeft(-1580868320 ^ var3, 7) + -1689033189;
                        var4 = (-2029478575 * -1156299559 + 1104961417 ^ var3) + 190116911 - 190116911;
                        var62 = (Integer.rotateLeft(-1049528875 ^ var3, 11) - 1897587718) * -1049528875;
                        var62 = (int)(271302192719522639L ^ var3 ^ 5377442103539903062L);
                        var4 = -271205282 * -1156299559 + 1104961417 ^ var3;
                        var62 = (Integer.rotateLeft(-1510839280 ^ var3, 7) + 481867051) * -1510839279;
                        var5 += 3;
                        continue;
                    }
                    break;
                case 4:
                    if (var5 == 1732612796) {
                        int var59 = (Integer.rotateLeft(1621428661 ^ var3, 15) - -1202074586) * 1621428661;
                        var59 = (int)(-6766755711875224753L ^ var3 ^ -5593326588734674434L);
                        var4 = (-173482896 * -1156299559 + 1104961417 ^ var3) + 1198419935 - 1198419935;
                        var59 = (Integer.rotateRight(1405418198 ^ var3, 13) - 691535653) * 1405418199;

                        try {
                            var5 += 3;
                            if ((-885989350004944553L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = Integer.reverse(Integer.reverse(-271205282 * -1156299559 + 1104961417 ^ var3));
                        } catch (ArithmeticException var8) {
                            var4 = -271205282 * -1156299559 + 1104961417 ^ var3 ^ 2010609457 ^ 2010609457;
                        }
                        continue;
                    }

                    if (var5 == -1935825076) {
                        int var57 = (Integer.rotateRight(-2122834053 ^ var3, 3) + -1310101728) * -2122834053;
                        var4 = Integer.reverse(Integer.reverse(-1396159796 * -1156299559 + 1104961417 ^ var3));
                        var57 = (Integer.rotateRight(232413495 ^ var3, 4) - -1311871772) * 232413495;
                        var4 = -271205282 * -1156299559 + 1104961417 ^ var3 ^ 1659219634 ^ 1659219634;
                        var5 -= 4;
                        continue;
                    }
                    break;
                case 5:
                    if (var5 == 2087662581) {
                        int var54 = (Integer.rotateLeft(-24328039 ^ var3, 18) + -680924734) * -24328039;
                        var54 = (int)(4341019946060671823L ^ var3 ^ 3474671260975879597L);
                        var4 = (-271205282 * -1156299559 + 1104961417 ^ var3) + 1844487482 - 1844487482;
                        var54 = Integer.rotateRight(1007505359 ^ var3, 10) - 1241139532;
                        var5 -= 2;
                        continue;
                    }

                    if (var5 == 377493557) {
                        int var51 = (Integer.rotateLeft(-802311303 ^ var3, 13) + 971397858) * -802311303;
                        var51 = (int)(1341823392542944079L ^ var3 ^ -4037332917478127377L);
                        this.id_1352.removeFirst();
                        var4 = Integer.reverse(Integer.reverse(-1126606274 * -1156299559 + 1104961417 ^ var3));
                        var51 = (Integer.rotateRight(1318279935 ^ var3, 12) - -2009750500) * 1318279935;
                        var4 = 184313872 * -1156299559 + 1104961417 ^ var3 ^ 542487545 ^ 542487545;
                        var5 += 4;
                        continue;
                    }
                    break;
                case 6:
                    if (var5 == -1912176130) {
                        int var49 = (Integer.rotateLeft(2105792440 ^ var3, 18) + 928300675) * 2105792441;
                        var4 = 1290826959 * -1156299559 + 1104961417 ^ var3 ^ 1164306925 ^ 1164306925;
                        var49 = (Integer.rotateRight(-1794388097 ^ var3, 5) - 281788316) * -1794388097;

                        try {
                            var5 -= 2;
                            if ((6189357871777624623L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = Integer.reverse(Integer.reverse(-271205282 * -1156299559 + 1104961417 ^ var3));
                        } catch (NoSuchElementException var6) {
                            var4 = -271205282 * -1156299559 + 1104961417 ^ var3;
                        }

                        var5 += 5;
                        continue;
                    }

                    if (var5 == -938845450) {
                        int var45 = Integer.rotateRight(-1302917174 ^ var3, 9) + -1662482255;
                        var4 = 168253197 * -1156299559 + 1104961417 ^ var3 ^ -181930921 ^ -181930921;
                        var45 = Integer.rotateRight(15468935 ^ var3, 3) - 552781460;
                        var4 = (int)(-656198613 * -1156299559 + 1104961417 ^ var3 ^ 3557104475041734284L ^ 3557104475041734284L);
                        var45 = (Integer.rotateLeft(852807485 ^ var3, 9) - 740472734) * 852807485;
                        var45 = (int)(-1124104403686200497L ^ var3 ^ 4571297770240494877L);
                        var4 = Integer.reverse(Integer.reverse(-271205282 * -1156299559 + 1104961417 ^ var3));
                        continue;
                    }

                    if (var5 == -271205282) {
                        int var44 = Integer.rotateRight(941039942 ^ var3, 10) - -819288395;
                        if (this.id_1352.size() != (1895119267 ^ 1895119235)) {
                            try {
                                var5 -= 2;
                                if ((5716526333307515643L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = 184313872 * -1156299559 + 1104961417 ^ var3;
                            } catch (NoSuchElementException var10) {
                                var4 = Integer.reverse(Integer.reverse(184313872 * -1156299559 + 1104961417 ^ var3));
                            }
                        } else {
                            try {
                                var5--;
                                if ((-320343709775099317L ^ var3 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var4 = 377493557 * -1156299559 + 1104961417 ^ var3 ^ -299470882 ^ -299470882;
                            } catch (ArithmeticException var9) {
                                var4 = (377493557 * -1156299559 + 1104961417 ^ var3) + 930861254 - 930861254;
                            }

                            var5 += 4;
                        }
                        continue;
                    }
                    break;
                case 7:
                    if (var5 == 1855854511) {
                        int var42 = Integer.rotateRight(1113186415 ^ var3, 11) - 222284972;
                        var4 = Integer.reverse(Integer.reverse(-1260354504 * -1156299559 + 1104961417 ^ var3));
                        var42 = Integer.rotateRight(1653154379 ^ var3, 15) + -218577328;
                        var4 = (-271205282 * -1156299559 + 1104961417 ^ var3) + -1177302889 - -1177302889;
                        var5 -= 2;
                        continue;
                    }

                    if (var5 == 779732447) {
                        int var10000 = (Integer.rotateLeft(697794097 ^ var3, 8) + 230025002) * 697794097;
                        var10000 = (int)(-1502566150031742129L ^ var3 ^ 6730773791564659610L);
                        var4 = -1153970202 * -1156299559 + 1104961417 ^ var3 ^ -1782462440 ^ -1782462440;
                        var10000 = Integer.rotateLeft(794703080 ^ var3, 8) + -1060763821;
                        var4 = -271205282 * -1156299559 + 1104961417 ^ var3;
                        var5--;
                        continue;
                    }
            }

            int var70 = Integer.rotateLeft(760984992 ^ var3, 8) + -2106024549;
            var4 = (int)(-271205282 * -1156299559 + 1104961417 ^ var3 ^ 1026808135544761094L ^ 1026808135544761094L);
        }
    }

    private void id_2690() {
        int var3 = -1788899453;
        var3 = Integer.rotateLeft(var3 * -749005809, 12) ^ 1157188923;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 4);
        int var4 = var3 ^ -1232611987;
        if ((var4 ^ var3) != -1232611987) {
            int var10000 = (601381614 ^ var3) - -1117497151;
        }

        synchronized (this.id_4159) {
            this.id_4174++;
            if (this.id_4181 != null) {
                this.id_4181.cancel(true);
                this.id_4181 = null;
            }

            this.id_4169 = false;
            this.id_4170 = 0;
            this.id_4171 = Float.intBitsToFloat(Integer.reverse(1313519713) ^ -102935950);
        }
    }

    private void id_4194() {
        int var2 = Cls_660.id_4187(1748257509);
        int var3 = var2 ^ 1625064082;
        if ((var3 ^ var2) != 1625064082) {
            int var10000 = (Integer.rotateRight(149473399 ^ var2, 4) - 411952548) * 149473399;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_4168 = false;
        if (this.id_4173) {
            AuraModule var1 = AuraModule.id_4217();
            if (var1.id_0007()) {
                var1.id_1384(false, false);
            }
        }

        this.id_4173 = false;
    }

    private void id_1371() {
        int var1 = 532978268;
        var1 = Integer.rotateLeft(var1 * -1539383371, 21) ^ 1272757263;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 21);
        int var2 = var1 ^ 1524159477;
        if ((var2 ^ var1) != 1524159477) {
            int var10000 = (1159481769 ^ var1) - 1564355242;
        }

        this.id_1352.clear();
        this.id_4178 = null;
        this.id_4177 = 0;
        this.id_0670 = -1965192651 ^ -1965192675;
        this.id_4239();
    }

    private void id_4225() {
        if (this.id_4167 || this.id_4168) {
            this.id_0670 = Math.min(40, this.id_0670 + 1);
            if (this.id_4167) {
                this.id_4238();
            }
        }
    }

    private void id_4248() throws IOException {
        try {
            int var9 = -158310038;
            var9 = Integer.rotateLeft(var9 * 2072192939, 19) ^ -306910736;
            var9 = System.identityHashCode(this) ^ var9;
            int var10 = var9 ^ -2144820941;
            if ((var10 ^ var9) != -2144820941) {
                int var10000 = (1991819353 ^ var9) - -1086122151;
            }

            if ((636 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var14) {
            throw null;
        }

        if (Files.isRegularFile(this.Cls_762)) {
            ArrayList var1 = new ArrayList();

            try (DataInputStream var2 = new DataInputStream(new BufferedInputStream(Files.newInputStream(this.Cls_762)))) {
                label80: {
                    if (var2.readInt() == 1427854330 - 114753737 && var2.readInt() == 1) {
                        int var3 = var2.readInt();
                        int var4 = var2.readInt();
                        if (var3 == 192223286 + -192223264 && var4 >= 0 && var4 <= (Integer.reverse(794673466) ^ 1552038996)) {
                            var1.ensureCapacity(var4);

                            for (int var5 = 0; var5 < var4; var5++) {
                                float[] var6 = new float[689436039 - 689436017];

                                for (int var7 = 0; var7 < (Integer.reverse(-1831543772) ^ 607857503); var7++) {
                                    var6[var7] = var2.readFloat();
                                    if (!Float.isFinite(var6[var7])) {
                                        throw new IOException("Non-finite Neuro ".concat("dataset feature"));
                                    }
                                }

                                float var15 = var2.readFloat();
                                float var8 = var2.readFloat();
                                if (!Float.isFinite(var15) || !Float.isFinite(var8)) {
                                    throw new IOException("Non-finite Neuro dataset output");
                                }

                                var1.add(new Cls_505(var6, var15, var8));
                            }

                            if (var2.read() == -1) {
                                break label80;
                            }

                            throw new IOException("Unexpected trailing data in Neuro dataset");
                        }

                        throw new IOException("Corrupt Neuro ".concat("dataset header"));
                    }

                    throw new IOException("Unsupported Neuro dataset format");
                }
            } catch (EOFException var13) {
                throw new IOException("Truncated N".concat("euro dataset"), var13);
            }

            this.id_4161.clear();
            this.id_4161.addAll(var1);
            this.id_4175 = this.id_4161.size();
        }
    }

    private void id_4239() {
        try {
            int var1 = -376917140;
            var1 = Integer.rotateLeft(var1 * -676267105, 22) ^ -186421355;
            int var2 = var1 ^ 920642873;
            if ((var2 ^ var1) != 920642873) {
                int var10000 = (-547924395 ^ var1) + 1712248201;
            }

            if ((891 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        this.id_2253 = false;
        this.id_4179 = 2010916890 + 136566758;
    }

    private void id_4211() {
        int var4 = 233597984;
        var4 = Integer.rotateLeft(var4 * -93009613, 16) ^ 604319976;
        var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 10);
        int var5 = var4 ^ -310040627;
        if ((var5 ^ var4) != -310040627) {
            int var10000 = (-529970195 ^ var4) + -138796518;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        synchronized (this.id_4160) {
            try {
                Files.createDirectories(this.id_4182);
                this.id_4248();
            } catch (IOException var7) {
                this.id_4161.clear();
                this.id_4175 = 0L;
                Moondlc.id_0872.error("Failed to load Neuro dataset", var7);
            }

            try {
                this.id_3050();
            } catch (IOException var6) {
                this.id_0923 = null;
                Moondlc.id_0872.error("Failed to load Neuro model", var6);
            }
        }
    }

    private static Path id_4190(Path var0) {
        int var1 = Cls_660.id_4187(656620546);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 8);
        int var2 = var1 ^ 88404887;
        if ((var2 ^ var1) != 88404887) {
            int var10000 = (Integer.rotateLeft(577228693 ^ var1, 7) - 787464774) * 577228693;
            var10000 = (int)(-2245781464323658929L ^ var1 ^ 4476722178065722491L);
        }

        return var0.resolveSibling(var0.getFileName() + ".tmp");
    }

    private void id_4196(Cls_191 var1) throws IOException {
        int var6 = 962535705;
        var6 = Integer.rotateLeft(var6 * -1157173093, 10) ^ -610978053;
        int var7 = var6 ^ 1328225970;
        if ((var7 ^ var6) != 1328225970) {
            int var10000 = (1987329963 ^ var6) + -1298124946;
        }

        Files.createDirectories(this.id_4182);
        Path var2 = id_4190(this.Cls_577);

        try (DataOutputStream var3 = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(var2)))) {
            var3.writeInt(-1187723767 ^ -143031752);
            var3.writeInt(1);
            var1.id_3679(var3);
        }

        id_4249(var2, this.Cls_577);
    }

    private void id_4195(List var1) throws IOException {
        try {
            int var10 = 1361816087;
            var10 = Integer.rotateLeft(var10 * -2138722543, 3) ^ 380486109;
            var10 = System.identityHashCode(this) ^ var10;
            var10 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var10, 14);
            int var11 = var10 ^ -1544077758;
            if ((var11 ^ var10) != -1544077758) {
                int var10000 = (-220425131 ^ var10) - 1071889722;
            }

            if ((818 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var14) {
            throw null;
        }

        Files.createDirectories(this.id_4182);
        Path var2 = id_4190(this.Cls_762);

        try (DataOutputStream var3 = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(var2)))) {
            var3.writeInt(1432099688 - 118999095);
            var3.writeInt(1);
            var3.writeInt(Integer.rotateLeft(67792763 ^ 67778427, 22));
            var3.writeInt(var1.size());

            for (Cls_505 var5 : (List<Cls_505>)var1) {
                for (float var9 : var5.id_3683()) {
                    var3.writeFloat(var9);
                }

                var3.writeFloat(var5.id_3715());
                var3.writeFloat(var5.id_3716());
            }
        }

        id_4249(var2, this.Cls_762);
    }

    private static void id_4249(Path var0, Path var1) throws IOException {
        try {
            Files.move(var0, var1, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (AtomicMoveNotSupportedException var3) {
            Files.move(var0, var1, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private static void id_4202(Path var0) {
        try {
            int var2 = -145725839;
            var2 = Integer.rotateLeft(var2 * -726672325, 15) ^ -644833845;
            int var3 = var2 ^ 400615655;
            if ((var3 ^ var2) != 400615655) {
                int var10000 = (-525300074 ^ var2) - 1296091585;
            }

            Files.deleteIfExists(var0);
        } catch (IOException var4) {
            Moondlc.id_0872.error("Failed to delete Neuro file {}", var0, var4);
        }
    }

    private static void id_4209(Path var0) {
        int var1 = 1690686485;
        var1 = Integer.rotateLeft(var1 * 1026609899, 11) ^ -1739695167;
        int var2 = var1 ^ -1415590804;
        if ((var2 ^ var1) != -1415590804) {
            int var10000 = (-816179079 ^ var1) - -492905697;
        }

        id_4202(var0);
    }

    private static String id_4221(String var0, String var1) {
        int var2 = Cls_660.id_4187(-1706787844);
        int var3 = var2 ^ 1978651860;
        if ((var3 ^ var2) != 1978651860) {
            int var10000 = Integer.rotateLeft(-273961176 ^ var2, 16) + 170382611;
        }

        return var0.concat(var1);
    }

    private static void id_4208(ArrayList var0) {
        int var1 = -1138904606;
        var1 = Integer.rotateLeft(var1 * 1385238869, 18) ^ 2093777717;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -405601422;
        if ((var2 ^ var1) != -405601422) {
            int var10000 = (1540272784 ^ var1) - 2143769724;
        }

        var0.clear();
    }

    private static String id_4250(String var0, int var1, int var2, int var3) {
        int var4 = -1476085257;
        var4 = Integer.rotateLeft(var4 * 135833205, 16) ^ 487050380;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 4);
        var4 = var2 ^ var4;
        int var5 = var4 ^ 167627190;
        if ((var5 ^ var4) != 167627190) {
            int var10000 = (-1577488319 ^ var4) - -1242911439;
        }

        return id_2412(var0, var1, var2, var3);
    }

    private static int id_4220(int var0) {
        int var1 = 2106012518;
        var1 = Integer.rotateLeft(var1 * 255441183, 8) ^ 2005631006;
        var1 = Integer.rotateLeft(var0 ^ var1, 17);
        int var2 = var1 ^ 1593664741;
        if ((var2 ^ var1) != 1593664741) {
            int var10000 = (595220355 ^ var1) + 1889329560;
        }

        return Integer.reverse(var0);
    }

    private static String id_4251(String var0, int var1, int var2, int var3) {
        int var4 = -1270037453;
        var4 = Integer.rotateLeft(var4 * -107374833, 7) ^ -2048677193;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 26);
        var4 = Integer.rotateLeft(var1 ^ var4, 29);
        int var5 = var4 ^ 751783831;
        if ((var5 ^ var4) != 751783831) {
            int var10000 = (-1736209500 ^ var4) + -1921629248;
        }

        return id_2412(var0, var1, var2, var3);
    }

    private static void id_4222(Cls_606 var0, Object var1) {
        int var2 = 769348579;
        var2 = Integer.rotateLeft(var2 * 947133759, 6) ^ -515054037;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 24);
        int var3 = var2 ^ -586119768;
        if ((var3 ^ var2) != -586119768) {
            int var10000 = (-255076789 ^ var2) - -1799802675;
        }

        var0.id_3618(var1);
    }

    private static String id_4252(String var0, int var1, int var2, int var3) {
        int var4 = Cls_660.id_4187(1645525861);
        var4 = Integer.rotateRight(var1 ^ var4, 13);
        int var5 = var4 ^ 1475167447;
        if ((var5 ^ var4) != 1475167447) {
            int var10000 = (Integer.rotateRight(905576370 ^ var4, 9) + -1918659127) * 905576371;
        }

        return id_2412(var0, var1, var2, var3);
    }

    private static int Cls_551(Cls_191 var0) {
        int var1 = -1248278704;
        var1 = Integer.rotateLeft(var1 * 1812303013, 15) ^ 1647569470;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 14);
        int var2 = var1 ^ 342430818;
        if ((var2 ^ var1) != 342430818) {
            int var10000 = (-1577987278 ^ var1) - -1131055339;
        }

        return var0.id_3670();
    }

    private static void id_4218(Cls_209 var0) {
        int var1 = Cls_660.id_4187(2147200996);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1478215165;
        if ((var2 ^ var1) != 1478215165) {
            int var10000 = (Integer.rotateLeft(669018649 ^ var1, 7) + -662013886) * 669018649;
            var10000 = (int)(-1922258431367648433L ^ var1 ^ 8446645249592813428L);
        }

        var0.id_1371();
    }

    private static void id_4216(Cls_209 var0) {
        int var1 = 621237847;
        var1 = Integer.rotateLeft(var1 * 1793309151, 14) ^ -972600031;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 11);
        int var2 = var1 ^ -337658851;
        if ((var2 ^ var1) != -337658851) {
            int var10000 = (-824645046 ^ var1) + 942459660;
        }

        var0.id_1436();
    }

    private static void id_4226(Cls_209 var0) {
        int var1 = 1673604243;
        var1 = Integer.rotateLeft(var1 * 1770980653, 10) ^ -961731206;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 17);
        int var2 = var1 ^ -1871590548;
        if ((var2 ^ var1) != -1871590548) {
            int var10000 = (-206510081 ^ var1) + -788102181;
        }

        var0.id_1436();
    }

    private static Cls_743 id_4230(Cls_743 var0) {
        int var1 = Cls_660.id_4187(585526028);
        int var2 = var1 ^ 1220940047;
        if ((var2 ^ var1) != 1220940047) {
            int var10000 = Integer.rotateRight(1780513283 ^ var1, 16) + -565418600;
        }

        return var0.id_1416();
    }

    private static boolean id_4212() {
        int var0 = -372510074;
        var0 = Integer.rotateLeft(var0 * 1123830023, 23) ^ 1333435123;
        int var1 = var0 ^ -674619684;
        if ((var1 ^ var0) != -674619684) {
            int var10000 = (1040313434 ^ var0) + -1102621743;
        }

        return Cls_834.id_0021();
    }

    private static void id_4224(Thread var0, Throwable var1) {
        int var2 = -1727890796;
        var2 = Integer.rotateLeft(var2 * 1499572725, 11) ^ -262363232;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 194394410;
        if ((var3 ^ var2) != 194394410) {
            int var10000 = (-1835777090 ^ var2) - 439467149;
        }

        Moondlc.id_0872.error("Uncaught error ".concat("in Neuro trainer"), var1);
    }

    private static String id_4232(Locale var0, String var1, Object[] var2) {
        int var3 = Cls_660.id_4187(2015405425);
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ 484370618;
        if ((var4 ^ var3) != 484370618) {
            int var10000 = Integer.rotateRight(1694387659 ^ var3, 15) + 1059654352;
        }

        return String.format(var0, var1, var2);
    }

    private static void Cls_431(Cls_209 var0) {
        int var1 = -475596056;
        var1 = Integer.rotateLeft(var1 * -2077373545, 24) ^ -1690875926;
        int var2 = var1 ^ 661881355;
        if ((var2 ^ var1) != 661881355) {
            int var10000 = (-992642845 ^ var1) - -132288923;
        }

        var0.id_4194();
    }

    private static void id_3532(Cls_209 var0) {
        int var1 = -1356826960;
        var1 = Integer.rotateLeft(var1 * -1040615097, 14) ^ -67311650;
        int var2 = var1 ^ 705359839;
        if ((var2 ^ var1) != 705359839) {
            int var10000 = (-2060805777 ^ var1) - -2109980853;
        }

        var0.id_2690();
    }

    private static void id_2743(AuraModule var0, boolean var1, boolean var2) {
        int var3 = Cls_660.id_4187(22206922);
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 27);
        var3 = (var1 ? 1 : 0) ^ var3;
        int var4 = var3 ^ 293843105;
        if ((var4 ^ var3) != 293843105) {
            int var10000 = Integer.rotateRight(282159467 ^ var3, 5) + 230253360;
        }

        var0.id_1384(var1, var2);
    }

    private static int id_4228(int var0) {
        int var1 = 1980183619;
        var1 = Integer.rotateLeft(var1 * -109606991, 13) ^ -508286278;
        var1 = Integer.rotateRight(var0 ^ var1, 11);
        int var2 = var1 ^ 1660680800;
        if ((var2 ^ var1) != 1660680800) {
            int var10000 = (352112163 ^ var1) + 1156932623;
        }

        return Integer.reverse(var0);
    }

    private static void Cls_130(Cls_209 var0) {
        int var1 = Cls_660.id_4187(-2023751641);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1520525672;
        if ((var2 ^ var1) != 1520525672) {
            int var10000 = Integer.rotateRight(-574529201 ^ var1, 14) - -557291572;
        }

        var0.id_1436();
    }

    private static String[] id_1604(String var0) {
        int var5 = Cls_660.id_4187(-2138376183);
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 726090073;
        if ((var6 ^ var5) != 726090073) {
            int var10000 = (Integer.rotateLeft(-1412581040 ^ var5, 8) + -767094805) * -1412581039;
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

    private static float id_4213(int var0) {
        int var1 = 1024797615;
        var1 = Integer.rotateLeft(var1 * 375632845, 25) ^ -239685109;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -734592474;
        if ((var2 ^ var1) != -734592474) {
            int var10000 = (-383637111 ^ var1) + -665067467;
        }

        return Float.intBitsToFloat(var0);
    }

    private static String id_4253(String var0, int var1, int var2, int var3) {
        int var4 = -747217890;
        var4 = Integer.rotateLeft(var4 * -1562053957, 21) ^ 1782907995;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 16);
        var4 = Integer.rotateRight(var1 ^ var4, 11);
        int var5 = var4 ^ 461969864;
        if ((var5 ^ var4) != 461969864) {
            int var10000 = (-922794538 ^ var4) - 1678870137;
        }

        return id_2412(var0, var1, var2, var3);
    }
}
