package us.m0vy.moondlc.m0vyguard;

public final class GuiHoverUtil {
    private GuiHoverUtil() {}

    public static boolean isHovered(double mx, double my, float x, float y, float w, float h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }
}
