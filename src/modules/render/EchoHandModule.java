package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_10156;
import net.minecraft.class_10366;
import net.minecraft.class_1799;
import net.minecraft.class_1806;
import net.minecraft.class_276;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_3532;
import net.minecraft.class_5498;
import net.minecraft.class_5944;
import net.minecraft.class_6367;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Echo Hand", category = ModuleCategory.Cls_213, desc = "Adds delayed glow around first-person hands and items")
public class EchoHandModule extends ModuleBase {
    private static EchoHandModule id_3170;
    private final Cls_575 id_3171 = new Cls_575(this, "Mode");
    private final Cls_743 ElytraHelperModule = new Cls_743(this.id_3171, "Echo Trail");
    private final Cls_743 id_3172 = new Cls_743(this.id_3171, "Flame");
    public static Cls_733 id_3173 = new Cls_733(Moondlc.id("hand_echo_trail"), class_290.field_1575);
    private static class_10156 id_3174 = id_3173.id_10025;
    public static Cls_733 id_0086 = new Cls_733(Moondlc.id("hand_flame_trail"), class_290.field_1575);
    private static class_10156 Cls_566 = id_0086.id_10025;
    private final Cls_214 Cls_491 = new Cls_214(this, "Echo Trail", this::Cls_488).id_0305(true);
    private final Cls_366 id_3175 = new Cls_366(this, "Strength", this::id_3172)
        .id_0154(0.05F)
        .id_0155(1.5F)
        .id_0156(0.05F)
        .id_0157(0.75F);
    private final Cls_366 id_3176 = new Cls_366(this, "Radius", this::id_3177)
        .id_0154(2.0F)
        .id_0155(28.0F)
        .id_0156(0.5F)
        .id_0157(11.0F);
    private final Cls_366 id_3178 = new Cls_366(this, "Trail", this::id_3179)
        .id_0154(0.55F)
        .id_0155(0.96F)
        .id_0156(0.01F)
        .id_0157(0.84F);
    private final Cls_366 id_3180 = new Cls_366(this, "Lag", this::id_3181)
        .id_0154(0.0F)
        .id_0155(3.0F)
        .id_0156(0.05F)
        .id_0157(1.15F);
    private final Cls_208 id_3182 = new Cls_208(this, "Color", this::id_3183).id_0303(Cls_349.id_1261(-924394030));
    private final Cls_214 id_3184 = new Cls_214(this, "Outside Only", this::id_3185).id_0305(true);
    private final Cls_575 id_3186 = new Cls_575(this, "Flame Color", this::id_3187);
    private final Cls_743 id_3188 = new Cls_743(this.id_3186, "Custom");
    private final Cls_743 id_3189 = new Cls_743(this.id_3186, "Client");
    private final Cls_743 id_2271 = new Cls_743(this.id_3186, "Rainbow");
    private final Cls_208 id_3190 = new Cls_208(this, "Flame Color Value", this::id_3191)
        .id_0303(
            new Cls_349(
                255.0F,
                255.0F,
                255.0F,
                230.0F
            )
        );
    private final Cls_366 id_3192 = new Cls_366(this, "Flame Strength", this::id_3193)
        .id_0154(0.0F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(0.85F);
    private final Cls_366 id_3194 = new Cls_366(this, "Rise Speed", this::id_3195).id_0154(0.0F).id_0155(2.0F).id_0156(0.05F).id_0157(0.0F);
    private final Cls_366 id_3196 = new Cls_366(this, "Wobble", this::id_3197)
        .id_0154(0.0F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(0.65F);
    private final Cls_366 id_3198 = new Cls_366(this, "Length", this::id_1589)
        .id_0154(0.1F)
        .id_0155(2.5F)
        .id_0156(0.05F)
        .id_0157(0.95F);
    private final Cls_366 id_3199 = new Cls_366(this, "Flame Brightness", this::id_3200)
        .id_0154(0.0F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(0.9F);
    private final Cls_366 id_3201 = new Cls_366(this, "Width", this::id_3202)
        .id_0154(0.1F)
        .id_0155(3.0F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    private final Cls_366 id_3203 = new Cls_366(this, "Fire", this::id_3204)
        .id_0154(0.0F)
        .id_0155(3.0F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    private final Cls_366 id_2645 = new Cls_366(this, "Turbulence", this::id_3205)
        .id_0154(0.0F)
        .id_0155(3.0F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    private final Cls_214 id_0703 = new Cls_214(this, "Only Items", this::id_3206).id_0305(false);
    private class_6367 Cls_267;
    private class_6367 id_3207;
    private class_6367 id_3208;
    private class_6367 id_3209;
    private float id_3210;
    private float id_1073;
    private float id_2141;
    private float id_1447;
    private float id_3211;
    private float id_3212;
    private boolean id_1492;
    private static final int id_3213 = -1032730072;
    private static final int id_3214 = 2087738627;

    public EchoHandModule() {
        id_3170 = this;
    }

    @Override
    public void nc() {
        id_3217(this);
        this.id_3218();
    }

    private class_6367 id_3219(class_6367 var1, int var2, int var3, boolean var4) {
        if (var1 == null) {
            var1 = new class_6367(var2, var3, (boolean)var4);
            this.id_3220(var1);
        } else if (var1.field_1482 != var2 || var1.field_1481 != var3) {
            var1.method_1234(var2, var3);
            this.id_3220(var1);
        }

        this.id_3221(var1);
        return var1;
    }

    private static String id_3222(String var0, int var1, int var2, int var3) {
        return id_3223(var0, var1, var2, var3);
    }

    private static String id_1150(String var0, int var1, int var2, int var3) {
        return id_3223(var0, var1, var2, var3);
    }

    private boolean id_3204() {
        return !this.id_3172.id_0328();
    }

    private boolean id_3179() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.ElytraHelperModule.id_0328();
        }
    }

    private boolean id_1589() {
        return !this.id_3172.id_0328();
    }

    private boolean id_3183() {
        int var5 = !this.ElytraHelperModule.id_0328() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 16692;
        }

        return var5 != 0;
    }

    private static void id_3224(class_6367 var0, boolean var1) {
        var0.method_1235(var1);
    }

    private static int Cls_487(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String[] u6frdjit6cm6(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void id_3225(EchoHandModule var0, int var1, int var2) {
        var0.id_3226(var1, var2);
    }

    private Cls_349 id_1032() {
        float var1 = 0.0F;
        Cls_349 var4 = null;

        if (this.id_3188.id_0328()) {
            var4 = this.id_3190.id_0337();
        } else if (this.id_3189.id_0328()) {
            var1 = (float)(
                (Math.sin(System.currentTimeMillis() / 520.0) + 1.0)
                    * 0.5
            );
            Cls_349 var2 = new Cls_349(
                230.0F,
                80.0F,
                180.0F,
                230.0F
            );
            Cls_349 var3 = new Cls_349(
                255.0F,
                50.0F,
                150.0F,
                230.0F
            );
            var4 = var2.id_0248(var3, var1);
        } else if (!this.id_2271.id_0328()) {
            var4 = this.id_3190.id_0337();
        } else {
            var1 = (float)(System.currentTimeMillis() % (4000L))
                / 4000.0F;
            Cls_349 var22 = Cls_349.id_0686(var1, 0.72F, 1.0F);
            var4 = var22.id_0249(230.0F);
        }

        return var4;
    }

    public void Cls_530() {
        if (this.id_3227()) {
            class_276 var1 = mc.method_1522();
            if (var1 != null) {
                int var2 = var1.field_1482;
                int var3 = var1.field_1481;
                this.id_3226(var2, var3);
                id_3224(this.Cls_267, true);
                Cls_467(var1, var2, var3);
                this.Cls_267.method_29329(var1);
                id_3228(var1, true);
                this.id_3229(var1, var2, var3);
            }
        }
    }

    private static boolean id_3230(EchoHandModule var0) {
        return var0.id_0007();
    }

    private boolean Cls_488() {
        return !this.ElytraHelperModule.id_0328();
    }

    public static EchoHandModule id_3233() {
        return id_3170;
    }

    private boolean id_3177() {
        return !this.ElytraHelperModule.id_0328();
    }

    private boolean id_3172() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.ElytraHelperModule.id_0328();
        }
    }

    private boolean id_3193() {
        return !this.id_3172.id_0328();
    }

    private boolean id_3195() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_3172.id_0328();
        }
    }

    private boolean id_3187() {
        return !this.id_3172.id_0328();
    }

    private boolean id_3181() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.ElytraHelperModule.id_0328();
    }

    private boolean id_3185() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.ElytraHelperModule.id_0328();
        }
    }

    private boolean id_3197() {
        return !this.id_3172.id_0328();
    }

    private boolean id_3191() {
        return !this.id_3172.id_0328() || !this.id_3188.id_0328();
    }

    private boolean id_3202() {
        return !this.id_3172.id_0328();
    }

    private boolean id_3206() {
        return !this.id_3172.id_0328();
    }

    private boolean id_3200() {
        return !this.id_3172.id_0328();
    }

    private boolean id_3205() {
        return !this.id_3172.id_0328();
    }

    private void id_3229(class_276 var1, int var2, int var3) {
        this.id_3234();
        boolean var4 = this.id_3172.id_0328();
        class_10156 var5 = var4 ? Cls_566 : id_3174;
        this.id_3209.method_1235(true);
        RenderSystem.disableBlend();
        RenderSystem.disableDepthTest();
        this.id_3235();
        class_5944 var6 = RenderSystem.setShader(var5);
        if (var6 != null) {
            if (var4) {
                this.Cls_804(var6, var2, var3, 0.0F);
            } else {
                this.id_3236(var6, var2, var3, 0.0F);
            }

            this.id_3237(this.id_3209.field_1482, this.id_3209.field_1481);
        }

        class_6367 var7 = this.id_3208;
        this.id_3208 = this.id_3209;
        this.id_3209 = var7;
        var1.method_1235(true);
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
        this.id_3235();
        class_5944 var8 = RenderSystem.setShader(var5);
        if (var8 != null) {
            if (var4) {
                this.Cls_804(var8, var2, var3, 1.0F);
            } else {
                this.id_3236(var8, var2, var3, 1.0F);
            }

            this.id_3237(var2, var3);
        }

        this.id_3238(5);
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();
        RenderSystem.enableDepthTest();
    }

    private void id_3235() {
        if (id_3241()) {
            throw null;
        }

        RenderSystem.setShaderTexture(0, id_3239(this.Cls_267));
        id_3240(1, this.id_3207.method_30277());
        RenderSystem.setShaderTexture(2, this.id_3208.method_30277());
        RenderSystem.setShaderTexture(3, this.Cls_267.method_30278());
        RenderSystem.setShaderTexture(4, this.id_3207.method_30278());
    }

    public void id_3242() {
        if (!Cls_834.id_0021()) {
            id_3243();
        }

        if (this.id_3227()) {
            class_276 var1 = mc.method_1522();
            if (var1 != null) {
                id_3225(this, var1.field_1482, var1.field_1481);
                this.id_3207.method_1235(true);
                var1.method_1237(this.id_3207.field_1482, this.id_3207.field_1481);
                this.id_3207.method_29329(var1);
                var1.method_1235(true);
            }
        }
    }

    public boolean id_3227() {
        if (!id_3230(this)) {
            int var5 = 0;
            if (Cls_834.id_0661() == 0) {
                var5 = 0 ^ 27366;
            }

            return var5 != 0;
        } else if (this.ElytraHelperModule.id_0328() && !this.Cls_491.id_0179()) {
            return false;
        } else if (mc.field_1724 == null || mc.field_1690.method_31044() != class_5498.field_26664) {
            return false;
        } else if (this.id_3244()) {
            return false;
        } else {
            return this.id_3172.id_0328() && this.id_0703.id_0179() ? !mc.field_1724.method_6047().method_7960() || !mc.field_1724.method_6079().method_7960() : true;
        }
    }

    private void id_3236(class_5944 var1, int var2, int var3, float var4) {
        this.id_3245(var1, "Resolution", var2, var3);
        Cls_723(this, var1, "Strength", this.id_3175.id_0175());
        this.id_3246(var1, "Radius", this.id_3176.id_0175());
        this.id_3246(var1, "TrailDecay", this.id_3178.id_0175());
        id_3247(this, var1, "Lag", id_3248(this.id_3180));
        id_3249(this, var1, "CameraShift", this.id_2141, this.id_1447);
        id_3250(
            this,
            var1,
            id_3251(
                id_3223("㑿\ud9f8窧ᱝ쇯抈", -679105925, 1589542934, id_3252(-644168346) ^ -1293241353),
                id_3223("⫝̸읪搦˩\udf66簖᪲", id_3253(1938421739, 19), -1742187419, -733353364)
            ),
            var4
        );
        Cls_505(this, var1, "Time", (float)System.nanoTime() / 1.0E9F);
        this.id_3254(var1, "EchoColor", this.id_3182.id_0337());
        this.id_3246(var1, "OuterOnly", this.id_3184.id_0179() ? 1.0F : 0.0F);
    }

    private void Cls_804(class_5944 var1, int var2, int var3, float var4) {
        this.id_3245(var1, "Resolution", var2, var3);
        this.id_3246(var1, "Strength", this.id_3192.id_0175());
        this.id_3246(var1, "RiseSpeed", this.id_3194.id_0175());
        id_3255(this, var1, id_3223("挘躋ⷛ䬼隟㗭", 904017973, id_3256(461440769) ^ -740179230, -2002292769), id_3257(this.id_3196));
        this.id_3246(
            var1, id_3223("퍊㻋鶛id_3258⛕薇\ue30b仯걃ଋ盺", id_3259(2051918568) ^ -762448765, 303115576, -2002292769), this.id_3198.id_0175()
        );
        this.id_3246(var1, "Brightness", id_3260(this.id_3199));
        this.id_3246(var1, "FlameWidth", this.id_3201.id_0175());
        this.id_3246(var1, "Fire", id_3261(this.id_3203));
        this.id_3246(var1, "Turbulence", this.id_2645.id_0175());
        id_3262(this, var1, "CameraShift", this.id_2141, this.id_1447);
        id_3263(
            this,
            var1,
            "Comp".concat(id_3223("䣱ꕆ\u0601惻뵇Ḕ碓핷㟓", Cls_487(1785877624, 15), 475456118, -2002292769)),
            var4
        );
        this.id_3246(var1, "Time", (float)System.nanoTime() / 1.0E9F);
        this.id_3254(var1, "FlameColor", this.id_1032());
    }

    private void id_3234() {
        if (mc.field_1724 == null) {
            this.id_3218();
        } else {
            float var1 = mc.field_1724.method_36454();
            float var2 = mc.field_1724.method_36455();
            if (!this.id_1492) {
                this.id_3210 = var1;
                this.id_1073 = var2;
                this.id_1492 = true;
            } else {
                float var3 = class_3532.method_15393(var1 - this.id_3210);
                float var4 = var2 - this.id_1073;
                this.id_3210 = var1;
                this.id_1073 = var2;
                float var5 = this.id_3172.id_0328() ? 1.0F : this.id_3180.id_0175();
                float var6 = class_3532.method_15363(var3 * 0.002F * var5, -0.065F, 0.065F);
                float var7 = class_3532.method_15363(-var4 * 0.002F * var5, -0.065F, 0.065F);
                this.id_3211 = this.id_3211 + (var6 - this.id_2141) * 0.18F;
                this.id_3212 = this.id_3212 + (var7 - this.id_1447) * 0.18F;
                this.id_3211 *= 0.74F;
                this.id_3212 *= 0.74F;
                this.id_2141 = class_3532.method_15363((this.id_2141 + this.id_3211) * 0.92F, -0.075F, 0.075F);
                this.id_1447 = class_3532.method_15363((this.id_1447 + this.id_3212) * 0.92F, -0.075F, 0.075F);
            }
        }
    }

    private void id_3218() {
        this.id_1492 = false;
        this.id_3210 = 0.0F;
        this.id_1073 = 0.0F;
        this.id_2141 = 0.0F;
        this.id_1447 = 0.0F;
        this.id_3211 = 0.0F;
        this.id_3212 = 0.0F;
    }

    private void id_3245(class_5944 var1, String var2, float var3, float var4) {
        if (var1.method_34582(var2) != null) {
            var1.method_34582(var2).method_1255(var3, var4);
        }
    }

    private void id_3246(class_5944 var1, String var2, float var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (var1.method_34582(var2) != null) {
            var1.method_34582(var2).method_1251(var3);
        }
    }

    private void id_3254(class_5944 var1, String var2, Cls_349 var3) {
        if (var1.method_34582(var2) != null) {
            var1.method_34582(var2)
                .method_35657(
                    var3.id_0349() / 255.0F,
                    var3.id_0325() / 255.0F,
                    var3.id_0352() / 255.0F,
                    var3.id_0326() / 255.0F
                );
        }
    }

    private void id_3221(class_6367 var1) {
        int var2 = -1530190903;
        var2 = Integer.rotateLeft(var2 * -1074789313, 17) ^ -478529680;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 17);

        GlStateManager._bindTexture(var1.method_30277());
        GlStateManager._texParameter(3553, 10241, 9729);
        GlStateManager._texParameter(3553, 10240, 9729);
        if (var1.method_30278() != -1) {
            Cls_463.id_3265(-474791648, var2);
            GlStateManager._bindTexture(var1.method_30278());
            GlStateManager._texParameter(3553, 10241, 9729);
            GlStateManager._texParameter(3553, 10240, 9729);
        }

        GlStateManager._bindTexture(0);
    }

    private void id_3220(class_6367 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var1.method_1236(0.0F, 0.0F, 0.0F, 0.0F);
        var1.method_1230();
    }

    private void id_3226(int var1, int var2) {
        int var3 = this.id_3172.id_0328() ? 1 : 2;
        int var4 = Math.max(1, var1 / var3);
        int var5 = Math.max(1, var2 / var3);
        this.Cls_267 = this.id_3219(this.Cls_267, var1, var2, true);
        this.id_3207 = this.id_3219(this.id_3207, var1, var2, true);
        this.id_3208 = this.id_3219(this.id_3208, var4, var5, false);
        this.id_3209 = this.id_3219(this.id_3209, var4, var5, false);
    }

    private void id_3237(int var1, int var2) {
        Matrix4fStack var3 = RenderSystem.getModelViewStack();
        var3.pushMatrix();
        var3.identity();
        RenderSystem.setProjectionMatrix(new Matrix4f().setOrtho(0.0F, var1, var2, 0.0F, -1000.0F, 1000.0F), class_10366.field_54954);
        Matrix4f var4 = new Matrix4f();
        class_287 var5 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
        var5.method_22918(var4, 0.0F, 0.0F, 0.0F).method_39415(-1);
        var5.method_22918(var4, 0.0F, var2, 0.0F).method_39415(-1);
        var5.method_22918(var4, var1, var2, 0.0F).method_39415(-1);
        var5.method_22918(var4, var1, 0.0F, 0.0F).method_39415(-1);
        class_286.method_43433(var5.method_60800());
        var3.popMatrix();
    }

    private void id_3238(int var1) {
        int var2 = 0;

        var2 = 0;
        while (var2 < var1) {
            RenderSystem.setShaderTexture(var2, 0);
            var2++;
        }
    }

    private void id_3266() {
        this.id_3267(this.Cls_267);
        this.id_3267(this.id_3207);
        this.id_3267(this.id_3208);
        this.id_3267(this.id_3209);
        this.Cls_267 = null;
        this.id_3207 = null;
        this.id_3208 = null;
        this.id_3209 = null;
    }

    private void id_3267(class_6367 var1) {
        if (var1 != null) {
            var1.method_1238();
        }
    }

    private boolean id_3244() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return mc.field_1724 == null ? false : this.id_3268(mc.field_1724.method_6047()) || this.id_3268(mc.field_1724.method_6079());
        }
    }

    private boolean id_3268(class_1799 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !var1.method_7960() && var1.method_7909() instanceof class_1806;
        }
    }

    private static void id_3217(EchoHandModule var0) {
        var0.id_3266();
    }

    private static int id_3253(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_3269(String var0, int var1, int var2, int var3) {
        return id_3223(var0, var1, var2, var3);
    }

    private static void id_3247(EchoHandModule var0, class_5944 var1, String var2, float var3) {
        var0.id_3246(var1, var2, var3);
    }

    private static float id_3248(Cls_366 var0) {
        return var0.id_0175();
    }

    private static void id_3250(EchoHandModule var0, class_5944 var1, String var2, float var3) {
        var0.id_3246(var1, var2, var3);
    }

    private static String id_3270(String var0, int var1, int var2, int var3) {
        return id_3223(var0, var1, var2, var3);
    }

    private static void Cls_505(EchoHandModule var0, class_5944 var1, String var2, float var3) {
        var0.id_3246(var1, var2, var3);
    }

    private static float id_3257(Cls_366 var0) {
        return var0.id_0175();
    }

    private static float id_3260(Cls_366 var0) {
        return var0.id_0175();
    }

    private static void id_3263(EchoHandModule var0, class_5944 var1, String var2, float var3) {
        var0.id_3246(var1, var2, var3);
    }

    private static String id_3223(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -84023276 ^ var2 - var5) + id_3214, 6) ^ id_3213 + var5 * 1387814235);
        }

        return new String(var4);
    }

    private static int id_3239(class_6367 var0) {
        return var0.method_30277();
    }

    private static String id_3251(String var0, String var1) {
        return var0.concat(var1);
    }

    private static int id_3259(int var0) {
        return Integer.reverse(var0);
    }

    private static void id_3228(class_276 var0, boolean var1) {
        var0.method_1235(var1);
    }

    private static int id_3256(int var0) {
        return Integer.reverse(var0);
    }

    private static void id_3255(EchoHandModule var0, class_5944 var1, String var2, float var3) {
        var0.id_3246(var1, var2, var3);
    }

    private static boolean id_3241() {
        return Cls_834.id_0025();
    }

    private static String[] id_3232(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void Cls_723(EchoHandModule var0, class_5944 var1, String var2, float var3) {
        var0.id_3246(var1, var2, var3);
    }

    private static float id_3261(Cls_366 var0) {
        return var0.id_0175();
    }

    private static void id_3240(int var0, int var1) {
        RenderSystem.setShaderTexture(var0, var1);
    }

    private static void id_3249(EchoHandModule var0, class_5944 var1, String var2, float var3, float var4) {
        var0.id_3245(var1, var2, var3, var4);
    }

    private static void id_3243() {
        Cls_834.id_0022();
    }

    private static int id_3252(int var0) {
        return Integer.reverse(var0);
    }

    private static void Cls_467(class_276 var0, int var1, int var2) {
        var0.method_1237(var1, var2);
    }

    private static void id_3262(EchoHandModule var0, class_5944 var1, String var2, float var3, float var4) {
        var0.id_3245(var1, var2, var3, var4);
    }
}
