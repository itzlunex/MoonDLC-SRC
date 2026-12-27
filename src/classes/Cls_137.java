package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Identifier;

public enum Cls_137 {
    id_2752(Identifier.of("moondlc", "images/particles/star.png")),
    Cls_739(Identifier.of("moondlc", "images/particles/heart.png")),
    id_2753(Identifier.of("moondlc", "images/particles/bloom.png")),
    id_2754(Identifier.of("moondlc", "images/particles/snowflake.png")),
    id_2755(Identifier.of("moondlc", "images/particles/spark.png")),
    id_2756(Identifier.of("moondlc", "images/particles/rhombus.png")),
    id_0737(Identifier.of("moondlc", "images/particles/glow.png"));

    public final Identifier id_2757;
    private static final Cls_137[] id_2758 = $values();

    Cls_137(Identifier var3) {
        this.id_2757 = var3;
    }

    private static Cls_137[] $values() {
        Cls_137[] var3 = new Cls_137[7];
        var3[0] = id_2752;
        var3[1] = Cls_739;
        var3[2] = id_2753;
        var3[3] = id_2754;
        var3[4] = id_2755;
        var3[5] = id_2756;
        var3[6] = id_0737;
        return var3;
    }

    private static String[] z5d4alsbgo1o(String var0) {
        return var0.split("\b\u001c", -1);
    }
}
