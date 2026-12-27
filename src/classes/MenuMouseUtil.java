package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.util.math.Vector2f;

public final class MenuMouseUtil implements MenuClientHolder {
    private MenuMouseUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static float id_7073(float var0, float var1, float var2, float var3, double var4) {
        return (float)((var4 - var2) / var3 * (var1 - var0)) + var0;
    }

    public static float id_1806(float var0, float var1, float var2) {
        return (var0 - var1) / (var2 - var1);
    }

    public static boolean isHovered(MenuElement menuElement, double mouseX, double mouseY) {
        return isHovered(menuElement.id_0917(), menuElement.id_1758(), menuElement.getWidth(), menuElement.getHeight(), mouseX, mouseY);
    }

    public static boolean isHovered(double x, double y, double width, double height, double mouseX, double mouseY) {
        return mouseX >= x && mouseX < x + width && mouseY >= y && mouseY < y + height;
    }

    public static float id_10929(float var0, float var1) {
        return (float)Math.ceil(var1 / 2.0F - var0 / 2.0F);
    }

    public static boolean id_10930(double var0, double var2, double var4, double var6, int mouseX, int mouseY) {
        return mouseX >= var0 && mouseX < var0 + var4 && mouseY >= var2 && mouseY < var2 + var6;
    }

    public static double id_10931(double var0, double var2) {
        return Math.ceil(var2 / 2.0 - var0 / 2.0);
    }

    public static boolean isHovered(MenuBounds menuBounds, double mouseX, double mouseY) {
        return isHovered(menuBounds.getX(), menuBounds.getY(), menuBounds.getWidth(), menuBounds.getHeight(), mouseX, mouseY);
    }

    public static boolean id_10933(double var0, double var2, double var4, double var6, MenuDrawContext context) {
        return id_10930(var0, var2, var4, var6, context.getMouseX(), context.getMouseY());
    }

    public static Vector2f getVector2f() {
        return mc.getWindow() == null
            ? new Vector2f(0.0F, 0.0F)
            : new Vector2f(
                (float)(mc.mouse.getX() / mc.getWindow().getScaleFactor()), (float)(mc.mouse.getY() / mc.getWindow().getScaleFactor())
            );
    }

    public static float id_10935(float var0, float var1, float var2, float var3, double var4) {
        return (float)(Math.min(1.0, Math.max(0.0, (var4 - var2) / var3)) * (var1 - var0)) + var0;
    }
}
