package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_10142;
import net.minecraft.class_276;
import net.minecraft.class_284;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_5944;
import net.minecraft.class_6367;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;

public class Cls_817 implements Cls_595 {
    private static Cls_603 id_11563;
    private static Cls_603 id_7851;
    public static List<class_276> id_9759 = new java.util.concurrent.CopyOnWriteArrayList<>();
    private static boolean id_11564;
    private static int id_11565;
    private static final int oikxzl8d = 1286028486;
    private static final int z5jpjm6o4wm1x = 889573294;



    private static void id_3464(Cls_737 var0) {
        id_11566();
    }

    public static void id_2913() {
        if (!id_11564) {
            id_11566();
            id_11564 = true;
        }

        Cls_737.id_10732().id_2266(new Cls_775<Cls_737>(Cls_817::id_3464));
    }

    public static void id_11567(class_4587 var0) {
        if (HUDModule.id_4120() != 1.0F || HUDModule.id_1884()) {
            class_310 var1 = class_310.method_1551();
            if (var1 != null && var1.method_1522() != null) {
                if (!id_9759.isEmpty()) {
                    int var2 = HUDModule.Cls_777();
                    if (var2 != id_11565) {
                        id_11566();
                    }

                    int var3 = id_9759.size() - 1;
                    Matrix4f var4 = var0.method_23760().method_23761();
                    float var5 = HUDModule.id_4131();
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.disableCull();
                    RenderSystem.disableDepthTest();
                    RenderSystem.depthMask(false);
                    id_7290(var4, id_7851, var1.method_1522(), (class_276)id_9759.get(0), var5, 0, var3);

                    for (int var6 = 0; var6 < var3; var6++) {
                        id_7290(var4, id_7851, (class_276)id_9759.get(var6), (class_276)id_9759.get(var6 + 1), var5, var6 + 1, var3);
                    }

                    for (int var7 = var3; var7 > 0; var7--) {
                        id_7290(var4, id_11563, (class_276)id_9759.get(var7), (class_276)id_9759.get(var7 - 1), var5, var7, var3);
                    }

                    var1.method_1522().method_1235(true);
                    RenderSystem.setShader(class_10142.field_53880);
                    RenderSystem.setShaderTexture(0, 0);
                    RenderSystem.enableCull();
                    RenderSystem.disableBlend();
                    RenderSystem.enableDepthTest();
                    RenderSystem.depthMask(true);
                }
            }
        }
    }

    private static String[] h1cxmcvqjdf98(String var0) {
        return var0.split("\u0003\u001b", -1);
    }

    private static void id_11568(Matrix4f var0) {
        class_287 var1 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1592);
        var1.method_22912(-1.0F, -1.0F, 0.0F);
        var1.method_22912(-1.0F, 1.0F, 0.0F);
        var1.method_22912(1.0F, 1.0F, 0.0F);
        var1.method_22912(1.0F, -1.0F, 0.0F);
        class_286.method_43433(var1.method_60800());
    }

    private static void id_11566() {
        id_9759.forEach(class_276::method_1238);
        id_9759.clear();
        int var0 = HUDModule.Cls_777();

        for (int var1 = 0; var1 <= var0; var1++) {
            id_9759.add(id_11569(var1));
        }

        id_11565 = var0;
    }

    public static void id_11570() {
        id_11566();
    }

    private static void id_7290(Matrix4f var0, Cls_603 var1, class_276 var2, class_276 var3, float var4, int var5, int var6) {
        var3.method_1235(true);
        RenderSystem.setShaderTexture(0, var2.method_30277());
        class_5944 var7 = var1.id_2890();
        if (var7 != null) {
            float var8 = var2.field_1482 > 0 ? 0.5F / var2.field_1482 : 0.0F;
            float var9 = var2.field_1481 > 0 ? 0.5F / var2.field_1481 : 0.0F;
            class_284 var10 = var1.id_2891("uHalfTexelSize");
            if (var10 != null) {
                var10.method_1255(var8, var9);
            }

            float var11 = var6 > 0 ? var4 * var5 / var6 : 0.0F;
            class_284 var12 = var1.id_2891("uOffset");
            if (var12 != null) {
                var12.method_1251(var11);
            }

            id_11568(var0);
        }
    }

    private static class_6367 id_11569(int var0) {
        class_310 var1 = class_310.method_1551();
        int var2 = 854;
        int var3 = 480;
        if (var1 != null && var1.method_22683() != null) {
            var2 = var1.method_22683().method_4489();
            var3 = var1.method_22683().method_4506();
        }

        int var4 = 1 << var0 + 1;
        class_6367 var5 = new class_6367(Math.max(var2 / var4, 1), Math.max(var3 / var4, 1), false);
        var5.method_58226(9729);
        return var5;
    }

    private static CallSite caykafox9m(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ oikxzl8d ^ var1.hashCode()) + var5 + z5jpjm6o4wm1x + var8 ^ oikxzl8d, 7) + z5jpjm6o4wm1x
                );
            }

            String[] var9 = h1cxmcvqjdf98(new String(var7));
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
}
