package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.MinecraftClient;

public class Cls_456 {
    private long id_7085;
    private int id_4899;
    private final boolean id_4092;
    private int id_0428 = 0;
    private long id_6397 = 0L;

    public Cls_456(boolean var1) {
        this.id_7085 = System.nanoTime();
        this.id_4092 = var1;
        this.id_4899 = 0;
    }

    public void id_7335(int var1, Cls_702... var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (this.id_0428 != var1) {
            this.id_6397 = (1000000000L) / var1;
            this.id_0428 = var1;
        }

        long var3 = System.nanoTime();
        long var5 = var3 - this.id_7085;
        this.id_4899 = this.id_4899 + (int)(var5 / this.id_6397);
        this.id_7085 = this.id_7085 + this.id_4899 * this.id_6397;

        for (this.id_4899 = Math.min(this.id_4899, this.id_4092 ? Math.min(this.id_0428, MinecraftClient.getInstance().getCurrentFps()) : this.id_0428); this.id_4899 > 0; this.id_4899--) {
            for (Cls_702 var10 : var2) {
                var10.execute();
            }
        }
    }
}
