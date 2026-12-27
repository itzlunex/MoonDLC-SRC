package us.m0vy.moondlc.m0vyguard;

import java.nio.ByteBuffer;
import java.util.Objects;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.opengl.GL11;

public class MenuColor {
    public static MenuColor color = new MenuColor(255.0F, 255.0F, 255.0F, 255.0F);
    public static MenuColor color2 = new MenuColor(0.0F, 0.0F, 0.0F, 0.0F);
    public static MenuColor color3 = new MenuColor(0.0F, 0.0F, 0.0F, 255.0F);
    public static MenuColor color4 = new MenuColor(128.0F, 128.0F, 128.0F, 255.0F);
    public static MenuColor color5 = new MenuColor(255.0F, 0.0F, 0.0F, 255.0F);
    public static MenuColor color6 = new MenuColor(0.0F, 255.0F, 0.0F, 255.0F);
    private transient float[] cachedHsb;
    private final float value;
    private final float value2;
    private final float value3;
    private final float value4;
    private static ByteBuffer byteBuffer = ByteBuffer.allocateDirect(4);

    public MenuColor(float value, float value2, float value3) {
        this(value, value2, value3, 255.0F);
    }

    public MenuColor(float value, float value2, float value3, float value4) {
        value = MathHelper.clamp(value, 0.0F, 255.0F);
        value2 = MathHelper.clamp(value2, 0.0F, 255.0F);
        value3 = MathHelper.clamp(value3, 0.0F, 255.0F);
        value4 = MathHelper.clamp(value4, 0.0F, 255.0F);
        this.value = value;
        this.value2 = value2;
        this.value3 = value3;
        this.value4 = value4;
    }

    public String id_4675() {
        return String.format("RGBA(%.1f, %.1f, %.1f, %.1f)", this.value, this.value2, this.value3, this.value4);
    }

    public float getValue2() {
        return this.value2;
    }

    public MenuColor createColor(float value) {
        return new MenuColor(this.value, this.value2, this.value3, value);
    }

    public boolean id_2075(Object object) {
        if (this == object) {
            return true;
        } else if (object != null && this.getClass() == object.getClass()) {
            MenuColor color = (MenuColor)object;
            return Float.compare(this.value, color.value) == 0
                && Float.compare(this.value2, color.value2) == 0
                && Float.compare(this.value3, color.value3) == 0
                && Float.compare(this.value4, color.value4) == 0;
        } else {
            return false;
        }
    }

    public MenuColor computeColor(float var1) {
        return this.createColor(this.value4 * var1);
    }

    public static MenuColor create(float var0, float var1) {
        byteBuffer.clear();
        GL11.glReadPixels((int)var0, (int)var1, 1, 1, 6408, 5121, byteBuffer);
        int value = byteBuffer.get(0) & 255;
        int value2 = byteBuffer.get(1) & 255;
        int value3 = byteBuffer.get(2) & 255;
        return new MenuColor(value, value2, value3);
    }

    public MenuColor computeColor(MenuColor color, float menuAnimation) {
        menuAnimation = Math.min(1.0F, Math.max(0.0F, menuAnimation));
        return new MenuColor(
            MenuMathUtil.lerp(this.getRed(), color.getRed(), menuAnimation),
            MenuMathUtil.lerp(this.getValue2(), color.getValue2(), menuAnimation),
            MenuMathUtil.lerp(this.getValue3(), color.getValue3(), menuAnimation),
            MenuMathUtil.lerp(this.getValue4(), color.getValue4(), menuAnimation)
        );
    }

    private float clampChannel(float value2) {
        return Math.max(0.0F, Math.min(255.0F, value2));
    }

    public static MenuColor create(int var0) {
        float value4 = var0 >> 24 & 0xFF;
        float value = var0 >> 16 & 0xFF;
        float value2 = var0 >> 8 & 0xFF;
        float value3 = var0 & 0xFF;
        return new MenuColor(value, value2, value3, value4);
    }

    public String id_6102() {
        return String.format(
            "#%02x%02x%02x%02x", Math.round(this.clampChannel(this.value)), Math.round(this.clampChannel(this.value2)), Math.round(this.clampChannel(this.value3)), Math.round(this.clampChannel(this.value4))
        );
    }

    public int toArgb() {
        int var1 = Math.round(this.clampChannel(this.value4));
        int var2 = Math.round(this.clampChannel(this.value));
        int var3 = Math.round(this.clampChannel(this.value2));
        int var4 = Math.round(this.clampChannel(this.value3));
        return (var1 & 0xFF) << 24 | (var2 & 0xFF) << 16 | (var3 & 0xFF) << 8 | var4 & 0xFF;
    }

    public static MenuColor create(String text) {
        String text2 = text.startsWith("#") ? text.substring(1) : text;
        if (text2.length() != 6 && text2.length() != 8) {
            throw new IllegalArgumentException("Hex color must be in the format #RRGGBB or #RRGGBBAA");
        }

        float value = Integer.parseInt(text2.substring(0, 2), 16);
        float value2 = Integer.parseInt(text2.substring(2, 4), 16);
        float value3 = Integer.parseInt(text2.substring(4, 6), 16);
        float value4 = text2.length() == 8 ? Integer.parseInt(text2.substring(6, 8), 16) : 255.0F;
        return new MenuColor(value, value2, value3, value4);
    }

    public float id_9201(MenuColor color) {
        return Math.abs(this.getHue() - color.getHue()) + Math.abs(this.getSaturation() - color.getSaturation()) + Math.abs(this.getBrightness() - color.getBrightness());
    }

    public float getValue3() {
        return this.value3;
    }

    private float[] getHsb() {
        if (this.cachedHsb == null) {
            this.cachedHsb = this.id_7475();
        }

        return this.cachedHsb;
    }

    public int Cls_753() {
        return Objects.hash(this.value, this.value2, this.value3, this.value4);
    }

    public float getValue4() {
        return this.value4;
    }

    public float getHue() {
        return this.getHsb()[0];
    }

    public static MenuColor create(float var0, float var1, float var2) {
        if (var1 == 0.0F) {
            int value = (int)(var2 * 255.0F + 0.5F);
            return new MenuColor(value, value, value);
        }

        float var3 = (var0 - (float)Math.floor(var0)) * 6.0F;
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

        return new MenuColor(var8 * 255.0F, var9 * 255.0F, var10 * 255.0F);
    }

    private float[] id_7475() {
        float var1 = this.value / 255.0F;
        float var2 = this.value2 / 255.0F;
        float var3 = this.value3 / 255.0F;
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

    public float getRed() {
        return this.value;
    }

    public float getSaturation() {
        return this.getHsb()[1];
    }

    public float getBrightness() {
        return this.getHsb()[2];
    }
}
