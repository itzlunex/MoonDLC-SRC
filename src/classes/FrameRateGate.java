package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.MinecraftClient;

public class FrameRateGate {
    private long lastTime;
    private int id_4899;
    private final boolean id_4092;
    private int id_0428 = 0;
    private long id_6397 = 0L;

    public FrameRateGate(boolean var1) {
        this.lastTime = System.nanoTime();
        this.id_4092 = var1;
        this.id_4899 = 0;
    }

    public void id_7335(int var1, FrameTask... frameTasks) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (this.id_0428 != var1) {
            this.id_6397 = 1000000000L / var1;
            this.id_0428 = var1;
        }

        long now = System.nanoTime();
        long var5 = now - this.lastTime;
        this.id_4899 = this.id_4899 + (int)(var5 / this.id_6397);
        this.lastTime = this.lastTime + this.id_4899 * this.id_6397;

        for (this.id_4899 = Math.min(this.id_4899, this.id_4092 ? Math.min(this.id_0428, MinecraftClient.getInstance().getCurrentFps()) : this.id_0428); this.id_4899 > 0; this.id_4899--) {
            for (FrameTask frameTask : frameTasks) {
                frameTask.execute();
            }
        }
    }
}
