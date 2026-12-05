package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1921;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_9851;
import net.minecraft.class_1921.class_4687;
import net.minecraft.class_1921.class_4688;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_4668.class_4683;
import net.minecraft.class_4668.class_5939;
import us.movy.moondlc.mixin.accessors.MultiPhaseAccessor;
import us.movy.moondlc.mixin.accessors.MultiPhaseParametersAccessor;
import us.movy.moondlc.mixin.accessors.TextureAccessor;

public class Cls_036 extends class_1921 {
    private static final Map<class_2960, class_1921> id_0956 = new HashMap<>();
    private static final Map<class_2960, class_1921> id_0957 = new HashMap<>();
    private static final Map<class_2960, class_1921> id_0958 = new HashMap<>();
    private static final Map<String, class_1921> id_0959 = new HashMap<>();
    private static final int bx4tg1erp9v4 = 1856217714;
    private static final int cs50kzg44h = -1349474693;
    private static volatile int jv$lqik4wmo;

    private Cls_036() {
        super("dummy", class_290.field_1592, class_5596.field_27382, 0, false, false, Cls_036::deobf_lambda_new_0, Cls_036::deobf_lambda_new_1);
    }



    private static void deobf_lambda_new_0() {
    }

    private static void deobf_lambda_new_1() {
    }

    private static Object jv$osetd8hl982w(String var0, Object[] var1, int var2) {
        jv$lqik4wmo = jv$tzlkrjtbd3b2px(var1, var2) ^ var0.length();
        return (jv$lqik4wmo & 3) == 4 ? var0.substring(0, 0) : null;
    }

    private static CallSite g4qd527x9wlf(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ bx4tg1erp9v4 ^ var1.hashCode() ^ var5 + cs50kzg44h + var8 * -174391689) + bx4tg1erp9v4) ^ cs50kzg44h
                );
            }

            String[] var9 = rujev8drgiqsjw(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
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

    private static class_1921 deobf_lambda_getChamsThroughWalls_2(class_2960 var0) {
        return class_1921.method_24049(
            "chams_through_walls",
            class_290.field_1580,
            class_5596.field_27382,
            1536,
            true,
            true,
            class_4688.method_23598()
                .method_34578(field_29407)
                .method_34577(new class_4683(var0, class_9851.field_52395, false))
                .method_23615(field_21370)
                .method_23603(field_21344)
                .method_23608(field_21383)
                .method_23611(field_21385)
                .method_23604(field_21346)
                .method_23616(field_21350)
                .method_23617(true)
        );
    }

    private static void deobf_lambda_getCompositeTexturePhase_3(class_2960 var0) {
        RenderSystem.setShaderTexture(0, var0);
        ChamsModule var1 = ChamsModule.id_0960();
        if (var1 != null) {
            var1.id_0961();
            if (var1.id_0962() != -1) {
                RenderSystem.setShaderTexture(1, var1.id_0962());
            }
        }
    }

    private static class_1921 deobf_lambda_getReflectionLayer_6(Cls_733 var0, float var1, class_2960 var2, boolean var3, String var4) {
        return class_1921.method_24049(
            "chams_reflection",
            class_290.field_1580,
            class_5596.field_27382,
            1536,
            true,
            true,
            class_4688.method_23598()
                .method_34578(new Cls_001(var0, var1))
                .method_34577(getCompositeTexturePhase(var2))
                .method_23615(field_21370)
                .method_23603(field_21344)
                .method_23608(field_21383)
                .method_23611(field_21385)
                .method_23604(var3 ? field_21346 : field_21348)
                .method_23616(field_21350)
                .method_23617(true)
        );
    }

    private static void deobf_lambda_getCompositeTexturePhase_4() {
        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.setShaderTexture(1, 0);
    }

    public static class_2960 getTexture(class_1921 var0) {
        if (var0 instanceof class_4687 var1) {
            class_4688 var2 = ((MultiPhaseAccessor)(Object)var1).getPhases();
            if (var2 != null && ((MultiPhaseParametersAccessor)(Object)var2).getTexture() instanceof class_4683 var4) {
                return ((TextureAccessor)var4).getId().orElse(null);
            }
        }

        return null;
    }

    public static class_5939 getCompositeTexturePhase(class_2960 var0) {
        return new class_5939(() -> deobf_lambda_getCompositeTexturePhase_3(var0), Cls_036::deobf_lambda_getCompositeTexturePhase_4);
    }

    private static class_1921 deobf_lambda_getDepthOnlyLayer_5(boolean var0, class_2960 var1) {
        return class_1921.method_24049(
            var0 ? "chams_depth_only_through_walls" : "chams_depth_only_normal",
            class_290.field_1580,
            class_5596.field_27382,
            1536,
            true,
            true,
            class_4688.method_23598()
                .method_34578(field_29407)
                .method_34577(new class_4683(var1, class_9851.field_52395, false))
                .method_23615(field_21370)
                .method_23603(field_21344)
                .method_23608(field_21383)
                .method_23611(field_21385)
                .method_23604(var0 ? field_21346 : field_21348)
                .method_23616(field_21351)
                .method_23617(true)
        );
    }

    public static class_1921 getReflectionLayer(class_2960 var0, Cls_733 var1, boolean var2, float var3) {
        if (var0 == null) {
            return class_1921.method_23583();
        }

        String var4 = var0.toString() + "_" + var1.hashCode() + "_" + var2 + "_" + var3;
        return id_0959.computeIfAbsent(var4, k -> deobf_lambda_getReflectionLayer_6(var1, var3, var0, var2, k));
    }

    public static class_1921 getDepthOnlyLayer(class_2960 var0, boolean var1) {
        if (var0 == null) {
            return class_1921.method_23583();
        }

        Map<class_2960, class_1921> var2 = var1 ? id_0957 : id_0958;
        return var2.computeIfAbsent(var0, k -> deobf_lambda_getDepthOnlyLayer_5(var1, k));
    }

    public static class_1921 getChamsNormal(class_2960 var0) {
        Object[] var1 = new Object[]{var0};
        jv$tzlkrjtbd3b2px(var1, 1192560496);
        try {
            return (class_1921)jv$rybitzu7(
                "誴誈諈諒誴諾誏誚詢詸詍詍訩訿訞詔请诉诗讴讣设诃謺謮謜謣謢謽謝謒裤裀裪裴裤裕裉蠲蠎蠄衱蠠蠺蠜衖觧觲觚覠覵覕覑襧襦褌襟褡褿褜褋軖躨躒軲軥軝軞蹌蹿蹇蹇蹣踰踇踑迭迺还迚農辑这轤轼轀轁輰較轜轇貽販貒貧貭賓貑谱谯谓豗豳", var1, -743639919
            );
        } catch (Throwable var2) {
            throw new RuntimeException(var2);
        }
    }

    public static class_1921 getChamsThroughWalls(class_2960 var0) {
        return var0 == null ? class_1921.method_23583() : id_0956.computeIfAbsent(var0, Cls_036::deobf_lambda_getChamsThroughWalls_2);
    }
}
