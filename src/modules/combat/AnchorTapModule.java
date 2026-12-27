package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2680;
import net.minecraft.class_2885;
import net.minecraft.class_3965;
import net.minecraft.class_4969;
import net.minecraft.class_638;
import net.minecraft.class_7204;

@ModuleInfo(name = "Anchor Tap", category = ModuleCategory.id_2772, desc = "Automatically charges and detonates respawn anchors")
public class AnchorTapModule extends ModuleBase {
    private static class_2350[] id_9498 = new class_2350[0];
    private static AnchorTapModule id_9188;
    public final Cls_366 id_11216 = new Cls_366(this, "Delay").id_0154(0.0F).id_0155(5.0F).id_0156(1.0F).id_0157(0.0F);
    public final Cls_214 id_11217 = new Cls_214(this, "Safe Anchor").id_0305(false);
    public final Cls_214 id_10111 = new Cls_214(this, "Air Replace").id_0305(false);
    private Cls_423 id_11218 = Cls_423.id_7171;
    private Cls_700 id_10192;
    private class_2338 Cls_205;
    private class_3965 id_6941;
    private class_2338 id_8735;
    private class_3965 id_11219;
    private boolean id_6722;
    private boolean id_9700;
    private boolean id_11220;
    private boolean id_7231;
    private boolean Cls_118;
    private int id_11221 = -1;
    private int id_5768 = -1;
    private int id_10143;
    private int id_11222;
    private final Cls_255<Cls_024> id_11223 = this::id_11224;
    private final Cls_255<Cls_055> id_9340 = this::id_11225;
    private static final int id_9950 = -679819220;
    private static final int id_9764 = 1543863350;

    public AnchorTapModule() {
        id_9188 = this;
    }

    @Override
    public void nt() {
        if (Cls_834.id_0021()) {
            this.id_6722 = false;
            this.id_9700 = false;
            this.id_11227();
            return;
        }

        id_11226();
        throw null;
    }

    @Override
    public void nc() {
        if (!id_9440()) {
            Cls_834.id_0022();
        }

        id_11228(this);
        this.id_6722 = false;
        this.id_9700 = false;
    }

    private static class_3965 id_11229(class_2338 var0, Cls_670 var1, boolean var2) {
        return Cls_187.id_3587(var0, var1, var2);
    }

    private static class_3965 id_3476(AnchorTapModule var0) {
        return var0.Cls_625();
    }

    private static boolean id_10324(Cls_214 var0) {
        return var0.id_0179();
    }

    public boolean id_11230() {
        if (id_6140()) {
            throw null;
        } else if (!this.id_0007() || mc.field_1724 == null || mc.field_1687 == null || mc.field_1755 != null) {
            return false;
        } else if (this.id_11218 == Cls_423.id_7171 && !this.id_9700) {
            return mc.field_1690.field_1904.method_1434() && mc.field_1765 instanceof class_3965 var1
                ? id_11231(mc.field_1687.method_8320(id_11232(var1)), class_2246.field_23152)
                : false;
        } else {
            return true;
        }
    }

    public static AnchorTapModule id_7981() {
        return id_9188;
    }

    private static String Cls_825(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -856415367) + id_9950 ^ Integer.reverse(var2 + var5 * -1375161171), 11) - id_9764);
        }

        return new String(var4);
    }

    private class_3965 Cls_625() {
        if (this.Cls_205 == null) {
            return null;
        } else if (this.id_6941 != null && this.Cls_205.equals(this.id_6941.method_17777())) {
            class_243 var1 = this.id_6941.method_17784();
            double var2 = this.id_11233(var1.field_1352, this.Cls_205.method_10263() + 0.15, this.Cls_205.method_10263() + 0.85);
            double var4 = this.id_11233(var1.field_1351, this.Cls_205.method_10264() + 0.15, this.Cls_205.method_10264() + 0.95);
            double var6 = this.id_11233(var1.field_1350, this.Cls_205.method_10260() + 0.15, this.Cls_205.method_10260() + 0.85);
            return new class_3965(new class_243(var2, var4, var6), this.id_6941.method_17780(), this.Cls_205, false);
        } else {
            return new class_3965(class_243.method_24953(this.Cls_205), class_2350.field_11036, this.Cls_205, false);
        }
    }

    private static boolean id_3064(Cls_214 var0) {
        return var0.id_0179();
    }

    private void id_11234() {
        id_7980(this);
        if (this.Cls_205 == null) {
            id_11235(this);
        } else {
            class_2680 var1 = id_3358(mc.field_1687, this.Cls_205);
            if (!var1.method_27852(class_2246.field_23152)) {
                if (this.Cls_118 && this.id_10111.id_0179()) {
                    this.id_10307();
                } else {
                    id_5505(this);
                }
            } else if (this.Cls_118) {
                if (++this.id_11222 > (8)) {
                    this.id_11227();
                } else {
                    this.id_11236();
                }
            } else {
                int var2 = (Integer)var1.method_11654(class_4969.field_23153);
                if (this.id_7231 && var2 == 0) {
                    if (++this.id_11222 <= 8) {
                        this.id_11236();
                        return;
                    }

                    this.id_7231 = false;
                    this.id_11222 = 0;
                } else if (var2 > 0) {
                    this.id_7231 = false;
                    this.id_11222 = 0;
                }

                if (!id_3064(this.id_11217) || !id_10087(this)) {
                    if (var2 == 0) {
                        int var6 = id_6800(this, class_1802.field_8801);
                        if (var6 == -1) {
                            this.id_11227();
                        } else {
                            id_11237(this, Cls_700.id_9090, var6, id_3476(this), null, false);
                        }
                    } else {
                        int var3 = Cls_509(this);
                        if (var3 == -1) {
                            this.id_11227();
                        } else {
                            this.id_11238(Cls_700.Cls_115, var3, id_11239(this), null, !id_10324(this.id_10111));
                        }
                    }
                }
            }
        }
    }

    private boolean id_3646() {
        class_2338[] var1 = this.id_11240();
        if (var1.length == 0) {
            int var17 = 0;
            if (Cls_834.id_0661() == 0) {
                var17 = 0 ^ '\u89CE';
            }

            return var17 != 0;
        } else {
            for (class_2338 var5 : var1) {
                if (id_2329(var5)) {
                    return false;
                }
            }

            int var11 = this.id_11241(class_1802.field_8281);
            if (var11 == -1) {
                id_11242(this);
                return true;
            }

            for (class_2338 var6 : var1) {
                if (Cls_799(mc.field_1687.method_8320(var6))) {
                    class_3965 var7 = id_11229(var6, Cls_670.id_1792, false);
                    if (var7 == null) {
                        var7 = id_11243(var6, Cls_670.id_3611, false);
                    }

                    if (var7 != null) {
                        id_11244(this, Cls_700.id_0076, var11, var7, var6, false);
                        return true;
                    }
                }
            }

            id_11245(this);
            return true;
        }
    }

    private void id_8555() {
        if (mc.field_1765 instanceof class_3965 var1 && mc.field_1687.method_8320(var1.method_17777()).method_27852(class_2246.field_23152)) {
            if (!(Cls_187.id_3562(id_11246(var1)) > 36.0F)) {
                this.Cls_205 = id_11248(var1).method_10062();
                this.id_6941 = this.id_1030(var1);
                this.id_11221 = mc.field_1724.method_31548().field_7545;
                this.id_9700 = true;
                this.id_11218 = Cls_423.id_7172;
                this.id_11234();
            }
        }
    }

    private void id_11249() {
        if (id_9050()) {
            throw null;
        }

        if (mc.field_1724 != null
            && mc.field_1687 != null
            && mc.field_1761 != null
            && this.id_10192 != null
            && this.id_11219 != null
            && this.id_5768 >= 0
            && this.id_5768 <= 8) {
            id_0432.id_3490(this.id_5768);
            boolean var1 = Cls_768.id_4385;
            Cls_768.id_4385 = true;

            try {
                id_6627(this::id_11250);
                mc.field_1724.method_6104(class_1268.field_5808);
            } finally {
                Cls_768.id_4385 = var1;
            }

            if (this.id_8735 != null) {
                Cls_187.id_3574.put(this.id_8735, System.currentTimeMillis());
            }

            if (this.id_10192 == Cls_700.id_9090) {
                this.id_7231 = true;
                this.id_11222 = 0;
            } else if (this.id_10192 == Cls_700.Cls_115) {
                this.Cls_118 = true;
                this.id_11222 = 0;
            }

            this.id_11218 = Cls_423.id_0806;
        } else {
            this.id_11227();
        }
    }

    private void id_11238(Cls_700 var1, int var2, class_3965 var3, class_2338 var4, boolean var5) {
        if (!Cls_834.id_0021()) {
            id_0957();
        }

        if (var2 >= 0) {
            if (!(var2 > 8)) {
                if (var3 != null) {
                    this.id_10192 = var1;
                    this.id_5768 = var2;
                    this.id_11219 = var3;
                    this.id_8735 = var4;
                    this.id_11220 = var5;
                    this.id_11218 = Cls_423.Cls_405;
                    return;
                }
            }
        }

        id_10174(this);
    }

    private void id_10307() {
        int var1 = this.id_11241(class_1802.field_23141);
        if (var1 == -1) {
            this.id_11227();
        } else {
            class_3965 var2 = Cls_187.id_3587(this.Cls_205, Cls_670.id_1792, false);
            if (var2 == null) {
                var2 = Cls_187.id_3587(this.Cls_205, Cls_670.id_3611, false);
            }

            if (var2 == null) {
                if (++this.id_11222 > 8) {
                    this.id_11227();
                } else {
                    this.id_11236();
                }
            } else {
                this.id_11238(Cls_700.id_8457, var1, var2, this.Cls_205, true);
            }
        }
    }

    private int id_11251() {
        int var1 = 0;
        int var2 = 0;
        int var3 = 0;

        if (!Cls_834.id_0025()) {
            block1: {
                var1 = mc.field_1724.method_31548().field_7545;
                if (!mc.field_1724.method_31548().method_5438(var1).method_31574(class_1802.field_8801)) {
                    var3 = var1;
                } else {
                    var2 = 0;
                    while (!(var2 >= 9)) {
                        if (!mc.field_1724.method_31548().method_5438(var2).method_31574(class_1802.field_8801)) {
                            var3 = var2;
                            break block1;
                        }

                        var2++;
                    }
                    var3 = -1;
                }
            }

            return var3;
        }

        throw null;
    }

    private class_2596 id_11250(int var1) {
        return new class_2885(class_1268.field_5808, this.id_11219, var1);
    }

    private void id_11236() {
        this.id_10143 = 1;
        this.id_11218 = Cls_423.id_5877;
    }

    private int id_11241(class_1792 var1) {
        int var2 = 0;
        int var3 = 0;

        var2 = 0;
        loop1:
        while (true) {
            if (var2 < 9) {
                if (mc.field_1724.method_31548().method_5438(var2).method_31574(var1)) {
                    var3 = var2;
                } else {
                    var2++;
                    continue loop1;
                }
            } else {
                var3 = -1;
            }

            return var3;
        }
    }

    private class_2338[] id_11240() {
        class_2338[] var1 = new class_2338[id_9498.length];
        int var2 = 0;
        class_2350 var3 = this.id_11252();
        if (var3 != null) {
            class_2338 var4 = this.Cls_205.method_10093(var3);
            if (!mc.field_1724.method_5829().method_994(new class_238(var4))) {
                var1[var2++] = var4;
            }
        }

        for (class_2350 var7 : id_9498) {
            if (var7 != var3) {
                class_2338 var8 = this.Cls_205.method_10093(var7);
                if (!mc.field_1724.method_5829().method_994(new class_238(var8))) {
                    var1[var2++] = var8;
                }
            }
        }

        class_2338[] var12 = new class_2338[var2];
        System.arraycopy(var1, 0, var12, 0, var2);
        return var12;
    }

    private class_2350 id_11252() {
        class_243 var1 = mc.field_1724.method_19538().method_1020(class_243.method_24953(this.Cls_205));
        if (Math.abs(var1.field_1352) > Math.abs(var1.field_1350)) {
            return var1.field_1352 >= 0.0 ? class_2350.field_11034 : class_2350.field_11039;
        } else {
            return var1.field_1350 >= 0.0 ? class_2350.field_11035 : class_2350.field_11043;
        }
    }

    private class_3965 id_1030(class_3965 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return new class_3965(var1.method_17784(), var1.method_17780(), var1.method_17777(), var1.method_17781());
        }
    }

    private double id_11233(double var1, double var3, double var5) {
        return Math.max(var3, Math.min(var5, var1));
    }

    private void id_2896() {
        if (this.id_11218 != Cls_423.id_7171) {
            if (mc.field_1724 != null) {
                if (this.id_11221 >= 0) {
                    if (!(this.id_11221 >= 9)) {
                        id_0432.id_3490(this.id_11221);
                    }
                }
            }
        }

        this.id_11227();
    }

    private static String[] id_7076(String var0) {
        return var0.split("\u0005\u001e", -1);
    }

    private static class_243 id_11246(class_3965 var0) {
        return var0.method_17784();
    }

    private static boolean id_10087(AnchorTapModule var0) {
        return var0.id_3646();
    }

    private static void id_11226() {
        Cls_834.id_0022();
    }

    private static class_2338 id_11248(class_3965 var0) {
        return var0.method_17777();
    }

    private static int Cls_509(AnchorTapModule var0) {
        return var0.id_11251();
    }

    private static boolean Cls_799(class_2680 var0) {
        return var0.method_45474();
    }

    private static void id_11244(AnchorTapModule var0, Cls_700 var1, int var2, class_3965 var3, class_2338 var4, boolean var5) {
        var0.id_11238(var1, var2, var3, var4, var5);
    }

    private static void id_7980(AnchorTapModule var0) {
        var0.id_10321();
    }

    private static boolean id_2329(class_2338 var0) {
        return Cls_187.id_3605(var0);
    }

    private static void id_11242(AnchorTapModule var0) {
        var0.id_11227();
    }

    private static int id_6800(AnchorTapModule var0, class_1792 var1) {
        return var0.id_11241(var1);
    }

    private static class_3965 id_11243(class_2338 var0, Cls_670 var1, boolean var2) {
        return Cls_187.id_3587(var0, var1, var2);
    }

    private static void id_0957() {
        Cls_834.id_0022();
    }

    private void id_10321() {
        this.id_10192 = null;
        this.id_5768 = -1;
        this.id_11219 = null;
        this.id_8735 = null;
        this.id_11220 = false;
    }

    private static void id_11245(AnchorTapModule var0) {
        var0.id_11227();
    }

    private static class_2338 id_11232(class_3965 var0) {
        return var0.method_17777();
    }

    private static boolean id_9050() {
        return Cls_834.id_0025();
    }

    private static void id_11228(AnchorTapModule var0) {
        var0.id_2896();
    }

    private static void id_11237(AnchorTapModule var0, Cls_700 var1, int var2, class_3965 var3, class_2338 var4, boolean var5) {
        var0.id_11238(var1, var2, var3, var4, var5);
    }

    private static void id_10174(AnchorTapModule var0) {
        var0.id_11227();
    }

    private void id_11227() {
        this.id_11218 = Cls_423.id_7171;
        this.id_10321();
        this.Cls_205 = null;
        this.id_6941 = null;
        this.id_7231 = false;
        this.Cls_118 = false;
        this.id_11221 = -1;
        this.id_10143 = 0;
        this.id_11222 = 0;
    }

    private static void id_11235(AnchorTapModule var0) {
        var0.id_11227();
    }

    private static boolean id_6140() {
        return Cls_834.id_0025();
    }

    private static boolean id_11231(class_2680 var0, class_2248 var1) {
        return var0.method_27852(var1);
    }

    private static boolean id_9440() {
        return Cls_834.id_0021();
    }

    private static void id_5505(AnchorTapModule var0) {
        var0.id_11227();
    }

    private static class_3965 id_11239(AnchorTapModule var0) {
        return var0.Cls_625();
    }

    private static void id_6627(class_7204 var0) {
        Cls_187.id_3583(var0);
    }

    private static class_2680 id_3358(class_638 var0, class_2338 var1) {
        return var0.method_8320(var1);
    }

    private void id_11224(Cls_024 var1) {
        if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1761 != null) {
            boolean var2 = mc.field_1690.field_1904.method_1434() && mc.field_1755 == null;
            if (!var2) {
                this.id_9700 = false;
            }

            if (var2 && !this.id_6722 && this.id_11218 == Cls_423.id_7171) {
                this.id_8555();
            }

            this.id_6722 = var2;
            if (this.id_11218 == Cls_423.id_5877 && this.id_10143-- <= 0) {
                this.id_11218 = Cls_423.id_7172;
            }

            if (this.id_11218 == Cls_423.id_7172) {
                this.id_11234();
            }

            if (this.id_11218 == Cls_423.Cls_405 && this.id_11219 != null) {
                float[] var3 = Cls_187.Cls_784(this.id_11219.method_17784());
                Cls_187.id_0613(var3[0], var3[1]);
            }
        } else {
            this.id_2896();
        }
    }

    private void id_11225(Cls_055 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null) {
            if (mc.field_1687 != null) {
                if (mc.field_1761 != null) {
                    if (this.id_11218 != Cls_423.Cls_405) {
                        if (this.id_11218 == Cls_423.id_0806) {
                            id_0432.id_3490(this.id_11221);
                            if (!this.id_11220) {
                                this.id_10143 = Math.max(1, Math.round(this.id_11216.id_0175()));
                                this.id_11218 = Cls_423.id_5877;
                            } else {
                                this.id_11227();
                            }
                        }
                    } else {
                        this.id_11249();
                    }

                    return;
                }
            }
        }

        this.id_2896();
    }
}
