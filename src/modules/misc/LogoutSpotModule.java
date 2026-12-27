package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_10142;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_7828;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Logout Spot", category = ModuleCategory.id_2775, desc = "Displays a ghost where players logged out")
public class LogoutSpotModule extends ModuleBase {
    private final Cls_366 id_5006 = new Cls_366(this, "Duration")
        .id_0154(10.0F)
        .id_0155(300.0F)
        .id_0156(5.0F)
        .id_0157(90.0F);
    private final Cls_214 Cls_357 = new Cls_214(this, "Show Friends").id_0305(true);
    private final Cls_214 id_3331 = new Cls_214(this, "Through Walls").id_0305(true);
    private final Cls_208 PearlParticlesModule = new Cls_208(this, "Player Color")
        .id_0303(
            new Cls_349(
                255.0F,
                82.0F,
                82.0F,
                175.0F
            )
        );
    private final Cls_208 id_5007 = new Cls_208(this, "Friend Color")
        .id_0303(
            new Cls_349(
                84.0F,
                255.0F,
                126.0F,
                175.0F
            )
        );
    private final Map<UUID, Cls_051> id_4661 = new ConcurrentHashMap<>();
    private final Map id_2299 = new ConcurrentHashMap();
    private final Cls_255<Cls_261> id_5008 = this::id_3155;
    private final Cls_255<Cls_832> id_1628 = this::id_5009;
    private final Cls_255<Cls_657> Cls_687 = this::id_5010;
    private static final int id_5011 = 830811478;
    private static final int id_5012 = 297578839;

    @Override
    public void nc() {
        this.id_4661.clear();
        this.id_2299.clear();
    }

    private void id_5014(class_287 var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
        var1.method_22918(var2, var3, var4, var5).method_39415(var9);
        TotemParticleModule(var1, var2, var6, var7, var8).method_39415(var9);
    }

    private void id_1425(class_4587 var1, Cls_051 var2, float var3) {
        Color var4 = new Color((var2.id_1081 ? this.id_5007.id_0337() : this.PearlParticlesModule.id_0337()).Cls_623(), true);
        float var5 = 0.82F + (float)(Math.sin((System.currentTimeMillis() - var2.id_1082) / 180.0) * 0.18000000715255737);
        double var6 = var2.NoInteractModule * 0.5;
        double var8 = var2.id_1080;
        class_243 var10 = mc.field_1773.method_19418().method_19326();
        double var11 = var2.id_1079.field_1352 - var10.field_1352;
        double var13 = var2.id_1079.field_1351 - var10.field_1351;
        double var15 = var2.id_1079.field_1350 - var10.field_1350;
        class_238 var17 = new class_238(var11 - var6, var13, var15 - var6, var11 + var6, var13 + var8, var15 + var6).method_1014(0.004 + var5 * 0.004);
        Color var18 = this.id_5015(var4, Math.min(92, Math.round(var4.getAlpha() * 0.23F * var5)));
        Color var19 = this.id_5015(var4, Math.min(255, Math.round(var4.getAlpha() * 0.88F)));
        if (this.id_3331.id_0179()) {
            RenderSystem.disableDepthTest();
        }

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        this.id_5016(var1, var17, var18, var19);
        if (this.id_3331.id_0179()) {
            RenderSystem.enableDepthTest();
        }

        RenderSystem.disableBlend();
    }

    private void id_5016(class_4587 var1, class_238 var2, Color var3, Color var4) {
        Matrix4f var5 = var1.method_23760().method_23761();
        RenderSystem.setShader(class_10142.field_53876);
        class_287 var6 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
        float var7 = (float)var2.field_1323;
        float var8 = (float)var2.field_1322;
        float var9 = (float)var2.field_1321;
        float var10 = (float)var2.field_1320;
        float var11 = (float)var2.field_1325;
        float var12 = (float)var2.field_1324;
        var6.method_22918(var5, var7, var8, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var8, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var11, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var11, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var8, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var11, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var11, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var8, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var8, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var8, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var11, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var11, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var8, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var11, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var11, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var8, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var11, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var11, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var11, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var11, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var8, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var8, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var8, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var8, var12).method_39415(var3.getRGB());
        class_286.method_43433(var6.method_60800());
        RenderSystem.lineWidth(1.5F);
        class_287 var13 = class_289.method_1348().method_60827(class_5596.field_29344, class_290.field_1576);
        int var14 = var4.getRGB();
        this.id_5014(var13, var5, var7, var8, var9, var10, var8, var9, var14);
        this.id_5014(var13, var5, var10, var8, var9, var10, var8, var12, var14);
        this.id_5014(var13, var5, var10, var8, var12, var7, var8, var12, var14);
        this.id_5014(var13, var5, var7, var8, var12, var7, var8, var9, var14);
        this.id_5014(var13, var5, var7, var11, var9, var10, var11, var9, var14);
        this.id_5014(var13, var5, var10, var11, var9, var10, var11, var12, var14);
        this.id_5014(var13, var5, var10, var11, var12, var7, var11, var12, var14);
        this.id_5014(var13, var5, var7, var11, var12, var7, var11, var9, var14);
        this.id_5014(var13, var5, var7, var8, var9, var7, var11, var9, var14);
        this.id_5014(var13, var5, var10, var8, var9, var10, var11, var9, var14);
        this.id_5014(var13, var5, var10, var8, var12, var10, var11, var12, var14);
        this.id_5014(var13, var5, var7, var8, var12, var7, var11, var12, var14);
        class_286.method_43433(var13.method_60800());
    }

    private void id_5009(Cls_832 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.field_1687 == null) {
            this.id_4661.clear();
        } else {
            long var2 = (long)(this.id_5006.id_0175() * 1000.0F);
            Iterator var4 = this.id_4661.entrySet().iterator();

            while (var4.hasNext()) {
                Entry var5 = (Entry)var4.next();
                Cls_051 var6 = (Cls_051)var5.getValue();
                if (System.currentTimeMillis() - var6.id_1082 > var2 || mc.field_1687.method_18470((UUID)var5.getKey()) != null) {
                    var4.remove();
                }
            }

            for (class_1657 var10 : mc.field_1687.method_18456()) {
                if (var10 != mc.field_1724) {
                    this.id_2299.put(var10.method_5667(), this.id_5020(var10));
                }
            }
        }
    }

    private void id_3155(Cls_261 var1) {
        if (var1.id_1704() instanceof class_7828 var2 && mc.field_1687 != null && mc.field_1724 != null) {
            for (UUID var4 : var2.comp_1105()) {
                class_1657 var5 = mc.field_1687.method_18470(var4);
                Cls_661 var6 = var5 != null ? this.id_5020(var5) : (Cls_661)this.id_2299.get(var4);
                if (var6 != null && (mc.field_1724 == null || !var4.equals(mc.field_1724.method_5667())) && (!var6.id_5021 || this.Cls_357.id_0179())) {
                    this.id_4661.put(var4, new Cls_051(var4, var6.id_5022, var6.id_5023, var6.id_2073, var6.id_5024, var6.id_5021, System.currentTimeMillis()));
                }
            }
        }
    }

    private void id_5010(Cls_657 var1) {
        if (!this.id_4661.isEmpty()) {
            for (Cls_051 var3 : this.id_4661.values()) {
                this.id_1425(var1.id_0335(), var3, var1.id_0333());
            }
        }
    }

    private Color id_5015(Color var1, int var2) {
        if (!Cls_834.id_0021()) {
            id_5025();
        }

        return new Color(var1.getRed(), var1.getGreen(), var1.getBlue(), Math.max(0, Math.min(255, var2)));
    }

    private static class_2561 id_5026(class_1657 var0) {
        return var0.method_5477();
    }

    private static class_4588 TotemParticleModule(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        return var0.method_22918(var1, var2, var3, var4);
    }

    private static String[] hb65bulr0(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_1310(Cls_769 var0, String var1) {
        return var0.id_0177(var1);
    }

    private Cls_661 id_5020(class_1657 var1) {
        return new Cls_661(
            id_5027(var1),
            id_5026(var1).getString(),
            id_5028(var1),
            var1.method_17681(),
            var1.method_17682(),
            id_1310(Moondlc.getInstance().getFriendManager(), var1.method_5477().getString())
        );
    }

    private static void id_5025() {
        Cls_834.id_0022();
    }

    private static class_243 id_5028(class_1657 var0) {
        return var0.method_19538();
    }

    private static String id_5029(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -1169942132 ^ var2 ^ var5 * 1848261651 ^ id_5011, 18) ^ id_5012);
        }

        return new String(var4);
    }

    private static UUID id_5027(class_1657 var0) {
        return var0.method_5667();
    }
}
