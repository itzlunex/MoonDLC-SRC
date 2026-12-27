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

    private static void id_2915() {
        Cls_834.id_0022();
    }

    public void id_7335(int var1, Cls_702... var2) {
        if (!Cls_834.id_0021()) {
            id_2915();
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

        for (this.id_4899 = id_2347(this.id_4899, this.id_4092 ? Math.min(this.id_0428, id_7896(MinecraftClient.getInstance())) : this.id_0428); this.id_4899 > 0; this.id_4899--) {
            for (Cls_702 var10 : var2) {
                var10.execute();
            }
        }
    }

    private static int id_7896(MinecraftClient var0) {
        return var0.getCurrentFps();
    }

    private static String[] id_7895(String var0) {
        return var0.split("\u0007\u0014", -1);
    }

    private static int id_2347(int var0, int var1) {
        return Math.min(var0, var1);
    }
}
