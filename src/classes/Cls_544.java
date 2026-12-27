package us.m0vy.moondlc.m0vyguard;

import net.minecraft.text.Text;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;

public abstract class Cls_544 extends Screen {
    protected Cls_544() {
        super(Text.empty());
    }

    public abstract void render(Cls_220 var1);

    public final void render(DrawContext var1, int var2, int var3, float var4) {
        super.render(var1, var2, var3, var4);
        Cls_220 var5 = Cls_220.of(var1, var2, var3, var4);
        this.render(var5);
    }

    public final boolean mouseClicked(double var1, double var3, int var5) {
        Cls_669 var6 = Cls_669.fromButtonIndex(var5);
        this.onMouseClicked(var1, var3, var6);
        return super.mouseClicked(var1, var3, var5);
    }

    public final boolean mouseReleased(double var1, double var3, int var5) {
        Cls_669 var6 = Cls_669.fromButtonIndex(var5);
        this.onMouseReleased(var1, var3, var6);
        return super.mouseReleased(var1, var3, var5);
    }

    public final boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
        Cls_669 var10 = Cls_669.fromButtonIndex(var5);
        this.onMouseDragged(var1, var3, var10, var6, var8);
        return super.mouseDragged(var1, var3, var5, var6, var8);
    }

    public void onMouseReleased(double var1, double var3, Cls_669 var5) {
    }

    public void onMouseDragged(double var1, double var3, Cls_669 var5, double var6, double var8) {
    }

    public void onMouseClicked(double var1, double var3, Cls_669 var5) {
    }
}
