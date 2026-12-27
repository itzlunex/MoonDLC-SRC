package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.gui.DrawContext;

public interface GuiElement {
    void addQuad(DrawContext context, int var2, int var3, float var4);

    void id_2777(double var1, double var3, int var5);

    default boolean id_2752(char var1, int var2) {
        return false;
    }

    void id_2778(double var1, double var3, int var5);

    void id_2779(int var1, int var2, int var3);

    void id_0508(double var1, double var3, double var5, double var7);
}
