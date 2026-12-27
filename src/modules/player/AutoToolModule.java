package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1661;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;

@ModuleInfo(name = "AutoTool", category = ModuleCategory.id_2774, desc = "Automatically equips the best tool for breaking blocks")
public class AutoToolModule extends ModuleBase {
    private final Cls_214 id_7321 = new Cls_214(this, "ReturnToSlot").id_0305(true);
    private int id_7322 = -1;
    private int id_7323 = -1;
    private boolean id_3346 = false;
    private final Cls_255<Cls_024> id_0758 = this::Cls_639;
    private static final int id_7324 = 1909725920;
    private static final int id_6416 = -755395631;

    @Override
    public void nc() {
        id_7326(this);
    }

    private static String[] zm0r0lxfz(String var0) {
        return var0.split("\b\u001e", -1);
    }

    private static String[] id_7327(String var0) {
        return var0.split("\u0001\u001a", -1);
    }

    private int id_7328() {
        if (mc.field_1765 instanceof class_3965 var1) {
            class_2248 var10 = id_7329(mc.field_1687, var1.method_17777()).method_26204();
            int var3 = mc.field_1724.method_31548().field_7545;
            float var4 = 1.0F;

            for (int var5 = 0; var5 < 9; var5++) {
                float var6 = id_7330(mc.field_1724).method_5438(var5).method_7924(var10.method_9564());
                if (var6 > var4) {
                    var4 = var6;
                    var3 = var5;
                }
            }

            return var3;
        } else {
            int var12 = mc.field_1724.method_31548().field_7545;
            if (Cls_834.id_0661() == 0) {
                var12 ^= 51797;
            }

            return var12;
        }
    }

    private void Cls_639(Cls_024 var1) {
        boolean var2 = false;
        int var3 = 0;
        int var4 = 0;

        if (mc.field_1724 != null) {
            if (mc.field_1687 != null) {
                if (mc.field_1761 != null) {
                    if (!mc.field_1724.method_7337()) {
                        var2 = mc.field_1761.method_2923();
                        var3 = mc.field_1724.method_31548().field_7545;
                        if (var2) {
                            if (!this.id_3346) {
                                this.id_7322 = var3;
                                this.id_7323 = var3;
                            }
                        }

                        if (!var2) {
                            if (this.id_3346) {
                                if (this.id_7321.id_0179()) {
                                    if (this.id_7322 != -1) {
                                        if (var3 == this.id_7323) {
                                            mc.field_1724.method_31548().field_7545 = this.id_7322;
                                            this.id_7154();
                                            this.id_3346 = false;
                                            return;
                                        }
                                    }
                                }
                            }
                        }

                        if (!var2) {
                            this.id_3346 = false;
                            return;
                        }

                        var4 = this.id_7328();
                        if (var4 != -1) {
                            if (var4 != var3) {
                                mc.field_1724.method_31548().field_7545 = var4;
                                this.id_7323 = var4;
                            }
                        }

                        this.id_3346 = true;
                        return;
                    }
                }
            }
        }

        this.id_7154();
    }

    private static class_1661 id_7330(class_746 var0) {
        return var0.method_31548();
    }

    private void id_7154() {
        this.id_7322 = -1;
        this.id_7323 = -1;
        this.id_3346 = false;
    }

    private static class_2680 id_7329(class_638 var0, class_2338 var1) {
        return var0.method_8320(var1);
    }

    private static String id_7334(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1746424209) + var5 ^ id_7324, 3) ^ var2 + id_6416);
        }

        return new String(var4);
    }

    private static void id_7326(AutoToolModule var0) {
        var0.id_7154();
    }
}
