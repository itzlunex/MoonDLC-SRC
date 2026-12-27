package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.MathHelper;

public final class RotationInertia {
    private float id_2810;
    private float id_4636;
    private float id_11152 = Float.intBitsToFloat(2143289344);

    private void id_11154(float var1) {
        block1: {
            if (Float.isFinite(this.id_11152)) {
                if (!(Math.abs(this.id_11152 - var1) > 1.0E-5F)) {
                    break block1;
                }
            }

            this.id_2810 = 0.0F;
            this.id_4636 = 0.0F;
            this.id_11152 = var1;
        }
    }

    public RotationAngles computeRotation(RotationAngles a, RotationAngles b2) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (a != null && b2 != null) {
            float diff = AngleUtil.computeDiff(a.getYaw(), b2.getYaw());
            float var4 = diff - a.getYaw();
            float var5 = b2.getPitch() - a.getPitch();
            float var6 = AngleUtil.id_2221();
            if (Float.isFinite(var6) && !(var6 <= 1.0E-5F)) {
                this.id_11154(var6);
                float var7 = this.id_5988(var4, var6);
                float var8 = this.id_11157(var5, var6);
                float value = a.getPitch() + var8;
                float pitch = MathHelper.clamp(value, -90.0F, 90.0F);
                if (pitch != value) {
                    this.id_4636 = 0.0F;
                }

                return new RotationAngles(a.getYaw() + var7, pitch);
            } else {
                this.reset();
                return new RotationAngles(
                    a.getYaw() + this.finiteOrZero(var4),
                    MathHelper.clamp(a.getPitch() + this.finiteOrZero(var5), -90.0F, 90.0F)
                );
            }
        } else {
            return b2 != null ? b2 : a;
        }
    }

    private float id_5988(float var1, float var2) {
        float var3 = 0.0F;
        int var4 = 0;
        float var5 = 0.0F;
        float var6 = 0.0F;

        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (!Float.isFinite(var1)) {
            this.id_2810 = 0.0F;
            var6 = 0.0F;
        } else {
            var3 = var1 + this.id_2810;
            var4 = Math.round(var3 / var2);
            var5 = var4 * var2;
            this.id_2810 = var3 - var5;
            var6 = var5;
        }

        return var6;
    }

    private float id_11157(float var1, float var2) {
        if (!Float.isFinite(var1)) {
            this.id_4636 = 0.0F;
            return 0.0F;
        } else {
            float var3 = var1 + this.id_4636;
            int var4 = Math.round(var3 / var2);
            float var5 = var4 * var2;
            this.id_4636 = var3 - var5;
            return var5;
        }
    }

    private float finiteOrZero(float var1) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return Float.isFinite(var1) ? var1 : 0.0F;
        }
    }

    public void reset() {
        this.id_2810 = 0.0F;
        this.id_4636 = 0.0F;
        this.id_11152 = Float.intBitsToFloat(2143289344);
    }
}
