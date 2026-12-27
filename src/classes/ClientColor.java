package us.m0vy.moondlc.m0vyguard;

import java.nio.ByteBuffer;
import java.util.Objects;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.opengl.GL11;

public class ClientColor {
    public static final ClientColor BLACK = new ClientColor(0.0F, 0.0F, 0.0F);
    public static final ClientColor COLOR = new ClientColor(0.0F, 0.0F, 0.0F);
    public static final ClientColor SUCCESS = new ClientColor(0.0F, 0.0F, 0.0F);
    public static final ClientColor ERROR = new ClientColor(0.0F, 0.0F, 0.0F);
    public static final ClientColor COLOR2 = new ClientColor(0.0F, 0.0F, 0.0F);
    public static final ClientColor COLOR3 = new ClientColor(0.0F, 0.0F, 0.0F);
    private transient float[] cachedHsb;
    private final float red;
    private final float green;
    private final float blue;
    private final float alpha;
    private static final ByteBuffer BYTE_BUFFER = null;

    public ClientColor(float red, float green, float blue) {
        this(red, green, blue, 255.0F);
    }

    public ClientColor(float red, float green, float blue, float alpha) {
        red = MathHelper.clamp(red, 0.0F, 255.0F);
        green = MathHelper.clamp(green, 0.0F, 255.0F);
        blue = MathHelper.clamp(blue, 0.0F, 255.0F);
        alpha = MathHelper.clamp(alpha, 0.0F, 255.0F);
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.alpha = alpha;
    }

    public float getAlpha() {
        return this.alpha;
    }

    public ClientColor withAlpha(float alpha) {
        return new ClientColor(this.red, this.green, this.blue, alpha);
    }

    public int toArgb() {
        int var1 = Math.round(this.clampChannel(this.alpha));
        int var2 = Math.round(this.clampChannel(this.red));
        int var3 = Math.round(this.clampChannel(this.green));
        int var4 = Math.round(this.clampChannel(this.blue));
        return (var1 & 0xFF) << 24 | (var2 & 0xFF) << 16 | (var3 & 0xFF) << 8 | var4 & 0xFF;
    }

    public float getRed() {
        return this.red;
    }

    public float getGreen() {
        return this.green;
    }

    public float getBlue() {
        return this.blue;
    }

    private float clampChannel(float value) {
        return Math.max(0.0F, Math.min(255.0F, value));
    }

    public String toHex() {
        return String.format(
            "#%02x%02x%02x%02x", Math.round(this.clampChannel(this.red)), Math.round(this.clampChannel(this.green)), Math.round(this.clampChannel(this.blue)), Math.round(this.clampChannel(this.alpha))
        );
    }

    public ClientColor interpolate(ClientColor other, float progress) {
        progress = Math.min(1.0F, Math.max(0.0F, progress));
        return new ClientColor(
            MathUtil.lerp(this.getRed(), other.getRed(), progress),
            MathUtil.lerp(this.getGreen(), other.getGreen(), progress),
            MathUtil.lerp(this.getBlue(), other.getBlue(), progress),
            MathUtil.lerp(this.getAlpha(), other.getAlpha(), progress)
        );
    }

    private float[] toHsb() {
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

    public float getHue() {
        return this.getCachedHsb()[0];
    }

    public int id_6170() {
        return Objects.hash(this.red, this.green, this.blue, this.alpha);
    }

    public boolean id_6171(Object object) {
        if (this == object) {
            return true;
        } else if (object != null && this.getClass() == object.getClass()) {
            ClientColor color = (ClientColor)object;
            return Float.compare(this.red, color.red) == 0
                && Float.compare(this.green, color.green) == 0
                && Float.compare(this.blue, color.blue) == 0
                && Float.compare(this.alpha, color.alpha) == 0;
        } else {
            return false;
        }
    }

    public float getSaturation() {
        return this.getCachedHsb()[1];
    }

    public static ClientColor create(float var0, float var1) {
        BYTE_BUFFER.clear();
        GL11.glReadPixels((int)var0, (int)var1, 1, 1, 6408, 5121, BYTE_BUFFER);
        int red = BYTE_BUFFER.get(0) & 255;
        int green = BYTE_BUFFER.get(1) & 255;
        int blue = BYTE_BUFFER.get(2) & 255;
        return new ClientColor(red, green, blue);
    }

    public float id_6172(ClientColor color) {
        return Math.abs(this.getHue() - color.getHue()) + Math.abs(this.getSaturation() - color.getSaturation()) + Math.abs(this.getBrightness() - color.getBrightness());
    }

    private float[] getCachedHsb() {
        if (this.cachedHsb == null) {
            this.cachedHsb = this.toHsb();
        }

        return this.cachedHsb;
    }

    public ClientColor multiplyAlpha(float factor) {
        return this.withAlpha(this.alpha * factor);
    }

    public static ClientColor create(float progress, float saturation, float brightness) {
        if (saturation == 0.0F) {
            int red = (int)(brightness * 255.0F + 0.5F);
            return new ClientColor(red, red, red);
        }

        float var3 = (progress - (float)Math.floor(progress)) * 6.0F;
        float var4 = var3 - (float)Math.floor(var3);
        float brightness6 = brightness * (1.0F - saturation);
        float brightness7 = brightness * (1.0F - saturation * var4);
        float brightness5 = brightness * (1.0F - saturation * (1.0F - var4));
        float brightness2 = 0.0F;
        float brightness3 = 0.0F;
        float brightness4 = 0.0F;
        switch ((int)var3) {
            case 0:
                brightness2 = brightness;
                brightness3 = brightness5;
                brightness4 = brightness6;
                break;
            case 1:
                brightness2 = brightness7;
                brightness3 = brightness;
                brightness4 = brightness6;
                break;
            case 2:
                brightness2 = brightness6;
                brightness3 = brightness;
                brightness4 = brightness5;
                break;
            case 3:
                brightness2 = brightness6;
                brightness3 = brightness7;
                brightness4 = brightness;
                break;
            case 4:
                brightness2 = brightness5;
                brightness3 = brightness6;
                brightness4 = brightness;
                break;
            case 5:
                brightness2 = brightness;
                brightness3 = brightness6;
                brightness4 = brightness7;
        }

        return new ClientColor(brightness2 * 255.0F, brightness3 * 255.0F, brightness4 * 255.0F);
    }

    public float getBrightness() {
        return this.getCachedHsb()[2];
    }

    public static ClientColor fromHex(String hex) {
        String text = hex.startsWith("#") ? hex.substring(1) : hex;
        if (text.length() != 6 && text.length() != 8) {
            throw new IllegalArgumentException("Hex color must be in the format #RRGGBB or #RRGGBBAA");
        }

        float red = Integer.parseInt(text.substring(0, 2), 16);
        float green = Integer.parseInt(text.substring(2, 4), 16);
        float blue = Integer.parseInt(text.substring(4, 6), 16);
        float alpha = text.length() == 8 ? Integer.parseInt(text.substring(6, 8), 16) : 255.0F;
        return new ClientColor(red, green, blue, alpha);
    }

    public static ClientColor fromArgb(int argb) {
        float alpha = argb >> 24 & 0xFF;
        float red = argb >> 16 & 0xFF;
        float green = argb >> 8 & 0xFF;
        float blue = argb & 0xFF;
        return new ClientColor(red, green, blue, alpha);
    }

    public String id_6173() {
        return String.format("RGBA(%.1f, %.1f, %.1f, %.1f)", this.red, this.green, this.blue, this.alpha);
    }
}
