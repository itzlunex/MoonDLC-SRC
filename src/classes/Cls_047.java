package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_742;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import org.joml.Vector3f;

public class Cls_047 implements Cls_412 {
    private static float id_1056;
    private static float id_1057;
    private static final int sef2f62 = 494419791;
    private static final int mmvbba5 = -1489380476;



    private static CallSite h690gqpl2r4s(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ sef2f62 ^ var1.hashCode()) + var5 + mmvbba5 + var8 ^ sef2f62, 21) + mmvbba5);
            }

            String[] var9 = hf5tr1pzge1(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] hf5tr1pzge1(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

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
        int var6 = -1468290479;
        var6 = Integer.rotateLeft(var6 * 1147695559, 9) ^ 1192932559;
        int var7 = var6 ^ -244643373;
        if ((var7 ^ var6) != -244643373) {
            int var10000 = (1494262658 ^ var6) + -1538501854;
        }

        return Cls_602.id_1059(var0, var2, var4);
    }

    public static void id_0648() {
        int var0 = -1569758321;
        var0 = Integer.rotateLeft(var0 * -1286635701, 15) ^ 1617546901;
        int var1 = var0 ^ -1233010964;
        if ((var1 ^ var0) != -1233010964) {
            int var10000 = (351198563 ^ var0) - 168965524;
        }

        Cls_602.id_1060();
    }

    public static void id_0657() {
        int var0 = 194136041;
        var0 = Integer.rotateLeft(var0 * 2078087637, 19) ^ -298110403;
        int var1 = var0 ^ -2083632510;
        if ((var1 ^ var0) != -2083632510) {
            int var10000 = (-2007233173 ^ var0) + 878704153;
        }

        Cls_602.id_1061();
    }

    private static boolean id_1062() {
        int var0 = 1387475219;
        var0 = Integer.rotateLeft(var0 * 1944988615, 3) ^ 1552143277;
        int var1 = var0 ^ 820009618;
        if ((var1 ^ var0) != 820009618) {
            int var10000 = (1649634177 ^ var0) - 841712865;
        }

        return Cls_834.id_0025();
    }

    public static Vector2f id_1063(class_243 var0) {
        try {
            int var1 = 158509973;
            var1 = Integer.rotateLeft(var1 * -1581200249, 20) ^ 464590569;
            var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 15);
            int var2 = var1 ^ -5682896;
            if ((var2 ^ var1) != -5682896) {
                int var10000 = (-153361755 ^ var1) + -1212109361;
            }

            if ((380 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (id_1062()) {
            throw null;
        } else {
            return id_0701(var0.method_10216(), id_1064(var0), var0.method_10215());
        }
    }

    private static double id_1064(class_243 var0) {
        int var1 = -1999944446;
        var1 = Integer.rotateLeft(var1 * 1985018685, 27) ^ 1003126908;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 5);
        int var2 = var1 ^ -1288833497;
        if ((var2 ^ var1) != -1288833497) {
            int var10000 = (1004974885 ^ var1) + -412522364;
        }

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
