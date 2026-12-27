package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1792;

@ModuleInfo(name = "Mouse Tweaks", category = ModuleCategory.id_2774, desc = "Enhances inventory management")
public class MouseTweaksModule extends ModuleBase {
    private static MouseTweaksModule id_0152;
    public final Cls_366 id_0153 = new Cls_366(this, "Delay")
        .id_0154(0.0F)
        .id_0155(200.0F)
        .id_0156(5.0F)
        .id_0157(0.0F);
    private boolean Cls_701 = false;
    private final Cls_255<Cls_249> id_0158 = this::id_0159;
    private static final int id_0160 = -1347482378;
    private static final int id_0161 = -1300347165;

    public MouseTweaksModule() {
        id_0152 = this;
    }

    public static MouseTweaksModule id_0163() {
        return id_0152;
    }

    private static String[] smgjslj64ob(String var0) {
        return var0.split("\u0007\u0018", -1);
    }

    private void id_0159(Cls_249 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if ((Cls_119.id_0080(340) || Cls_119.id_0080(344))
            && (Cls_119.id_0080(341) || Cls_119.id_0080(345))
            && var1.Cls_279() == class_1713.field_7795
            && !this.Cls_701) {
            if (mc.field_1724 == null || mc.field_1724.field_7512 == null || mc.field_1761 == null) {
                return;
            }

            class_1792 var2 = ((class_1735)mc.field_1724.field_7512.field_7761.get(var1.id_0165())).method_7677().method_7909();
            this.Cls_701 = true;

            for (int var3 = 0; var3 < mc.field_1724.field_7512.field_7761.size(); var3++) {
                if (((class_1735)mc.field_1724.field_7512.field_7761.get(var3)).method_7677().method_7909() == var2) {
                    mc.field_1761.method_2906(mc.field_1724.field_7512.field_7763, var3, 1, class_1713.field_7795, mc.field_1724);
                }
            }

            this.Cls_701 = false;
        }
    }

    private static String MultiTaskModule(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1311702601) + var2 ^ var5 * -243656375) ^ id_0160) + id_0161);
        }

        return new String(var4);
    }

    private static String[] id_0167(String var0) {
        return var0.split("\u0001\u0015", -1);
    }
}
