package us.m0vy.moondlc.m0vyguard;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

public class DashTrailParticle {
    public DashTrailParticle() {}

    public DashTrailParticle(DashTrailModule m, PlayerEntity p, Vec3d a, Vec3d b, float f1, DashTrailState c, float f2, int i) {
        ThreadLocalRandom rng = ThreadLocalRandom.current();
        double lx = a.x + (b.x - a.x) * f2 + rng.nextDouble(-0.25, 0.25);
        double ly = a.y + (b.y - a.y) * f2 + rng.nextDouble(0.1, 1.5);
        double lz = a.z + (b.z - a.z) * f2 + rng.nextDouble(-0.25, 0.25);

        this.lx = lx;
        this.lx2 = lx;
        this.ly = ly;
        this.ly2 = ly;
        this.lz = lz;
        this.lz2 = lz;

        this.id_4125 = rng.nextDouble(-0.02, 0.02);
        this.id_5743 = rng.nextDouble(0.0, 0.02);
        this.Cls_440 = rng.nextDouble(-0.02, 0.02);

        this.i = Math.max(400.0F, (float) i);
        this.id_1176 = p != null ? p.getYaw() : rng.nextFloat() * 360.0F;
        this.id_5750 = p != null ? p.getPitch() * 0.5F : rng.nextFloat(-30.0F, 30.0F);

        if (m != null && m.dashTrailTextures != null && !m.dashTrailTextures.isEmpty()) {
            this.holder.texture = m.dashTrailTextures.get(rng.nextInt(m.dashTrailTextures.size()));
        }
    }

    public Object id_5742;
    public double lx;
    public double lx2;
    public double ly2;
    public double lz2;
    public double ly;
    public double lz;
    public double id_4125;
    public double id_5743;
    public double Cls_440;
    public float i = 800.0F;
    public float id_1176;
    public float id_5750;
    public Holder holder = new Holder();

    public static class Holder {
        public DashTrailTexture texture;

        public DashTrailTexture getTexture() {
            return this.texture;
        }
    }
}
