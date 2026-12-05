package us.m0vy.moondlc.m0vyguard;

import java.awt.Desktop;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_1011;

public final class Cls_120 {
    private static final int id_2565 = 4627965;
    private static final int id_2566 = 1212060109;
    private static final int id_2567 = 102490400;
    private static final int Cls_216 = -364424345;
    private static final int odei1g4i1dcc = 1803676577;
    private static final int jgo675x4 = -631014731;

    private Cls_120() {
        throw new UnsupportedOperationException("This is a u".concat("tility class ").concat("and cannot be").concat(" instantiated"));
    }



    private static CallSite id_2568(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -81692134;
            var15 = Integer.rotateLeft(var15 * -746082937, 27) ^ -1841758635;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 10);
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 23);
            int var16 = var15 ^ 1348439021;
            if ((var16 ^ var15) != 1348439021) {
                int var10000 = (-1417743881 ^ var15) + 422952253;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_2567 ^ var1.hashCode()) + var5 + Cls_216 + var8 ^ id_2567, 11) + Cls_216);
            }

            String[] var9 = id_2569(new String(var7));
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

    public static String id_2570(String var0) {
        int var3 = -1045047663;
        var3 = Integer.rotateLeft(var3 * -600637595, 13) ^ 1654238711;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        int var4 = var3 ^ -1879141368;
        if ((var4 ^ var3) != -1879141368) {
            int var10000 = (1313555097 ^ var3) + -826888521;
        }

        Pattern var1 = id_2571(id_2572("ꔀꕗꕐꕎꔁꕿꕐꔉꔙꕿꕐꔉꔂꔈꕻꕾꔂꕽꔋꔉꔃ", 904855176 + 927782345, AnimationModule(-287192530) ^ 1113682631, Integer.reverse(-236603112) ^ -1025518849));
        Matcher var2 = var1.matcher(var0);
        return var2.find() ? var2.group(1).replace("\\/", "/") : null;
    }

    private static void id_2573(HttpURLConnection var0, int var1) {
        int var2 = -1263931152;
        var2 = Integer.rotateLeft(var2 * 1276960149, 11) ^ 1015790389;
        var2 = Integer.rotateRight(var1 ^ var2, 19);
        int var3 = var2 ^ -50451932;
        if ((var3 ^ var2) != -50451932) {
            int var10000 = (1213717204 ^ var2) - 1048770741;
        }

        var0.setConnectTimeout(var1);
    }

    private static String[] id_2569(String var0) {
        int var5 = -830965756;
        var5 = Integer.rotateLeft(var5 * -774036533, 26) ^ 175826825;
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 27);
        int var6 = var5 ^ -623967189;
        if ((var6 ^ var5) != -623967189) {
            int var10000 = (347569199 ^ var5) + -2088347330;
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

    public static class_1011 id_1230(BufferedImage var0, boolean var1) {
        int var8 = -204002013;
        var8 = Integer.rotateLeft(var8 * -775533485, 24) ^ -1547497996;
        var8 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var8, 16);
        int var9 = var8 ^ 2083473082;
        if ((var9 ^ var8) != 2083473082) {
            int var10000 = (-1879544935 ^ var8) + 2113451230;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        int var2 = var0.getWidth();
        int var3 = var0.getHeight();
        class_1011 var4 = new class_1011(var2, var3, true);

        for (int var5 = 0; var5 < var3; var5++) {
            for (int var6 = 0; var6 < var2; var6++) {
                int var7 = var0.getRGB(var6, var5);
                var4.method_61941(var6, var5, var7);
            }
        }

        return var4;
    }

    private static String id_2574(String var0, int var1, int var2, int var3) {
        int var4 = -1377606404;
        var4 = Integer.rotateLeft(var4 * 1435576551, 27) ^ 70969133;
        int var5 = var4 ^ 1390671114;
        if ((var5 ^ var4) != 1390671114) {
            int var10000 = (-16739850 ^ var4) + 1352970505;
        }

        return id_2572(var0, var1, var2, var3);
    }

    private static int AnimationModule(int var0) {
        int var1 = -1512380808;
        var1 = Integer.rotateLeft(var1 * -195849361, 25) ^ -1171580501;
        int var2 = var1 ^ -1917491955;
        if ((var2 ^ var1) != -1917491955) {
            int var10000 = (678396789 ^ var1) + 958896698;
        }

        return Integer.reverse(var0);
    }

    private static CallSite tgvy832mj3b(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ odei1g4i1dcc ^ var1.hashCode() ^ var5 + jgo675x4 ^ var8 * 55248263 ^ odei1g4i1dcc, 22) ^ jgo675x4
                );
            }

            String[] var9 = bf7lpyfitm61x(new String(var7));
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

    private static String[] bf7lpyfitm61x(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static String id_2575(String var0) throws IOException {
        int var6 = 1857643470;
        var6 = Integer.rotateLeft(var6 * -436378513, 27) ^ 180168688;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        int var7 = var6 ^ 1131333304;
        if ((var7 ^ var6) != 1131333304) {
            int var10000 = (769107318 ^ var6) - 1481688659;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        URL var1 = new URL(var0);
        HttpURLConnection var2 = (HttpURLConnection)var1.openConnection();
        id_2576(var2, "User-Agent", "Mozilla/5.0");
        id_2573(var2, -1830026963 + 1830031963);
        var2.setReadTimeout(-1267605024 ^ -1267611920);

        try (InputStream var3 = var2.getInputStream()) {
            return new String(var3.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private static String id_2577(String var0, int var1, int var2, int var3) {
        int var4 = -1410502270;
        var4 = Integer.rotateLeft(var4 * -1056730599, 6) ^ 1727432369;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var3 ^ var4;
        int var5 = var4 ^ -2080544789;
        if ((var5 ^ var4) != -2080544789) {
            int var10000 = (672142953 ^ var4) - 2112426729;
        }

        return id_2572(var0, var1, var2, var3);
    }

    public static void id_2578(String var0) {
        try {
            int var2 = -1589359151;
            var2 = Integer.rotateLeft(var2 * 1545421737, 7) ^ 260534563;
            int var3 = var2 ^ -787085578;
            if ((var3 ^ var2) != -787085578) {
                int var10000 = (1884441383 ^ var2) - -1378460684;
            }

            Desktop.getDesktop().browse(new URI(var0));
        } catch (Exception var4) {
            id_2579(System.err, "Failed to open link: " + var0 + " - " + var4.getMessage());
        }
    }

    private static void id_2580(InputStream var0) {
        int var1 = 1791395580;
        var1 = Integer.rotateLeft(var1 * 576285765, 9) ^ 1322092313;
        int var2 = var1 ^ 912955619;
        if ((var2 ^ var1) != 912955619) {
            int var10000 = (1554783775 ^ var1) + 391553902;
        }

        try {
            var0.close();
        } catch (java.io.IOException ignored) {
        }
    }

    private static String id_2572(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 1251927516;
            var6 = Integer.rotateLeft(var6 * 605617671, 13) ^ -410728607;
            var6 = Integer.rotateRight(var1 ^ var6, 18);
            var6 = var2 ^ var6;
            int var7 = var6 ^ -963996317;
            if ((var7 ^ var6) != -963996317) {
                int var10000 = (-1944817473 ^ var6) - 1524122416;
            }

            if ((886 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 188100133) + var5 ^ id_2565, 3) ^ var2 + id_2566);
        }

        return new String(var4);
    }

    private static String Cls_042(String var0, int var1, int var2, int var3) {
        int var4 = 2093312526;
        var4 = Integer.rotateLeft(var4 * 1868170921, 18) ^ -1331820018;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 9);
        var4 = Integer.rotateLeft(var1 ^ var4, 12);
        int var5 = var4 ^ 495350124;
        if ((var5 ^ var4) != 495350124) {
            int var10000 = (1631787874 ^ var4) + 1338020011;
        }

        return id_2572(var0, var1, var2, var3);
    }

    private static void id_2579(PrintStream var0, String var1) {
        int var2 = id_2581.id_2582(-1893366985);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1133016619;
        if ((var3 ^ var2) != 1133016619) {
            int var10000 = (Integer.rotateLeft(-861014756 ^ var2, 12) - -848409185) * -861014755;
        }

        var0.println(var1);
    }

    private static Pattern id_2571(String var0) {
        int var1 = 2039369701;
        var1 = Integer.rotateLeft(var1 * 1271730835, 25) ^ 622985232;
        int var2 = var1 ^ -1484134357;
        if ((var2 ^ var1) != -1484134357) {
            int var10000 = (-569923634 ^ var1) + -1145889248;
        }

        return Pattern.compile(var0);
    }

    private static String id_2583(String var0, int var1, int var2, int var3) {
        int var4 = 664256230;
        var4 = Integer.rotateLeft(var4 * 1587524827, 11) ^ 841076791;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ 2033455661;
        if ((var5 ^ var4) != 2033455661) {
            int var10000 = (1587784907 ^ var4) - -1915317652;
        }

        return id_2572(var0, var1, var2, var3);
    }

    private static void id_2576(HttpURLConnection var0, String var1, String var2) {
        int var3 = 329637029;
        var3 = Integer.rotateLeft(var3 * 1972138457, 11) ^ -327635082;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        var3 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var3, 14);
        int var4 = var3 ^ 1003090879;
        if ((var4 ^ var3) != 1003090879) {
            int var10000 = (678178586 ^ var3) - -5291699;
        }

        var0.setRequestProperty(var1, var2);
    }
}
