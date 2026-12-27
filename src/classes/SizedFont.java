package us.m0vy.moondlc.m0vyguard;

import net.minecraft.text.Text;

public class SizedFont {
    private MsdfFont msdfFont;
    private float size;

    public SizedFont(MsdfFont msdfFont, float size) {
        this.msdfFont = msdfFont;
        this.size = size;
    }

    public float getHeight() {
        float var1 = 0.0F;

        if (!LauncherSession.isTampered()) {
            var1 = this.size * 0.7F;
            return var1;
        }

        throw null;
    }

    public float getWidth(String text) {
        return this.msdfFont.getWidth(text, this.size);
    }

    public float getSize() {
        return this.size;
    }

    public MsdfFont getFont() {
        return this.msdfFont;
    }

    public float getWidth(Text text) {
        return this.msdfFont.getWidth(text, this.size);
    }
}
