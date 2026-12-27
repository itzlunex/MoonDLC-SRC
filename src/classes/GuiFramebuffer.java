package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.Framebuffer;

public class GuiFramebuffer extends Framebuffer implements GuiWindowAccess {
    private boolean id_5240;

    public GuiFramebuffer(boolean useDepth) {
        super(useDepth);
    }

    public GuiFramebuffer(int width, int height, boolean useDepth) {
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
        super.setTexFilter(this.id_5240 ? 9729 : var1);
    }

    private boolean needsNewFramebuffer() {
        return this.textureWidth != WINDOW.getWidth() || this.textureHeight != WINDOW.getHeight();
    }

    public GuiFramebuffer setLinear() {
        this.id_5240 = true;
        RenderSystem.recordRenderCall(this::lambdaSetLinear0);
        return this;
    }

    private void lambdaSetLinear0() {
        this.setTexFilter(9729);
    }

    private void resizeFramebuffer() {
        if (this.needsNewFramebuffer()) {
            this.initFbo(Math.max(WINDOW.getWidth(), 1), Math.max(WINDOW.getHeight(), 1));
        }
    }
}
