package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.MathHelper;

public final class AngleMath implements ClientAccess {
    private static final int Cls_197 = 1981688556;
    private static final int id_2761 = 1188244147;

    private AngleMath() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static float id_2763(float degrees, float degrees3, double var2, double var4, double var6, double var8, float var10) {
        double x = var6 - var2;
        double y = var8 - var4;
        float var15 = (float)(x * x + y * y);
        float degrees2 = degrees3;
        if (var15 > 0.0025000002F) {
            float degrees4 = (float)MathHelper.atan2(y, x) * 57.295776F - 90.0F;
            float var18 = MathHelper.abs(MathHelper.wrapDegrees(degrees) - degrees4);
            if (95.0F < var18 && var18 < 265.0F) {
                degrees2 = degrees4 - 180.0F;
            } else {
                degrees2 = degrees4;
            }
        }

        if (var10 > 0.0F) {
            degrees2 = degrees;
        }

        float var21 = MathHelper.wrapDegrees(degrees2 - degrees3);
        degrees2 = degrees3 + var21 * 0.3F;
        float var22 = MathHelper.wrapDegrees(degrees - degrees2);
        float var19 = 50.0F;
        if (Math.abs(var22) > var19) {
            degrees2 += var22 - Math.signum(var22) * var19;
        }

        return degrees2;
    }

    public static float[] id_0510(double var0, float yaw) {
        double var3 = MathHelper.wrapDegrees(var0 - yaw);
        float var5;
        float var6;
        if (var3 >= -22.5 && var3 <= 22.5) {
            var5 = 1.0F;
            var6 = 0.0F;
        } else if (var3 > 22.5 && var3 <= 67.5) {
            var5 = 1.0F;
            var6 = -1.0F;
        } else if (var3 > 67.5 && var3 <= 112.5) {
            var5 = 0.0F;
            var6 = -1.0F;
        } else if (var3 > 112.5 && var3 <= 157.5) {
            var5 = -1.0F;
            var6 = -1.0F;
        } else if (var3 > 157.5 || var3 <= -157.5) {
            var5 = -1.0F;
            var6 = 0.0F;
        } else if (var3 < -22.5 && var3 >= -67.5) {
            var5 = 1.0F;
            var6 = 1.0F;
        } else if (var3 < -67.5 && var3 >= -112.5) {
            var5 = 0.0F;
            var6 = 1.0F;
        } else {
            var5 = -1.0F;
            var6 = 1.0F;
        }

        return new float[]{var5, var6};
    }
}
