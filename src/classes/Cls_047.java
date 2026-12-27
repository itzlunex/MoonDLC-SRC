package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_742;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import org.joml.Vector3f;

public class Cls_047 implements Cls_412 {
    private static float id_1056;
    private static float id_1057;

    private static Vector2f id_1058(Vector3f var0, double var1) {
        float var3 = mc.method_22683().method_4486() / 2.0F;
        float var4 = mc.method_22683().method_4502() / 2.0F;
        float var5 = var0.x;
        float var6 = var0.y;
        float var7 = var0.z;
        double var8 = var4 / (var7 * Math.tan(Math.toRadians(var1 / 2.0)));
        return var7 < 0.0F ? new Vector2f((float)(-var5 * var8 + var3), (float)(var4 - var6 * var8)) : new Vector2f(3.4028235E38F, 3.4028235E38F);
    }

    public static Vector2f id_0701(double var0, double var2, double var4) {
        return Cls_602.id_1059(var0, var2, var4);
    }

    public static void id_0648() {
        Cls_602.id_1060();
    }

    public static void id_0657() {
        Cls_602.id_1061();
    }

    private static boolean id_1062() {
        return Cls_834.id_0025();
    }

    public static Vector2f id_1063(class_243 var0) {
        if (id_1062()) {
            throw null;
        } else {
            return id_0701(var0.method_10216(), id_1064(var0), var0.method_10215());
        }
    }

    private static double id_1064(class_243 var0) {
        return var0.method_10214();
    }

    private static void id_1065(class_742 var0, Vector3f var1) {
        float var2 = mc.method_61966().method_60637(false);
        float var3 = var0.field_53039;
        float var4 = var0.field_53038;
        float var5 = var3 - var4;
        float var6 = -(var3 + var5 * var2);
        float var7 = class_3532.method_16439(var2, var0.field_7505, var0.field_7483);
        float var8 = class_3532.method_15374(var6 * 3.1415927F) * var7 * 0.5F;
        float var9 = -Math.abs(class_3532.method_15362(var6 * 3.1415927F) * var7);
        float var10 = class_3532.method_15374(var6 * 3.1415927F) * var7 * 3.0F;
        float var11 = Math.abs(class_3532.method_15362(var6 * 3.1415927F - 0.2F) * var7) * 5.0F;
        float var12 = var10 * 0.017453292F;
        float var13 = var11 * 0.017453292F;
        if (var12 != 0.0F) {
            Quaternionf var14 = new Quaternionf().setAngleAxis(var12, 0.0F, 0.0F, 1.0F).conjugate();
            var1.rotate(var14);
        }

        if (var13 != 0.0F) {
            Quaternionf var15 = new Quaternionf().setAngleAxis(var13, 1.0F, 0.0F, 0.0F).conjugate();
            var1.rotate(var15);
        }

        var1.add(var8, -var9, 0.0F);
    }
}
