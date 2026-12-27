package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2693;
import net.minecraft.class_2877;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_7923;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Auto Web", category = ModuleCategory.id_2772, desc = "Automatically places webs on targets")
public class AutoWebModule extends Cls_178 {
    private static AutoWebModule id_9804 = new AutoWebModule();
    public final Cls_214 id_9479 = new Cls_214(this, "Legs").id_0305(true);
    public final Cls_214 Cls_678 = new Cls_214(this, "Head").id_0305(true);
    public final Cls_214 id_2736 = new Cls_214(this, "Surround").id_0305(false);
    public final Cls_214 id_7361 = new Cls_214(this, "Upper Surround").id_0305(false);
    public final Cls_214 id_9805 = new Cls_214(this, "Web Predict").id_0305(false);
    public final Cls_366 id_9806 = new Cls_366(this, "Predict Ticks", this::Cls_646)
        .id_0154(0.0F)
        .id_0155(10.0F)
        .id_0156(0.1F)
        .id_0157(2.0F);
    public final Cls_214 id_9476 = new Cls_214(this, "Integrate With Trap").id_0305(false);
    public final Cls_214 id_0189 = new Cls_214(this, "Auto Sign").id_0305(false);
    public boolean id_4317 = false;
    public final List<class_2338> id_7939 = new CopyOnWriteArrayList<>();
    private final Cls_255<Cls_024> id_9807 = new Cls_727(this);
    private final Cls_255<Cls_261> id_4958 = this::id_2799;
    private static final int id_2540 = -756450964;
    private static final int id_9808 = -6762184;

    private AutoWebModule() {
        List var1 = this.id_1382();
        var1.remove(this.id_3434);
        var1.remove(this.id_3435);
    }

    @Override
    public void nc() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_4317 = false;
        this.id_7939.clear();
        super.nc();
    }

    private int id_5467(double var1, boolean var3) {
        if (var3) {
            return var1 <= 0.3 ? 1 : 0;
        } else {
            return var1 >= 0.7 ? 1 : 0;
        }
    }

    private class_2338 id_9809(class_243 var1) {
        double var2 = id_9810(var1) - Math.floor(id_9811(var1)) > 0.8
            ? Math.floor(id_9254(var1)) + 1.0
            : Math.floor(id_9812(var1));
        return new class_2338(class_3532.method_15357(id_9813(var1)), (int)var2, id_2026(var1.method_10215()));
    }

    private class_2338 id_9814(class_2338 var1, double var2, double var4, double var6) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (id_9815(var1) < 0) {
            var2 = -var2;
        }

        if (var1.method_10264() < 0) {
            var4 = -var4;
        }

        if (var1.method_10260() < 0) {
            var6 = -var6;
        }

        return var1.method_10069((int)var2, (int)var4, (int)var6);
    }

    public class_1657 id_9816() {
        class_310 var1 = class_310.method_1551();
        if (var1.field_1724 != null && var1.field_1687 != null) {
            AuraModule var2 = AuraModule.id_4217();
            if (id_2514(var2) && var2.id_4673() instanceof class_1657 var3 && id_9817(var3)) {
                double var18 = var1.field_1724.method_5858(var3);
                double var6 = id_9818(this.id_3431) + 1.0;
                if (var18 <= var6 * var6) {
                    return var3;
                }
            }

            class_1657 var17 = null;
            double var19 = 180.0;
            double var20 = id_0301(this.id_3431) * id_7812(this.id_3431);

            for (class_1657 var9 : var1.field_1687.method_18456()) {
                if (var9 != var1.field_1724 && id_9817(var9)) {
                    double var10 = id_9819(var1.field_1724, var9);
                    if (var10 <= var20) {
                        double var12 = id_9820(var9);
                        if (var12 < var19) {
                            var19 = var12;
                            var17 = var9;
                        }
                    }
                }
            }

            return var17;
        } else {
            return null;
        }
    }

    private int id_6535(double var1) {
        int var8 = var1 >= 0.7
            ? 1
            : (var1 <= 0.3 ? -1 : 0);
        if (Cls_834.id_0661() == 0) {
            var8 ^= 60627;
        }

        return var8;
    }

    private static class_2338 id_9821(class_243 var0) {
        double var1 = id_9822(var0) - Math.floor(var0.method_10214());
        int var3 = var1 > 0.8
            ? (int)Math.floor(Cls_718(var0)) + 1
            : (int)Math.floor(var0.method_10214());
        return new class_2338((int)Math.floor(id_4100(var0)), var3, (int)Math.floor(id_9823(var0)));
    }

    public static AutoWebModule id_5046() {
        return id_9804;
    }

    private void id_2799(Cls_261 var1) {
        if (this.id_0007() && this.id_0189.id_0179()) {
            class_310 var2 = class_310.method_1551();
            if (var2.field_1724 != null && var2.field_1687 != null) {
                if (var1.id_1704() instanceof class_2693 var3) {
                    class_2338 var8 = var3.method_11677();
                    if (this.id_7939.contains(var8)) {
                        this.id_7939.remove(var8);
                        var2.field_1724.field_3944.method_52787(new class_2877(var8, true, "§bMoondlc", "§cDestroy", "", ""));
                        var1.id_4322();
                    }
                }
            }
        }
    }

    private static boolean id_7926(class_310 var0, class_2338 var1) {
        return var0.field_1687.method_8320(var1).method_45474();
    }

    private static boolean id_9824(class_310 var0, class_2338 var1) {
        return var0.field_1687.method_8320(var1).method_45474();
    }

    public static boolean id_9825() {
        if (!id_9804.id_0007()) {
            return false;
        }

        class_1657 var0 = id_9804.id_9816();
        if (var0 == null) {
            return false;
        }

        ArrayList<class_2338> var1 = new ArrayList<>();
        ArrayList<class_2338> var2 = new ArrayList<>();
        id_9804.id_9826(var0, var1, var2);
        class_310 var3 = class_310.method_1551();
        if (var3.field_1687 == null) {
            return false;
        }

        List<class_2338> var4 = var1.stream().distinct().filter(varP -> id_9824(var3, varP)).collect(Collectors.toList());
        List<class_2338> var5 = var2.stream().distinct().filter(varP -> id_7926(var3, varP)).collect(Collectors.toList());
        List<class_2338> var6 = id_9804.id_9827(var0, var4);
        List<class_2338> var7 = id_9804.id_9827(var0, var5);
        return !var6.isEmpty() || !var7.isEmpty();
    }

    private List<class_2338> id_9828(class_243 var1) {
        ArrayList<class_2338> var2 = new ArrayList<>();
        double var3 = var1.method_10216() - Math.floor(var1.method_10216());
        double var5 = var1.method_10215() - Math.floor(var1.method_10215());
        int var7 = this.id_6535(var3);
        int var8 = this.id_6535(var5);
        class_2338 var9 = this.id_9809(var1);
        var2.add(var9);

        for (int var10 = 0; var10 <= Math.abs(var7); var10++) {
            for (int var11 = 0; var11 <= Math.abs(var8); var11++) {
                int var12 = var10 * var7;
                int var13 = var11 * var8;
                var2.add(var9.method_10069(var12, 0, var13));
            }
        }

        return var2.stream().distinct().toList();
    }

    public void id_9826(class_1657 var1, List<class_2338> var2, List<class_2338> var3) {
        class_310 var4 = class_310.method_1551();
        if (var4.field_1724 != null && var4.field_1687 != null) {
            class_243 var5 = var1.method_19538();
            boolean var6 = this.id_4434(var1);
            if (var1 != var4.field_1724 && this.id_9805.id_0179() && !var6) {
                var5 = id_1508.id_6502(var1, this.id_9806.id_0175());
            }

            ArrayList<class_2338> var7 = new ArrayList<>();
            ArrayList<class_2338> var8 = new ArrayList<>();
            if (this.id_9476.id_0179()) {
                var7.addAll(this.id_9828(var5));
                var8.addAll(this.id_7617(var5));
            } else {
                class_2338 var9 = id_9821(var5);
                var7.add(var9);
                var8.add(var9.method_10095());
                var8.add(var9.method_10072());
                var8.add(var9.method_10078());
                var8.add(var9.method_10067());
            }

            boolean var12 = this.id_0189.id_0179() && this.id_9829() != -1;
            if (var12) {
                for (class_2338 var11 : var7) {
                    var3.add(var11.method_10084());
                }
            } else if (this.Cls_678.id_0179()) {
                for (class_2338 var15 : var7) {
                    var2.add(var15.method_10084());
                }
            }

            if (this.id_9479.id_0179()) {
                var2.addAll(var7);
            }

            if (this.id_2736.id_0179()) {
                var2.addAll(var8);
            }

            if (this.id_7361.id_0179()) {
                for (class_2338 var16 : var8) {
                    var2.add(var16.method_10084());
                }
            }
        }
    }

    private boolean id_4434(class_1657 var1) {
        class_310 var2 = id_9830();
        if (var2.field_1687 == null) {
            return false;
        }

        class_238 var3 = id_5625(var1);
        class_2338 var4 = var1.method_24515();

        for (int var5 = id_9831(var4) - 1; var5 <= id_9832(var4) + 1; var5++) {
            for (int var6 = id_9833(var4) - 1; var6 <= id_9834(var4) + 2; var6++) {
                for (int var7 = id_3988(var4) - 1; var7 <= id_9835(var4) + 1; var7++) {
                    class_2338 var8 = new class_2338(var5, var6, var7);
                    if (var3.method_994(new class_238(var8)) && var2.field_1687.method_8320(var8).method_26204() == class_2246.field_10343) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private List id_7617(class_243 var1) {
        class_2338 var2 = class_2338.method_49637(var1.method_10216(), var1.method_10214(), var1.method_10215());
        ArrayList var3 = new ArrayList();
        double var4 = Math.abs(var1.method_10216()) - Math.floor(Math.abs(var1.method_10216()));
        double var6 = Math.abs(var1.method_10215()) - Math.floor(Math.abs(var1.method_10215()));
        int var8 = this.id_5467(var4, false);
        int var9 = this.id_5467(var4, true);
        int var10 = this.id_5467(var6, false);
        int var11 = this.id_5467(var6, true);

        for (int var12 = 1; var12 < var8 + 1; var12++) {
            var3.add(this.id_9814(var2, var12, 0.0, 1 + var10));
            var3.add(this.id_9814(var2, var12, 0.0, -(1 + var11)));
        }

        for (int var13 = 0; var13 <= var9; var13++) {
            var3.add(this.id_9814(var2, -var13, 0.0, 1 + var10));
            var3.add(this.id_9814(var2, -var13, 0.0, -(1 + var11)));
        }

        for (int var14 = 1; var14 < var10 + 1; var14++) {
            var3.add(this.id_9814(var2, 1 + var8, 0.0, var14));
            var3.add(this.id_9814(var2, -(1 + var9), 0.0, var14));
        }

        for (int var15 = 0; var15 <= var11; var15++) {
            var3.add(this.id_9814(var2, 1 + var8, 0.0, -var15));
            var3.add(this.id_9814(var2, -(1 + var9), 0.0, -var15));
        }

        return var3.stream().distinct().toList();
    }

    private static double id_9254(class_243 var0) {
        return var0.method_10214();
    }

    private static int id_9815(class_2338 var0) {
        return var0.method_10263();
    }

    public static boolean id_4451() {
        return id_9804 != null && id_9804.id_0007() && id_9804.id_4317;
    }

    private boolean Cls_646() {
        return !this.id_9805.id_0179();
    }

    private static boolean id_9817(class_1657 var0) {
        if (!var0.method_5805() || var0.method_7325()) {
            int var4 = 0;
            if (Cls_834.id_0661() == 0) {
                var4 = 0 ^ '\uC5FE';
            }

            return var4 != 0;
        } else {
            return AntiBotModule.id_3137(var0) ? false : !Cls_617(Moondlc.getInstance()).id_0177(var0.method_5477().getString());
        }
    }

    private static double id_9820(class_1657 var0) {
        class_310 var1 = class_310.method_1551();
        if (var1.field_1724 == null) {
            return 360.0;
        }

        class_243 var2 = var1.field_1724.method_33571();
        double var3 = var0.method_23317() - var2.field_1352;
        double var5 = var0.method_23318() + var0.method_5829().method_17940() / 2.0 - var2.field_1351;
        double var7 = var0.method_23321() - var2.field_1350;
        double var9 = Math.sqrt(var3 * var3 + var7 * var7);
        float var11 = (float)Math.toDegrees(Math.atan2(var7, var3)) - 90.0F;
        float var12 = (float)(-Math.toDegrees(Math.atan2(var5, var9)));
        float var13 = Math.abs(id_9836(var1.field_1724.method_36454() - var11));
        float var14 = Math.abs(var1.field_1724.method_36455() - var12);
        return Math.sqrt(var13 * var13 + var14 * var14);
    }

    private static float id_9836(float var0) {
        float var1 = 0.0F;

        var1 = var0 % 360.0F;
        if (var1 >= 180.0F) {
            var1 -= 360.0F;
        }

        if (var1 < -180.0F) {
            var1 += 360.0F;
        }

        return var1;
    }

    public List<class_2338> id_9827(class_1657 var1, List<class_2338> var2) {
        class_310 var3 = id_9837();
        if (var3.field_1724 != null && var3.field_1687 != null) {
            AutoTrapModule var4 = AutoTrapModule.id_4671();
            if (var4.id_0007() && !var4.id_3433.id_0179()) {
                List<class_2338> var5 = (List<class_2338>)id_1756(var4, var1);
                if (var5.isEmpty()) {
                    return var2;
                }

                ArrayList<class_2338> var6 = new ArrayList<>();
                class_243 var7 = id_9838(var3.field_1724);

                for (class_2338 var9 : var2) {
                    boolean var10 = false;

                    for (class_2338 var12 : var5) {
                        if (id_9839(id_9840(var3.field_1687, var12)) && this.id_9841(var7, var12.method_46558(), var9)) {
                            var10 = true;
                            break;
                        }
                    }

                    if (!var10) {
                        var6.add(var9);
                    }
                }

                return var6;
            } else {
                return var2;
            }
        } else {
            return var2;
        }
    }

    public int id_9829() {
        class_310 var1 = class_310.method_1551();
        if (var1.field_1724 == null) {
            return -1;
        }

        for (int var2 = 0; var2 < 9; var2++) {
            class_1799 var3 = var1.field_1724.method_31548().method_5438(var2);
            if (!var3.method_7960()) {
                class_1792 var4 = var3.method_7909();
                String var5 = class_7923.field_41178.method_10221(var4).method_12832();
                if (var5.contains("sign") && !var5.contains("hanging")) {
                    return var2;
                }
            }
        }

        return -1;
    }

    private static int id_9831(class_2338 var0) {
        return var0.method_10263();
    }

    private static double id_9811(class_243 var0) {
        return var0.method_10214();
    }

    private static Cls_769 Cls_617(Moondlc var0) {
        return var0.getFriendManager();
    }

    private static List id_1756(AutoTrapModule var0, class_1657 var1) {
        return var0.id_9842(var1);
    }

    private static String id_9843(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -2086731972) + var5 ^ id_2540, 17) ^ var2 + id_9808);
        }

        return new String(var4);
    }

    private static int id_9833(class_2338 var0) {
        return var0.method_10264();
    }

    private static int id_2026(double var0) {
        return class_3532.method_15357(var0);
    }

    private static boolean id_2514(AuraModule var0) {
        return var0.id_0007();
    }

    private static int id_9834(class_2338 var0) {
        return var0.method_10264();
    }

    private static double Cls_718(class_243 var0) {
        return var0.method_10214();
    }

    private static double id_9823(class_243 var0) {
        return var0.method_10215();
    }

    private static float id_0301(Cls_366 var0) {
        return var0.id_0175();
    }

    private static double id_9812(class_243 var0) {
        return var0.method_10214();
    }

    private static String id_0537(String var0, int var1, int var2, int var3) {
        return id_9843(var0, var1, var2, var3);
    }

    private static class_2680 id_9840(class_638 var0, class_2338 var1) {
        return var0.method_8320(var1);
    }

    private static class_310 id_9837() {
        return class_310.method_1551();
    }

    private static double id_4100(class_243 var0) {
        return var0.method_10216();
    }

    private static class_243 id_9838(class_746 var0) {
        return var0.method_33571();
    }

    private static String[] kosg76zbsi(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static float id_7812(Cls_366 var0) {
        return var0.id_0175();
    }

    private static class_238 id_5625(class_1657 var0) {
        return var0.method_5829();
    }

    private static boolean id_9839(class_2680 var0) {
        return var0.method_45474();
    }

    private static int id_9832(class_2338 var0) {
        return var0.method_10263();
    }

    private static double id_9813(class_243 var0) {
        return var0.method_10216();
    }

    private static double id_9819(class_746 var0, class_1297 var1) {
        return var0.method_5858(var1);
    }

    private static int id_3988(class_2338 var0) {
        return var0.method_10260();
    }

    private static class_310 id_9830() {
        return class_310.method_1551();
    }

    private static String[] id_1027(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private boolean id_9841(class_243 var1, class_243 var2, class_2338 var3) {
        double var4 = var2.field_1352 - var1.field_1352;
        double var6 = var2.field_1351 - var1.field_1351;
        double var8 = var2.field_1350 - var1.field_1350;
        double var10 = var1.method_1022(var2);
        int var12 = (int)Math.ceil(var10 * 10.0);

        for (int var13 = 0; var13 <= var12; var13++) {
            double var14 = (double)var13 / var12;
            double var16 = var1.field_1352 + var4 * var14;
            double var18 = var1.field_1351 + var6 * var14;
            double var20 = var1.field_1350 + var8 * var14;
            if (Math.floor(var16) == var3.method_10263() && Math.floor(var18) == var3.method_10264() && Math.floor(var20) == var3.method_10260()) {
                return true;
            }
        }

        return false;
    }

    private static float id_9818(Cls_366 var0) {
        return var0.id_0175();
    }

    private static double id_9810(class_243 var0) {
        return var0.method_10214();
    }

    private static double id_9822(class_243 var0) {
        return var0.method_10214();
    }

    private static int id_9835(class_2338 var0) {
        return var0.method_10260();
    }
}
