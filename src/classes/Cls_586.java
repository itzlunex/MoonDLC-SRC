package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_310;

public class Cls_586 {
    public static final Gson id_4952 = new GsonBuilder().setPrettyPrinting().create();
    public static final File id_2782 = new File("moondlc/configs");
    public static final String id_5135 = "dlc";
    private final List<Cls_141> id_8363 = new ArrayList<>();
    private static final int id_6148 = -2133642730;
    private static final int id_9304 = -78390996;
    private static final int iq32a0gdvra9d = 795947314;
    private static final int mnh0aik38xa3 = -291624840;

    public Cls_586() {
        try {
            if (!id_2782.exists()) {
                Files.createDirectories(Path.of(id_2782.toURI()));
            }
        } catch (IOException var2) {
            System.err.println("Error creating directory: " + var2.getMessage());
        }

        this.id_9305();
    }



    public void id_9305() {
        int var1 = -1736130541;
        var1 = Integer.rotateLeft(var1 * 510521135, 5) ^ 1316457383;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1714635518;
        if ((var2 ^ var1) != 1714635518) {
            int var10000 = (-21527827 ^ var1) + 606328597;
        }

        this.id_8363.add(new Cls_242());
    }

    private static CallSite id_9306(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 226860421;
            var15 = Integer.rotateLeft(var15 * 1504242941, 5) ^ -1046769838;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 6);
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 17);
            int var16 = var15 ^ -1363951365;
            if ((var16 ^ var15) != -1363951365) {
                int var10000 = (-1556718210 ^ var15) + -1451929694;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_6148 ^ var1.hashCode()) + var5 + id_9304 + var8 ^ id_6148, 24) + id_9304);
            }

            String[] var9 = id_4938(new String(var7));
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

    private static boolean id_7574(String var0, Cls_141 var1) {
        int var2 = Cls_623.id_9307(-462947595);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -317887930;
        if ((var3 ^ var2) != -317887930) {
            int var10000 = (Integer.rotateRight(157978803 ^ var2, 4) + 675620072) * 157978803;
        }

        return var1.id_2785().name().equalsIgnoreCase(var0);
    }

    public Cls_141 id_9308(String var1) {
        Cls_141 var2 = null;
        int var5 = 0;
        int var3 = -242408990;
        var3 = Integer.rotateLeft(var3 * 1713373793, 8) ^ -1110906111;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = 1094164893 + var3 + -1269720923 - -1269720923;

        while (true) {
            var5 = var4 - var3;
            if (var5 == 2096013958) {
                return var2;
            }

            if (var5 != -1523998626) {
                int var10000 = (Integer.rotateRight(-886014433 ^ var3, 12) - -1623399172) * -886014433;
                if (var5 != -1466994144) {
                    switch (var5) {
                        case -1567621651:
                            var10000 = Integer.rotateLeft(-1417810231 ^ var3, 8) + -929199726;
                            var10000 = (int)(7624384111546002255L ^ var3 ^ 8978070005622603343L);
                            var4 = 1351226945 + var3;
                            var10000 = Integer.rotateLeft(1328066180 ^ var3, 12) - -1706376905;
                            var4 = 1094164893 + var3;
                            var5 -= 3;
                            break;
                        case -1543851580:
                            var10000 = (Integer.rotateRight(-1719822246 ^ var3, 6) + -1701637599) * -1719822245;
                            var4 = -1533382585 + var3 + 1642260642 - 1642260642;
                            var10000 = (Integer.rotateLeft(-1300932048 ^ var3, 9) + -1600943349) * -1300932047;

                            try {
                                var5 += 2;
                                var4 = 1094164893 + var3;
                            } catch (ArithmeticException var7) {
                                var4 = (int)(1094164893 + var3 ^ 8970944479792257265L ^ 8970944479792257265L);
                            }
                            break;
                        case -1214903556:
                            var10000 = (Integer.rotateLeft(2004654365 ^ var3, 17) - 2087987646) * 2004654365;
                            var10000 = (int)(-5346275096395453617L ^ var3 ^ -7840622802792561075L);
                            var4 = Integer.reverse(Integer.reverse(645817914 + var3));
                            var10000 = Integer.rotateLeft(1576474405 ^ var3, 14) - 1699310774;
                            var10000 = (int)(-6969961334887355569L ^ var3 ^ -8124349579316915366L);
                            var4 = 1094164893 + var3 ^ -1929220916 ^ -1929220916;
                            var5--;
                            break;
                        case -1052580537:
                            var10000 = Integer.rotateLeft(2095458561 ^ var3, 18) + 607950426;
                            var10000 = (int)(-4732008616023495857L ^ var3 ^ -934352774219902600L);
                            var4 = Integer.reverse(Integer.reverse(1094164893 + var3));
                            var10000 = Integer.rotateRight(-1551123769 ^ var3, 7) - -766952108;
                            var5 += 3;
                            break;
                        case -612951925:
                            var10000 = (Integer.rotateRight(-755873481 ^ var3, 13) - -1883996956) * -755873481;

                            try {
                                var5 -= 4;
                                if ((-3590881037228948211L ^ var3 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var4 = 1094164893 + var3 + 936664703 - 936664703;
                            } catch (IllegalStateException var10) {
                                var4 = 1094164893 + var3 + 1258956212 - 1258956212;
                            }

                            var5 -= 3;
                            break;
                        case -370214342:
                            var10000 = (Integer.rotateLeft(-721107856 ^ var3, 13) + -806262581) * -721107855;
                            Cls_834.id_0022();
                            var4 = 1457500124 + var3 ^ -449204079 ^ -449204079;
                            var5--;
                            break;
                        case 269205805:
                            var10000 = (Integer.rotateRight(-1719371022 ^ var3, 6) + -1687649655) * -1719371021;
                            var4 = Integer.reverse(Integer.reverse(213857924 + var3));
                            var10000 = Integer.rotateRight(1092151823 ^ var3, 11) - -429787380;
                            var4 = 1094164893 + var3 ^ -333148252 ^ -333148252;
                            var10000 = Integer.rotateRight(-1876920541 ^ var3, 5) + 2018249848;
                            var5 += 3;
                            break;
                        case 971600925:
                            var10000 = Integer.rotateLeft(-1637825627 ^ var3, 6) - 840257590;
                            var10000 = (int)(6688528896869329743L ^ var3 ^ 2756347120410236021L);
                            var4 = 36146194 + var3 + -1603677882 - -1603677882;
                            var10000 = (Integer.rotateLeft(-355119624 ^ var3, 16) + 1949438019) * -355119623;

                            try {
                                var5 -= 4;
                                if ((1576366514217895181L ^ var3 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var4 = Integer.reverse(Integer.reverse(1094164893 + var3));
                            } catch (UnsupportedOperationException var8) {
                                var4 = 1094164893 + var3;
                            }

                            var5 -= 2;
                            break;
                        case 1094164893:
                            var10000 = (Integer.rotateRight(136991742 ^ var3, 4) - 25021181) * 136991743;
                            if (Cls_834.id_0021()) {
                                var4 = Integer.reverse(Integer.reverse(-525866299 + var3));
                                var10000 = (Integer.rotateLeft(-2007683920 ^ var3, 4) + -2035414901) * -2007683919;
                                var4 = Integer.reverse(Integer.reverse(1457500124 + var3));
                                var5 += 4;
                            } else {
                                var4 = -370214342 + var3 + -2031291248 - -2031291248;
                            }
                            break;
                        case 1139520038:
                            var10000 = (Integer.rotateLeft(1818494168 ^ var3, 16) + 611988835) * 1818494169;
                            var4 = 669413654 + var3 ^ 1659187302 ^ 1659187302;
                            var10000 = Integer.rotateRight(-434160373 ^ var3, 15) + -500825200;
                            var4 = 1094164893 + var3 ^ -144382345 ^ -144382345;
                            break;
                        case 1457500124:
                            var10000 = Integer.rotateLeft(-1636863679 ^ var3, 6) + 870077978;
                            var10000 = (int)(6691750345679629135L ^ var3 ^ 4866283545833313386L);
                            var2 = this.id_8363.stream().filter(c -> id_7574(var1, c)).findFirst().orElse(null);
                            var4 = (int)(1399526545 + var3 ^ 7611467904398281199L ^ 7611467904398281199L);
                            var10000 = Integer.rotateRight(761366851 ^ var3, 8) + -2094186920;
                            var4 = 2096013958 + var3 + 1544432452 - 1544432452;
                            var5 -= 3;
                            break;
                        case 1699052155:
                            var10000 = (Integer.rotateRight(-334198913 ^ var3, 16) - -1696987236) * -334198913;

                            try {
                                if ((3490479228634257651L ^ var3 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var4 = Integer.reverse(Integer.reverse(1094164893 + var3));
                            } catch (IllegalStateException var6) {
                                var4 = (int)(1094164893 + var3 ^ -7020568050073614397L ^ -7020568050073614397L);
                            }

                            var5 -= 3;
                            break;
                        default:
                            var10000 = Integer.rotateLeft(-431949719 ^ var3, 15) + -432294926;
                            var10000 = (int)(2662285249174891343L ^ var3 ^ 5897607860501210165L);
                            var4 = 1094164893 + var3 + 658263726 - 658263726;
                    }
                } else {
                    var10000 = Integer.rotateLeft(-677347672 ^ var3, 13) + 550303123;

                    try {
                        var5 -= 2;
                        if ((-3566089692431033985L ^ var3 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var4 = 1094164893 + var3 ^ -1133679313 ^ -1133679313;
                    } catch (UnsupportedOperationException var9) {
                        var4 = 1094164893 + var3;
                    }

                    var5--;
                }
            } else {
                int var68 = (Integer.rotateLeft(-380606312 ^ var3, 16) + 1159350691) * -380606311;
                var4 = 1170252757 + var3 + 273454351 - 273454351;
                var68 = Integer.rotateLeft(2135141581 ^ var3, 18) - 1838124046;
                var68 = (int)(-4760020100670231729L ^ var3 ^ -535784207197612493L);
                var4 = 256986415 + var3 ^ 732235987 ^ 732235987;
                var68 = Integer.rotateLeft(1258442948 ^ var3, 12) - 430270199;
                var4 = 1094164893 + var3;
                var5 -= 4;
            }
        }
    }

    public void id_9309(Cls_141 var1) {
        try {
            int var3 = -1548273145;
            var3 = Integer.rotateLeft(var3 * -118718665, 23) ^ -59072774;
            var3 = System.identityHashCode(this) ^ var3;
            var3 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 14);
            int var4 = var3 ^ -1976109565;
            if ((var4 ^ var3) != -1976109565) {
                int var10000 = (696372228 ^ var3) - -398490294;
            }

            if (var1.id_2786().exists()) {
                var1.id_1431();
            }
        } catch (Exception var5) {
            id_9310(System.err, "Error reading file: " + var5.getMessage());
        }
    }

    private static CallSite mu09962uohjln9(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ iq32a0gdvra9d ^ var1.hashCode()) + var5 + mnh0aik38xa3 + var8 ^ iq32a0gdvra9d, 16) + mnh0aik38xa3
                );
            }

            String[] var9 = egzvaiyfg(new String(var7));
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

    public List id_9311() {
        int var1 = 347659736;
        var1 = Integer.rotateLeft(var1 * 762513147, 12) ^ -1534568701;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ 1790962985;
        if ((var2 ^ var1) != 1790962985) {
            int var10000 = (2114400497 ^ var1) - -174106336;
        }

        return this.id_8363;
    }

    private static void id_9310(PrintStream var0, String var1) {
        int var2 = Cls_623.id_9307(1272995022);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -844423811;
        if ((var3 ^ var2) != -844423811) {
            int var10000 = (Integer.rotateRight(-2041888333 ^ var2, 3) + 1199215592) * -2041888333;
        }

        var0.println(var1);
    }

    private static void id_9312(PrintStream var0, String var1) {
        int var2 = Cls_623.id_9307(-1514870014);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -687562311;
        if ((var3 ^ var2) != -687562311) {
            int var10000 = (Integer.rotateRight(1924156091 ^ var2, 17) + -407458848) * 1924156091;
        }

        var0.println(var1);
    }

    public void id_5940(Cls_141 var1) {
        try {
            int var3 = -982948648;
            var3 = Integer.rotateLeft(var3 * -333921971, 6) ^ -599668567;
            var3 = System.identityHashCode(this) ^ var3;
            var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
            int var4 = var3 ^ 1410158915;
            if ((var4 ^ var3) != 1410158915) {
                int var10000 = (-1855703653 ^ var3) - 1375612816;
            }

            if (!id_9313(id_7542(var1))) {
                var1.id_2786().createNewFile();
            }

            var1.id_2787();
        } catch (IOException var5) {
            id_9312(System.err, "Error saving file: " + var5.getMessage());
        }
    }

    public void id_9314() {
        try {
            int var3 = -376432991;
            var3 = Integer.rotateLeft(var3 * -1594226137, 15) ^ 437882074;
            var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 18);
            int var4 = var3 ^ 1850025757;
            if ((var4 ^ var3) != 1850025757) {
                int var10000 = (-2016071236 ^ var3) - -702229104;
            }

            if ((200 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        for (Cls_141 var2 : this.id_8363) {
            id_9315(this, var2);
        }
    }

    public void id_9316() {
        int var3 = -1949941899;
        var3 = Integer.rotateLeft(var3 * -141095503, 26) ^ -573493979;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = var3 ^ -1370384898;
        if ((var4 ^ var3) != -1370384898) {
            int var10000 = (630696587 ^ var3) - -815350273;
        }

        if (!id_9317()) {
            Cls_834.id_0022();
            throw null;
        }

        for (Cls_141 var2 : this.id_8363) {
            this.id_5940(var2);
        }
    }

    public void id_9102(String var1) {
        int var3 = 249733926;
        var3 = Integer.rotateLeft(var3 * 2045079679, 23) ^ -1030371758;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 27);
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ 1489185553;
        if ((var4 ^ var3) != 1489185553) {
            int var10000 = (1445038135 ^ var3) + 67606113;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        Cls_141 var2 = this.id_9308(var1);
        if (var2 != null) {
            id_9318(this, var2);
        }
    }

    public void id_2358(String var1) {
        int var3 = 571320095;
        var3 = Integer.rotateLeft(var3 * -8239475, 5) ^ 2286625;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ 183480312;
        if ((var4 ^ var3) != 183480312) {
            int var10000 = (685902055 ^ var3) - 79033476;
        }

        Cls_141 var2 = this.id_9308(var1);
        if (var2 != null) {
            var2.id_2787();
        }
    }

    private static boolean id_9317() {
        int var0 = -1010923440;
        var0 = Integer.rotateLeft(var0 * 1521717659, 18) ^ -1549804971;
        int var1 = var0 ^ -1812543606;
        if ((var1 ^ var0) != -1812543606) {
            int var10000 = (1346916314 ^ var0) - 1277456615;
        }

        return Cls_834.id_0021();
    }

    private static String[] id_4938(String var0) {
        int var5 = 1967476847;
        var5 = Integer.rotateLeft(var5 * 1859300475, 27) ^ 1503772390;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -1520712576;
        if ((var6 ^ var5) != -1520712576) {
            int var10000 = (-803302161 ^ var5) + -499305584;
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

    private static void id_9318(Cls_586 var0, Cls_141 var1) {
        int var2 = -1705831803;
        var2 = Integer.rotateLeft(var2 * -2010928317, 3) ^ -1835321173;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1778979378;
        if ((var3 ^ var2) != -1778979378) {
            int var10000 = (262537035 ^ var2) - -91770283;
        }

        var0.id_9309(var1);
    }

    private static File id_7542(Cls_141 var0) {
        int var1 = -1684104577;
        var1 = Integer.rotateLeft(var1 * -59283631, 25) ^ 1787086562;
        int var2 = var1 ^ 575954285;
        if ((var2 ^ var1) != 575954285) {
            int var10000 = (-1177893102 ^ var1) + -513576311;
        }

        return var0.id_2786();
    }

    private static boolean id_9313(File var0) {
        int var1 = 679123256;
        var1 = Integer.rotateLeft(var1 * -651804857, 5) ^ -744114435;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 26);
        int var2 = var1 ^ -1570617832;
        if ((var2 ^ var1) != -1570617832) {
            int var10000 = (-1978081504 ^ var1) - -1969016514;
        }

        return var0.exists();
    }

    private static void id_9315(Cls_586 var0, Cls_141 var1) {
        int var2 = Cls_623.id_9307(-660451381);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 22);
        int var3 = var2 ^ -2068872375;
        if ((var3 ^ var2) != -2068872375) {
            int var10000 = Integer.rotateRight(1544408194 ^ var2, 14) + 705258233;
        }

        var0.id_9309(var1);
    }

    private static String[] egzvaiyfg(String var0) {
        return var0.split("\u0002\u001d", -1);
    }
}
