package us.m0vy.moondlc.m0vyguard;

public enum Cls_425 implements Cls_290 {
    id_7190("SpeedModule change"),
    id_3637("Sunny"),
    id_1627("Rainy"),
    id_7191("Snowy"),
    id_7192("Thunder");

    private final String id_7193;
    private static final Cls_425[] Cls_114 = $values();

    @Override
    public String getName() {
        return this.id_7193;
    }

    Cls_425(String var3) {
        this.id_7193 = var3;
    }

    private static Cls_425[] $values() {
        return new Cls_425[]{id_7190, id_3637, id_1627, id_7191, id_7192};
    }

    private static String[] hklq070i1xs(String var0) {
        return var0.split("\u0007\u001c", -1);
    }

    private static String[] kd4znrj3(String var0) {
        return var0.split("\u0005\u0015", -1);
    }
}
