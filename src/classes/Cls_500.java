package us.m0vy.moondlc.m0vyguard;

import java.util.function.Predicate;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;

public abstract class Cls_500 implements Cls_412 {
    public boolean id_3379(Predicate var1) {
        return var1.test(this.Cls_184());
    }

    public class_1792 id_8401() {
        return id_7539(this.Cls_184());
    }

    public boolean id_3381() {
        return this.Cls_184().method_7960();
    }

    public abstract int Cls_649();

    public abstract class_1799 Cls_184();

    public int id_8402() {
        return mc.field_1724 != null && mc.field_1724.field_7512 != null ? mc.field_1724.field_7512.field_7763 : 0;
    }

    public void id_6967() {
    }

    private static boolean id_1490() {
        return Cls_834.id_0021();
    }

    private static String[] id_8404(String var0) {
        return var0.split("\u0006\u0016", -1);
    }

    private static class_1792 id_7539(class_1799 var0) {
        return var0.method_7909();
    }

    public boolean Cls_539(class_1792 var1) {
        if (!id_1490()) {
            Cls_834.id_0022();
        }

        return id_8405(this).method_7909() == var1;
    }

    public void id_8406() {
        if (mc.field_1761 != null) {
            mc.field_1761.method_2906(id_8407(this), this.Cls_649(), 0, class_1713.field_7790, mc.field_1724);
        }
    }

    public void id_8408(Cls_500 var1) {
    }

    private static int id_8407(Cls_500 var0) {
        return var0.id_8402();
    }

    private static class_1799 id_8405(Cls_500 var0) {
        return var0.Cls_184();
    }

    private static String[] fm7pxewxtuf0y(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
