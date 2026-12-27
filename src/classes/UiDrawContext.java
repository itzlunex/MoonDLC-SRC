package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.gui.DrawContext;

public class UiDrawContext extends ClientDrawContext {
    private final int id_2665;
    private final int id_2574;
    private final float tickDelta;

    protected UiDrawContext(DrawContext context, int var2, int var3, float tickDelta) {
        super(context);
        this.id_2665 = var2;
        this.id_2574 = var3;
        this.tickDelta = tickDelta;
    }

    public static UiDrawContext of(DrawContext context, int var1, int var2, float tickDelta) {
        return new UiDrawContext(context, var1, var2, tickDelta);
    }

    public int getMouseY() {
        return this.id_2574;
    }

    public int getMouseX() {
        return this.id_2665;
    }

    public float getDelta() {
        return this.tickDelta;
    }
}
