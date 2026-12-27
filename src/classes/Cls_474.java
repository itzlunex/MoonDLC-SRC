package us.m0vy.moondlc.m0vyguard;

public enum Cls_474 {
    id_8213("en_us"),
    Cls_259("ru_ru"),
    id_8214("uk_ua"),
    id_6067("pl_pl");

    private final String id_3828;
    private static final Cls_474[] id_8215 = $values();

    Cls_474(String var3) {
        this.id_3828 = var3;
    }

    private static Cls_474[] $values() {
        return new Cls_474[]{id_8213, Cls_259, id_8214, id_6067};
    }

    public String getCode() {
        return this.id_3828;
    }

    private static String[] xlcowj51nni4jo(String var0) {
        return var0.split("\u0003\u0013", -1);
    }
}
