package us.m0vy.moondlc.m0vyguard;

public enum Cls_084 {
    Cls_685(5),
    id_1720(4),
    id_1721(3),
    id_1722(2),
    id_0640(1),
    id_1723(0),
    id_0594(-1),
    id_1724(-2);

    private final int id_1725;
    private static final Cls_084[] id_1726 = $values();

    Cls_084(int var3) {
        this.id_1725 = var3;
    }

    public int getPriority() {
        return this.id_1725;
    }

    private static Cls_084[] $values() {
        Cls_084[] var3 = new Cls_084[8];
        var3[0] = Cls_685;
        var3[1] = id_1720;
        var3[2] = id_1721;
        var3[3] = id_1722;
        var3[4] = id_0640;
        var3[5] = id_1723;
        var3[6] = id_0594;
        var3[7] = id_1724;
        return var3;
    }
}
