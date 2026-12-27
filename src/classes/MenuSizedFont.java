package us.m0vy.moondlc.m0vyguard;

import net.minecraft.text.Text;

public class MenuSizedFont {
    private MenuFont menuFont;
    private float size;

    public MenuSizedFont(MenuFont menuFont, float size) {
        this.menuFont = menuFont;
        this.size = size;
    }

    public MenuFont getMenuFont() {
        return this.menuFont;
    }

    public float getWidth(String text) {
        return this.menuFont.getWidth(text, this.size);
    }

    public float getWidth(Text text) {
        return this.menuFont.getWidth(text, this.size);
    }

    public float getHeight() {
        return this.size * 0.7F;
    }

    public float getSize() {
        return this.size;
    }
}
