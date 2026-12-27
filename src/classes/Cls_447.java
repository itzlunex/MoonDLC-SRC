package us.m0vy.moondlc.m0vyguard;

public class Cls_447 {
    private long id_2144;

    public Cls_447() {
        this.id_0237();
    }

    public boolean Cls_363(long var1) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return System.currentTimeMillis() - var1 >= this.id_2144;
        }
    }

    public void id_0237() {
        this.id_2144 = System.currentTimeMillis();
    }

    public long id_7796() {
        return System.currentTimeMillis() - this.id_2144;
    }

    public void id_3862(long var1) {
        this.id_2144 = var1;
    }

    public long id_3041() {
        return this.id_2144;
    }
}
