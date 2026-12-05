package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Set;
import net.minecraft.class_10142;
import net.minecraft.class_1044;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

public class Cls_231 extends Cls_248 {
    private static DateTimeFormatter id_0060 = DateTimeFormatter.ofPattern("HH:mm");
    private final Cls_135 id_3636 = new Cls_135(Cls_121.id_2586, " fps", 7.5F, 200L, Cls_195.id_3855);
    private float id_2186 = 0.0F;
    private float Cls_019 = 0.0F;
    private float id_4751 = 0.0F;
    private float id_4752 = 0.0F;
    private float id_0138 = 1.0F;
    private String id_4640 = "";
    private final Cls_442 id_4698 = new Cls_442("Elements", List.of("User", "IP", "FPS", "Time"), Set.of("User", "IP", "FPS", "Time"));
    private final Cls_619 Cls_462 = new Cls_619("Lyrics Bar", List.of("Enabled", "Disabled"), "Enabled");
    private final Cls_650 id_2885 = new Cls_650("Hide on Lyrics", false);
    private final Cls_619 id_4753 = new Cls_619("Logo Side", List.of("Left", "Right"), "Left");
    private final Cls_454 id_4754 = new Cls_454("Widget Size", 0.6F, 1.5F, 0.05F, this.id_1768().getScale(), "%.1f");
    private static final int i2y8m40oo = 1791641745;
    private static final int yov3nk5r3igz2 = 220685327;

    @Override
    public String getName() {
        return "Moondlc Watermark";
    }

    public Cls_231() {
        super(8.0F, 8.0F);
        this.id_4754.id_1769(v -> this.id_4755((Float)v));
        this.id_1771(this.id_4698);
        this.id_1771(this.Cls_462);
        this.id_1771(this.id_2885);
        this.id_1771(this.id_4753);
        this.id_1771(this.id_4754);
    }



    private void id_4756(
        class_4587 var1,
        float var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        float var8,
        float var9,
        float var10,
        Color var11,
        Cls_751 var12,
        Cls_472 var13,
        boolean var14,
        float var15
    ) {
        if (!(var4 <= 1.0F)) {
            Cls_506.id_2733(var1, var2, var3, var4, var5);

            try {
                Cls_373.id_4282(var1, var2, var3, var4, var5, var15, 5.0F);
                Cls_373.Cls_550(var1, var2, var3, var4, var5, 5.0F, 0.18F, var15);
                float var16 = 6.2F;
                float var17 = var2 + var6;
                this.id_4757(var1, var17, var3, var5, var14, var15);
                float var18 = var17 + var16 + var10;
                this.id_1807(var1, var18, var3, var8, var9, var5, var15);
                float var19 = var18 + var8 + var10;
                float var20 = var4 - (var19 - var2) - var6;
                if (var20 > 5.0F && var13 != null) {
                    long var21 = var12 != null ? var12.id_4758() : 0L;
                    id_4759 var23 = var13.id_4760(var21);
                    Cls_506.id_2733(var1, var19, var3, var20, var5);

                    try {
                        float var24 = var3 + var5 / 2.0F - this.Cls_574().id_2731(var7) / 2.0F - 0.4F;
                        if (var23 != null && !var23.id_1469().isEmpty()) {
                            float var53 = 0.0F;
                            float var54 = this.Cls_574().id_1795(" ", var7) + 1.2F;

                            for (id_4285 var57 : var23.id_1469()) {
                                var53 += this.Cls_574().id_1795(var57.id_4761(), var7) + var54;
                            }

                            int var56 = var23.id_4762(var21);
                            float var58 = 0.0F;

                            for (int var59 = 0; var59 < var56; var59++) {
                                var58 += this.Cls_574().id_1795(((id_4285)var23.id_1469().get(var59)).id_4761(), var7) + var54;
                            }

                            id_4285 var60 = var23.id_4763(var21);
                            float var30 = var60 != null ? this.Cls_574().id_1795(var60.id_4761(), var7) : 0.0F;
                            float var31 = var58 + var30 / 2.0F;
                            float var32 = var53 > var20 ? var31 - var20 / 2.0F : 0.0F;
                            var32 = class_3532.method_15363(var32, 0.0F, Math.max(0.0F, var53 - var20));
                            this.id_4751 = class_3532.method_16439(0.12F, this.id_4751, var32);
                            float var33 = var19 - this.id_4751;

                            for (int var34 = 0; var34 < var23.id_1469().size(); var34++) {
                                id_4285 var35 = (id_4285)var23.id_1469().get(var34);
                                String var36 = var35.id_4761();
                                float var37 = this.Cls_574().id_1795(var36, var7);
                                boolean var38 = var21 > var35.id_4764();
                                boolean var39 = var21 >= var35.id_4765() && var21 <= var35.id_4764();
                                boolean var40 = var21 < var35.id_4765();
                                float var41 = 1.0F;
                                if (var39) {
                                    float var42 = var35.Cls_456(var21);
                                    var41 = 1.0F + 0.11F * (float)Math.sin(var42 * 3.141592653589793);
                                }

                                float var62 = var39 ? var37 * var41 : var37;
                                if (var39) {
                                    var1.method_22903();
                                    var1.method_46416(var33 + var37 / 2.0F, var24 + this.Cls_574().id_2731(var7) / 2.0F, 0.0F);
                                    var1.method_22905(var41, var41, 1.0F);
                                    var1.method_46416(-(var33 + var37 / 2.0F), -(var24 + this.Cls_574().id_2731(var7) / 2.0F), 0.0F);
                                    Color var43 = Cls_217.id_1787(Math.round(255.0F * var15));
                                    Color var44 = Cls_217.id_1892(Math.round(255.0F * var15));
                                    this.Cls_574().id_1893(var1, var36, var33, var24, var7, var43, var44, 1.2F, Cls_121.id_2598() * 0.85F);
                                    var1.method_22909();
                                } else if (var38) {
                                    Color var63 = new Color(255, 255, 255, Math.round(240.0F * var15));
                                    this.Cls_574().id_1789(var1, var36, var33, var24, var7, var63, 0.0F);
                                } else {
                                    Color var64 = new Color(175, 175, 185, Math.round(130.0F * var15));
                                    this.Cls_574().id_1789(var1, var36, var33, var24, var7, var64, 0.0F);
                                }

                                var33 += Math.max(var37, var62) + var54;
                            }
                        } else {
                            String var25 = "♪ " + (var13.id_4766().isEmpty() ? "Playing..." : var13.id_4766()) + " ♪";
                            float var26 = this.Cls_574().id_1795(var25, var7);
                            float var27 = var19 + Math.max(0.0F, (var20 - var26) / 2.0F);
                            Color var28 = Cls_217.id_1787(Math.round(255.0F * var15));
                            Color var29 = Cls_217.id_1892(Math.round(255.0F * var15));
                            this.Cls_574().id_1893(var1, var25, var27, var24, var7, var28, var29, 1.2F, 0.05F);
                        }
                    } finally {
                        Cls_506.id_2735(var1);
                    }
                }
            } finally {
                Cls_506.id_2735(var1);
            }
        }
    }

    @Override
    public void id_1772(class_4587 var1) {
        if (mc.field_1724 != null) {
            float var2 = this.id_1773();
            float var3 = 15.0F;
            float var4 = 5.0F;
            float var5 = 6.5F;
            float var6 = 7.5F;
            float var7 = 2.5F;
            float var8 = 5.0F;
            float var9 = 1.0F;
            float var10 = 8.0F;
            float var11 = 4.0F;
            float var12 = this.id_1778(this.id_1768().getX());
            float var13 = this.id_1778(this.id_1768().getY());
            this.id_2186 = class_3532.method_16439(0.1F, this.id_2186, mc.method_47599());
            this.id_3636.id_2736(Math.round(this.id_2186));
            String var14 = mc.method_1558() != null ? mc.method_1558().field_3761 : "singleplayer";
            String var15 = Cls_834.id_4767().id_4768().isEmpty() ? System.getProperty("user.name") : Cls_834.id_4767().id_4768();
            String var16 = LocalTime.now().format(id_0060);
            boolean var17 = this.id_4698.id_4769("User");
            boolean var18 = this.id_4698.id_4769("IP");
            boolean var19 = this.id_4698.id_4769("FPS");
            boolean var20 = this.id_4698.id_4769("Time");
            boolean var21 = this.Cls_462.id_1782("Enabled");
            Cls_751 var22 = Moondlc.getInstance().getMusicTracker();
            boolean var23 = var22 != null && var22.Cls_109() && var22.id_4770() != null;
            boolean var24 = var23 && var22.id_4771();
            Cls_472 var25 = var23 ? var22.id_4772() : null;
            boolean var26 = var25 != null && var25.id_4773() != null && !var25.id_4773().isEmpty();
            String var27 = var23 && var22.id_4770().getMedia() != null ? var22.id_4770().getMedia().getTitle() + " - " + var22.id_4770().getMedia().getArtist() : "";
            if (var21 && var23 && var24 && !var27.isEmpty() && !var27.equals(this.id_4640)) {
                this.id_4640 = var27;
                if (!var26) {
                    Cls_321.id_4774("", "Doesn't have available lyrics", 5000L);
                }
            }

            float var28 = var21 && var23 && var24 && var26 ? 1.0F : 0.0F;
            this.Cls_019 = this.id_1776(this.Cls_019, var28, var2, var24 ? 8.0F : 16.0F);
            boolean var29 = this.id_2885.id_4775() && this.Cls_019 > 0.02F;
            this.id_0138 = this.id_1776(this.id_0138, var29 ? 0.0F : 1.0F, var2, 12.0F);
            boolean var30 = (var17 || var18 || var19 || var20) && this.id_0138 > 0.02F;
            Color var31 = Color.WHITE;
            float var32 = 15.0F;
            float var33 = 12.0F;
            float var34 = 5.0F;
            int var35 = 0;
            if (var17) {
                class_2960 var36 = Cls_530.id_1678();
                float var37 = var36 != null ? 9.0F : Cls_121.Cls_517.id_1795("U", 7.5F);
                var34 += var37 + 2.5F + this.Cls_574().id_1795(var15, 6.5F);
                var35++;
            }

            if (var18) {
                if (var35++ > 0) {
                    var34 += 11.0F;
                }

                var34 += Cls_121.Cls_517.id_1795("W", 7.5F) + 2.5F + this.Cls_574().id_1795(var14, 6.5F);
            }

            if (var19) {
                if (var35++ > 0) {
                    var34 += 11.0F;
                }

                var34 += Cls_121.Cls_517.id_1795("y", 7.5F) + 2.5F + this.id_3636.id_2738(6.5F);
            }

            if (var20) {
                if (var35 > 0) {
                    var34 += 11.0F;
                }

                var34 += Cls_121.id_2593.id_1795("i", 7.5F) + 2.5F + this.Cls_574().id_1795(var16, 6.5F);
            }

            var34 += (var35 > 0 ? 5.0F : 0.0F) + 2.0F;
            float var53 = var34 * this.id_0138;
            this.id_4752 = this.id_1776(this.id_4752, this.id_4753.id_1782("Right") ? 1.0F : 0.0F, var2, 12.0F);
            float var54 = var12;
            float var38 = var30 ? var12 + var53 + 4.0F : var12;
            float var39 = var54 * (1.0F - this.id_4752) + var38 * this.id_4752;
            float var40 = var12 + var32 + 4.0F;
            float var41 = var12;
            float var42 = var40 * (1.0F - this.id_4752) + var41 * this.id_4752;
            this.id_4776(var1, var39, var13, var32, var33);
            if (var30 && var53 > 4.0F) {
                float var43 = this.id_0138;
                Cls_373.id_4282(var1, var42, var13, var53, 15.0F, var43, 5.0F);
                Cls_373.Cls_550(var1, var42, var13, var53, 15.0F, 5.0F, 0.18F, var43);
                float var44 = var13 + 7.5F - 3.75F;
                float var45 = var13 + 7.5F - this.Cls_574().id_2731(6.5F) / 2.0F - 0.7F;
                float var46 = var42 + 5.0F;
                int var47 = 0;
                if (var17) {
                    class_2960 var48 = Cls_530.id_1678();
                    if (var48 != null) {
                        class_1044 var49 = mc.method_1531().method_4619(var48);
                        if (var49 != null) {
                            float var50 = 9.0F;
                            float var51 = var13 + 7.5F - var50 / 2.0F;
                            Cls_058.id_1196.id_3068(var1, var46, var51, var50, var50, var50 / 2.0F, var31, 0.0F, 0.0F, 1.0F, 1.0F, var49.method_4624());
                            var46 += var50 + 2.5F;
                        } else {
                            Cls_121.Cls_517.id_0861(var1, "U", var46, var44, 7.5F, Cls_217.id_1787(Math.round(255.0F * var43)), Cls_217.id_1892(Math.round(255.0F * var43)), 1.1F);
                            var46 += Cls_121.Cls_517.id_1795("U", 7.5F) + 2.5F;
                        }
                    } else {
                        Cls_121.Cls_517.id_0861(var1, "U", var46, var44, 7.5F, Cls_217.id_1787(Math.round(255.0F * var43)), Cls_217.id_1892(Math.round(255.0F * var43)), 1.1F);
                        var46 += Cls_121.Cls_517.id_1795("U", 7.5F) + 2.5F;
                    }

                    this.Cls_574().id_1789(var1, var15, var46, var45, 6.5F, Cls_373.id_1788(var43), 0.0F);
                    var46 += this.Cls_574().id_1795(var15, 6.5F);
                    var47++;
                }

                if (var18) {
                    if (var47++ > 0) {
                        this.id_1807(var1, var46 + 5.0F, var13, 1.0F, 8.0F, 15.0F, var43);
                        var46 += 11.0F;
                    }

                    Cls_121.Cls_517.id_0861(var1, "W", var46, var44, 7.5F, Cls_217.id_1787(Math.round(255.0F * var43)), Cls_217.id_1892(Math.round(255.0F * var43)), 1.1F);
                    var46 += Cls_121.Cls_517.id_1795("W", 7.5F) + 2.5F;
                    this.Cls_574().id_1789(var1, var14, var46, var45, 6.5F, Cls_373.id_1788(var43), 0.0F);
                    var46 += this.Cls_574().id_1795(var14, 6.5F);
                }

                if (var19) {
                    if (var47++ > 0) {
                        this.id_1807(var1, var46 + 5.0F, var13, 1.0F, 8.0F, 15.0F, var43);
                        var46 += 11.0F;
                    }

                    Cls_121.Cls_517.id_0861(var1, "y", var46, var44, 7.5F, Cls_217.id_1787(Math.round(255.0F * var43)), Cls_217.id_1892(Math.round(255.0F * var43)), 1.1F);
                    var46 += Cls_121.Cls_517.id_1795("y", 7.5F) + 2.5F;
                    this.id_3636.id_2729(var1, var46, var45, 6.5F, Cls_373.id_1788(var43));
                    var46 += this.id_3636.id_2738(6.5F);
                }

                if (var20) {
                    if (var47 > 0) {
                        this.id_1807(var1, var46 + 5.0F, var13, 1.0F, 8.0F, 15.0F, var43);
                        var46 += 11.0F;
                    }

                    Cls_121.id_2593.id_1789(var1, "i", var46, var44 + 0.3F, 7.5F, Cls_217.id_1787(Math.round(255.0F * var43)), 0.0F);
                    var46 += Cls_121.id_2593.id_1795("i", 7.5F) + 2.5F;
                    this.Cls_574().id_1789(var1, var16, var46, var45, 6.5F, Cls_373.id_1788(var43), 0.0F);
                }
            }

            float var55 = var30 ? var42 + var53 + 4.0F : var39 + var32 + 4.0F;
            float var56 = 180.0F;
            float var57 = var56 * this.Cls_019;
            if (this.Cls_019 > 0.02F) {
                this.id_4756(var1, var55, var13, var57, 15.0F, 5.0F, 6.5F, 1.0F, 8.0F, 5.0F, var31, var22, var25, var24, this.Cls_019);
            }

            float var62 = var32 + (var30 ? 4.0F + var53 : 0.0F) + (this.Cls_019 > 0.02F ? 4.0F + var57 : 0.0F);
            this.id_1768().setWidth(var62);
            this.id_1768().setHeight(15.0F);
        }
    }

    private void id_1807(class_4587 var1, float var2, float var3, float var4, float var5, float var6, float var7) {
        float var8 = var3 + (var6 - var5) / 2.0F;
        Cls_058.id_1192.id_1790(var1, var2, var8, var4, var5, 0.5F, new Color(255, 255, 255, Math.round(45.0F * var7)));
    }

    private void id_4755(Float var1) {
        this.id_1768().setScale(var1);
        Cls_133.id_1797().id_1798();
    }

    private static String[] rg5gvozw(String var0) {
        return var0.split("\u0005\u001a", -1);
    }

    private void id_4776(class_4587 var1, float var2, float var3, float var4, float var5) {
        Cls_373.id_4282(var1, var2, var3, var4, var4, 1.0F, 5.0F);
        Cls_373.Cls_550(var1, var2, var3, var4, var4, 5.0F, 0.18F, 1.0F);
        float var6 = var2 + (var4 - var5) / 2.0F;
        float var7 = var3 + (var4 - var5) / 2.0F;
        int var8 = (int)(System.currentTimeMillis() / 25L % 120L);
        class_2960 var9 = class_2960.method_60655("moondlc", String.format("textures/images/logo_anim/frame_%03d.png", var8));
        if (mc.method_1478().method_14486(var9).isEmpty()) {
            Matrix4f m = var1.method_23760().method_23761();
            int accent = Cls_217.id_1787(255).getRGB();
            float r = var5 * 0.5F;
            us.movy.moondlc.RenderFallback.fillRoundedRect(m, var6, var7, var5, var5, r, r, r, r, accent);
            us.movy.moondlc.RenderFallback.fillRoundedRect(m, var6 + var5 * 0.28F, var7 + var5 * 0.08F, var5 * 0.72F, var5 * 0.72F, r, r, r, r, 0xFF1A1E2B);
            return;
        }
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, var9);
        Matrix4f var10 = var1.method_23760().method_23761();
        class_287 var11 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
        int var12 = Color.WHITE.getRGB();
        var11.method_22918(var10, var6, var7, 0.0F).method_22913(0.0F, 0.0F).method_39415(var12);
        var11.method_22918(var10, var6, var7 + var5, 0.0F).method_22913(0.0F, 1.0F).method_39415(var12);
        var11.method_22918(var10, var6 + var5, var7 + var5, 0.0F).method_22913(1.0F, 1.0F).method_39415(var12);
        var11.method_22918(var10, var6 + var5, var7, 0.0F).method_22913(1.0F, 0.0F).method_39415(var12);
        class_286.method_43433(var11.method_60800());
        RenderSystem.disableBlend();
    }

    private void id_4757(class_4587 var1, float var2, float var3, float var4, boolean var5, float var6) {
        float var7 = 1.3F;
        float var8 = 1.1F;
        float var9 = var4 * 0.45F;
        float var10 = 2.0F;
        long var11 = System.currentTimeMillis();
        Color var13 = Cls_217.id_1787(Math.round(255.0F * var6));
        Color var14 = Cls_217.id_1892(Math.round(255.0F * var6));

        for (int var15 = 0; var15 < 3; var15++) {
            float var16 = var2 + var15 * (var7 + var8);
            float var17;
            if (var5) {
                float var18 = (float)Math.sin(var11 * 0.008 + var15 * 1.6);
                float var19 = (float)Math.cos(var11 * 0.005 + var15 * 2.1);
                float var20 = (var18 * 0.5F + 0.5F) * 0.6F + (var19 * 0.5F + 0.5F) * 0.4F;
                var17 = var10 + var20 * (var9 - var10);
            } else {
                var17 = var10;
            }

            float var21 = var3 + (var4 - var17) / 2.0F;
            Color var22 = var15 == 1 ? var14 : var13;
            Cls_058.id_1192.id_1790(var1, var16, var21, var7, var17, 0.6F, var22);
        }
    }

    private static CallSite z9ynmf42am(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ i2y8m40oo ^ var1.hashCode() ^ var5 + yov3nk5r3igz2 ^ var8 * 1536734469 ^ i2y8m40oo, 18)
                        ^ yov3nk5r3igz2
                );
            }

            String[] var9 = rg5gvozw(new String(var7));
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
}
