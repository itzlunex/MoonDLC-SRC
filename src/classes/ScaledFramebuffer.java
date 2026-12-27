package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.Framebuffer;

public class ScaledFramebuffer extends Framebuffer implements ClientAccess, WindowAccess {
    private boolean id_6108;
    private float id_10829 = 1.0F;
    private int textureWidth2 = -1;
    private int textureHeight2 = -1;

    public ScaledFramebuffer(boolean useDepth) {
        super(useDepth);
    }

    public ScaledFramebuffer(int width, int height, boolean useDepth) {
        super(useDepth);
        this.resize(width, height);
    }

    public void setup() {
        this.setup(true);
    }

    public void setup(boolean var1) {
        this.resizeFramebuffer();
        if (var1) {
            this.clear();
        }

        this.beginWrite(false);
    }

    public void stop() {
        this.endWrite();
        mc.getFramebuffer().beginWrite(true);
    }

    public void setTexFilter(int var1) {
        super.setTexFilter(this.id_6108 ? 9729 : var1);
    }

    private boolean needsNewFramebuffer() {
        return this.textureWidth != this.targetWidth() || this.textureHeight != this.targetHeight();
    }

    public ScaledFramebuffer setLinear() {
        this.id_6108 = true;
        RenderSystem.recordRenderCall(this::lambdaSetLinear0);
        return this;
    }

    private int targetHeight() {
        int var1 = this.textureHeight2 > 0 ? this.textureHeight2 : WINDOW.getScaledHeight();
        return Math.max((int)Math.floor(var1 * this.id_10829), 1);
    }

    private void lambdaSetLinear0() {
        if (this.getColorAttachment() > 0) {
            this.setTexFilter(9729);
        }
    }

    public ScaledFramebuffer setDownscale(float var1) {
        this.id_10829 = Math.max(0.1F, Math.min(1.0F, var1));
        return this;
    }

    private int targetWidth() {
        int var1 = this.textureWidth2 > 0 ? this.textureWidth2 : WINDOW.getScaledWidth();
        return Math.max((int)Math.floor(var1 * this.id_10829), 1);
    }

    private void resizeFramebuffer() {
        if (this.needsNewFramebuffer()) {
            int targetWidth = this.targetWidth();
            int targetHeight = this.targetHeight();
            this.initFbo(targetWidth, targetHeight);
        }
    }

    public ScaledFramebuffer setFixedSize(int textureWidth, int textureHeight) {
        this.textureWidth2 = Math.max(textureWidth, 1);
        this.textureHeight2 = Math.max(textureHeight, 1);
        return this;
    }
}
