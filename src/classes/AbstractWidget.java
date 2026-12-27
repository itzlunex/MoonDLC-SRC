package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.util.Locale;
import net.minecraft.client.gui.screen.ChatScreen;

public abstract class AbstractWidget extends Widget {
    private long lastFrameTime;
    private float current;

    protected AbstractWidget(float x, float y) {
        super(x, y);
    }

    protected String Cls_684(double var1) {
        return String.format(Locale.US, "%.1f", var1);
    }

    protected BasicFont getIconDeshuxFont() {
        return Fonts.ICON_DESHUX_FONT;
    }

    protected boolean isChatOpen() {
        return mc.currentScreen instanceof ChatScreen;
    }

    protected float computeCurrent(boolean chatOpen, float deltaTime) {
        this.current = this.smoothTo(this.current, chatOpen ? 1.0F : 0.0F, deltaTime, 8.0F);
        return this.current;
    }

    protected BasicFont getSfMediumFont() {
        return Fonts.SF_MEDIUM_FONT;
    }

    @Override
    public String getShortName() {
        String name = this.getName();
        return name.startsWith("Moondlc ") ? name.substring("Moondlc ".length()) : name;
    }

    @Override
    public boolean id_4985() {
        return true;
    }

    protected Color createColor(Color themeColor, float var2) {
        return ColorUtil.createColor(themeColor, Math.max(0, Math.min(255, Math.round(themeColor.getAlpha() * var2))));
    }

    protected float getDeltaTime() {
        long lastFrameTime = System.nanoTime();
        if (this.lastFrameTime == 0L) {
            this.lastFrameTime = lastFrameTime;
            return 0.016666668F;
        } else {
            long var3 = lastFrameTime - this.lastFrameTime;
            this.lastFrameTime = lastFrameTime;
            return Math.min(Math.max((float)var3 / 1.0E9F, 0.0F), 0.1F);
        }
    }

    protected float roundToHalf(float value) {
        return Math.round(value * 2.0F) / 2.0F;
    }

    protected String trimToWidth(BasicFont sfSemiboldFont, String text, float size, float var4) {
        if (sfSemiboldFont.getWidth(text, size) <= var4) {
            return text;
        }

        String text2 = "...";
        float width = sfSemiboldFont.getWidth(text2, size);
        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            String text3 = "" + builder + text.charAt(i);
            if (sfSemiboldFont.getWidth(text3, size) + width > var4) {
                break;
            }

            builder.append(text.charAt(i));
        }

        return builder + text2;
    }

    protected BasicFont getSfSemiboldFont() {
        return Fonts.SF_SEMIBOLD_FONT;
    }

    protected String formatTicks(int var1) {
        if (var1 < 0) {
            return "**:**";
        }

        int var2 = var1 / 20;
        int var3 = var2 / 60;
        int var4 = var2 % 60;
        return String.format(Locale.US, "%d:%02d", var3, var4);
    }

    protected String id_4988(float var1) {
        int var2 = Math.max(0, (int)var1);
        int var3 = var2 / 60;
        int var4 = var2 % 60;
        return String.format(Locale.US, "%02d:%02d", var3, var4);
    }

    protected boolean isShown() {
        return this.current > 0.01F;
    }

    protected float smoothTo(float current, float target, float deltaTime, float speed) {
        if (Float.isFinite(deltaTime) && !(deltaTime <= 0.0F)) {
            float var5 = 1.0F - (float)Math.exp(-speed * deltaTime);
            return current + (target - current) * var5;
        } else {
            return target;
        }
    }
}
