package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.nio.ByteBuffer;
import java.util.Objects;
import net.minecraft.util.math.MathHelper;

public class GuiColor {
    public static final GuiColor COLOR = new GuiColor(255, 255, 255, 1.0F);
    public static final GuiColor COLOR2 = new GuiColor(255, 255, 255, 1.0F);
    public static final GuiColor COLOR3 = new GuiColor(255, 255, 255, 1.0F);
    public static final GuiColor COLOR4 = new GuiColor(255, 255, 255, 1.0F);
    public static final GuiColor COLOR5 = new GuiColor(255, 255, 255, 1.0F);
    public static final GuiColor COLOR6 = new GuiColor(255, 255, 255, 1.0F);
    public static final GuiColor COLOR7 = new GuiColor(255, 255, 255, 1.0F);
    public static final GuiColor COLOR8 = new GuiColor(255, 255, 255, 1.0F);
    private transient float[] cachedHsb;
    private final int red;
    private final int green;
    private final int blue;
    private final int alpha;
    private static final ByteBuffer BYTE_BUFFER = ByteBuffer.allocateDirect(4);

    public GuiColor(int red, int green, int blue, float alpha) {
        red = MathHelper.clamp(red, 0, 255);
        green = MathHelper.clamp(green, 0, 255);
        blue = MathHelper.clamp(blue, 0, 255);
        alpha = MathHelper.clamp(alpha, 0.0F, 255.0F);
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.alpha = (int)alpha;
    }

    public GuiColor(int red, int green, int blue, int alpha) {
        red = MathHelper.clamp(red, 0, 255);
        green = MathHelper.clamp(green, 0, 255);
        blue = MathHelper.clamp(blue, 0, 255);
        alpha = MathHelper.clamp(alpha, 0, 255);
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.alpha = alpha;
    }

    public GuiColor(int red, int green, int blue) {
        this(red, green, blue, 255);
    }

    public GuiColor(Color color) {
        this(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
    }

    public GuiColor(int rgb) {
        this(GuiColorUtil.getRed(rgb), GuiColorUtil.getGreen(rgb), GuiColorUtil.getBlue(rgb), GuiColorUtil.getAlpha(rgb));
    }

    public GuiColor computeColor(float value) {
        value = MathHelper.clamp(value, 0.0F, 1.0F);
        return new GuiColor(
            (int)(this.red + (255.0F - this.red) * value), (int)(this.green + (255.0F - this.green) * value), (int)(this.blue + (255.0F - this.blue) * value), this.alpha
        );
    }

    public int toArgb() {
        int var1 = Math.round(this.clampChannel(this.alpha));
        int var2 = Math.round(this.clampChannel(this.red));
        int var3 = Math.round(this.clampChannel(this.green));
        int var4 = Math.round(this.clampChannel(this.blue));
        return (var1 & 0xFF) << 24 | (var2 & 0xFF) << 16 | (var3 & 0xFF) << 8 | var4 & 0xFF;
    }

    public int getRed() {
        return this.red;
    }

    public GuiColor createColor(int alpha) {
        return new GuiColor(this.red, this.green, this.blue, alpha);
    }

    public float getBrightness() {
        return this.getHsb()[2];
    }

    public int getBlue() {
        return this.blue;
    }

    public boolean id_5170(Object object) {
        if (this == object) {
            return true;
        } else if (object != null && this.getClass() == object.getClass()) {
            GuiColor color = (GuiColor)object;
            return Float.compare(this.red, color.red) == 0
                && Float.compare(this.green, color.green) == 0
                && Float.compare(this.blue, color.blue) == 0
                && Float.compare(this.alpha, color.alpha) == 0;
        } else {
            return false;
        }
    }

    public GuiColor interpolate(GuiColor other, float progress) {
        progress = Math.min(1.0F, Math.max(0.0F, progress));
        return new GuiColor(
            (int)GuiMathUtil.lerp(this.getRed(), other.getRed(), progress),
            (int)GuiMathUtil.lerp(this.getGreen(), other.getGreen(), progress),
            (int)GuiMathUtil.lerp(this.getBlue(), other.getBlue(), progress),
            (int)GuiMathUtil.lerp(this.getAlpha(), other.getAlpha(), progress)
        );
    }

    public float getHue() {
        return this.getHsb()[0];
    }

    public int getAlpha() {
        return this.alpha;
    }

    public int id_2353() {
        return this.getRed();
    }

    public int id_2354() {
        return this.getBlue();
    }

    public int id_2355() {
        return this.getGreen();
    }

    private float[] getHsb() {
        if (this.cachedHsb == null) {
            this.cachedHsb = this.id_5174();
        }

        return this.cachedHsb;
    }

    public int Cls_472() {
        return Objects.hash(this.red, this.green, this.blue, this.alpha);
    }

    public static GuiColor create(float value, float var1, float var2) {
        if (var1 == 0.0F) {
            int red = (int)(var2 * 255.0F + 0.5F);
            return new GuiColor(red, red, red);
        }

        float var3 = (value - (float)Math.floor(value)) * 6.0F;
        float var4 = var3 - (float)Math.floor(var3);
        float var5 = var2 * (1.0F - var1);
        float var6 = var2 * (1.0F - var1 * var4);
        float var7 = var2 * (1.0F - var1 * (1.0F - var4));
        float var8 = 0.0F;
        float var9 = 0.0F;
        float var10 = 0.0F;
        switch ((int)var3) {
            case 0:
                var8 = var2;
                var9 = var7;
                var10 = var5;
                break;
            case 1:
                var8 = var6;
                var9 = var2;
                var10 = var5;
                break;
            case 2:
                var8 = var5;
                var9 = var2;
                var10 = var7;
                break;
            case 3:
                var8 = var5;
                var9 = var6;
                var10 = var2;
                break;
            case 4:
                var8 = var7;
                var9 = var5;
                var10 = var2;
                break;
            case 5:
                var8 = var2;
                var9 = var5;
                var10 = var6;
        }

        return new GuiColor((int)(var8 * 255.0F), (int)(var9 * 255.0F), (int)(var10 * 255.0F));
    }

    public float getSaturation() {
        return this.getHsb()[1];
    }

    public GuiColor withAlpha(float alpha) {
        return new GuiColor(this.red, this.green, this.blue, (int)alpha);
    }

    private float[] id_5174() {
        float var1 = this.red / 255.0F;
        float var2 = this.green / 255.0F;
        float var3 = this.blue / 255.0F;
        float var4 = Math.max(var1, Math.max(var2, var3));
        float var5 = Math.min(var1, Math.min(var2, var3));
        float var6 = var4 - var5;
        float var7 = 0.0F;
        if (var6 != 0.0F) {
            if (var4 == var1) {
                var7 = (var2 - var3) / var6;
            } else if (var4 == var2) {
                var7 = (var3 - var1) / var6 + 2.0F;
            } else {
                var7 = (var1 - var2) / var6 + 4.0F;
            }

            var7 /= 6.0F;
            if (var7 < 0.0F) {
                var7++;
            }
        }

        float var8 = var4 == 0.0F ? 0.0F : var6 / var4;
        return new float[]{var7, var8, var4};
    }

    public int getGreen() {
        return this.green;
    }

    public float id_0161(GuiColor color) {
        return Math.abs(this.getHue() - color.getHue()) + Math.abs(this.getSaturation() - color.getSaturation()) + Math.abs(this.getBrightness() - color.getBrightness());
    }

    public GuiColor id_5178(float value) {
        value = MathHelper.clamp(value, 0.0F, 1.0F);
        return new GuiColor((int)(this.red * (1.0F - value)), (int)(this.green * (1.0F - value)), (int)(this.blue * (1.0F - value)), this.alpha);
    }

    public static GuiColor create(int var0) {
        int alpha = var0 >> 24 & 0xFF;
        int red = var0 >> 16 & 0xFF;
        int green = var0 >> 8 & 0xFF;
        int blue = var0 & 0xFF;
        return new GuiColor(red, green, blue, alpha);
    }

    public static GuiColor create(String text) {
        String text2 = text.startsWith("#") ? text.substring(1) : text;
        if (text2.length() != 6 && text2.length() != 8) {
            throw new IllegalArgumentException("Hex color must be in the format #RRGGBB or #RRGGBBAA");
        }

        int red = Integer.parseInt(text2.substring(0, 2), 16);
        int green = Integer.parseInt(text2.substring(2, 4), 16);
        int blue = Integer.parseInt(text2.substring(4, 6), 16);
        int alpha = text2.length() == 8 ? Integer.parseInt(text2.substring(6, 8), 16) : 255;
        return new GuiColor(red, green, blue, alpha);
    }

    public GuiColor multiplyAlpha(float var1) {
        return this.createColor((int)(this.alpha * var1));
    }

    private int clampChannel(float value) {
        return (int)Math.max(0.0F, Math.min(255.0F, value));
    }

    public static GuiColor create(GuiColor color3, GuiColor color22, float var2) {
        float var3 = Math.max(0.0F, Math.min(1.0F, var2));
        int red = (int)(color3.getRed() + (color22.getRed() - color3.getRed()) * var3);
        int green = (int)(color3.getGreen() + (color22.getGreen() - color3.getGreen()) * var3);
        int blue = (int)(color3.getBlue() + (color22.getBlue() - color3.getBlue()) * var3);
        int alpha = (int)(color3.getAlpha() + (color22.getAlpha() - color3.getAlpha()) * var3);
        return new GuiColor(red, green, blue, alpha);
    }
}
