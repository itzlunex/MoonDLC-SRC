package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2350;
import net.minecraft.class_3965;
import net.minecraft.class_3966;

@ModuleInfo(name = "Crystal Tap", category = ModuleCategory.id_2772, desc = "Automatically places and detonates crystals under your crosshair")
public class CrystalTapModule extends ModuleBase {
    private static CrystalTapModule id_2751;

    {
        id_2751 = this;
    }

    public final Cls_214 id_3681 = new Cls_214(this, "Auto Place Crystal").id_0305(true);
    public final Cls_366 id_8278 = new Cls_366(this, "Place Delay").id_0154(0.0F).id_0155(5.0F).id_0156(1.0F).id_0157(0.0F);
    public final Cls_366 id_8279 = new Cls_366(this, "Attack Delay")
        .id_0154(0.0F)
        .id_0155(5.0F)
        .id_0156(1.0F)
        .id_0157(0.0F);
    private int id_2926;
    private int Cls_385;
    private final Cls_255<Cls_024> id_8280 = this::id_8281;
    private static final int id_7180 = -2120891609;
    private static final int id_4522 = 245565919;

    @Override
    public void nt() {
        this.id_2926 = 0;
        this.Cls_385 = 0;
    }

    @Override
    public void nc() {
        this.id_2926 = 0;
        this.Cls_385 = 0;
    }

    private static String[] vtpm20vpj6qvr5(String var0) {
        return var0.split("\u0005\u001b", -1);
    }

    private void id_8281(Cls_024 var1) {
        this.id_8285();
    }

    private static String[] id_8284(String var0) {
        return var0.split("\u0006\u000e", -1);
    }

    public static CrystalTapModule id_8286() {
        return id_2751;
    }

    private static String id_8288(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 1175892770) + id_7180 ^ Integer.reverse(var2 + var5 * -1248726917), 18) - id_4522);
        }

        return new String(var4);
    }

    private void id_8289() {
        if (mc.field_1765 instanceof class_3965 var1) {
            if (mc.field_1687.method_8320(var1.method_17777()).method_26204() != class_2246.field_10540) {
                this.Cls_385 = 0;
            } else {
                for (class_1297 var3 : mc.field_1687.method_18112()) {
                    if (var3 instanceof class_1511 var4 && var4.method_24515().method_10074().equals(var1.method_17777())) {
                        this.Cls_385 = 0;
                        return;
                    }
                }

                if (mc.field_1724.method_6047().method_7909() != class_1802.field_8301) {
                    this.Cls_385 = 0;
                } else {
                    class_2350 var6 = var1.method_17780();
                    class_3965 var7 = new class_3965(var1.method_17784(), var6, var1.method_17777(), true);
                    if (this.Cls_385 >= this.id_8278.id_1840()) {
                        mc.field_1761.method_2896(mc.field_1724, class_1268.field_5808, var7);
                        mc.field_1724.method_6104(class_1268.field_5808);
                        this.Cls_385 = 0;
                    } else {
                        this.Cls_385++;
                    }
                }
            }
        } else {
            this.Cls_385 = 0;
        }
    }

    private void id_8285() {
        if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1761 != null) {
            if (this.id_3681.id_0179()) {
                this.id_8289();
            }

            if (mc.field_1765 instanceof class_3966 var1 && var1.method_17782() instanceof class_1511 var2) {
                if (var2.method_31481() || !var2.method_5805()) {
                    return;
                }

                if (this.id_2926 >= this.id_8279.id_1840()) {
                    mc.field_1761.method_2918(mc.field_1724, var2);
                    mc.field_1724.method_6104(class_1268.field_5808);
                    this.id_2926 = 0;
                    return;
                }

                this.id_2926++;
            } else {
                this.id_2926 = 0;
            }
        }
    }
}
