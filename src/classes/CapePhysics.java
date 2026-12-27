package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.AbstractClientPlayerEntity;

public final class CapePhysics {
    private final float[] id_9127 = new float[17];
    private final float[] id_6578 = new float[17];
    private final float[] id_9128 = new float[17];
    private final float[] id_9129 = new float[17];
    private final float[] id_9130 = new float[17];
    private final float[] id_9131 = new float[17];
    private int age;
    private boolean sneaking;
    private float value;
    public long lastTime;

    public CapePhysics(int age, long now) {
        this.reset(age);
        this.lastTime = now;
    }

    public float id_1939(int i) {
        float var2 = 0.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        var2 = MathHelper.lerp(this.value, this.id_9130[0], this.id_9127[0]);
        var3 = MathHelper.lerp(this.value, this.id_9130[i], this.id_9127[i]);
        var4 = Math.min(0.0F, var3 - var2) / 16.0F;
        return var4;
    }

    private void id_1815() {
        float var1 = 0.0F;
        int var2 = 0;

        var1 = this.id_9127[0];
        var2 = 1;
        while (var2 < 17) {
            if (this.id_9127[var2] > var1) {
                this.id_9127[var2] = var1;
            }

            var2++;
        }
    }

    private boolean id_9139(AbstractClientPlayerEntity player) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        double var2 = player.getX() - player.prevX;
        double var4 = player.getY() - player.prevY;
        double var6 = player.getZ() - player.prevZ;
        return var2 * var2 + var4 * var4 + var6 * var6 > 25.0;
    }

    public void id_9140(float value, long now) {
        this.value = MathHelper.clamp(value, 0.0F, 1.0F);
        this.lastTime = now;
    }

    public void id_9141(AbstractClientPlayerEntity player, float waveStrength, float waveSpeed, float waveSmoothness) {
        int age = player.age;
        if (age != this.age) {
            int var6 = age - this.age;
            if (var6 > 0 && var6 <= 5 && !this.id_9139(player)) {
                System.arraycopy(this.id_9127, 0, this.id_9130, 0, 17);
                System.arraycopy(this.id_6578, 0, this.id_9131, 0, 17);
                double var7 = player.capeX - player.getX();
                double var9 = player.capeZ - player.getZ();
                float value = player.bodyYaw * 0.017453292F;
                double var12 = MathHelper.sin(value);
                double var14 = -MathHelper.cos(value);
                float var16 = (float)MathHelper.clamp((player.prevY - player.getY()) * 4.0, 0.0, 0.35);
                boolean sneaking = player.isSneaking();
                float var18 = sneaking && !this.sneaking ? 0.75F : 0.0F;
                float var19 = sneaking && !this.sneaking ? 0.25F : 0.0F;
                this.sneaking = sneaking;
                float var20 = MathHelper.clamp((float)(var7 * var12 + var9 * var14) * 0.55F + var16 + var18, -1.75F, 1.75F);
                double var21 = player.getY() - player.prevY;
                double var23 = var21 > 0.0 ? 1.15 : 2.25;
                float var25 = MathHelper.clamp((float)(var21 * var23) + var19, -1.0F, 0.55F);
                this.id_9127[0] = this.id_9127[0] + var20;
                this.id_6578[0] = this.id_6578[0] + var25;
                this.id_9128[0] = this.id_9127[0];
                this.id_9129[0] = this.id_6578[0];
                float var26 = MathHelper.clamp(0.72F - waveSmoothness * 0.01F, 0.52F, 0.68F);
                float var27 = Math.max(0.0F, waveStrength) * 0.0035F;
                float var28 = player.isSubmergedInWater() ? 0.045F : 0.14F;
                float var29 = age * Math.max(0.05F, waveSpeed) * 0.16F;
                float var30 = MathHelper.clamp(0.008F + waveSmoothness * 5.0E-4F, 0.0095F, 0.018F);

                for (int i = 1; i < 17; i++) {
                    float var32 = this.id_9127[i];
                    float var33 = this.id_6578[i];
                    float var34 = (var32 - this.id_9128[i]) * var26;
                    float var35 = (var33 - this.id_9129[i]) * var26;
                    float var36 = i / 16.0F;
                    float var37 = MathHelper.sin(var29 - i * 0.47F) * var27 * (0.25F + var36 * 0.75F);
                    float var38 = this.id_9127[0];
                    float var39 = this.id_6578[0] - i * 1.0F;
                    this.id_9128[i] = var32;
                    this.id_9129[i] = var33;
                    this.id_9127[i] = var32 + var34 + (var38 - var32) * var30 - var37;
                    this.id_6578[i] = var33 + var35 + (var39 - var33) * var30 * 0.5F - var28;
                }

                int var40 = MathHelper.clamp(Math.round(5.0F + waveSmoothness * 0.35F), 6, 12);
                float var41 = (float)Math.toRadians(MathHelper.clamp(9.0F - waveSmoothness * 0.25F, 4.0F, 8.0F));

                for (int i = 0; i < var40; i++) {
                    this.id_9142();
                    this.id_9143(var41);
                    this.id_1815();
                }

                this.id_9144();
                this.id_1815();
                if (!this.id_9145()) {
                    this.reset(age);
                } else {
                    this.age = age;
                }
            } else {
                this.reset(age);
            }
        }
    }

    private void id_9142() {
        int var1 = 0;
        int var2 = 0;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float value = 0.0F;
        float var6 = 0.0F;
        float var7 = 0.0F;
        float var8 = 0.0F;

        var1 = 1;
        while (!(var1 >= 17)) {
            var2 = var1 - 1;
            var3 = this.id_9127[var1] - this.id_9127[var2];
            var4 = this.id_6578[var1] - this.id_6578[var2];
            value = var3 * var3 + var4 * var4;
            if (!(value < 1.0E-8F)) {
                var6 = MathHelper.sqrt(value);
                var7 = (var6 - 1.0F) / var6;
                if (var2 != 0) {
                    var8 = var7 * 0.5F;
                    this.id_9127[var2] = this.id_9127[var2] + var3 * var8;
                    this.id_6578[var2] = this.id_6578[var2] + var4 * var8;
                    this.id_9127[var1] = this.id_9127[var1] - var3 * var8;
                    this.id_6578[var1] = this.id_6578[var1] - var4 * var8;
                } else {
                    this.id_9127[var1] = this.id_9127[var1] - var3 * var7;
                    this.id_6578[var1] = this.id_6578[var1] - var4 * var7;
                }
            } else {
                this.id_6578[var1] = this.id_6578[var2] - 1.0F;
            }

            var1++;
        }
    }

    private void id_9143(float var1) {
        int var2 = 0;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float value = 0.0F;

        block1: {
            var2 = 1;
            if (var2 < 16) {
                while (true) {
                    var3 = (float)Math.atan2(this.id_6578[var2] - this.id_6578[var2 - 1], this.id_9127[var2] - this.id_9127[var2 - 1]);
                    var4 = (float)Math.atan2(this.id_6578[var2 + 1] - this.id_6578[var2], this.id_9127[var2 + 1] - this.id_9127[var2]);
                    var5 = MathHelper.wrapDegrees((var4 - var3) * 57.295776F)
                        * 0.017453292F;
                    if (!(Math.abs(var5) <= var1)) {
                        value = var3 + Math.copySign(var1, var5);
                        this.id_9127[var2 + 1] = this.id_9127[var2] + MathHelper.cos(value) * 1.0F;
                        this.id_6578[var2 + 1] = this.id_6578[var2] + MathHelper.sin(value) * 1.0F;
                    }

                    var2++;
                    if (!(var2 < 16)) {
                        break block1;
                    }
                }
            }
        }
    }

    private void id_9144() {
        for (int i = 1; i < 17; i++) {
            int var2 = i - 1;
            float var3 = this.id_9127[i] - this.id_9127[var2];
            float var4 = this.id_6578[i] - this.id_6578[var2];
            float var5 = MathHelper.sqrt(var3 * var3 + var4 * var4);
            if (var5 < 1.0E-4F) {
                this.id_9127[i] = this.id_9127[var2];
                this.id_6578[i] = this.id_6578[var2] - 1.0F;
            } else {
                this.id_9127[i] = this.id_9127[var2] + var3 / var5 * 1.0F;
                this.id_6578[i] = this.id_6578[var2] + var4 / var5 * 1.0F;
            }
        }
    }

    private boolean id_9145() {
        int var1 = 0;
        boolean var2 = false;

        var1 = 0;
        loop1:
        while (true) {
            if (var1 >= 17) {
                var2 = true;
            } else if (!Float.isFinite(this.id_9127[var1])) {
                var2 = false;
            } else {
                if (Float.isFinite(this.id_6578[var1])) {
                    var1++;
                    continue loop1;
                }

                var2 = false;
            }

            return var2;
        }
    }

    private void reset(int age) {
        int var2 = 0;
        float var3 = 0.0F;

        var2 = 0;
        while (var2 < 17) {
            var3 = -var2;
            this.id_9127[var2] = 0.0F;
            this.id_9128[var2] = 0.0F;
            this.id_9130[var2] = 0.0F;
            this.id_6578[var2] = var3;
            this.id_9129[var2] = var3;
            this.id_9131[var2] = var3;
            var2++;
        }
        this.age = age;
        this.sneaking = false;
    }

    public float id_2904(int i) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            float var2 = MathHelper.lerp(this.value, this.id_9131[0], this.id_6578[0]);
            float var3 = MathHelper.lerp(this.value, this.id_9131[i], this.id_6578[i]);
            return (var2 - var3) / 16.0F;
        }
    }
}
