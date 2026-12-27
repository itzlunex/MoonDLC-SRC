package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;

public final class DashTrailEmitter {
    public final DashTrailParticle dashTrailParticle;
    public final int id_5723;
    public final List<DashSpark> list;
    public final long lastTime;
    public final boolean id_5725;
    public float id_5726;
    public float id_3959;
    public float id_3378;
    public float id_1691;
    public final DashTrailModule module;

    public DashTrailEmitter(DashTrailModule module, DashTrailParticle dashTrailParticle, boolean var3) {
        this.module = module;
        this.id_5723 = this.module.id_5729();
        this.list = new ArrayList();
        this.lastTime = System.currentTimeMillis();
        this.id_5726 = 0.0F;
        this.id_3959 = 1.0F;
        this.dashTrailParticle = dashTrailParticle;
        this.id_5725 = var3;
        this.id_5730();
    }

    public float getProgress() {
        return (float)(System.currentTimeMillis() - this.lastTime) / this.dashTrailParticle.i;
    }

    public Vec3d createPosition(float delta) {
        return new Vec3d(
            MathHelper.lerp(delta, this.dashTrailParticle.lx, this.dashTrailParticle.lx2),
            MathHelper.lerp(delta, this.dashTrailParticle.ly, this.dashTrailParticle.ly2),
            MathHelper.lerp(delta, this.dashTrailParticle.lz, this.dashTrailParticle.lz2)
        );
    }

    public void id_5738() {
        this.id_5726 = this.id_5726 + (this.id_3959 - this.id_5726) * 0.18F;
    }

    public void id_5739(DashTrailEmitter dashTrailEmitter) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (dashTrailEmitter != null && dashTrailEmitter.dashTrailParticle.id_5742 != this.dashTrailParticle.id_5742) {
            dashTrailEmitter = null;
        }

        this.dashTrailParticle.lx = this.dashTrailParticle.lx2;
        this.dashTrailParticle.ly = this.dashTrailParticle.ly2;
        this.dashTrailParticle.lz = this.dashTrailParticle.lz2;
        this.dashTrailParticle.id_4125 = (dashTrailEmitter != null ? dashTrailEmitter.dashTrailParticle.id_4125 : this.dashTrailParticle.id_4125) / 1.05;
        this.dashTrailParticle.lx2 = this.dashTrailParticle.lx2 + 5.0 * this.dashTrailParticle.id_4125;
        this.dashTrailParticle.id_5743 = (dashTrailEmitter != null ? dashTrailEmitter.dashTrailParticle.id_5743 : this.dashTrailParticle.id_5743) / 1.05;
        this.dashTrailParticle.ly2 = this.dashTrailParticle.ly2
            + 5.0
                * this.dashTrailParticle.id_5743
                / (this.dashTrailParticle.id_5743 < 0.0 ? 1.0 : 3.5);
        this.dashTrailParticle.Cls_440 = (dashTrailEmitter != null ? dashTrailEmitter.dashTrailParticle.Cls_440 : this.dashTrailParticle.Cls_440) / 1.05;
        this.dashTrailParticle.lz2 = this.dashTrailParticle.lz2 + 5.0 * this.dashTrailParticle.Cls_440;
        this.id_5730();
        if (this.id_5725) {
            if (this.getProgress() < 0.3F && this.module.random.nextInt(12) > 5) {
                int var2 = Math.max(1, Math.round((this.module.dashSegments.isEnabled() ? 1.0F : 2.0F) * this.module.sparkAmount.getValue()));

                for (int i = 0; i < var2; i++) {
                    this.list.add(new DashSpark(this.module));
                }
            }

            this.list.forEach(DashSpark::id_5745);
        }

        if (!this.id_5725) {
            this.list.clear();
        } else {
            this.list.removeIf(DashSpark::id_5746);
        }
    }

    private void id_5730() {
        double var1 = Math.sqrt(this.dashTrailParticle.id_4125 * this.dashTrailParticle.id_4125 + this.dashTrailParticle.Cls_440 * this.dashTrailParticle.Cls_440);
        if (var1 < 5.0E-4) {
            this.id_3378 = this.module.random.nextFloat() * 360.0F;
            this.id_1691 = ClientAccess.mc.gameRenderer != null ? ClientAccess.mc.gameRenderer.getCamera().getPitch() : 0.0F;
        } else {
            float var3 = this.module.id_5749(this.dashTrailParticle.id_4125, this.dashTrailParticle.Cls_440);
            this.id_3378 = var3 - 45.0F - 15.0F - (this.dashTrailParticle.id_1176 - this.dashTrailParticle.id_5750) * 3.0F;
            float var4 = this.module.id_5751(var3 + 26.3F, this.dashTrailParticle.id_5750);
            this.id_1691 = !(var4 < 10.0F) && !(var4 > 160.0F) ? (ClientAccess.mc.gameRenderer != null ? ClientAccess.mc.gameRenderer.getCamera().getPitch() : 0.0F) : -90.0F;
        }
    }
}
