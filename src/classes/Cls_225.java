package us.m0vy.moondlc.m0vyguard;

public enum Cls_225 {
    id_4545(Cls_043.id_1001),
    id_4546(Cls_043.id_1001),
    id_4547(Cls_043.id_1001),
    Cls_455(Cls_043.id_1001),
    id_4548(Cls_043.id_1001),
    id_4549(Cls_043.id_1002),
    id_4550(Cls_043.id_1002),
    id_4551(Cls_043.id_1002),
    id_4552(Cls_043.id_1002),
    id_4553(Cls_043.id_1002),
    id_4554(Cls_043.id_1001);

    private final Cls_043 Cls_430;
    public final float id_1160;
    private static final Cls_225[] id_4372 = $values();

    Cls_225(Cls_043 var3) {
        this.Cls_430 = var3;
        this.id_1160 = var3.id_1006;
        var3.id_1006 = var3.id_1006 + var3.getStep();
    }

    private static Cls_225[] $values() {
        return new Cls_225[]{id_4545, id_4546, id_4547, Cls_455, id_4548, id_4549, id_4550, id_4551, id_4552, id_4553, id_4554};
    }

    public Cls_043 getTexture() {
        return this.Cls_430;
    }

    public float getX() {
        return this.id_1160;
    }

    private static String[] r9k90mqz(String var0) {
        return var0.split("\u0003\u001f", -1);
    }
}
