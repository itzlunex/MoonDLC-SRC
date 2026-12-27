package us.m0vy.moondlc.m0vyguard;

public class Cls_429 implements Cls_412 {
    private long id_7285;
    private int id_7286;
    private final boolean Cls_093;
    private int id_7287 = 0;
    private long id_7288 = 0L;

    public Cls_429(boolean var1) {
        this.id_7285 = System.nanoTime();
        this.Cls_093 = var1;
        this.id_7286 = 0;
    }

    public void id_7289(int var1, Cls_223... var2) {
        if (this.id_7287 != var1) {
            this.id_7288 = 1000000000L / var1;
            this.id_7287 = var1;
        }

        long var3 = System.nanoTime();
        long var5 = var3 - this.id_7285;
        this.id_7286 = this.id_7286 + (int)(var5 / this.id_7288);
        this.id_7285 = this.id_7285 + this.id_7286 * this.id_7288;

        for (this.id_7286 = Math.min(this.id_7286, this.Cls_093 ? Math.min(this.id_7287, mc.getCurrentFps()) : this.id_7287); this.id_7286 > 0; this.id_7286--) {
            for (Cls_223 var10 : var2) {
                var10.id_4539();
            }
        }
    }
}
