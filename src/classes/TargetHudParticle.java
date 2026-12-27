package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.MathHelper;

public final class TargetHudParticle {
    public float id_3522;
    public float id_3523;
    public float id_0057;
    public float id_2699;
    public final float id_3524;
    public final float id_3525;
    public final boolean nextBoolean;
    public float id_3527;

    public TargetHudParticle(float var1, float var2, float var3, float var4, float var5, float var6, boolean nextBoolean) {
        this.id_3522 = var1;
        this.id_3523 = var2;
        this.id_0057 = var3;
        this.id_2699 = var4;
        this.id_3524 = var5;
        this.id_3525 = var6;
        this.nextBoolean = nextBoolean;
    }

    public boolean id_3528() {
        return this.id_3527 >= this.id_3525;
    }

    public float id_3529() {
        return MathHelper.clamp(this.id_3527 / this.id_3525, 0.0F, 1.0F);
    }

    public void id_3530(float deltaTime) {
        this.id_3527 += deltaTime;
        this.id_3522 = this.id_3522 + this.id_0057 * deltaTime;
        this.id_3523 = this.id_3523 + this.id_2699 * deltaTime;
        this.id_0057 = this.id_0057 * Math.max(0.0F, 1.0F - 3.2F * deltaTime);
        this.id_2699 = this.id_2699 * Math.max(0.0F, 1.0F - 3.2F * deltaTime);
        this.id_2699 += 8.0F * deltaTime;
    }

    public void id_3531(float var1, float var2) {
        this.id_3522 += var1;
        this.id_3523 += var2;
    }
}
