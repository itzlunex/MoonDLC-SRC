package us.m0vy.moondlc.m0vyguard;

public class MouseSensitivityUtil implements ClientHolder {
    public static float getGcd() {
        float var0 = ((Double)mc.options.getMouseSensitivity().getValue()).floatValue() * 0.6F
            + 0.2F;
        float var1 = var0 * var0 * var0 * 8.0F;
        return var1 * 0.15F;
    }

    public static boolean id_0287(double var0, double var2, double var4, double var6, double var8, double var10, double var12) {
        if (var0 < var4 || var2 < var6 || var0 > var4 + var8 || var2 > var6 + var10) {
            return false;
        }

        if (var12 <= 0.0) {
            return true;
        }

        double var14 = Math.max(var4 + var12, Math.min(var0, var4 + var8 - var12));
        double var16 = Math.max(var6 + var12, Math.min(var2, var6 + var10 - var12));
        double var18 = var0 - var14;
        double var20 = var2 - var16;
        double var22 = var18 * var18 + var20 * var20;
        return var22 <= var12 * var12;
    }

    public static boolean isInsideRounded(float mouseX, float mouseY, float mouseX2, float mouseY2, float width, float height2, float var6) {
        if (mouseX < mouseX2 || mouseY < mouseY2 || mouseX > mouseX2 + width || mouseY > mouseY2 + height2) {
            return false;
        }

        if (var6 <= 0.0F) {
            return true;
        }

        float var7 = Math.max(mouseX2 + var6, Math.min(mouseX, mouseX2 + width - var6));
        float var8 = Math.max(mouseY2 + var6, Math.min(mouseY, mouseY2 + height2 - var6));
        float var9 = mouseX - var7;
        float var10 = mouseY - var8;
        float var11 = var9 * var9 + var10 * var10;
        return var11 <= var6 * var6;
    }

    public static boolean id_0289(double var0, double var2, double var4, double var6, double var8, double var10) {
        return var0 >= var4 && var2 >= var6 && var0 <= var4 + var8 && var2 <= var6 + var10;
    }

    public static boolean isHovered(float mouseX, float mouseY, float x, float y, float width, float height) {
        return mouseX >= x && mouseY >= y && mouseX <= x + width && mouseY <= y + height;
    }
}
