package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1309;
import net.minecraft.class_241;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_742;

public final class Cls_446 implements Cls_595, Cls_144 {
    public static final float id_5674 = 0.5F;
    public static Cls_603 id_4032;
    private static Cls_603 id_7748;
    private static Cls_603 id_2814;
    private static Cls_603 id_6303;
    private static Cls_603 id_7749;
    private static Cls_603 id_4521;
    private static Cls_603 id_7750;
    private static Cls_603 id_7751;
    public static Cls_293 id_6549;
    private static Cls_788 id_7752;
    private static final int vcrthqw = -1147468585;
    private static final int yt8xt9uj = -478665099;



    public static synchronized void id_7509() {
        if (id_4032 == null || id_7751 == null) {
            id_4032 = new Cls_603(class_2960.method_60655("moondlc", "rectangle/data"), class_290.field_1576);
            id_7748 = new Cls_603(class_2960.method_60655("moondlc", "squircle/data"), class_290.field_1576);
            id_6303 = new Cls_603(class_2960.method_60655("moondlc", "squircle_texture/data"), class_290.field_1575);
            id_2814 = new Cls_603(class_2960.method_60655("moondlc", "texture/data"), class_290.field_1575);
            id_7749 = new Cls_603(class_2960.method_60655("moondlc", "border/data"), class_290.field_1576);
            id_4521 = new Cls_603(class_2960.method_60655("moondlc", "loading/data"), class_290.field_1576);
            id_7750 = new Cls_603(class_2960.method_60655("moondlc", "rect/liquidglass"), class_290.field_1575);
            id_7751 = new Cls_603(class_2960.method_60655("moondlc", "gradient_rectangle/data"), class_290.field_1576);
            id_6549 = new Cls_293();
            id_6549.id_5511();
        }
    }

    public static void id_2309(class_4587 var0, class_1309 var1, float var2, float var3, float var4, Cls_146 var5, Cls_574 var6) {
        Cls_097.id_1964(var0, var1, var2, var3, var4, id_7022(var5), id_7753(var6));
    }

    public static Cls_603 id_7754() {
        return id_7748;
    }

    public static void id_2310(class_4587 var0, class_742 var1, float var2, float var3, float var4, Cls_146 var5, Cls_574 var6) {
        Cls_097.id_1986(var0, var1, var2, var3, var4, id_7022(var5), id_7753(var6));
    }

    public static void id_2321(class_4587 var0, float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_097.id_1973(var0, var1, var2, var3, var4, var5, id_7022(var6), id_7753(var7));
    }

    private static Cls_080 id_7644(Cls_752 var0) {
        return var0 == null ? null : Cls_080.id_1609(id_7753(var0.id_7755()), id_7753(var0.id_7756()), id_7753(var0.id_7757()), id_7753(var0.id_7758()));
    }

    public static void id_0492(
        class_4587 var0,
        float var1,
        float var2,
        float var3,
        float var4,
        Cls_146 var5,
        Cls_574 var6,
        float var7,
        float var8,
        Cls_574 var9,
        float var10,
        boolean var11,
        float var12,
        float var13,
        float var14,
        boolean var15
    ) {
        Cls_097.id_1981(var0, var1, var2, var3, var4, id_7022(var5), id_7753(var6), var7, var8, id_7753(var9), var10, var11, var12, var13, var14, var15);
    }

    private static Cls_691 id_7022(Cls_146 var0) {
        return var0 == null ? null : new Cls_691(var0.topLeftRadius(), var0.topRightRadius(), var0.bottomRightRadius(), var0.bottomLeftRadius());
    }

    public static void id_2299(class_4587 var0, class_2960 var1, float var2, float var3, float var4, float var5, Cls_574 var6) {
        Cls_097.id_1298(var0, var1, var2, var3, var4, var5, id_7753(var6));
    }

    public static void id_2306(class_4587 var0, Cls_111 var1, float var2, float var3, float var4, float var5, Cls_574 var6) {
        Cls_097.id_1985(var0, id_7759(var1), var2, var3, var4, var5, id_7753(var6));
    }

    public static void id_0572() {
        Cls_358.id_4176();
    }

    public static void id_2317(class_4587 var0, float var1, float var2, float var3, float var4, float var5, float var6, Cls_146 var7, Cls_574 var8) {
        Cls_097.id_1957(var0, var1, var2, var3, var4, var5, var6, id_7022(var7), id_7753(var8));
    }

    public static void id_0903(
        class_4587 var0,
        float var1,
        float var2,
        float var3,
        float var4,
        Cls_146 var5,
        Cls_574 var6,
        float var7,
        int var8,
        Cls_574 var9,
        float var10,
        boolean var11,
        float var12,
        float var13,
        float var14,
        boolean var15
    ) {
        Cls_097.id_1981(var0, var1, var2, var3, var4, id_7022(var5), id_7753(var6), var7, var8, id_7753(var9), var10, var11, var12, var13, var14, var15);
    }

    public static void id_2316(class_4587 var0, float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_097.id_1980(var0, var1, var2, var3, var4, var5, id_7022(var6), id_7753(var7));
    }

    private static Cls_349 id_7753(Cls_574 var0) {
        return var0 == null ? null : Cls_349.id_1261(var0.id_2304());
    }

    public static void id_7760() {
        Cls_358.id_6285();
    }

    public static void id_2319(class_4587 var0, class_2960 var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_097.id_1969(var0, var1, var2, var3, var4, var5, id_7022(var6), id_7753(var7));
    }

    public static void id_2320(class_4587 var0, class_2960 var1, float var2, float var3, float var4, float var5, Cls_146 var6) {
        Cls_097.id_1987(var0, var1, var2, var3, var4, var5, id_7022(var6));
    }

    public static void id_2296(class_4587 var0, float var1, float var2, float var3, float var4, Cls_146 var5, Cls_574 var6) {
        Cls_097.id_1970(var0, var1, var2, var3, var4, id_7022(var5), id_7753(var6));
    }

    private static Cls_225 id_7759(Cls_111 var0) {
        return var0 == null ? null : Cls_225.valueOf(var0.name());
    }

    public static void id_2297(class_4587 var0, float var1, float var2, float var3, float var4, Cls_146 var5, Cls_752 var6) {
        Cls_097.id_1974(var0, var1, var2, var3, var4, id_7022(var5), id_7644(var6));
    }

    public static void id_2300(
        class_4587 var0, class_2960 var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, Cls_574 var10
    ) {
        Cls_097.Cls_161(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, id_7753(var10));
    }

    public static void id_2308(class_4587 var0, float var1, float var2, float var3, float var4, Cls_574 var5) {
        Cls_097.id_1268(var0, var1, var2, var3, var4, id_7753(var5));
    }

    public static void id_2312(class_4587 var0, class_241 var1, class_241 var2, class_241 var3, class_241 var4, Cls_574 var5, int var6) {
        Cls_097.id_1978(var0, var1, var2, var3, var4, id_7753(var5), var6);
    }

    private static String[] prvh35zol(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static void id_2325(class_4587 var0, float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_097.id_1989(var0, var1, var2, var3, var4, var5, id_7022(var6), id_7753(var7));
    }

    public static void id_2307(class_4587 var0, float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_097.id_0477(var0, var1, var2, var3, var4, var5, id_7022(var6), id_7753(var7));
    }

    public static void id_2311(class_4587 var0, class_241 var1, class_241 var2, Cls_574 var3) {
        Cls_097.id_1976(var0, var1, var2, id_7753(var3));
    }

    public static void id_2324(class_4587 var0, float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_097.id_1977(var0, var1, var2, var3, var4, var5, id_7022(var6), id_7753(var7));
    }

    private static CallSite vlix59urljrgp1(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ vcrthqw ^ var1.hashCode() ^ var5 + yt8xt9uj ^ var8 * -241091259 ^ vcrthqw, 13) ^ yt8xt9uj
                );
            }

            String[] var9 = prvh35zol(new String(var7));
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
}
