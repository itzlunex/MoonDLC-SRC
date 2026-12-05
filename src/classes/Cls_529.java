package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_7833;
import net.minecraft.class_7923;
import us.movy.moondlc.Moondlc;

public class Cls_529 extends Cls_797 implements Cls_341 {
    public static final float id_8571 = 185.0F;
    public static final float id_8572 = 24.0F;
    public static final float id_4268 = 250.0F;
    public static final float id_8573 = 226.0F;
    private static final float id_8574 = 8.0F;
    private static final float id_5441 = 10.0F;
    private static final float id_1110 = 6.0F;
    private static final float id_5667 = 9.0F;
    private static Cls_349 id_3111 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private static Cls_349 id_6883 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private static Cls_349 id_7611 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private static Cls_349 id_4960 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private static Cls_349 id_8575 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private static Cls_349 id_8576 = new Cls_349(239.0F, 68.0F, 68.0F, 255.0F);
    private static Cls_349 id_8577 = new Cls_349(245.0F, 158.0F, 11.0F, 255.0F);
    private static Cls_349 NameProtectModule = new Cls_349(34.0F, 197.0F, 94.0F, 255.0F);
    private static class_2960 id_8578 = class_2960.method_60655("moondlc", "textures/iconpack/close.png");
    private static class_2960 id_5928 = class_2960.method_60655("moondlc", "textures/iconpack/minimize.png");
    private static class_2960 id_8579 = class_2960.method_60655("moondlc", "textures/iconpack/icons8-full-screen-48.png");
    private final Cls_160 id_8580;
    private final Cls_445 id_8581;
    private final Cls_740 id_8582;
    private final Cls_740 id_5362;
    private final Cls_740 id_1460;
    private final Cls_331 id_8583 = new Cls_331();
    private final Map<Cls_214, Cls_740> id_8584 = new HashMap<>();
    private final Map<Cls_366, Cls_740> id_8585 = new HashMap<>();
    private final Map<Cls_528, Cls_740> id_8586 = new HashMap<>();
    private final Map<Cls_528, Cls_740> id_8587 = new HashMap<>();
    private final Map<Cls_575, Cls_740> Cls_604 = new HashMap<>();
    private final Map<Cls_575, Cls_740> id_6042 = new HashMap<>();
    private final Map<Cls_575, Cls_740> id_3231 = new HashMap<>();
    private final Map<Cls_575, Cls_740> id_4353 = new HashMap<>();
    private final Map<Cls_208, Cls_740> id_8588 = new HashMap<>();
    private boolean id_1130 = false;
    private Cls_366 id_5718 = null;
    private Cls_528 id_8589 = null;
    private int id_8590 = 0;
    private Cls_575 id_1564 = null;
    private Cls_208 id_8591 = null;
    private final float[] id_8592 = new float[3];
    private int id_8593 = -1;
    private Cls_095 id_8594 = null;
    private Cls_682 id_8595 = null;
    private Cls_350 id_3591 = null;
    private final Cls_740 id_8596 = new Cls_740(240L, 0.0F, Cls_546.Cls_367);
    private final Cls_008 id_8597;
    private final Cls_331 id_0222 = new Cls_331();
    private static List id_1694 = new java.util.concurrent.CopyOnWriteArrayList<>();
    private boolean id_6898 = true;
    private boolean id_2702 = false;
    private boolean id_6860 = false;
    private float id_0950;
    private float id_3781;
    private static final int bw5gsg3zpe53x = -1702690493;
    private static final int z89oi6u = -641823139;

    public Cls_529(Cls_160 var1, Cls_445 var2, float var3, float var4) {
        this.id_8580 = var1;
        this.id_8581 = var2;
        this.id_0233 = var3;
        this.id_0245 = var4;
        this.id_0246 = 185.0F;
        this.id_0238 = 24.0F;
        this.id_8583.id_5931(14.0);
        this.id_0222.id_5931(14.0);
        this.id_8582 = new Cls_740(240L, 0.0F, Cls_546.Cls_367);
        this.id_5362 = new Cls_740(240L, 0.0F, Cls_546.Cls_367);
        this.id_1460 = new Cls_740(200L, var1.id_3015().id_0007() ? 1.0F : 0.0F, Cls_546.Cls_367);
        this.id_8597 = new Cls_008(Cls_295.id_2372.id_1295(7.5F));
        this.id_8597.id_0260("Search blocks...");
        this.id_8597.Cls_144(new Cls_349(30.0F, 30.0F, 35.0F, 255.0F));
    }



    private float Cls_213(Cls_128 var1, Cls_528 var2, float var3, float var4, float var5, float var6, Cls_349 var7, boolean var8) {
        float var9 = (var2.id_3350() - var2.id_2248()) / (var2.id_2254() - var2.id_2248());
        float var10 = (var2.id_7619() - var2.id_2248()) / (var2.id_2254() - var2.id_2248());
        Cls_349 var11 = var8 ? Cls_312.id_1988 : new Cls_349(24.0F, 24.0F, 27.0F, 255.0F);
        Cls_349 var12 = var8 ? new Cls_349(20.0F, 20.0F, 20.0F, 255.0F) : new Cls_349(228.0F, 228.0F, 231.0F, 255.0F);
        Cls_349 var13 = var8 ? new Cls_349(35.0F, 35.0F, 35.0F, 255.0F) : new Cls_349(220.0F, 220.0F, 225.0F, 255.0F);
        Cls_740 var14 = this.id_8586.computeIfAbsent(var2, k -> Cls_529.id_8598(var9, k));
        Cls_740 var15 = this.id_8587.computeIfAbsent(var2, k -> Cls_529.id_8599(var10, k));
        if (this.id_8589 == var2) {
            var14.id_3293(var9);
            var15.id_3293(var10);
        } else {
            var14.id_0255(var9);
            var15.id_0255(var10);
        }

        float var16 = var14.id_0228();
        float var17 = var15.id_0228();
        var1.drawText(Cls_295.id_2372.id_1295(8.0F), id_7332(var2.getName()), var3, var4, var11.id_0251(var6));
        String var18 = String.format(Locale.US, "%.1f-%.1f", var2.id_3350(), var2.id_7619());
        float var19 = Cls_295.id_1147.id_1295(7.5F).id_0234(var18);
        var1.drawText(Cls_295.id_1147.id_1295(7.5F), var18, var3 + var5 - var19, var4 + 10.0F, var11.id_0251(var6));
        float var20 = var3;
        float var21 = var4 + 11.0F;
        float var22 = var5 - 38.0F;
        var1.drawRoundedRect(var20, var21, var22, 4.0F, Cls_691.all(2.0F), var12.id_0251(var6));
        if (!var8) {
            var1.drawRoundedBorder(var20, var21, var22, 4.0F, 0.18F, Cls_691.all(2.0F), var13.id_0251(var6));
        }

        float var23 = var20 + var22 * var16;
        float var24 = Math.max(0.0F, var22 * (var17 - var16));
        if (var24 > 0.0F) {
            var1.drawRoundedRect(var23, var21, var24, 4.0F, Cls_691.all(2.0F), var7.id_0251(var6));
        }

        float var25 = 8.0F;
        float var26 = var20 + var22 * var16 - var25 / 2.0F;
        float var27 = var20 + var22 * var17 - var25 / 2.0F;
        float var28 = var21 + 2.0F - var25 / 2.0F;
        var1.drawShadow(var26, var28, var25, var25, 4.0F, Cls_691.all(var25 / 2.0F), Cls_312.Cls_099.id_0251(0.22F * var6));
        var1.drawRoundedRect(var26, var28, var25, var25, Cls_691.all(var25 / 2.0F), Cls_312.id_1988.id_0251(var6));
        var1.drawRoundedBorder(
            var26,
            var28,
            var25,
            var25,
            0.4F,
            Cls_691.all(var25 / 2.0F),
            (var8 ? new Cls_349(55.0F, 55.0F, 60.0F, 255.0F) : new Cls_349(200.0F, 200.0F, 205.0F, 255.0F)).id_0251(var6)
        );
        var1.drawRoundedRect(var26 + 2.0F, var28 + 2.0F, var25 - 4.0F, var25 - 4.0F, Cls_691.all((var25 - 4.0F) / 2.0F), var7.id_0251(var6));
        var1.drawShadow(var27, var28, var25, var25, 4.0F, Cls_691.all(var25 / 2.0F), Cls_312.Cls_099.id_0251(0.22F * var6));
        var1.drawRoundedRect(var27, var28, var25, var25, Cls_691.all(var25 / 2.0F), Cls_312.id_1988.id_0251(var6));
        var1.drawRoundedBorder(
            var27,
            var28,
            var25,
            var25,
            0.4F,
            Cls_691.all(var25 / 2.0F),
            (var8 ? new Cls_349(55.0F, 55.0F, 60.0F, 255.0F) : new Cls_349(200.0F, 200.0F, 205.0F, 255.0F)).id_0251(var6)
        );
        var1.drawRoundedRect(var27 + 2.0F, var28 + 2.0F, var25 - 4.0F, var25 - 4.0F, Cls_691.all((var25 - 4.0F) / 2.0F), var7.id_0251(var6));
        if (Cls_066.id_1361(var20, var21 - 5.0F, var22, 14.0, var1)) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        return 19.0F;
    }

    public float id_8600() {
        if (this.id_2702) {
            return 24.0F;
        }

        float var1 = this.id_8601();
        float var2 = id_1358.id_7597();
        float var3 = Math.max(40.0F, var2 - this.id_0245 - 24.0F - 12.0F);
        float var4 = Math.min(Math.min(226.0F, var3), var1);
        return 24.0F + var4;
    }

    private static String id_7332(String var0) {
        if (var0 != null && !var0.isEmpty()) {
            String var1 = Cls_681.id_1398(var0);
            if (var1.equals(var0) && (var0.startsWith("setting.") || var0.startsWith("module.") || var0.startsWith("settings.") || var0.startsWith("modules."))
                )
             {
                var1 = var1.substring(var1.lastIndexOf(46) + 1);
            }

            if (!var1.matches(".*\\d+.*") || !var1.contains(".") && !var1.contains("+")) {
                var1 = var1.replaceAll("([a-z])([A-Z])", "$1 $2");
                if (!var1.isEmpty() && Character.isLowerCase(var1.charAt(0))) {
                    var1 = Character.toUpperCase(var1.charAt(0)) + var1.substring(1);
                }

                return var1;
            } else {
                return var1;
            }
        } else {
            return "";
        }
    }

    public void Cls_104(double var1, double var3) {
        if (this.id_6860) {
            float var5 = id_1358.id_7596();
            float var6 = id_1358.id_7597();
            this.id_0233 = class_3532.method_15363((float)(var1 - this.id_0950), 0.0F, var5 - 185.0F);
            this.id_0245 = class_3532.method_15363((float)(var3 - this.id_3781), 0.0F, var6 - 24.0F);
        }

        if (this.id_5718 != null) {
            float var19 = this.id_0233 + 9.0F;
            float var22 = 167.0F;
            float var7 = var19;
            float var8 = var22 - 32.0F;
            float var9 = class_3532.method_15363((float)((var1 - var7) / var8), 0.0F, 1.0F);
            float var10 = this.id_5718.id_2624() + var9 * (this.id_5718.id_2625() - this.id_5718.id_2624());
            float var11 = this.id_5718.Cls_204();
            if (var11 > 0.0F) {
                var10 = this.id_5718.id_2624() + Math.round((var10 - this.id_5718.id_2624()) / var11) * var11;
            }

            this.id_5718.id_2628(var10);
            Cls_740 var12 = (Cls_740)this.id_8585.get(this.id_5718);
            if (var12 != null) {
                var12.id_3293(var9);
            }
        }

        if (this.id_8589 != null) {
            float var20 = this.id_0233 + 9.0F;
            float var23 = 167.0F;
            float var25 = var20;
            float var27 = var23 - 38.0F;
            float var29 = class_3532.method_15363((float)((var1 - var25) / var27), 0.0F, 1.0F);
            float var31 = this.id_8589.id_2248() + var29 * (this.id_8589.id_2254() - this.id_8589.id_2248());
            if (this.id_8590 == 1) {
                this.id_8589.id_5504(Math.min(var31, this.id_8589.id_7619()));
            } else if (this.id_8590 == 2) {
                this.id_8589.id_7622(Math.max(var31, this.id_8589.id_3350()));
            }

            float var33 = (this.id_8589.id_3350() - this.id_8589.id_2248()) / (this.id_8589.id_2254() - this.id_8589.id_2248());
            float var35 = (this.id_8589.id_7619() - this.id_8589.id_2248()) / (this.id_8589.id_2254() - this.id_8589.id_2248());
            Cls_740 var13 = (Cls_740)this.id_8586.get(this.id_8589);
            Cls_740 var14 = (Cls_740)this.id_8587.get(this.id_8589);
            if (var13 != null) {
                var13.id_3293(var33);
            }

            if (var14 != null) {
                var14.id_3293(var35);
            }
        }

        if (this.id_8591 != null && this.id_8593 >= 0) {
            float var21 = (float)(-this.id_8583.id_1682());
            float var24 = this.id_0245 + 24.0F + 6.0F + var21;
            float var26 = this.id_0233 + 9.0F;
            float var28 = 167.0F;
            float var30 = var24;

            for (Cls_113 var34 : this.id_8580.id_3015().id_1382()) {
                if (var34.id_1936()) {
                    if (var34 == this.id_8591) {
                        float var36 = var30 + 16.0F;
                        float var37 = 42.0F;
                        float var38 = 9.0F;
                        float var15 = var36 + var37 + 5.0F;
                        float var16 = 9.0F;
                        float var17 = var15 + var38 + 4.0F;
                        if (this.id_8593 == 0) {
                            this.id_8592[1] = class_3532.method_15363(((float)var1 - var26) / var28, 0.0F, 1.0F);
                            this.id_8592[2] = 1.0F - class_3532.method_15363(((float)var3 - var36) / var37, 0.0F, 1.0F);
                            int var18 = Color.HSBtoRGB(this.id_8592[0], this.id_8592[1], this.id_8592[2]);
                            this.id_8591.id_4152(new Cls_349(var18 >> 16 & 0xFF, var18 >> 8 & 0xFF, var18 & 0xFF, this.id_8591.id_0337().id_0326()));
                        } else if (this.id_8593 == 1) {
                            this.id_8592[0] = class_3532.method_15363(((float)var1 - var26) / var28, 0.0F, 1.0F);
                            int var39 = Color.HSBtoRGB(this.id_8592[0], this.id_8592[1], this.id_8592[2]);
                            this.id_8591.id_4152(new Cls_349(var39 >> 16 & 0xFF, var39 >> 8 & 0xFF, var39 & 0xFF, this.id_8591.id_0337().id_0326()));
                        } else if (this.id_8593 == 2 && this.id_8591.id_4151()) {
                            float var40 = class_3532.method_15363(((float)var1 - var26) / var28, 0.0F, 1.0F);
                            this.id_8591.id_4152(new Cls_349(this.id_8591.id_0337().id_0349(), this.id_8591.id_0337().id_0325(), this.id_8591.id_0337().id_0352(), var40 * 255.0F));
                        }
                        break;
                    }

                    var30 += this.id_7004(var34) + 6.0F;
                }
            }
        }
    }

    private static Cls_740 id_0892(Cls_208 var0) {
        return new Cls_740(220L, 0.0F, Cls_546.Cls_367);
    }

    public void id_1754(double var1, double var3) {
        this.Cls_104(var1, var3);
    }

    @Override
    public void id_0230(double var1, double var3, Cls_402 var5) {
        float var6 = this.id_8582.id_0228();
        if (!(var6 < 0.01F)) {
            if (this.id_8594 != null && var5 != null) {
                this.id_8594.id_0887(var5.getButtonIndex());
                this.id_8594 = null;
            } else {
                float var7 = this.id_1130 ? this.id_0246 : 185.0F;
                float var8 = this.id_0245;
                float var9 = var8 + 7.0F;
                float var10 = this.id_0233 + var7 - (this.id_1130 ? 4.0F : 9.0F) - 10.0F;
                float var11 = var10 - 10.0F - 3.0F;
                float var12 = this.id_1130 ? var10 - 10.0F - 4.0F : var11 - 10.0F - 3.0F;
                float var13 = id_1358.id_7597();
                float var14 = this.id_8601();
                float var15 = Math.max(40.0F, var13 - this.id_0245 - 24.0F - 12.0F);
                float var16 = Math.min(Math.min(226.0F, var15), var14);
                float var17 = 24.0F + (this.id_1130 ? Math.max(0.0F, this.id_0238 - 24.0F) : var16);
                if (this.id_3591 != null && this.id_8596.id_0228() > 0.05F) {
                    float var18 = var7;
                    float var19 = 118.0F;
                    float var20 = this.id_0233;
                    float var21 = var8 + var17 + 5.0F;
                    if (var21 + var19 > var13 - 5.0F) {
                        var21 = Math.max(5.0F, var8 - var19 - 5.0F);
                    }

                    float var22 = var20 + 6.0F;
                    float var23 = var21 + 6.0F;
                    float var24 = var18 - 12.0F;
                    float var25 = 14.0F;
                    if (Cls_066.id_1351(var22, var23, var24, var25, var1, var3)) {
                        this.id_8597.id_0236(true);
                        this.id_8597.id_0230(var1, var3, var5);
                        return;
                    }

                    this.id_8597.id_0236(false);
                    float var26 = var20 + 6.0F;
                    float var27 = var21 + 26.0F;
                    float var28 = var18 - 12.0F;
                    float var29 = var19 - 30.0F;
                    if (Cls_066.id_1351(var20, var27, var18, var29, var1, var3)) {
                        String var30 = this.id_8597.id_0259().trim().toLowerCase();
                        List<class_2248> var31 = id_4549().stream().filter(b -> Cls_529.id_1465(var30, b)).toList();
                        float var32 = 14.0F;
                        float var33 = 2.0F;
                        float var34 = (float)(-this.id_0222.id_1682());
                        float var35 = var27 + var34;

                        for (class_2248 var37 : var31) {
                            if (Cls_066.id_1351(var26, var35, var28, var32, var1, var3)) {
                                if (this.id_3591.id_5811(var37)) {
                                    this.id_3591.id_6218(var37);
                                    Cls_582.id_7294.play(0.8F);
                                } else {
                                    this.id_3591.id_6217(var37);
                                    Cls_582.id_8602.play(0.8F);
                                }

                                return;
                            }

                            var35 += var32 + var33;
                        }

                        return;
                    }

                    if (Cls_066.id_1351(var20, var21, var18, var19, var1, var3)) {
                        return;
                    }
                }

                if (Cls_066.id_1351(var10, var9, 10.0, 10.0, var1, var3)) {
                    Cls_582.id_3603.play(0.8F);
                    if (this.id_1130) {
                        this.id_8581.closeDockedSettings();
                    } else {
                        this.id_6898 = false;
                    }
                } else if (!this.id_1130 && Cls_066.id_1351(var11, var9, 10.0, 10.0, var1, var3)) {
                    this.id_2702 = !this.id_2702;
                } else if (Cls_066.id_1351(var12, var9, 10.0, 10.0, var1, var3)) {
                    if (this.id_1130) {
                        this.id_8581.undockSettingsTab(this);
                    } else {
                        this.id_8581.mergeSettingsTab(this);
                    }
                } else {
                    float var38 = 20.0F;
                    float var39 = 11.0F;
                    float var40 = var12 - 6.0F - var38;
                    float var41 = var8 + (24.0F - var39) / 2.0F;
                    if (Cls_066.id_1351(var40, var41, var38, var39, var1, var3) && var5 == Cls_402.id_0232) {
                        this.id_8580.id_3015().id_3000();
                        if (this.id_8580.id_3015().id_0007()) {
                            Cls_582.id_8602.play(0.8F);
                        } else {
                            Cls_582.id_7294.play(0.8F);
                        }
                    } else if (!this.id_2702 && var3 > var8 + 24.0F) {
                        this.id_8603(var1, var3, var5);
                    } else {
                        if (!this.id_1130 && Cls_066.id_1351(this.id_0233, var8, 185.0, 24.0, var1, var3) && var5 == Cls_402.id_0232) {
                            this.id_6860 = true;
                            this.id_0950 = (float)(var1 - this.id_0233);
                            this.id_3781 = (float)(var3 - var8);
                        }

                        super.id_0230(var1, var3, var5);
                    }
                }
            }
        }
    }

    private float id_8604(Cls_128 var1, Cls_208 var2, float var3, float var4, float var5, float var6, Cls_349 var7, boolean var8) {
        boolean var9 = this.id_8591 == var2;
        Cls_349 var10 = var8 ? Cls_312.id_1988 : new Cls_349(24.0F, 24.0F, 27.0F, 255.0F);
        Cls_349 var11 = var8 ? new Cls_349(122.0F, 122.0F, 122.0F, 255.0F) : new Cls_349(161.0F, 161.0F, 170.0F, 255.0F);
        Cls_349 var12 = var8 ? new Cls_349(20.0F, 20.0F, 20.0F, 255.0F) : new Cls_349(244.0F, 244.0F, 245.0F, 255.0F);
        Cls_349 var13 = var8 ? new Cls_349(55.0F, 55.0F, 55.0F, 255.0F) : new Cls_349(228.0F, 228.0F, 231.0F, 255.0F);
        Cls_740 var14 = this.id_8588.computeIfAbsent(var2, Cls_529::id_0892);
        var14.id_0255(var9 ? 1.0F : 0.0F);
        float var15 = var14.id_0228();
        var1.drawText(Cls_295.id_2372.id_1295(8.0F), id_7332(var2.getName()), var3, var4 + 2.0F, var10.id_0251(var6));
        Cls_349 var16 = var2.id_0337();
        String var17 = String.format("#%02X%02X%02X", (int)var16.id_0349(), (int)var16.id_0325(), (int)var16.id_0352());
        float var18 = Cls_295.Cls_821.id_1295(7.5F).id_0234(var17);
        float var19 = 12.0F;
        float var20 = var3 + var5 - var19;
        float var21 = var4 + 1.0F;
        float var22 = var20 - var18 - 6.0F;
        var1.drawText(Cls_295.Cls_821.id_1295(7.5F), var17, var22, var4 + 3.0F, var11.id_0251(var6));
        var1.drawRoundedRect(var20, var21, var19, var19, Cls_691.all(3.0F), var16.id_0251(var6));
        var1.drawRoundedBorder(var20, var21, var19, var19, 0.18F, Cls_691.all(3.0F), var13.id_0251(var6));
        if (Cls_066.id_1361(var3, var4, var5, 15.0, var1)) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        if (var15 > 0.005F) {
            float var23 = var4 + 16.0F;
            float var24 = 42.0F;
            float var25 = 9.0F;
            float var26 = var2.id_4151() ? 9.0F : 0.0F;
            float var27 = var24 + 5.0F + var25 + (var2.id_4151() ? 4.0F + var26 : 0.0F);
            float var28 = var27 * var15;
            float var29 = var6 * var15;
            Cls_074.id_0244(var1.method_51448(), var3, var23, var5, var28);
            Cls_349 var30 = Cls_349.id_0686(this.id_8592[0], 1.0F, 1.0F);
            Cls_097.id_1975(var1.method_51448(), var3, var23, var5, var24, Cls_691.all(4.0F), Cls_312.id_1988.id_0251(var29), Cls_312.Cls_099.id_0251(var29), Cls_312.Cls_099.id_0251(var29), var30.id_0251(var29));
            float var31 = var3 + this.id_8592[1] * var5;
            float var32 = var23 + (1.0F - this.id_8592[2]) * var24;
            var1.drawRoundedRect(var31 - 3.0F, var32 - 3.0F, 6.0F, 6.0F, Cls_691.all(3.0F), Cls_312.id_1988.id_0251(var29));
            var1.drawRoundedRect(var31 - 1.5F, var32 - 1.5F, 3.0F, 3.0F, Cls_691.all(1.5F), Cls_312.Cls_099.id_0251(var29));
            float var33 = var23 + var24 + 5.0F;
            float var34 = var5 / 6.0F;
            Cls_349[] var35 = new Cls_349[]{
                new Cls_349(255.0F, 0.0F, 0.0F, 255.0F),
                new Cls_349(255.0F, 255.0F, 0.0F, 255.0F),
                new Cls_349(0.0F, 255.0F, 0.0F, 255.0F),
                new Cls_349(0.0F, 255.0F, 255.0F, 255.0F),
                new Cls_349(0.0F, 0.0F, 255.0F, 255.0F),
                new Cls_349(255.0F, 0.0F, 255.0F, 255.0F),
                new Cls_349(255.0F, 0.0F, 0.0F, 255.0F)
            };

            for (int var36 = 0; var36 < 6; var36++) {
                float var37 = var3 + var36 * var34;
                Cls_691 var38 = var36 == 0 ? Cls_691.left(3.0F, 3.0F) : (var36 == 5 ? Cls_691.right(3.0F, 3.0F) : Cls_691.KillEffectsModule);
                Cls_097.id_1975(
                    var1.method_51448(),
                    var37,
                    var33,
                    var34 + 0.5F,
                    var25,
                    var38,
                    var35[var36].id_0251(var29),
                    var35[var36].id_0251(var29),
                    var35[var36 + 1].id_0251(var29),
                    var35[var36 + 1].id_0251(var29)
                );
            }

            float var42 = class_3532.method_15363(var3 + this.id_8592[0] * var5, var3 + 2.0F, var3 + var5 - 2.0F);
            var1.drawRoundedRect(var42 - 2.0F, var33 - 1.5F, 4.0F, var25 + 3.0F, Cls_691.all(2.0F), Cls_312.id_1988.id_0251(var29));
            if (var2.id_4151()) {
                float var43 = var33 + var25 + 4.0F;
                Cls_349 var44 = new Cls_349(var2.id_0337().id_0349(), var2.id_0337().id_0325(), var2.id_0337().id_0352(), 0.0F);
                Cls_349 var39 = new Cls_349(var2.id_0337().id_0349(), var2.id_0337().id_0325(), var2.id_0337().id_0352(), 255.0F);
                var1.drawRoundedRect(var3, var43, var5, var26, Cls_691.all(3.0F), var12.id_0251(var29));
                Cls_097.id_1975(var1.method_51448(), var3, var43, var5, var26, Cls_691.all(3.0F), var44.id_0251(var29), var44.id_0251(var29), var39.id_0251(var29), var39.id_0251(var29));
                float var40 = var2.id_0337().id_0326() / 255.0F;
                float var41 = class_3532.method_15363(var3 + var40 * var5, var3 + 2.0F, var3 + var5 - 2.0F);
                var1.drawRoundedRect(var41 - 2.0F, var43 - 1.5F, 4.0F, var26 + 3.0F, Cls_691.all(2.0F), Cls_312.id_1988.id_0251(var29));
            }

            Cls_074.id_0258();
            return 16.0F + var28;
        } else {
            return 16.0F;
        }
    }

    public void id_1420(double var1, double var3, Cls_402 var5, double var6, double var8) {
        this.Cls_104(var1, var3);
    }

    private float id_8601() {
        float var1 = 6.0F;

        for (Cls_113 var3 : this.id_8580.id_3015().id_1382()) {
            if (var3.id_1936()) {
                float var4 = this.id_7004(var3);
                var1 += var4 + 6.0F;
            }
        }

        return var1 + 6.0F;
    }

    private static boolean id_8605(String var0, class_2248 var1) {
        return var0.isEmpty()
            || var1.method_9518().getString().toLowerCase().contains(var0)
            || class_7923.field_41175.method_10221(var1).method_12832().toLowerCase().contains(var0);
    }

    private float id_8606(Cls_128 var1, Cls_214 var2, float var3, float var4, float var5, float var6, Cls_349 var7, boolean var8) {
        float var9 = 16.0F;
        boolean var10 = Cls_066.id_1361(var3, var4, var5, var9, var1);
        if (var10) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        Cls_349 var11 = var8 ? Cls_312.id_1988 : new Cls_349(24.0F, 24.0F, 27.0F, 255.0F);
        Cls_349 var12 = var8 ? new Cls_349(28.0F, 28.0F, 32.0F, 255.0F) : new Cls_349(209.0F, 213.0F, 219.0F, 255.0F);
        Cls_740 var13 = this.id_8584.computeIfAbsent(var2, k -> Cls_529.id_8607(var2, k));
        var13.id_0240(var2.id_0179());
        float var14 = var13.id_0228();
        var1.drawText(Cls_295.id_2372.id_1295(8.0F), id_7332(var2.getName()), var3, var4 + 3.5F, var11.id_0251(var6));
        float var15 = 20.0F;
        float var16 = 11.0F;
        float var17 = var3 + var5 - var15;
        float var18 = var4 + (var9 - var16) / 2.0F;
        Cls_349 var19 = var12.id_0248(var7, var14).id_0251(var6);
        var1.drawRoundedRect(var17, var18, var15, var16, Cls_691.all(5.5F), var19);
        float var20 = 7.0F;
        float var21 = var17 + 2.0F + 9.0F * var14;
        Cls_349 var22 = var8 ? (var14 > 0.5F ? Cls_312.id_1988 : new Cls_349(12.0F, 12.0F, 12.0F, 255.0F)) : Cls_312.id_1988;
        var1.drawRoundedRect(var21, var18 + 2.0F, var20, var20, Cls_691.all(3.5F), var22.id_0251(var6));
        return var9;
    }

    private static Cls_740 id_8607(Cls_214 var0, Cls_214 var1) {
        return new Cls_740(200L, var0.id_0179() ? 1.0F : 0.0F, Cls_546.Cls_367);
    }

    private float id_8608(Cls_128 var1, Cls_742 var2, float var3, float var4, float var5, float var6, Cls_349 var7, boolean var8) {
        float var9 = 16.0F;
        boolean var10 = Cls_066.id_1361(var3, var4, var5, var9, var1);
        if (var10) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        Cls_349 var11 = var8 ? Cls_312.id_1988 : new Cls_349(24.0F, 24.0F, 27.0F, 255.0F);
        Cls_349 var12 = var8 ? new Cls_349(20.0F, 20.0F, 20.0F, 255.0F) : new Cls_349(244.0F, 244.0F, 245.0F, 255.0F);
        Cls_349 var13 = var8 ? new Cls_349(32.0F, 32.0F, 32.0F, 255.0F) : new Cls_349(235.0F, 235.0F, 238.0F, 255.0F);
        Cls_349 var14 = var10 ? var13.id_0251(var6) : var12.id_0251(var6);
        var1.drawRoundedRect(var3, var4, var5, var9, Cls_691.all(4.0F), var14);
        if (!var8) {
            var1.drawRoundedBorder(var3, var4, var5, var9, 0.18F, Cls_691.all(4.0F), new Cls_349(228.0F, 228.0F, 231.0F, 255.0F).id_0251(var6));
        }

        var1.drawCenteredText(Cls_295.id_1147.id_1295(8.0F), id_7332(var2.getName()), var3 + var5 / 2.0F, var4 + 4.0F, var11.id_0251(var6));
        return var9;
    }

    @Override
    protected void Cls_332(Cls_128 var1) {
        boolean var2 = Cls_445.getCurrentScreen() != null;
        Cls_305 var3 = Cls_305.id_3012();
        this.id_8582.id_0252((long)var3.id_3553());
        this.id_8582.id_0240(this.id_6898 && var2);
        this.id_5362.id_0255(this.id_2702 ? 1.0F : 0.0F);
        this.id_1460.id_0240(this.id_8580.id_3015().id_0007());
        this.id_8583.id_5927();
        this.Cls_104(var1.getMouseX(), var1.getMouseY());
        float var4 = this.id_8582.id_0228() * Math.min(1.0F, Math.max(0.0F, this.id_8581.getMenuAnimation().id_0228()));
        if (this.id_1130) {
            var4 *= this.id_8581.getDockedSplitProgress();
        }

        if (!(var4 < 0.005F)) {
            boolean var5 = var3.id_3013();
            Cls_349 var6 = var3.id_3014(this.id_0233);
            Cls_349 var7 = var5 ? new Cls_349(9.0F, 9.0F, 9.0F, 255.0F) : Cls_312.id_1988;
            Cls_349 var8 = var5 ? new Cls_349(24.0F, 24.0F, 24.0F, 255.0F) : new Cls_349(228.0F, 228.0F, 231.0F, 255.0F);
            float var9 = this.id_1130 ? this.id_0246 : 185.0F;
            float var10;
            float var11;
            if (this.id_1130) {
                var10 = Math.max(0.0F, this.id_0238 - 24.0F);
                var11 = var10;
            } else {
                float var12 = this.id_8601();
                float var13 = id_1358.id_7597();
                float var14 = Math.max(40.0F, var13 - this.id_0245 - 24.0F - 12.0F);
                var11 = Math.min(226.0F, var14);
                float var15 = Math.min(var11, var12);
                var10 = Cls_478.id_3554(var15, 0.0, this.id_5362.id_0228());
                this.id_0238 = 24.0F + var10;
            }

            float var19 = 24.0F + var10;
            float var20 = this.id_0233;
            float var21 = this.id_0245;
            var1.pushMatrix();
            if (!this.id_1130) {
                float var22 = 0.85F + 0.15F * var4;
                Cls_703 var16 = var3.id_3555();
                if (var16 == Cls_703.MultiTaskModule) {
                    float var17 = (1.0F - var4) * -18.0F;
                    float var18 = (1.0F - var4) * 10.0F;
                    var1.method_51448().method_46416(var20 + var9 / 2.0F, var21 + var19 / 2.0F, 0.0F);
                    var1.method_51448().method_22907(class_7833.field_40716.rotationDegrees(var17));
                    var1.method_51448().method_22907(class_7833.field_40714.rotationDegrees(var18));
                    var1.method_51448().method_22905(var22, var22, 1.0F);
                    var1.method_51448().method_46416(-(var20 + var9 / 2.0F), -(var21 + var19 / 2.0F), 0.0F);
                } else {
                    Cls_653.id_2367(var1.method_51448(), var20 + var9 / 2.0F, var21 + var19 / 2.0F, var22);
                }
            }

            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var4);
            if (!this.id_1130) {
                var1.drawShadow(var20 - 4.0F, var21 - 4.0F, var9 + 8.0F, var19 + 8.0F, 16.0F, Cls_691.all(8.0F), Cls_312.Cls_099.id_0251((var5 ? 0.35F : 0.15F) * var4));
                var1.drawRoundedRect(var20, var21, var9, var19, Cls_691.all(8.0F), var7.id_0251(var4));
                if (!var5) {
                    var1.drawRoundedBorder(var20, var21, var9, var19, 0.18F, Cls_691.all(8.0F), var8.id_0251(var4));
                }
            }

            this.id_8609(var1, var20, var21, var4, var6, var5);
            if (var10 > 2.0F) {
                float var23 = var20;
                float var24 = var21 + 24.0F;
                float var25 = var9;
                Cls_074.id_0244(var1.method_51448(), var23, var24, var25, var10);
                if (!this.id_1130) {
                    var1.drawRect(var20, var21 + 24.0F, var9, 0.5F, var8.id_0251(var4));
                }

                float var26 = this.id_1130 ? 0.0F : 9.0F;
                this.id_8610(var1, var20 + var26, var21 + 24.0F + 6.0F, var4, var6, var5, var24, var24 + var10, var11);
                Cls_074.id_0258();
            }

            var1.popMatrix();
            this.id_0584(var1, var20, var21, var9, var19, var4, var6, var5);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    private void id_8610(Cls_128 var1, float var2, float var3, float var4, Cls_349 var5, boolean var6, float var7, float var8, float var9) {
        float var10 = this.id_1130 ? this.id_0246 : 185.0F;
        float var11 = var10 - (this.id_1130 ? 4.0F : 18.0F);
        float var12 = (float)(-this.id_8583.id_1682());
        float var13 = var3 + var12;
        float var14 = 0.0F;

        for (Cls_113 var16 : this.id_8580.id_3015().id_1382()) {
            if (var16.id_1936()) {
                float var17 = this.id_6782(var1, var16, var2, var13, var11, var4, var5, var6, var7, var8);
                var13 += var17 + 6.0F;
                var14 += var17 + 6.0F;
            }
        }

        float var18 = Math.max(0.0F, var14 - var9);
        this.id_8583.id_5929(-var18);
    }

    private void id_8609(Cls_128 var1, float var2, float var3, float var4, Cls_349 var5, boolean var6) {
        float var7 = this.id_1130 ? this.id_0246 : 185.0F;
        Cls_349 var8 = var6 ? Cls_312.id_1988 : new Cls_349(24.0F, 24.0F, 27.0F, 255.0F);
        float var9 = this.id_1130 ? 11.5F : 9.0F;
        var1.drawText(Cls_295.id_1147.id_1295(var9), this.id_8580.id_3015().getName(), var2 + (this.id_1130 ? 0.0F : 10.0F), var3 + (24.0F - var9) / 2.0F + 0.5F, var8.id_0251(var4));
        float var10 = var3 + 7.0F;
        float var11 = var2 + var7 - (this.id_1130 ? 4.0F : 9.0F) - 10.0F;
        float var12 = var11 - 10.0F - 3.0F;
        float var13 = this.id_1130 ? var11 - 10.0F - 4.0F : var12 - 10.0F - 3.0F;
        var1.drawRoundedRect(var11, var10, 10.0F, 10.0F, Cls_691.all(5.0F), id_8576.id_0251(var4));
        var1.drawTexture(id_8578, var11 + 2.0F, var10 + 2.0F, 6.0F, 6.0F, Cls_312.id_1988.id_0251(var4));
        if (!this.id_1130) {
            var1.drawRoundedRect(var12, var10, 10.0F, 10.0F, Cls_691.all(5.0F), id_8577.id_0251(var4));
            var1.drawTexture(id_5928, var12 + 2.0F, var10 + 2.0F, 6.0F, 6.0F, Cls_312.id_1988.id_0251(var4));
        }

        var1.drawRoundedRect(var13, var10, 10.0F, 10.0F, Cls_691.all(5.0F), NameProtectModule.id_0251(var4));
        var1.drawTexture(id_8579, var13 + 2.0F, var10 + 2.0F, 6.0F, 6.0F, Cls_312.id_1988.id_0251(var4));
        float var14 = this.id_1460.id_0228();
        float var15 = 20.0F;
        float var16 = 11.0F;
        float var17 = var13 - 6.0F - var15;
        float var18 = var3 + (24.0F - var16) / 2.0F;
        Cls_349 var19 = var6 ? new Cls_349(28.0F, 28.0F, 32.0F, 255.0F) : new Cls_349(209.0F, 213.0F, 219.0F, 255.0F);
        Cls_349 var20 = var19.id_0248(var5, var14).id_0251(var4);
        var1.drawRoundedRect(var17, var18, var15, var16, Cls_691.all(5.5F), var20);
        float var21 = 7.0F;
        float var22 = var17 + 2.0F + 9.0F * var14;
        Cls_349 var23 = var6 ? (var14 > 0.5F ? Cls_312.id_1988 : new Cls_349(12.0F, 12.0F, 12.0F, 255.0F)) : Cls_312.id_1988;
        var1.drawRoundedRect(var22, var18 + 2.0F, var21, var21, Cls_691.all(3.5F), var23.id_0251(var4));
        if (Cls_066.id_1361(var11, var10, 10.0, 10.0, var1)
            || !this.id_1130 && Cls_066.id_1361(var12, var10, 10.0, 10.0, var1)
            || Cls_066.id_1361(var13, var10, 10.0, 10.0, var1)
            || Cls_066.id_1361(var17, var18, var15, var16, var1)) {
            Cls_636.id_0015(Cls_224.id_1101);
        }
    }

    private float id_8611(Cls_128 var1, Cls_575 var2, float var3, float var4, float var5, float var6, Cls_349 var7, boolean var8) {
        int var9 = var2.id_1202().size();
        Cls_349 var10 = var8 ? Cls_312.id_1988 : new Cls_349(24.0F, 24.0F, 27.0F, 255.0F);
        Cls_349 var11 = var8 ? new Cls_349(122.0F, 122.0F, 122.0F, 255.0F) : new Cls_349(161.0F, 161.0F, 170.0F, 255.0F);
        Cls_349 var12 = var8 ? new Cls_349(20.0F, 20.0F, 20.0F, 255.0F) : new Cls_349(244.0F, 244.0F, 245.0F, 255.0F);
        Cls_349 var13 = var8 ? new Cls_349(32.0F, 32.0F, 32.0F, 255.0F) : new Cls_349(235.0F, 235.0F, 238.0F, 255.0F);
        Cls_349 var14 = var8 ? new Cls_349(35.0F, 35.0F, 35.0F, 255.0F) : new Cls_349(228.0F, 228.0F, 231.0F, 255.0F);
        if (var9 <= 4 && !var2.id_3453()) {
            var1.drawText(Cls_295.id_2372.id_1295(7.5F), id_7332(var2.getName()), var3, var4, var10.id_0251(var6));
            float var39 = var3;
            float var40 = var4 + 10.5F;
            float var41 = 14.0F;
            float var42 = 3.5F;
            float var43 = var3 + var5;
            float[] var44 = new float[var9];
            float[] var45 = new float[var9];
            float[] var46 = new float[var9];
            float var47 = var39;
            float var48 = var40;
            float var49 = 20.0F;

            for (int var50 = 0; var50 < var9; var50++) {
                Cls_743 var52 = (Cls_743)var2.id_1202().get(var50);
                String var54 = id_7332(var52.getName());
                float var56 = Cls_295.Cls_821.id_1295(7.0F).id_0234(var54) + 12.0F;
                if (var39 + var56 > var43 && var39 > var3) {
                    var39 = var3;
                    var40 += var41 + var42;
                }

                var44[var50] = var39;
                var45[var50] = var40;
                var46[var50] = var56;
                if (var52.id_0328()) {
                    var47 = var39;
                    var48 = var40;
                    var49 = var56;
                }

                var39 += var56 + var42;
            }

            float var51 = var47 - var3;
            float var53 = var48 - var4;
            float var55 = var49;
            Cls_740 var57 = this.id_6042.computeIfAbsent(var2, k -> Cls_529.id_1764(var51, k));
            Cls_740 var58 = this.id_3231.computeIfAbsent(var2, k -> Cls_529.id_8612(var53, k));
            Cls_740 var59 = this.id_4353.computeIfAbsent(var2, k -> Cls_529.id_4540(var55, k));
            var57.id_0255(var51);
            var58.id_0255(var53);
            var59.id_0255(var55);
            float var60 = var3 + var57.id_0228();
            float var33 = var4 + var58.id_0228();
            float var34 = var59.id_0228();

            for (int var35 = 0; var35 < var9; var35++) {
                boolean var36 = ((Cls_743)var2.id_1202().get(var35)).id_0328();
                boolean var37 = Cls_066.id_1361(var44[var35], var45[var35], var46[var35], var41, var1);
                if (var37) {
                    Cls_636.id_0015(Cls_224.id_1101);
                }

                Cls_349 var38 = var37 ? var13 : var12;
                var1.drawRoundedRect(var44[var35], var45[var35], var46[var35], var41, Cls_691.all(3.5F), var38.id_0251(var6));
                if (!var8 && !var36) {
                    var1.drawRoundedBorder(var44[var35], var45[var35], var46[var35], var41, 0.18F, Cls_691.all(3.5F), var14.id_0251(var6));
                }
            }

            var1.drawRoundedRect(var60, var33, var34, var41, Cls_691.all(3.5F), var7.id_0251(var6));

            for (int var61 = 0; var61 < var9; var61++) {
                Cls_743 var62 = (Cls_743)var2.id_1202().get(var61);
                String var63 = id_7332(var62.getName());
                Cls_349 var64 = var62.id_0328() ? Cls_312.id_1988 : var10;
                var1.drawCenteredText(Cls_295.Cls_821.id_1295(7.0F), var63, var44[var61] + var46[var61] / 2.0F, var45[var61] + 3.5F, var64.id_0251(var6));
            }

            return var40 - var4 + var41;
        } else {
            var1.drawText(Cls_295.id_2372.id_1295(7.5F), id_7332(var2.getName()), var3, var4, var10.id_0251(var6));
            float var15 = var4 + 12.0F;
            float var16 = 15.0F;
            boolean var17 = this.id_1564 == var2;
            boolean var18 = Cls_066.id_1361(var3, var15, var5, var16, var1);
            if (var18) {
                Cls_636.id_0015(Cls_224.id_1101);
            }

            Cls_740 var19 = this.Cls_604.computeIfAbsent(var2, Cls_529::id_7547);
            var19.id_0255(var17 ? 1.0F : 0.0F);
            float var20 = var19.id_0228();
            String var21 = var2.id_0343() != null ? id_7332(var2.id_0343().getName()) : "None";
            Cls_349 var22 = var18 ? var13 : var12;
            Cls_691 var23 = var20 > 0.05F ? Cls_691.top(4.0F, 4.0F) : Cls_691.all(4.0F);
            var1.drawRoundedRect(var3, var15, var5, var16, var23, var22.id_0251(var6));
            if (!var8) {
                var1.drawRoundedBorder(var3, var15, var5, var16, 0.18F, var23, var14.id_0251(var6));
            }

            var1.drawText(Cls_295.id_1147.id_1295(8.0F), var21, var3 + 6.0F, var15 + 3.5F, var10.id_0251(var6));
            var1.drawText(Cls_295.id_1294.id_1295(6.5F), var17 ? "▲" : "▼", var3 + var5 - 10.0F, var15 + 4.5F, var11.id_0251(var6));
            if (var20 > 0.01F) {
                float var24 = var15 + var16;
                float var25 = var2.id_1202().size() * 15.0F + 4.0F;
                float var26 = var25 * var20;
                Cls_074.id_0244(var1.method_51448(), var3, var24, var5, var26);
                var1.drawRoundedRect(var3, var24, var5, var25, Cls_691.bottom(4.0F, 4.0F), var12.id_0251(var6));
                if (!var8) {
                    var1.drawRoundedBorder(var3, var24, var5, var25, 0.18F, Cls_691.bottom(4.0F, 4.0F), var14.id_0251(var6));
                }

                var1.drawRect(var3 + 4.0F, var24, var5 - 8.0F, 0.5F, var14.id_0251(var6));
                float var27 = var24 + 2.0F;

                for (Cls_743 var29 : var2.id_1202()) {
                    if (!var29.id_8613()) {
                        boolean var30 = Cls_066.id_1361(var3 + 2.0F, var27, var5 - 4.0F, 15.0, var1);
                        if (var30) {
                            var1.drawRoundedRect(var3 + 2.0F, var27, var5 - 4.0F, 15.0F, Cls_691.all(3.0F), var13.id_0251(var6));
                            Cls_636.id_0015(Cls_224.id_1101);
                        }

                        boolean var31 = var29.id_0328();
                        Cls_349 var32 = var31 ? var7 : var10;
                        var1.drawText(Cls_295.id_1147.id_1295(8.0F), id_7332(var29.getName()), var3 + 6.0F, var27 + 3.5F, var32.id_0251(var6));
                        if (var31) {
                            var1.drawText(Cls_295.id_1147.id_1295(8.0F), "✓", var3 + var5 - 12.0F, var27 + 3.5F, var7.id_0251(var6));
                        }

                        var27 += 15.0F;
                    }
                }

                Cls_074.id_0258();
                return 12.0F + var16 + var26;
            } else {
                return 12.0F + var16;
            }
        }
    }

    private static Cls_740 id_8612(float var0, Cls_575 var1) {
        return new Cls_740(180L, var0, Cls_546.Cls_367);
    }

    private float id_8614(Cls_128 var1, Cls_019 var2, float var3, float var4, float var5, float var6, Cls_349 var7, boolean var8) {
        Cls_349 var9 = var8 ? Cls_312.id_1988 : new Cls_349(24.0F, 24.0F, 27.0F, 255.0F);
        Cls_349 var10 = var8 ? new Cls_349(20.0F, 20.0F, 20.0F, 255.0F) : new Cls_349(244.0F, 244.0F, 245.0F, 255.0F);
        Cls_349 var11 = var8 ? new Cls_349(32.0F, 32.0F, 32.0F, 255.0F) : new Cls_349(235.0F, 235.0F, 238.0F, 255.0F);
        Cls_349 var12 = var8 ? new Cls_349(35.0F, 35.0F, 35.0F, 255.0F) : new Cls_349(228.0F, 228.0F, 231.0F, 255.0F);
        var1.drawText(Cls_295.id_2372.id_1295(7.5F), id_7332(var2.getName()), var3, var4, var9.id_0251(var6));
        float var13 = var3;
        float var14 = var4 + 10.5F;
        float var15 = 13.0F;
        float var16 = 3.5F;
        float var17 = var3 + var5;

        for (Cls_658 var19 : var2.id_0533()) {
            if (!var19.id_2857()) {
                String var20 = id_7332(var19.getName());
                float var21 = Cls_295.id_2372.id_1295(7.0F).id_0234(var20) + 10.0F;
                if (var13 + var21 > var17 && var13 > var3) {
                    var13 = var3;
                    var14 += var15 + var16;
                }

                boolean var22 = var19.id_0525();
                boolean var23 = Cls_066.id_1361(var13, var14, var21, var15, var1);
                if (var23) {
                    Cls_636.id_0015(Cls_224.id_1101);
                }

                Cls_349 var24 = var22 ? var7 : (var23 ? var11 : var10);
                var1.drawRoundedRect(var13, var14, var21, var15, Cls_691.all(3.5F), var24.id_0251(var6));
                if (!var8 && !var22) {
                    var1.drawRoundedBorder(var13, var14, var21, var15, 0.18F, Cls_691.all(3.5F), var12.id_0251(var6));
                }

                Cls_349 var25 = var22 ? Cls_312.id_1988 : var9;
                var1.drawCenteredText(Cls_295.id_2372.id_1295(7.0F), var20, var13 + var21 / 2.0F, var14 + 3.2F, var25.id_0251(var6));
                var13 += var21 + var16;
            }
        }

        return var14 - var4 + var15;
    }

    private static Cls_740 id_8615(float var0, Cls_366 var1) {
        return new Cls_740(120L, var0, Cls_546.Cls_367);
    }

    private float id_8616(Cls_128 var1, Cls_366 var2, float var3, float var4, float var5, float var6, Cls_349 var7, boolean var8) {
        float var9 = var2.id_0175();
        float var10 = (var9 - var2.id_2624()) / (var2.id_2625() - var2.id_2624());
        Cls_349 var11 = var8 ? Cls_312.id_1988 : new Cls_349(24.0F, 24.0F, 27.0F, 255.0F);
        Cls_349 var12 = var8 ? new Cls_349(20.0F, 20.0F, 20.0F, 255.0F) : new Cls_349(228.0F, 228.0F, 231.0F, 255.0F);
        Cls_349 var13 = var8 ? new Cls_349(35.0F, 35.0F, 35.0F, 255.0F) : new Cls_349(220.0F, 220.0F, 225.0F, 255.0F);
        Cls_740 var14 = this.id_8585.computeIfAbsent(var2, k -> Cls_529.id_8615(var10, k));
        if (this.id_5718 == var2) {
            var14.id_3293(var10);
        } else {
            var14.id_0255(var10);
        }

        float var15 = var14.id_0228();
        var1.drawText(Cls_295.id_2372.id_1295(8.0F), id_7332(var2.getName()), var3, var4, var11.id_0251(var6));
        String var16 = String.format(Locale.US, "%.1f%s", var9, var2.id_2948());
        float var17 = Cls_295.id_1147.id_1295(7.5F).id_0234(var16);
        var1.drawText(Cls_295.id_1147.id_1295(7.5F), var16, var3 + var5 - var17, var4 + 10.0F, var11.id_0251(var6));
        float var18 = var3;
        float var19 = var4 + 11.0F;
        float var20 = var5 - 32.0F;
        var1.drawRoundedRect(var18, var19, var20, 4.0F, Cls_691.all(2.0F), var12.id_0251(var6));
        if (!var8) {
            var1.drawRoundedBorder(var18, var19, var20, 4.0F, 0.18F, Cls_691.all(2.0F), var13.id_0251(var6));
        }

        float var21 = Math.max(0.0F, var20 * var15);
        if (var21 > 0.0F) {
            var1.drawRoundedRect(var18, var19, var21, 4.0F, Cls_691.all(2.0F), var7.id_0251(var6));
        }

        float var22 = 8.0F;
        float var23 = var18 + var20 * var15 - var22 / 2.0F;
        float var24 = var19 + 2.0F - var22 / 2.0F;
        var1.drawShadow(var23, var24, var22, var22, 4.0F, Cls_691.all(var22 / 2.0F), Cls_312.Cls_099.id_0251(0.22F * var6));
        var1.drawRoundedRect(var23, var24, var22, var22, Cls_691.all(var22 / 2.0F), Cls_312.id_1988.id_0251(var6));
        var1.drawRoundedBorder(
            var23,
            var24,
            var22,
            var22,
            0.4F,
            Cls_691.all(var22 / 2.0F),
            (var8 ? new Cls_349(55.0F, 55.0F, 60.0F, 255.0F) : new Cls_349(200.0F, 200.0F, 205.0F, 255.0F)).id_0251(var6)
        );
        var1.drawRoundedRect(var23 + 2.0F, var24 + 2.0F, var22 - 4.0F, var22 - 4.0F, Cls_691.all((var22 - 4.0F) / 2.0F), var7.id_0251(var6));
        if (Cls_066.id_1361(var18, var19 - 5.0F, var20, 14.0, var1)) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        return 19.0F;
    }

    private static Cls_740 id_8598(float var0, Cls_528 var1) {
        return new Cls_740(120L, var0, Cls_546.Cls_367);
    }

    private void id_0584(Cls_128 var1, float var2, float var3, float var4, float var5, float var6, Cls_349 var7, boolean var8) {
        boolean var9 = Cls_445.getCurrentScreen() != null;
        Cls_305 var10 = Cls_305.id_3012();
        this.id_8596.id_0252((long)var10.id_3553());
        this.id_8596.id_0240(this.id_3591 != null && this.id_6898 && var9);
        float var11 = this.id_8596.id_0228() * var6;
        if (!(var11 < 0.005F)) {
            float var12 = var4;
            float var13 = 118.0F;
            float var14 = var2;
            float var15 = id_1358.id_7597();
            float var16 = var3 + var5 + 5.0F;
            if (var16 + var13 > var15 - 5.0F) {
                var16 = Math.max(5.0F, var3 - var13 - 5.0F);
            }

            var1.pushMatrix();
            float var17 = 0.88F + 0.12F * this.id_8596.id_0228();
            Cls_653.id_2367(var1.method_51448(), var14 + var12 / 2.0F, var16 + var13 / 2.0F, var17);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var11);
            Cls_349 var18 = var8 ? new Cls_349(9.0F, 9.0F, 9.0F, 255.0F) : Cls_312.id_1988;
            Cls_349 var19 = var8 ? new Cls_349(24.0F, 24.0F, 24.0F, 255.0F) : new Cls_349(228.0F, 228.0F, 231.0F, 255.0F);
            Cls_349 var20 = var8 ? Cls_312.id_1988 : new Cls_349(24.0F, 24.0F, 27.0F, 255.0F);
            var1.drawShadow(var14 - 4.0F, var16 - 4.0F, var12 + 8.0F, var13 + 8.0F, 16.0F, Cls_691.all(8.0F), Cls_312.Cls_099.id_0251((var8 ? 0.35F : 0.15F) * var11));
            var1.drawRoundedRect(var14, var16, var12, var13, Cls_691.all(8.0F), var18.id_0251(var11));
            if (!var8) {
                var1.drawRoundedBorder(var14, var16, var12, var13, 0.18F, Cls_691.all(8.0F), var19.id_0251(var11));
            }

            float var21 = var14 + 6.0F;
            float var22 = var16 + 6.0F;
            float var23 = var12 - 12.0F;
            float var24 = 14.0F;
            Cls_349 var25 = var8 ? new Cls_349(18.0F, 18.0F, 21.0F, 255.0F) : new Cls_349(240.0F, 240.0F, 243.0F, 255.0F);
            var1.drawRoundedRect(var21, var22, var23, var24, Cls_691.all(3.0F), var25.id_0251(var11));
            if (this.id_8597.id_0266()) {
                var1.drawRoundedBorder(var21, var22, var23, var24, 0.18F, Cls_691.all(3.0F), var7.id_0251(var11));
            }

            this.id_8597.id_0267(var11);
            this.id_8597.id_7613(var21 + 5.0F, var22, var23 - 10.0F, var24);
            this.id_8597.Cls_144(var20);
            this.id_8597.id_4707(var1);
            var1.drawRect(var14, var16 + 23.0F, var12, 0.5F, var19.id_0251(var11));
            float var26 = var14 + 6.0F;
            float var27 = var16 + 26.0F;
            float var28 = var12 - 12.0F;
            float var29 = var13 - 30.0F;
            Cls_074.id_0244(var1.method_51448(), var14, var27, var12, var29);
            this.id_0222.id_5927();
            String var30 = this.id_8597.id_0259().trim().toLowerCase();
            List<class_2248> var31 = id_4549().stream().filter(b -> Cls_529.id_8605(var30, b)).toList();
            float var32 = 14.0F;
            float var33 = 2.0F;
            float var34 = (float)(-this.id_0222.id_1682());
            float var35 = var27 + var34;

            for (class_2248 var37 : var31) {
                if (var35 + var32 > var27 && var35 < var27 + var29) {
                    boolean var38 = Cls_066.id_1361(var26, var35, var28, var32, var1);
                    if (var38) {
                        Cls_636.id_0015(Cls_224.id_1101);
                        var1.drawRoundedRect(
                            var26 - 2.0F,
                            var35,
                            var28 + 4.0F,
                            var32,
                            Cls_691.all(3.0F),
                            (var8 ? new Cls_349(255.0F, 255.0F, 255.0F, 10.0F) : new Cls_349(0.0F, 0.0F, 0.0F, 10.0F)).id_0251(var11)
                        );
                    }

                    try {
                        var1.pushMatrix();
                        var1.method_51448().method_46416(var26, var35 + 1.0F, 0.0F);
                        var1.method_51448().method_22905(0.65F, 0.65F, 1.0F);
                        var1.method_51427(var37.method_8389().method_7854(), 0, 0);
                        var1.popMatrix();
                    } catch (Exception var52) {
                    }

                    String var39 = var37.method_9518().getString();
                    float var40 = var28 - 40.0F;
                    float var41 = Cls_295.id_2372.id_1295(7.5F).id_0234(var39);
                    if (var41 > var40) {
                        while (var39.length() > 3 && Cls_295.id_2372.id_1295(7.5F).id_0234(var39 + "...") > var40) {
                            var39 = var39.substring(0, var39.length() - 1);
                        }

                        var39 = var39 + "...";
                    }

                    var1.drawText(Cls_295.id_2372.id_1295(7.5F), var39, var26 + 15.0F, var35 + 3.0F, var20.id_0251(var11));
                    boolean var42 = this.id_3591 != null && this.id_3591.id_5811(var37);
                    float var43 = 16.0F;
                    float var44 = 9.0F;
                    float var45 = var26 + var28 - var43;
                    float var46 = var35 + 2.5F;
                    Cls_349 var47 = var8 ? new Cls_349(28.0F, 28.0F, 32.0F, 255.0F) : new Cls_349(209.0F, 213.0F, 219.0F, 255.0F);
                    Cls_349 var48 = var7;
                    Cls_349 var49 = var42 ? var48 : var47;
                    var1.drawRoundedRect(var45, var46, var43, var44, Cls_691.all(var44 / 2.0F), var49.id_0251(var11));
                    float var50 = var44 - 2.0F;
                    float var51 = var42 ? var45 + var43 - 1.0F - var50 : var45 + 1.0F;
                    var1.drawRoundedRect(var51, var46 + 1.0F, var50, var50, Cls_691.all(var50 / 2.0F), Cls_312.id_1988.id_0251(var11));
                }

                var35 += var32 + var33;
            }

            float var53 = var31.size() * (var32 + var33);
            this.id_0222.id_5929(-Math.max(0.0F, var53 - var29 + 4.0F));
            Cls_074.id_0258();
            var1.popMatrix();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    public Cls_160 id_0609() {
        return this.id_8580;
    }

    private static Cls_740 id_8599(float var0, Cls_528 var1) {
        return new Cls_740(120L, var0, Cls_546.Cls_367);
    }

    @Override
    public boolean id_0262(char var1, int var2) {
        if (this.id_8597.id_0266()) {
            this.id_8597.id_0262(var1, var2);
            Cls_582.id_0263.play(0.7F);
            return true;
        } else if (this.id_8595 != null && var1 >= ' ' && var1 != 127) {
            String var3 = this.id_8595.id_1111() != null ? this.id_8595.id_1111() : "";
            this.id_8595.id_7601(var3 + var1);
            return true;
        } else {
            return super.id_0262(var1, var2);
        }
    }

    private float id_6923(Cls_128 var1, Cls_350 var2, float var3, float var4, float var5, float var6, Cls_349 var7, boolean var8) {
        float var9 = 16.0F;
        boolean var10 = this.id_3591 == var2;
        Cls_349 var11 = var8 ? Cls_312.id_1988 : new Cls_349(24.0F, 24.0F, 27.0F, 255.0F);
        var1.drawText(Cls_295.id_2372.id_1295(8.0F), id_7332(var2.getName()), var3, var4 + 3.5F, var11.id_0251(var6));
        int var12 = var2.id_3488().size();
        String var13 = var12 > 0 ? "Blocks (" + var12 + ")" : "Select";
        float var14 = Cls_295.id_2372.id_1295(6.5F).id_0234(var13);
        float var15 = var14 + 12.0F;
        float var16 = 12.0F;
        float var17 = var3 + var5 - var15;
        float var18 = var4 + 2.0F;
        boolean var19 = Cls_066.id_1361(var17, var18, var15, var16, var1) || Cls_066.id_1361(var3, var4, var5, var9, var1);
        if (var19) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        Cls_349 var20 = var10 ? var7 : (var8 ? new Cls_349(24.0F, 24.0F, 28.0F, 255.0F) : new Cls_349(230.0F, 230.0F, 235.0F, 255.0F));
        var1.drawRoundedRect(var17, var18, var15, var16, Cls_691.all(3.0F), var20.id_0251(var6));
        Cls_349 var21 = var10 ? Cls_312.id_1988 : (var8 ? new Cls_349(180.0F, 180.0F, 190.0F, 255.0F) : new Cls_349(60.0F, 60.0F, 70.0F, 255.0F));
        var1.drawCenteredText(Cls_295.id_2372.id_1295(6.5F), var13, var17 + var15 / 2.0F, var18 + 2.5F, var21.id_0251(var6));
        return var9;
    }

    private float id_8617(Cls_128 var1, Cls_682 var2, float var3, float var4, float var5, float var6, Cls_349 var7, boolean var8) {
        Cls_349 var9 = var8 ? Cls_312.id_1988 : new Cls_349(24.0F, 24.0F, 27.0F, 255.0F);
        Cls_349 var10 = var8 ? new Cls_349(122.0F, 122.0F, 122.0F, 255.0F) : new Cls_349(161.0F, 161.0F, 170.0F, 255.0F);
        Cls_349 var11 = var8 ? new Cls_349(20.0F, 20.0F, 20.0F, 255.0F) : new Cls_349(244.0F, 244.0F, 245.0F, 255.0F);
        Cls_349 var12 = var8 ? new Cls_349(35.0F, 35.0F, 35.0F, 255.0F) : new Cls_349(228.0F, 228.0F, 231.0F, 255.0F);
        var1.drawText(Cls_295.id_2372.id_1295(8.0F), id_7332(var2.getName()), var3, var4, var9.id_0251(var6));
        float var13 = var4 + 12.0F;
        float var14 = 15.0F;
        boolean var15 = this.id_8595 == var2;
        var1.drawRoundedRect(var3, var13, var5, var14, Cls_691.all(4.0F), var11.id_0251(var6));
        if (var15) {
            var1.drawRoundedBorder(var3, var13, var5, var14, 0.2F, Cls_691.all(4.0F), var7.id_0251(var6));
        } else if (!var8) {
            var1.drawRoundedBorder(var3, var13, var5, var14, 0.18F, Cls_691.all(4.0F), var12.id_0251(var6));
        }

        String var16 = var2.id_1111() != null ? var2.id_1111() : "";
        if (var16.isEmpty() && !var15) {
            var1.drawText(Cls_295.id_1294.id_1295(8.0F), "Enter text here...", var3 + 6.0F, var13 + 3.5F, var10.id_0251(var6));
        } else {
            String var17 = var16;
            if (var15 && System.currentTimeMillis() / 400L % 2L == 0L) {
                var17 = var17 + "|";
            }

            var1.drawText(Cls_295.id_1294.id_1295(8.0F), var17, var3 + 6.0F, var13 + 3.5F, var9.id_0251(var6));
        }

        if (Cls_066.id_1361(var3, var13, var5, var14, var1)) {
            Cls_636.id_0015(Cls_224.id_0242);
        }

        return 12.0F + var14;
    }

    @Override
    public float id_1352() {
        return this.id_0233;
    }

    private float id_0385(Cls_128 var1, Cls_095 var2, float var3, float var4, float var5, float var6, Cls_349 var7, boolean var8) {
        float var9 = 14.0F;
        boolean var10 = this.id_8594 == var2;
        Cls_349 var11 = var8 ? Cls_312.id_1988 : new Cls_349(24.0F, 24.0F, 27.0F, 255.0F);
        var1.drawText(Cls_295.id_2372.id_1295(8.0F), id_7332(var2.getName()), var3, var4 + 2.5F, var11.id_0251(var6));
        String var12 = var10 ? "..." : (var2.id_1934() > 0 && var2.id_1934() != -1 ? id_3556.id_3557(var2.id_1934()) : "n/a");
        if (var12.equalsIgnoreCase("key.none") || var12.equalsIgnoreCase("none")) {
            var12 = "n/a";
        }

        float var13 = Cls_295.id_1147.id_1295(7.5F).id_0234(var12) + 12.0F;
        float var14 = 12.0F;
        float var15 = var3 + var5 - var13;
        float var16 = var4 + 1.0F;
        Cls_349 var17 = var10 ? new Cls_349(245.0F, 158.0F, 11.0F, 255.0F) : (var2.id_1934() == 0 ? var7 : var7);
        var1.drawRoundedRect(var15, var16, var13, var14, Cls_691.all(3.0F), var17.id_0251(var6));
        var1.drawCenteredText(Cls_295.id_1147.id_1295(7.5F), var12, var15 + var13 / 2.0F, var16 + 2.5F, Cls_312.id_1988.id_0251(var6));
        if (Cls_066.id_1361(var15, var16, var13, var14, var1) || Cls_066.id_1361(var3, var4, var5, var9, var1)) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        return var9;
    }

    private static boolean id_1465(String var0, class_2248 var1) {
        return var0.isEmpty()
            || var1.method_9518().getString().toLowerCase().contains(var0)
            || class_7923.field_41175.method_10221(var1).method_12832().toLowerCase().contains(var0);
    }

    private static Cls_740 id_4540(float var0, Cls_575 var1) {
        return new Cls_740(180L, var0, Cls_546.Cls_367);
    }

    private float id_6782(Cls_128 var1, Cls_113 var2, float var3, float var4, float var5, float var6, Cls_349 var7, boolean var8, float var9, float var10) {
        float var11 = this.id_7004(var2);
        if (var4 + var11 < var9 || var4 > var10) {
            return var11;
        } else if (var2 instanceof Cls_682 var12) {
            return this.id_8617(var1, var12, var3, var4, var5, var6, var7, var8);
        } else if (var2 instanceof Cls_575 var13) {
            return this.id_8611(var1, var13, var3, var4, var5, var6, var7, var8);
        } else if (var2 instanceof Cls_019 var14) {
            return this.id_8614(var1, var14, var3, var4, var5, var6, var7, var8);
        } else if (var2 instanceof Cls_366 var15) {
            return this.id_8616(var1, var15, var3, var4, var5, var6, var7, var8);
        } else if (var2 instanceof Cls_528 var16) {
            return this.Cls_213(var1, var16, var3, var4, var5, var6, var7, var8);
        } else if (var2 instanceof Cls_208 var17) {
            return this.id_8604(var1, var17, var3, var4, var5, var6, var7, var8);
        } else if (var2 instanceof Cls_095 var18) {
            return this.id_0385(var1, var18, var3, var4, var5, var6, var7, var8);
        } else if (var2 instanceof Cls_214 var19) {
            return this.id_8606(var1, var19, var3, var4, var5, var6, var7, var8);
        } else if (var2 instanceof Cls_742 var20) {
            return this.id_8608(var1, var20, var3, var4, var5, var6, var7, var8);
        } else if (var2 instanceof Cls_350 var21) {
            return this.id_6923(var1, var21, var3, var4, var5, var6, var7, var8);
        } else {
            Cls_349 var22 = var8 ? Cls_312.id_1988 : new Cls_349(24.0F, 24.0F, 27.0F, 255.0F);
            var1.drawText(Cls_295.id_2372.id_1295(8.0F), id_7332(var2.getName()), var3, var4 + 2.0F, var22.id_0251(var6));
            return 16.0F;
        }
    }

    private static Cls_740 id_7547(Cls_575 var0) {
        return new Cls_740(200L, 0.0F, Cls_546.Cls_367);
    }

    @Override
    public void id_1005(float var1) {
        this.id_0233 = var1;
    }

    public boolean id_7600() {
        return this.id_6860;
    }

    private static Cls_740 id_1764(float var0, Cls_575 var1) {
        return new Cls_740(180L, var0, Cls_546.Cls_367);
    }

    public void id_7618(boolean var1) {
        this.id_1130 = var1;
    }

    private static List<class_2248> id_4549() {
        if (id_1694 == null) {
            id_1694 = new ArrayList();

            for (class_2248 var1 : class_7923.field_41175) {
                if (var1 != null && var1 != class_2246.field_10124) {
                    id_1694.add(var1);
                }
            }
        }

        return id_1694;
    }

    @Override
    public void id_7610(float var1) {
        this.id_0245 = var1;
    }

    @Override
    public float id_1353() {
        return this.id_0245;
    }

    @Override
    public float id_1354() {
        return this.id_0246;
    }

    @Override
    public float id_1355() {
        return this.id_0238;
    }

    @Override
    public void id_7605(double var1, double var3, double var5, double var7) {
        float var9 = this.id_1130 ? this.id_0246 : 185.0F;
        float var10 = id_1358.id_7597();
        float var11 = this.id_8601();
        float var12 = Math.max(40.0F, var10 - this.id_0245 - 24.0F - 12.0F);
        float var13 = Math.min(Math.min(226.0F, var12), var11);
        float var14 = 24.0F + (this.id_1130 ? Math.max(0.0F, this.id_0238 - 24.0F) : var13);
        if (this.id_3591 != null && this.id_8596.id_0228() > 0.05F) {
            float var15 = var9;
            float var16 = 118.0F;
            float var17 = this.id_0233;
            float var18 = this.id_0245 + var14 + 5.0F;
            if (var18 + var16 > var10 - 5.0F) {
                var18 = Math.max(5.0F, this.id_0245 - var16 - 5.0F);
            }

            if (Cls_066.id_1351(var17, var18, var15, var16, var1, var3)) {
                this.id_0222.id_5926(var7);
                return;
            }
        }

        float var19;
        if (this.id_1130) {
            var19 = Math.max(0.0F, this.id_0238 - 24.0F);
        } else {
            var19 = Cls_478.id_3554(var13, 0.0, this.id_5362.id_0228());
        }

        if (Cls_066.id_1351(this.id_0233, this.id_0245 + 24.0F, var9, var19, var1, var3)) {
            this.id_8583.id_5926(var7);
        }
    }

    @Override
    public void Cls_125(int var1, int var2, int var3) {
        if (this.id_8594 != null) {
            if (var1 != 256 && var1 != 259) {
                this.id_8594.id_0887(var1);
            } else {
                this.id_8594.id_0887(0);
            }

            this.id_8594 = null;
        } else if (this.id_8597.id_0266()) {
            if (var1 == 256) {
                this.id_8597.id_0236(false);
            } else {
                this.id_8597.Cls_125(var1, var2, var3);
                Cls_582.id_0263.play(0.7F);
            }
        } else {
            if (this.id_8595 != null) {
                if (var1 == 256 || var1 == 257) {
                    this.id_8595 = null;
                } else if (var1 == 259) {
                    String var4 = this.id_8595.id_1111() != null ? this.id_8595.id_1111() : "";
                    if (!var4.isEmpty()) {
                        this.id_8595.id_7601(var4.substring(0, var4.length() - 1));
                    }
                }
            }

            super.Cls_125(var1, var2, var3);
        }
    }

    @Override
    public void Cls_373(double var1, double var3, Cls_402 var5) {
        this.id_6860 = false;
        this.id_5718 = null;
        this.id_8589 = null;
        this.id_8593 = -1;
        super.Cls_373(var1, var3, var5);
    }

    public boolean id_7606() {
        return this.id_6898;
    }

    public Cls_740 id_7607() {
        return this.id_8582;
    }

    public void id_4792(boolean var1) {
        this.id_6898 = var1;
    }

    public boolean Cls_697() {
        return this.id_1130;
    }

    private static CallSite u8bnh3o4ftl13(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ bw5gsg3zpe53x ^ var1.hashCode() ^ var5 + z89oi6u + var8 * 137110573) + bw5gsg3zpe53x) ^ z89oi6u
                );
            }

            String[] var9 = qpl6ebhcfi2(new String(var7));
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

    private static String[] qpl6ebhcfi2(String var0) {
        return var0.split("\u0004\u000e", -1);
    }

    private float id_7004(Cls_113 var1) {
        if (var1 instanceof Cls_682) {
            return 27.0F;
        } else if (var1 instanceof Cls_366) {
            return 19.0F;
        } else if (var1 instanceof Cls_528) {
            return 19.0F;
        } else if (var1 instanceof Cls_214) {
            return 16.0F;
        } else if (var1 instanceof Cls_095) {
            return 14.0F;
        } else if (var1 instanceof Cls_742) {
            return 16.0F;
        } else if (var1 instanceof Cls_350) {
            return 16.0F;
        } else if (var1 instanceof Cls_208 var13) {
            Cls_740 var15 = (Cls_740)this.id_8588.get(var13);
            float var18 = var15 != null ? var15.id_0228() : (this.id_8591 == var13 ? 1.0F : 0.0F);
            float var21 = var13.id_4151() ? 85.0F : 72.0F;
            return 16.0F + (var21 - 16.0F) * var18;
        } else if (var1 instanceof Cls_575 var12) {
            int var14 = var12.id_1202().size();
            if (var14 <= 4 && !var12.id_3453()) {
                float var17 = 0.0F;
                float var20 = 10.5F;
                float var22 = 14.0F;
                float var23 = 3.5F;
                float var24 = 167.0F;

                for (int var25 = 0; var25 < var14; var25++) {
                    Cls_743 var26 = (Cls_743)var12.id_1202().get(var25);
                    float var11 = Cls_295.Cls_821.id_1295(7.0F).id_0234(id_7332(var26.getName())) + 12.0F;
                    if (var17 + var11 > var24 && var17 > 0.0F) {
                        var17 = 0.0F;
                        var20 += var22 + var23;
                    }

                    var17 += var11 + var23;
                }

                return var20 + var22;
            } else {
                Cls_740 var16 = (Cls_740)this.Cls_604.get(var12);
                float var19 = var16 != null ? var16.id_0228() : (this.id_1564 == var12 ? 1.0F : 0.0F);
                return 27.0F + (var14 * 15.0F + 4.0F) * var19;
            }
        } else if (var1 instanceof Cls_019 var2) {
            float var3 = 0.0F;
            float var4 = 10.5F;
            float var5 = 13.0F;
            float var6 = 3.5F;
            float var7 = 167.0F;

            for (Cls_658 var9 : var2.id_0533()) {
                if (!var9.id_2857()) {
                    float var10 = Cls_295.id_2372.id_1295(7.0F).id_0234(id_7332(var9.getName())) + 10.0F;
                    if (var3 + var10 > var7 && var3 > 0.0F) {
                        var3 = 0.0F;
                        var4 += var5 + var6;
                    }

                    var3 += var10 + var6;
                }
            }

            return var4 + var5;
        } else {
            return 16.0F;
        }
    }

    private void id_8603(double var1, double var3, Cls_402 var5) {
        float var6 = this.id_1130 ? this.id_0246 : 185.0F;
        float var7 = (float)(-this.id_8583.id_1682());
        float var8 = this.id_0245 + 24.0F + 6.0F + var7;
        float var9 = this.id_0233 + (this.id_1130 ? 0.0F : 9.0F);
        float var10 = var6 - (this.id_1130 ? 4.0F : 18.0F);
        float var11 = var8;

        for (Cls_113 var13 : this.id_8580.id_3015().id_1382()) {
            if (var13.id_1936()) {
                float var14 = this.id_7004(var13);
                if (var13 instanceof Cls_682 var15 && var5 == Cls_402.id_0232) {
                    if (Cls_066.id_1351(var9, var11 + 12.0F, var10, 15.0, var1, var3)) {
                        this.id_8595 = this.id_8595 == var15 ? null : var15;
                        return;
                    }
                } else if (var13 instanceof Cls_575 var16 && var5 == Cls_402.id_0232) {
                    int var39 = var16.id_1202().size();
                    if (var39 <= 4 && !var16.id_3453()) {
                        float var44 = var9;
                        float var49 = var11 + 10.5F;
                        float var54 = 14.0F;
                        float var59 = 3.5F;
                        float var64 = var9 + var10;

                        for (int var68 = 0; var68 < var39; var68++) {
                            Cls_743 var69 = (Cls_743)var16.id_1202().get(var68);
                            String var70 = id_7332(var69.getName());
                            float var34 = Cls_295.Cls_821.id_1295(7.0F).id_0234(var70) + 12.0F;
                            if (var44 + var34 > var64 && var44 > var9) {
                                var44 = var9;
                                var49 += var54 + var59;
                            }

                            if (Cls_066.id_1351(var44, var49, var34, var54, var1, var3)) {
                                var69.id_1416();
                                return;
                            }

                            var44 += var34 + var59;
                        }
                    } else {
                        float var43 = var11 + 12.0F;
                        if (this.id_1564 != var16) {
                            if (Cls_066.id_1351(var9, var43, var10, 15.0, var1, var3)) {
                                this.id_1564 = var16;
                                return;
                            }
                        } else {
                            float var48 = var43 + 15.0F;
                            float var53 = var48 + 2.0F;

                            for (Cls_743 var63 : var16.id_1202()) {
                                if (!var63.id_8613()) {
                                    if (Cls_066.id_1351(var9 + 2.0F, var53, var10 - 4.0F, 15.0, var1, var3)) {
                                        var63.id_1416();
                                        this.id_1564 = null;
                                        return;
                                    }

                                    var53 += 15.0F;
                                }
                            }

                            if (Cls_066.id_1351(var9, var43, var10, 15.0, var1, var3)) {
                                this.id_1564 = null;
                                return;
                            }
                        }
                    }
                } else if (var13 instanceof Cls_019 var17 && var5 == Cls_402.id_0232) {
                    float var38 = var9;
                    float var42 = var11 + 10.5F;
                    float var47 = 13.0F;
                    float var52 = 3.5F;
                    float var57 = var9 + var10;

                    for (Cls_658 var67 : var17.id_0533()) {
                        if (!var67.id_2857()) {
                            String var32 = id_7332(var67.getName());
                            float var33 = Cls_295.id_2372.id_1295(7.0F).id_0234(var32) + 10.0F;
                            if (var38 + var33 > var57 && var38 > var9) {
                                var38 = var9;
                                var42 += var47 + var52;
                            }

                            if (Cls_066.id_1351(var38, var42, var33, var47, var1, var3)) {
                                var67.id_6050();
                                return;
                            }

                            var38 += var33 + var52;
                        }
                    }
                } else if (var13 instanceof Cls_366 var18 && var5 == Cls_402.id_0232) {
                    float var37 = var9;
                    float var41 = var11 + 11.0F;
                    float var46 = var10 - 32.0F;
                    if (Cls_066.id_1351(var37, var41 - 5.0, var46, 14.0, var1, var3)) {
                        float var51 = class_3532.method_15363((float)((var1 - var37) / var46), 0.0F, 1.0F);
                        float var56 = var18.id_2624() + var51 * (var18.id_2625() - var18.id_2624());
                        float var61 = var18.Cls_204();
                        if (var61 > 0.0F) {
                            var56 = var18.id_2624() + Math.round((var56 - var18.id_2624()) / var61) * var61;
                        }

                        var18.id_2628(var56);
                        Cls_740 var66 = (Cls_740)this.id_8585.get(var18);
                        if (var66 != null) {
                            var66.id_3293(var51);
                        }

                        this.id_5718 = var18;
                        Cls_582.id_1290.play(0.35F);
                        return;
                    }
                } else if (var13 instanceof Cls_528 var19 && var5 == Cls_402.id_0232) {
                    float var36 = var9;
                    float var40 = var11 + 11.0F;
                    float var45 = var10 - 38.0F;
                    if (Cls_066.id_1351(var36, var40 - 5.0, var45, 14.0, var1, var3)) {
                        float var50 = class_3532.method_15363((float)((var1 - var36) / var45), 0.0F, 1.0F);
                        float var55 = (var19.id_3350() - var19.id_2248()) / (var19.id_2254() - var19.id_2248());
                        float var60 = (var19.id_7619() - var19.id_2248()) / (var19.id_2254() - var19.id_2248());
                        if (Math.abs(var50 - var55) <= Math.abs(var50 - var60)) {
                            this.id_8589 = var19;
                            this.id_8590 = 1;
                            float var31 = var19.id_2248() + var50 * (var19.id_2254() - var19.id_2248());
                            var19.id_5504(Math.min(var31, var19.id_7619()));
                        } else {
                            this.id_8589 = var19;
                            this.id_8590 = 2;
                            float var65 = var19.id_2248() + var50 * (var19.id_2254() - var19.id_2248());
                            var19.id_7622(Math.max(var65, var19.id_3350()));
                        }

                        Cls_582.id_1290.play(0.35F);
                        return;
                    }
                } else if (var13 instanceof Cls_208 var20 && var5 == Cls_402.id_0232) {
                    if (Cls_066.id_1351(var9, var11, var10, 15.0, var1, var3)) {
                        if (this.id_8591 == var20) {
                            this.id_8591 = null;
                        } else {
                            this.id_8591 = var20;
                            Cls_349 var35 = var20.id_0337();
                            Color.RGBtoHSB((int)var35.id_0349(), (int)var35.id_0325(), (int)var35.id_0352(), this.id_8592);
                        }

                        return;
                    }

                    if (this.id_8591 == var20) {
                        float var25 = var11 + 16.0F;
                        float var26 = 42.0F;
                        float var27 = 9.0F;
                        float var28 = var25 + var26 + 5.0F;
                        float var29 = 9.0F;
                        float var30 = var28 + var27 + 4.0F;
                        if (Cls_066.id_1351(var9, var25, var10, var26, var1, var3)) {
                            this.id_8593 = 0;
                            this.Cls_104(var1, var3);
                            return;
                        }

                        if (Cls_066.id_1351(var9, var28 - 2.0F, var10, var27 + 4.0F, var1, var3)) {
                            this.id_8593 = 1;
                            this.Cls_104(var1, var3);
                            return;
                        }

                        if (var20.id_4151() && Cls_066.id_1351(var9, var30 - 2.0F, var10, var29 + 4.0F, var1, var3)) {
                            this.id_8593 = 2;
                            this.Cls_104(var1, var3);
                            return;
                        }
                    }
                } else if (var13 instanceof Cls_095 var21 && var5 == Cls_402.id_0232) {
                    if (Cls_066.id_1351(var9, var11, var10, 14.0, var1, var3)) {
                        this.id_8594 = this.id_8594 == var21 ? null : var21;
                        return;
                    }
                } else if (var13 instanceof Cls_214 var22 && var5 == Cls_402.id_0232) {
                    if (Cls_066.id_1351(var9, var11, var10, 16.0, var1, var3)) {
                        var22.id_3000();
                        if (var22.id_0179()) {
                            Cls_582.id_8602.play(0.8F);
                        } else {
                            Cls_582.id_7294.play(0.8F);
                        }

                        return;
                    }
                } else if (var13 instanceof Cls_742 var23 && var5 == Cls_402.id_0232) {
                    if (Cls_066.id_1351(var9, var11, var10, 16.0, var1, var3)) {
                        Cls_582.id_3001.play(0.8F);
                        if (var23.id_7624() != null) {
                            var23.id_7624().run();
                        }

                        return;
                    }
                } else if (var13 instanceof Cls_350 var24 && var5 == Cls_402.id_0232 && Cls_066.id_1351(var9, var11, var10, 16.0, var1, var3)) {
                    this.id_3591 = this.id_3591 == var24 ? null : var24;
                    if (this.id_3591 != null) {
                        Cls_582.id_1508.play(0.8F);
                    } else {
                        Cls_582.id_3603.play(0.8F);
                    }

                    return;
                }

                var11 += var14 + 6.0F;
            }
        }
    }

    public void id_7614() {
        this.id_6898 = false;
    }
}
