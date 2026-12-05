package us.m0vy.moondlc.m0vyguard;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1657;
import net.minecraft.class_243;

public class id_5722 {
    public id_5722() {}

    public id_5722(DashTrailModule m, class_1657 p, class_243 a, class_243 b, float f1, id_11296 c, float f2, int i) {
        ThreadLocalRandom rng = ThreadLocalRandom.current();
        double lx = a.field_1352 + (b.field_1352 - a.field_1352) * f2 + rng.nextDouble(-0.25, 0.25);
        double ly = a.field_1351 + (b.field_1351 - a.field_1351) * f2 + rng.nextDouble(0.1, 1.5);
        double lz = a.field_1350 + (b.field_1350 - a.field_1350) * f2 + rng.nextDouble(-0.25, 0.25);

        this.id_5734 = lx;
        this.id_5735 = lx;
        this.Cls_547 = ly;
        this.id_5736 = ly;
        this.Cls_039 = lz;
        this.id_5737 = lz;

        this.id_4125 = rng.nextDouble(-0.02, 0.02);
        this.id_5743 = rng.nextDouble(0.0, 0.02);
        this.Cls_440 = rng.nextDouble(-0.02, 0.02);

        this.id_5732 = Math.max(400.0F, (float) i);
        this.id_1176 = p != null ? p.method_36454() : rng.nextFloat() * 360.0F;
        this.id_5750 = p != null ? p.method_36455() * 0.5F : rng.nextFloat(-30.0F, 30.0F);

        if (m != null && m.id_0159 != null && !m.id_0159.isEmpty()) {
            this.id_4066.texture = m.id_0159.get(rng.nextInt(m.id_0159.size()));
        }
    }

    public Object id_5742;
    public double id_5734;
    public double id_5735;
    public double id_5736;
    public double id_5737;
    public double Cls_547;
    public double Cls_039;
    public double id_4125;
    public double id_5743;
    public double Cls_440;
    public float id_5732 = 800.0F;
    public float id_1176;
    public float id_5750;
    public Holder id_4066 = new Holder();

    public static class Holder {
        public Cls_383 texture;

        public Cls_383 id_11307() {
            return this.texture;
        }
    }
}
