package us.m0vy.moondlc.m0vyguard;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWDropCallback;
import org.lwjgl.glfw.GLFWDropCallbackI;
import us.movy.moondlc.Moondlc;

public final class ConfigDropHandler implements ClientAccess {
    private static boolean id_0869;

    private ConfigDropHandler() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static void Cls_695() {
        if (!id_0869) {
            id_0869 = true;
            long handle = mc.getWindow().getHandle();
            GLFWDropCallbackI[] glfwDropCallbackIs = new GLFWDropCallbackI[1];
            GLFWDropCallbackI glfwDropCallbackI = (w, count, names) -> onFilesDropped(glfwDropCallbackIs, w, count, names);
            glfwDropCallbackIs[0] = GLFW.glfwSetDropCallback(handle, glfwDropCallbackI);
        }
    }

    private static void onFilesDropped(GLFWDropCallbackI[] glfwDropCallbackIs, long w, int count, long names) {
        if (glfwDropCallbackIs[0] != null) {
            glfwDropCallbackIs[0].invoke(w, count, names);
        }

        for (int i = 0; i < count; i++) {
            String name = GLFWDropCallback.getName(names, i);
            importConfig(name);
        }
    }

    private static void importConfig(String name2) {
        try {
            File file = new File(name2);
            if (!file.isFile()) {
                return;
            }

            if (!file.getName().endsWith(".moon")) {
                return;
            }

            File file2 = new File(ClientPaths.ALTS_PATH);
            if (!file2.exists() && !file2.mkdirs()) {
                Moondlc.LOGGER.error("Failed to create directory {}", file2.getAbsolutePath());
                return;
            }

            File file3 = new File(file2, file.getName());
            Files.copy(file.toPath(), file3.toPath(), StandardCopyOption.REPLACE_EXISTING);
            String name = file.getName().substring(0, file.getName().lastIndexOf(46));
            ConfigManager.getInstance().load(name);
            ChatUtil.sendMessage(Text.of("Config " + name + " loaded"));
        } catch (Exception exception) {
            Moondlc.LOGGER.error("Failed to load dropped config {}", name2, exception);
        }
    }
}
