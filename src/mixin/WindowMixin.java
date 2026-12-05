package us.movy.moondlc.mixin;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1041;
import net.minecraft.class_3262;
import net.minecraft.class_8518;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWImage;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_1041.class)
public abstract class WindowMixin {
    @Shadow
    @Final
    private long field_5187;

    @ModifyVariable(method = "method_24286", at = @At("HEAD"), argsOnly = true)
    private String moondlc$onSetTitle(String title) {
        return "dc.gg/lunexsolutions | Cr@ckedByLunex";
    }

    @Inject(method = "method_4491", at = @At("HEAD"), cancellable = true)
    private void moondlc$onSetIcon(class_3262 resourcePack, class_8518 iconSet, CallbackInfo ci) {
        String[] paths = {
            "/assets/moondlc/textures/iconpack/logo_mark_256.png",
            "/assets/moondlc/textures/iconpack/logo_mark.png",
            "/assets/moondlc/icon.png"
        };

        List<ByteBuffer> loaded = new ArrayList<>();
        try (MemoryStack stack = MemoryStack.stackPush()) {
            IntBuffer w = stack.mallocInt(1);
            IntBuffer h = stack.mallocInt(1);
            IntBuffer c = stack.mallocInt(1);

            List<ByteBuffer> rawBuffers = new ArrayList<>();
            List<int[]> sizes = new ArrayList<>();

            for (String p : paths) {
                try (InputStream is = WindowMixin.class.getResourceAsStream(p)) {
                    if (is == null) continue;
                    byte[] bytes = is.readAllBytes();
                    ByteBuffer mem = MemoryUtil.memAlloc(bytes.length);
                    mem.put(bytes).flip();
                    rawBuffers.add(mem);
                    ByteBuffer img = STBImage.stbi_load_from_memory(mem, w, h, c, 4);
                    if (img != null) {
                        loaded.add(img);
                        sizes.add(new int[]{w.get(0), h.get(0)});
                    }
                } catch (Throwable ignored) {}
            }

            if (!loaded.isEmpty()) {
                GLFWImage.Buffer icons = GLFWImage.malloc(loaded.size(), stack);
                for (int i = 0; i < loaded.size(); i++) {
                    icons.position(i);
                    icons.width(sizes.get(i)[0]);
                    icons.height(sizes.get(i)[1]);
                    icons.pixels(loaded.get(i));
                }
                icons.position(0);
                GLFW.glfwSetWindowIcon(this.field_5187, icons);
                ci.cancel();
            }

            for (ByteBuffer img : loaded) {
                STBImage.stbi_image_free(img);
            }
            for (ByteBuffer raw : rawBuffers) {
                MemoryUtil.memFree(raw);
            }
        } catch (Throwable ignored) {}
    }
}
