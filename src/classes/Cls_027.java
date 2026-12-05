package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1297;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class Cls_027 implements Cls_412 {
    private static Matrix4f Cls_261 = new Matrix4f();
    private static Matrix4f id_0463 = new Matrix4f();
    private static final int c7fgf6w7 = -106893569;
    private static final int ecjgnqg6rq4 = 169394062;

    private Cls_027() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }



    private static String[] if7q4p6ujn07h(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite o9bf1m4dbln(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ c7fgf6w7 ^ var1.hashCode()) + var5 + ecjgnqg6rq4 + var8 ^ c7fgf6w7, 12) + ecjgnqg6rq4
                );
            }

            String[] var9 = if7q4p6ujn07h(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public static class_243 id_0875(class_1297 var0, float var1) {
        return new class_243(
            class_3532.method_16436(var1, var0.field_6014, var0.method_23317()),
            class_3532.method_16436(var1, var0.field_6036, var0.method_23318()),
            class_3532.method_16436(var1, var0.field_5969, var0.method_23321())
        );
    }

    public static class_243 id_0876(class_243 var0, class_243 var1, float var2) {
        return new class_243(
            class_3532.method_16436(var2, var0.field_1352, var1.method_10216()),
            class_3532.method_16436(var2, var0.field_1351, var1.method_10214()),
            class_3532.method_16436(var2, var0.field_1350, var1.method_10215())
        );
    }

    public static void id_0877(Matrix4f var0, Matrix4f var1) {
        Cls_261 = new Matrix4f(var0);
        id_0463 = new Matrix4f(var1);
    }

    public static class_241 id_0878(class_243 var0) {
        if (var0 != null && Cls_261 != null && id_0463 != null && mc.field_1724 != null && mc.field_1773 != null) {
            class_4184 var1 = mc.field_1773.method_19418();
            class_243 var2 = var0.method_1020(var1.method_19326());
            Vector4f var3 = new Vector4f((float)var2.field_1352, (float)var2.field_1351, (float)var2.field_1350, 1.0F);
            var3.mul(Cls_261).mul(id_0463);
            if (var3.w <= 0.0F) {
                return null;
            }

            Vector4f var4 = var3.div(var3.w);
            float var5 = (var4.x + 1.0F) / 2.0F * mc.method_22683().method_4486();
            float var6 = (1.0F - var4.y) / 2.0F * mc.method_22683().method_4502();
            return Float.isFinite(var5) && Float.isFinite(var6) ? new class_241(var5, var6) : null;
        } else {
            return null;
        }
    }
}
