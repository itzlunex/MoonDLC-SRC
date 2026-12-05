package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

public final class Cls_074 implements Cls_079 {
    private static final Deque Cls_543 = new ArrayDeque();
    private static final int b75frco6u49 = 731447132;
    private static final int p7bzzh69 = -408533111;

    private Cls_074() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }



    public static void id_0244(class_4587 var0, float var1, float var2, float var3, float var4) {
        Matrix4f var5 = var0.method_23760().method_23761();
        Cls_612 var6 = new Cls_612(var1, var2, var3, var4).id_1510(var5);
        id_1511(var6);
    }

    public static int id_1512() {
        return Cls_543.size();
    }

    @Deprecated
    public static void id_1513(float var0, float var1, float var2, float var3) {
        id_0976(var0, var1, var2, var3);
    }

    private static Cls_612 id_1514(Cls_612 var0, Cls_612 var1) {
        float var2 = Math.max(var0.id_1515(), var1.id_1515());
        float var3 = Math.max(var0.id_1516(), var1.id_1516());
        float var4 = Math.min(var0.id_1517(), var1.id_1517());
        float var5 = Math.min(var0.id_1518(), var1.id_1518());
        float var6 = Math.max(0.0F, var4 - var2);
        float var7 = Math.max(0.0F, var5 - var3);
        return new Cls_612(var2, var3, var6, var7);
    }

    private static void id_1511(Cls_612 var0) {
        if (!Cls_543.isEmpty()) {
            var0 = id_1514((Cls_612)Cls_543.peek(), var0);
        }

        Cls_543.push(var0);
        id_1519(var0);
    }

    public static void id_0258() {
        if (!Cls_543.isEmpty()) {
            Cls_543.pop();
        }

        if (!Cls_543.isEmpty()) {
            id_1519((Cls_612)Cls_543.peek());
        } else {
            GL11.glDisable(3089);
        }
    }

    @Deprecated
    public static void id_1520(float var0, float var1, float var2, float var3, class_4587 var4) {
        if (var4 != null) {
            id_0244(var4, var0, var1, var2, var3);
        } else {
            id_0976(var0, var1, var2, var3);
        }
    }

    public static void id_1521() {
        Cls_543.clear();
        GL11.glDisable(3089);
    }

    public static void id_0976(float var0, float var1, float var2, float var3) {
        Cls_612 var4 = new Cls_612(var0, var1, var2, var3);
        id_1511(var4);
    }

    public static void id_1522(Matrix4f var0, float var1, float var2, float var3, float var4) {
        Cls_612 var5 = new Cls_612(var1, var2, var3, var4);
        if (var0 != null) {
            var5 = var5.id_1510(var0);
        }

        id_1511(var5);
    }

    private static void id_1519(Cls_612 var0) {
        int var1 = Cls_182.method_4506();
        double var2 = Cls_182.method_4495();
        float var4 = var0.id_1523 * (float)var2;
        float var5 = var0.id_1524 * (float)var2;
        float var6 = (var0.id_1523 + var0.id_1525) * (float)var2;
        float var7 = (var0.id_1524 + var0.Cls_183) * (float)var2;
        int var8 = (int)Math.floor(var4);
        int var9 = (int)Math.floor(var1 - Math.ceil(var7) + 0.5);
        int var10 = (int)Math.max(0.0F, (int)Math.ceil(var6) - var8);
        int var11 = (int)Math.max(0.0F, (int)Math.ceil(var7) - (int)Math.floor(var5) - 1.0F);
        GL11.glEnable(3089);
        GL11.glScissor(var8, var9, var10, var11);
    }

    private static CallSite e55wyq0a1(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ b75frco6u49 ^ var1.hashCode() ^ var5 + p7bzzh69 ^ var8 * 1245811 ^ b75frco6u49, 4) ^ p7bzzh69
                );
            }

            String[] var9 = gfaqz7i2g(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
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

    public static boolean id_1526() {
        return !Cls_543.isEmpty();
    }

    @Deprecated
    public static void id_1527(float var0, float var1, float var2, float var3, Matrix4f var4) {
        id_1522(var4, var0, var1, var2, var3);
    }

    @Deprecated
    public static void id_1528() {
        id_0258();
    }

    private static String[] gfaqz7i2g(String var0) {
        return var0.split("\b\u0019", -1);
    }
}
