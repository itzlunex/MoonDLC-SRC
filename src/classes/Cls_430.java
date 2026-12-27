package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_2596;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_7204;
import net.minecraft.class_746;
import us.movy.moondlc.mixin.accessors.ClientPlayerInteractionManagerAccessor;

public class Cls_430 {
    private static boolean id_1359;
    public static boolean id_7290;

    private static class_746 id_7291() {
        return Cls_470.id_6019();
    }

    private static class_310 id_7292() {
        return class_310.method_1551();
    }

    private static class_746 id_7294() {
        return id_7291();
    }

    private static class_746 id_7295() {
        return id_7294();
    }

    private static class_746 id_7296() {
        return id_7294();
    }

    private static class_746 id_1442() {
        return id_7294();
    }

    public static boolean id_7297() {
        return id_1359;
    }

    // $VF: Could not resugar all assert statements!
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    public static void Cls_187(class_2596 var0) {
        if (!id_7290) {
            if (id_1442() == null) {
                throw new AssertionError();
            }
        }

        id_7298(id_7295().field_3944, var0);
    }

    public static void id_7299(class_7204 var0) {
        try {
            id_1359 = true;
            id_3510(var0);
        } finally {
            id_1359 = false;
        }
    }

    public static void Cls_598(class_2596 var0) {
        try {
            id_1359 = true;
            id_7300(var0);
        } finally {
            id_1359 = false;
        }
    }

    // $VF: Could not resugar all assert statements!
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    public static void id_3510(class_7204 var0) {
        if (!id_7290) {
            if (id_7294() == null) {
                throw new AssertionError();
            }
        }

        ((ClientPlayerInteractionManagerAccessor)id_7292().field_1761).invokeSendSequencedPacket(id_7296().field_17892, var0);
    }

    private static void id_7298(class_634 var0, class_2596 var1) {
        var0.method_52787(var1);
    }

    private static void id_7300(class_2596 var0) {
        Cls_187(var0);
    }
}
