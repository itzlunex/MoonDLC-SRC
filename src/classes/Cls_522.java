package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.Vec3d;

public final class Cls_522 {
    public final List id_7308;
    private final Cls_740 id_8553;
    private int[] id_8554;
    private int id_6423;
    private int id_8555;
    private int id_7898;
    private boolean id_5466;
    public final LineGlyphsModule id_3099;

    public Cls_522(LineGlyphsModule var1, int[] var2, int var3) {
        this.id_3099 = var1;
        this.id_7308 = new ArrayList();
        this.id_8553 = new Cls_740(600L, 0.0F, Cls_546.id_5484);
        this.id_7308.add(var2);
        this.id_8554 = var1.id_7771();
        this.id_6423 = var3;
        this.id_8553.id_3293(0.0F);
    }

    private static boolean id_8558(Cls_740 var0) {
        return var0.id_8559();
    }

    public boolean id_7787() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return this.id_6423 == 0 && this.id_8553.id_0228() < 0.01 && id_8558(this.id_8553);
    }

    public List id_7788(float var1) {
        ArrayList var2 = new ArrayList();

        for (int var3 = 0; var3 < this.id_7308.size(); var3++) {
            int[] var4 = (int[])this.id_7308.get(var3);
            double var5 = var4[0];
            double var7 = var4[1];
            double var9 = var4[2];
            if (var3 == this.id_7308.size() - 1 && this.id_7308.size() >= 2) {
                int[] var11 = (int[])this.id_7308.get(var3 - 1);
                float var12 = this.id_7898 > 0 ? Math.max(0.0F, Math.min(1.0F, 1.0F - (float)this.id_8555 / this.id_7898)) : 1.0F;
                var12 = Math.max(var12, var1);
                var5 = Cls_169(this, var11[0], var5, var12);
                var7 = this.id_8561(var11[1], var7, var12);
                var9 = this.id_8561(var11[2], var9, var12);
            }

            var2.add(new Vec3d(var5, var7, var9));
        }

        return var2;
    }

    public float id_7780() {
        return this.id_8553.id_0228();
    }

    public void Cls_073() {
        this.id_8553.id_0255(this.id_5466 ? 0.0F : 1.0F);
        if (this.id_6423 == 0) {
            if (!this.id_5466) {
                this.id_5466 = true;
                this.id_8553.id_0252(400L);
                this.id_8553.id_0254(Cls_546.id_8001);
            }
        } else if (this.id_8555 > 0) {
            this.id_8555 = this.id_8555 - (this.id_3099.id_7761.id_0179() ? 1 : 2);
            if (this.id_8555 < 0) {
                this.id_8555 = 0;
            }
        } else {
            this.id_8554 = this.id_3099.id_7791(this.id_8554);
            this.id_7898 = this.id_8555 = this.id_3099.id_6598.nextInt(0, 3);
            this.id_7308.add(this.id_3099.id_1664((int[])this.id_7308.getLast(), this.id_8554, Math.max(1, this.id_8555)));
            this.id_6423--;
        }
    }

    private double id_8561(double var1, double var3, float var5) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return var1 + (var3 - var1) * var5;
        }
    }

    private static double Cls_169(Cls_522 var0, double var1, double var3, float var5) {
        return var0.id_8561(var1, var3, var5);
    }

    private static String[] kt7wm1wrg4nc(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
