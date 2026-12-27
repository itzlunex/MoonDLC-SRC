package us.m0vy.moondlc.m0vyguard;

public enum Cls_402 {
    id_0232(0),
    id_5396(1),
    id_0843(2),
    id_6994(3),
    id_6995(4),
    id_6996(5),
    id_6997(6);

    private final int id_6998;
    private static final Cls_402[] id_1847 = $values();

    Cls_402(int var3) {
        this.id_6998 = var3;
    }

    private static Cls_402[] $values() {
        Cls_402[] var2 = new Cls_402[7];
        var2[0] = id_0232;
        var2[1] = id_5396;
        var2[2] = id_0843;
        var2[3] = id_6994;
        var2[4] = id_6995;
        var2[5] = id_6996;
        var2[6] = id_6997;
        return var2;
    }

    public static Cls_402 fromButtonIndex(int var0) {
        for (Cls_402 var4 : values()) {
            if (var4.getButtonIndex() == var0) {
                return var4;
            }
        }

        return id_0232;
    }

    public int getButtonIndex() {
        return this.id_6998;
    }

    private static String[] hhsof2uzcx(String var0) {
        return var0.split("\u0001\u000f", -1);
    }

    private static String[] u3skld3g(String var0) {
        return var0.split("\u0002\u0012", -1);
    }
}
