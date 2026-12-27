package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;

public class Cls_668 extends net.minecraft.client.render.RenderPhase.ShaderProgram {
    private final Cls_733 id_9618;

    public Cls_668(Cls_733 var1) {
        super(var1.id_10025);
        this.id_9618 = var1;
    }

    public void startDrawing() {
        super.startDrawing();
        net.minecraft.client.gl.ShaderProgram var1 = RenderSystem.getShader();
        if (var1 != null) {
            this.id_9618.Cls_756(var1);
        }
    }
}
