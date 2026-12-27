package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.Framebuffer;

public class Cls_788 extends Framebuffer implements Cls_412, Cls_079 {
    private boolean id_6108;
    private float id_10829 = 1.0F;
    private int id_8248 = -1;
    private int id_11262 = -1;

    public Cls_788(boolean var1) {
        super(var1);
    }

    public Cls_788(int var1, int var2, boolean var3) {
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
        super.setTexFilter(this.id_6108 ? 9729 : var1);
    }

    private boolean needsNewFramebuffer() {
        return this.textureWidth != this.targetWidth() || this.textureHeight != this.targetHeight();
    }

    public Cls_788 setLinear() {
        this.id_6108 = true;
        RenderSystem.recordRenderCall(this::deobf_lambda_setLinear_0);
        return this;
    }

    private static String[] up0vtjn52i(String var0) {
        return var0.split("\u0001\u0010", -1);
    }

    private int targetHeight() {
        int var1 = this.id_11262 > 0 ? this.id_11262 : Cls_182.getScaledHeight();
        return Math.max((int)Math.floor(var1 * this.id_10829), 1);
    }

    private void deobf_lambda_setLinear_0() {
        if (this.getColorAttachment() > 0) {
            this.setTexFilter(9729);
        }
    }

    public Cls_788 setDownscale(float var1) {
        this.id_10829 = Math.max(0.1F, Math.min(1.0F, var1));
        return this;
    }

    private int targetWidth() {
        int var1 = this.id_8248 > 0 ? this.id_8248 : Cls_182.getScaledWidth();
        return Math.max((int)Math.floor(var1 * this.id_10829), 1);
    }

    private void resizeFramebuffer() {
        if (this.needsNewFramebuffer()) {
            int var1 = this.targetWidth();
            int var2 = this.targetHeight();
            this.initFbo(var1, var2);
        }
    }

    public Cls_788 setFixedSize(int var1, int var2) {
        this.id_8248 = Math.max(var1, 1);
        this.id_11262 = Math.max(var2, 1);
        return this;
    }
}
