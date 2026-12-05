package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Cls_121 {
    public static final String id_2584 = "sf_pro";
    public static final String Cls_764 = "product_sans";
    private static final Map<String, Cls_148> Cls_014 = new ConcurrentHashMap<>();
    public static final Cls_148 Cls_028 = id_2597("sf_pro/sf_regular");
    public static final Cls_148 id_2585 = id_2597("sf_pro/sf_bold");
    public static final Cls_148 id_2586 = id_2597("sf_pro/sf_medium");
    public static final Cls_148 id_2587 = id_2597("sf_pro/sf_semibold");
    public static final Cls_148 Cls_598 = id_2597("sf_pro/sf_light");
    public static final Cls_148 id_2588 = id_2597("product_sans/productsans_regular");
    public static final Cls_148 id_1879 = id_2597("product_sans/productsans_bold");
    public static final Cls_148 id_1890 = id_2597("product_sans/productsans_medium");
    public static final Cls_148 id_2589 = id_2597("product_sans/productsans_light");
    public static final Cls_148 id_2590 = id_2597("product_sans/productsans_thin");
    public static final Cls_148 Cls_302 = id_2597("product_sans/productsans_black");
    public static final Cls_148 id_2591 = id_2597("other/icomoon");
    public static final Cls_148 id_2592 = id_2597("other/icons_extended");
    public static final Cls_148 Cls_517 = id_2597("other/icomoon");
    public static final Cls_148 id_2593 = id_2597("other/icon_deshux");
    public static final Cls_148 id_2594 = id_2597("other/litkaicons");
    public static final Cls_148 id_2595 = id_2597("other/suissemedium");
    public static final Cls_148 id_2596 = id_2597("msdf/lucide");
    private static final int uunmqm6 = -2001433532;
    private static final int spxemco914 = 466408733;



    public static float id_2598() {
        return 0.1F;
    }

    private static Cls_148 id_2599(String var0) {
        return Cls_148.id_2600(var0, () -> id_2601(var0));
    }

    private static String[] bimg6hwur0(String var0) {
        return var0.split("\u0001\u0012", -1);
    }

    private static Cls_148 id_2601(String var0) {
        try {
            return Cls_148.id_2602().id_2603(var0).id_2604();
        } catch (Throwable t) {
            t.printStackTrace();
            return Cls_148.fallback(var0);
        }
    }

    private static Cls_148 id_2597(String var0) {
        return Cls_014.computeIfAbsent(var0, Cls_121::id_2599);
    }

    public static float id_1201() {
        return 0.07F;
    }

    private static CallSite q3lplhrbh5ejvs(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ uunmqm6 ^ var1.hashCode()) + var5 + spxemco914 + var8 ^ uunmqm6, 6) + spxemco914);
            }

            String[] var9 = bimg6hwur0(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
