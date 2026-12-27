package us.m0vy.moondlc.m0vyguard;

import java.util.concurrent.CopyOnWriteArrayList;
import us.movy.moondlc.Moondlc;

public class Cls_176 {
    public float id_3347;
    public float id_3348;
    public float id_3349;
    public float id_3350;
    public float id_3351;
    public float id_3352;
    public float id_3353;
    public float id_1907;
    public float id_3354;
    public Cls_349 id_3355;
    public float id_1961;
    public long id_3356;
    public final CopyOnWriteArrayList Cls_417;
    public final CometsModule id_3357;

    public Cls_176(CometsModule var1, float var2, float var3, float var4, float var5, float var6, float var7, Cls_349 var8, float var9) {
        this.id_3357 = var1;
        this.Cls_417 = new CopyOnWriteArrayList();
        this.id_3347 = var2;
        this.id_3348 = var3;
        this.id_3349 = var4;
        this.id_3350 = var2;
        this.id_3351 = var3;
        this.id_3352 = var4;
        this.id_3353 = var5;
        this.id_1907 = var6;
        this.id_3354 = var7;
        this.id_3355 = var8;
        this.id_1961 = var9;
        this.id_3356 = System.currentTimeMillis();
    }

    public float id_3362() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return (float)(System.currentTimeMillis() - this.id_3356) / (this.id_1961 * 1000.0F);
        }
    }

    public void Cls_722() {
        try {
            this.Cls_417.add(new float[]{this.id_3347, this.id_3348, this.id_3349});
            int var1 = (int)this.id_3357.Cls_444.id_1840();

            while (this.Cls_417.size() > var1) {
                this.Cls_417.remove(0);
            }

            this.id_3350 = this.id_3347;
            this.id_3351 = this.id_3348;
            this.id_3352 = this.id_3349;
            this.id_3347 = this.id_3347 + this.id_3353;
            this.id_3348 = this.id_3348 + this.id_1907;
            this.id_3349 = this.id_3349 + this.id_3354;
        } catch (Exception var2) {
            Moondlc.id_0872.error("Error updating Comet", var2);
        }
    }

    public boolean id_3363() {
        return System.currentTimeMillis() - this.id_3356 > (long)(this.id_1961 * 1000.0F);
    }

    private static String[] h26s5tp6wiraz(String var0) {
        return var0.split("\u0006\u000e", -1);
    }
}
