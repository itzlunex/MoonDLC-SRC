package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.stream.Collectors;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3300;

public class Cls_713 {
    private static Gson id_10519 = new Gson();
    private static final int id_5602 = -771669795;
    private static final int id_3368 = -931616253;
    private static final int id_10520 = -1526672193;
    private static final int id_10521 = 737803980;
    private static final int vixc588tz34 = -744504471;
    private static final int b28e0f9e9 = -1852008691;



    private static String id_3061(String var0, int var1, int var2, int var3) {
        int var6 = Cls_348.id_6163(-557028665);
        var6 = var1 ^ var6;
        var6 = var2 ^ var6;
        int var7 = var6 ^ 1383655695;
        if ((var7 ^ var6) != 1383655695) {
            int var10000 = Integer.rotateLeft(-1934326840 ^ var6, 4) + 238654579;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 2014938355) + id_5602 ^ Integer.reverse(var2 + var5 * -1647608339), 7) - id_3368);
        }

        return new String(var4);
    }

    public static String id_4577(class_2960 var0, String var1) {
        int var7 = 1432772387;
        var7 = Integer.rotateLeft(var7 * -431042827, 10) ^ 950685269;
        var7 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var7, 4);
        var7 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var7, 6);
        int var8 = var7 ^ -2004008003;
        if ((var8 ^ var7) != -2004008003) {
            int var10000 = (-571794274 ^ var7) + -1177644052;
        }

        if (!id_10522()) {
            Cls_834.id_0022();
            throw null;
        }

        InputStream var2 = null;
        class_310 var3 = class_310.method_1551();
        if (var3 != null && var3.method_1478() != null) {
            try {
                var2 = id_10523(var3).open(var0);
            } catch (Exception var12) {
            }
        }

        if (var2 == null) {
            var2 = id_9675(var0.method_12832());
        }

        if (var2 == null) {
            String var4 = "assets/" + var0.method_12836() + "/" + var0.method_12832();
            var2 = Cls_713.class.getClassLoader().getResourceAsStream(var4);
            if (var2 == null) {
                var2 = Thread.currentThread().getContextClassLoader().getResourceAsStream(var4);
            }

            if (var2 == null) {
                var2 = Cls_713.class.getResourceAsStream("/" + var4);
            }
        }

        if (var2 == null) {
            throw new RuntimeException(new FileNotFoundException("Resource not found: " + var0));
        }

        try (BufferedReader var13 = new BufferedReader(new InputStreamReader(var2))) {
            return var13.lines().collect(Collectors.joining(var1));
        } catch (IOException var11) {
            throw new RuntimeException(var11);
        }
    }

    public static String id_6637(class_2960 var0) {
        int var1 = -821810610;
        var1 = Integer.rotateLeft(var1 * -88290205, 7) ^ -990588430;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 17);
        int var2 = var1 ^ 1753660522;
        if ((var2 ^ var1) != 1753660522) {
            int var10000 = (-1484614108 ^ var1) + 1983056359;
        }

        return id_4577(var0, "\n");
    }

    private static String id_10429(String var0, int var1, int var2, int var3) {
        int var4 = Cls_348.id_6163(-1368093723);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var1 ^ var4;
        int var5 = var4 ^ 887667505;
        if ((var5 ^ var4) != 887667505) {
            int var10000 = (Integer.rotateLeft(-1701039916 ^ var4, 6) - -1119385369) * -1701039915;
        }

        return id_3061(var0, var1, var2, var3);
    }

    public static Object id_2528(class_2960 var0, Class var1) {
        int var2 = 1759096153;
        var2 = Integer.rotateLeft(var2 * -1902868469, 27) ^ 383264835;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 28);
        int var3 = var2 ^ -70238626;
        if ((var3 ^ var2) != -70238626) {
            int var10000 = (-1828089081 ^ var2) + -1914835934;
        }

        return id_10519.fromJson(id_6637(var0), var1);
    }

    private static class_2960 id_1855(String var0, String var1) {
        int var2 = Cls_348.id_6163(-1911478891);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 2032860872;
        if ((var3 ^ var2) != 2032860872) {
            int var10000 = (Integer.rotateLeft(-147072163 ^ var2, 17) - -191025282) * -147072163;
            var10000 = (int)(3857743611665115983L ^ var2 ^ 1707008407232956099L);
        }

        return class_2960.method_60655(var0, var1);
    }

    public static InputStream id_9675(String var0) {
        int var1 = -1610550448;
        var1 = Integer.rotateLeft(var1 * 1353957689, 6) ^ 1271465717;
        int var2 = var1 ^ -1579193714;
        if ((var2 ^ var1) != -1579193714) {
            int var10000 = (31431134 ^ var1) + 1280205756;
        }

        return Cls_713.class.getResourceAsStream("/assets/" + "MoonDLC".toLowerCase() + "/" + var0);
    }

    private static CallSite wtmxubd4ccz1(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ vixc588tz34 ^ var1.hashCode()) + var5 + b28e0f9e9 + var8 ^ vixc588tz34, 22) + b28e0f9e9
                );
            }

            String[] var9 = xll0gdrbi(new String(var7));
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

    public static class_2960 id_3822(String var0) {
        int var1 = Cls_348.id_6163(287917710);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 20);
        int var2 = var1 ^ 77658451;
        if ((var2 ^ var1) != 77658451) {
            int var10000 = (Integer.rotateLeft(361349085 ^ var1, 5) - -1609835778) * 361349085;
            var10000 = (int)(-2937734677490504881L ^ var1 ^ -2400274452929051737L);
        }

        return class_2960.method_60655("MoonDLC".toLowerCase(), "images/" + var0 + ".png");
    }

    private static class_3300 id_10523(class_310 var0) {
        int var1 = -1580708813;
        var1 = Integer.rotateLeft(var1 * -1184319647, 28) ^ -1303997021;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 8);
        int var2 = var1 ^ -905448197;
        if ((var2 ^ var1) != -905448197) {
            int var10000 = (1808775368 ^ var1) + 362749665;
        }

        return var0.method_1478();
    }

    public static class_2960 id_2868(String var0) {
        int var1 = 408044470;
        var1 = Integer.rotateLeft(var1 * 2145028993, 27) ^ 67065829;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 310210199;
        if ((var2 ^ var1) != 310210199) {
            int var10000 = (170863905 ^ var1) + -1167405365;
        }

        return id_1855("MoonDLC".toLowerCase(), "core/" + var0);
    }

    private static CallSite id_10524(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 107696755;
            var15 = Integer.rotateLeft(var15 * 834533333, 24) ^ -830610;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 27);
            var15 = Integer.rotateLeft((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 17);
            int var16 = var15 ^ 765720556;
            if ((var16 ^ var15) != 765720556) {
                int var10000 = (734569887 ^ var15) + -1770290346;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_10520 ^ var1.hashCode()) + var5 + id_10521 + var8 ^ id_10520, 11) + id_10521);
            }

            String[] var9 = id_10525(new String(var7));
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

    private static String[] id_10525(String var0) {
        int var5 = Cls_348.id_6163(-892680005);
        int var6 = var5 ^ 581058097;
        if ((var6 ^ var5) != 581058097) {
            int var10000 = Integer.rotateRight(-395774326 ^ var5, 16) + 689142257;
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

    private static String[] xll0gdrbi(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_10522() {
        int var0 = 2053478230;
        var0 = Integer.rotateLeft(var0 * -2046825055, 8) ^ -1656292082;
        int var1 = var0 ^ -11917523;
        if ((var1 ^ var0) != -11917523) {
            int var10000 = (-2060472197 ^ var0) - 1856857597;
        }

        return Cls_834.id_0021();
    }
}
