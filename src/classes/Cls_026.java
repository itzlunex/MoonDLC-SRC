package us.m0vy.moondlc.m0vyguard;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import net.minecraft.class_2561;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWDropCallback;
import org.lwjgl.glfw.GLFWDropCallbackI;
import us.movy.moondlc.Moondlc;

public final class Cls_026 implements Cls_412 {
    private static boolean id_0869;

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
