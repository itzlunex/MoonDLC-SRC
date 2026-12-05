package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_310;
import org.lwjgl.glfw.GLFW;

public final class Cls_799 {
    private static final String id_11341 = " - You made the right choice";
    private static final long id_11342 = 95L;
    private static final long id_11343 = 45L;
    private static final long id_10899 = 1150L;
    private static final long id_11344 = 450L;
    private static int id_1385;
    private static boolean id_4037;
    private static long id_11345;
    private static String id_11346;
    private static final int k77b6wtrggtw4 = -1419907637;
    private static final int sf9jxh9p68i = -710143543;

    private Cls_799() {
    }



    public static void id_8327(class_310 var0) {
        if (var0 != null && var0.method_22683() != null) {
            long var1 = System.currentTimeMillis();
            if (var1 >= id_11345) {
                String var3 = id_11347();
                if (!var3.equals(id_11346)) {
                    GLFW.glfwSetWindowTitle(var0.method_22683().method_4490(), var3);
                    id_11346 = var3;
                }

                id_2680(var1);
            }
        }
    }

    public static String id_11347() {
        int var0 = Math.max(0, Math.min(" - You made the right choice".length(), id_1385));
        return id_6226() + " - You made the right choice".substring(0, var0);
    }

    private static String[] rlskutiyvut(String var0) {
        return var0.split("\u0004\u0012", -1);
    }

    public static String id_6226() {
        return "Moondlc 2.0";
    }

    private static void id_2680(long var0) {
        if (!id_4037) {
            if (id_1385 < " - You made the right choice".length()) {
                id_1385++;
                id_11345 = var0 + 95L;
            } else {
                id_4037 = true;
                id_11345 = var0 + 1150L;
            }
        } else if (id_1385 > 0) {
            id_1385--;
            id_11345 = var0 + 45L;
        } else {
            id_4037 = false;
            id_11345 = var0 + 450L;
        }
    }

    private static CallSite j3xu3l8uk3(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ k77b6wtrggtw4 ^ var1.hashCode() ^ var5 + sf9jxh9p68i + var8 * -339407377) + k77b6wtrggtw4)
                        ^ sf9jxh9p68i
                );
            }

            String[] var9 = rlskutiyvut(new String(var7));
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
