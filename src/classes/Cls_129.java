package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1109;
import net.minecraft.class_1113;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3419;
import net.minecraft.class_1113.class_1114;
import us.movy.moondlc.Moondlc;

public class Cls_129 extends class_1109 {
    private final String id_2668;

    public Cls_129(String var1, float var2) {
        super(
            class_2960.method_60654(Moondlc.id_2669 + ":" + var1),
            class_3419.field_15250,
            var2,
            1.0F,
            class_1113.method_43221(),
            false,
            0,
            class_1114.field_5478,
            0.0,
            0.0,
            0.0,
            true
        );
        this.id_2668 = var1;
    }

    public Cls_129(String var1, float var2, float var3) {
        super(
            class_2960.method_60654(Moondlc.id_2669 + ":" + var1),
            class_3419.field_15250,
            var2,
            var3,
            class_1113.method_43221(),
            false,
            0,
            class_1114.field_5478,
            0.0,
            0.0,
            0.0,
            true
        );
        this.id_2668 = var1;
    }

    public String getFileName() {
        return this.id_2668;
    }

    public void play(float var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        lk4zqrh1oeqe().method_1483().method_4873(new Cls_129(this.id_2668, var1));
    }

    public void play(float var1, float var2) {
        wxgca9dgt4().method_1483().method_4873(new Cls_129(this.id_2668, var1, var2));
    }

    private static class_310 lk4zqrh1oeqe() {
        return class_310.method_1551();
    }

    private static class_310 wxgca9dgt4() {
        return class_310.method_1551();
    }
}
