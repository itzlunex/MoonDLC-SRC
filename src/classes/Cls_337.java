package us.m0vy.moondlc.m0vyguard;

public final class Cls_337 extends Cls_375 {
    private final Cls_019 id_6049;
    private final Cls_658 id_0776;

    public Cls_337(Cls_019 var1, Cls_658 var2) {
        super(var2.getName(), var2.id_0525());
        this.id_6049 = var1;
        this.id_0776 = var2;
    }

    @Override
    public void id_5896(boolean var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var1 != this.id_0776.id_0525()) {
            this.id_0776.id_6050();
        }

        super.id_5896(var1);
    }

    public void id_6051() {
        super.id_5896(this.id_0776.id_0525());
    }

    @Override
    public boolean Cls_128() {
        return this.id_0776.id_0525();
    }

    @Override
    public void id_6053() {
        this.id_0776.id_6050();
        this.id_6051();
    }
}
