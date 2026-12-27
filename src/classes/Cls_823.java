package us.m0vy.moondlc.m0vyguard;

public enum Cls_823 implements Cls_290 {
    id_9917("SpeedModule change"),
    id_10542("Dawn"),
    id_11609("Day"),
    id_5242("Noon"),
    id_4273("Dusk"),
    id_9036("Night"),
    id_11610("Mid Night");

    private final String id_11611;
    private static final Cls_823[] id_9591 = $values();

    @Override
    public String getName() {
        return this.id_11611;
    }

    Cls_823(String var3) {
        this.id_11611 = var3;
    }

    private static Cls_823[] $values() {
        Cls_823[] var3 = new Cls_823[7];
        var3[0] = id_9917;
        var3[1] = id_10542;
        var3[2] = id_11609;
        var3[3] = id_5242;
        var3[4] = id_4273;
        var3[5] = id_9036;
        var3[6] = id_11610;
        return var3;
    }
}
