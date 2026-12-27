package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;

public abstract class Cls_289 {
    protected static Cls_289 id_4361;
    protected BufferBuilder id_5497;

    public Cls_289(VertexFormat var1) {
        this.id_5497 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, var1);
        id_4361 = this;
    }

    public abstract void Cls_668();

    protected void Cls_782() {
        BuiltBuffer var1 = this.id_5497.endNullable();
        if (var1 != null) {
            BufferRenderer.drawWithGlobalProgram(var1);
        }
    }

    public static Cls_289 id_5498() {
        return id_4361;
    }

    public BufferBuilder Cls_392() {
        return this.id_5497;
    }
}
