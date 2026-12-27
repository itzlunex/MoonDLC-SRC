package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_1297.class_5529;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

@ModuleInfo(name = "Crystal Optimizer", category = ModuleCategory.id_2772, desc = "Optimizes crystal placing and breaking packet flow")
public class CrystalOptimizerModule extends ModuleBase {
    private static CrystalOptimizerModule id_11497;

    {
        id_11497 = this;
    }

    private final Cls_366 id_6004 = new Cls_366(this, "Break Delay")
        .id_0154(0.0F)
        .id_0155(200.0F)
        .id_0156(10.0F)
        .id_0157(50.0F);
    private final Cls_366 id_11498 = new Cls_366(this, "Place Delay")
        .id_0154(10.0F)
        .id_0155(200.0F)
        .id_0156(10.0F)
        .id_0157(60.0F);
    private final Cls_214 id_8688 = new Cls_214(this, "Instant Break").id_0305(true);
    private final Cls_366 id_0739 = new Cls_366(this, "Packet Limit").id_0154(1.0F).id_0155(5.0F).id_0156(1.0F).id_0157(2.0F);
    private final Cls_214 id_11499 = new Cls_214(this, "Adaptive Packet Limit").id_0305(true);
    private final Cls_366 id_5963 = new Cls_366(this, "Max Ping")
        .id_0154(20.0F)
        .id_0155(300.0F)
        .id_0156(10.0F)
        .id_0157(100.0F);
    private final Cls_214 id_7787 = new Cls_214(this, "Break Crystals").id_0305(true);
    private final Cls_214 id_11500 = new Cls_214(this, "Place Crystals").id_0305(true);
    private final ScheduledExecutorService id_10439 = Executors.newSingleThreadScheduledExecutor();
    private int id_1344;
    private int id_8232;
    private long id_7376;
    private long id_4109;
    private boolean Cls_110;
    private boolean id_4313;
    private boolean id_11501;
    private final Cls_255<Cls_024> id_11502 = this::id_11503;
    private final Cls_255<Cls_235> id_11504 = this::id_11505;
    private final Cls_255<Cls_265> FragEffectsModule = this::id_11506;
    private static final int id_9390 = 836928516;
    private static final int id_8783 = 106735983;

    @Override
    public void nt() {
        this.id_1344 = 0;
        this.id_8232 = 0;
        this.Cls_110 = false;
        this.id_4313 = false;
        this.id_11501 = false;
    }

    @Override
    public void nc() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.Cls_110 = false;
        this.id_4313 = false;
        this.id_11501 = false;
    }

    private int id_6058() {
        if (Cls_834.id_0025()) {
            throw null;
        } else if (mc.method_1562() != null && mc.field_1724 != null) {
            class_640 var1 = mc.method_1562().method_2871(mc.field_1724.method_5667());
            return var1 == null ? 0 : id_3145(var1);
        } else {
            return 0;
        }
    }

    private static boolean id_3396(CrystalOptimizerModule var0, class_2338 var1) {
        return var0.id_7018(var1);
    }

    private boolean id_0863(class_2338 var1) {
        if (mc.field_1687 == null) {
            return false;
        }

        class_2338 var2 = var1.method_10084();
        if (!mc.field_1687.method_22347(var2)) {
            return false;
        }

        class_238 var3 = new class_238(
            var2.method_10263(), var2.method_10264(), var2.method_10260(), var2.method_10263() + 1.0, var2.method_10264() + 2.0, var2.method_10260() + 1.0
        );
        List var4 = mc.field_1687.method_8335(null, var3);
        return var4.isEmpty();
    }

    private boolean id_7018(class_2338 var1) {
        if (mc.field_1687 == null) {
            return false;
        }

        class_2680 var2 = mc.field_1687.method_8320(var1);
        return var2.method_27852(class_2246.field_10540) || var2.method_27852(class_2246.field_9987);
    }

    private static long id_8869() {
        return System.currentTimeMillis();
    }

    private static float id_11507(class_746 var0) {
        return var0.method_36455();
    }

    private static float Cls_669(class_746 var0) {
        return var0.method_36455();
    }

    private static int id_3145(class_640 var0) {
        return var0.method_2959();
    }

    private static String[] id_0388(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_11510() {
        return Cls_834.id_0025();
    }

    private static int id_5564(CrystalOptimizerModule var0) {
        return var0.id_6058();
    }

    private static boolean id_11511(CrystalOptimizerModule var0, class_1297 var1) {
        return var0.id_7035(var1);
    }

    private static float id_5743(float var0) {
        return class_3532.method_15374(var0);
    }

    private static String id_10952(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1270661849 ^ var2 - var5) + id_8783, 21) ^ id_9390 + var5 * 1485378339);
        }

        return new String(var4);
    }

    private void id_6441(class_3965 var1) {
        if (this.id_0007() && mc.field_1724 != null && mc.field_1687 != null) {
            this.id_11501 = true;

            try {
                class_1269 var2 = mc.field_1761.method_2896(mc.field_1724, class_1268.field_5808, var1);
                if (var2.method_23665()) {
                    mc.field_1724.method_6104(class_1268.field_5808);
                    this.id_4109 = System.currentTimeMillis();
                }
            } finally {
                this.id_11501 = false;
                this.Cls_110 = false;
            }
        } else {
            this.Cls_110 = false;
        }
    }

    private static float id_5666(float var0) {
        return class_3532.method_15362(var0);
    }

    private static float id_11512(class_746 var0) {
        return var0.method_36454();
    }

    public static CrystalOptimizerModule id_2618() {
        return id_11497;
    }

    private static float ClickGUIModule(Cls_366 var0) {
        return var0.id_0175();
    }

    private static float id_11513(Cls_366 var0) {
        return var0.id_0175();
    }

    private static float id_11514(class_746 var0) {
        return var0.method_36454();
    }

    private static void id_1813() {
        Cls_834.id_0022();
    }

    private static boolean id_5270(class_1799 var0, class_1792 var1) {
        return var0.method_31574(var1);
    }

    private void id_11505(Cls_235 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var1.id_4797() == mc.field_1724) {
            this.Cls_368(false);
        }
    }

    private boolean id_1477() {
        return mc.field_1765 instanceof class_3966 var1 && this.id_7035(var1.method_17782());
    }

    private void id_11506(Cls_265 var1) {
        if (this.id_0007() && mc.field_1724 != null && !this.id_4313 && this.id_7035(var1.id_5242())) {
            if (this.id_1344 >= this.id_3882()) {
                var1.id_4322();
            } else {
                long var2 = System.currentTimeMillis();
                if (var2 - this.id_7376 < Math.round(this.id_6004.id_0175())) {
                    var1.id_4322();
                } else {
                    if (this.id_8688.id_0179() && this.id_1344 >= 1) {
                        this.id_11516(var1.id_5242());
                    }

                    this.id_1344++;
                    this.id_7376 = var2;
                }
            }
        }
    }

    public class_1269 id_11517(class_1657 var1, class_1268 var2, class_3965 var3) {
        if (this.id_0007() && var1 == mc.field_1724 && !this.id_11501 && this.id_11500.id_0179()) {
            class_1799 var4 = var1.method_5998(var2);
            if (!id_5270(var4, class_1802.field_8301)) {
                return class_1269.field_5811;
            }

            if (this.id_1344 >= this.id_3882()) {
                return class_1269.field_5814;
            }

            class_2338 var5 = var3.method_17777();
            return (class_1269)(id_3396(this, var5) && this.id_0863(var5) ? class_1269.field_5811 : class_1269.field_5814);
        } else {
            return class_1269.field_5811;
        }
    }

    private boolean id_1658() {
        return mc.field_1724 != null && mc.field_1687 != null && !this.Cls_110;
    }

    private void id_11503(Cls_024 var1) {
        this.id_8282();
    }

    private void id_1868() {
        long var1 = id_8869();
        if (var1 - this.id_7376 >= Math.round(this.id_6004.id_0175())) {
            class_1297 var3 = this.id_8593();
            if (var3 != null) {
                if (this.id_8688.id_0179() && this.id_1344 >= 1) {
                    this.id_11516(var3);
                }

                this.id_4313 = true;

                try {
                    mc.field_1761.method_2918(mc.field_1724, var3);
                    mc.field_1724.method_6104(class_1268.field_5808);
                } finally {
                    this.id_4313 = false;
                }

                this.id_1344++;
                this.id_7376 = var1;
            }
        }
    }

    private void id_7339() {
        long var1 = System.currentTimeMillis();
        if (var1 - this.id_4109 >= Math.round(this.id_11498.id_0175())) {
            class_3965 var3 = this.id_0413();
            if (var3 != null) {
                class_2338 var4 = var3.method_17777();
                if (this.id_7018(var4) && this.id_0863(var4)) {
                    this.Cls_110 = true;
                    this.id_10439.schedule(() -> this.id_11518(var3), 10L, TimeUnit.MILLISECONDS);
                }
            }
        }
    }

    private class_3965 id_0413() {
        class_243 var1 = mc.field_1724.method_33571();
        class_243 var2 = this.id_11519();
        return mc.field_1687
            .method_17742(new class_3959(var1, var1.method_1019(var2.method_1021(4.5)), class_3960.field_17559, class_242.field_1348, mc.field_1724));
    }

    private class_1297 id_8593() {
        if (mc.field_1765 instanceof class_3966 var1) {
            class_1297 var5 = var1.method_17782();
            if (id_11511(this, var5)) {
                return var5;
            }
        }

        return null;
    }

    private boolean id_7035(class_1297 var1) {
        return var1 instanceof class_1511 && this.id_7787.id_0179();
    }

    private void id_11518(class_3965 var1) {
        mc.execute(() -> this.id_6441(var1));
    }

    private class_243 id_11519() {
        float var1 = 0.0F;
        float var2 = 0.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;

        if (Cls_834.id_0025()) {
            throw null;
        }

        var1 = 0.017453292F;
        var2 = 3.1415927F;
        var3 = class_3532.method_15362(-id_11512(mc.field_1724) * var1 - var2);
        var4 = id_5743(-id_11514(mc.field_1724) * var1 - var2);
        var5 = -id_5666(-id_11507(mc.field_1724) * var1);
        var6 = class_3532.method_15374(-Cls_669(mc.field_1724) * var1);
        return new class_243(var4 * var5, var6, var3 * var5).method_1029();
    }

    private int id_3882() {
        int var1 = 0;
        int var2 = 0;

        if (!id_11510()) {
            if (!this.id_11499.id_0179()) {
                var2 = Math.round(id_11513(this.id_0739));
            } else {
                var1 = id_5564(this);
                if (var1 > this.id_5963.id_0175()) {
                    var2 = Math.max(1, Math.round(ClickGUIModule(this.id_0739)) - 1);
                } else if (var1 < 50) {
                    var2 = 1;
                } else {
                    var2 = Math.round(this.id_0739.id_0175());
                }
            }

            return var2;
        }

        throw null;
    }

    private void id_11516(class_1297 var1) {
        if (!Cls_834.id_0021()) {
            id_1813();
        }

        var1.method_31472();
        var1.method_31745(class_5529.field_26998);
        var1.method_36209();
    }

    private void id_8282() {
        if (this.id_0007() && this.id_1658()) {
            if (mc.field_1690.field_1886.method_1434()) {
                this.id_8232++;
            } else {
                this.id_8232 = 0;
            }

            if (this.id_8232 <= 2) {
                if (!mc.field_1690.field_1904.method_1434() && !mc.field_1690.field_1886.method_1434()) {
                    this.id_1344 = 0;
                }

                if (this.id_1344 < this.id_3882()) {
                    if (this.id_1477() && mc.field_1690.field_1886.method_1434()) {
                        this.id_1868();
                    }

                    if (this.id_11500.id_0179() && mc.field_1724.method_6047().method_31574(class_1802.field_8301) && mc.field_1690.field_1904.method_1434()) {
                        this.id_7339();
                    }
                }
            }
        }
    }
}
