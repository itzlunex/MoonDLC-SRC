package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_276;

public class Cls_264 extends class_276 implements Cls_172 {
    private boolean id_5240;

    public Cls_264(boolean var1) {
        super(var1);
    }

    public Cls_264(int var1, int var2, boolean var3) {
        super(var3);
        this.method_1234(var1, var2);
    }

    public void setup() {
        this.setup(true);
    }

    public void setup(boolean var1) {
        this.resizeFramebuffer();
        if (var1) {
            this.method_1230();
        }

        this.method_1235(false);
    }

    public void stop() {
        this.method_1240();
        mc.method_1522().method_1235(true);
    }

    public void method_58226(int var1) {
        super.method_58226(this.id_5240 ? 9729 : var1);
    }

    private boolean needsNewFramebuffer() {
        return this.field_1482 != id_3124.method_4480() || this.field_1481 != id_3124.method_4507();
    }

    public Cls_264 setLinear() {
        this.id_5240 = true;
        RenderSystem.recordRenderCall(this::deobf_lambda_setLinear_0);
        return this;
    }

    private void deobf_lambda_setLinear_0() {
        this.method_58226(9729);
    }

    private void resizeFramebuffer() {
        if (this.needsNewFramebuffer()) {
            this.method_1231(Math.max(id_3124.method_4480(), 1), Math.max(id_3124.method_4507(), 1));
        }
    }
}
