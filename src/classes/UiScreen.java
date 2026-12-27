package us.m0vy.moondlc.m0vyguard;

import net.minecraft.text.Text;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;

public abstract class UiScreen extends Screen {
    protected UiScreen() {
        super(Text.empty());
    }

    public abstract void render(UiDrawContext context);

    public final void render(DrawContext context, int var2, int var3, float tickDelta) {
        super.render(context, var2, var3, tickDelta);
        UiDrawContext context2 = UiDrawContext.of(context, var2, var3, tickDelta);
        this.render(context2);
    }

    public void renderBackground(DrawContext context, int var2, int var3, float var4) {
    }

    public final boolean mouseClicked(double mouseX, double mouseY, int var5) {
        MouseButton button = MouseButton.fromButtonIndex(var5);
        this.onMouseClicked(mouseX, mouseY, button);
        return super.mouseClicked(mouseX, mouseY, var5);
    }

    public final boolean mouseReleased(double mouseX, double mouseY, int var5) {
        MouseButton button = MouseButton.fromButtonIndex(var5);
        this.onMouseReleased(mouseX, mouseY, button);
        return super.mouseReleased(mouseX, mouseY, var5);
    }

    public final boolean mouseDragged(double mouseX, double mouseY, int var5, double var6, double var8) {
        MouseButton button = MouseButton.fromButtonIndex(var5);
        this.onMouseDragged(mouseX, mouseY, button, var6, var8);
        return super.mouseDragged(mouseX, mouseY, var5, var6, var8);
    }

    public void onMouseReleased(double mouseX, double mouseY, MouseButton button) {
    }

    public void onMouseDragged(double mouseX, double mouseY, MouseButton button, double var6, double var8) {
    }

    public void onMouseClicked(double mouseX, double mouseY, MouseButton button) {
    }
}
