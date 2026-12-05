package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_2596;
import net.minecraft.class_310;
import net.minecraft.class_7204;

public interface Cls_595 {
    class_310 mc = class_310.method_1551();

    static void id_5786(class_310 var0) {
        if (var0 != null && mc != var0) {
            Cls_077.id_1546(var0);
        }
    }

    static class_310 id_0065() {
        class_310 var0 = mc;
        return var0 != null ? var0 : class_310.method_1551();
    }

    default void HUDModule(class_7204 var1) {
        Cls_430.id_7299(var1);
    }

    default void id_9350(class_7204 var1) {
        Cls_430.id_3510(var1);
    }

    default void id_9351(class_2596 var1) {
        Cls_430.Cls_598(var1);
    }

    default void HitboxModule(class_2596 var1) {
        Cls_430.Cls_187(var1);
    }

    default void Cls_660(String var1) {
        id_0142.id_0143(var1);
    }
}
