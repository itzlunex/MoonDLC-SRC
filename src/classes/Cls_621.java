package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.function.ToDoubleFunction;
import java.util.stream.StreamSupport;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1429;
import net.minecraft.class_1531;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_746;

public class Cls_621 implements Cls_412 {
    private class_1309 id_9558;
    private Integer id_9559 = null;
    private static final int id_7333 = -383101889;
    private static final int id_1977 = 2130922863;

    public class_1309 id_7741(Cls_720 var1) {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            double var2 = id_9562(mc.field_1724).method_1033() * 2.0;
            double var4 = var1.id_4590 + Math.min(3.0, var2);
            if (var1.id_9563 && this.id_9559 != null) {
                if (mc.field_1687.method_8469(id_6501(this.id_9559)) instanceof class_1309 var7
                    && var7.method_5805()
                    && id_9564(this, var7, var1)
                    && id_2206(this, var7) <= var4
                    && this.id_3984(var7, var1.id_9565)
                    && (var1.id_9566 || mc.field_1724.method_6057(var7))) {
                    this.id_9558 = var7;
                    return this.id_9558;
                }

                this.id_9559 = null;
            }

            ArrayList<class_1309> var10 = new ArrayList<>(
                StreamSupport.<class_1297>stream(mc.field_1687.method_18112().spliterator(), false)
                    .filter(class_1309.class::isInstance)
                    .map(class_1309.class::cast)
                    .filter(e -> this.id_9567(var1, e))
                    .filter(e -> this.id_9568(var1.id_4590, e))
                    .filter(e -> this.id_7945(var1, e))
                    .filter(e -> id_7450(var1, e))
                    .toList()
            );
            if (var10.isEmpty()) {
                this.id_7698();
                return null;
            }

            var10.sort(this.id_9569(var1.Cls_639));
            this.id_9558 = (class_1309)var10.getFirst();
            if (var1.id_9563) {
                this.id_9559 = this.id_9558.method_5628();
            }

            return this.id_9558;
        } else {
            id_9570(this);
            return null;
        }
    }

    public void id_7698() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_9558 = null;
        this.id_9559 = null;
    }

    public boolean id_7746(class_1309 var1, Cls_720 var2) {
        if (var1 == mc.field_1724) {
            return false;
        }

        if (!id_9571(var1) || var1.method_6032() <= 0.0F) {
            return false;
        }

        if (var1.method_31481()) {
            return false;
        }

        if (var1 == mc.field_1724.method_49694()) {
            return false;
        }

        if (var1 instanceof class_1657 var3) {
            if (id_1424(var3)) {
                return false;
            }

            if (id_9572(var3)) {
                return false;
            }

            if (Cls_277.id_0149().id_0150(var3.method_5477().getString())) {
                return false;
            }

            if (!var2.id_9573) {
                return false;
            }

            if (!var2.id_3160 && var3.method_5767()) {
                return false;
            }

            if (!var2.id_5749 && this.id_9574(var3)) {
                return false;
            }
        } else if (var1 instanceof class_1429) {
            if (!var2.id_4967) {
                return false;
            }
        } else {
            if (!(var1 instanceof class_1308)) {
                if (var1 instanceof class_1531) {
                    return false;
                }

                return false;
            }

            if (!var2.Cls_620) {
                return false;
            }
        }

        return true;
    }

    private static String id_7416(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1771572838) + var5 ^ id_7333, 11) ^ var2 + id_1977);
        }

        return new String(var4);
    }

    private static double id_4727(class_1309 var0) {
        return var0.method_6096();
    }

    private static boolean id_1424(class_1657 var0) {
        return var0.method_7325();
    }

    private static Comparator<class_1309> id_9157(ToDoubleFunction<class_1309> var0) {
        return Comparator.comparingDouble(var0);
    }

    private static int id_6501(Integer var0) {
        return var0;
    }

    private static String[] l1ncq5i8h8l58h(String var0) {
        return var0.split("\u0002\u0010", -1);
    }

    private boolean id_9567(Cls_720 var1, class_1309 var2) {
        return this.id_7746(var2, var1);
    }

    private static boolean id_7450(Cls_720 var0, class_1309 var1) {
        return var0.id_9566 || mc.field_1724.method_6057(var1);
    }

    private boolean id_7945(Cls_720 var1, class_1309 var2) {
        return this.id_3984(var2, var1.id_9565);
    }

    private boolean id_9568(double var1, class_1309 var3) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.id_6158(var3) <= var1;
        }
    }

    private Comparator id_9569(String var1) {
        return switch (var1) {
            case "Health" -> Comparator.comparingDouble(Cls_621::id_9577).thenComparingDouble(Cls_621::id_3541);
            case "FOV" -> Comparator.comparingDouble(this::id_9578).thenComparingDouble(Cls_621::id_9579);
            case "Armor" -> Comparator.comparingDouble(Cls_621::id_4727).thenComparingDouble(Cls_621::id_6990);
            default -> id_9157(Cls_621::id_1922);
        };
    }

    private static double id_9577(class_1309 var0) {
        return var0.method_6032() + var0.method_6067();
    }

    private static double id_9579(class_1309 var0) {
        return mc.field_1724.method_5858(var0);
    }

    private static double id_3541(class_1309 var0) {
        return mc.field_1724.method_5858(var0);
    }

    private static double id_6990(class_1309 var0) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return var0.method_6032() + var0.method_6067();
        }
    }

    private double id_9578(class_1309 var1) {
        double var5 = 0.0;

        if (!id_9580()) {
            class_243 var2 = mc.field_1724.method_33571();
            class_243 var3 = mc.field_1724.method_5828(1.0F);
            class_243 var4 = id_9581(Cls_449.id_7808(var1), var2).method_1029();
            var5 = var3.method_1026(var4);
            return Math.acos(class_3532.method_15350(var5, -1.0, 1.0))
                * 57.29577951308232;
        } else {
            throw null;
        }
    }

    private double id_6158(class_1309 var1) {
        if (!Cls_834.id_0021()) {
            id_9583();
        }

        class_243 var2 = mc.field_1724.method_33571();
        class_238 var3 = id_7473(var1);
        class_243 var4 = new class_243(
            class_3532.method_15350(var2.field_1352, var3.field_1323, var3.field_1320),
            id_9584(var2.field_1351, var3.field_1322, var3.field_1325),
            class_3532.method_15350(var2.field_1350, var3.field_1321, var3.field_1324)
        );
        return id_6680(var4.method_1020(var2));
    }

    private static double id_1922(class_1309 var0) {
        return mc.field_1724.method_5858(var0);
    }

    private boolean id_9574(class_1657 var1) {
        for (class_1304 var5 : new class_1304[]{class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166}) {
            if (!Cls_375(id_9585(var1, var5))) {
                return false;
            }
        }

        return true;
    }

    private boolean id_3984(class_1309 var1, double var2) {
        return var2 >= 360.0
            ? true
            : id_9586(this, var1) <= id_9587(0.0, var2) * 0.5;
    }

    private static boolean id_9580() {
        return Cls_834.id_0025();
    }

    private static void id_9570(Cls_621 var0) {
        var0.id_7698();
    }

    private static double id_9584(double var0, double var2, double var4) {
        return class_3532.method_15350(var0, var2, var4);
    }

    private static boolean id_9564(Cls_621 var0, class_1309 var1, Cls_720 var2) {
        return var0.id_7746(var1, var2);
    }

    private static class_243 id_9581(class_243 var0, class_243 var1) {
        return var0.method_1020(var1);
    }

    private static class_243 id_9562(class_746 var0) {
        return var0.method_18798();
    }

    private static double id_6680(class_243 var0) {
        return var0.method_1033();
    }

    private static class_1799 id_9585(class_1657 var0, class_1304 var1) {
        return var0.method_6118(var1);
    }

    private static boolean Cls_375(class_1799 var0) {
        return var0.method_7960();
    }

    private static boolean id_9572(class_1657 var0) {
        return AntiBotModule.id_3137(var0);
    }

    private static class_238 id_7473(class_1309 var0) {
        return var0.method_5829();
    }

    private static double id_9586(Cls_621 var0, class_1309 var1) {
        return var0.id_9578(var1);
    }

    private static void id_9583() {
        Cls_834.id_0022();
    }

    private static double id_2206(Cls_621 var0, class_1309 var1) {
        return var0.id_6158(var1);
    }

    private static boolean id_9571(class_1309 var0) {
        return var0.method_5805();
    }

    private static double id_9587(double var0, double var2) {
        return Math.max(var0, var2);
    }

    public class_1309 id_9588() {
        return this.id_9558;
    }
}
