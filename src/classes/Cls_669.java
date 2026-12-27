package us.m0vy.moondlc.m0vyguard;

public enum Cls_669 {
    id_2369(0),
    id_10026(1),
    id_10027(2),
    id_1345(3),
    id_10028(4),
    id_10029(5),
    id_1598(6);

    private final int id_0426;
    private static final Cls_669[] id_7167 = $values();

    Cls_669(int var3) {
        this.id_0426 = var3;
    }

    private static Cls_669[] $values() {
        return new Cls_669[]{id_2369, id_10026, id_10027, id_1345, id_10028, id_10029, id_1598};
    }

    public static Cls_669 fromButtonIndex(int var0) {
        for (Cls_669 var4 : values()) {
            if (var4.getButtonIndex() == var0) {
                return var4;
            }
        }

        return id_2369;
    }

    public int getButtonIndex() {
        return this.id_0426;
    }
}
