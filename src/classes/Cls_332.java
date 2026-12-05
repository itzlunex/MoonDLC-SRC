package us.m0vy.moondlc.m0vyguard;

import dev.redstones.mediaplayerinfo.IMediaSession;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_1044;
import net.minecraft.class_4587;
import us.movy.moondlc.Moondlc;

public class Cls_332 extends Cls_248 {
    private static final float id_5982 = 138.0F;
    private static final float id_5983 = 70.0F;
    private static final float id_5984 = 54.0F;
    private static final float id_5985 = 38.0F;
    private static final float id_1521 = 6.5F;
    private static final float id_5986 = 6.5F;
    private static final float id_5987 = 49.0F;
    private static final float id_2370 = 7.6F;
    private static final float id_5988 = 6.2F;
    private static final float id_5989 = 5.8F;
    private static final float id_5990 = 2.4F;
    private final Cls_054 id_5991 = new Cls_054();
    private final Cls_054 id_5992 = new Cls_054();
    private final Cls_054 Cls_478 = new Cls_054();
    private Cls_771 id_5993;
    private long id_5994;
    private boolean id_5995;
    private float id_2710 = 0.0F;
    private final Cls_619 id_5996;
    private final Cls_619 id_5997;
    private final Cls_619 id_5998;
    private final Cls_454 id_5999;
    private static final int t82whxz4awbm = -1042349365;
    private static final int btfo12huxv = -1354923020;

    @Override
    public String getName() {
        return "Moondlc MusicBar";
    }

    public Cls_332() {
        super(0.0F, 7.0F);
        this.id_1768().setWidth(138.0F);
        this.id_1768().setHeight(70.0F);
        this.id_5991.id_1135(150L);
        this.id_5992.id_1135(150L);
        this.Cls_478.id_1135(150L);
        this.id_5996 = new Cls_619("Bar Layout", List.of("Bottom", "Compact"), "Bottom");
        this.id_5997 = new Cls_619("Progress Bar", List.of("Enabled", "Disabled"), "Enabled");
        this.id_5998 = new Cls_619("Time Display", List.of("Enabled", "Disabled"), "Enabled");
        this.id_5999 = new Cls_454("Widget Size", 0.6F, 1.5F, 0.05F, this.id_1768().getScale(), "%.1f");
        this.id_5999.id_1769(v -> this.id_6000((Float)v));
        this.id_1771(this.id_5996);
        this.id_1771(this.id_5997);
        this.id_1771(this.id_5998);
        this.id_1771(this.id_5999);
        Cls_092.id_1921().id_2266(new Cls_775(v -> this.id_6001((Cls_190)v)));
    }



    private void id_6002(Cls_771 var1) {
        boolean var2 = var1.id_6003.getMedia().isPlaying();
        var1.id_6003.playPause();
        this.id_5994 = System.currentTimeMillis();
        this.id_5995 = !var2;
    }

    private boolean id_6004(double var1, double var3, float var5, float var6, float var7, float var8) {
        return var1 >= var5 && var1 <= var5 + var7 && var3 >= var6 && var3 <= var6 + var8;
    }

    private void id_6005(class_4587 var1, Cls_771 var2, float var3, float var4, float var5) {
        class_1044 var6 = var2.id_6006();
        if (var6 != null) {
            Cls_058.id_1196.id_3068(var1, var3, var4, 38.0F, 38.0F, 5.0F, new Color(255, 255, 255, Math.round(255.0F * var5)), 0.0F, 0.0F, 1.0F, 1.0F, var6.method_4624());
        } else {
            Color var7 = Cls_217.id_1905();
            Cls_058.id_1192.id_1790(var1, var3, var4, 38.0F, 38.0F, 5.0F, new Color(var7.getRed(), var7.getGreen(), var7.getBlue(), Math.round(42.0F * var5)));
        }
    }

    @Override
    public void id_1772(class_4587 var1) {
        Cls_771 var2 = null;
        Cls_751 var3 = Moondlc.getInstance().getMusicTracker();
        if (var3 != null && var3.Cls_109()) {
            IMediaSession var4 = var3.id_4770();
            if (var4 != null) {
                var2 = new Cls_771();
                var2.id_6007 = var4.getMedia().getTitle();
                var2.id_2834 = var4.getMedia().getArtist();
                var2.id_6003 = var4;
            }
        }

        if (var2 == null && this.Cls_412()) {
            var2 = new Cls_771();
            var2.id_6007 = "Not Playing";
            var2.id_2834 = "SpeedModule Track Info";
        }

        boolean var21 = var2 != null;
        float var5 = this.id_1773();
        float var6 = this.id_1775(var21, var5);
        if (var21) {
            this.id_5993 = var2;
        } else if (!this.id_0232()) {
            this.id_5993 = null;
            return;
        }

        Cls_771 var7 = var21 ? var2 : this.id_5993;
        if (var7 != null) {
            double var8 = mc.field_1729.method_1603() * mc.method_22683().method_4486() / mc.method_22683().method_4480();
            double var10 = mc.field_1729.method_1604() * mc.method_22683().method_4502() / mc.method_22683().method_4507();
            float var12 = this.id_1768().getScale();
            double var13 = var8;
            double var15 = var10;
            if (var12 != 0.0F) {
                var13 = this.id_1768().getX() + (var8 - this.id_1768().getX()) / var12;
                var15 = this.id_1768().getY() + (var10 - this.id_1768().getY()) / var12;
            }

            float var17 = Math.max(0.0F, this.id_1778(this.id_1768().getX()));
            float var18 = this.id_1778(this.id_1768().getY());
            if (var18 < 0.0F) {
                var18 = 7.0F;
            }

            this.id_2710 = this.id_1776(this.id_2710, this.id_5996.id_1782("Compact") ? 1.0F : 0.0F, var5, 12.0F);
            float var19 = 70.0F * (1.0F - this.id_2710) + 54.0F * this.id_2710;
            var1.method_22903();
            float var20 = 0.92F + 0.08F * var6;
            var1.method_46416(var17 + 69.0F, var18 + var19 / 2.0F, 0.0F);
            var1.method_22905(var20, var20, 1.0F);
            var1.method_46416(-(var17 + 69.0F), -(var18 + var19 / 2.0F), 0.0F);
            Cls_373.id_4282(var1, var17, var18, 138.0F, var19, var6, 8.0F);
            Cls_373.Cls_550(var1, var17, var18, 138.0F, var19, 8.0F, 0.2F, var6);
            this.id_6005(var1, var7, var17 + 6.5F, var18 + 6.5F, var6);
            this.id_0212(var1, var7, var17, var18, var6);
            this.id_6008(var1, var7, var17, var18, var13, var15, var6);
            this.id_6009(var1, var7, var17, var18, var6);
            var1.method_22909();
            this.id_1768().setWidth(138.0F);
            this.id_1768().setHeight(var19);
        }
    }

    private void id_6000(Float var1) {
        this.id_1768().setScale(var1);
        Cls_133.id_1797().id_1798();
    }

    private void id_6009(class_4587 var1, Cls_771 var2, float var3, float var4, float var5) {
        boolean var6 = this.id_5997.id_1782("Enabled");
        boolean var7 = this.id_5998.id_1782("Enabled");
        if (var6 || var7) {
            long var8 = var2.id_6003 != null ? var2.id_6003.getMedia().getPosition() : 0L;
            long var10 = var2.id_6003 != null ? var2.id_6003.getMedia().getDuration() : 0L;
            float var12 = var10 > 0L ? Math.max(0.0F, Math.min(1.0F, (float)var8 / (float)var10)) : 0.0F;
            float var13 = var3 + 10.0F;
            float var14 = 118.0F;
            float var15 = var4 + 62.5F;
            float var16 = var3 + 49.0F;
            float var17 = 79.0F;
            float var18 = var4 + 44.0F;
            float var19 = var13 * (1.0F - this.id_2710) + var16 * this.id_2710;
            float var20 = var14 * (1.0F - this.id_2710) + var17 * this.id_2710;
            float var21 = var15 * (1.0F - this.id_2710) + var18 * this.id_2710;
            if (var7 && this.id_2710 < 0.5F) {
                float var22 = var5 * (1.0F - this.id_2710 * 2.0F);
                this.id_1786().id_1789(var1, this.Cls_704(var8), var19, var4 + 54.5F, 5.8F, Cls_217.id_1787(Math.round(230.0F * var22)), 0.0F);
                String var23 = this.Cls_704(var10);
                this.id_1786().id_1789(var1, var23, var19 + var20 - this.id_1786().id_1795(var23, 5.8F), var4 + 54.5F, 5.8F, Cls_217.id_1787(Math.round(170.0F * var22)), 0.0F);
            }

            if (var6) {
                Color var24 = Cls_217.id_1905();
                Cls_058.id_1192.id_1790(var1, var19, var21, var20, 2.4F, 1.2F, new Color(var24.getRed(), var24.getGreen(), var24.getBlue(), Math.round(56.0F * var5)));
                Cls_058.id_1192.id_1790(var1, var19, var21, var20 * var12, 2.4F, 1.2F, Cls_217.id_1787(Math.round(245.0F * var5)));
            }
        }
    }

    private String Cls_704(long var1) {
        long var3 = var1 % 3600L;
        long var5 = var3 / 60L;
        long var7 = var3 % 60L;
        return String.format("%d:%02d", var5, var7);
    }

    private void id_6008(class_4587 var1, Cls_771 var2, float var3, float var4, double var5, double var7, float var9) {
        Cls_148 var10 = Cls_121.id_2591;
        boolean var11 = var2.id_6003 != null && var2.id_6003.getMedia().isPlaying();
        boolean var12 = System.currentTimeMillis() - this.id_5994 < 1500L ? this.id_5995 : var11;
        float var13 = var3 + 49.0F + 39.5F;
        float var14 = var13 - 18.0F;
        float var15 = var13;
        float var16 = var13 + 18.0F;
        float var17 = 7.0F;
        float var18 = var4 + 38.0F * (1.0F - this.id_2710) + 32.0F * this.id_2710;
        this.Cls_478.JesusModule(this.id_6004(var5, var7, var14 - var17, var18 - var17, var17 * 2.0F, var17 * 2.0F) ? 1.0F : 0.0F, 150L, Cls_381.id_4355);
        this.id_5991.JesusModule(this.id_6004(var5, var7, var15 - var17, var18 - var17, var17 * 2.0F, var17 * 2.0F) ? 1.0F : 0.0F, 150L, Cls_381.id_4355);
        this.id_5992.JesusModule(this.id_6004(var5, var7, var16 - var17, var18 - var17, var17 * 2.0F, var17 * 2.0F) ? 1.0F : 0.0F, 150L, Cls_381.id_4355);
        this.Cls_478.id_1128();
        this.id_5991.id_1128();
        this.id_5992.id_1128();
        this.id_6010(var1, var10, "K", var14, var18, 8.0F + (float)this.Cls_478.id_1127(), var9, 0.82F + 0.18F * (float)this.Cls_478.id_1127());
        this.id_6010(var1, var10, var12 ? "O" : "I", var15, var18, 10.0F + (float)this.id_5991.id_1127(), var9, 0.92F + 0.08F * (float)this.id_5991.id_1127());
        this.id_6010(var1, var10, "L", var16, var18, 8.0F + (float)this.id_5992.id_1127(), var9, 0.82F + 0.18F * (float)this.id_5992.id_1127());
    }

    private void id_3802() {
        HUDModule var1 = HUDModule.id_1874();
        if (var1 != null && var1.id_0007() && var1.id_4110() && this.Cls_361()) {
            Cls_771 var2 = null;
            Cls_751 var3 = Moondlc.getInstance().getMusicTracker();
            if (var3 != null && var3.Cls_109()) {
                IMediaSession var4 = var3.id_4770();
                if (var4 != null) {
                    var2 = new Cls_771();
                    var2.id_6007 = var4.getMedia().getTitle();
                    var2.id_2834 = var4.getMedia().getArtist();
                    var2.id_6003 = var4;
                }
            }

            if (var2 != null && var2.id_6003 != null) {
                Cls_771 var22 = var2;
                double var5 = mc.field_1729.method_1603() * mc.method_22683().method_4486() / mc.method_22683().method_4480();
                double var7 = mc.field_1729.method_1604() * mc.method_22683().method_4502() / mc.method_22683().method_4507();
                float var9 = this.id_1768().getScale();
                double var10 = var5;
                double var12 = var7;
                if (var9 != 0.0F) {
                    var10 = this.id_1768().getX() + (var5 - this.id_1768().getX()) / var9;
                    var12 = this.id_1768().getY() + (var7 - this.id_1768().getY()) / var9;
                }

                float var14 = Math.max(0.0F, this.id_1768().getX());
                float var15 = this.id_1768().getY() < 0.0F ? 7.0F : this.id_1768().getY();
                float var16 = var14 + 49.0F + 39.5F;
                float var17 = var16 - 18.0F;
                float var18 = var16;
                float var19 = var16 + 18.0F;
                float var20 = 7.0F;
                float var21 = var15 + 40.0F * (1.0F - this.id_2710) + 33.0F * this.id_2710;
                if (this.id_6004(var10, var12, var17 - var20, var21 - var20, var20 * 2.0F, var20 * 2.0F)) {
                    CompletableFuture.runAsync(() -> Cls_332.id_6011(var22));
                } else if (this.id_6004(var10, var12, var18 - var20, var21 - var20, var20 * 2.0F, var20 * 2.0F)) {
                    CompletableFuture.runAsync(() -> this.id_6002(var22));
                    if (System.currentTimeMillis() - this.id_5994 > 1500L) {
                        this.id_5995 = !var22.id_6003.getMedia().isPlaying();
                        this.id_5994 = System.currentTimeMillis();
                    } else {
                        this.id_5995 = !this.id_5995;
                    }
                } else if (this.id_6004(var10, var12, var19 - var20, var21 - var20, var20 * 2.0F, var20 * 2.0F)) {
                    CompletableFuture.runAsync(() -> Cls_332.id_1750(var22));
                }
            }
        }
    }

    private static void id_6011(Cls_771 var0) {
        var0.id_6003.previous();
    }

    private void id_6001(Cls_190 var1) {
        if (var1.mouse() && var1.action() == 1 && var1.key() == 0) {
            this.id_3802();
        }
    }

    private void id_0212(class_4587 var1, Cls_771 var2, float var3, float var4, float var5) {
        Cls_148 var6 = Cls_121.id_2586;
        Cls_148 var7 = Cls_121.id_2587;
        float var8 = 79.0F;
        String var9 = var2.id_6007 == null ? "Oczekiwanie..." : var2.id_6007;
        String var10 = var2.id_2834 == null ? "" : var2.id_2834;
        float var11 = var4 + 10.0F * (1.0F - this.id_2710) + 8.0F * this.id_2710;
        var6.id_1789(var1, this.id_1785(var6, var9, 7.6F, var8), var3 + 49.0F, var11, 7.6F, Cls_373.id_1788(var5), 0.0F);
        if (!var10.isEmpty()) {
            float var12 = var4 + 22.0F * (1.0F - this.id_2710) + 18.0F * this.id_2710;
            var7.id_1789(var1, this.id_1785(var7, var10, 6.2F, var8), var3 + 49.0F, var12, 6.2F, Cls_373.id_5657(0.86F * var5), 0.0F);
        }
    }

    private static void id_1750(Cls_771 var0) {
        var0.id_6003.next();
    }

    private void id_6010(class_4587 var1, Cls_148 var2, String var3, float var4, float var5, float var6, float var7, float var8) {
        var2.id_1792(var1, var3, var4, var5 - var6 / 2.0F + 0.75F, var6, new Color(255, 255, 255, Math.round(255.0F * var7 * var8)), 0.0F);
    }

    private static CallSite m31tlvb853byg(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ t82whxz4awbm ^ var1.hashCode()) + var5 + btfo12huxv + var8 ^ t82whxz4awbm, 13) + btfo12huxv
                );
            }

            String[] var9 = do5wmz9dp784(new String(var7));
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

    private static String[] do5wmz9dp784(String var0) {
        return var0.split("\u0003\u0013", -1);
    }
}
