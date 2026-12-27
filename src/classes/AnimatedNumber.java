package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import net.minecraft.client.util.math.MatrixStack;

public final class AnimatedNumber {
    private final BasicFont basicFont;
    private final String text;
    private final float id_2722;
    private final MenuAnimation[] menuAnimations;
    private final char[] currentDigits = new char[4];
    private final char[] previousDigits = new char[4];
    private final int[] id_2726 = new int[4];
    private int textLength;
    private int textLength2;
    private int NitroFireworkModule = -1;

    public AnimatedNumber(BasicFont sfMediumFont, String text, float var3, long duration, MenuEasing cubicOut) {
        this.basicFont = sfMediumFont;
        this.text = text;
        this.id_2722 = var3;
        this.menuAnimations = new MenuAnimation[4];

        for (int i = 0; i < 4; i++) {
            this.menuAnimations[i] = new MenuAnimation(duration, 1.0F, cubicOut);
        }
    }

    public void render(MatrixStack matrices, float x2, float y, float size, Color color3) {
        for (MenuAnimation menuAnimation : this.menuAnimations) {
            menuAnimation.animateTo(1.0F);
        }

        float var24 = this.basicFont.id_2731(size);
        float var25 = size * 0.25F;
        float x = x2;
        int i2 = 4 - Math.max(this.textLength, this.textLength2);

        for (int i = i2; i < 4; i++) {
            char currentDigit = this.currentDigits[i];
            char previousDigit = this.previousDigits[i];
            float menuAnimation = this.menuAnimations[i].getValue();
            int var14 = this.id_2726[i];
            if (currentDigit != 0 || previousDigit != 0) {
                float digitWidth = this.getDigitWidth(currentDigit, previousDigit, size);
                float digitWidth2 = digitWidth;
                MenuScissor.push(matrices, x - 0.5F, y - var25, digitWidth2 + 1.0F, var24 + var25 * 2.0F);
                if (menuAnimation >= 0.999F) {
                    if (currentDigit != 0) {
                        this.drawDigit(matrices, currentDigit, x, y, size, color3);
                    }
                } else {
                    float var17 = this.id_2722 * var14;
                    float y2 = y + var17 * menuAnimation;
                    float y3 = y - var17 + var17 * menuAnimation;
                    int var20 = Math.round(color3.getAlpha() / 255.0F * (1.0F - menuAnimation) * 255.0F);
                    int var21 = Math.round(color3.getAlpha() / 255.0F * menuAnimation * 255.0F);
                    Color color = new Color(color3.getRed(), color3.getGreen(), color3.getBlue(), Math.max(0, Math.min(255, var20)));
                    Color color2 = new Color(color3.getRed(), color3.getGreen(), color3.getBlue(), Math.max(0, Math.min(255, var21)));
                    if (previousDigit != 0) {
                        this.drawDigit(matrices, previousDigit, x, y2, size, color);
                    }

                    if (currentDigit != 0) {
                        this.drawDigit(matrices, currentDigit, x, y3, size, color2);
                    }
                }

                MenuScissor.pop(matrices);
                x += digitWidth2;
            }
        }

        if (!this.text.isEmpty()) {
            this.basicFont.draw(matrices, this.text, x, y, size, color3, 0.0F);
        }
    }

    public void id_2736(int var1) {
        int var2 = Math.max(0, Math.min(9999, var1));
        if (var2 != this.NitroFireworkModule) {
            this.NitroFireworkModule = var2;
            this.textLength2 = this.textLength;
            String text = Integer.toString(var2);
            int textLength = text.length();
            int var5 = 4 - textLength;

            for (int i = 0; i < 4; i++) {
                char var7 = i < var5 ? '\u0000' : text.charAt(i - var5);
                char currentDigit = this.currentDigits[i];
                if (var7 != currentDigit) {
                    this.previousDigits[i] = currentDigit;
                    this.currentDigits[i] = var7;
                    this.menuAnimations[i].id_2737(0.0F);
                    if (currentDigit != 0 && var7 != 0) {
                        this.id_2726[i] = var7 > currentDigit ? 1 : -1;
                    } else {
                        this.id_2726[i] = 1;
                    }
                }
            }

            this.textLength = textLength;
        }
    }

    public float id_2738(float size) {
        float var2 = 0.0F;
        int i2 = 4 - Math.max(this.textLength, this.textLength2);

        for (int i = i2; i < 4; i++) {
            var2 += this.getDigitWidth(this.currentDigits[i], this.previousDigits[i], size);
        }

        return var2 + this.basicFont.getWidth(this.text, size);
    }

    private void drawDigit(MatrixStack matrices, char currentDigit, float x, float y, float size, Color color3) {
        this.basicFont.drawCentered(matrices, String.valueOf(currentDigit), x, y, size, color3, 0.0F);
    }

    public float getWidth(float size) {
        return this.basicFont.getWidth("9999" + this.text, size);
    }

    private float getDigitWidth(char currentDigit, char previousDigit, float size) {
        float var4 = currentDigit != 0 ? this.basicFont.id_2741(String.valueOf(currentDigit), size) : 0.0F;
        float var5 = previousDigit != 0 ? this.basicFont.id_2741(String.valueOf(previousDigit), size) : 0.0F;
        return Math.max(var4, var5);
    }
}
