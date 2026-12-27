package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Hit Bubbles", category = ModuleCategory.id_2775, desc = "Shows a configurable glass bubble at the point of impact")
public final class HitBubblesModule extends ModuleBase {
    private static class_2960 id_7282 = Moondlc.id("images/circle/glow_fat.png");
    private static Cls_206[] id_10345 = new Cls_206[0];
    private final Cls_575 id_9404 = new Cls_575(this, "Color Mode");
    private final Cls_743 id_10346 = new Cls_743(this.id_9404, "Client");
    private final Cls_743 id_5681 = new Cls_743(this.id_9404, "Rainbow");
    private final Cls_743 id_10347 = new Cls_743(this.id_9404, "Picker");
    private final Cls_743 id_7041 = new Cls_743(this.id_9404, "Double Picker");
    private final Cls_208 id_5056 = new Cls_208(this, "Primary Color", this::id_10348)
        .id_0303(
            new Cls_349(
                100.0F,
                255.0F,
                100.0F,
                255.0F
            )
        );
    private final Cls_208 id_5970 = new Cls_208(this, "Secondary Color", this::id_1565)
        .id_0303(
            new Cls_349(
                60.0F,
                60.0F,
                255.0F,
                255.0F
            )
        );
    private final Cls_366 id_10349 = new Cls_366(this, "Opacity")
        .id_0154(0.1F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    private final Cls_366 id_9901 = new Cls_366(this, "Life Time")
        .id_0154(500.0F)
        .id_0155(6000.0F)
        .id_0156(50.0F)
        .id_0157(2500.0F)
        .id_4266("ms");
    private final Cls_366 id_9056 = new Cls_366(this, "Spawn Duration")
        .id_0154(50.0F)
        .id_0155(750.0F)
        .id_0156(25.0F)
        .id_0157(250.0F)
        .id_4266("ms");
    private final Cls_366 id_5511 = new Cls_366(this, "Shatter Duration")
        .id_0154(150.0F)
        .id_0155(1500.0F)
        .id_0156(50.0F)
        .id_0157(650.0F)
        .id_4266("ms");
    private final Cls_366 id_10350 = new Cls_366(this, "Size")
        .id_0154(0.3F)
        .id_0155(2.5F)
        .id_0156(0.05F)
        .id_0157(1.25F);
    private final Cls_366 id_5302 = new Cls_366(this, "Surface Offset")
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.25F);
    private final Cls_366 id_9172 = new Cls_366(this, "Rotation Speed")
        .id_0154(0.0F)
        .id_0155(720.0F)
        .id_0156(20.0F)
        .id_0157(400.0F)
        .id_4266("deg/s");
    private final Cls_214 id_10351 = new Cls_214(this, "Glass Animation").id_0305(true);
    private final Cls_366 Cls_726 = new Cls_366(this, "Glass Pieces", this::Cls_405)
        .id_0154(4.0F)
        .id_0155(12.0F)
        .id_0156(1.0F)
        .id_0157(7.0F);
    private final Cls_366 Cls_814 = new Cls_366(this, "Scatter Distance", this::id_10352)
        .id_0154(0.2F)
        .id_0155(2.0F)
        .id_0156(0.1F)
        .id_0157(0.8F);
    private final Cls_214 Cls_386 = new Cls_214(this, "More Effects").id_0305(true);
    private final Cls_214 Cls_305 = new Cls_214(this, "Through Walls").id_0305(false);
    private final List<Cls_345> id_9328 = new ArrayList<>();
    private final Random id_3372 = new Random(9012739L);
    private boolean id_6797;
    private long id_5579;
    private int id_10353;
    private final Cls_255<Cls_048> id_10354 = this::id_10355;
    private final Cls_255<Cls_657> id_8286 = this::id_10356;
    private static final int id_4599 = 118087811;
    private static final int id_10221 = -189636108;

    @Override
    public void nc() {
        if (!Cls_834.id_0025()) {
            this.id_9328.clear();
            this.id_6797 = false;
            return;
        }

        throw null;
    }

    private static float id_4446(float var0) {
        var0 = class_3532.method_15363(var0, 0.0F, 1.0F);
        float var1 = 1.0F - var0;
        return 1.0F - var1 * var1 * var1;
    }

    private void id_5125(class_4587 var1, Cls_345 var2, float var3, float var4) {
        RenderSystem.setShader(class_10142.field_53876);
        Matrix4f var5 = var1.method_23760().method_23761();
        class_287 var6 = class_289.method_1348().method_60827(class_5596.field_29344, class_290.field_1576);

        for (Cls_346 var8 : var2.id_6132) {
            float var9 = var8.id_6136(this.id_5579);
            float var10 = (float)Math.toRadians((var8.id_6133 + var8.id_3944 * var9) % 360.0F);
            float var11 = class_3532.method_16439(id_4446(var9), var3 * 0.65F, var3 * 1.35F);
            float var12 = (float)Math.sin(var10) * var11;
            float var13 = (float)(-Math.cos(var10)) * var11;
            float var14 = var9 * var8.id_6134 * var3 * 0.18F;
            float var15 = (1.0F - var9) * (1.0F - var9) * var4;
            int var16 = id_10359(this.id_8489(Math.round((float)Math.toDegrees(var10)), var15), var9 * 0.5F);
            var6.method_22918(var5, var12, var13, -var14).method_39415(var16);
            var6.method_22918(var5, var12, var13, var14).method_39415(var16);
        }

        class_286.method_43433(var6.method_60800());
        RenderSystem.setShader(class_10142.field_53880);
    }

    private static float id_10360(float var0) {
        return (float)Math.sin(
            class_3532.method_15363(var0, 0.0F, 1.0F)
                * 3.141592653589793
                * 0.5
        );
    }

    private static class_243 id_3445(float var0, float var1) {
        float var2 = var1 * 0.017453292F;
        float var3 = -var0 * 0.017453292F;
        float var4 = class_3532.method_15362(var2);
        return new class_243(id_10361(var3) * var4, -class_3532.method_15374(var2), class_3532.method_15362(var3) * var4);
    }

    private static int Cls_518(int var0) {
        return Integer.reverse(var0);
    }

    private void id_4683(class_4587 var1, Cls_345 var2, class_4184 var3, class_243 var4) {
        float var5 = var2.Cls_329(this.id_5579);
        float var6 = class_3532.method_15363(var5 / var2.id_6128, 0.0F, 1.0F);
        float var7 = id_10360(var6);
        float var8 = class_3532.method_15363((var5 - var2.id_1601()) / var2.id_2195, 0.0F, 1.0F);
        boolean var9 = var2.Cls_429 && var8 > 0.0F;
        float var10 = var9 ? 0.0F : var7 * (1.0F - id_4446(var8));
        float var11 = var2.Cls_521 * 0.5F;
        var1.method_22903();
        var1.method_22904(var2.id_6127.field_1352 - var4.field_1352, var2.id_6127.field_1351 - var4.field_1351, var2.id_6127.field_1350 - var4.field_1350);
        var1.method_22907(class_7833.field_40716.rotationDegrees(-var3.method_19330()));
        var1.method_22907(class_7833.field_40714.rotationDegrees(var3.method_19329()));
        float var12 = Math.min(var5, var2.id_1601());
        var1.method_22907(class_7833.field_40718.rotationDegrees(-var12 * var2.id_1933 / 1000.0F));
        Matrix4f var13 = var1.method_23760().method_23761();
        if (var10 > 0.001F) {
            float var14 = var11 * var7;
            this.id_10362(var13, var14, var10);
        }

        if (var2.Cls_429 && var8 > 0.0F) {
            this.id_3577(var13, var2, var11, var8);
        }

        if (!var2.id_6132.isEmpty()) {
            this.id_5125(var1, var2, var11, Math.max(var10, 1.0F - var8));
        }

        var1.method_22909();
    }

    private static boolean id_10000(Cls_743 var0) {
        return var0.id_0328();
    }

    private boolean id_10348() {
        return !this.id_10347.id_0328() && !this.id_7041.id_0328();
    }

    private boolean id_10352() {
        int var4 = !this.id_10351.id_0179() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 60127;
        }

        return var4 != 0;
    }

    private void id_10356(Cls_657 var1) {
        if (!this.id_9328.isEmpty() && mc.field_1724 != null && mc.field_1687 != null) {
            this.id_5579 = System.currentTimeMillis();
            Iterator var2 = this.id_9328.iterator();

            while (var2.hasNext()) {
                Cls_345 var3 = (Cls_345)var2.next();
                if (var3.Cls_329(this.id_5579) >= var3.id_1471) {
                    var2.remove();
                } else {
                    var3.id_6132.removeIf(this::id_10364);
                    if (this.Cls_386.id_0179() && var3.Cls_329(this.id_5579) < var3.id_1601()) {
                        this.id_10365(var3);
                    }
                }
            }

            if (!this.id_9328.isEmpty()) {
                this.id_10353 = Cls_312.AutoToolModule().Cls_623();
                RenderSystem.enableBlend();
                RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
                if (this.Cls_305.id_0179()) {
                    RenderSystem.disableDepthTest();
                } else {
                    RenderSystem.enableDepthTest();
                }

                RenderSystem.depthMask(false);
                RenderSystem.disableCull();
                RenderSystem.setShader(class_10142.field_53880);
                RenderSystem.setShaderTexture(0, id_7282);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

                try {
                    class_4184 var12 = mc.field_1773.method_19418();
                    class_243 var4 = var12.method_19326();

                    for (Cls_345 var6 : this.id_9328) {
                        this.id_4683(var1.id_0335(), var6, var12, var4);
                    }

                    this.id_6797 = false;
                } catch (RuntimeException var10) {
                    if (!this.id_6797) {
                        Moondlc.id_0872.error("Failed to render Hit Bubbles", var10);
                        this.id_6797 = true;
                    }
                } finally {
                    RenderSystem.depthMask(true);
                    RenderSystem.enableDepthTest();
                    RenderSystem.enableCull();
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.disableBlend();
                    RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                }
            }
        }
    }

    private void id_10355(Cls_048 var1) {
        if (var1.id_0453() instanceof class_1309 var2 && var2.method_5805() && mc.field_1724 != null) {
            if (this.id_9328.size() >= 64) {
                this.id_9328.removeFirst();
            }

            class_243 var13 = this.id_7506(var2);
            float var4 = this.id_9901.id_0175();
            float var5 = Math.min(
                this.id_9056.id_0175(), Math.max(50.0F, var4 - 100.0F)
            );
            float var6 = Math.min(this.id_5511.id_0175(), Math.max(50.0F, var4 - var5));
            boolean var7 = this.id_10351.id_0179();
            int var8 = class_3532.method_15340(Math.round(this.Cls_726.id_0175()), 4, 12);
            Cls_206[] var9 = var7 ? this.id_9396(var8) : id_10345;
            this.id_9328.add(new Cls_345(var13, var4, var5, var6, this.id_10350.id_0175(), this.id_9172.id_0175(), var7, var9, this.Cls_814.id_0175(), System.currentTimeMillis()));
        }
    }

    private class_243 id_7506(class_1309 var1) {
        class_243 var2 = null;
        if (mc.field_1765 instanceof class_3966 var3 && id_10366(var3) == var1) {
            var2 = id_10367(var3);
        }

        class_238 var10 = id_10368(var1).method_1014(var1.method_5871() + 0.02);
        if (var2 == null) {
            class_243 var11 = mc.field_1724.method_33571();
            class_243 var5 = id_5268(this);
            double var6 = Math.max(3.0, var11.method_1022(var10.method_1005()) + 1.0);
            var2 = (class_243)var10.method_992(var11, var11.method_1019(var5.method_1021(var6))).orElse(null);
            if (var2 == null) {
                var2 = var10.method_992(var11, var10.method_1005()).orElse(var10.method_1005());
            }
        }

        class_243 var12 = var2.method_1020(var10.method_1005());
        if (var12.method_1027() < 1.0E-6) {
            var12 = id_10370(mc.field_1724).method_1020(id_10371(var10));
        }

        if (id_7193(var12) < 1.0E-6) {
            var12 = new class_243(0.0, 0.0, 1.0);
        } else {
            var12 = var12.method_1029();
        }

        return id_10372(var2, id_10373(var12, Cls_137(this.id_5302)));
    }

    private boolean id_10364(Cls_346 var1) {
        return var1.id_6136(this.id_5579) >= 1.0F;
    }

    private class_243 id_8595() {
        Cls_802 var1 = Moondlc.getInstance().getRotationHandler();
        if (var1 != null && !var1.id_0504()) {
            Cls_772 var2 = var1.id_0505();
            return id_3445(var2.id_0036(), var2.id_0029());
        } else {
            return mc.field_1724.method_5828(1.0F);
        }
    }

    private void id_10365(Cls_345 var1) {
        float var2 = 0.0F;

        loop1:
        while (true) {
            if (this.id_5579 >= var1.id_1957) {
                if (var1.id_6132.size() < 64) {
                    var2 = var1.id_2195
                        * (
                            0.45F
                                + this.id_3372.nextFloat() * 0.45F
                        );
                    var1.id_6132
                        .add(
                            new Cls_346(
                                id_10374(this.id_3372) * 360.0F,
                                -120.0F
                                    + this.id_3372.nextFloat() * 240.0F,
                                0.5F + this.id_3372.nextFloat(),
                                var2,
                                var1.id_1957
                            )
                        );
                    var1.id_1957 += 65L;
                    continue loop1;
                }
            }

            return;
        }
    }

    private void id_10362(Matrix4f var1, float var2, float var3) {
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, id_7282);
        class_287 var4 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
        var4.method_22918(var1, -var2, var2, 0.0F).method_22913(0.0F, 1.0F).method_39415(this.id_8489(0, var3));
        var4.method_22918(var1, var2, var2, 0.0F).method_22913(1.0F, 1.0F).method_39415(this.id_8489(90, var3));
        var4.method_22918(var1, var2, -var2, 0.0F).method_22913(1.0F, 0.0F).method_39415(this.id_8489(180, var3));
        var4.method_22918(var1, -var2, -var2, 0.0F).method_22913(0.0F, 0.0F).method_39415(this.id_8489(270, var3));
        class_286.method_43433(var4.method_60800());
    }

    private void id_3577(Matrix4f var1, Cls_345 var2, float var3, float var4) {
        float var5 = id_4446(var4);
        float var6 = (float)Math.pow(1.0F - var4, 1.35);
        if (!(var6 <= 0.001F)) {
            RenderSystem.setShader(class_10142.field_53880);
            RenderSystem.setShaderTexture(0, id_7282);
            class_287 var7 = class_289.method_1348().method_60827(class_5596.field_27379, class_290.field_1575);
            float var8 = class_3532.method_15374(var4 * 3.1415927F);

            for (int var9 = 0; var9 < var2.id_6129.length; var9++) {
                Cls_206 var10 = var2.id_6129[var9];
                float var11 = var2.id_6130 * var10.id_4139 * var5;
                float var12 = var10.id_4138 * var11;
                float var13 = var10.id_0633 * var11 - var2.id_6130 * 0.38F * var5 * var5;
                float var14 = var10.id_4140 * var2.id_6130 * var8;
                int var15 = this.id_8489(var9 * 43, var6);
                id_10375(var7, var1, var10.id_4135, var10.id_4136, var3, var12, var13, var14, var15);
                id_10375(var7, var1, var10.Cls_011, var10.Cls_283, var3, var12, var13, var14, var15);
                id_10375(var7, var1, var10.id_4137, var10.id_3473, var3, var12, var13, var14, var15);
                id_10375(var7, var1, var10.id_4135, var10.id_4136, var3, var12, var13, var14, var15);
                id_10375(var7, var1, var10.id_4137, var10.id_3473, var3, var12, var13, var14, var15);
                id_10375(var7, var1, var10.id_0839, var10.id_1536, var3, var12, var13, var14, var15);
            }

            class_286.method_43433(var7.method_60800());
        }
    }

    private int id_8489(int var1, float var2) {
        int var3 = 0;
        float var4 = 0.0F;
        int var5 = 0;
        int var6 = 0;

        if (!this.id_5681.id_0328()) {
            if (this.id_10347.id_0328()) {
                var3 = this.id_5056.id_0337().Cls_623();
            } else if (id_10000(this.id_7041)) {
                var4 = 0.5F
                    + 0.5F
                        * (float)Math.sin(
                            this.id_5579 / 300.0
                                + var1 * 0.045
                        );
                var3 = id_9854(id_5536(this.id_5056).Cls_623(), JumpEffectModule(this.id_5970).Cls_623(), var4);
            } else {
                var3 = this.id_10353;
            }
        } else {
            var4 = (float)(this.id_5579 % (3000L)) / 3000.0F
                + var1 / 360.0F;
            var3 = -16777216
                | id_10377(var4 - (float)Math.floor(var4), 0.72F, 1.0F)
                    & 16777215;
        }

        var3 = id_10359(var3, 0.125F);
        var4 = class_3532.method_15363(var2 * this.id_10349.id_0175(), 0.0F, 1.0F);
        var5 = class_3532.method_15340(
            Math.round((var3 >>> 24) * var4), 0, 255
        );
        var6 = var5 << 24 | var3 & 16777215;
        return var6;
    }

    private static void id_10375(class_287 var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
        float var9 = var2 * var4 + var5;
        float var10 = var3 * var4 + var6;
        float var11 = 0.5F + var2 * 0.5F;
        float var12 = 0.5F + var3 * 0.5F;
        var0.method_22918(var1, var9, var10, var7).method_22913(var11, var12).method_39415(var8);
    }

    private static int id_10359(int var0, float var1) {
        int var2 = var0 >>> 24;
        int var3 = var0 >> 16 & 255;
        int var4 = var0 >> 8 & 255;
        int var5 = var0 & (255);
        var3 = Math.round(class_3532.method_48781(var1, var3, 255));
        var4 = Math.round(class_3532.method_48781(var1, var4, 255));
        var5 = Math.round(class_3532.method_48781(var1, var5, 255));
        return var2 << 24 | var3 << 16 | var4 << (8) | var5;
    }

    private static int Cls_252(int var0, int var1, float var2) {
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;

        if (!Cls_834.id_0025()) {
            var2 = class_3532.method_15363(var2, 0.0F, 1.0F);
            var3 = Math.round(class_3532.method_48781(var2, var0 >>> (24), var1 >>> (24)));
            var4 = Math.round(
                class_3532.method_48781(
                    var2,
                    var0 >> (16) & 255,
                    var1 >> 16 & 255
                )
            );
            var5 = Math.round(
                class_3532.method_48781(
                    var2,
                    var0 >> 8 & (255),
                    var1 >> (8) & 255
                )
            );
            var6 = Math.round(
                class_3532.method_48781(var2, var0 & 255, var1 & 255)
            );
            var7 = var3 << 24
                | var4 << 16
                | var5 << 8
                | var6;
            return var7;
        }

        throw null;
    }

    private static class_243 id_10371(class_238 var0) {
        return var0.method_1005();
    }

    private static float id_1953(float var0) {
        return class_3532.method_15362(var0);
    }

    private static int id_10377(float var0, float var1, float var2) {
        return Color.HSBtoRGB(var0, var1, var2);
    }

    private static class_243 id_10370(class_746 var0) {
        return var0.method_33571();
    }

    private static class_1297 id_10366(class_3966 var0) {
        return var0.method_17782();
    }

    private static int id_9854(int var0, int var1, float var2) {
        return Cls_252(var0, var1, var2);
    }

    private static float id_8778(float var0) {
        return class_3532.method_15374(var0);
    }

    private static String id_10379(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1753461300) + var2 ^ var5 * 1982618073) ^ id_4599) + id_10221);
        }

        return new String(var4);
    }

    private static class_243 id_10367(class_3966 var0) {
        return var0.method_17784();
    }

    private static float id_10380(int var0) {
        return Float.intBitsToFloat(var0);
    }

    private static class_238 id_10368(class_1309 var0) {
        return var0.method_5829();
    }

    private static class_243 id_10373(class_243 var0, double var1) {
        return var0.method_1021(var1);
    }

    private static float id_10374(Random var0) {
        return var0.nextFloat();
    }

    private static float id_10361(float var0) {
        return class_3532.method_15374(var0);
    }

    private static Cls_349 id_5536(Cls_208 var0) {
        return var0.id_0337();
    }

    private static String[] id_10363(String var0) {
        return var0.split("\u0002\u000e", -1);
    }

    private static double id_7193(class_243 var0) {
        return var0.method_1027();
    }

    private static class_243 id_10372(class_243 var0, class_243 var1) {
        return var0.method_1019(var1);
    }

    private Cls_206[] id_9396(int var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        float[] var2 = new float[var1];
        float var3 = 0.0F;

        for (int var4 = 0; var4 < var1; var4++) {
            float var5 = 0.55F + this.id_3372.nextFloat() * 0.9F;
            var2[var4] = var5;
            var3 += var5;
        }

        Cls_206[] var27 = new Cls_206[var1];
        float var28 = (this.id_3372.nextFloat() - 0.5F) * 0.34F;
        float var6 = (this.id_3372.nextFloat() - 0.5F)
            * 0.34F;
        float var7 = this.id_3372.nextFloat() * 6.2831855F;

        for (int var8 = 0; var8 < var1; var8++) {
            float var9 = 6.2831855F * var2[var8] / var3;
            float var10 = var7 + var9;
            float var11 = var7
                + var9 * (0.32F + this.id_3372.nextFloat() * 0.36F);
            float var12 = 0.68F
                + this.id_3372.nextFloat() * 0.3F;
            float var13 = id_1953(var7);
            float var14 = class_3532.method_15374(var7);
            float var15 = class_3532.method_15362(var11) * var12;
            float var16 = class_3532.method_15374(var11) * var12;
            float var17 = id_7696(var10);
            float var18 = id_8778(var10);
            float var19 = (var7 + var10) * id_10380(Cls_518(-661553285) ^ -503412453)
                + (this.id_3372.nextFloat() - 0.5F)
                    * 0.22F;
            float var20 = class_3532.method_15362(var19);
            float var21 = class_3532.method_15374(var19);
            float var22 = 0.72F + this.id_3372.nextFloat() * 0.56F;
            float var23 = (this.id_3372.nextFloat() - 0.5F) * 0.32F;
            var27[var8] = new Cls_206(var28, var6, var13, var14, var15, var16, var17, var18, var20, var21, var22, var23);
            var7 = var10;
        }

        return var27;
    }

    private static float Cls_137(Cls_366 var0) {
        return var0.id_0175();
    }

    private static class_243 id_5268(HitBubblesModule var0) {
        return var0.id_8595();
    }

    private static float id_7696(float var0) {
        return class_3532.method_15362(var0);
    }

    private static Cls_349 JumpEffectModule(Cls_208 var0) {
        return var0.id_0337();
    }

    private boolean id_1565() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_7041.id_0328();
        }
    }

    private boolean Cls_405() {
        return !this.id_10351.id_0179();
    }
}
