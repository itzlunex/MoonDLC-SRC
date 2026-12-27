package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_10142;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_638;
import net.minecraft.class_7833;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Jump Circles", category = ModuleCategory.Cls_213, desc = "Draws animated Vega circles when you jump")
public final class JumpCirclesModule extends ModuleBase {
    private static class_2960 id_1687 = Moondlc.id("images/circle/glow_fat.png");
    private static class_2960 id_8865 = Moondlc.id("images/circle/lean.png");
    private static class_2960 id_4756 = Moondlc.id("images/circle/glow_fat.png");
    private static class_2960 id_2976 = Moondlc.id("images/circle/lean.png");
    private static class_2960[] id_10238 = new class_2960[0];
    private static class_2960[] id_4191 = new class_2960[0];
    private final Cls_366 id_11045 = new Cls_366(this, "Max Time", this::id_5831)
        .id_0154(2000.0F)
        .id_0155(8000.0F)
        .id_0156(100.0F)
        .id_0157(3500.0F)
        .id_4266("ms");
    private final Cls_366 id_2305 = new Cls_366(this, "Range", this::id_5831)
        .id_0154(1.0F)
        .id_0155(3.0F)
        .id_0156(0.1F)
        .id_0157(2.0F);
    private final Cls_575 id_11046 = new Cls_575(this, "Texture");
    private final Cls_743 id_8373 = new Cls_743(this.id_11046, "Circle");
    private final Cls_743 id_7806 = new Cls_743(this.id_11046, "KonchalEbal");
    private final Cls_743 id_11047 = new Cls_743(this.id_11046, "CubicalPieces");
    private final Cls_743 id_11048 = new Cls_743(this.id_11046, "Leeches");
    private final Cls_743 id_1717 = new Cls_743(this.id_11046, "Lean");
    private final Cls_743 id_11049 = new Cls_743(this.id_11046, "Glow");
    private final Cls_743 id_11050 = new Cls_743(this.id_11046, "Mercury");
    private final Cls_575 id_11051 = new Cls_575(this, "Color Mode");
    private final Cls_743 WaypointsModule = new Cls_743(this.id_11051, "Client");
    private final Cls_743 id_5462 = new Cls_743(this.id_11051, "Rainbow").id_1416();
    private final Cls_743 id_3926 = new Cls_743(this.id_11051, "Picker");
    private final Cls_743 id_11052 = new Cls_743(this.id_11051, "Picker Fade");
    private final Cls_208 id_3752 = new Cls_208(this, "Primary Color", this::id_11053)
        .id_0303(
            new Cls_349(
                255.0F, 80.0F, 0.0F, 255.0F
            )
        );
    private final Cls_208 id_9345 = new Cls_208(this, "Secondary Color", this::id_11054)
        .id_0303(
            new Cls_349(
                255.0F,
                142.0F,
                0.0F,
                255.0F
            )
        );
    private final Cls_214 id_11055 = new Cls_214(this, "Deepest Light", this::id_5831).id_0305(true);
    private final Cls_366 id_10048 = new Cls_366(this, "Mercury Layers", this::Cls_006)
        .id_0154(2.0F)
        .id_0155(18.0F)
        .id_0156(1.0F)
        .id_0157(14.0F);
    private final Cls_366 id_11056 = new Cls_366(this, "Mercury Height", this::id_5705)
        .id_0154(0.01F)
        .id_0155(0.08F)
        .id_0156(0.005F)
        .id_0157(0.03F);
    private final Cls_366 Cls_231 = new Cls_366(this, "Size", this::id_10196)
        .id_0154(0.1F)
        .id_0155(3.0F)
        .id_0156(0.1F)
        .id_0157(2.0F);
    private final Cls_366 id_11057 = new Cls_366(this, "Life Time", this::id_11058)
        .id_0154(1.0F)
        .id_0155(30.0F)
        .id_0156(1.0F)
        .id_0157(10.0F);
    private final Cls_366 id_4508 = new Cls_366(this, "Spawn Dur", this::id_11059)
        .id_0154(1.0F)
        .id_0155(30.0F)
        .id_0156(1.0F)
        .id_0157(6.0F);
    private final Cls_366 id_1357 = new Cls_366(this, "Dying Dur", this::id_11060)
        .id_0154(1.0F)
        .id_0155(30.0F)
        .id_0156(1.0F)
        .id_0157(4.0F);
    private final List<Cls_455> id_9268 = new ArrayList<>();
    private int id_8931;
    private long id_7228;
    private int Cls_065;
    private boolean id_7770;
    private final Cls_255<Cls_479> id_8604 = this::id_11061;
    private final Cls_255<Cls_657> id_6266 = this::id_11062;
    private static final int id_11063 = -2045827420;
    private static final int id_9903 = -227169343;

    @Override
    public void nc() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_9268.clear();
        this.id_8931 = 0;
        this.id_7770 = false;
    }

    private int id_11065(int var1, float var2) {
        int var3;
        if (Cls_811(this.id_5462)) {
            float var4 = (float)(this.id_7228 % (3000L)) / Float.intBitsToFloat(id_11066(35447, 15))
                + var1 / 360.0F;
            var3 = -16777216
                | id_10426(var4 - (float)Math.floor(var4), 0.72F, 1.0F) & 16777215;
        } else if (this.id_3926.id_0328()) {
            var3 = id_0723(this.id_3752).Cls_623();
        } else if (this.id_11052.id_0328()) {
            float var8 = 0.5F
                + 0.5F
                    * (float)Math.sin(
                        this.id_7228 / 300.0
                            + var1 * 0.045
                    );
            var3 = Cls_605(id_10264(id_11067(this.id_3752)), id_5030(id_11068(this.id_9345)), var8);
        } else {
            var3 = this.Cls_065;
        }

        var3 = id_11069(var3, -1, 0.125F);
        int var9 = Cls_016(Math.round((var3 >>> 24) * class_3532.method_15363(var2, 0.0F, 1.0F)), 0, 255);
        int var12 = var9 << (24) | var3 & (16777215);
        if (id_10857() == 0) {
            var12 ^= 51364;
        }

        return var12;
    }

    private static int id_10857() {
        return Cls_834.id_0661();
    }

    private static class_2960[] id_6295(String var0, int var1, String var2) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        class_2960[] var3 = new class_2960[var1];

        for (int var4 = 0; var4 < var1; var4++) {
            var3[var4] = id_3288("animated/" + var0 + "/circleframe_" + (var4 + 1) + "." + var2);
        }

        return var3;
    }

    private boolean id_5831() {
        if (id_4090()) {
            throw null;
        } else {
            return this.id_1717 != null && this.id_11049 != null && (this.id_1717.id_0328() || this.id_11049.id_0328());
        }
    }

    private boolean id_11054() {
        int var6 = !this.id_11052.id_0328() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 37543;
        }

        return var6 != 0;
    }

    private boolean Cls_006() {
        return !this.id_11050.id_0328();
    }

    private boolean id_11053() {
        int var6 = !this.id_3926.id_0328() && !this.id_11052.id_0328() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 34245;
        }

        return var6 != 0;
    }

    private void id_11062(Cls_657 var1) {
        if (!this.id_9268.isEmpty() && mc.field_1724 != null && mc.field_1687 != null) {
            this.id_7228 = System.currentTimeMillis();
            Iterator var2 = this.id_9268.iterator();

            while (var2.hasNext()) {
                if (((Cls_455)var2.next()).Cls_717(this.id_7228) >= 1.0F) {
                    var2.remove();
                }
            }

            if (!this.id_9268.isEmpty()) {
                this.Cls_065 = Cls_312.AutoToolModule().Cls_623();
                RenderSystem.enableBlend();
                if (this.id_5831()) {
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.disableDepthTest();
                } else {
                    RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
                    RenderSystem.enableDepthTest();
                }

                RenderSystem.depthMask(false);
                RenderSystem.disableCull();
                RenderSystem.setShader(class_10142.field_53880);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

                try {
                    class_243 var3 = mc.field_1773.method_19418().method_19326();

                    for (Cls_455 var5 : this.id_9268) {
                        this.id_11070(var1.id_0335(), var5, var3);
                    }

                    this.id_7770 = false;
                } catch (RuntimeException var9) {
                    if (!this.id_7770) {
                        Moondlc.id_0872.error("Failed to render Jump Circles", var9);
                        this.id_7770 = true;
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

    private boolean id_11059() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_5831();
    }

    private boolean id_11060() {
        return !this.id_5831();
    }

    private void id_11061(Cls_479 var1) {
        if (var1.id_8272() == mc.field_1724 && mc.field_1724 != null && mc.field_1687 != null) {
            if (this.id_9268.size() >= (128)) {
                this.id_9268.removeFirst();
            }

            long var2 = System.currentTimeMillis();
            if (this.id_5831()) {
                float var4 = this.id_4508.id_0175() * 50.0F;
                float var5 = this.id_11057.id_0175() * 50.0F;
                float var6 = this.id_1357.id_0175() * 50.0F;
                this.id_9268
                    .add(
                        new Cls_455(
                            mc.field_1724.method_19538().method_1031(0.0, 0.15, 0.0),
                            this.id_8931++,
                            var4 + var5 + var6,
                            var2,
                            var4,
                            var5,
                            var6
                        )
                    );
            } else {
                class_243 var10 = mc.field_1724.method_18798();
                class_243 var11 = mc.field_1724
                    .method_19538()
                    .method_1031(
                        var10.field_1352 * 2.0,
                        0.0,
                        var10.field_1350 * 2.0
                    );
                this.id_9268.add(new Cls_455(this.Cls_068(var11), this.id_8931++, this.id_11045.id_0175(), var2, 0.0F, 0.0F, 0.0F));
            }
        }
    }

    private class_243 Cls_068(class_243 var1) {
        class_2338 var2 = id_5246(var1.field_1352, var1.field_1351 - 0.05, var1.field_1350);
        class_2680 var3 = id_3364(mc.field_1687, var2);
        class_265 var4 = var3.method_26220(mc.field_1687, var2);
        double var5 = var1.field_1351 + 0.01;
        if (!var4.method_1110()) {
            var5 = id_6380(var2) + var4.method_1105(class_2351.field_11052) + 0.01;
        } else if (var3.method_27852(class_2246.field_10477) || id_7364(var3, class_2246.field_10114)) {
            var5 += 0.14;
        }

        return new class_243(var1.field_1352, var5, var1.field_1350);
    }

    private boolean id_5705() {
        int var6 = !this.id_11050.id_0328() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 31925;
        }

        return var6 != 0;
    }

    private boolean id_11058() {
        int var5 = !this.id_5831() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 761;
        }

        return var5 != 0;
    }

    private static float id_11073(float var0) {
        return (var0 > 0.5F ? 1.0F - var0 : var0) * 2.0F;
    }

    private void id_11074(class_4587 var1, Cls_455 var2, class_243 var3) {
        float var4 = (float)(this.id_7228 - var2.id_1578);
        float var5;
        if (var4 < var2.id_7893) {
            var5 = id_0614(var4 / var2.id_7893);
        } else if (var4 < var2.id_7893 + var2.id_7894) {
            var5 = 1.0F;
        } else {
            float var6 = (var4 - var2.id_7893 - var2.id_7894) / var2.id_5070;
            var5 = 1.0F - id_0614(class_3532.method_15363(var6, 0.0F, 1.0F));
        }

        if (!(var5 <= 0.001F)) {
            RenderSystem.setShaderTexture(0, this.id_1717.id_0328() ? id_4756 : id_2976);
            var1.method_22903();
            var1.method_22904(var2.id_7891.field_1352 - var3.field_1352, var2.id_7891.field_1351 - var3.field_1351, var2.id_7891.field_1350 - var3.field_1350);
            var1.method_22907(class_7833.field_40716.rotationDegrees(var4 * 0.1F));
            Matrix4f var10 = var1.method_23760().method_23761();
            float var7 = this.Cls_231.id_0175() * var5;
            int var8 = id_11075(this.Cls_065, var5);
            class_287 var9 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            var9.method_22918(var10, var7, 0.0F, -var7).method_22913(0.0F, 1.0F).method_39415(var8);
            var9.method_22918(var10, -var7, 0.0F, -var7).method_22913(1.0F, 1.0F).method_39415(var8);
            var9.method_22918(var10, -var7, 0.0F, var7).method_22913(1.0F, 0.0F).method_39415(var8);
            var9.method_22918(var10, var7, 0.0F, var7).method_22913(0.0F, 0.0F).method_39415(var8);
            class_286.method_43433(var9.method_60800());
            var1.method_22909();
        }
    }

    private static float id_9446(float var0) {
        float var1 = 0.0F;
        float var2 = 0.0F;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        var1 = var0 - 1.0F;
        var2 = 1.0F
            + 2.70158F * var1 * var1 * var1
            + 1.70158F * var1 * var1;
        return var2;
    }

    private void id_11076(Matrix4f var1, float var2, int var3, float var4) {
        float var5 = this.Cls_397();
        if (!(var5 <= 0.0F)) {
            int var6 = Math.max(2, Math.round(18.0F * var4));
            if (!(var4 * var5 * (1.0F - 1.0F / var6) <= 0.003921569F)) {
                float var7 = var2 * var4 * 0.5F;
                float var8 = var2 / 6.0F;
                class_287 var9 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

                for (int var10 = 1; var10 <= var6; var10++) {
                    float var11 = (float)var10 / var6;
                    float var12 = class_3532.method_16439(var11, var4 * var5, 0.0F);
                    if (!(var12 <= 0.003921569F)) {
                        float var13 = id_8330(id_11073(class_3532.method_15363(var11 - 1.5F / var6, 0.0F, 1.0F))) * var8;
                        float var14 = var2 + var13;
                        float var15 = var7 * var11;
                        var9.method_22918(var1, -var14, var15, -var14).method_22913(0.0F, 0.0F).method_39415(id_6088(this.id_11065(var3, var12)));
                        var9.method_22918(var1, -var14, var15, var14).method_22913(0.0F, 1.0F).method_39415(id_6088(this.id_11065(var3 + 324, var12)));
                        var9.method_22918(var1, var14, var15, var14).method_22913(1.0F, 1.0F).method_39415(id_6088(this.id_11065(var3 + 648, var12)));
                        var9.method_22918(var1, var14, var15, -var14).method_22913(1.0F, 0.0F).method_39415(id_6088(this.id_11065(var3 + 972, var12)));
                    }
                }

                class_286.method_43433(var9.method_60800());
            }
        }
    }

    private static float id_7560(float var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (var0 <= 0.0F) {
            return 0.0F;
        }

        if (var0 >= 1.0F) {
            return 1.0F;
        }

        double var1 = 1.3962634015954636;
        return var0 < 0.5F
            ? (float)(
                -(
                        Math.pow(
                                2.0,
                                20.0F * var0 - 10.0F
                            )
                            * Math.sin(
                                (20.0F * var0 - 11.125F) * var1
                            )
                    )
                    * 0.5
            )
            : (float)(
                Math.pow(
                            2.0,
                            -20.0F * var0
                                + 10.0F
                        )
                        * Math.sin(
                            (20.0F * var0 - 11.125F) * var1
                        )
                        * 0.5
                    + 1.0
            );
    }

    private class_2960 id_11077(int var1, float var2) {
        if (Cls_834.id_0025()) {
            throw null;
        } else if (id_11078(this.id_11047)) {
            int var7 = (int)(
                (this.id_7228 + var1 * (30L))
                    % (1500L)
                    * id_10238.length
                    / (1500L)
            );
            return id_10238[id_11079(var7, 0, id_10238.length - 1)];
        } else if (this.id_11048.id_0328()) {
            float var3 = (var2 + 0.6F) % 1.0F;
            int var4 = Math.min((int)(var3 * (id_4191.length - Float.intBitsToFloat(id_11080(1588212730) ^ 1624003962))), id_4191.length - 1);
            return id_4191[id_11081(0, var4)];
        } else {
            return this.id_7806.id_0328() ? id_8865 : id_1687;
        }
    }

    private float Cls_397() {
        float var1 = 0.0F;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (id_11082(this.id_8373)) {
            var1 = 0.05F;
        } else if (!this.id_7806.id_0328()) {
            if (!this.id_11047.id_0328()) {
                var1 = 0.15F;
            } else {
                var1 = Float.intBitsToFloat(id_11083(-1436388638) ^ 2062389599);
            }
        } else {
            var1 = 0.04F;
        }

        return var1;
    }

    private static float id_6427(float var0) {
        float var1 = 0.0F;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (var0 <= 0.0F) {
            var1 = 0.0F;
        } else if (!(var0 >= 1.0F)) {
            var1 = (float)(
                Math.pow(2.0, -10.0F * var0)
                        * Math.sin(
                            (var0 * 10.0F - 0.75F)
                                * 2.0943951023931953
                        )
                    + 1.0
            );
        } else {
            var1 = 1.0F;
        }

        return var1;
    }

    private static float id_0614(float var0) {
        return (float)Math.sin(
            class_3532.method_15363(var0, 0.0F, 1.0F)
                * 3.141592653589793
                * 0.5
        );
    }

    private static int id_11075(int var0, float var1) {
        int var2 = id_11084(Math.round((var0 >>> (24)) * id_11085(var1, 0.0F, 1.0F)), 0, 255);
        return var2 << (24) | var0 & (16777215);
    }

    private void id_11070(class_4587 var1, Cls_455 var2, class_243 var3) {
        if (this.id_5831()) {
            this.id_11074(var1, var2, var3);
        } else if (this.id_11050.id_0328()) {
            this.id_2589(var1, var2, var3);
        } else {
            float var4 = var2.Cls_717(this.id_7228);
            float var5 = 1.0F - var4;
            float var6 = id_11073(var4);
            float var7 = id_8330(var6);
            if (var5 < 0.5F) {
                var7 *= id_11086(var7);
            }

            float var8 = (var5 > 0.5F ? id_6427(var6 * var6) : id_9446(var6)) * this.id_2305.id_0175();
            if (!(var8 <= 0.001F) && !(var7 <= 0.001F)) {
                float var9 = id_7560(var6) * 90.0F / (1.0F + var6);
                class_2960 var10 = this.id_11077(var2.id_7892, var5);
                RenderSystem.setShaderTexture(0, var10);
                var1.method_22903();
                var1.method_22904(var2.id_7891.field_1352 - var3.field_1352, var2.id_7891.field_1351 - var3.field_1351, var2.id_7891.field_1350 - var3.field_1350);
                var1.method_22907(class_7833.field_40716.rotationDegrees(var9));
                Matrix4f var11 = var1.method_23760().method_23761();
                float var12 = var8 * 0.5F;
                int var13 = var2.id_7892 * 30;
                class_287 var14 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
                var14.method_22918(var11, -var12, 0.0F, -var12).method_22913(0.0F, 0.0F).method_39415(this.id_11065(var13, var7));
                var14.method_22918(var11, -var12, 0.0F, var12).method_22913(0.0F, 1.0F).method_39415(this.id_11065(var13 + 324, var7));
                var14.method_22918(var11, var12, 0.0F, var12).method_22913(1.0F, 1.0F).method_39415(this.id_11065(var13 + 648, var7));
                var14.method_22918(var11, var12, 0.0F, -var12).method_22913(1.0F, 0.0F).method_39415(this.id_11065(var13 + 972, var7));
                class_286.method_43433(var14.method_60800());
                if (this.id_11055.id_0179()) {
                    this.id_11076(var11, var12, var13, var7);
                }

                var1.method_22909();
            }
        }
    }

    private void id_2589(class_4587 var1, Cls_455 var2, class_243 var3) {
        float var4 = var2.Cls_717(this.id_7228);
        float var5 = id_9446(class_3532.method_15363((float)(this.id_7228 - var2.id_1578) / 700.0F, 0.0F, 1.0F));
        float var6 = var4 <= 0.55F ? 1.0F : 1.0F - (float)Math.pow(class_3532.method_15363((var4 - 0.55F) / 0.45F, 0.0F, 1.0F), 3.0);
        float var7 = this.id_2305.id_0175() * var5 * 0.5F;
        if (!(var7 <= 0.001F) && !(var6 <= 0.001F)) {
            RenderSystem.setShaderTexture(0, id_1687);
            var1.method_22903();
            var1.method_22904(var2.id_7891.field_1352 - var3.field_1352, var2.id_7891.field_1351 - var3.field_1351, var2.id_7891.field_1350 - var3.field_1350);
            var1.method_22907(class_7833.field_40716.rotationDegrees((float)(this.id_7228 - var2.id_1578) * 0.018F));
            Matrix4f var8 = var1.method_23760().method_23761();
            int var9 = var2.id_7892 * 30;
            int var10 = Math.round(this.id_10048.id_0175());
            float var11 = this.id_11056.id_0175();
            class_287 var12 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

            for (int var13 = 0; var13 < var10; var13++) {
                float var14 = (float)var13 / var10;
                float var15 = var6 * (1.0F - var14) * 0.5F;
                if (!(var15 <= 0.003921569F)) {
                    float var16 = var7 * (1.0F + var14 * 0.08F);
                    float var17 = var13 * var11;
                    var12.method_22918(var8, -var16, var17, -var16).method_22913(0.0F, 0.0F).method_39415(this.id_11065(var9 + 90, var15));
                    var12.method_22918(var8, -var16, var17, var16).method_22913(0.0F, 1.0F).method_39415(this.id_11065(var9 + 360, var15));
                    var12.method_22918(var8, var16, var17, var16).method_22913(1.0F, 1.0F).method_39415(this.id_11065(var9 + 630, var15));
                    var12.method_22918(var8, var16, var17, -var16).method_22913(1.0F, 0.0F).method_39415(this.id_11065(var9 + 900, var15));
                }
            }

            class_286.method_43433(var12.method_60800());
            var1.method_22909();
        }
    }

    private static float id_8330(float var0) {
        return (float)Math.sqrt(Math.max(0.0F, 1.0F - (var0 - 1.0F) * (var0 - 1.0F)));
    }

    private static float id_11086(float var0) {
        if (var0 <= 0.0F) {
            return 0.0F;
        } else if (var0 >= 1.0F) {
            return 1.0F;
        } else {
            return var0 < 0.5F
                ? (float)Math.pow(
                        2.0,
                        20.0F * var0
                            - 10.0F
                    )
                    * 0.5F
                : (
                        2.0F
                            - (float)Math.pow(
                                2.0,
                                -20.0F * var0 + 10.0F
                            )
                    )
                    * 0.5F;
        }
    }

    private static int Cls_605(int var0, int var1, float var2) {
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;

        if (!id_11087()) {
            Cls_834.id_0022();
            throw null;
        }

        var2 = id_8872(var2, 0.0F, 1.0F);
        var3 = id_7078(id_11088(var2, var0 >>> 24, var1 >>> (24)));
        var4 = Math.round(
            class_3532.method_48781(
                var2,
                var0 >> (16) & (255),
                var1 >> 16 & 255
            )
        );
        var5 = Math.round(
            class_3532.method_48781(
                var2,
                var0 >> 8 & (255),
                var1 >> (8) & (255)
            )
        );
        var6 = Math.round(
            class_3532.method_48781(var2, var0 & (255), var1 & 255)
        );
        var7 = var3 << (24) | var4 << 16 | var5 << 8 | var6;
        return var7;
    }

    private static int id_6088(int var0) {
        int var1 = var0 >>> (24);
        int var2 = Math.round(
            (var0 >> (16) & 255) * 0.28F
        );
        int var3 = Math.round((var0 >> 8 & (255)) * 0.28F);
        int var4 = Math.round((var0 & 255) * 0.28F);
        return var1 << 24 | var2 << (16) | var3 << (8) | var4;
    }

    private static class_2960 id_3288(String var0) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        return class_2960.method_60655("minecraft", "vegaline/modules/jumpcircles/" + var0);
    }

    private boolean id_10196() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_5831();
        }
    }

    private static float id_8872(float var0, float var1, float var2) {
        return class_3532.method_15363(var0, var1, var2);
    }

    private static boolean id_7364(class_2680 var0, class_2248 var1) {
        return var0.method_27852(var1);
    }

    private static Cls_349 id_11068(Cls_208 var0) {
        return var0.id_0337();
    }

    private static int Cls_016(int var0, int var1, int var2) {
        return class_3532.method_15340(var0, var1, var2);
    }

    private static String[] id_11089(String var0) {
        return var0.split("\u0007\u0016", -1);
    }

    private static boolean id_11087() {
        return Cls_834.id_0021();
    }

    private static boolean id_11082(Cls_743 var0) {
        return var0.id_0328();
    }

    private static Cls_349 id_11067(Cls_208 var0) {
        return var0.id_0337();
    }

    private static Cls_349 id_0723(Cls_208 var0) {
        return var0.id_0337();
    }

    private static int id_11080(int var0) {
        return Integer.reverse(var0);
    }

    private static float id_11085(float var0, float var1, float var2) {
        return class_3532.method_15363(var0, var1, var2);
    }

    private static int id_11084(int var0, int var1, int var2) {
        return class_3532.method_15340(var0, var1, var2);
    }

    private static boolean id_11078(Cls_743 var0) {
        return var0.id_0328();
    }

    private static int id_7078(float var0) {
        return Math.round(var0);
    }

    private static int id_11081(int var0, int var1) {
        return Math.max(var0, var1);
    }

    private static int id_11069(int var0, int var1, float var2) {
        return Cls_605(var0, var1, var2);
    }

    private static String id_11090(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -1717981570) + id_11063 ^ Integer.reverse(var2 + var5 * -659527041), 3) - id_9903);
        }

        return new String(var4);
    }

    private static class_2680 id_3364(class_638 var0, class_2338 var1) {
        return var0.method_8320(var1);
    }

    private static int id_6380(class_2338 var0) {
        return var0.method_10264();
    }

    private static int id_11083(int var0) {
        return Integer.reverse(var0);
    }

    private static int id_11079(int var0, int var1, int var2) {
        return class_3532.method_15340(var0, var1, var2);
    }

    private static class_2338 id_5246(double var0, double var2, double var4) {
        return class_2338.method_49637(var0, var2, var4);
    }

    private static int id_10264(Cls_349 var0) {
        return var0.Cls_623();
    }

    private static int id_5030(Cls_349 var0) {
        return var0.Cls_623();
    }

    private static int id_11088(float var0, int var1, int var2) {
        return class_3532.method_48781(var0, var1, var2);
    }

    private static boolean id_4090() {
        return Cls_834.id_0025();
    }

    private static boolean Cls_811(Cls_743 var0) {
        return var0.id_0328();
    }

    private static int id_10426(float var0, float var1, float var2) {
        return Color.HSBtoRGB(var0, var1, var2);
    }

    private static int id_11066(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }
}
