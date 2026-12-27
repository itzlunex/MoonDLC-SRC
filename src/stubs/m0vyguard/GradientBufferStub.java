package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.util.math.MatrixStack;

public final class GradientBufferStub extends VertexBuffer {
    public GradientBufferStub() {
        super(null);
    }

    @Override
    public void flush() {
    }

    public MatrixStack createMatrices() {
        return new MatrixStack();
    }
}
