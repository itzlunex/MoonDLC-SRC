package us.m0vy.moondlc.m0vyguard;

public class FrameLimiter implements ClientAccess {
    private long lastTime;
    private int id_7286;
    private final boolean Cls_093;
    private int id_7287 = 0;
    private long id_7288 = 0L;

    public FrameLimiter(boolean var1) {
        this.lastTime = System.nanoTime();
        this.Cls_093 = var1;
        this.id_7286 = 0;
    }

    public void id_7289(int var1, FrameCallback... frameCallbacks) {
        if (this.id_7287 != var1) {
            this.id_7288 = 1000000000L / var1;
            this.id_7287 = var1;
        }

        long now = System.nanoTime();
        long var5 = now - this.lastTime;
        this.id_7286 = this.id_7286 + (int)(var5 / this.id_7288);
        this.lastTime = this.lastTime + this.id_7286 * this.id_7288;

        for (this.id_7286 = Math.min(this.id_7286, this.Cls_093 ? Math.min(this.id_7287, mc.getCurrentFps()) : this.id_7287); this.id_7286 > 0; this.id_7286--) {
            for (FrameCallback frameCallback : frameCallbacks) {
                frameCallback.id_4539();
            }
        }
    }
}
