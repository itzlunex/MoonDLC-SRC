package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1041;
import net.minecraft.class_1304;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3675;
import net.minecraft.class_746;
import net.minecraft.class_3675.class_306;

@ModuleInfo(name = "Elytra Swap", category = ModuleCategory.id_2773, desc = "Safely swaps an elytra and chestplate")
public class ElytraSwapModule extends ModuleBase {
    private static class_1792[] id_1284 = new class_1792[0];
    private final Cls_095 id_9716 = new Cls_095(this, "Swap Key");
    private Cls_221 id_8047 = Cls_221.id_4533;
    private boolean id_9717;
    private int id_9718 = -1;
    private class_304[] id_9719;
    private final Cls_255<Cls_024> id_9720 = this::id_9721;
    private static final int id_9421 = 49124344;
    private static final int id_9722 = -509968119;

    @Override
    public void nt() {
        this.id_9717 = false;
        id_9724(this, false);
    }

    @Override
    public void nc() {
        this.id_9725(true);
        this.id_9717 = false;
    }

    private void id_9726() {
        if (this.id_9719 == null && mc.field_1690 != null) {
            class_304[] var10001 = new class_304[6];
            var10001[0] = mc.field_1690.field_1894;
            var10001[1] = mc.field_1690.field_1881;
            var10001[2] = mc.field_1690.field_1913;
            var10001[3] = mc.field_1690.field_1849;
            var10001[4] = mc.field_1690.field_1903;
            var10001[5] = mc.field_1690.field_1867;
            this.id_9719 = var10001;
        }
    }

    private int id_9414() {
        if (mc.field_1724 == null) {
            int var10 = -1;
            if (id_7163() == 0) {
                var10 = ~10896;
            }

            return var10;
        } else {
            if (!id_9727(mc.field_1724, class_1304.field_6174).method_31574(class_1802.field_8833)) {
                return this.id_9728(class_1802.field_8833);
            }

            for (class_1792 var4 : id_1284) {
                int var5 = this.id_9728(var4);
                if (var5 != -1) {
                    return var5;
                }
            }

            return -1;
        }
    }

    private void id_9730() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null) {
            if (mc.field_1761 != null) {
                if (mc.method_1562() != null) {
                    this.id_9718 = this.id_9414();
                    if (this.id_9718 == -1) {
                        return;
                    }

                    mc.field_1724.method_5728(false);
                    this.id_9731();
                    this.id_8047 = Cls_221.id_4534;
                    return;
                }
            }
        }
    }

    public void id_1819() {
        if (this.id_8047 == Cls_221.id_4533) {
            this.id_9730();
        }
    }

    private void id_9721(Cls_024 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1761 != null) {
            if (this.id_8047 == Cls_221.id_4534) {
                this.id_7226();
                this.id_9733();
                this.id_8047 = Cls_221.id_4533;
                this.id_9718 = -1;
            }

            boolean var2 = this.id_9716.id_1934() != -1 && Cls_119.id_0080(this.id_9716.id_1934());
            if (var2 && !this.id_9717 && this.id_8047 == Cls_221.id_4533 && mc.field_1755 == null) {
                this.id_9730();
            }

            this.id_9717 = var2;
        } else {
            this.id_9725(false);
        }
    }

    private int id_9728(class_1792 var1) {
        int var2 = 0;
        int var3 = 0;

        var2 = 0;
        loop1:
        while (true) {
            if (var2 < (36)) {
                if (!id_9734(mc.field_1724).method_5438(var2).method_31574(var1)) {
                    var2++;
                    continue loop1;
                }

                var3 = var2;
            } else {
                var3 = -1;
            }

            return var3;
        }
    }

    private void id_7226() {
        if (this.id_9718 >= 0 && this.id_9718 < id_2654(9216, 24) && mc.field_1724 != null && mc.field_1761 != null) {
            int var1 = this.id_9718 < id_9735(1073741826, 2) ? 36 + this.id_9718 : this.id_9718;
            int var2 = mc.field_1724.field_7512.field_7763;
            mc.field_1761.method_2906(var2, var1, 0, class_1713.field_7790, mc.field_1724);
            mc.field_1761.method_2906(var2, 6, 0, class_1713.field_7790, mc.field_1724);
            mc.field_1761.method_2906(var2, var1, 0, class_1713.field_7790, mc.field_1724);
        }
    }

    private void id_9731() {
        id_9736(this);
        if (this.id_9719 != null) {
            for (class_304 var4 : this.id_9719) {
                Cls_546(var4, false);
            }
        }
    }

    private void id_9733() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_9726();
        if (this.id_9719 != null && id_9474(mc) != null) {
            long var1 = Cls_162(mc).method_4490();

            for (class_304 var6 : this.id_9719) {
                id_9737(var6, id_9738(var1, id_9739(var6.method_1429())));
            }
        }
    }

    private void id_9725(boolean var1) {
        this.id_8047 = Cls_221.id_4533;
        this.id_9718 = -1;
        if (var1) {
            if (mc.field_1724 != null) {
                this.id_9733();
            }
        }
    }

    private static class_1799 id_9727(class_746 var0, class_1304 var1) {
        return var0.method_6118(var1);
    }

    private static String id_9740(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 431507820 ^ var2 ^ var5 * -364421819 ^ id_9421, 23) ^ id_9722);
        }

        return new String(var4);
    }

    private static int id_9739(class_306 var0) {
        return var0.method_1444();
    }

    private static void Cls_546(class_304 var0, boolean var1) {
        var0.method_23481((boolean)var1);
    }

    private static class_1041 Cls_162(class_310 var0) {
        return var0.method_22683();
    }

    private static int id_2654(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int id_7163() {
        return Cls_834.id_0661();
    }

    private static int id_9735(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static void id_9736(ElytraSwapModule var0) {
        var0.id_9726();
    }

    private static boolean id_9738(long var0, int var2) {
        return class_3675.method_15987(var0, var2);
    }

    private static String[] id_7214(String var0) {
        return var0.split("\u0004\u001d", -1);
    }

    private static void id_9724(ElytraSwapModule var0, boolean var1) {
        var0.id_9725((boolean)var1);
    }

    private static class_1041 id_9474(class_310 var0) {
        return var0.method_22683();
    }

    private static class_1661 id_9734(class_746 var0) {
        return var0.method_31548();
    }

    private static void id_9737(class_304 var0, boolean var1) {
        var0.method_23481((boolean)var1);
    }

    private static String[] zps0orj4p3w6(String var0) {
        return var0.split("\u0007\u0011", -1);
    }
}
