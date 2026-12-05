package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.util.Stack;
import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class Cls_506 implements Cls_595 {
    private static Stack id_4469 = new Stack();



    public static void id_2733(class_4587 var0, float var1, float var2, float var3, float var4) {
        float var5 = (float)mc.method_22683().method_4495();
        int var6 = mc.method_22683().method_4506();
        Matrix4f var7 = var0.method_23760().method_23761();
        Vector4f var8 = new Vector4f(var1, var2, 0.0F, 1.0F);
        Vector4f var9 = new Vector4f(var1 + var3, var2 + var4, 0.0F, 1.0F);
        var7.transform(var8);
        var7.transform(var9);
        float var10 = Math.min(var8.x(), var9.x());
        float var11 = Math.min(var8.y(), var9.y());
        float var12 = Math.max(var8.x(), var9.x());
        float var13 = Math.max(var8.y(), var9.y());
        int var14 = Math.round(var10 * var5);
        int var15 = Math.round(var6 - var13 * var5);
        int var16 = Math.round((var12 - var10) * var5);
        int var17 = Math.round((var13 - var11) * var5);
        var0.method_22903();
        Cls_471 var18 = new Cls_471(var14, var15, var16, var17);
        if (!id_4469.isEmpty()) {
            Cls_471 var19 = (Cls_471)id_4469.peek();
            int var20 = Math.max(var19.id_8036, var18.id_8036);
            int var21 = Math.max(var19.id_8037, var18.id_8037);
            int var22 = Math.min(var19.id_8036 + var19.id_4634, var18.id_8036 + var18.id_4634);
            int var23 = Math.min(var19.id_8037 + var19.id_8038, var18.id_8037 + var18.id_8038);
            var18.id_8036 = var20;
            var18.id_8037 = var21;
            var18.id_4634 = Math.max(0, var22 - var20);
            var18.id_8038 = Math.max(0, var23 - var21);
        }

        id_4469.push(var18);
        RenderSystem.enableScissor(var18.id_8036, var18.id_8037, var18.id_4634, var18.id_8038);
    }

    public static void id_2735(class_4587 var0) {
        if (!id_4469.isEmpty()) {
            id_4469.pop();
        }

        if (id_4469.isEmpty()) {
            RenderSystem.disableScissor();
        } else {
            Cls_471 var1 = (Cls_471)id_4469.peek();
            RenderSystem.enableScissor(var1.id_8036, var1.id_8037, var1.id_4634, var1.id_8038);
        }

        var0.method_22909();
    }
}
