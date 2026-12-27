package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1657;
import net.minecraft.class_310;

public class Cls_689 implements Cls_255<Cls_024> {
    public final AutoTrapModule id_4490;

    public Cls_689(AutoTrapModule var1) {
        this.id_4490 = var1;
    }

    @Override
    public int getPriority() {
        return id_10294(536870915, 5);
    }

    public void onEvent(Cls_024 var1) {
        class_310 var2 = class_310.method_1551();
        this.id_4490.id_4616 = false;
        if (var2.field_1724 != null && var2.field_1687 != null) {
            long var3 = var2.field_1687.method_8510();
            if (var3 < this.id_4490.id_3452) {
                this.id_4490.id_3452 = 0L;
            }

            if (!((float)(var3 - this.id_4490.id_3452) < this.id_4490.id_0914.id_0175())) {
                if (!AutoWebModule.id_9825()) {
                    class_1657 var5 = this.id_4490.id_4672();
                    if (var5 != null) {
                        this.id_4490.id_4616 = this.id_4490.id_10038(var5);
                    }
                }
            }
        }
    }

    private static int id_10294(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }
}
