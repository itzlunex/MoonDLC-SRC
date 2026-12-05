package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import us.movy.moondlc.Moondlc;

public final class Cls_312 {
    public static Cls_349 id_5705 = new Cls_349(18.0F, 20.0F, 28.0F, 240.0F);
    public static Cls_349 id_4797 = new Cls_349(26.0F, 29.0F, 40.0F, 230.0F);
    public static Cls_349 id_5706 = new Cls_349(240.0F, 242.0F, 248.0F, 255.0F);
    public static Cls_349 id_1988 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    public static Cls_349 Cls_099 = new Cls_349(32.0F, 36.0F, 48.0F, 235.0F);
    public static Cls_349 id_4282 = new Cls_349(165.0F, 95.0F, 255.0F, 255.0F);
    private static final long id_5707 = 500L;
    private static Cls_170 id_5708 = new Cls_170(id_5707, id_5705);
    private static Cls_170 id_5709 = new Cls_170(id_5707, id_4797);
    private static Cls_170 id_5710 = new Cls_170(id_5707, id_5706);
    private static Cls_170 id_5711 = new Cls_170(id_5707, id_1988);
    private static Cls_170 id_4730 = new Cls_170(id_5707, Cls_099);
    private static Cls_170 id_5712 = new Cls_170(id_5707, id_4282);
    private static Cls_170 id_5713 = new Cls_170(id_5707, id_5705);
    private static Cls_170 id_0349 = new Cls_170(id_5707, id_4282);
    private static int id_0093;
    private static Cls_349 id_0091 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private static final int h9684rq = -1833042680;
    private static final int do3b6nme0 = 2042178287;

    private Cls_312() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }



    public static Cls_349 id_5714() {
        return id_5715(id_5711, id_5391().getOutlineColor());
    }

    private static Cls_349 id_5716() {
        Cls_736 var0 = Cls_411.id_1619().id_1638();
        if (var0 == null) {
            Cls_410 var3 = id_5391();
            return var3 == null ? id_4282 : var3.getAccentColor();
        }

        Color var1 = var0.id_1627();
        int var2 = var1.getRGB();
        if (var2 != id_0093) {
            id_0093 = var2;
            id_0091 = new Cls_349(var1.getRed(), var1.getGreen(), var1.getBlue(), var1.getAlpha());
        }

        return id_0091;
    }

    public static Cls_349 AutoToolModule() {
        return id_5715(id_5712, id_5716());
    }

    public static Cls_349 id_5717() {
        return id_5715(id_0349, id_5391().getEnabledModulesColor());
    }

    public static Cls_349 id_5718() {
        return id_5715(id_4730, id_5391().getFlatColor());
    }

    private static Cls_349 id_5715(Cls_170 var0, Cls_349 var1) {
        var0.id_2356(var1);
        return var0.id_2375();
    }

    public static Cls_349 id_2373() {
        return id_5715(id_5710, id_5391().getTextColor());
    }

    private static String[] iwem7rxnjg(String var0) {
        return var0.split("\u0003\u000e", -1);
    }

    public static Cls_349 id_2365() {
        return id_5715(id_5708, id_5391().getBackgroundColor());
    }

    private static CallSite uovmurzp(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ h9684rq ^ var1.hashCode() ^ var5 + do3b6nme0 ^ var8 * 1348155007 ^ h9684rq, 5) ^ do3b6nme0
                );
            }

            String[] var9 = iwem7rxnjg(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static Cls_410 id_5391() {
        return Moondlc.getInstance().getThemeManager().id_2364();
    }

    public static Cls_349 Cls_100() {
        return id_5715(id_5709, id_5391().getAdditionalColor());
    }

    public static Cls_349 id_5719() {
        return id_5715(id_5713, id_5391().getIconsColor());
    }

    public static Cls_349 id_5720() {
        return Cls_349.id_2368.id_0249(255.0F * (id_5391() == Cls_410.id_0523 ? 0.08F : 0.05F));
    }
}
