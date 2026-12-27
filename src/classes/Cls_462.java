package us.m0vy.moondlc.m0vyguard;

public class Cls_462 {
    private long id_7905;
    private float id_7906;
    private Cls_195 id_7907;
    private long id_7908;
    private float id_4497;
    private float id_3343;
    private boolean id_7909;
    private boolean id_7910;

    public Cls_462(long var1, float var3, Cls_195 var4) {
        this.id_7905 = var1;
        this.id_7907 = var4;
        this.id_7906 = var3;
        this.id_4497 = var3;
        this.id_3343 = var3;
        this.id_7909 = true;
    }

    public Cls_462(long var1, Cls_195 var3) {
        this(var1, 0.0F, var3);
    }

    public void id_7635(boolean var1) {
        this.id_7909 = (boolean)var1;
    }

    public void id_2737(float var1) {
        if (Cls_834.id_0021()) {
            this.id_7906 = var1;
            this.id_4497 = var1;
            this.id_3343 = var1;
            this.id_7909 = true;
            return;
        }

        Cls_834.id_0022();
        throw null;
    }

    public boolean id_0588() {
        return this.id_7910;
    }

    public float id_3182() {
        return this.id_4497;
    }

    public long id_0468() {
        return this.id_7905;
    }

    public void id_3998(boolean var1) {
        this.id_2730(var1 ? 1.0F : 0.0F);
    }

    public float id_2732() {
        return this.id_7906;
    }

    public float id_2730(float var1) {
        long var2 = System.currentTimeMillis();
        if (var1 != this.id_3343) {
            this.id_4497 = this.id_7906;
            this.id_3343 = var1;
            this.id_7908 = var2;
            this.id_7909 = false;
        }

        long var4 = var2 - this.id_7908;
        if (var4 >= this.id_7905) {
            this.id_7906 = this.id_3343;
            this.id_7909 = true;
            return this.id_7906;
        } else {
            float var6 = (float)var4 / (float)this.id_7905;
            float var7 = this.id_7907.ease(var6, 0.0F, 1.0F, 1.0F);
            this.id_7906 = this.id_4497 + (this.id_3343 - this.id_4497) * var7;
            return this.id_7906;
        }
    }

    public void id_7913() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (this.id_7910) {
            this.id_2730(1.0F);
        } else {
            this.id_2730(0.0F);
        }

        if (this.id_7906 == 1.0F) {
            this.id_7910 = false;
        } else if (this.id_7906 == 0.0F) {
            this.id_7910 = true;
        }
    }

    public void id_7914(float var1) {
        this.id_7906 = var1;
        this.id_4497 = var1;
        this.id_3343 = var1;
        this.id_7909 = true;
    }

    public void id_7915() {
        this.id_7914(0.0F);
    }

    public Cls_195 id_7916() {
        return this.id_7907;
    }

    public void id_7917(Cls_195 var1) {
        this.id_7907 = var1;
    }

    public void id_7918(long var1) {
        this.id_7908 = var1;
    }

    public void id_7919(float var1) {
        this.id_4497 = var1;
    }

    public float id_7920() {
        return this.id_3343;
    }

    public void id_7921(long var1) {
        this.id_7905 = var1;
    }

    public void id_7922(float var1) {
        this.id_3343 = var1;
    }

    public void id_7923(boolean var1) {
        this.id_7910 = var1;
    }

    public boolean id_6788() {
        return this.id_7909;
    }

    public long id_7582() {
        return this.id_7908;
    }

    private static String[] x0pqemdwxf0u(String var0) {
        return var0.split("\u0007\u0010", -1);
    }
}
