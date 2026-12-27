package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.gui.DrawContext;

public class MenuDrawContext extends MenuDrawContextBase {
    private final int Cls_206;
    private final int Cls_494;
    private final float id_3127;

    protected MenuDrawContext(DrawContext context, int var2, int var3, float var4) {
        super(context);
        this.Cls_206 = var2;
        this.Cls_494 = var3;
        this.id_3127 = var4;
    }

    public static MenuDrawContext of(DrawContext context, int var1, int var2, float var3) {
        return new MenuDrawContext(context, var1, var2, var3);
    }

    public int getMouseY() {
        return this.Cls_494;
    }

    public int getMouseX() {
        return this.Cls_206;
    }

    public float getDelta() {
        return this.id_3127;
    }
}
