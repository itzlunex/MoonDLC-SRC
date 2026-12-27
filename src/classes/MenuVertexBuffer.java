package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;

public abstract class MenuVertexBuffer {
    protected static MenuVertexBuffer instance;
    protected BufferBuilder buffer;

    public MenuVertexBuffer(VertexFormat format) {
        this.buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, format);
        instance = this;
    }

    public abstract void Cls_668();

    protected void Cls_782() {
        BuiltBuffer endNullable = this.buffer.endNullable();
        if (endNullable != null) {
            BufferRenderer.drawWithGlobalProgram(endNullable);
        }
    }

    public static MenuVertexBuffer getInstance() {
        return instance;
    }

    public BufferBuilder getBuffer() {
        return this.buffer;
    }
}
