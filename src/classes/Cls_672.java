package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.class_1657;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2478;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_746;

public abstract class Cls_672 extends Cls_178 {
    public final Cls_350 id_2827 = new Cls_350(this, "Blocks").id_3436(class_2246.field_10540);
    public final Cls_214 id_10031 = new Cls_214(this, "Only Standing").id_0305(true);
    public final Cls_575 id_10032 = new Cls_575(this, "Trap Mode");
    public final Cls_743 id_10033 = new Cls_743(this.id_10032, "Full");
    public final Cls_743 id_5447 = new Cls_743(this.id_10032, "Legs");
    public final Cls_743 id_10034 = new Cls_743(this.id_10032, "Head");
    public final Cls_214 id_2289 = new Cls_214(this, "Trap Predict").id_0305(false);
    public final Cls_366 id_2639 = new Cls_366(this, "Predict Ticks", this::Cls_646)
        .id_0154(0.0F)
        .id_0155(10.0F)
        .id_0156(0.1F)
        .id_0157(2.0F);
    public final Cls_214 id_3012 = new Cls_214(this, "Predict Sort", this::id_3399).id_0305(true);
    private static final int id_8985 = -367395590;
    private static final int id_10035 = -2116397661;

    public Cls_672() {
        List var1 = this.id_1382();
        if (var1.contains(this.id_2827) && var1.contains(this.id_3434) && var1.contains(this.id_3435)) {
            var1.remove(this.id_3434);
            var1.remove(this.id_3435);
            int var2 = var1.indexOf(this.id_2827);
            if (var2 != -1) {
                var1.add(var2 + 1, this.id_3434);
                var1.add(var2 + 2, this.id_3435);
            }
        }
    }

    private static String[] yuetptpcwvtvql(String var0) {
        return var0.split("\u0002\u001b", -1);
    }

    public boolean id_10038(class_1657 var1) {
        List var2 = this.id_9842(var1);
        return !var2.isEmpty() ? this.id_3501(var2, this.id_2827.id_3488()) : false;
    }

    private List<class_2338> id_10039(class_243 var1) {
        ArrayList<class_2338> var2 = new ArrayList<>();
        List<class_2338> var3 = this.id_5989(var1);
        List<class_2338> var4 = this.id_5810(var1);

        for (class_2338 var6 : var3) {
            var2.add(var6.method_10074());
        }

        if (this.id_10032.id_1907("Full") || this.id_10032.id_1907("Legs")) {
            var2.addAll(var4);
        }

        if (this.id_10032.id_1907("Full") || this.id_10032.id_1907("Head")) {
            for (class_2338 var9 : var4) {
                var2.add(var9.method_10084());
            }
        }

        for (class_2338 var10 : var3) {
            var2.add(var10.method_10086(2));
        }

        return var2.stream().distinct().toList();
    }

    public List id_10040() {
        return this.id_2827.id_3488();
    }

    private boolean id_3399() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_2289.id_0179();
        }
    }

    public List id_9842(class_1657 var1) {
        class_310 var2 = class_310.method_1551();
        class_746 var3 = var2.field_1724;
        ArrayList<class_2338> var4 = new ArrayList<>();
        if (var3 != null && var2.field_1687 != null) {
            if (var1 == var3 && var3.method_24828() && this.id_10031.id_0179()) {
                return var4;
            }

            class_238 var5 = var1.method_5829();
            if (!var1.method_24828()) {
                var1.method_5857(new class_238(var5.field_1323, var5.field_1322, var5.field_1321, var5.field_1320, var5.field_1325 - 0.5, var5.field_1324));
            }

            class_243 var6 = var1.method_19538();
            if (var1 != var3 && this.id_2289.id_0179()) {
                var6 = id_1508.id_6502(var1, this.id_2639.id_0175());
            }

            var4.addAll(this.id_10039(var6));
            if (var1 == var3) {
                double[] var7 = id_1508.id_5530(var3, 0.5F);
                var4.sort(new id_8554(var7));
            } else if (var1 != var3 && this.id_2289.id_0179() && this.id_3012.id_0179()) {
                double var14 = var1.method_23317() - var1.field_6014;
                double var9 = var1.method_23321() - var1.field_5969;
                class_243 var11 = new class_243(var14, 0.0, var9);
                if (var11.method_1027() > 1.0E-5) {
                    var4.sort(new id_10042(var1.method_19538(), var11.method_1029()));
                } else {
                    var4.sort(new id_3355());
                }
            } else {
                var4.sort(new id_3355());
            }

            List<class_2338> var15 = this.id_7203(var1, var6);
            HashSet var8 = new HashSet();
            this.id_10043(var4, var1, var6, var8, var15);
            class_243 var16 = var2.field_1724.method_33571();

            for (class_2338 var18 : var4) {
                for (class_2338 var13 : var15) {
                    if (this.id_4802(var16, var18.method_46558(), var13)) {
                        var8.add(var18);
                        break;
                    }
                }
            }

            if (!var8.isEmpty()) {
                ArrayList var17 = new ArrayList();
                ArrayList var19 = new ArrayList();

                for (class_2338 var21 : var4) {
                    if (var8.contains(var21)) {
                        var17.add(var21);
                    } else {
                        var19.add(var21);
                    }
                }

                var4.clear();
                var4.addAll(var17);
                var4.addAll(var19);
            }

            if (!var1.method_24828()) {
                var1.method_5857(var5);
            }

            return var4;
        } else {
            return var4;
        }
    }

    private class_2338 id_10044(class_243 var1) {
        if (id_10045()) {
            throw null;
        }

        double var2 = var1.method_10214() - Math.floor(var1.method_10214()) > 0.8
            ? Math.floor(id_10046(var1)) + 1.0
            : Math.floor(var1.method_10214());
        return new class_2338(id_10047(id_10048(var1)), (int)var2, class_3532.method_15357(id_3938(var1)));
    }

    private List<class_2338> id_5810(class_243 var1) {
        class_2338 var2 = class_2338.method_49637(var1.method_10216(), var1.method_10214(), var1.method_10215());
        ArrayList<class_2338> var3 = new ArrayList<>();
        double var4 = Math.abs(var1.method_10216()) - Math.floor(Math.abs(var1.method_10216()));
        double var6 = Math.abs(var1.method_10215()) - Math.floor(Math.abs(var1.method_10215()));
        int var8 = this.id_9125(var4, false);
        int var9 = this.id_9125(var4, true);
        int var10 = this.id_9125(var6, false);
        int var11 = this.id_9125(var6, true);

        for (int var12 = 1; var12 < var8 + 1; var12++) {
            var3.add(this.id_8978(var2, var12, 0.0, 1 + var10));
            var3.add(this.id_8978(var2, var12, 0.0, -(1 + var11)));
        }

        for (int var13 = 0; var13 <= var9; var13++) {
            var3.add(this.id_8978(var2, -var13, 0.0, 1 + var10));
            var3.add(this.id_8978(var2, -var13, 0.0, -(1 + var11)));
        }

        for (int var14 = 1; var14 < var10 + 1; var14++) {
            var3.add(this.id_8978(var2, 1 + var8, 0.0, var14));
            var3.add(this.id_8978(var2, -(1 + var9), 0.0, var14));
        }

        for (int var15 = 0; var15 <= var11; var15++) {
            var3.add(this.id_8978(var2, 1 + var8, 0.0, -var15));
            var3.add(this.id_8978(var2, -(1 + var9), 0.0, -var15));
        }

        return var3.stream().distinct().toList();
    }

    private int id_9125(double var1, boolean var3) {
        if (id_10049()) {
            throw null;
        } else if (var3) {
            return var1 <= 0.3 ? 1 : 0;
        } else {
            return var1 >= 0.7 ? 1 : 0;
        }
    }

    private List<class_2338> id_5989(class_243 var1) {
        ArrayList<class_2338> var2 = new ArrayList<>();
        double var3 = var1.method_10216() - Math.floor(var1.method_10216());
        double var5 = var1.method_10215() - Math.floor(var1.method_10215());
        int var7 = this.id_10050(var3);
        int var8 = this.id_10050(var5);
        class_2338 var9 = this.id_10044(var1);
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

    private int id_10050(double var1) {
        if (!id_1342()) {
            F5ControllerModule();
            throw null;
        } else {
            return var1 >= 0.7
                ? 1
                : (var1 <= 0.3 ? -1 : 0);
        }
    }

    private static int id_10051(class_243 var0, class_2338 var1, class_2350 var2, class_2350 var3) {
        double var4 = var0.method_1025(var1.method_10093(var2).method_46558());
        double var6 = var0.method_1025(var1.method_10093(var3).method_46558());
        return Double.compare(var6, var4);
    }

    private static int id_10052(class_243 var0, class_2338 var1, class_2338 var2) {
        double var3 = var0.method_1025(var1.method_46558());
        double var5 = var0.method_1025(var2.method_46558());
        return Double.compare(var5, var3);
    }

    private void id_10043(List<class_2338> var1, class_1657 var2, class_243 var3, HashSet var4, List<class_2338> var5) {
        class_310 var6 = class_310.method_1551();
        if (var6.field_1687 != null && var6.field_1724 != null) {
            ArrayList<class_2338> var7 = new ArrayList<>();
            double var8 = var3.method_10214();
            double var10 = var8 - Math.floor(var8);
            int var12 = (int)(var10 > 0.8 ? Math.floor(var8) + 1.0 : Math.floor(var8)) + 2;

            for (class_2338 var14 : var1) {
                if (var14.method_10264() >= var12) {
                    var7.add(var14);
                }
            }

            if (!var7.isEmpty()) {
                class_243 var38 = var6.field_1724.method_33571();
                var7.sort((a, b) -> id_10052(var38, a, b));
                HashSet var39 = new HashSet();
                class_2338 var15 = class_2338.method_49637(var3.method_10216(), var3.method_10214(), var3.method_10215());
                byte var16 = 6;

                for (int var17 = -var16; var17 <= var16; var17++) {
                    for (int var18 = -3; var18 <= 4; var18++) {
                        for (int var19 = -var16; var19 <= var16; var19++) {
                            class_2338 var20 = var15.method_10069(var17, var18, var19);
                            class_2680 var21 = var6.field_1687.method_8320(var20);
                            boolean var22 = var21.method_26204() instanceof class_2478
                                || var21.method_26204().getClass().getSimpleName().contains("SignBlock")
                                || var21.method_26204().getClass().getSimpleName().contains("Sign");
                            if (!var21.method_26215() && !var21.method_45474() && !var22) {
                                var39.add(var20);
                            }
                        }
                    }
                }

                HashSet var41 = new HashSet(var1);

                boolean var40;
                do {
                    var40 = false;

                    for (class_2338 var44 : var1) {
                        if (!var39.contains(var44)) {
                            for (class_2350 var24 : class_2350.values()) {
                                class_2338 var25 = var44.method_10093(var24);
                                if (var39.contains(var25)) {
                                    var39.add(var44);
                                    var40 = true;
                                    break;
                                }
                            }
                        }
                    }
                } while (var40);

                ArrayList var43 = new ArrayList();

                for (class_2338 var47 : var7) {
                    if (!var39.contains(var47)) {
                        LinkedList var49 = new LinkedList();
                        HashMap var50 = new HashMap();
                        HashSet var51 = new HashSet();
                        var49.add(var47);
                        var51.add(var47);
                        class_2338 var52 = null;

                        while (!var49.isEmpty()) {
                            class_2338 var26 = (class_2338)var49.poll();
                            if (var39.contains(var26)) {
                                var52 = var26;
                                break;
                            }

                            class_2350[] var27 = (class_2350[])class_2350.values().clone();
                            class_243 var28 = var6.field_1724.method_33571();
                            Arrays.sort(var27, (a, b) -> id_10051(var28, var26, a, b));

                            for (class_2350 var32 : var27) {
                                class_2338 var33 = var26.method_10093(var32);
                                if (!var51.contains(var33) && !this.id_1856(var33)) {
                                    double var34 = var6.field_1724.method_33571().method_1025(var33.method_46558());
                                    if (!(var34 > this.id_3431.id_0175() * this.id_3431.id_0175())) {
                                        boolean var36 = var6.field_1687.method_8320(var33).method_26215() || var6.field_1687.method_8320(var33).method_45474();
                                        boolean var37 = var41.contains(var33) || var43.contains(var33);
                                        if (var36 || var37) {
                                            var51.add(var33);
                                            var50.put(var33, var26);
                                            var49.add(var33);
                                        }
                                    }
                                }
                            }
                        }

                        if (var52 != null) {
                            boolean var53 = false;

                            for (class_2338 var56 : var5) {
                                if (this.id_4802(var38, var47.method_46558(), var56)) {
                                    var53 = true;
                                    break;
                                }
                            }

                            for (class_2338 var55 = var52; var55 != null; var55 = (class_2338)var50.get(var55)) {
                                if (var53) {
                                    var4.add(var55);
                                }

                                if (!var41.contains(var55) && !var43.contains(var55) && !var39.contains(var55)) {
                                    var43.add(var55);
                                }

                                var39.add(var55);
                            }
                        }
                    }
                }

                var1.addAll(var43);
            }
        }
    }

    private class_2338 id_8978(class_2338 var1, double var2, double var4, double var6) {
        if (id_9084(var1) < 0) {
            var2 = -var2;
        }

        if (var1.method_10264() < 0) {
            var4 = -var4;
        }

        if (var1.method_10260() < 0) {
            var6 = -var6;
        }

        return id_5550(var1, (int)var2, (int)var4, (int)var6);
    }

    private boolean id_1856(class_2338 var1) {
        class_310 var2 = id_8500();
        if (var2.field_1687 == null) {
            return false;
        }

        class_238 var3 = new class_238(var1);

        for (class_1657 var5 : id_5572(var2.field_1687)) {
            if (!id_0631(var5) && id_10053(var5) && var3.method_994(var5.method_5829())) {
                return true;
            }
        }

        return false;
    }

    private List<class_2338> id_7203(class_1657 var1, class_243 var2) {
        ArrayList<class_2338> var3 = new ArrayList<>();
        AutoWebModule var4 = AutoWebModule.id_5046();
        if (!var4.id_0007()) {
            return var3;
        }

        ArrayList<class_2338> var5 = new ArrayList<>();
        ArrayList<class_2338> var6 = new ArrayList<>();
        if (var4.id_9476.id_0179()) {
            var5.addAll(this.id_5989(var2));
            var6.addAll(this.id_5810(var2));
        } else {
            double var7 = var2.method_10214() - Math.floor(var2.method_10214());
            int var9 = var7 > 0.8 ? (int)Math.floor(var2.method_10214()) + 1 : (int)Math.floor(var2.method_10214());
            class_2338 var10 = new class_2338((int)Math.floor(var2.method_10216()), var9, (int)Math.floor(var2.method_10215()));
            var5.add(var10);
            var6.add(var10.method_10095());
            var6.add(var10.method_10072());
            var6.add(var10.method_10078());
            var6.add(var10.method_10067());
        }

        boolean var11 = var4.id_0189.id_0179();
        if (var11) {
            for (class_2338 var14 : var5) {
                var3.add(var14.method_10084());
            }
        } else if (var4.Cls_678.id_0179()) {
            for (class_2338 var15 : var5) {
                var3.add(var15.method_10084());
            }
        }

        if (var4.id_9479.id_0179()) {
            var3.addAll(var5);
        }

        if (var4.id_2736.id_0179()) {
            var3.addAll(var6);
        }

        if (var4.id_7361.id_0179()) {
            for (class_2338 var16 : var6) {
                var3.add(var16.method_10084());
            }
        }

        return var3.stream().distinct().toList();
    }

    private static boolean id_10049() {
        return Cls_834.id_0025();
    }

    private static class_310 id_8500() {
        return class_310.method_1551();
    }

    private static double id_10046(class_243 var0) {
        return var0.method_10214();
    }

    private static boolean id_10045() {
        return Cls_834.id_0025();
    }

    private static int id_9084(class_2338 var0) {
        return var0.method_10263();
    }

    private static class_2338 id_5550(class_2338 var0, int var1, int var2, int var3) {
        return var0.method_10069(var1, var2, var3);
    }

    private static boolean id_1342() {
        return Cls_834.id_0021();
    }

    private static boolean id_0631(class_1657 var0) {
        return var0.method_7325();
    }

    private static int id_10047(double var0) {
        return class_3532.method_15357(var0);
    }

    private static boolean id_10053(class_1657 var0) {
        return var0.method_5805();
    }

    private static String id_10054(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -513969522 ^ var2 ^ var5 * -659387187 ^ id_8985, 20) ^ id_10035);
        }

        return new String(var4);
    }

    private static double id_3938(class_243 var0) {
        return var0.method_10215();
    }

    private static void F5ControllerModule() {
        Cls_834.id_0022();
    }

    private static String[] id_10037(String var0) {
        return var0.split("\u0001\u0015", -1);
    }

    private static double id_10048(class_243 var0) {
        return var0.method_10216();
    }

    private boolean id_4802(class_243 var1, class_243 var2, class_2338 var3) {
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

    private boolean Cls_646() {
        int var5 = !this.id_2289.id_0179() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 13602;
        }

        return var5 != 0;
    }

    private static List<? extends class_1657> id_5572(class_638 var0) {
        return var0.method_18456();
    }
}
