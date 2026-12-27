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

public class ChamsRenderLayers extends RenderLayer {
    private static final Map<Identifier, RenderLayer> RENDER_LAYER_MAP = new HashMap<>();
    private static final Map<Identifier, RenderLayer> RENDER_LAYER_MAP2 = new HashMap<>();
    private static final Map<Identifier, RenderLayer> RENDER_LAYER_MAP3 = new HashMap<>();
    private static final Map<String, RenderLayer> RENDER_LAYER_MAP4 = new HashMap<>();
    private static volatile int jv$lqik4wmo;

    private ChamsRenderLayers() {
        super("dummy", VertexFormats.POSITION, DrawMode.QUADS, 0, false, false, ChamsRenderLayers::lambdaInit0, ChamsRenderLayers::lambdaInit1);
    }

    private static void lambdaInit0() {
    }

    private static void lambdaInit1() {
    }

    private static Object jv$osetd8hl982w(String text, Object[] objects, int var2) {
        jv$lqik4wmo = jv$tzlkrjtbd3b2px(objects, var2) ^ text.length();
        return (jv$lqik4wmo & 3) == 4 ? text.substring(0, 0) : null;
    }

    private static Object jv$rybitzu7(String text, Object[] objects, int var2) throws Throwable {
        String text2 = jv$c9exywdvl(text, var2);
        if ((jv$tzlkrjtbd3b2px(objects, var2) ^ text2.length()) == 1572075153) {
            jv$osetd8hl982w(text2, objects, var2);
        }

        String[] parts = text2.split("\u001d", -1);
        int var9 = Integer.parseInt(parts[0]);
        Class type = Class.forName(parts[1].replace('/', '.'));
        MethodType methodType = MethodType.fromMethodDescriptorString(parts[3], type.getClassLoader());
        Lookup lookup = MethodHandles.lookup();
        MethodHandle virtual;
        if (var9 == 0) {
            virtual = lookup.findStatic(type, parts[2], methodType);
        } else {
            virtual = lookup.findVirtual(type, parts[2], methodType);
        }

        return virtual.invokeWithArguments(objects);
    }

    private static String jv$c9exywdvl(String text, int var1) {
        char[] charArray = text.toCharArray();

        for (int i = 0; i < charArray.length; i++) {
            charArray[i] = (char)(charArray[i] ^ (var1 * 131 ^ i * 17 ^ 1980542135) & 65535);
        }

        return new String(charArray);
    }

    private static int jv$tzlkrjtbd3b2px(Object[] objects, int var1) {
        int var2 = var1 ^ -1799752735;

        for (int i = 0; i < objects.length; i++) {
            Object object = objects[i];
            if (object != null) {
                var2 = Integer.rotateLeft(var2 ^ System.identityHashCode(object), 5) + i * 1315423911;
            }
        }

        return var2;
    }

    private static RenderLayer lambdaGetChamsThroughWalls2(Identifier id) {
        return RenderLayer.of(
            "chams_through_walls",
            VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL,
            DrawMode.QUADS,
            1536,
            true,
            true,
            MultiPhaseParameters.builder()
                .program(ENTITY_TRANSLUCENT_PROGRAM)
                .texture(new Texture(id, TriState.FALSE, false))
                .transparency(TRANSLUCENT_TRANSPARENCY)
                .cull(ENABLE_CULLING)
                .lightmap(ENABLE_LIGHTMAP)
                .overlay(ENABLE_OVERLAY_COLOR)
                .depthTest(ALWAYS_DEPTH_TEST)
                .writeMaskState(COLOR_MASK)
                .build(true)
        );
    }

    private static void lambdaGetCompositeTexturePhase3(Identifier id) {
        RenderSystem.setShaderTexture(0, id);
        ChamsModule chamsModule = ChamsModule.getInstance();
        if (chamsModule != null) {
            chamsModule.id_0961();
            if (chamsModule.id_0962() != -1) {
                RenderSystem.setShaderTexture(1, chamsModule.id_0962());
            }
        }
    }

    private static RenderLayer lambdaGetReflectionLayer6(ShaderProgramHandle shaderProgramHandle, float var1, Identifier id, boolean var3, String k) {
        return RenderLayer.of(
            "chams_reflection",
            VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL,
            DrawMode.QUADS,
            1536,
            true,
            true,
            MultiPhaseParameters.builder()
                .program(new OutlineShaderPhase(shaderProgramHandle, var1))
                .texture(getCompositeTexturePhase(id))
                .transparency(TRANSLUCENT_TRANSPARENCY)
                .cull(ENABLE_CULLING)
                .lightmap(ENABLE_LIGHTMAP)
                .overlay(ENABLE_OVERLAY_COLOR)
                .depthTest(var3 ? ALWAYS_DEPTH_TEST : LEQUAL_DEPTH_TEST)
                .writeMaskState(COLOR_MASK)
                .build(true)
        );
    }

    private static void lambdaGetCompositeTexturePhase4() {
        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.setShaderTexture(1, 0);
    }

    public static Identifier getTexture(RenderLayer renderLayer) {
        if (renderLayer instanceof MultiPhase multiPhase) {
            MultiPhaseParameters phases = ((MultiPhaseAccessor)(Object)multiPhase).getPhases();
            if (phases != null && ((MultiPhaseParametersAccessor)(Object)phases).getTexture() instanceof Texture texture) {
                return ((TextureAccessor)texture).getId().orElse(null);
            }
        }

        return null;
    }

    public static TextureBase getCompositeTexturePhase(Identifier id) {
        return new TextureBase(() -> lambdaGetCompositeTexturePhase3(id), ChamsRenderLayers::lambdaGetCompositeTexturePhase4);
    }

    private static RenderLayer lambdaGetDepthOnlyLayer5(boolean var0, Identifier id) {
        return RenderLayer.of(
            var0 ? "chams_depth_only_through_walls" : "chams_depth_only_normal",
            VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL,
            DrawMode.QUADS,
            1536,
            true,
            true,
            MultiPhaseParameters.builder()
                .program(ENTITY_TRANSLUCENT_PROGRAM)
                .texture(new Texture(id, TriState.FALSE, false))
                .transparency(TRANSLUCENT_TRANSPARENCY)
                .cull(ENABLE_CULLING)
                .lightmap(ENABLE_LIGHTMAP)
                .overlay(ENABLE_OVERLAY_COLOR)
                .depthTest(var0 ? ALWAYS_DEPTH_TEST : LEQUAL_DEPTH_TEST)
                .writeMaskState(DEPTH_MASK)
                .build(true)
        );
    }

    public static RenderLayer getReflectionLayer(Identifier id, ShaderProgramHandle shaderProgramHandle, boolean var2, float var3) {
        if (id == null) {
            return RenderLayer.getTranslucent();
        }

        String text = id.toString() + "_" + shaderProgramHandle.hashCode() + "_" + var2 + "_" + var3;
        return RENDER_LAYER_MAP4.computeIfAbsent(text, k -> lambdaGetReflectionLayer6(shaderProgramHandle, var3, id, var2, k));
    }

    public static RenderLayer getDepthOnlyLayer(Identifier identifier, boolean var1) {
        if (identifier == null) {
            return RenderLayer.getTranslucent();
        }

        Map<Identifier, RenderLayer> renderLayerMap = var1 ? RENDER_LAYER_MAP2 : RENDER_LAYER_MAP3;
        return renderLayerMap.computeIfAbsent(identifier, k -> lambdaGetDepthOnlyLayer5(var1, k));
    }

    public static RenderLayer getChamsNormal(Identifier identifier) {
        Object[] objects = new Object[]{identifier};
        jv$tzlkrjtbd3b2px(objects, 1192560496);
        try {
            return (RenderLayer)jv$rybitzu7(
                "誴誈諈諒誴諾誏誚詢詸詍詍訩訿訞詔请诉诗讴讣设诃謺謮謜謣謢謽謝謒裤裀裪裴裤裕裉蠲蠎蠄衱蠠蠺蠜衖觧觲觚覠覵覕覑襧襦褌襟褡褿褜褋軖躨躒軲軥軝軞蹌蹿蹇蹇蹣踰踇踑迭迺还迚農辑这轤轼轀轁輰較轜轇貽販貒貧貭賓貑谱谯谓豗豳", objects, -743639919
            );
        } catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }

    public static RenderLayer getChamsThroughWalls(Identifier identifier) {
        return identifier == null ? RenderLayer.getTranslucent() : RENDER_LAYER_MAP.computeIfAbsent(identifier, ChamsRenderLayers::lambdaGetChamsThroughWalls2);
    }
}
