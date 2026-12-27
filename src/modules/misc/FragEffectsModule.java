package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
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
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;

@ModuleInfo(name = "FragEffects", category = ModuleCategory.id_2775, desc = "Vega frag strike effect")
public class FragEffectsModule extends ModuleBase {
    private static FragEffectsModule id_8021;
    private static class_2960 id_9892 = us.movy.moondlc.Moondlc.id("images/bloom.png");
    private final Cls_214 id_8103 = new Cls_214(this, "NoMobsDetect").id_0305(true);
    private final List<Cls_359> id_9620 = new ArrayList<>();
    private final List<id_6954> id_8398 = new ArrayList<>();
    private class_1309 id_9895;
    private long id_4112;
    private boolean id_4705;
    private boolean id_4826;
    private final Cls_255<Cls_048> id_9662 = this::id_5284;
    private final Cls_255<Cls_235> id_9896 = this::id_8811;
    private final Cls_255<Cls_024> id_2569 = this::id_9897;
    private final Cls_255<Cls_021> id_9898 = this::id_8340;
    private final Cls_255<Cls_657> id_9602 = this::id_9899;
    private static final int id_6481 = -705986888;
    private static final int id_9900 = -1043774718;

    public FragEffectsModule() {
        id_8021 = this;
    }

    @Override
    public void nc() {
        if (!Cls_834.id_0021()) {
            id_3729();
        }

        this.id_9620.clear();
        this.id_8398.clear();
        this.id_9895 = null;
        this.id_4112 = 0L;
        this.id_4705 = false;
        this.id_4826 = false;
    }

    private void id_9901(class_287 var1, class_4587 var2, class_4184 var3, class_243 var4, float var5, int var6) {
        var2.method_22903();
        var2.method_22904(var4.field_1352, var4.field_1351, var4.field_1350);
        var2.method_22907(class_7833.field_40716.rotationDegrees(180.0F - var3.method_19330()));
        var2.method_22907(class_7833.field_40714.rotationDegrees(-var3.method_19329()));
        Matrix4f var7 = var2.method_23760().method_23761();
        var1.method_22918(var7, -var5, -var5, 0.0F).method_39415(var6);
        var1.method_22918(var7, -var5, var5, 0.0F).method_39415(var6);
        var1.method_22918(var7, var5, var5, 0.0F).method_39415(var6);
        var1.method_22918(var7, var5, -var5, 0.0F).method_39415(var6);
        var2.method_22909();
    }

    private void id_9115(class_287 var1, boolean var2) {
        class_9801 var3 = var1.method_60794();
        if (var2 && var3 != null) {
            class_286.method_43433(var3);
        }
    }

    private void id_3042(Cls_657 var1) {
        float var2 = this.id_0007() ? 1.0F : 0.0F;
        if (var2 != 0.0F && !this.id_8398.isEmpty() && mc.field_1773 != null) {
            class_4587 var3 = var1.id_0335();
            class_4184 var4 = mc.field_1773.method_19418();
            class_243 var5 = var4.method_19326();
            boolean var6 = this.id_4705 && System.currentTimeMillis() - this.id_4112 < 260L;
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.disableCull();
            RenderSystem.setShader(class_10142.field_53876);
            class_287 var7 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
            boolean var8 = false;

            for (id_6954 var10 : this.id_8398) {
                float var11 = class_3532.method_15363(Math.min(var10.id_8916() * 3.0F, 1.0F) * var10.id_1323(), 0.0F, 1.0F) * var2;
                if (!(var11 <= 0.0F)) {
                    int var12 = this.id_0899(var11, var10.Cls_145);
                    class_243 var13 = var10.id_9902().method_1020(var5);
                    float var14 = var6 ? 0.022F : 0.014F + 0.018F * var10.id_1323();
                    this.id_9901(var7, var3, var4, var13, var14, var12);
                    var8 = true;
                }
            }

            this.id_9115(var7, var8);
            RenderSystem.depthMask(true);
            RenderSystem.enableCull();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableBlend();
        }
    }

    private void id_4561() {
        if (!this.id_8398.isEmpty()) {
            this.id_8398.removeIf(id_6954::id_6957);
        }
    }

    private void id_9903(class_1309 var1) {
        if (this.id_9904(var1) && var1.field_6012 >= 2 && !(var1.method_6032() <= 0.0F)) {
            for (Cls_359 var3 : this.id_9620) {
                if (id_3578(var3) && id_9905(var3, var1)) {
                    var3.id_6320(var1, 1000L);
                    return;
                }
            }

            if (this.id_9620.isEmpty()) {
                this.id_9620.add(new Cls_359(this, var1, 1000L, () -> this.id_9906(var1)));
            }
        }
    }

    private static String id_9907(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 856872656) + var2 ^ var5 * -2042368929) ^ id_6481) + id_9900);
        }

        return new String(var4);
    }

    private static void Cls_694(FragEffectsModule var0, class_1309 var1, int var2, float var3) {
        var0.id_9908(var1, var2, var3);
    }

    private void id_9908(class_1309 var1, int var2, float var3) {
        if (var1 != null) {
            float var4 = 0.1F;
            float var5 = var4 / 2.0F;
            class_243 var6 = id_9909(var1.method_19538(), 0.0, var1.method_17682() * 0.45F, 0.0);

            for (int var7 = 0; var7 < var2; var7++) {
                float var8 = (float)var7 / var2;
                float var9 = -var5 / 2.0F + (float)Math.random() * var5;
                float var10 = 0.25F
                    + (
                        -0.0125F
                            + (float)Math.random() * 0.5F / 20.0F
                    );
                float var11 = var4 * (float)Math.random();
                this.id_8398
                    .add(
                        new id_6954(
                            var6.method_1031(0.0, var9, 0.0),
                            var8 * 360.0F,
                            Float.intBitsToFloat(id_9910(8064, 17)),
                            0.5F + var10,
                            36.0F * (float)Math.random(),
                            var11,
                            var3
                        )
                    );
            }
        }
    }

    private boolean id_9904(class_1309 var1) {
        return var1 != null && var1 != mc.field_1724 ? !this.id_8103.id_0179() || var1 instanceof class_1657 : false;
    }

    private void id_0547() {
    }

    private void id_8811(Cls_235 var1) {
        class_1309 var2 = var1.id_4797();
        if (this.id_9904(var2)) {
            boolean var3 = this.id_9912(var2);
            class_1297 var4 = var1.id_4148() != null ? var1.id_4148().method_5529() : null;
            boolean var5 = var4 == mc.field_1724;
            if (var3 || var5) {
                this.id_6364(var2);
                this.Cls_774(var2);
            }
        }
    }

    private static float id_8904(class_1297 var0) {
        return var0.method_17682();
    }

    private void id_5284(Cls_048 var1) {
        if (var1.id_0453() instanceof class_1309 var2) {
            this.id_9903(var2);
        }
    }

    private void id_8340(Cls_021 var1) {
        this.id_9913(var1);
    }

    private void Cls_774(class_1309 var1) {
        this.id_9620.removeIf(x -> FragEffectsModule.id_9914(var1, x));
    }

    private void id_9899(Cls_657 var1) {
        this.id_3042(var1);
    }

    private void id_9906(class_1309 var1) {
        this.id_6364(var1);
    }

    private static boolean id_9914(class_1309 var0, Cls_359 var1) {
        return var1.id_6318(var0);
    }

    private void id_9915() {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            class_1309 var1 = Cls_052.id_1118();
            if (var1 != null) {
                this.id_9903(var1);
            }

            if (mc.field_1765 instanceof class_3966 var2 && var2.method_17782() instanceof class_1309 var3) {
                this.id_9903(var3);
            }

            Iterator var5 = this.id_9620.iterator();

            while (var5.hasNext()) {
                Cls_359 var6 = (Cls_359)var5.next();
                var6.id_6319();
                if (var6.id_6321()) {
                    var5.remove();
                }
            }
        } else {
            this.id_9620.clear();
        }
    }

    private void id_9897(Cls_024 var1) {
        this.id_9915();
        this.id_4561();
    }

    private boolean id_9912(class_1309 var1) {
        if (!id_9918()) {
            Cls_834.id_0022();
            throw null;
        }

        for (Cls_359 var3 : this.id_9620) {
            if (id_9919(var3) && var3.id_6318(var1)) {
                return true;
            }
        }

        return false;
    }

    private void id_9920() {
        this.id_4112 = System.currentTimeMillis();
        this.id_4705 = true;
        this.id_4826 = false;
    }

    private float id_8592() {
        long var1 = 0L;
        long var3 = 0L;
        float var5 = 0.0F;

        if (!Cls_433()) {
            if (!this.id_4705) {
                var5 = 0.0F;
            } else {
                var1 = System.currentTimeMillis() - this.id_4112;
                if (var1 >= (260L)) {
                    var3 = var1 - (260L);
                    if (var3 < (620L)) {
                        var5 = 1.0F - this.id_9921((float)var3 / 620.0F);
                    } else {
                        var5 = 0.0F;
                    }
                } else {
                    var5 = 0.5F
                        + 0.5F * id_6994(this, (float)var1 / 260.0F);
                }
            }

            return var5;
        }

        throw null;
    }

    private float id_9922() {
        if (!this.id_4705) {
            return 0.0F;
        }

        long var1 = System.currentTimeMillis() - this.id_4112;
        if (var1 < 260L) {
            return 0.5F + 0.5F * this.id_9921((float)var1 / 260.0F);
        }

        if (!this.id_4826) {
            this.id_4826 = true;
            if (this.id_9895 != null) {
                this.id_9908(this.id_9895, 360, 2400.0F);
                this.id_9908(this.id_9895, 1200, 300.0F);
            }
        }

        long var3 = var1 - 260L;
        if (var3 >= 620L) {
            this.id_4705 = false;
            return 0.0F;
        } else {
            return 1.0F - this.id_9921((float)var3 / 620.0F);
        }
    }

    private void id_6364(class_1309 var1) {
        if (var1 != null) {
            this.id_9920();
            this.id_0547();
            this.id_3744(var1);
            Cls_694(this, var1, 2400, 150.0F);
            this.id_9908(var1, 3600, 450.0F);
            this.id_9895 = var1;
        }
    }

    private float id_4162(boolean var1) {
        float var2 = var1 ? id_9924(this) : this.id_8592();
        if (var2 < 0.005F) {
            return 0.0F;
        } else {
            return var2 > 0.995F ? 1.0F : var2;
        }
    }

    private void id_3744(class_1297 var1) {
        if (mc.field_1724 != null && var1 != null) {
            class_243 var2 = mc.field_1724.method_33571();
            class_243 var3 = var1.method_19538().method_1031(0.0, id_8904(var1) * 0.5, 0.0);
            class_243 var4 = id_5808(var3, var2);
            double var5 = Math.sqrt(var4.field_1352 * var4.field_1352 + var4.field_1350 * var4.field_1350);
            float var7 = (float)class_3532.method_15338(
                Math.toDegrees(Math.atan2(var4.field_1350, var4.field_1352)) - 90.0
            );
            float var8 = (float)(-Math.toDegrees(Math.atan2(var4.field_1351, var5)));
            if (Math.abs(class_3532.method_15393(id_9925(mc.field_1724) - var7)) > Float.intBitsToFloat(id_9926(1207959568, 26))
                || Math.abs(class_3532.method_15393(mc.field_1724.method_36455() - var8)) > 5.0F) {
                mc.field_1724.method_36456(var7);
                mc.field_1724.method_36457(var8);
            }
        }
    }

    private int id_0899(float var1, float var2) {
        int var3 = class_3532.method_15340(
            (int)(255.0F * var1), 0, 255
        );
        int var4 = class_3532.method_15340((int)(255.0F * var2), 0, 255);
        int var5 = class_3532.method_15340((int)(255.0F * var1 * var2), 0, id_9927(66846720, 14));
        return var3 << (24) | var4 << 16 | var5 << (8) | var5;
    }

    private void id_9913(Cls_021 var1) {
        float var2 = this.id_4162(true);
        if (var2 != 0.0F) {
            int var3 = mc.method_22683().method_4486();
            int var4 = mc.method_22683().method_4502();
            float var5 = var3 / 2.0F * (1.0F - var2) * (1.0F - var2);
            float var6 = var4 / 2.0F * (1.0F - var2) * (1.0F - var2);
            int var7 = class_3532.method_15340((int)(255.0F * (1.0F - var2 / 1.25F)), 0, 255);
            int var8 = class_3532.method_15340((int)(190.0F * var2), 0, 255);
            int var9 = var8 << 24 | 0xFF0000 | var7 << 8 | var7;
            RenderSystem.enableBlend();
            RenderSystem.blendFuncSeparate(class_4535.SRC_ALPHA, class_4534.ONE_MINUS_SRC_ALPHA, class_4535.ONE, class_4534.ZERO);
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.disableCull();
            RenderSystem.setShaderTexture(0, id_9892);
            RenderSystem.setShader(class_10142.field_53880);
            class_4587 var10 = var1.id_0821().method_51448();
            Matrix4f var11 = var10.method_23760().method_23761();
            float var12 = -var5;
            float var13 = -var6;
            float var14 = var3 + var5;
            float var15 = var4 + var6;
            class_287 var16 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            var16.method_22918(var11, var12, var13, 0.0F).method_22913(0.0F, 0.0F).method_39415(var9);
            var16.method_22918(var11, var12, var15, 0.0F).method_22913(0.0F, 1.0F).method_39415(var9);
            var16.method_22918(var11, var14, var15, 0.0F).method_22913(1.0F, 1.0F).method_39415(var9);
            var16.method_22918(var11, var14, var13, 0.0F).method_22913(1.0F, 0.0F).method_39415(var9);
            class_9801 var17 = var16.method_60794();
            if (var17 != null) {
                class_286.method_43433(var17);
            }

            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
            RenderSystem.enableCull();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableBlend();
        }
    }

    private float id_9921(float var1) {
        var1 = class_3532.method_15363(var1, 0.0F, 1.0F);
        return 1.0F - (float)Math.pow(1.0F - var1, 3.0);
    }

    private static int id_9910(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static void id_3729() {
        Cls_834.id_0022();
    }

    private static boolean id_9905(Cls_359 var0, class_1309 var1) {
        return var0.id_6318(var1);
    }

    private static boolean Cls_433() {
        return Cls_834.id_0025();
    }

    private static class_243 id_9909(class_243 var0, double var1, double var3, double var5) {
        return var0.method_1031(var1, var3, var5);
    }

    private static float id_6994(FragEffectsModule var0, float var1) {
        return var0.id_9921(var1);
    }

    private static float id_9925(class_746 var0) {
        return var0.method_36454();
    }

    private static boolean id_9918() {
        return Cls_834.id_0021();
    }

    private static boolean id_3578(Cls_359 var0) {
        return var0.id_6315();
    }

    private static class_243 id_5808(class_243 var0, class_243 var1) {
        return var0.method_1020(var1);
    }

    private static String[] fzwa75r9(String var0) {
        return var0.split("\u0007\u0012", -1);
    }

    public static FragEffectsModule id_9928() {
        return id_8021;
    }

    private static boolean id_9919(Cls_359 var0) {
        return var0.id_6315();
    }

    private static int id_9926(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int id_9927(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static float id_9924(FragEffectsModule var0) {
        return var0.id_9922();
    }
}
