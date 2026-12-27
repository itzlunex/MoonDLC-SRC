package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.util.TriState;
import net.minecraft.client.render.RenderLayer.MultiPhase;
import net.minecraft.client.render.RenderLayer.MultiPhaseParameters;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.render.RenderPhase.Texture;
import net.minecraft.client.render.RenderPhase.TextureBase;
import us.movy.moondlc.mixin.accessors.MultiPhaseAccessor;
import us.movy.moondlc.mixin.accessors.MultiPhaseParametersAccessor;
import us.movy.moondlc.mixin.accessors.TextureAccessor;

public class Cls_036 extends RenderLayer {
    private static final Map<Identifier, RenderLayer> id_0956 = new HashMap<>();
    private static final Map<Identifier, RenderLayer> id_0957 = new HashMap<>();
    private static final Map<Identifier, RenderLayer> id_0958 = new HashMap<>();
    private static final Map<String, RenderLayer> id_0959 = new HashMap<>();
    private static volatile int jv$lqik4wmo;

    private Cls_036() {
        super("dummy", VertexFormats.POSITION, DrawMode.QUADS, 0, false, false, Cls_036::deobf_lambda_new_0, Cls_036::deobf_lambda_new_1);
    }

    private static void deobf_lambda_new_0() {
    }

    private static void deobf_lambda_new_1() {
    }

    private static Object jv$osetd8hl982w(String var0, Object[] var1, int var2) {
        jv$lqik4wmo = jv$tzlkrjtbd3b2px(var1, var2) ^ var0.length();
        return (jv$lqik4wmo & 3) == 4 ? var0.substring(0, 0) : null;
    }

    private static Object jv$rybitzu7(String var0, Object[] var1, int var2) throws Throwable {
        String var3 = jv$c9exywdvl(var0, var2);
        if ((jv$tzlkrjtbd3b2px(var1, var2) ^ var3.length()) == 1572075153) {
            jv$osetd8hl982w(var3, var1, var2);
        }

        String[] var4 = var3.split("\u001d", -1);
        int var9 = Integer.parseInt(var4[0]);
        Class var5 = Class.forName(var4[1].replace('/', '.'));
        MethodType var6 = MethodType.fromMethodDescriptorString(var4[3], var5.getClassLoader());
        Lookup var7 = MethodHandles.lookup();
        MethodHandle var8;
        if (var9 == 0) {
            var8 = var7.findStatic(var5, var4[2], var6);
        } else {
            var8 = var7.findVirtual(var5, var4[2], var6);
        }

        return var8.invokeWithArguments(var1);
    }

    private static String jv$c9exywdvl(String var0, int var1) {
        char[] var2 = var0.toCharArray();

        for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = (char)(var2[var3] ^ (var1 * 131 ^ var3 * 17 ^ 1980542135) & 65535);
        }

        return new String(var2);
    }

    private static int jv$tzlkrjtbd3b2px(Object[] var0, int var1) {
        int var2 = var1 ^ -1799752735;

        for (int var3 = 0; var3 < var0.length; var3++) {
            Object var4 = var0[var3];
            if (var4 != null) {
                var2 = Integer.rotateLeft(var2 ^ System.identityHashCode(var4), 5) + var3 * 1315423911;
            }
        }

        return var2;
    }

    private static String[] rujev8drgiqsjw(String var0) {
        return var0.split("\u0001\u000f", -1);
    }

    private static RenderLayer deobf_lambda_getChamsThroughWalls_2(Identifier var0) {
        return RenderLayer.of(
            "chams_through_walls",
            VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL,
            DrawMode.QUADS,
            1536,
            true,
            true,
            MultiPhaseParameters.builder()
                .program(ENTITY_TRANSLUCENT_PROGRAM)
                .texture(new Texture(var0, TriState.FALSE, false))
                .transparency(TRANSLUCENT_TRANSPARENCY)
                .cull(ENABLE_CULLING)
                .lightmap(ENABLE_LIGHTMAP)
                .overlay(ENABLE_OVERLAY_COLOR)
                .depthTest(ALWAYS_DEPTH_TEST)
                .writeMaskState(COLOR_MASK)
                .build(true)
        );
    }

    private static void deobf_lambda_getCompositeTexturePhase_3(Identifier var0) {
        RenderSystem.setShaderTexture(0, var0);
        ChamsModule var1 = ChamsModule.id_0960();
        if (var1 != null) {
            var1.id_0961();
            if (var1.id_0962() != -1) {
                RenderSystem.setShaderTexture(1, var1.id_0962());
            }
        }
    }

    private static RenderLayer deobf_lambda_getReflectionLayer_6(Cls_733 var0, float var1, Identifier var2, boolean var3, String var4) {
        return RenderLayer.of(
            "chams_reflection",
            VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL,
            DrawMode.QUADS,
            1536,
            true,
            true,
            MultiPhaseParameters.builder()
                .program(new Cls_001(var0, var1))
                .texture(getCompositeTexturePhase(var2))
                .transparency(TRANSLUCENT_TRANSPARENCY)
                .cull(ENABLE_CULLING)
                .lightmap(ENABLE_LIGHTMAP)
                .overlay(ENABLE_OVERLAY_COLOR)
                .depthTest(var3 ? ALWAYS_DEPTH_TEST : LEQUAL_DEPTH_TEST)
                .writeMaskState(COLOR_MASK)
                .build(true)
        );
    }

    private static void deobf_lambda_getCompositeTexturePhase_4() {
        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.setShaderTexture(1, 0);
    }

    public static Identifier getTexture(RenderLayer var0) {
        if (var0 instanceof MultiPhase var1) {
            MultiPhaseParameters var2 = ((MultiPhaseAccessor)(Object)var1).getPhases();
            if (var2 != null && ((MultiPhaseParametersAccessor)(Object)var2).getTexture() instanceof Texture var4) {
                return ((TextureAccessor)var4).getId().orElse(null);
            }
        }

        return null;
    }

    public static TextureBase getCompositeTexturePhase(Identifier var0) {
        return new TextureBase(() -> deobf_lambda_getCompositeTexturePhase_3(var0), Cls_036::deobf_lambda_getCompositeTexturePhase_4);
    }

    private static RenderLayer deobf_lambda_getDepthOnlyLayer_5(boolean var0, Identifier var1) {
        return RenderLayer.of(
            var0 ? "chams_depth_only_through_walls" : "chams_depth_only_normal",
            VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL,
            DrawMode.QUADS,
            1536,
            true,
            true,
            MultiPhaseParameters.builder()
                .program(ENTITY_TRANSLUCENT_PROGRAM)
                .texture(new Texture(var1, TriState.FALSE, false))
                .transparency(TRANSLUCENT_TRANSPARENCY)
                .cull(ENABLE_CULLING)
                .lightmap(ENABLE_LIGHTMAP)
                .overlay(ENABLE_OVERLAY_COLOR)
                .depthTest(var0 ? ALWAYS_DEPTH_TEST : LEQUAL_DEPTH_TEST)
                .writeMaskState(DEPTH_MASK)
                .build(true)
        );
    }

    public static RenderLayer getReflectionLayer(Identifier var0, Cls_733 var1, boolean var2, float var3) {
        if (var0 == null) {
            return RenderLayer.getTranslucent();
        }

        String var4 = var0.toString() + "_" + var1.hashCode() + "_" + var2 + "_" + var3;
        return id_0959.computeIfAbsent(var4, k -> deobf_lambda_getReflectionLayer_6(var1, var3, var0, var2, k));
    }

    public static RenderLayer getDepthOnlyLayer(Identifier var0, boolean var1) {
        if (var0 == null) {
            return RenderLayer.getTranslucent();
        }

        Map<Identifier, RenderLayer> var2 = var1 ? id_0957 : id_0958;
        return var2.computeIfAbsent(var0, k -> deobf_lambda_getDepthOnlyLayer_5(var1, k));
    }

    public static RenderLayer getChamsNormal(Identifier var0) {
        Object[] var1 = new Object[]{var0};
        jv$tzlkrjtbd3b2px(var1, 1192560496);
        try {
            return (RenderLayer)jv$rybitzu7(
                "誴誈諈諒誴諾誏誚詢詸詍詍訩訿訞詔请诉诗讴讣设诃謺謮謜謣謢謽謝謒裤裀裪裴裤裕裉蠲蠎蠄衱蠠蠺蠜衖觧觲觚覠覵覕覑襧襦褌襟褡褿褜褋軖躨躒軲軥軝軞蹌蹿蹇蹇蹣踰踇踑迭迺还迚農辑这轤轼轀轁輰較轜轇貽販貒貧貭賓貑谱谯谓豗豳", var1, -743639919
            );
        } catch (Throwable var2) {
            throw new RuntimeException(var2);
        }
    }

    public static RenderLayer getChamsThroughWalls(Identifier var0) {
        return var0 == null ? RenderLayer.getTranslucent() : id_0956.computeIfAbsent(var0, Cls_036::deobf_lambda_getChamsThroughWalls_2);
    }
}
