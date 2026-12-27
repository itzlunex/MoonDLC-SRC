package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1531;
import net.minecraft.class_1533;
import net.minecraft.class_1534;
import net.minecraft.class_1661;
import net.minecraft.class_1688;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1829;
import net.minecraft.class_2185;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2354;
import net.minecraft.class_238;
import net.minecraft.class_2401;
import net.minecraft.class_243;
import net.minecraft.class_2478;
import net.minecraft.class_2533;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2350.class_2353;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

@ModuleInfo(name = "Trap Escaper", category = ModuleCategory.id_2772, desc = "Automatically breaks trap materials to escape easily")
public class TrapEscaperModule extends ModuleBase {
    private final Cls_366 id_8664 = new Cls_366(this, "Range")
        .id_0154(1.0F)
        .id_0155(6.0F)
        .id_0156(0.1F)
        .id_0157(4.5F);
    private final Cls_214 id_8665 = new Cls_214(this, "Through Walls").id_0305(false);
    private final Cls_214 FlameHandsModule = new Cls_214(this, "Return To Slot").id_0305(true);
    private final Cls_214 id_8666 = new Cls_214(this, "Break Minecarts").id_0305(true);
    private final Cls_214 Cls_592 = new Cls_214(this, "Break ArmorStands").id_0305(true);
    private final Cls_214 id_3487 = new Cls_214(this, "Sword For Minecart").id_0305(true);
    private final Cls_214 id_8667 = new Cls_214(this, "Auto Obsidian").id_0305(false);
    private final Cls_366 id_8668 = new Cls_366(this, "Delay")
        .id_0154(0.0F)
        .id_0155(500.0F)
        .id_0156(10.0F)
        .id_0157(0.0F);
    private final Cls_214 id_8669 = new Cls_214(this, "Water Lever").id_0305(true);
    private int id_8670 = -1;
    private class_2338 id_1158 = null;
    private class_1297 id_6407 = null;
    private long id_8671 = 0L;
    private Cls_561 id_0937 = Cls_561.id_8672;
    private class_2338 id_5020 = null;
    private int id_7011 = -1;
    private final Cls_255<Cls_024> id_8673 = this::id_8674;
    private static final int id_8675 = 1424177554;
    private static final int id_7830 = 1904725346;

    @Override
    public void nc() {
        this.id_8678();
        id_8679(this);
    }

    private static int id_3451(Cls_408 var0, Cls_408 var1) {
        int var2 = 0;

        if (!Cls_834.id_0025()) {
            if (var0.id_7014 == var1.id_7014) {
                var2 = Double.compare(var0.id_0285, var1.id_0285);
            } else {
                var2 = Integer.compare(var0.id_7014, var1.id_7014);
            }

            return var2;
        }

        throw null;
    }

    private static class_238 id_6758(class_1297 var0) {
        return var0.method_5829();
    }

    private boolean id_8680(class_1297 var1) {
        if (mc.field_1724 == null) {
            return false;
        }

        class_243 var2 = mc.field_1724.method_33571();
        class_243 var3 = var1.method_5829().method_1005();
        double var4 = var3.field_1352 - var2.field_1352;
        double var6 = var3.field_1351 - var2.field_1351;
        double var8 = var3.field_1350 - var2.field_1350;
        double var10 = Math.sqrt(var4 * var4 + var8 * var8);
        return var10 <= this.id_8664.id_0175() && Math.abs(var6) <= 2.0;
    }

    private void id_3069() {
        if (mc.field_1724 == null || mc.field_1687 == null || mc.field_1761 == null) {
            this.id_8678();
            this.id_8681();
        } else if (this.id_0937 == Cls_561.id_0662) {
            long var13 = System.currentTimeMillis();
            long var14 = Math.round(this.id_8668.id_0175());
            if (var13 - this.id_7252() >= var14) {
                int var15 = this.id_3593();
                if (var15 == -1) {
                    var15 = this.id_8682();
                }

                if (var15 != -1) {
                    mc.field_1724.method_31548().field_7545 = var15;
                    mc.field_1761.method_2919(mc.field_1724, class_1268.field_5808);
                    mc.field_1724.method_6104(class_1268.field_5808);
                }

                this.id_8681();
            }
        } else {
            long var1 = Math.round(this.id_8668.id_0175());
            if (var1 <= 0L || System.currentTimeMillis() - this.id_8671 >= var1) {
                Cls_408 var3 = this.Cls_520();
                if (var3 == null) {
                    if (this.id_8667.id_0179()) {
                        this.id_0055();
                    }

                    this.id_8678();
                } else {
                    Cls_356 var4;
                    if (var3.id_7015()) {
                        var4 = Cls_449.id_7805(var3.id_7013.method_46558());
                    } else {
                        var4 = Cls_449.id_7805(var3.id_0505.method_5829().method_1005());
                    }

                    Cls_767.id_6267().id_7489(var4, Cls_642.id_1846, Cls_084.id_1721, this);
                    Cls_767.id_6267().id_8683();
                    Cls_356 var5 = Cls_767.id_6267().id_8041();
                    float var6 = Math.abs(class_3532.method_15393(var5.id_4529() - var4.id_4529()));
                    float var7 = Math.abs(class_3532.method_15393(var5.id_6263() - var4.id_6263()));
                    boolean var8 = var6 < 3.0F && var7 < 3.0F;
                    if (var8) {
                        if (var3.id_7015()) {
                            this.id_6407 = null;
                            class_2680 var9 = mc.field_1687.method_8320(var3.id_7013);
                            if (var9.method_26204() instanceof class_2401 && this.id_8669.id_0179()) {
                                int var10 = this.id_8682();
                                if (var10 == -1) {
                                    int var11 = this.id_8684();
                                    if (var11 != -1) {
                                        int var12 = id_0432.id_4471();
                                        if (var12 != -1 && var12 != mc.field_1724.method_31548().field_7545) {
                                            var10 = var12;
                                        }
                                    }
                                }

                                if (var10 != -1) {
                                    if (this.id_8670 == -1) {
                                        this.id_8670 = mc.field_1724.method_31548().field_7545;
                                    }

                                    mc.field_1724.method_31548().field_7545 = var10;
                                    class_3965 var21 = new class_3965(var3.id_7013.method_46558(), class_2350.field_11036, var3.id_7013, false);
                                    mc.field_1761.method_2896(mc.field_1724, class_1268.field_5808, var21);
                                    mc.field_1724.method_6104(class_1268.field_5808);
                                    this.id_8671 = System.currentTimeMillis();
                                    if (var1 == 0L) {
                                        int var24 = this.id_3593();
                                        if (var24 == -1) {
                                            var24 = var10;
                                        }

                                        mc.field_1724.method_31548().field_7545 = var24;
                                        mc.field_1761.method_2919(mc.field_1724, class_1268.field_5808);
                                        mc.field_1724.method_6104(class_1268.field_5808);
                                        if (this.FlameHandsModule.id_0179() && this.id_8670 != -1) {
                                            mc.field_1724.method_31548().field_7545 = this.id_8670;
                                            this.id_8670 = -1;
                                        }
                                    } else {
                                        this.id_0937 = Cls_561.id_0662;
                                        this.id_5020 = var3.id_7013;
                                        this.id_7011 = this.id_8670;
                                        this.id_8670 = -1;
                                    }

                                    return;
                                }
                            }

                            int var17 = this.id_8685(var9);
                            if (mc.field_1724.method_31548().field_7545 != var17) {
                                if (this.id_8670 == -1) {
                                    this.id_8670 = mc.field_1724.method_31548().field_7545;
                                }

                                mc.field_1724.method_31548().field_7545 = var17;
                            }

                            if (!var3.id_7013.equals(this.id_1158)) {
                                if (this.id_1158 != null) {
                                    mc.field_1761.method_2925();
                                }

                                this.id_1158 = var3.id_7013.method_10062();
                                class_2350 var19 = this.id_8686(this.id_1158);
                                mc.field_1761.method_2910(this.id_1158, var19);
                                mc.field_1724.method_6104(class_1268.field_5808);
                            } else {
                                class_2350 var20 = this.id_8686(this.id_1158);
                                mc.field_1761.method_2902(this.id_1158, var20);
                                mc.field_1724.method_6104(class_1268.field_5808);
                            }

                            this.id_8671 = System.currentTimeMillis();
                        } else {
                            if (this.id_1158 != null) {
                                mc.field_1761.method_2925();
                                this.id_1158 = null;
                            }

                            this.id_6407 = var3.id_0505;
                            boolean var16 = var3.id_0505 instanceof class_1688;
                            boolean var18 = var3.id_0505 instanceof class_1531;
                            if ((var16 || var18) && this.id_3487.id_0179()) {
                                int var22 = this.id_8687();
                                if (var22 != -1 && mc.field_1724.method_31548().field_7545 != var22) {
                                    if (this.id_8670 == -1) {
                                        this.id_8670 = mc.field_1724.method_31548().field_7545;
                                    }

                                    mc.field_1724.method_31548().field_7545 = var22;
                                }
                            }

                            if (this.id_8668.id_0175() == 0.0F) {
                                for (int var23 = 0; var23 < 4; var23++) {
                                    mc.field_1761.method_2918(mc.field_1724, this.id_6407);
                                }
                            } else {
                                mc.field_1761.method_2918(mc.field_1724, this.id_6407);
                            }

                            mc.field_1724.method_6104(class_1268.field_5808);
                            this.id_8671 = System.currentTimeMillis();
                        }
                    }
                }
            }
        }
    }

    private int id_8685(class_2680 var1) {
        int var2 = 0;
        float var3 = 0.0F;
        int var4 = 0;
        float var5 = 0.0F;
        int var6 = 0;

        var2 = mc.field_1724.method_31548().field_7545;
        var3 = 1.0F;
        var4 = 0;
        while (var4 < (9)) {
            var5 = mc.field_1724.method_31548().method_5438(var4).method_7924(var1);
            if (var5 > var3) {
                var3 = var5;
                var2 = var4;
            }

            var4++;
        }
        var6 = var2;
        return var6;
    }

    private static boolean id_8688(Cls_214 var0) {
        return var0.id_0179();
    }

    private void id_0055() {
        if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1761 != null) {
            class_2338 var1 = mc.field_1724.method_24515().method_10086(2);
            boolean var2 = false;

            for (int var3 = 0; var3 <= 10; var3++) {
                class_2680 var4 = mc.field_1687.method_8320(var1.method_10086(var3));
                if (var4.method_26204() instanceof class_2533) {
                    var2 = true;
                    break;
                }
            }

            if (!var2 && this.id_8689()) {
                var2 = true;
            }

            if (var2) {
                class_2338 var14 = null;

                for (int var15 = 0; var15 <= 10; var15++) {
                    class_2338 var5 = var1.method_10086(var15);
                    if (mc.field_1687.method_8320(var5).method_26215()) {
                        var14 = var5;
                        break;
                    }
                }

                if (var14 != null) {
                    int var16 = -1;

                    for (int var17 = 0; var17 < 9; var17++) {
                        if (mc.field_1724.method_31548().method_5438(var17).method_31574(class_1802.field_8281)) {
                            var16 = var17;
                            break;
                        }
                    }

                    if (var16 != -1) {
                        id_2777 var18 = id_0306.id_3494(var14, var16, Cls_130.id_2672, id_3493.id_8690, 4.5F, 4.5F, new ArrayList(), this.id_8665.id_0179());
                        if (var18 != null) {
                            Cls_356 var6 = new Cls_356(var18.yaw(), var18.pitch());
                            Cls_767.id_6267().id_7489(var6, Cls_642.id_1846, Cls_084.id_1721, this);
                            Cls_767.id_6267().id_8683();
                            Cls_356 var7 = Cls_767.id_6267().id_8041();
                            float var8 = Math.abs(class_3532.method_15393(var7.id_4529() - var6.id_4529()));
                            float var9 = Math.abs(class_3532.method_15393(var7.id_6263() - var6.id_6263()));
                            boolean var10 = var8 < 3.0F && var9 < 3.0F;
                            if (var10) {
                                int var11 = mc.field_1724.method_31548().field_7545;
                                mc.field_1724.method_31548().field_7545 = var16;

                                try {
                                    mc.field_1761.method_2896(mc.field_1724, class_1268.field_5808, var18.hitResult());
                                    mc.field_1724.method_6104(class_1268.field_5808);
                                } catch (Exception var13) {
                                }

                                if (this.FlameHandsModule.id_0179()) {
                                    mc.field_1724.method_31548().field_7545 = var11;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static class_2248 id_2104(class_2680 var0) {
        return var0.method_26204();
    }

    private static boolean id_6683(Cls_214 var0) {
        return var0.id_0179();
    }

    private static String[] tsp5682lvmw(String var0) {
        return var0.split("\b\u0012", -1);
    }

    private long id_7252() {
        return this.id_8671;
    }

    private void id_8674(Cls_024 var1) {
        this.id_3069();
    }

    private Cls_408 Cls_520() {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            ArrayList<Cls_408> var1 = new ArrayList<>();
            class_2338 var2 = mc.field_1724.method_24515();
            int var3 = (int)id_5794(this.id_8664.id_0175());
            class_243 var4 = mc.field_1724.method_33571();
            double var5 = Cls_249(this.id_8664);
            double var7 = var5 * var5;

            for (int var9 = -var3; var9 <= var3; var9++) {
                for (int var10 = -var3; var10 <= var3; var10++) {
                    for (int var11 = -var3; var11 <= var3; var11++) {
                        class_2338 var12 = var2.method_10069(var9, var10, var11);
                        class_2680 var13 = mc.field_1687.method_8320(var12);
                        if (!var13.method_26215()) {
                            class_2248 var14 = id_2104(var13);
                            byte var15 = -1;
                            if (var14 instanceof class_2185) {
                                var15 = 0;
                            } else if (var14 instanceof class_2478) {
                                var15 = 1;
                            } else if (var14 instanceof class_2401) {
                                var15 = 2;
                            } else if (var14 instanceof class_2354) {
                                var15 = 3;
                            }

                            if (var15 != -1) {
                                class_243 var16 = id_8693(var12);
                                double var17 = var4.method_1025(var16);
                                if (var17 <= var7 && (this.id_8665.id_0179() || id_8694(this, var12))) {
                                    var1.add(new Cls_408(var12, var15, var17));
                                }
                            }
                        }
                    }
                }
            }

            for (class_1297 var22 : mc.field_1687.method_18112()) {
                if (var22 != null && id_8695(var22)) {
                    byte var23 = -1;
                    boolean var24 = var22 instanceof class_1688;
                    boolean var25 = var22 instanceof class_1531;
                    if (var24 && this.id_8666.id_0179() || var25 && this.Cls_592.id_0179()) {
                        if (this.id_8680(var22)) {
                            var23 = -1;
                        }
                    } else if (var22 instanceof class_1534) {
                        var23 = 4;
                    } else if (var22 instanceof class_1533) {
                        var23 = 5;
                    }

                    if (var23 != -2147483648 && var23 != -1) {
                        class_243 var27 = var22.method_5829().method_1005();
                        double var29 = var4.method_1025(var27);
                        if (var29 <= var7 && (id_8688(this.id_8665) || this.id_8696(var22))) {
                            var1.add(new Cls_408(var22, var23, var29));
                        }
                    } else if ((var24 && id_6683(this.id_8666) || var25 && id_3144(this.Cls_592)) && this.id_8680(var22)) {
                        class_243 var26 = id_8697(var22.method_5829());
                        double var28 = var4.method_1025(var26);
                        if (var28 <= var7) {
                            var1.add(new Cls_408(var22, -1, var28));
                        }
                    }
                }
            }

            if (var1.isEmpty()) {
                return null;
            }

            var1.sort(TrapEscaperModule::id_3451);
            return (Cls_408)var1.get(0);
        } else {
            return null;
        }
    }

    private int id_8687() {
        if (mc.field_1724 == null) {
            return -1;
        }

        int var1 = -1;
        int var2 = -1;

        for (int var3 = 0; var3 < 9; var3++) {
            class_1799 var4 = id_8698(mc.field_1724).method_5438(var3);
            if (var4.method_7909() instanceof class_1829) {
                int var5 = Cls_350(id_8699(var4));
                if (var5 > var2) {
                    var2 = var5;
                    var1 = var3;
                }
            }
        }

        return var1;
    }

    private static int Cls_350(class_1792 var0) {
        byte var1 = 0;

        if (var0 == class_1802.field_22022) {
            var1 = 5;
        } else if (var0 != class_1802.field_8802) {
            if (var0 == class_1802.field_8371) {
                var1 = 3;
            } else if (var0 != class_1802.field_8528) {
                if (var0 == class_1802.field_8845) {
                    var1 = 1;
                } else {
                    var1 = 0;
                }
            } else {
                var1 = 2;
            }
        } else {
            var1 = 4;
        }

        return var1;
    }

    private boolean id_8696(class_1297 var1) {
        if (mc.field_1687 != null && mc.field_1724 != null) {
            class_243 var2 = id_8700(id_6758(var1));
            class_3965 var3 = id_8701(mc.field_1687, new class_3959(id_5561(mc.field_1724), var2, class_3960.field_17558, class_242.field_1348, mc.field_1724));
            return var3 == null || var3.method_17783() == class_240.field_1333;
        } else {
            return false;
        }
    }

    private int id_8682() {
        int var1 = 0;
        int var2 = 0;

        var1 = 0;
        loop1:
        while (true) {
            if (var1 >= (9)) {
                var2 = -1;
            } else {
                if (!id_7569(mc.field_1724.method_31548(), var1).method_31574(class_1802.field_8705)) {
                    var1++;
                    continue loop1;
                }

                var2 = var1;
            }

            return var2;
        }
    }

    private boolean id_7063(class_2338 var1) {
        if (mc.field_1687 != null && mc.field_1724 != null) {
            class_3965 var2 = mc.field_1687
                .method_17742(new class_3959(mc.field_1724.method_33571(), var1.method_46558(), class_3960.field_17558, class_242.field_1348, mc.field_1724));
            return var2 == null || var2.method_17783() == class_240.field_1333 || var2.method_17777().equals(var1);
        } else {
            return false;
        }
    }

    private class_2350 id_8686(class_2338 var1) {
        class_243 var2 = var1.method_46558().method_1020(mc.field_1724.method_33571());
        return class_2350.method_10142(var2.field_1352, var2.field_1351, var2.field_1350).method_10153();
    }

    private int id_8684() {
        int var1 = 0;
        int var2 = 0;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var1 = 9;
        loop1:
        while (true) {
            if (var1 < (36)) {
                if (!mc.field_1724.method_31548().method_5438(var1).method_31574(class_1802.field_8705)) {
                    var1++;
                    continue loop1;
                }

                var2 = var1;
            } else {
                var2 = -1;
            }

            return var2;
        }
    }

    private int id_3593() {
        int var1 = 0;
        int var2 = 0;

        var1 = 0;
        loop1:
        while (true) {
            if (var1 < (9)) {
                if (!id_8702(mc.field_1724).method_5438(var1).method_31574(class_1802.field_8550)) {
                    var1++;
                    continue loop1;
                }

                var2 = var1;
            } else {
                var2 = -1;
            }

            return var2;
        }
    }

    private void id_8678() {
        if (this.id_1158 != null && mc.field_1761 != null) {
            mc.field_1761.method_2925();
        }

        this.id_1158 = null;
        this.id_6407 = null;
        if (this.FlameHandsModule.id_0179() && this.id_8670 != -1 && mc.field_1724 != null) {
            mc.field_1724.method_31548().field_7545 = this.id_8670;
        }

        this.id_8670 = -1;
        Cls_767.id_6267().id_8703(this);
    }

    private void id_8681() {
        if (this.id_0937 != Cls_561.id_8672) {
            if (this.FlameHandsModule.id_0179()) {
                if (this.id_7011 != -1) {
                    if (mc.field_1724 != null) {
                        mc.field_1724.method_31548().field_7545 = this.id_7011;
                    }
                }
            }
        }

        this.id_0937 = Cls_561.id_8672;
        this.id_5020 = null;
        this.id_7011 = -1;
    }

    private boolean id_8689() {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            class_2338 var1 = mc.field_1724.method_24515();

            for (int var2 = 0; var2 < 6; var2++) {
                class_2338 var3 = var1.method_10086(var2);
                class_2680 var4 = mc.field_1687.method_8320(var3);
                if (!var4.method_26215() && var4.method_26204() != class_2246.field_10382 && var4.method_26204() != class_2246.field_10164) {
                    return false;
                }

                for (class_2350 var6 : class_2353.field_11062) {
                    class_2680 var7 = mc.field_1687.method_8320(var3.method_10093(var6));
                    if (var7.method_26215() || var7.method_45474()) {
                        return false;
                    }
                }
            }

            return true;
        } else {
            return false;
        }
    }

    private static String id_7549(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 122905953) + id_8675 ^ Integer.reverse(var2 + var5 * -1688228727), 23) - id_7830);
        }

        return new String(var4);
    }

    private static class_243 id_8693(class_2338 var0) {
        return var0.method_46558();
    }

    private static boolean id_8694(TrapEscaperModule var0, class_2338 var1) {
        return var0.id_7063(var1);
    }

    private static boolean id_8695(class_1297 var0) {
        return var0.method_5805();
    }

    private static class_243 id_8697(class_238 var0) {
        return var0.method_1005();
    }

    private static class_1661 id_8698(class_746 var0) {
        return var0.method_31548();
    }

    private static class_1792 id_8699(class_1799 var0) {
        return var0.method_7909();
    }

    private static class_243 id_8700(class_238 var0) {
        return var0.method_1005();
    }

    private static void id_8679(TrapEscaperModule var0) {
        var0.id_8681();
    }

    private static double id_5794(double var0) {
        return Math.ceil(var0);
    }

    private static class_243 id_5561(class_746 var0) {
        return var0.method_33571();
    }

    private static class_3965 id_8701(class_638 var0, class_3959 var1) {
        return var0.method_17742(var1);
    }

    private static float Cls_249(Cls_366 var0) {
        return var0.id_0175();
    }

    private static class_1799 id_7569(class_1661 var0, int var1) {
        return var0.method_5438(var1);
    }

    private static class_1661 id_8702(class_746 var0) {
        return var0.method_31548();
    }

    private static String[] id_8692(String var0) {
        return var0.split("\u0002\u0010", -1);
    }

    private static boolean id_3144(Cls_214 var0) {
        return var0.id_0179();
    }
}
