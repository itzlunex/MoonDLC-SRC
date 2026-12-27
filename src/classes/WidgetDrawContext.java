package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;

public final class WidgetDrawContext {
    private final DrawContext context;
    private final MatrixStack matrixStack;
    private final float partialTicks;

    public WidgetDrawContext(DrawContext context, MatrixStack matrixStack, float partialTicks) {
        this.context = context;
        this.matrixStack = matrixStack;
        this.partialTicks = partialTicks;
    }

    public DrawContext context() {
        return this.context;
    }

    public float partialTicks() {
        return this.partialTicks;
    }

    public MatrixStack matrixStack() {
        return this.matrixStack;
    }
}
