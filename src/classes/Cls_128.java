package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.gui.DrawContext;

public class Cls_128 extends Cls_721 {
    private final int id_2665;
    private final int id_2574;
    private final float id_2666;

    protected Cls_128(DrawContext var1, int var2, int var3, float var4) {
        super(var1);
        this.id_2665 = var2;
        this.id_2574 = var3;
        this.id_2666 = var4;
    }

    public static Cls_128 of(DrawContext var0, int var1, int var2, float var3) {
        return new Cls_128(var0, var1, var2, var3);
    }

    public int getMouseY() {
        return this.id_2574;
    }

    public int getMouseX() {
        return this.id_2665;
    }

    public float getDelta() {
        return this.id_2666;
    }
}
