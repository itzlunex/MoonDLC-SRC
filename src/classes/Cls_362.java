package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_4587;
import net.minecraft.class_630;

public final class Cls_362 {
    public final List Cls_808 = new ArrayList(10);
    public class_4587 id_6357;
    public boolean id_3921;

    public void id_2610(class_4587 var1) {
        this.id_6357 = var1;
        this.id_3921 = true;
        var1.method_22903();
    }

    public void NoDesyncModule(class_630 var1, float var2) {
        if (var1 != null) {
            this.Cls_808.add(new id_6359(var1, var1.field_37938, var1.field_37939, var1.field_37940));
            var1.field_37938 *= var2;
            var1.field_37939 *= var2;
            var1.field_37940 *= var2;
            return;
        }
    }

    public static Cls_362 id_6360() {
        return new Cls_362();
    }

    public void id_6363() {
        int var1 = 0;

        var1 = this.Cls_808.size() - 1;
        while (!(var1 < 0)) {
            ((id_6359)this.Cls_808.get(var1)).restore();
            var1--;
        }
        this.Cls_808.clear();
        if (this.id_3921) {
            if (this.id_6357 != null) {
                this.id_6357.method_22909();
            }
        }

        this.id_6357 = null;
        this.id_3921 = false;
    }

    private static String[] id_6362(String var0) {
        return var0.split("\u0001\u001d", -1);
    }
}
