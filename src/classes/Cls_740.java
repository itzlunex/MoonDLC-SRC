package us.m0vy.moondlc.m0vyguard;

public class Cls_740 {
    private long id_10741;
    private float id_10742;
    private Cls_546 id_10743;
    private long id_2975;
    private float id_10744;
    private float id_10139;
    private boolean id_9548;
    private boolean id_4284;

    public Cls_740(long var1, float var3, Cls_546 var4) {
        this.id_10741 = var1;
        this.id_10743 = var4;
        this.id_10742 = var3;
        this.id_10744 = var3;
        this.id_10139 = var3;
        this.id_9548 = true;
    }

    public Cls_740(long var1, Cls_546 var3) {
        this(var1, 0.0F, var3);
    }

    public float id_0228() {
        return this.id_10742;
    }

    public void id_3293(float var1) {
        this.id_10742 = var1;
        this.id_10744 = var1;
        this.id_10139 = var1;
        this.id_9548 = true;
    }

    public void id_0240(boolean var1) {
        this.id_0255(var1 ? 1.0F : 0.0F);
    }

    public float id_0255(float var1) {
        long var2 = System.currentTimeMillis();
        if (var1 != this.id_10139) {
            this.id_10744 = this.id_10742;
            this.id_10139 = var1;
            this.id_2975 = var2;
            this.id_9548 = false;
        }

        long var4 = var2 - this.id_2975;
        if (var4 >= this.id_10741) {
            this.id_10742 = this.id_10139;
            this.id_9548 = true;
            return this.id_10742;
        } else {
            float var6 = (float)var4 / (float)this.id_10741;
            float var7 = this.id_10743.ease(var6, 0.0F, 1.0F, 1.0F);
            this.id_10742 = this.id_10744 + (this.id_10139 - this.id_10744) * var7;
            return this.id_10742;
        }
    }

    private static String[] jktswal8y(String var0) {
        return var0.split("\u0005\u0016", -1);
    }

    public boolean id_8559() {
        return this.id_9548;
    }

    public long id_2066() {
        return this.id_10741;
    }

    public Cls_546 id_10745() {
        return this.id_10743;
    }

    public void id_10746() {
        this.id_0182(0.0F);
    }

    public long id_10747() {
        return this.id_2975;
    }

    public void id_7840(float var1) {
        this.id_10744 = var1;
    }

    public void id_10748(boolean var1) {
        this.id_9548 = var1;
    }

    public void id_9559(boolean var1) {
        this.id_4284 = var1;
    }

    public boolean id_8310() {
        return this.id_4284;
    }

    public float id_8667() {
        return this.id_10139;
    }

    public void id_0254(Cls_546 var1) {
        this.id_10743 = var1;
    }

    public void id_10599(long var1) {
        this.id_2975 = var1;
    }

    public void id_0182(float var1) {
        this.id_10742 = var1;
        this.id_10744 = var1;
        this.id_10139 = var1;
        this.id_9548 = true;
    }

    public float id_10749() {
        return this.id_10744;
    }

    public void id_10750() {
        if (this.id_4284) {
            this.id_0255(1.0F);
        } else {
            this.id_0255(0.0F);
        }

        if (this.id_10742 == 1.0F) {
            this.id_4284 = false;
        } else if (this.id_10742 == 0.0F) {
            this.id_4284 = true;
        }
    }

    public void id_10751(float var1) {
        this.id_10139 = var1;
    }

    public void id_0252(long var1) {
        this.id_10741 = var1;
    }
}
