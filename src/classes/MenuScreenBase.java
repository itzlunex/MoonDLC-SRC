package us.m0vy.moondlc.m0vyguard;

import net.minecraft.text.Text;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;

public abstract class MenuScreenBase extends Screen {
    protected MenuScreenBase() {
        super(Text.empty());
    }

    public abstract void render(MenuDrawContext context);

    public final void render(DrawContext context, int var2, int var3, float var4) {
        super.render(context, var2, var3, var4);
        MenuDrawContext context2 = MenuDrawContext.of(context, var2, var3, var4);
        this.render(context2);
    }

    public final boolean mouseClicked(double mouseX, double mouseY, int var5) {
        MenuMouseButton menuMouseButton = MenuMouseButton.fromButtonIndex(var5);
        this.onMouseClicked(mouseX, mouseY, menuMouseButton);
        return super.mouseClicked(mouseX, mouseY, var5);
    }

    public final boolean mouseReleased(double var1, double var3, int var5) {
        MenuMouseButton menuMouseButton = MenuMouseButton.fromButtonIndex(var5);
        this.onMouseReleased(var1, var3, menuMouseButton);
        return super.mouseReleased(var1, var3, var5);
    }

    public final boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
        MenuMouseButton menuMouseButton = MenuMouseButton.fromButtonIndex(var5);
        this.onMouseDragged(var1, var3, menuMouseButton, var6, var8);
        return super.mouseDragged(var1, var3, var5, var6, var8);
    }

    public void onMouseReleased(double var1, double var3, MenuMouseButton menuMouseButton) {
    }

    public void onMouseDragged(double var1, double var3, MenuMouseButton menuMouseButton, double var6, double var8) {
    }

    public void onMouseClicked(double mouseX, double mouseY, MenuMouseButton menuMouseButton) {
    }
}
