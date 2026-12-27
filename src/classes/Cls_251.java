package us.m0vy.moondlc.m0vyguard;

public final class Cls_251 extends Cls_207 {
    private final Cls_208 id_0530;

    public Cls_251(Cls_208 var1, Cls_015 var2) {
        super(var1.getName(), id_5113(var1));
        this.id_0530 = var1;
        this.id_2242(var2::visible);
    }

    @Override
    public void id_4144(int var1) {
        if (this.id_0530 != null) {
            this.id_0530.id_4152(new Cls_349(
                    var1 >> (16) & 255,
                    var1 >> 8 & 255,
                    var1 & (255),
                    var1 >> 24 & 255
                ));
        }

        super.id_4144(var1);
    }

    public void id_5115() {
        super.id_2339(id_5113(this.id_0530));
    }

    @Override
    public void id_2339(Cls_259 var1) {
        if (this.id_0530 != null) {
            if (var1 != null) {
                this.id_0530.id_4152(new Cls_349(var1.id_4873(), var1.id_4102(), var1.id_5117(), var1.id_5121()));
            }
        }

        super.id_2339(var1);
    }

    private static Cls_259 id_5113(Cls_208 var0) {
        Cls_349 var1 = var0.id_0337();
        return new Cls_259(var1 == null ? -1 : var1.Cls_623());
    }
}
