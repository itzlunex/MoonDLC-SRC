package us.m0vy.moondlc.m0vyguard;

import java.io.File;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import net.minecraft.class_2561;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWDropCallback;
import org.lwjgl.glfw.GLFWDropCallbackI;
import us.movy.moondlc.Moondlc;

public final class Cls_026 implements Cls_412 {
    private static boolean id_0869;
    private static final int usk01nfbs = 221182236;
    private static final int s9nvz6t0szdkp = 418817471;

    private Cls_026() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }



    public static void Cls_695() {
        if (!id_0869) {
            id_0869 = true;
            long var0 = mc.method_22683().method_4490();
            GLFWDropCallbackI[] var2 = new GLFWDropCallbackI[1];
            GLFWDropCallbackI var3 = (w, count, names) -> id_0870(var2, w, count, names);
            var2[0] = GLFW.glfwSetDropCallback(var0, var3);
        }
    }

    private static void id_0870(GLFWDropCallbackI[] var0, long var1, int var3, long var4) {
        if (var0[0] != null) {
            var0[0].invoke(var1, var3, var4);
        }

        for (int var6 = 0; var6 < var3; var6++) {
            String var7 = GLFWDropCallback.getName(var4, var6);
            id_0871(var7);
        }
    }

    private static String[] w3idrqdbiq(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite gplo53vlh(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ usk01nfbs ^ var1.hashCode() ^ var5 + s9nvz6t0szdkp ^ var8 * 1883300501 ^ usk01nfbs, 8)
                        ^ s9nvz6t0szdkp
                );
            }

            String[] var9 = w3idrqdbiq(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static void id_0871(String var0) {
        try {
            File var1 = new File(var0);
            if (!var1.isFile()) {
                return;
            }

            if (!var1.getName().endsWith(".moon")) {
                return;
            }

            File var2 = new File(Cls_096.id_0220);
            if (!var2.exists() && !var2.mkdirs()) {
                Moondlc.id_0872.error("Failed to create directory {}", var2.getAbsolutePath());
                return;
            }

            File var3 = new File(var2, var1.getName());
            Files.copy(var1.toPath(), var3.toPath(), StandardCopyOption.REPLACE_EXISTING);
            String var4 = var1.getName().substring(0, var1.getName().lastIndexOf(46));
            Cls_067.id_0873().id_0874(var4);
            id_0847.id_0848(class_2561.method_30163("Config " + var4 + " loaded"));
        } catch (Exception var5) {
            Moondlc.id_0872.error("Failed to load dropped config {}", var0, var5);
        }
    }
}
