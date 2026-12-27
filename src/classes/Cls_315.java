package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class Cls_315 {
    public final id_5722 id_3269;
    public final int id_5723;
    public final List<id_5363> id_4210;
    public final long id_5724;
    public final boolean id_5725;
    public float id_5726;
    public float id_3959;
    public float id_3378;
    public float id_1691;
    public final DashTrailModule id_5727;

    public Cls_315(DashTrailModule var1, id_5722 var2, boolean var3) {
        this.id_5727 = var1;
        this.id_5723 = this.id_5727.id_5729();
        this.id_4210 = new ArrayList();
        this.id_5724 = System.currentTimeMillis();
        this.id_5726 = 0.0F;
        this.id_3959 = 1.0F;
        this.id_3269 = var2;
        this.id_5725 = var3;
        this.id_5730();
    }

    private static int id_1432(int var0) {
        return Integer.reverse(var0);
    }

    public float id_5731() {
        return (float)(System.currentTimeMillis() - this.id_5724) / this.id_3269.id_5732;
    }

    public class_243 id_5733(float var1) {
        return new class_243(
            class_3532.method_16436(var1, this.id_3269.id_5734, this.id_3269.id_5735),
            class_3532.method_16436(var1, this.id_3269.Cls_547, this.id_3269.id_5736),
            class_3532.method_16436(var1, this.id_3269.Cls_039, this.id_3269.id_5737)
        );
    }

    public void id_5738() {
        this.id_5726 = this.id_5726 + (this.id_3959 - this.id_5726) * 0.18F;
    }

    public void id_5739(Cls_315 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var1 != null && var1.id_3269.id_5742 != this.id_3269.id_5742) {
            var1 = null;
        }

        this.id_3269.id_5734 = this.id_3269.id_5735;
        this.id_3269.Cls_547 = this.id_3269.id_5736;
        this.id_3269.Cls_039 = this.id_3269.id_5737;
        this.id_3269.id_4125 = (var1 != null ? var1.id_3269.id_4125 : this.id_3269.id_4125) / 1.05;
        this.id_3269.id_5735 = this.id_3269.id_5735 + 5.0 * this.id_3269.id_4125;
        this.id_3269.id_5743 = (var1 != null ? var1.id_3269.id_5743 : this.id_3269.id_5743) / 1.05;
        this.id_3269.id_5736 = this.id_3269.id_5736
            + 5.0
                * this.id_3269.id_5743
                / (this.id_3269.id_5743 < 0.0 ? 1.0 : 3.5);
        this.id_3269.Cls_440 = (var1 != null ? var1.id_3269.Cls_440 : this.id_3269.Cls_440) / 1.05;
        this.id_3269.id_5737 = this.id_3269.id_5737 + 5.0 * this.id_3269.Cls_440;
        this.id_5730();
        if (this.id_5725) {
            if (this.id_5731() < 0.3F && ClickPearlModule(this.id_5727.id_0089, id_1432(1422766802) ^ 1263383334) > 5) {
                int var2 = Math.max(1, Math.round((this.id_5727.id_4822.id_0179() ? 1.0F : 2.0F) * this.id_5727.id_5744.id_0175()));

                for (int var3 = 0; var3 < var2; var3++) {
                    this.id_4210.add(new id_5363(this.id_5727));
                }
            }

            this.id_4210.forEach(id_5363::id_5745);
        }

        if (!this.id_5725) {
            this.id_4210.clear();
        } else {
            this.id_4210.removeIf(id_5363::id_5746);
        }
    }

    private void id_5730() {
        double var1 = Math.sqrt(this.id_3269.id_4125 * this.id_3269.id_4125 + this.id_3269.Cls_440 * this.id_3269.Cls_440);
        if (var1 < 5.0E-4) {
            this.id_3378 = this.id_5727.id_0089.nextFloat() * 360.0F;
            this.id_1691 = Cls_412.mc.field_1773 != null ? Cls_412.mc.field_1773.method_19418().method_19329() : 0.0F;
        } else {
            float var3 = this.id_5727.id_5749(this.id_3269.id_4125, this.id_3269.Cls_440);
            this.id_3378 = var3 - 45.0F - 15.0F - (this.id_3269.id_1176 - this.id_3269.id_5750) * 3.0F;
            float var4 = this.id_5727.id_5751(var3 + 26.3F, this.id_3269.id_5750);
            this.id_1691 = !(var4 < 10.0F) && !(var4 > 160.0F) ? (Cls_412.mc.field_1773 != null ? Cls_412.mc.field_1773.method_19418().method_19329() : 0.0F) : -90.0F;
        }
    }

    private static int ClickPearlModule(Random var0, int var1) {
        return var0.nextInt(var1);
    }

    private static String[] id_5748(String var0) {
        return var0.split("\u0007\u000e", -1);
    }
}
