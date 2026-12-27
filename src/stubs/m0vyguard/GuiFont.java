package us.m0vy.moondlc.m0vyguard;

public class GuiFont {
    public float getWidth(String text, float size) {
        return text == null ? 0.0F : text.length() * size * 0.5F;
    }

    public GuiFontMetrics createGuiFontMetrics(float size) {
        return new GuiFontMetrics();
    }
}
