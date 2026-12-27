package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import org.joml.Vector3f;

public class Cls_047 implements Cls_412 {
    private static float id_1056;
    private static float id_1057;

    public static Vector2f id_0701(double var0, double var2, double var4) {
        return Cls_602.id_1059(var0, var2, var4);
    }

    public static void id_0648() {
        Cls_602.id_1060();
    }

    public static void id_0657() {
        Cls_602.id_1061();
    }

    public static Vector2f id_1063(Vec3d var0) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return id_0701(var0.getX(), var0.getY(), var0.getZ());
        }
    }
}
