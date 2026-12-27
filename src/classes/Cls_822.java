package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;

public final class Cls_822 {
    private final DrawContext id_11608;
    private final MatrixStack id_0988;
    private final float id_2619;

    public Cls_822(DrawContext context, MatrixStack matrixStack, float partialTicks) {
        this.id_11608 = context;
        this.id_0988 = matrixStack;
        this.id_2619 = partialTicks;
    }

    public DrawContext context() {
        return this.id_11608;
    }

    public float partialTicks() {
        return this.id_2619;
    }

    public MatrixStack matrixStack() {
        return this.id_0988;
    }
}
