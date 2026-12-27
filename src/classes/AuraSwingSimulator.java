package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;

public class AuraSwingSimulator implements ClientAccess {
    private int id_0008;
    private int missThreshold = 40;
    private int id_0010 = 35;
    private boolean id_0011;
    private long lastTime;
    private long id_0013 = 350L;
    private int id_0014;
    private float id_0015;
    private float id_0016;

    public void reset() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.id_0008 = 0;
        this.id_0011 = false;
        this.id_0014 = 0;
        this.id_0015 = 0.0F;
        this.id_0016 = 0.0F;
        this.randomizeThreshold();
    }

    public RotationAngles computeRotation(RotationAngles b2) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (!this.id_0011) {
            return b2;
        }

        long var2 = System.currentTimeMillis() - this.lastTime;
        float var4 = Math.min(1.0F, (float)var2 / (float)this.id_0013);
        float var5 = (float)Math.sin(var4 * 3.141592653589793);
        float yaw = b2.getYaw() + this.id_0015 * var5;
        float pitch = Math.max(
            -90.0F, Math.min(90.0F, b2.getPitch() + this.id_0016 * var5)
        );
        return new RotationAngles(yaw, pitch);
    }

    public void updateMissThreshold(int missThreshold) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.missThreshold = Math.max(10, missThreshold);
        if (this.id_0010 == 35 || this.id_0010 < 10) {
            this.randomizeThreshold();
        }
    }

    public void id_0033() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.id_0008++;
    }

    public boolean id_0034() {
        return this.id_0011;
    }

    public void Cls_263() {
        if (!this.id_0011 && this.id_0008 >= this.id_0010) {
            this.id_0011 = true;
            this.lastTime = System.currentTimeMillis();
            this.id_0008 = 0;
            this.id_0014 = 0;
            this.randomizeThreshold();
            float var1 = Math.random() < 0.5 ? -1.0F : 1.0F;
            float var2 = Math.random() < 0.5 ? -1.0F : 1.0F;
            this.id_0015 = var1 * (2.2F + (float)(Math.random() * 2.3));
            this.id_0016 = var2 * (1.2F + (float)(Math.random() * 1.8));
        }

        if (this.id_0011) {
            long var3 = System.currentTimeMillis() - this.lastTime;
            if (mc.player != null && this.id_0014 == 0 && var3 >= 60L) {
                mc.player.swingHand(Hand.MAIN_HAND);
                this.id_0014++;
            }

            if (var3 >= this.id_0013) {
                this.id_0011 = false;
                this.id_0015 = 0.0F;
                this.id_0016 = 0.0F;
            }
        }
    }

    public void id_0041(long var1) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.id_0013 = Math.max(100L, var1);
    }

    private void randomizeThreshold() {
        int var1 = Math.max(2, this.missThreshold / 5);
        this.id_0010 = this.missThreshold
            + (int)((Math.random() - 0.5) * 2.0 * var1);
    }
}
