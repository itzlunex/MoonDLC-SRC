package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.util.math.MatrixStack;

public class ShapeBuffer extends VertexBuffer {
    private final MatrixStack matrices;

    public ShapeBuffer(VertexFormat format, MatrixStack matrices) {
        super(format);
        this.matrices = matrices;
    }

    public ShapeBuffer(MatrixStack matrices) {
        super(VertexFormats.POSITION_COLOR);
        this.matrices = matrices;
    }

    @Override
    public void flush() {
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderUtil.enableBlend();
        this.draw();
        RenderUtil.disableBlend();
        if (instance == this) {
            instance = null;
        }
    }

    public MatrixStack getMatrices() {
        return this.matrices;
    }
}
