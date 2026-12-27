package us.m0vy.moondlc.m0vyguard;

public enum Cls_388 {
    id_4819("Online"),
    id_5676("Near"),
    id_6713("Gm3"),
    id_6714("Vanish"),
    id_6715("Offline");

    private final String id_6716;
    private static final Cls_388[] id_6717 = $values();

    Cls_388(String var3) {
        this.id_6716 = var3;
    }

    private static Cls_388[] $values() {
        return new Cls_388[]{id_4819, id_5676, id_6713, id_6714, id_6715};
    }

    public String getLabel() {
        return this.id_6716;
    }

    private static String[] f486dg1navrh(String var0) {
        return var0.split("\u0002\u0016", -1);
    }
}
