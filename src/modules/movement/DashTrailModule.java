package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_5498;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "DashTrail", category = ModuleCategory.id_2773, desc = "Vega dash cubic trail")
public class DashTrailModule extends ModuleBase {
    private static int[] id_0068 = new int[0];
    private static DashTrailModule id_11271;
    public final Cls_214 Cls_500 = new Cls_214(this, "Self").id_0305(true);
    public final Cls_214 id_9159 = new Cls_214(this, "Players").id_0305(false);
    public final Cls_214 id_8287 = new Cls_214(this, "Friends").id_0305(true);
    public final Cls_575 Cls_032 = new Cls_575(this, "ColorMode");
    private final Cls_743 Cls_837 = new Cls_743(this.Cls_032, "RandomPalette");
    private final Cls_743 id_10107 = new Cls_743(this.Cls_032, "Custom");
    private final Cls_743 id_7460 = new Cls_743(this.Cls_032, "Client");
    private final Cls_743 id_9948 = new Cls_743(this.Cls_032, "Rainbow");
    public final Cls_208 id_3102 = new Cls_208(this, "PickColor")
        .id_0303(
            new Cls_349(
                170.0F,
                40.0F,
                255.0F,
                255.0F
            )
        );
    public final Cls_366 id_3954 = new Cls_366(this, "MaxDistToEntity")
        .id_0154(15.0F)
        .id_0155(100.0F)
        .id_0156(1.0F)
        .id_0157(25.0F);
    public final Cls_214 id_11272 = new Cls_214(this, "MotionsSmoothing").id_0305(false);
    public final Cls_214 id_4822 = new Cls_214(this, "DashSegments").id_0305(false);
    public final Cls_214 id_11273 = new Cls_214(this, "DashDots").id_0305(true);
    public final Cls_214 id_11274 = new Cls_214(this, "Lighting").id_0305(true);
    public final Cls_366 id_1177 = new Cls_366(this, "DashLength")
        .id_0154(0.5F)
        .id_0155(1.5F)
        .id_0156(0.05F)
        .id_0157(0.75F);
    public final Cls_575 id_9002 = new Cls_575(this, "Texture Mode");
    private final Cls_743 id_5761 = new Cls_743(this.id_9002, "Mixed");
    private final Cls_743 id_11275 = new Cls_743(this.id_9002, "Animated");
    private final Cls_743 id_11276 = new Cls_743(this.id_9002, "Static");
    public final Cls_214 id_6149 = new Cls_214(this, "First Person Self").id_0305(true);
    public final Cls_214 id_3932 = new Cls_214(this, "Through Walls").id_0305(false);
    public final Cls_366 id_10624 = new Cls_366(this, "Dash Size")
        .id_0154(0.25F)
        .id_0155(2.5F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    public final Cls_366 id_7777 = new Cls_366(this, "Bloom Size")
        .id_0154(0.25F)
        .id_0155(3.0F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    public final Cls_366 Cls_158 = new Cls_366(this, "Alpha")
        .id_0154(0.1F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    public final Cls_366 id_5744 = new Cls_366(this, "Spark Amount")
        .id_0154(0.25F)
        .id_0155(4.0F)
        .id_0156(0.25F)
        .id_0157(1.0F);
    public final Cls_366 id_11230 = new Cls_366(this, "Dot Size")
        .id_0154(0.01F)
        .id_0155(0.12F)
        .id_0156(0.005F)
        .id_0157(0.035F);
    public final Cls_366 id_11277 = new Cls_366(this, "Segment Width")
        .id_0154(0.5F)
        .id_0155(4.0F)
        .id_0156(0.25F)
        .id_0157(1.0F);
    public final Cls_366 id_11278 = new Cls_366(this, "Spawn Multiplier")
        .id_0154(0.25F)
        .id_0155(3.0F)
        .id_0156(0.25F)
        .id_0157(1.0F);
    public final Cls_366 id_11279 = new Cls_366(this, "Min Speed")
        .id_0154(0.03F)
        .id_0155(0.22F)
        .id_0156(0.01F)
        .id_0157(0.08F);
    public final Cls_366 id_11069 = new Cls_366(this, "Max Cubics")
        .id_0154(60.0F)
        .id_0155(900.0F)
        .id_0156(20.0F)
        .id_0157(420.0F);
    public final List<Cls_383> id_0159 = new ArrayList<>();
    private final List<List<Cls_383>> id_11280 = new ArrayList<>();
    private final List<Cls_315> id_2034 = new ArrayList<>(900);
    private final List id_11281 = new ArrayList(900);
    private final Map<Integer, Object> id_8829 = new HashMap<>();
    private final Set id_7756 = new HashSet();
    public final Random id_0089 = new Random(1234567891L);
    private final Cls_383 id_11282 = new Cls_383(class_2960.method_60655("minecraft", "vegaline/modules/dashtrail/dashbloomsample.png"));
    private final Cls_255<Cls_832> id_11283 = this::id_10453;
    private final Cls_255<Cls_657> id_8549 = this::id_11284;
    private static final int id_6360 = 1750852176;
    private static final int id_1771 = -1495538739;

    public DashTrailModule() {
        id_11271 = this;
        this.id_11285();
    }

    @Override
    public void nt() {
        if (!id_7668()) {
            Cls_834.id_0022();
        }

        this.id_2034.clear();
        this.id_11281.clear();
        this.id_8829.clear();
        this.id_7756.clear();
    }

    @Override
    public void nc() {
        this.id_2034.clear();
        this.id_11281.clear();
        this.id_8829.clear();
        this.id_7756.clear();
    }

    private static int id_11021(Random var0, int var1) {
        return var0.nextInt(var1);
    }

    private int id_2931() {
        return (int)((550 + this.id_0089.nextInt(300)) * this.id_1177.id_0175());
    }

    private static double id_7066(double var0) {
        return Math.sqrt(var0);
    }

    private static boolean id_7668() {
        return Cls_834.id_0021();
    }

    private static int id_4557(int var0, int var1, int var2) {
        return class_3532.method_15340(var0, var1, var2);
    }

    private void id_7892(class_4587 var1, float var2) {
        if (!this.id_2034.isEmpty() && mc.field_1773 != null) {
            List var3 = this.id_11286();
            if (!var3.isEmpty()) {
                class_4184 var4 = mc.field_1773.method_19418();
                class_243 var5 = var4.method_19326();
                this.id_2535(false);
                if (this.id_11273.id_0179()) {
                    this.id_6784(var1, var4, var5, var3, var2);
                }

                if (this.id_4822.id_0179()) {
                    this.id_11287(var1, var5, var3, var2);
                }

                this.id_8565();
                this.id_2535(true);
                this.id_11288(var1, var4, var5, var3, var2);
                this.id_11289(var1, var4, var5, var3, var2);
                this.id_8565();
            }
        }
    }

    private void id_10453(Cls_832 var1) {
        this.id_11290();
    }

    private static String id_1434(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 995857844 ^ var2 ^ var5 * -1635150109 ^ id_6360, 26) ^ id_1771);
        }

        return new String(var4);
    }

    private static boolean id_10189(Cls_769 var0, String var1) {
        return var0.id_0177(var1);
    }

    private static String[] cc79aj83h(String var0) {
        return var0.split("\u0001\u0013", -1);
    }

    private void AnticheatDetectModule(class_287 var1, boolean var2) {
        class_9801 var3 = var1.method_60794();
        if (var2 && var3 != null) {
            class_286.method_43433(var3);
        }
    }

    private static String id_9105(Cls_743 var0) {
        return var0.getName();
    }

    private void Cls_198() {
        int var1 = 0;
        int var2 = 0;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var1 = Math.max(1, Math.round(this.id_11069.id_0175()));
        var2 = this.id_2034.size() - var1;
        if (var2 > 0) {
            this.id_2034.subList(0, var2).clear();
        }
    }

    public int id_5729() {
        String var1 = id_9105(id_11291(this.Cls_032));
        byte var2 = -1;
        switch (id_11292(var1)) {
            case -1656737386:
                if (var1.equals("Rainbow")) {
                    var2 = 2;
                }
                break;
            case 2021122027:
                if (var1.equals("Client")) {
                    var2 = 0;
                }
                break;
            case 2029746065:
                if (var1.equals("Custom")) {
                    var2 = 1;
                }
        }

        switch (var2) {
            case 0:
                return id_11293(id_1878(this.id_0089.nextInt(360)));
            case 1:
                return id_11294(this.id_3102.id_0337());
            case 2:
                return Color.getHSBColor(
                        (float)(System.currentTimeMillis() % (1000L)) / 1000.0F,
                        0.8F,
                        1.0F
                    )
                    .getRGB();
            default:
                return Cls_434(Color.getHSBColor(this.id_0089.nextInt(255) / 255.0F, 1.0F, 1.0F));
        }
    }

    private void id_2535(boolean var1) {
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(class_4535.SRC_ALPHA, var1 ? class_4534.ONE : class_4534.ONE_MINUS_SRC_ALPHA);
        RenderSystem.disableCull();
        if (this.id_3932.id_0179()) {
            RenderSystem.disableDepthTest();
        } else {
            RenderSystem.enableDepthTest();
        }

        RenderSystem.depthMask(false);
    }

    private void id_0595(class_1657 var1, class_243 var2, class_243 var3) {
        double var4 = var3.field_1352 - var2.field_1352;
        double var6 = var3.field_1351 - var2.field_1351;
        double var8 = var3.field_1350 - var2.field_1350;
        double var10 = id_7066(var4 * var4 + var6 * var6 + var8 * var8);
        double var12 = Math.sqrt(var4 * var4 + var8 * var8);
        double var14 = Math.max(0.001, this.id_11279.id_0175());
        if (!(var12 < var14)) {
            boolean var16 = this.id_4822.id_0179() || this.id_11273.id_0179();
            int var17 = class_3532.method_15340((int)(var10 / 0.08 * this.id_11278.id_0175()), 1, 16);

            for (int var18 = 0; var18 < var17; var18++) {
                id_5722 var19 = new id_5722(
                    this, var1, var2, var3, 0.04F, new id_11296(this), (float)var18 / var17, id_8889(this)
                );
                this.id_2034.add(new Cls_315(this, var19, var16));
            }

            this.Cls_198();
        }
    }

    private static int id_8889(DashTrailModule var0) {
        return var0.id_2931();
    }

    private static String id_10063(String var0, int var1, int var2, int var3) {
        return id_1434(var0, var1, var2, var3);
    }

    private float id_11271(float var1) {
        var1 = class_3532.method_15363(var1, 0.0F, 1.0F);
        return var1 < 0.5F ? 2.0F * var1 * var1 : 1.0F - (float)Math.pow(-2.0F * var1 + 2.0F, 2.0) / 2.0F;
    }

    private void id_11284(Cls_657 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_7892(var1.id_0335(), var1.id_0333());
    }

    private void id_11285() {
        this.id_0159.clear();
        this.id_11280.clear();

        for (int var1 = 1; var1 <= (21); var1++) {
            this.id_0159.add(new Cls_383(class_2960.method_60655("minecraft", "vegaline/modules/dashtrail/dashcubics/dashcubic" + var1 + ".png")));
        }

        for (int var6 = 1; var6 <= id_0068.length; var6++) {
            ArrayList var2 = new ArrayList();

            for (int var3 = 1; var3 <= id_0068[var6 - 1]; var3++) {
                var2.add(new Cls_383(id_11297("minecraft", "vegaline/modules/dashtrail/dashcubics/group_dashs/group" + var6 + "/dashcubic" + var3 + ".png")));
            }

            this.id_11280.add(var2);
        }
    }

    private void id_11290() {
        if (mc.field_1687 != null && mc.field_1724 != null) {
            if (!this.id_11298()) {
                this.id_2034.clear();
                this.id_11281.clear();
                this.id_8829.clear();
                this.id_7756.clear();
            } else {
                this.id_7756.clear();

                for (class_1657 var2 : mc.field_1687.method_18456()) {
                    if (this.id_11299(var2)) {
                        int var3 = var2.method_5628();
                        class_243 var4 = var2.method_19538();
                        class_243 var5 = (class_243)this.id_8829.get(var3);
                        if (var5 == null) {
                            var5 = new class_243(var2.field_6014, var2.field_6036, var2.field_5969);
                        }

                        this.id_0595(var2, var5, var4);
                        this.id_8829.put(var3, var4);
                        this.id_7756.add(var3);
                    }
                }

                this.id_8829.keySet().removeIf(this::id_11300);
                this.id_11301();
            }
        } else {
            this.id_2034.clear();
            this.id_11281.clear();
            this.id_8829.clear();
            this.id_7756.clear();
        }
    }

    private boolean id_11300(Integer var1) {
        return !this.id_7756.contains(var1);
    }

    private void id_11301() {
        for (Cls_315 var2 : this.id_2034) {
            if (var2.id_5731() >= 1.0F) {
                var2.id_3959 = 0.0F;
            }

            var2.id_5738();
        }

        this.id_2034.removeIf(DashTrailModule::id_11302);
        List var5 = this.id_11286();
        int var6 = this.id_11272.id_0179() ? var5.size() : -1;

        for (int var3 = 0; var3 < var5.size(); var3++) {
            Cls_315 var4 = var3 + 1 < var6 ? (Cls_315)var5.get(var3 + 1) : null;
            ((Cls_315)var5.get(var3)).id_5739(var4);
        }

        this.Cls_198();
    }

    private static boolean id_11302(Cls_315 var0) {
        return var0.id_5731() >= 1.0F && var0.id_3959 == 0.0F && var0.id_5726 < 0.02F;
    }

    private boolean Cls_281(class_287 var1, class_4587 var2, class_4184 var3, class_243 var4, Cls_315 var5, Cls_383 var6, float var7) {
        float var8 = var5.id_5726 * this.Cls_158.id_0175();
        if (var8 <= 0.01F) {
            return false;
        }

        float var9 = 0.033F * var8 * this.id_10624.id_0175();
        float var10 = var6.id_6670() * var9;
        float var11 = var6.id_4432() * var9;
        int var12 = this.id_11303(this.Cls_244(this.id_11304(var5.id_5723, -1, 0.4F), 0.55F + 0.45F * var8), var8);
        var2.method_22903();
        class_243 var13 = var5.id_5733(var7).method_1020(var4);
        var2.method_22904(var13.field_1352, var13.field_1351, var13.field_1350);
        var2.method_22907(class_7833.field_40716.rotationDegrees(-var5.id_3378));
        var2.method_22907(class_7833.field_40714.rotationDegrees(var5.id_1691));
        var2.method_22905(-0.1F, -0.1F, 0.1F);
        Matrix4f var14 = var2.method_23760().method_23761();
        this.id_11305(var1, var14, -var10 / 2.0F, -var11 / 2.0F, var10 / 2.0F, var11 / 2.0F, var12);
        var2.method_22909();
        return true;
    }

    private Vector3f id_8342(class_243 var1, class_243 var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            float var3 = (float)(var2.field_1352 - var1.field_1352);
            float var4 = (float)(var2.field_1351 - var1.field_1351);
            float var5 = (float)(var2.field_1350 - var1.field_1350);
            float var6 = class_3532.method_15355(var3 * var3 + var4 * var4 + var5 * var5);
            return var6 <= 1.0E-4F ? new Vector3f(0.0F, 1.0F, 0.0F) : new Vector3f(var3 / var6, var4 / var6, var5 / var6);
        }
    }

    private void id_11287(class_4587 var1, class_243 var2, List<Cls_315> var3, float var4) {
        RenderSystem.setShader(class_10142.field_53864);
        RenderSystem.lineWidth(this.id_11277.id_0175());
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        class_287 var5 = class_289.method_1348().method_60827(class_5596.field_27377, class_290.field_29337);
        boolean var6 = false;

        for (Cls_315 var8 : var3) {
            class_243 var9 = var8.id_5733(var4);

            for (id_5363 var11 : var8.id_4210) {
                class_243 var12 = var11.id_3146(var4);
                float var13 = this.id_11271((float)(var11.id_8788() * var8.id_5726)) * this.Cls_158.id_0175();
                int var14 = this.id_11303(this.id_11304(var8.id_5723, -1, 1.0F - var13), var13 / 3.0F);
                this.id_6230(var1, var5, var9.method_1019(var12).method_1020(var2), var9.method_1020(var12).method_1020(var2), var14);
                var6 = true;
            }
        }

        this.AnticheatDetectModule(var5, var6);
        RenderSystem.lineWidth(1.0F);
    }

    private int id_11303(int var1, float var2) {
        int var3 = id_3859(
            Math.round(class_3532.method_15363(var2, 0.0F, 1.0F) * 255.0F),
            0,
            255
        );
        return var3 << 24 | var1 & 16777215;
    }

    private void id_11305(class_287 var1, Matrix4f var2, float var3, float var4, float var5, float var6, int var7) {
        int var8 = var7 >> 16 & 0xFF;
        int var9 = var7 >> 8 & 0xFF;
        int var10 = var7 & 0xFF;
        int var11 = var7 >> 24 & 0xFF;
        var1.method_22918(var2, var3, var4, 0.0F).method_22913(0.0F, 0.0F).method_1336(var8, var9, var10, var11);
        var1.method_22918(var2, var3, var6, 0.0F).method_22913(0.0F, 1.0F).method_1336(var8, var9, var10, var11);
        var1.method_22918(var2, var5, var6, 0.0F).method_22913(1.0F, 1.0F).method_1336(var8, var9, var10, var11);
        var1.method_22918(var2, var5, var4, 0.0F).method_22913(1.0F, 0.0F).method_1336(var8, var9, var10, var11);
    }

    private void id_11289(class_4587 var1, class_4184 var2, class_243 var3, List<Cls_315> var4, float var5) {
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, this.id_11282.id_5624());
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        class_287 var6 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
        boolean var7 = false;

        for (Cls_315 var9 : var4) {
            var7 |= this.ChestStealerModule(var6, var1, var2, var3, var9, var5);
        }

        this.AnticheatDetectModule(var6, var7);
    }

    private void id_11306(class_287 var1, class_4587 var2, class_243 var3, class_4184 var4, float var5, int var6) {
        var2.method_22903();
        var2.method_22904(var3.field_1352, var3.field_1351, var3.field_1350);
        var2.method_22907(class_7833.field_40716.rotationDegrees(180.0F - var4.method_19330()));
        var2.method_22907(class_7833.field_40714.rotationDegrees(-var4.method_19329()));
        Matrix4f var7 = var2.method_23760().method_23761();
        int var8 = var6 >> 16 & 0xFF;
        int var9 = var6 >> 8 & 0xFF;
        int var10 = var6 & 0xFF;
        int var11 = var6 >> 24 & 0xFF;
        var1.method_22918(var7, -var5, -var5, 0.0F).method_22913(0.0F, 0.0F).method_1336(var8, var9, var10, var11);
        var1.method_22918(var7, -var5, var5, 0.0F).method_22913(0.0F, 1.0F).method_1336(var8, var9, var10, var11);
        var1.method_22918(var7, var5, var5, 0.0F).method_22913(1.0F, 1.0F).method_1336(var8, var9, var10, var11);
        var1.method_22918(var7, var5, -var5, 0.0F).method_22913(1.0F, 0.0F).method_1336(var8, var9, var10, var11);
        var2.method_22909();
    }

    private void id_11288(class_4587 var1, class_4184 var2, class_243 var3, List<Cls_315> var4, float var5) {
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        class_2960 var6 = null;
        class_287 var7 = null;
        boolean var8 = false;

        for (Cls_315 var10 : var4) {
            Cls_383 var11 = var10.id_3269.id_4066.id_11307();
            if (var11 != null) {
                if (!var11.id_5624().equals(var6)) {
                    if (var8 && var7 != null) {
                        this.AnticheatDetectModule(var7, var8);
                    }

                    var6 = var11.id_5624();
                    RenderSystem.setShaderTexture(0, var6);
                    var7 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
                    var8 = false;
                }

                var8 |= this.Cls_281(var7, var1, var2, var3, var10, var11, var5);
            }
        }

        if (var7 != null) {
            this.AnticheatDetectModule(var7, var8);
        }
    }

    private List id_11286() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_11281.clear();

        for (Cls_315 var2 : this.id_2034) {
            if (var2 != null && var2.id_5726 > 0.05F) {
                this.id_11281.add(var2);
            }
        }

        return this.id_11281;
    }

    private boolean ChestStealerModule(class_287 var1, class_4587 var2, class_4184 var3, class_243 var4, Cls_315 var5, float var6) {
        Cls_383 var7 = var5.id_3269.id_4066.id_11307();
        if (var7 == null) {
            return false;
        }

        float var8 = var5.id_5726 * this.Cls_158.id_0175();
        if (var8 <= 0.01F) {
            return false;
        }

        float var9 = 0.033F * var8 * this.id_10624.id_0175();
        float var10 = var7.id_6670() * var9;
        float var11 = var7.id_4432() * var9;
        float var12 = (float)Math.sqrt(var10 * var10 + var11 * var11) * this.id_7777.id_0175();
        float var13 = class_3532.method_15363(1.0F - var5.id_5731(), 0.0F, 1.0F);
        int var14 = this.id_11304(var5.id_5723, -1, 0.15F);
        var2.method_22903();
        class_243 var15 = var5.id_5733(var6).method_1020(var4);
        var2.method_22904(var15.field_1352, var15.field_1351, var15.field_1350);
        var2.method_22907(class_7833.field_40716.rotationDegrees(-var3.method_19330()));
        var2.method_22907(class_7833.field_40714.rotationDegrees(var3.method_19329()));
        var2.method_22905(-0.1F, -0.1F, 0.1F);
        Matrix4f var16 = var2.method_23760().method_23761();
        float var17 = var12 / 1.75F;
        this.id_11305(var1, var16, -var17, -var17, var17, var17, this.id_11303(var14, 0.21568628F * var8));
        if (this.id_11274.id_0179()) {
            float var18 = var8;
            float var19 = var12 * (1.0F + 6.0F * var13 * var18);
            int var20 = this.id_11303(this.Cls_244(var14, var18 / 4.0F), 0.3529412F * var18);
            this.id_11305(var1, var16, -var19 / 2.0F, -var19 / 2.0F, var19 / 2.0F, var19 / 2.0F, var20);
        }

        var2.method_22909();
        return true;
    }

    private void id_6784(class_4587 var1, class_4184 var2, class_243 var3, List<Cls_315> var4, float var5) {
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, this.id_11282.id_5624());
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        class_287 var6 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
        boolean var7 = false;

        for (Cls_315 var9 : var4) {
            class_243 var10 = var9.id_5733(var5);

            for (id_5363 var12 : var9.id_4210) {
                class_243 var13 = var12.id_3146(var5);
                float var14 = this.id_11271((float)(var12.id_8788() * var9.id_5726)) * this.Cls_158.id_0175();
                int var15 = this.id_11303(this.id_11304(var9.id_5723, -1, var14), var14 / 1.33333F);
                this.id_11306(var6, var1, var10.method_1019(var13).method_1020(var3), var2, this.id_11230.id_0175(), var15);
                this.id_11306(var6, var1, var10.method_1020(var13).method_1020(var3), var2, this.id_11230.id_0175(), var15);
                var7 = true;
            }
        }

        this.AnticheatDetectModule(var6, var7);
    }

    private int id_11304(int var1, int var2, float var3) {
        var3 = class_3532.method_15363(var3, 0.0F, 1.0F);
        float var4 = 1.0F - var3;
        int var5 = class_3532.method_15340(
            Math.round(
                (var1 >> (16) & (255)) * var4 + (var2 >> 16 & 255) * var3
            ),
            0,
            255
        );
        int var6 = id_11308(
            Math.round(
                (var1 >> id_1945(16777216, 11) & 255) * var4 + (var2 >> (8) & (255)) * var3
            ),
            0,
            255
        );
        int var7 = class_3532.method_15340(
            Math.round((var1 & 255) * var4 + (var2 & 255) * var3), 0, 255
        );
        int var8 = id_4557(
            Math.round(
                (var1 >> 24 & id_11309(-1073741761, 2)) * var4
                    + (var2 >> 24 & 255) * var3
            ),
            0,
            255
        );
        return var8 << (24) | var5 << (16) | var6 << 8 | var7;
    }

    private void id_6230(class_4587 var1, class_4588 var2, class_243 var3, class_243 var4, int var5) {
        class_4665 var6 = var1.method_23760();
        Matrix4f var7 = var6.method_23761();
        Vector3f var8 = this.id_8342(var3, var4);
        int var9 = var5 >> 16 & 0xFF;
        int var10 = var5 >> 8 & 0xFF;
        int var11 = var5 & 0xFF;
        int var12 = var5 >> 24 & 0xFF;
        var2.method_22918(var7, (float)var3.field_1352, (float)var3.field_1351, (float)var3.field_1350)
            .method_1336(var9, var10, var11, var12)
            .method_60831(var6, var8.x(), var8.y(), var8.z());
        var2.method_22918(var7, (float)var4.field_1352, (float)var4.field_1351, (float)var4.field_1350)
            .method_1336(var9, var10, var11, var12)
            .method_60831(var6, var8.x(), var8.y(), var8.z());
    }

    private int Cls_244(int var1, float var2) {
        var2 = id_11310(var2, 0.0F, 1.0F);
        int var3 = class_3532.method_15340(
            Math.round((var1 >> (16) & 255) * var2), 0, 255
        );
        int var4 = class_3532.method_15340(
            Math.round((var1 >> (8) & 255) * var2), 0, 255
        );
        int var5 = class_3532.method_15340(
            Math.round((var1 & 255) * var2), 0, 255
        );
        int var12 = var1 & (-16777216) | var3 << 16 | var4 << 8 | var5;
        if (Cls_834.id_0661() == 0) {
            var12 ^= 47640;
        }

        return var12;
    }

    private void id_8565() {
        RenderSystem.depthMask(true);
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        RenderSystem.lineWidth(1.0F);
    }

    private boolean id_11299(class_1657 var1) {
        if (var1 == null || !var1.method_5805() || var1.method_5767()) {
            return false;
        } else if (var1 == mc.field_1724) {
            return this.Cls_500.id_0179() && (id_11311(this.id_6149) || mc.field_1690.method_31044() != class_5498.field_26664);
        } else if (mc.field_1724 != null && !(id_0263(mc.field_1724, var1) > id_5236(this.id_3954))) {
            boolean var2 = id_10189(id_11312().getFriendManager(), var1.method_5477().getString());
            return var2 && id_11313(this.id_8287) || !var2 && this.id_9159.id_0179();
        } else {
            return false;
        }
    }

    private boolean id_11298() {
        return id_11314(this.Cls_500) || this.id_9159.id_0179() || id_11315(this.id_8287);
    }

    private Cls_383 id_6021() {
        Cls_383 var1 = null;

        if (this.id_0159.isEmpty()) {
            var1 = null;
        } else {
            var1 = (Cls_383)this.id_0159.get(id_11021(this.id_0089, this.id_0159.size()));
        }

        return var1;
    }

    private List id_6919() {
        List var1 = null;

        if (this.id_11280.isEmpty()) {
            var1 = List.of();
        } else {
            var1 = (List)this.id_11280.get(id_8721(this.id_0089, this.id_11280.size()));
        }

        return var1;
    }

    private boolean id_2636() {
        String var1 = this.id_9002.id_0343().getName();
        byte var2 = -1;
        switch (var1.hashCode()) {
            case -1808614770:
                if (var1.equals("Static")) {
                    var2 = 1;
                }
                break;
            case -730559037:
                if (id_4528(var1, "Animated")) {
                    var2 = 0;
                }
        }

        switch (var2) {
            case 0:
                return true;
            case 1:
                return false;
            default:
                return this.id_0089.nextInt(100) > 40;
        }
    }

    private static float id_5236(Cls_366 var0) {
        return var0.id_0175();
    }

    public static DashTrailModule id_11316() {
        return id_11271;
    }

    private static int id_11294(Cls_349 var0) {
        return var0.Cls_623();
    }

    private static boolean id_11313(Cls_214 var0) {
        return var0.id_0179();
    }

    private static int id_8721(Random var0, int var1) {
        return var0.nextInt(var1);
    }

    private static int id_11293(Color var0) {
        return var0.getRGB();
    }

    private static int id_11308(int var0, int var1, int var2) {
        return class_3532.method_15340(var0, var1, var2);
    }

    private double id_11317(double var1, double var3) {
        return var1 + this.id_0089.nextDouble() * (var3 - var1);
    }

    public float id_5751(float var1, float var2) {
        return Math.abs(class_3532.method_15393(var1 - var2));
    }

    private static boolean id_11311(Cls_214 var0) {
        return var0.id_0179();
    }

    private static int id_11292(String var0) {
        return var0.hashCode();
    }

    private static int Cls_434(Color var0) {
        return var0.getRGB();
    }

    private static boolean id_11314(Cls_214 var0) {
        return var0.id_0179();
    }

    private static int id_3859(int var0, int var1, int var2) {
        return class_3532.method_15340(var0, var1, var2);
    }

    private static Color id_1878(int var0) {
        return Cls_217.id_1860(var0);
    }

    private static int id_11309(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static boolean id_4528(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static class_2960 id_11297(String var0, String var1) {
        return class_2960.method_60655(var0, var1);
    }

    private static float id_0263(class_746 var0, class_1297 var1) {
        return var0.method_5739(var1);
    }

    private static Moondlc id_11312() {
        return Moondlc.getInstance();
    }

    private static Cls_743 id_11291(Cls_575 var0) {
        return var0.id_0343();
    }

    private static String Cls_327(String var0, int var1, int var2, int var3) {
        return id_1434(var0, var1, var2, var3);
    }

    private static float id_11310(float var0, float var1, float var2) {
        return class_3532.method_15363(var0, var1, var2);
    }

    private static int id_1945(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static boolean id_11315(Cls_214 var0) {
        return var0.id_0179();
    }

    public float id_5749(double var1, double var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        float var5 = (float)Math.toDegrees(Math.atan2(var3, var1) - 90.0);
        return var5 < 0.0F ? var5 + 360.0F : var5;
    }

    private static String[] id_8343(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
