package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;

public abstract class VertexBuffer {
    protected static VertexBuffer instance;
    protected BufferBuilder buffer;

    public VertexBuffer(VertexFormat format) {
        this.buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, format);
        instance = this;
    }

    public static VertexBuffer getInstance() {
        return instance;
    }

    public abstract void flush();

    protected void draw() {
        BuiltBuffer endNullable = this.buffer.endNullable();
        if (endNullable != null) {
            BufferRenderer.drawWithGlobalProgram(endNullable);
        }
    }

    public BufferBuilder getBuffer() {
        return this.buffer;
    }
}
