package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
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

    private Cls_312() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static Cls_349 id_5714() {
        return id_5715(id_5711, Moondlc.getInstance().getThemeManager().id_2364().getOutlineColor());
    }

    private static Cls_349 id_5716() {
        Cls_736 var0 = Cls_411.id_1619().id_1638();
        if (var0 == null) {
            Cls_410 var3 = Moondlc.getInstance().getThemeManager().id_2364();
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
        return id_5715(id_0349, Moondlc.getInstance().getThemeManager().id_2364().getEnabledModulesColor());
    }

    public static Cls_349 id_5718() {
        return id_5715(id_4730, Moondlc.getInstance().getThemeManager().id_2364().getFlatColor());
    }

    private static Cls_349 id_5715(Cls_170 var0, Cls_349 var1) {
        var0.id_2356(var1);
        return var0.id_2375();
    }

    public static Cls_349 id_2373() {
        return id_5715(id_5710, Moondlc.getInstance().getThemeManager().id_2364().getTextColor());
    }

    public static Cls_349 id_2365() {
        return id_5715(id_5708, Moondlc.getInstance().getThemeManager().id_2364().getBackgroundColor());
    }

    public static Cls_349 Cls_100() {
        return id_5715(id_5709, Moondlc.getInstance().getThemeManager().id_2364().getAdditionalColor());
    }

    public static Cls_349 id_5719() {
        return id_5715(id_5713, Moondlc.getInstance().getThemeManager().id_2364().getIconsColor());
    }

    public static Cls_349 id_5720() {
        return Cls_349.id_2368.id_0249(255.0F * (Moondlc.getInstance().getThemeManager().id_2364() == Cls_410.id_0523 ? 0.08F : 0.05F));
    }
}
