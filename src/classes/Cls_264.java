package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.Framebuffer;

public class Cls_264 extends Framebuffer implements Cls_172 {
    private boolean id_5240;

    public Cls_264(boolean var1) {
        super(var1);
    }

    public Cls_264(int var1, int var2, boolean var3) {
        super(var3);
        this.resize(var1, var2);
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
        return this.textureWidth != id_3124.getWidth() || this.textureHeight != id_3124.getHeight();
    }

    public Cls_264 setLinear() {
        this.id_5240 = true;
        RenderSystem.recordRenderCall(this::deobf_lambda_setLinear_0);
        return this;
    }

    private void deobf_lambda_setLinear_0() {
        this.setTexFilter(9729);
    }

    private void resizeFramebuffer() {
        if (this.needsNewFramebuffer()) {
            this.initFbo(Math.max(id_3124.getWidth(), 1), Math.max(id_3124.getHeight(), 1));
        }
    }
}
