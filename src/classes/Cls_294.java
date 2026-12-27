package us.m0vy.moondlc.m0vyguard;

public enum Cls_294 {
    id_5517(-2),
    id_5518(0),
    id_5519(2),
    id_3497(5),
    id_5520(4),
    id_5521(6);

    private final int id_5522;
    private static final Cls_294[] id_5523 = $values();

    Cls_294(int var3) {
        this.id_5522 = var3;
    }

    public int getPriority() {
        return this.id_5522;
    }

    private static Cls_294[] $values() {
        Cls_294[] var2 = new Cls_294[6];
        var2[0] = id_5517;
        var2[1] = id_5518;
        var2[2] = id_5519;
        var2[3] = id_3497;
        var2[4] = id_5520;
        var2[5] = id_5521;
        return var2;
    }

    private static String[] rnu6uuwuf(String var0) {
        return var0.split("\u0001\u001a", -1);
    }
}
