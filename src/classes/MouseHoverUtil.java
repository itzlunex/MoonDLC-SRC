package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.util.math.Vector2f;

public final class MouseHoverUtil {
    private MouseHoverUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static boolean isHovered(UiBounds uiBounds, double mouseX, double mouseY) {
        return isHovered(uiBounds.getX(), uiBounds.getY(), uiBounds.getWidth(), uiBounds.getHeight(), mouseX, mouseY);
    }

    public static float id_1356(float var0, float var1, float var2, float var3, double var4) {
        return (float)((var4 - var2) / var3 * (var1 - var0)) + var0;
    }

    public static Vector2f createVector2f() {
        return new Vector2f((float)(ClientAccess.mc.mouse.getX() / ScreenSizeAccess.SCREEN_SIZE.getScaleFactor()), (float)(ClientAccess.mc.mouse.getY() / ScreenSizeAccess.SCREEN_SIZE.getScaleFactor()));
    }

    public static float getSliderValue(float var0, float var1, float var2, float var3, double mouseY) {
        return (float)(Math.min(1.0, Math.max(0.0, (mouseY - var2) / var3)) * (var1 - var0)) + var0;
    }

    public static boolean isHovered(double x, double y, double width, double height, double mouseX, double mouseY) {
        return mouseX >= x && mouseX < x + width && mouseY >= y && mouseY < y + height;
    }

    public static boolean isMouseOver(double x2, double y, double width, double height, int mouseX, int mouseY) {
        return mouseX >= x2 && mouseX < x2 + width && mouseY >= y && mouseY < y + height;
    }

    public static boolean isHovered(double x, double y, double width, double height, UiDrawContext context) {
        return isMouseOver(x, y, width, height, context.getMouseX(), context.getMouseY());
    }

    public static boolean isHovered(Bounds bounds, double mouseX, double mouseY) {
        return isHovered(bounds.getX(), bounds.getY(), bounds.getWidth(), bounds.getHeight(), mouseX, mouseY);
    }

    public static double id_1366(double var0, double var2) {
        return Math.ceil(var2 / 2.0 - var0 / 2.0);
    }

    public static float id_1367(float var0, float var1) {
        return (float)Math.ceil(var1 / 2.0F - var0 / 2.0F);
    }

    public static float id_1368(float var0, float var1, float var2) {
        return (var0 - var1) / (var2 - var1);
    }
}
