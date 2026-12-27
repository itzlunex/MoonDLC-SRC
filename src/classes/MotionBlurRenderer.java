package us.m0vy.moondlc.m0vyguard;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.client.gl.PostEffectPass;
import net.minecraft.client.gl.GlUniform;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.ObjectAllocator;
import net.minecraft.client.render.DefaultFramebufferSet;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import us.movy.moondlc.Moondlc;
import us.movy.moondlc.mixin.accessors.PostEffectProcessorAccessor;
import us.movy.moondlc.mixin.accessors.ShaderProgramAccessor;

public final class MotionBlurRenderer implements ClientAccess {
    private static MotionBlurRenderer INSTANCE = new MotionBlurRenderer();
    private static Identifier identifier;
    private static Set<String> newKeySet = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private final Matrix4f matrix = new Matrix4f();
    private final Matrix4f matrix2 = new Matrix4f();
    private final Vector3f vector3f = new Vector3f();
    private final Matrix4f matrix3 = new Matrix4f();
    private final Matrix4f matrix4 = new Matrix4f();
    private final Vector3f vector3f2 = new Vector3f();
    private PostEffectProcessor postEffect;
    private Map map = Map.of();
    private ObjectAllocator objectAllocator;
    private long lastTime;
    private long lastTime2 = -9223372036854775808L;
    private float Cls_586;
    private boolean id_4322;

    private MotionBlurRenderer() {
    }

    private void id_2100(String text, float var2) {
        GlUniform map = (GlUniform)this.map.get(text);
        if (map != null) {
            map.set(var2);
        }
    }

    private PostEffectProcessor computePostEffectProcessor(MinecraftClient client) {
        if (this.postEffect != null) {
            return this.postEffect;
        }

        try {
            PostEffectProcessor postEffect = client.getShaderLoader().loadPostEffect(identifier, DefaultFramebufferSet.MAIN_ONLY);
            if (postEffect == null) {
                this.logError("load", null);
                return null;
            } else {
                Map map = this.id_8656(postEffect);
                if (!map.keySet().containsAll(newKeySet)) {
                    Moondlc.LOGGER.error("Motion Blur post effect loaded without all required uniforms: {}", newKeySet);
                    return null;
                } else {
                    this.postEffect = postEffect;
                    this.map = Map.copyOf(map);
                    return this.postEffect;
                }
            }
        } catch (Exception exception) {
            this.logError("load", exception);
            return null;
        }
    }

    public void updateObjectAllocator(ObjectAllocator objectAllocator, Matrix4f matrix, Matrix4f matrix2, Camera camera, GameRenderer gameRenderer) {
        MotionBlurModule motionBlurModule = MotionBlurModule.getInstance();
        if (motionBlurModule != null && motionBlurModule.isEnabled()) {
            this.objectAllocator = objectAllocator;
            this.matrix3.set(matrix);
            this.matrix4.set(matrix2);
            storeCameraPosition(this.vector3f2, camera);
        } else {
            this.reset();
        }
    }

    private void id_8371() {
        long now = System.nanoTime();
        if (this.lastTime != 0L) {
            float var3 = (float)(now - this.lastTime) / 1.0E9F;
            this.Cls_586 = var3 > 0.0F && var3 < 1.0F ? 1.0F / var3 : 0.0F;
        }

        this.lastTime = now;
    }

    private void setUniform(String text, int maxSamples) {
        GlUniform map = (GlUniform)this.map.get(text);
        if (map != null) {
            map.set(maxSamples);
        }
    }

    private static void storeCameraPosition(Vector3f vector3f2, Camera camera) {
        if (camera != null && camera.getPos() != null) {
            vector3f2.set(
                (float)(camera.getPos().x % 30000.0),
                (float)(camera.getPos().y % 30000.0),
                (float)(camera.getPos().z % 30000.0)
            );
        } else {
            vector3f2.zero();
        }
    }

    private void id_7534(String text, float framebufferWidth, float framebufferHeight) {
        GlUniform map = (GlUniform)this.map.get(text);
        if (map != null) {
            map.set(framebufferWidth, framebufferHeight);
        }
    }

    private void ClickEffectModule(MotionBlurModule motionBlurModule) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null && client.world != null && client.player != null && this.objectAllocator != null) {
            if (client.options.getPerspective().isFirstPerson() || motionBlurModule.getRenderInF5().isEnabled()) {
                float strength = motionBlurModule.getStrength().getValue();
                if (!(strength <= 0.0F)) {
                    int framebufferWidth = client.getWindow().getFramebufferWidth();
                    int framebufferHeight = client.getWindow().getFramebufferHeight();
                    if (framebufferWidth > 0 && framebufferHeight > 0) {
                        PostEffectProcessor postEffectProcessor = this.computePostEffectProcessor(client);
                        if (postEffectProcessor != null) {
                            this.id_8371();
                            float var7 = this.id_8658(motionBlurModule, strength);
                            int maxSamples = Math.clamp((int)motionBlurModule.getMaxSamples().getValue(), 4, 96);
                            Matrix4f invert = new Matrix4f(this.matrix4).invert();
                            Matrix4f invert2 = new Matrix4f(this.matrix3).invert();
                            this.setUniform("mvInverse", invert2);
                            this.setUniform("projInverse", invert);
                            this.setUniform("prevModelView", this.matrix);
                            this.setUniform("prevProjection", this.matrix2);
                            this.id_7534("view_res", framebufferWidth, framebufferHeight);
                            this.setUniform("cameraPos", this.vector3f2.x, this.vector3f2.y, this.vector3f2.z);
                            this.setUniform("prevCameraPos", this.vector3f.x, this.vector3f.y, this.vector3f.z);
                            this.id_2100("BlendFactor", var7);
                            this.setUniform("motionBlurSamples", maxSamples);
                            this.setUniform("blurAlgorithm", motionBlurModule.id_5314());
                            this.setUniform("useDepth", motionBlurModule.getDepthBlur().isEnabled() ? 1 : 0);

                            try {
                                postEffectProcessor.render(client.getFramebuffer(), this.objectAllocator);
                            } catch (RuntimeException exception) {
                                this.unload();
                                this.logError("render", exception);
                            }
                        }
                    }
                }
            }
        }
    }

    public void unload() {
        this.postEffect = null;
        this.map = Map.of();
        this.reset();
    }

    public static MotionBlurRenderer getInstance() {
        return INSTANCE;
    }

    public void id_8661(ObjectAllocator objectAllocator, Matrix4f matrix, Matrix4f matrix2, Camera camera, GameRenderer gameRenderer) {
        MotionBlurModule motionBlurModule = MotionBlurModule.getInstance();
        if (motionBlurModule != null && motionBlurModule.isEnabled()) {
            this.objectAllocator = objectAllocator;
            if (!this.id_4322) {
                this.storePreviousFrame(matrix, matrix2, camera);
                this.id_4322 = true;
            } else {
                this.ClickEffectModule(motionBlurModule);
                this.storePreviousFrame(matrix, matrix2, camera);
            }
        } else {
            this.reset();
        }
    }

    private float id_8658(MotionBlurModule motionBlurModule, float strength) {
        if (!motionBlurModule.getRefreshRateScaling().isEnabled()) {
            return strength;
        }

        int var3 = Math.max(1, MotionBlurFrameInfo.id_8663());
        float var4 = Math.clamp(this.Cls_586 / var3, 1.0F, 1.5F);
        return strength * var4;
    }

    private void reset() {
        this.id_4322 = false;
        this.lastTime = 0L;
        this.Cls_586 = 0.0F;
    }

    private void setUniform(String text, float x, float y, float z) {
        GlUniform map = (GlUniform)this.map.get(text);
        if (map != null) {
            map.set(x, y, z);
        }
    }

    private Map id_8656(PostEffectProcessor postEffect) {
        HashMap map = new HashMap(newKeySet.size());

        for (PostEffectPass postEffectPass : ((PostEffectProcessorAccessor)postEffect).getPasses()) {
            ShaderProgram program = postEffectPass.getProgram();
            Map uniformsByName = ((ShaderProgramAccessor)program).getUniformsByName();

            for (String text : newKeySet) {
                GlUniform uniformsByName2 = (GlUniform)uniformsByName.get(text);
                if (uniformsByName2 != null) {
                    map.putIfAbsent(text, uniformsByName2);
                }
            }
        }

        return map;
    }

    private void logError(String text, Exception exception) {
        long now = System.nanoTime();
        if (now - this.lastTime2 >= 10000000000L) {
            this.lastTime2 = now;
            if (exception == null) {
                Moondlc.LOGGER.error("Motion Blur post effect could not {} because the shader pipeline returned no processor.", text);
            } else {
                Moondlc.LOGGER.error("Motion Blur post effect failed to {}. It will retry safely.", text, exception);
            }
        }
    }

    private void storePreviousFrame(Matrix4f matrix, Matrix4f matrix2, Camera camera) {
        this.matrix.set(matrix);
        this.matrix2.set(matrix2);
        storeCameraPosition(this.vector3f, camera);
    }

    private void setUniform(String text, Matrix4f invert2) {
        GlUniform map = (GlUniform)this.map.get(text);
        if (map != null) {
            map.set(invert2);
        }
    }
}
