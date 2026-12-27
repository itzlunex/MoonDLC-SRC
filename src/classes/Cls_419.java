package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;

public abstract class Cls_419 {
    protected static Cls_419 id_1191;
    protected BufferBuilder id_7162;

    public Cls_419(VertexFormat var1) {
        this.id_7162 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, var1);
        id_1191 = this;
    }

    public static Cls_419 id_0538() {
        return id_1191;
    }

    public abstract void id_0253();

    protected void id_1190() {
        BuiltBuffer var1 = this.id_7162.endNullable();
        if (var1 != null) {
            BufferRenderer.drawWithGlobalProgram(var1);
        }
    }

    public BufferBuilder id_1961() {
        return this.id_7162;
    }
}
