package us.m0vy.moondlc.m0vyguard;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineEvent.Type;
import javazoom.jl.player.Player;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import us.movy.moondlc.Moondlc;

public class Cls_540 {
    private static final int Cls_692 = -1289887015;
    private static final int id_8746 = 912323919;
    private static final int id_5436 = -289604095;
    private static final int id_8747 = 514342238;
    private static final int lp7ykb26 = -380207300;
    private static final int rijlgs5ehhz2l = -387894706;



    private static void id_8748(class_2960 var0) {
        try {
            int var3 = 2008590129;
            var3 = Integer.rotateLeft(var3 * 1314066227, 25) ^ -553469704;
            int var4 = var3 ^ -1468517831;
            if ((var4 ^ var3) != -1468517831) {
                int var10000 = (-541027064 ^ var3) - -2004545731;
            }

            Optional var1 = class_310.method_1551().method_1478().method_14486(var0);
            if (var1.isEmpty()) {
                System.err.println("Sound resource not found: " + var0);
                return;
            }

            class_3298 var2 = (class_3298)var1.get();
            new Thread(() -> Cls_408(var2)).start();
        } catch (Exception var5) {
            System.err.println("Error loading sound resource: " + var5.getMessage());
            var5.printStackTrace();
        }
    }

    private static void id_7639(byte[] var0, float var1) {
        int var2 = Cls_598.id_8749(1334699515);
        int var3 = var2 ^ 1425381110;
        if ((var3 ^ var2) != 1425381110) {
            int var10000 = Integer.rotateLeft(460878605 ^ var2, 6) - 1475579342;
            var10000 = (int)(-2753145023287202993L ^ var2 ^ 5120736924779683396L);
        }

        id_8750(var0, var1);
    }

    private static void id_4651(String var0) {
        try {
            int var5 = 178432393;
            var5 = Integer.rotateLeft(var5 * -577257501, 16) ^ -966173642;
            int var6 = var5 ^ -1164419530;
            if ((var6 ^ var5) != -1164419530) {
                int var10000 = (-1338312769 ^ var5) + -468059683;
            }

            if ((623 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var10) {
            throw null;
        }

        InputStream var1 = Cls_540.class.getResourceAsStream(var0);
        if (var1 == null) {
            String var2 = var0.startsWith("/") ? var0.substring(1) : var0;
            var1 = Thread.currentThread().getContextClassLoader().getResourceAsStream(var2);
        }

        if (var1 == null) {
            String var11 = var0.startsWith("/") ? var0.substring(1) : var0;
            var1 = FabricLoader.getInstance().getModContainer("moondlc").flatMap(varC -> id_8751(var11, varC)).map(Cls_540::id_2802).orElse(null);
        }

        if (var1 == null) {
            Moondlc.id_0872.error("Sound stream is null for path: " + var0);
        } else {
            try (InputStream var12 = var1) {
                Player var3 = new Player(var12);
                var3.play();
            } catch (Exception var9) {
                Moondlc.id_0872.error("Error playing direct MP3: " + var9.getMessage(), var9);
            }
        }
    }

    private static void id_6686(byte[] var0, float var1) {
        int var2 = Cls_598.id_8749(-591340642);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -1253035751;
        if ((var3 ^ var2) != -1253035751) {
            int var10000 = Integer.rotateRight(1771104903 ^ var2, 16) - -857078380;
        }

        id_8750(var0, var1);
    }

    public static void id_0454(String var0, int var1) {
        try {
            int var3 = 1605455096;
            var3 = Integer.rotateLeft(var3 * 388677711, 20) ^ -1420543711;
            int var4 = var3 ^ 2063028819;
            if ((var4 ^ var3) != 2063028819) {
                int var10000 = (625352363 ^ var3) + 65172258;
            }

            if ((860 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        class_2960 var2 = class_2960.method_60655("moondlc", "sounds/" + var0);
        id_6998().execute(() -> id_8752(var2, var1));
    }

    private static CallSite Cls_146(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1896857453;
            var15 = Integer.rotateLeft(var15 * -1229684745, 5) ^ -604780401;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 18);
            var15 = var4 ^ var15;
            int var16 = var15 ^ 1598460878;
            if ((var16 ^ var15) != 1598460878) {
                int var10000 = (-776547491 ^ var15) - 1847324544;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_5436 ^ var1.hashCode() ^ var5 + id_8747 ^ var8 * 2058830755 ^ id_5436, 25) ^ id_8747);
            }

            String[] var9 = id_8753(new String(var7));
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

    public static void id_8754(String var0) {
        try {
            int var2 = 1492091347;
            var2 = Integer.rotateLeft(var2 * 1895018523, 11) ^ 1346564480;
            int var3 = var2 ^ 1655498823;
            if ((var3 ^ var2) != 1655498823) {
                int var10000 = (977496468 ^ var2) + -1039487050;
            }

            if ((240 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (id_6682()) {
            throw null;
        }

        class_2960 var1 = id_8755("moondlc", "sounds/" + var0);
        class_310.method_1551().execute(() -> id_8748(var1));
    }

    public static void id_4976(String var0) {
        int var1 = -1927063376;
        var1 = Integer.rotateLeft(var1 * -766454059, 20) ^ -1540761490;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -368765681;
        if ((var2 ^ var1) != -368765681) {
            int var10000 = (1730563519 ^ var1) + 529836304;
        }

        new Thread(() -> id_4651(var0)).start();
    }

    private static void id_3760(String var0) {
        int var5 = -1254535131;
        var5 = Integer.rotateLeft(var5 * -1545022821, 27) ^ -1205580282;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 26);
        int var6 = var5 ^ 1161948152;
        if ((var6 ^ var5) != 1161948152) {
            int var10000 = (-260523043 ^ var5) - 1388783717;
        }

        InputStream var1 = Cls_540.class.getResourceAsStream(var0);
        if (var1 == null) {
            String var2 = var0.startsWith("/") ? var0.substring(1) : var0;
            var1 = Thread.currentThread().getContextClassLoader().getResourceAsStream(var2);
        }

        if (var1 == null) {
            String var10 = var0.startsWith("/") ? var0.substring(1) : var0;
            var1 = FabricLoader.getInstance().getModContainer("moondlc").flatMap(varC -> id_3149(var10, varC)).map(Cls_540::id_8756).orElse(null);
        }

        if (var1 == null) {
            Moondlc.id_0872.error("Sound stream is null for path: " + var0);
        } else {
            try (InputStream var11 = var1) {
                byte[] var3 = var11.readAllBytes();
                id_8750(var3, 1.0F);
            } catch (Exception var9) {
                Moondlc.id_0872.error("Error playing direct WAV: " + var9.getMessage(), var9);
            }
        }
    }

    private static String id_8757(String var0, int var1, int var2, int var3) {
        int var4 = Cls_598.id_8749(725221042);
        var4 = var1 ^ var4;
        int var5 = var4 ^ -990074009;
        if ((var5 ^ var4) != -990074009) {
            int var10000 = (Integer.rotateLeft(-272280107 ^ var4, 16) - 222495750) * -272280107;
            var10000 = (int)(3276364228454574927L ^ var4 ^ 765756085112534846L);
        }

        return id_8758(var0, var1, var2, var3);
    }

    private static Optional<Path> id_3149(String var0, ModContainer var1) {
        int var2 = 614669959;
        var2 = Integer.rotateLeft(var2 * 1162885659, 26) ^ -1421773164;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 8);
        int var3 = var2 ^ -2088602956;
        if ((var3 ^ var2) != -2088602956) {
            int var10000 = (-1490981837 ^ var2) + 1071619951;
        }

        return var1.findPath(var0);
    }

    private static float Cls_691(float var0, float var1) {
        int var2 = -1891710871;
        var2 = Integer.rotateLeft(var2 * 577626487, 3) ^ -733497943;
        var2 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var2, 23);
        int var3 = var2 ^ 158891651;
        if ((var3 ^ var2) != 158891651) {
            int var10000 = (-2042186006 ^ var2) - 1192952374;
        }

        return Math.max(var0, var1);
    }

    private static String id_5637(String var0, int var1, int var2, int var3) {
        int var4 = -142929062;
        var4 = Integer.rotateLeft(var4 * 760319449, 22) ^ 825850451;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 16);
        var4 = Integer.rotateRight(var1 ^ var4, 16);
        int var5 = var4 ^ 1220737694;
        if ((var5 ^ var4) != 1220737694) {
            int var10000 = (-1078335036 ^ var4) - 2119010724;
        }

        return id_8758(var0, var1, var2, var3);
    }

    private static boolean id_6682() {
        int var0 = -618270980;
        var0 = Integer.rotateLeft(var0 * 1239558525, 14) ^ -282852866;
        int var1 = var0 ^ -2053914599;
        if ((var1 ^ var0) != -2053914599) {
            int var10000 = (1588997861 ^ var0) + -622698837;
        }

        return Cls_834.id_0025();
    }

    private static void Cls_290(FloatControl var0, float var1) {
        int var2 = Cls_598.id_8749(-343976709);
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ -1616749638;
        if ((var3 ^ var2) != -1616749638) {
            int var10000 = Integer.rotateLeft(1960644417 ^ var2, 17) + 723679258;
            var10000 = (int)(-5300840681775502513L ^ var2 ^ -4645318867173195506L);
        }

        var0.setValue(var1);
    }

    private static InputStream id_2802(Path var0) {
        try {
            int var2 = 687680504;
            var2 = Integer.rotateLeft(var2 * 959404241, 3) ^ -549062297;
            int var3 = var2 ^ -1171927428;
            if ((var3 ^ var2) != -1171927428) {
                int var10000 = (-1831279228 ^ var2) - 1265485023;
            }

            return Files.newInputStream(var0);
        } catch (Exception var4) {
            return null;
        }
    }

    private static CallSite luozfq37x7z(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ lp7ykb26 ^ var1.hashCode() ^ var5 + rijlgs5ehhz2l ^ var8 * 461856215 ^ lp7ykb26, 24) ^ rijlgs5ehhz2l
                );
            }

            String[] var9 = ylojui5pgs(new String(var7));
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

    public static void id_8759(String var0) {
        try {
            int var1 = 79096211;
            var1 = Integer.rotateLeft(var1 * 2107746799, 6) ^ 1757266301;
            var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 4);
            int var2 = var1 ^ 1896684336;
            if ((var2 ^ var1) != 1896684336) {
                int var10000 = (1975251619 ^ var1) + 131200858;
            }

            if ((844 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_8760();
            throw null;
        }

        new Thread(() -> id_3760(var0)).start();
    }

    private static InputStream id_8756(Path var0) {
        try {
            int var2 = -817491522;
            var2 = Integer.rotateLeft(var2 * 387901371, 6) ^ -1089770523;
            var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
            int var3 = var2 ^ -67595474;
            if ((var3 ^ var2) != -67595474) {
                int var10000 = (884900496 ^ var2) + 1074271623;
            }

            return Files.newInputStream(var0);
        } catch (Exception var4) {
            return null;
        }
    }

    public static void id_8761(String var0) {
        int var2 = -223175536;
        var2 = Integer.rotateLeft(var2 * -1778306327, 26) ^ 1829823514;
        int var3 = var2 ^ -1411921064;
        if ((var3 ^ var2) != -1411921064) {
            int var10000 = (1499813832 ^ var2) - 1716978796;
        }

        class_2960 var1 = class_2960.method_60655("moondlc", "sounds/" + var0);
        class_310.method_1551().execute(() -> id_8762(var1));
    }

    private static void id_8763(Throwable var0, Throwable var1) {
        int var2 = 2128857272;
        var2 = Integer.rotateLeft(var2 * 1480760687, 11) ^ 698187889;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1671724442;
        if ((var3 ^ var2) != 1671724442) {
            int var10000 = (491238690 ^ var2) + 1374121693;
        }

        var0.addSuppressed(var1);
    }

    private static Optional<Path> id_8751(String var0, ModContainer var1) {
        int var2 = Cls_598.id_8749(-2097005696);
        int var3 = var2 ^ -170947262;
        if ((var3 ^ var2) != -170947262) {
            int var10000 = Integer.rotateRight(1993193154 ^ var2, 17) + 1732690105;
        }

        return var1.findPath(var0);
    }

    private static void id_8764(Clip var0, LineEvent var1) {
        int var4 = 0;
        int var2 = 781932123;
        var2 = Integer.rotateLeft(var2 * 1967578599, 24) ^ -1900584681;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = 203817119 * 1830472513 + 1663877335 ^ var2;

        while (true) {
            switch (((var3 ^ var2) - 1663877335) * -1703951167) {
                case 203817119:
                    int var56 = (Integer.rotateRight(-48374849 ^ var2, 18) - -1426375844) * -48374849;
                    if (var1.getType() == Type.STOP) {
                        try {
                            var4 += 4;
                            var3 = 203817121 * 1830472513 + 1663877335 ^ var2;
                        } catch (IllegalArgumentException var7) {
                            var3 = 203817121 * 1830472513 + 1663877335 ^ var2;
                        }

                        var4++;
                    } else {
                        var3 = 203817120 * 1830472513 + 1663877335 ^ var2 ^ -1916635682 ^ -1916635682;
                        var4 += 5;
                    }
                    break;
                case 203817120:
                    int var55 = Integer.rotateLeft(1204505928 ^ var2, 11) + -1241777421;
                    return;
                case 203817121:
                    int var54 = (Integer.rotateRight(893869690 ^ var2, 9) + 2013401089) * 893869691;
                    var0.close();

                    try {
                        var3 = 203817120 * 1830472513 + 1663877335 ^ var2 ^ 228462264 ^ 228462264;
                    } catch (IllegalStateException var8) {
                        var3 = (int)(203817120 * 1830472513 + 1663877335 ^ var2 ^ -4613315647014607549L ^ -4613315647014607549L);
                    }
                    break;
                case 203817122:
                    int var53 = (Integer.rotateRight(-717898830 ^ var2, 13) + -706782775) * -717898829;

                    try {
                        if ((2669660360871357959L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = (203817119 * 1830472513 + 1663877335 ^ var2) + -376637645 - -376637645;
                    } catch (ArithmeticException var6) {
                        var3 = 203817119 * 1830472513 + 1663877335 ^ var2;
                    }

                    var4 -= 5;
                    break;
                case 203817123:
                    int var50 = Integer.rotateRight(1475823439 ^ var2, 13) - -1420869172;
                    var50 = (int)(3949221248577630709L ^ var2 ^ 1939562125543194701L);
                    var3 = (int)(2127538105 * 1830472513 + 1663877335 ^ var2 ^ 704981303534414656L ^ 704981303534414656L);
                    var50 = (int)(8669960704300902294L ^ var2 ^ 4311831971292208498L);
                    var3 = Integer.reverse(Integer.reverse(203817119 * 1830472513 + 1663877335 ^ var2));
                    break;
                case 203817124:
                    int var46 = (Integer.rotateLeft(1389590009 ^ var2, 13) + 200861794) * 1389590009;
                    var46 = (int)(-8042905823978656945L ^ var2 ^ 5402211901490367762L);
                    var46 = (int)(-8751027534923496531L ^ var2 ^ -3975518752547757875L);
                    var3 = (1993721839 * 1830472513 + 1663877335 ^ var2) + 2000305933 - 2000305933;
                    var46 = (int)(-9172382271414742328L ^ var2 ^ -5717569572195357509L);
                    var3 = Integer.reverse(Integer.reverse(203817119 * 1830472513 + 1663877335 ^ var2));
                    break;
                case 203817125:
                    int var42 = Integer.rotateLeft(1335747428 ^ var2, 12) - -1468258217;
                    var3 = Integer.reverse(Integer.reverse(-707606290 * 1830472513 + 1663877335 ^ var2));
                    var42 = (Integer.rotateRight(-1136795429 ^ var2, 10) + -807675456) * -1136795429;
                    var3 = -1894005853 * 1830472513 + 1663877335 ^ var2;
                    var42 = (Integer.rotateLeft(66015581 ^ var2, 3) - 2119727486) * 66015581;
                    var42 = (int)(-4513170463105160369L ^ var2 ^ 265856526474293098L);
                    var3 = Integer.reverse(Integer.reverse(203817119 * 1830472513 + 1663877335 ^ var2));
                    break;
                case 203817126:
                    int var39 = (Integer.rotateRight(-1631878061 ^ var2, 6) + 1024632136) * -1631878061;
                    var3 = (239032898 * 1830472513 + 1663877335 ^ var2) + 499335216 - 499335216;
                    var39 = (Integer.rotateRight(1913434134 ^ var2, 17) - -739839515) * 1913434135;
                    var3 = (int)(936740021 * 1830472513 + 1663877335 ^ var2 ^ 3822939660327380695L ^ 3822939660327380695L);
                    var39 = Integer.rotateLeft(-1817899700 ^ var2, 5) - -447071377;
                    var3 = (203817119 * 1830472513 + 1663877335 ^ var2) + 2093493041 - 2093493041;
                    var4 -= 2;
                    break;
                case 203817127:
                    int var36 = Integer.rotateRight(-562515985 ^ var2, 14) - -184881876;
                    var3 = -1572626286 * 1830472513 + 1663877335 ^ var2 ^ -2057335003 ^ -2057335003;
                    var36 = (Integer.rotateLeft(-1590473891 ^ var2, 7) - -1986805890) * -1590473891;
                    var36 = (int)(7170264282898426703L ^ var2 ^ 4012851416446626514L);

                    try {
                        var4++;
                        if ((-6249018641746482277L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = 203817119 * 1830472513 + 1663877335 ^ var2;
                    } catch (ArithmeticException var5) {
                        var3 = (203817119 * 1830472513 + 1663877335 ^ var2) + 1699044932 - 1699044932;
                    }

                    var4 += 2;
                    break;
                case 203817128:
                    int var35 = (Integer.rotateLeft(205061624 ^ var2, 4) + 2135187523) * 205061625;
                    var3 = (int)(203817119 * 1830472513 + 1663877335 ^ var2 ^ 2054488695423198052L ^ 2054488695423198052L);
                    var4 -= 3;
                    break;
                case 203817129:
                    int var32 = (Integer.rotateLeft(631218908 ^ var2, 7) - -1833805857) * 631218909;
                    var3 = -1720148536 * 1830472513 + 1663877335 ^ var2;
                    var32 = (Integer.rotateLeft(-1095257668 ^ var2, 10) - 479995135) * -1095257667;
                    var3 = -982770134 * 1830472513 + 1663877335 ^ var2;
                    var32 = (Integer.rotateLeft(965609080 ^ var2, 10) + -57645117) * 965609081;
                    var3 = Integer.reverse(Integer.reverse(203817119 * 1830472513 + 1663877335 ^ var2));
                    var4 -= 5;
                    break;
                case 203817130:
                    int var29 = Integer.rotateRight(656527338 ^ var2, 7) + -1049244527;
                    var3 = 1772419715 * 1830472513 + 1663877335 ^ var2;
                    var29 = Integer.rotateRight(-861755802 ^ var2, 12) - -871381611;
                    var3 = 203817119 * 1830472513 + 1663877335 ^ var2 ^ -1620038263 ^ -1620038263;
                    var29 = Integer.rotateRight(-1950308510 ^ var2, 4) + -256777191;
                    var4 += 5;
                    break;
                case 203817131:
                    int var25 = (Integer.rotateRight(1957684383 ^ var2, 17) - 631918204) * 1957684383;
                    var3 = -611382718 * 1830472513 + 1663877335 ^ var2;
                    var25 = Integer.rotateLeft(131062248 ^ var2, 3) + -158793133;
                    var3 = (int)(-1059159697 * 1830472513 + 1663877335 ^ var2 ^ -6033766626513816851L ^ -6033766626513816851L);
                    var25 = (Integer.rotateLeft(-115041423 ^ var2, 18) + 801927658) * -115041423;
                    var25 = (int)(4293677895946398543L ^ var2 ^ -7500601030926017795L);
                    var3 = (203817119 * 1830472513 + 1663877335 ^ var2) + -253592346 - -253592346;
                    var4 += 2;
                    break;
                default:
                    int var10000 = Integer.rotateLeft(1032282281 ^ var2, 10) + 2009224114;
                    var10000 = (int)(-56912284553516209L ^ var2 ^ 6942442974051062714L);
                    var3 = 203817119 * 1830472513 + 1663877335 ^ var2 ^ -428420448 ^ -428420448;
            }
        }
    }

    private static String[] ylojui5pgs(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void id_8750(byte[] var0, float var1) {
        try {
            int var6 = 592982448;
            var6 = Integer.rotateLeft(var6 * 348087097, 16) ^ -1447611437;
            int var7 = var6 ^ 59064714;
            if ((var7 ^ var6) != 59064714) {
                int var10000 = (551383098 ^ var6) - 619036900;
            }

            try (AudioInputStream var2 = AudioSystem.getAudioInputStream(new ByteArrayInputStream(var0))) {
                Clip var3 = AudioSystem.getClip();
                var3.open(var2);
                FloatControl var4 = (FloatControl)var3.getControl(javax.sound.sampled.FloatControl.Type.MASTER_GAIN);
                float var5 = (float)(Double.longBitsToDouble(-6007545243917635927L ^ -1399236925210775895L) * Math.log10(var1));
                Cls_290(var4, Math.min(Cls_691(var5, var4.getMinimum()), var4.getMaximum()));
                var3.start();
                var3.addLineListener(varEv -> id_8764(var3, varEv));
            }
        } catch (Exception var10) {
            System.err.println("Error playing sound: " + var10.getMessage());
            var10.printStackTrace();
        }
    }

    private static void id_8762(class_2960 var0) {
        try {
            int var6 = 1850154580;
            var6 = Integer.rotateLeft(var6 * 1833569097, 3) ^ -396469244;
            int var7 = var6 ^ -1449168596;
            if ((var7 ^ var6) != -1449168596) {
                int var10000 = (-942117000 ^ var6) - 1326685910;
            }

            Optional var1 = class_310.method_1551().method_1478().method_14486(var0);
            if (var1.isEmpty()) {
                System.err.println("Sound resource not found: " + var0);
                return;
            }

            class_3298 var2 = (class_3298)var1.get();

            try (InputStream var3 = var2.method_14482()) {
                byte[] var4 = var3.readAllBytes();
                float var5 = 1.0F;
                new Thread(() -> id_7639(var4, var5)).start();
            }
        } catch (Exception var10) {
            System.err.println("Error loading sound: " + var10.getMessage());
            var10.printStackTrace();
        }
    }

    private static String id_8758(String var0, int var1, int var2, int var3) {
        int var6 = -1095764286;
        var6 = Integer.rotateLeft(var6 * 75841919, 18) ^ -1598553422;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = var1 ^ var6;
        int var7 = var6 ^ 1320942052;
        if ((var7 ^ var6) != 1320942052) {
            int var10000 = (-267120858 ^ var6) + -20947849;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1203059645 ^ var2 - var5) + id_8746, 8) ^ Cls_692 + var5 * -1474273375);
        }

        return new String(var4);
    }

    private static void id_8760() {
        int var0 = Cls_598.id_8749(685415994);
        int var1 = var0 ^ -1038213876;
        if ((var1 ^ var0) != -1038213876) {
            int var10000 = (Integer.rotateRight(-356220106 ^ var0, 16) - 1915323077) * -356220105;
        }

        Cls_834.id_0022();
    }

    private static class_2960 id_8755(String var0, String var1) {
        int var2 = Cls_598.id_8749(-1030972442);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -1677490442;
        if ((var3 ^ var2) != -1677490442) {
            int var10000 = (Integer.rotateLeft(1586437392 ^ var2, 14) + 2008163371) * 1586437393;
        }

        return class_2960.method_60655(var0, var1);
    }

    private static class_310 id_6998() {
        int var0 = 1755617221;
        var0 = Integer.rotateLeft(var0 * 1704078561, 14) ^ 339116335;
        int var1 = var0 ^ 1402580731;
        if ((var1 ^ var0) != 1402580731) {
            int var10000 = (993868094 ^ var0) + 897862305;
        }

        return class_310.method_1551();
    }

    private static void id_8752(class_2960 var0, int var1) {
        try {
            int var7 = 782097367;
            var7 = Integer.rotateLeft(var7 * 953690909, 18) ^ -970289287;
            var7 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var7, 8);
            int var8 = var7 ^ 281158328;
            if ((var8 ^ var7) != 281158328) {
                int var10000 = (1046477167 ^ var7) - -1470014698;
            }

            Optional var2 = class_310.method_1551().method_1478().method_14486(var0);
            if (var2.isEmpty()) {
                System.err.println("Sound resource not found: " + var0);
                return;
            }

            class_3298 var3 = (class_3298)var2.get();

            try (InputStream var4 = var3.method_14482()) {
                byte[] var5 = var4.readAllBytes();
                float var6 = Math.max(Float.intBitsToFloat(Integer.reverse(-497048630) ^ 1877355853), var1 / Float.intBitsToFloat(-1119233313 + -2055330527));
                new Thread(() -> id_6686(var5, var6)).start();
            }
        } catch (Exception var11) {
            System.err.println("Error loading sound: " + var11.getMessage());
            var11.printStackTrace();
        }
    }

    private static void Cls_408(class_3298 var0) {
        try {
            int var4 = -41479377;
            var4 = Integer.rotateLeft(var4 * 840041683, 5) ^ -379845169;
            var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
            int var5 = var4 ^ -420619687;
            if ((var5 ^ var4) != -420619687) {
                int var10000 = (459983222 ^ var4) - -1578465631;
            }

            if (Cls_834.id_0025()) {
                throw null;
            }

            try (InputStream var1 = var0.method_14482()) {
                Player var2 = new Player(var1);
                var2.play();
            }
        } catch (Exception var8) {
            System.err.println("Error playing MP3: " + var8.getMessage());
            var8.printStackTrace();
        }
    }

    private static String[] id_8753(String var0) {
        int var1 = -330572427;
        var1 = Integer.rotateLeft(var1 * 1178136669, 10) ^ 1671512555;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1947279924;
        if ((var2 ^ var1) != 1947279924) {
            int var10000 = (-1738866879 ^ var1) - 1789040018;
        }

        return var0.split("\b\u0016", -1);
    }
}
