package us.m0vy.moondlc.m0vyguard;

import java.util.List;

public class Cls_168 {
    protected final Cls_259 id_3271;
    protected final Cls_259 id_3272;
    protected final Cls_259 id_3273;
    protected final Cls_259 id_3274;

    protected Cls_168(Cls_259 var1, Cls_259 var2, Cls_259 var3, Cls_259 var4) {
        this.id_3271 = var1;
        this.id_3272 = var2;
        this.id_3273 = var3;
        this.id_3274 = var4;
    }

    public Cls_168 id_3275() {
        return this;
    }

    public Cls_168 Cls_573(float var1) {
        return new Cls_168(this.id_3271.id_0724(var1), this.id_3272.id_0724(var1), this.id_3273.id_0724(var1), this.id_3274.id_0724(var1));
    }

    public Cls_259 id_3276() {
        return this.id_3273;
    }

    public Cls_259 id_3277() {
        return this.id_3274;
    }

    public static Cls_168 id_3278(Cls_259 var0, Cls_259 var1, Cls_259 var2, Cls_259 var3) {
        return new Cls_168(var0, var1, var2, var3);
    }

    public Cls_259 id_3279() {
        return this.id_3272;
    }

    public static Cls_168 id_3280(List var0) {
        return new Cls_168((Cls_259)var0.get(0), (Cls_259)var0.get(1), (Cls_259)var0.get(2), (Cls_259)var0.get(3));
    }

    public Cls_259 id_3281() {
        return this.id_3271;
    }
}
